# Mega Stack & Green Hat (Forge 1.20.4)

## Tính năng
- Mọi item xếp chồng được (16/64) -> tối đa 9000 (đổi trong StackConfig.java). Đồ stack 1 (giáp, dụng cụ) giữ nguyên.
- Mũ Xanh Lá (`stackmod:green_hat`): độ bền vô hạn; ĐỘI trên đầu = bất tử mọi sát thương; CẦM tay trái = bay.
- Công thức: 9 iron ingot (phôi sắt) xếp đầy bàn 3x3. Có trong tab Combat (creative). Lệnh: /give @s stackmod:green_hat

## Cách build
1. Tải Forge MDK 1.20.4 (49.x) từ files.minecraftforge.net, giải nén.
2. Xóa thư mục `src` mẫu của MDK, copy thư mục `src` trong zip này vào.
3. Sửa gradle.properties: mod_id=stackmod, mod_group_id=com.example.stackmod, mod_version=1.0.0.
4. Thêm Mixin vào Gradle:

settings.gradle -> trong pluginManagement { repositories { ... } } thêm:
    maven { url = 'https://repo.spongepowered.org/repository/maven-public/' }
và trong pluginManagement thêm:
    resolutionStrategy {
        eachPlugin {
            if (requested.id.id == 'org.spongepowered.mixin') {
                useModule("org.spongepowered:mixingradle:${requested.version}")
            }
        }
    }

build.gradle -> trong khối plugins { } thêm:
    id 'org.spongepowered.mixin' version '0.7.+'
rồi thêm (sau khối minecraft { }):
    mixin {
        add sourceSets.main, 'stackmod.refmap.json'
        config 'stackmod.mixins.json'
    }
    dependencies {
        annotationProcessor 'org.spongepowered:mixin:0.8.5:processor'
    }

5. Chạy `./gradlew build` -> file jar ở build/libs/. Bỏ vào thư mục mods (cả client lẫn server đều cần mod).
   Thử trong IDE: `./gradlew runClient`.
