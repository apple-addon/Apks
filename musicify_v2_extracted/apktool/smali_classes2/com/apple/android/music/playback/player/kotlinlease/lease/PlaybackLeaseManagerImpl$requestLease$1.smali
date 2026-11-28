.class final Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->requestLease(Ljava/lang/String;)Z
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
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl$requestLease$1"
    f = "PlaybackLeaseManagerImpl.kt"
    l = {
        0x118
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)Z"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $result:LNj/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LNj/r<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $storeId:Ljava/lang/String;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;


# direct methods
.method public constructor <init>(Ljava/lang/String;LNj/r;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LNj/r<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->$storeId:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->$result:LNj/r;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->this$0:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->$storeId:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->$result:LNj/r;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->this$0:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;-><init>(Ljava/lang/String;LNj/r;Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    if-ne v1, v3, :cond_0

    .line 10
    .line 11
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :try_start_1
    iget-object p1, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->$result:LNj/r;

    .line 27
    .line 28
    iput v3, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->label:I

    .line 29
    .line 30
    invoke-interface {p1, p0}, LNj/N;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-ne p1, v0, :cond_2

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    sget-object v0, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl;->Companion:Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationImpl$Companion;->getInstance()Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-interface {v0}, Lcom/apple/android/music/playback/configurations/PlaybackStoreConfiguration;->fairplaySubscriptionStatus()I

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl$requestLease$1;->this$0:Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;

    .line 53
    .line 54
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;->access$notifyLeaseAcquisitionState(Lcom/apple/android/music/playback/player/kotlinlease/lease/PlaybackLeaseManagerImpl;Z)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 55
    .line 56
    .line 57
    move v2, p1

    .line 58
    :catch_0
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
.end method
