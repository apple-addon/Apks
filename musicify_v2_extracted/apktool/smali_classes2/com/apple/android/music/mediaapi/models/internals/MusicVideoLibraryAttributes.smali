.class public final Lcom/apple/android/music/mediaapi/models/internals/MusicVideoLibraryAttributes;
.super Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u0011\u0008\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/MusicVideoLibraryAttributes;",
        "Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;",
        "musicVideo",
        "Lcom/apple/android/music/model/MusicVideo;",
        "<init>",
        "(Lcom/apple/android/music/model/MusicVideo;)V",
        "persistentId",
        "",
        "(J)V",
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
.method public constructor <init>(J)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(J)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/model/MusicVideo;)V
    .locals 1

    const-string v0, "musicVideo"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;-><init>(Lcom/apple/android/music/model/BasePlaybackItem;)V

    return-void
.end method
