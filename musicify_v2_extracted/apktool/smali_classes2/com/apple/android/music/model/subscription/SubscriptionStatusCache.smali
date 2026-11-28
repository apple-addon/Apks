.class public final Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;,
        Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u00c7\u0002\u0018\u00002\u00020\u0001:\u0001%B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J.\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008H\u0082@\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\"\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0008H\u0082@\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J&\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008H\u0086@\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010!R\u0014\u0010$\u001a\u00020\u00178BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010#\u00a8\u0006&"
    }
    d2 = {
        "Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;",
        "",
        "<init>",
        "()V",
        "Llb/b;",
        "storeApi",
        "Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;",
        "source",
        "",
        "forceServerRefresh",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        "getSubscriptionStatusInternal",
        "(Llb/b;Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "fetchFromServer",
        "(Llb/b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "resetCache",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getSubscriptionStatus",
        "(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "",
        "DEFAULT_REFRESH_INTERVAL",
        "I",
        "cachedStatus",
        "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
        "",
        "lastCheckTimeSeconds",
        "J",
        "LZj/a;",
        "mutex",
        "LZj/a;",
        "getBAG_REFRESH_INTERVAL",
        "()I",
        "BAG_REFRESH_INTERVAL",
        "SubscriptionStatusSource",
        "app_fuseRelease"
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
.field public static final $stable:I

.field private static final DEFAULT_REFRESH_INTERVAL:I = 0x15180

.field public static final INSTANCE:Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;

.field private static final TAG:Ljava/lang/String; = "SubscriptionStatusCache"

.field private static cachedStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

.field private static lastCheckTimeSeconds:J

.field private static final mutex:LZj/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->INSTANCE:Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;

    .line 7
    .line 8
    invoke-static {}, LZj/d;->a()LZj/c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->mutex:LZj/a;

    .line 13
    .line 14
    const/16 v0, 0x8

    .line 15
    .line 16
    sput v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->$stable:I

    .line 17
    .line 18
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

.method public static final synthetic access$fetchFromServer(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;Llb/b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->fetchFromServer(Llb/b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getSubscriptionStatusInternal(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;Llb/b;Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->getSubscriptionStatusInternal(Llb/b;Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final fetchFromServer(Llb/b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llb/b;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p1, p3, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$fetchFromServer$1;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p3

    .line 6
    check-cast p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$fetchFromServer$1;

    .line 7
    .line 8
    iget v0, p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$fetchFromServer$1;->label:I

    .line 9
    .line 10
    const/high16 v1, -0x80000000

    .line 11
    .line 12
    and-int v2, v0, v1

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    sub-int/2addr v0, v1

    .line 17
    iput v0, p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$fetchFromServer$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$fetchFromServer$1;

    .line 21
    .line 22
    invoke-direct {p1, p0, p3}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$fetchFromServer$1;-><init>(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$fetchFromServer$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v0, p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$fetchFromServer$1;->label:I

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    if-eq v0, v3, :cond_2

    .line 37
    .line 38
    if-ne v0, v1, :cond_1

    .line 39
    .line 40
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_3

    .line 44
    :catch_0
    move-exception p0

    .line 45
    goto :goto_4

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    :try_start_1
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    if-eqz p2, :cond_5

    .line 62
    .line 63
    :try_start_2
    iput v3, p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$fetchFromServer$1;->label:I

    .line 64
    .line 65
    new-instance p0, Lzb/n;

    .line 66
    .line 67
    invoke-direct {p0, v3, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p0, p1}, LPb/e;->b(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-ne p0, p3, :cond_4

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_4
    :goto_1
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_5
    iput v1, p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$fetchFromServer$1;->label:I

    .line 81
    .line 82
    new-instance p0, Lzb/m;

    .line 83
    .line 84
    invoke-direct {p0, v3, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 85
    .line 86
    .line 87
    invoke-static {p0, p1}, LPb/e;->b(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    if-ne p0, p3, :cond_6

    .line 92
    .line 93
    :goto_2
    return-object p3

    .line 94
    :cond_6
    :goto_3
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 95
    .line 96
    return-object p0

    .line 97
    :goto_4
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    return-object v2
.end method

.method private final getBAG_REFRESH_INTERVAL()I
    .locals 0

    .line 1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getSubscriptionStatusRefreshIntervalInSeconds()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const p0, 0x15180

    .line 13
    .line 14
    .line 15
    return p0
.end method

.method public static synthetic getSubscriptionStatus$default(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;->SUBSCRIPTION_STATUS_FROM_CACHE:Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 8
    .line 9
    if-eqz p4, :cond_1

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->getSubscriptionStatus(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private final getSubscriptionStatusInternal(Llb/b;Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llb/b;",
            "Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;-><init>(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->label:I

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    const/4 v3, 0x3

    .line 33
    const/4 v4, 0x2

    .line 34
    const/4 v5, 0x1

    .line 35
    const/4 v6, 0x0

    .line 36
    if-eqz v1, :cond_5

    .line 37
    .line 38
    if-eq v1, v5, :cond_4

    .line 39
    .line 40
    if-eq v1, v4, :cond_3

    .line 41
    .line 42
    if-eq v1, v3, :cond_2

    .line 43
    .line 44
    if-ne v1, v2, :cond_1

    .line 45
    .line 46
    iget-wide p1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->J$0:J

    .line 47
    .line 48
    iget-object p3, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$0:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p3, LZj/a;

    .line 51
    .line 52
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    goto/16 :goto_4

    .line 56
    .line 57
    :catchall_0
    move-exception p0

    .line 58
    goto/16 :goto_9

    .line 59
    .line 60
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0

    .line 68
    :cond_2
    iget-wide p1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->J$0:J

    .line 69
    .line 70
    iget-object p3, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$0:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p3, LZj/a;

    .line 73
    .line 74
    :try_start_1
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    .line 76
    .line 77
    goto/16 :goto_7

    .line 78
    .line 79
    :cond_3
    iget-wide p1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->J$0:J

    .line 80
    .line 81
    iget-object p3, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$0:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast p3, LZj/a;

    .line 84
    .line 85
    :try_start_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 86
    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_4
    iget-boolean p3, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->Z$0:Z

    .line 90
    .line 91
    iget-object p1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$2:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast p1, LZj/a;

    .line 94
    .line 95
    iget-object p2, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$1:Ljava/lang/Object;

    .line 96
    .line 97
    check-cast p2, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;

    .line 98
    .line 99
    iget-object v1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$0:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v1, Llb/b;

    .line 102
    .line 103
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    move-object p0, p1

    .line 107
    move-object p1, v1

    .line 108
    goto :goto_1

    .line 109
    :cond_5
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    sget-object p0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->mutex:LZj/a;

    .line 113
    .line 114
    iput-object p1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$0:Ljava/lang/Object;

    .line 115
    .line 116
    iput-object p2, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$1:Ljava/lang/Object;

    .line 117
    .line 118
    iput-object p0, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$2:Ljava/lang/Object;

    .line 119
    .line 120
    iput-boolean p3, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->Z$0:Z

    .line 121
    .line 122
    iput v5, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->label:I

    .line 123
    .line 124
    invoke-interface {p0, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    if-ne v1, p4, :cond_6

    .line 129
    .line 130
    goto/16 :goto_6

    .line 131
    .line 132
    :cond_6
    :goto_1
    :try_start_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 133
    .line 134
    .line 135
    move-result-wide v7

    .line 136
    const/16 v1, 0x3e8

    .line 137
    .line 138
    int-to-long v9, v1

    .line 139
    div-long/2addr v7, v9

    .line 140
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    sget-object v1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->cachedStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 144
    .line 145
    if-nez v1, :cond_9

    .line 146
    .line 147
    sget-object p2, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->INSTANCE:Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;

    .line 148
    .line 149
    iput-object p0, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$0:Ljava/lang/Object;

    .line 150
    .line 151
    iput-object v6, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$1:Ljava/lang/Object;

    .line 152
    .line 153
    iput-object v6, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$2:Ljava/lang/Object;

    .line 154
    .line 155
    iput-wide v7, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->J$0:J

    .line 156
    .line 157
    iput v4, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->label:I

    .line 158
    .line 159
    invoke-direct {p2, p1, p3, v0}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->fetchFromServer(Llb/b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 163
    if-ne p1, p4, :cond_7

    .line 164
    .line 165
    goto/16 :goto_6

    .line 166
    .line 167
    :cond_7
    move-object p3, p0

    .line 168
    move-object p0, p1

    .line 169
    move-wide p1, v7

    .line 170
    :goto_2
    :try_start_4
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 171
    .line 172
    if-eqz p0, :cond_8

    .line 173
    .line 174
    sput-object p0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->cachedStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 175
    .line 176
    sput-wide p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->lastCheckTimeSeconds:J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_8
    move-object p0, v6

    .line 180
    :goto_3
    invoke-interface {p3, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    return-object p0

    .line 184
    :catchall_1
    move-exception p1

    .line 185
    move-object p3, p0

    .line 186
    move-object p0, p1

    .line 187
    goto/16 :goto_9

    .line 188
    .line 189
    :cond_9
    :try_start_5
    sget-object v1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 190
    .line 191
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 192
    .line 193
    .line 194
    move-result p2

    .line 195
    aget p2, v1, p2

    .line 196
    .line 197
    if-eq p2, v5, :cond_d

    .line 198
    .line 199
    if-ne p2, v4, :cond_c

    .line 200
    .line 201
    sget-object p2, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->INSTANCE:Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;

    .line 202
    .line 203
    iput-object p0, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$0:Ljava/lang/Object;

    .line 204
    .line 205
    iput-object v6, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$1:Ljava/lang/Object;

    .line 206
    .line 207
    iput-object v6, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$2:Ljava/lang/Object;

    .line 208
    .line 209
    iput-wide v7, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->J$0:J

    .line 210
    .line 211
    iput v2, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->label:I

    .line 212
    .line 213
    invoke-direct {p2, p1, p3, v0}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->fetchFromServer(Llb/b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 217
    if-ne p1, p4, :cond_a

    .line 218
    .line 219
    goto :goto_6

    .line 220
    :cond_a
    move-object p3, p0

    .line 221
    move-object p0, p1

    .line 222
    move-wide p1, v7

    .line 223
    :goto_4
    :try_start_6
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 224
    .line 225
    if-eqz p0, :cond_b

    .line 226
    .line 227
    sput-object p0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->cachedStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 228
    .line 229
    sput-wide p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->lastCheckTimeSeconds:J

    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_b
    sget-object p0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->cachedStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 233
    .line 234
    :goto_5
    invoke-interface {p3, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    return-object p0

    .line 238
    :cond_c
    :try_start_7
    new-instance p1, Lai/n;

    .line 239
    .line 240
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 241
    .line 242
    .line 243
    throw p1

    .line 244
    :cond_d
    sget-wide v1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->lastCheckTimeSeconds:J

    .line 245
    .line 246
    sub-long v1, v7, v1

    .line 247
    .line 248
    sget-object p2, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->INSTANCE:Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;

    .line 249
    .line 250
    invoke-direct {p2}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->getBAG_REFRESH_INTERVAL()I

    .line 251
    .line 252
    .line 253
    move-result v4

    .line 254
    int-to-long v4, v4

    .line 255
    cmp-long v1, v1, v4

    .line 256
    .line 257
    if-ltz v1, :cond_10

    .line 258
    .line 259
    iput-object p0, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$0:Ljava/lang/Object;

    .line 260
    .line 261
    iput-object v6, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$1:Ljava/lang/Object;

    .line 262
    .line 263
    iput-object v6, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->L$2:Ljava/lang/Object;

    .line 264
    .line 265
    iput-wide v7, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->J$0:J

    .line 266
    .line 267
    iput v3, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$getSubscriptionStatusInternal$1;->label:I

    .line 268
    .line 269
    invoke-direct {p2, p1, p3, v0}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->fetchFromServer(Llb/b;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 273
    if-ne p1, p4, :cond_e

    .line 274
    .line 275
    :goto_6
    return-object p4

    .line 276
    :cond_e
    move-object p3, p0

    .line 277
    move-object p0, p1

    .line 278
    move-wide p1, v7

    .line 279
    :goto_7
    :try_start_8
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 280
    .line 281
    if-eqz p0, :cond_f

    .line 282
    .line 283
    sput-object p0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->cachedStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 284
    .line 285
    sput-wide p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->lastCheckTimeSeconds:J

    .line 286
    .line 287
    goto :goto_8

    .line 288
    :cond_f
    sget-object p0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->cachedStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 289
    .line 290
    :goto_8
    invoke-interface {p3, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    return-object p0

    .line 294
    :cond_10
    :try_start_9
    sget-object p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->cachedStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 295
    .line 296
    invoke-interface {p0, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 297
    .line 298
    .line 299
    return-object p1

    .line 300
    :goto_9
    invoke-interface {p3, v6}, LZj/a;->b(Ljava/lang/Object;)V

    .line 301
    .line 302
    .line 303
    throw p0
.end method

.method public static synthetic getSubscriptionStatusInternal$default(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;Llb/b;Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    sget-object p2, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;->SUBSCRIPTION_STATUS_FROM_CACHE:Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x4

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    const/4 p3, 0x0

    .line 12
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->getSubscriptionStatusInternal(Llb/b;Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method


# virtual methods
.method public final getSubscriptionStatus(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0, p1, p2, p3}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->getSubscriptionStatusInternal(Llb/b;Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$SubscriptionStatusSource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final resetCache(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$resetCache$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$resetCache$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$resetCache$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$resetCache$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$resetCache$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$resetCache$1;-><init>(Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$resetCache$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$resetCache$1;->label:I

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
    iget-object p1, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$resetCache$1;->L$0:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p1, LZj/a;

    .line 39
    .line 40
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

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
    sget-object p0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->mutex:LZj/a;

    .line 56
    .line 57
    iput-object p0, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$resetCache$1;->L$0:Ljava/lang/Object;

    .line 58
    .line 59
    iput v2, v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache$resetCache$1;->label:I

    .line 60
    .line 61
    invoke-interface {p0, v0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-ne v0, p1, :cond_3

    .line 66
    .line 67
    return-object p1

    .line 68
    :cond_3
    move-object p1, p0

    .line 69
    :goto_1
    const/4 p0, 0x0

    .line 70
    :try_start_0
    sput-object p0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->cachedStatus:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 71
    .line 72
    const-wide/16 v0, 0x0

    .line 73
    .line 74
    sput-wide v0, Lcom/apple/android/music/model/subscription/SubscriptionStatusCache;->lastCheckTimeSeconds:J

    .line 75
    .line 76
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    .line 78
    invoke-interface {p1, p0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    return-object v0

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    invoke-interface {p1, p0}, LZj/a;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    throw v0
.end method
