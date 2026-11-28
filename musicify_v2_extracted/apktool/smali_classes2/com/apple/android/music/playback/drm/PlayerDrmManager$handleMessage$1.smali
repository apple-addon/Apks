.class final Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/drm/PlayerDrmManager;->handleMessage(Landroid/os/Message;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.playback.drm.PlayerDrmManager$handleMessage$1"
    f = "PlayerDrmManager.kt"
    l = {
        0x82
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field label:I

.field final synthetic this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/drm/PlayerDrmManager;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;-><init>(Lcom/apple/android/music/playback/drm/PlayerDrmManager;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    :try_start_1
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getPlaybackStoreConfiguration$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput v2, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;->label:I

    .line 34
    .line 35
    invoke-interface {p1, p0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->awaitConfigurationReady(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-ne p1, v0, :cond_2

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 43
    .line 44
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$populateAssetUrlsFromStoreConfiguration(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 49
    .line 50
    invoke-static {v0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getTAG$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getDrmHandler$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)Landroid/os/Handler;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget-object p0, p0, Lcom/apple/android/music/playback/drm/PlayerDrmManager$handleMessage$1;->this$0:Lcom/apple/android/music/playback/drm/PlayerDrmManager;

    .line 63
    .line 64
    invoke-static {p0}, Lcom/apple/android/music/playback/drm/PlayerDrmManager;->access$getMESSAGE_INITIALIZE$p(Lcom/apple/android/music/playback/drm/PlayerDrmManager;)I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    invoke-virtual {p1, p0}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p0}, Landroid/os/Message;->sendToTarget()V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0
.end method
