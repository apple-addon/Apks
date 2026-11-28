.class public final Lru/rustore/sdk/core/Constants;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final DEEPLINK_RU_STORE_AUTH:Ljava/lang/String; = "rustore://auth/sdk_flow?packageName="

.field public static final INSTANCE:Lru/rustore/sdk/core/Constants;

.field public static final RUSTORE_QA_PACKAGE:Ljava/lang/String; = "ru.vk.store.qa"

.field public static final RUSTORE_RELEASE_PACKAGE:Ljava/lang/String; = "ru.vk.store"

.field public static final RU_STORE_DOWNLOAD_URL:Ljava/lang/String; = "https://trk.mail.ru/c/fd4xl1"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lru/rustore/sdk/core/Constants;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lru/rustore/sdk/core/Constants;->INSTANCE:Lru/rustore/sdk/core/Constants;

    .line 7
    .line 8
    return-void
.end method
