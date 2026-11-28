.class public final Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\u00080\u0008X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$Companion;",
        "",
        "<init>",
        "()V",
        "instance",
        "Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;",
        "getInstance",
        "TAG",
        "",
        "kotlin.jvm.PlatformType",
        "Ljava/lang/String;",
        "SV_MediaApi_release"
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
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getInstance()Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->access$getInstance$cp()Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    new-instance p0, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->access$setInstance$cp(Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-static {}, Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;->access$getInstance$cp()Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method
