.class public final Lcom/apple/android/music/mediaapi/models/gson/MediaApiGsonKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0003\"\u0017\u0010\u0000\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "MEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES",
        "",
        "",
        "getMEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES",
        "()Ljava/util/List;",
        "SV_MediaApi_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final MEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    const-string v18, "uploaded-videos"

    .line 2
    .line 3
    const-string v19, "concerts"

    .line 4
    .line 5
    const-string v1, "activities"

    .line 6
    .line 7
    const-string v2, "albums"

    .line 8
    .line 9
    const-string v3, "apple-curators"

    .line 10
    .line 11
    const-string v4, "artists"

    .line 12
    .line 13
    const-string v5, "curators"

    .line 14
    .line 15
    const-string v6, "editorial-items"

    .line 16
    .line 17
    const-string v7, "library-albums"

    .line 18
    .line 19
    const-string v8, "library-playlists"

    .line 20
    .line 21
    const-string v9, "music-movies"

    .line 22
    .line 23
    const-string v10, "music-videos"

    .line 24
    .line 25
    const-string v11, "playlists"

    .line 26
    .line 27
    const-string v12, "social-profiles"

    .line 28
    .line 29
    const-string v13, "social-upsells"

    .line 30
    .line 31
    const-string v14, "stations"

    .line 32
    .line 33
    const-string v15, "tv-episodes"

    .line 34
    .line 35
    const-string v16, "tv-shows"

    .line 36
    .line 37
    const-string v17, "uploaded-audios"

    .line 38
    .line 39
    filled-new-array/range {v1 .. v19}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/apple/android/music/mediaapi/models/gson/MediaApiGsonKt;->MEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES:Ljava/util/List;

    .line 48
    .line 49
    return-void
.end method

.method public static final getMEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/gson/MediaApiGsonKt;->MEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method
