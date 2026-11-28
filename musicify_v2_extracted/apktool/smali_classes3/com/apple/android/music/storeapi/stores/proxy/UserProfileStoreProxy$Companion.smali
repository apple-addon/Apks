.class public final Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0006\u0010\u0008\u001a\u00020\tR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0007\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy$Companion;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "create",
        "Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final create()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    new-instance p0, Lcom/apple/android/music/storeapi/stores/UserProfileStore;

    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/stores/UserProfileStore;-><init>()V

    .line 7
    .line 8
    .line 9
    return-object p0
.end method
