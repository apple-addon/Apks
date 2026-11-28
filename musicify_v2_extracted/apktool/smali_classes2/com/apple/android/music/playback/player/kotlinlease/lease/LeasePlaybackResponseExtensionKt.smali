.class public final Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponseExtensionKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Ltb/f;",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
        "toLeasePlaybackResponse",
        "(Ltb/f;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "SV_MediaPlayback_fuseRelease"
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
.field private static final TAG:Ljava/lang/String; = "LeasePlaybackResponse"


# direct methods
.method public static final toLeasePlaybackResponse(Ltb/f;)Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltb/f<",
            "+",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;)",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 7
    .line 8
    invoke-static {p0}, LPb/e;->d(Lcom/apple/android/music/storeapi/modelprivate/Response;)Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 13
    .line 14
    .line 15
    invoke-static {p0}, Lcom/apple/android/music/playback/util/SerializationUtils;->serializeStringObjectMap(Ljava/util/Map;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    :try_start_0
    sget-object v0, Lgk/c;->d:Lgk/c$a;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    sget-object v1, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;->Companion:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$Companion;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse$Companion;->serializer()Lbk/c;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    move-object v0, p0

    .line 35
    check-cast v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;

    .line 36
    .line 37
    check-cast p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeasePlaybackResponse;
    :try_end_0
    .catch Lbk/i; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    return-object p0

    .line 40
    :catch_0
    const/4 p0, 0x0

    .line 41
    return-object p0
.end method
