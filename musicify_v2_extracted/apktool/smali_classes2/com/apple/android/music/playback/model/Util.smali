.class public final Lcom/apple/android/music/playback/model/Util;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0008\u0002\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0008J#\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\r\u00a2\u0006\u0002\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/android/music/playback/model/Util;",
        "",
        "<init>",
        "()V",
        "applyEditorialVideo",
        "Lcom/apple/android/music/playback/model/StoreMediaItem;",
        "storeMediaItem",
        "editorialVideos",
        "",
        "",
        "applyArtworkJoeColors",
        "",
        "joeColors",
        "",
        "(Lcom/apple/android/music/playback/model/StoreMediaItem;[Ljava/lang/String;)V",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/playback/model/Util;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/Util;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/model/Util;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/model/Util;->INSTANCE:Lcom/apple/android/music/playback/model/Util;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final applyArtworkJoeColors(Lcom/apple/android/music/playback/model/StoreMediaItem;[Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p0, "storeMediaItem"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->artworkJoeColors:[Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final applyEditorialVideo(Lcom/apple/android/music/playback/model/StoreMediaItem;Ljava/util/Map;)Lcom/apple/android/music/playback/model/StoreMediaItem;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/apple/android/music/playback/model/StoreMediaItem;"
        }
    .end annotation

    .line 1
    const-string p0, "storeMediaItem"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p1, Lcom/apple/android/music/playback/model/StoreMediaItem;->editorialVideos:Ljava/util/Map;

    .line 7
    .line 8
    return-object p1
.end method
