.class public final Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0008\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0002\u0010\u0007J\u0006\u0010\u0008\u001a\u00020\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\tH\u0086@\u00a2\u0006\u0002\u0010\u0007J\u0006\u0010\u000b\u001a\u00020\u000cJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0086@\u00a2\u0006\u0002\u0010\u0007J\u001a\u0010\u000e\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u00010\u0010J\"\u0010\u0011\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u00010\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;",
        "",
        "<init>",
        "()V",
        "getPostFrequency",
        "",
        "getPostFrequencyKT",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "shouldPostAllPlayStartEvents",
        "",
        "shouldPostAllPlayStartEventsKT",
        "getFeedRequestPostUrl",
        "",
        "getFeedRequestPostUrlKT",
        "sendEventData",
        "eventData",
        "",
        "sendEventDataKT",
        "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Companion",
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
.field public static final Companion:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$Companion;

.field private static final DEFAULT_POST_FREQUENCY_MS:J = 0x15f90L

.field private static final FEED_REQUEST_POST_URL_KEY:Ljava/lang/String; = "play-activity-feed-request-post-url"

.field private static final POST_ALL_PLAY_STARTS_KEY:Ljava/lang/String; = "play-activity-feed-post-all-play-starts"

.field private static final POST_FREQUENCY_KEY:Ljava/lang/String; = "play-activity-feed-post-frequency"

.field private static final TAG:Ljava/lang/String; = "SVPlayActivityEventRecorder"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;->Companion:Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getFeedRequestPostUrl()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 9
    .line 10
    sget-object v0, LXj/b;->b:LXj/b;

    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getFeedRequestPostUrl$1;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getFeedRequestPostUrl$1;-><init>(Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Ljava/lang/String;

    .line 23
    .line 24
    if-nez p0, :cond_0

    .line 25
    .line 26
    const-string p0, ""

    .line 27
    .line 28
    :cond_0
    return-object p0
.end method

.method public final getFeedRequestPostUrlKT(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getFeedRequestPostUrlKT$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getFeedRequestPostUrlKT$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getFeedRequestPostUrlKT$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getFeedRequestPostUrlKT$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getFeedRequestPostUrlKT$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getFeedRequestPostUrlKT$1;-><init>(Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getFeedRequestPostUrlKT$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getFeedRequestPostUrlKT$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-ne v1, v3, :cond_1

    .line 36
    .line 37
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    iput v3, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getFeedRequestPostUrlKT$1;->label:I

    .line 57
    .line 58
    const/4 v1, 0x3

    .line 59
    invoke-static {p0, v2, v0, v1}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-ne p0, p1, :cond_3

    .line 64
    .line 65
    return-object p1

    .line 66
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/storeapi/model/Bag;

    .line 67
    .line 68
    const-string p1, ""

    .line 69
    .line 70
    const-string v0, "play-activity-feed-request-post-url"

    .line 71
    .line 72
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    check-cast p0, Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 77
    .line 78
    return-object p0

    .line 79
    :catch_0
    return-object v2
.end method

.method public final getPostFrequency()J
    .locals 3

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 9
    .line 10
    sget-object v0, LXj/b;->b:LXj/b;

    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequency$1;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequency$1;-><init>(Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Ljava/lang/Number;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    return-wide v0
.end method

.method public final getPostFrequencyKT(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Long;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequencyKT$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequencyKT$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequencyKT$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequencyKT$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequencyKT$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequencyKT$1;-><init>(Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequencyKT$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequencyKT$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-wide v0, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequencyKT$1;->J$0:J

    .line 37
    .line 38
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catch_0
    move-exception p0

    .line 43
    goto :goto_3

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    const-wide/32 v3, 0x15f90

    .line 56
    .line 57
    .line 58
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    iput-wide v3, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequencyKT$1;->J$0:J

    .line 63
    .line 64
    iput v2, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$getPostFrequencyKT$1;->label:I

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    const/4 v2, 0x3

    .line 68
    invoke-static {p0, v1, v0, v2}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 72
    if-ne p0, p1, :cond_3

    .line 73
    .line 74
    return-object p1

    .line 75
    :cond_3
    move-wide v0, v3

    .line 76
    :goto_1
    :try_start_2
    check-cast p0, Lcom/apple/android/music/storeapi/model/Bag;

    .line 77
    .line 78
    new-instance p1, Ljava/lang/Double;

    .line 79
    .line 80
    const-wide/16 v2, 0x0

    .line 81
    .line 82
    invoke-direct {p1, v2, v3}, Ljava/lang/Double;-><init>(D)V

    .line 83
    .line 84
    .line 85
    const-string v2, "play-activity-feed-post-frequency"

    .line 86
    .line 87
    invoke-virtual {p0, p1, v2}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    check-cast p0, Ljava/lang/Number;

    .line 92
    .line 93
    invoke-virtual {p0}, Ljava/lang/Number;->doubleValue()D

    .line 94
    .line 95
    .line 96
    move-result-wide p0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 97
    double-to-long p0, p0

    .line 98
    const-wide/16 v0, 0x3e8

    .line 99
    .line 100
    mul-long/2addr p0, v0

    .line 101
    goto :goto_4

    .line 102
    :goto_2
    move-wide v0, v3

    .line 103
    goto :goto_3

    .line 104
    :catch_1
    move-exception p0

    .line 105
    goto :goto_2

    .line 106
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-wide p0, v0

    .line 110
    :goto_4
    new-instance v0, Ljava/lang/Long;

    .line 111
    .line 112
    invoke-direct {v0, p0, p1}, Ljava/lang/Long;-><init>(J)V

    .line 113
    .line 114
    .line 115
    return-object v0
.end method

.method public final sendEventData(Ljava/util/Map;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "eventData"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 14
    .line 15
    sget-object v0, LXj/b;->b:LXj/b;

    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventData$1;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventData$1;-><init>(Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    return p0
.end method

.method public final sendEventDataKT(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    new-instance v1, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p1, p0, v2}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$sendEventDataKT$2;-><init>(Ljava/util/Map;Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p2}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final shouldPostAllPlayStartEvents()Z
    .locals 3

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 9
    .line 10
    sget-object v0, LXj/b;->b:LXj/b;

    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$shouldPostAllPlayStartEvents$1;-><init>(Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;Lkotlin/coroutines/Continuation;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    check-cast p0, Ljava/lang/Boolean;

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
.end method

.method public final shouldPostAllPlayStartEventsKT(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1;-><init>(Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-ne v1, v3, :cond_1

    .line 36
    .line 37
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 42
    .line 43
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    iput v3, v0, Lcom/apple/android/music/playback/player/recorder/PlayActivityEventRecorder$shouldPostAllPlayStartEventsKT$1;->label:I

    .line 57
    .line 58
    const/4 v1, 0x3

    .line 59
    invoke-static {p0, v2, v0, v1}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-ne p0, p1, :cond_3

    .line 64
    .line 65
    return-object p1

    .line 66
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/storeapi/model/Bag;

    .line 67
    .line 68
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 69
    .line 70
    const-string v0, "play-activity-feed-post-all-play-starts"

    .line 71
    .line 72
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/storeapi/model/Bag;->valueFromPath(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    check-cast p0, Ljava/lang/Boolean;

    .line 77
    .line 78
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 79
    .line 80
    .line 81
    return-object p0

    .line 82
    :catch_0
    return-object v2
.end method
