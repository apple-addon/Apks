.class public final Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$prBgWordEventCallback$1;
.super Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative$OnPrBgWordEventCallback;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/ttml/SongInfoTimeProcessor;->processEvents(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;JLoi/q;Loi/q;Loi/q;Loi/q;Loi/q;)J
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u0005H\u0016\u00a8\u0006\t"
    }
    d2 = {
        "com/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$prBgWordEventCallback$1",
        "Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative$OnPrBgWordEventCallback;",
        "call",
        "",
        "forPosition",
        "",
        "prBgWords",
        "Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;",
        "deadline",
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


# instance fields
.field final synthetic $prBgWordCallback:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Long;",
            "Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/q<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Lcom/apple/android/music/ttml/javanative/model/LyricsWordVector;",
            "-",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$prBgWordEventCallback$1;->$prBgWordCallback:Loi/q;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative$OnPrBgWordEventCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public call(JLcom/apple/android/music/ttml/javanative/model/LyricsWordVector;J)V
    .locals 1

    .line 1
    const-string v0, "prBgWords"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/ttml/SongInfoTimeProcessor$processEvents$prBgWordEventCallback$1;->$prBgWordCallback:Loi/q;

    .line 7
    .line 8
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-interface {p0, p1, p3, p2}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    return-void
.end method
