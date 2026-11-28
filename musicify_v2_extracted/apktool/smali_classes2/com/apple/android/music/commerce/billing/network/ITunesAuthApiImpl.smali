.class public final Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/commerce/billing/network/ITunesAuthApi;
.implements LG7/b$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00016B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u000c0\u000fH\u0082@\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J&\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u000c2\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u000cH\u0096@\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ-\u0010!\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u001c2\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010#\u001a\u0004\u0008$\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010&R\u0018\u0010\'\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u001c\u0010.\u001a\n -*\u0004\u0018\u00010,0,8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00105\u00a8\u00067"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;",
        "Lcom/apple/android/music/commerce/billing/network/ITunesAuthApi;",
        "LG7/b$a;",
        "Landroid/content/Context;",
        "context",
        "LB9/a;",
        "tokenProvider",
        "<init>",
        "(Landroid/content/Context;LB9/a;)V",
        "",
        "getDSID",
        "()J",
        "",
        "getUserAgent",
        "()Ljava/lang/String;",
        "",
        "getCommonHeaders",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "clientId",
        "scope",
        "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;",
        "getBabyToken",
        "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "httpStatusCode",
        "",
        "shouldRetryApiCall",
        "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "T",
        "Ljava/lang/Class;",
        "cls",
        "LJ7/a;",
        "exception",
        "responseFromException",
        "(Ljava/lang/Class;LJ7/a;)Ljava/lang/Object;",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "LB9/a;",
        "userAgent",
        "Ljava/lang/String;",
        "LG7/b;",
        "api",
        "LG7/b;",
        "Ljava/util/concurrent/ExecutorService;",
        "kotlin.jvm.PlatformType",
        "executorService",
        "Ljava/util/concurrent/ExecutorService;",
        "Lw9/b;",
        "cookieJar",
        "Lw9/b;",
        "Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;",
        "iTunesAuthApi",
        "Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;",
        "Companion",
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

.field public static final Companion:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$Companion;

.field private static final NUMBER_OF_THREADS:I = 0x2

.field private static final TAG:Ljava/lang/String; = "ITunesAuthApi"


# instance fields
.field private api:LG7/b;

.field private final context:Landroid/content/Context;

.field private final cookieJar:Lw9/b;

.field private final executorService:Ljava/util/concurrent/ExecutorService;

.field private final iTunesAuthApi:Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;

.field private final tokenProvider:LB9/a;

.field private userAgent:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->Companion:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->$stable:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LB9/a;)V
    .locals 6

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "tokenProvider"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->context:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->tokenProvider:LB9/a;

    .line 17
    .line 18
    new-instance p1, LG7/b;

    .line 19
    .line 20
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 21
    .line 22
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-direct {p1, p2, p0}, LG7/b;-><init>(Landroid/content/Context;Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->api:LG7/b;

    .line 30
    .line 31
    const/4 p1, 0x2

    .line 32
    invoke-static {p1}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->executorService:Ljava/util/concurrent/ExecutorService;

    .line 37
    .line 38
    new-instance v3, Lw9/b;

    .line 39
    .line 40
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v3, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->cookieJar:Lw9/b;

    .line 44
    .line 45
    new-instance p1, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;

    .line 46
    .line 47
    new-instance v0, Ly9/k;

    .line 48
    .line 49
    const/4 v2, 0x0

    .line 50
    const/4 v4, 0x0

    .line 51
    const/4 v1, 0x0

    .line 52
    const/16 v5, 0xf7

    .line 53
    .line 54
    invoke-direct/range {v0 .. v5}, Ly9/k;-><init>(Ljava/lang/String;ZLw9/b;Ljk/c;I)V

    .line 55
    .line 56
    .line 57
    invoke-direct {p1, v0}, Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;-><init>(Ly9/k;)V

    .line 58
    .line 59
    .line 60
    iput-object p1, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->iTunesAuthApi:Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;

    .line 61
    .line 62
    return-void
.end method

.method public static final synthetic access$getCommonHeaders(Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->getCommonHeaders(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getITunesAuthApi$p(Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;)Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->iTunesAuthApi:Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;

    .line 2
    .line 3
    return-object p0
.end method

.method private final getCommonHeaders(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;-><init>(Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;->L$1:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Ljava/lang/String;

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;->L$0:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Ljava/util/HashMap;

    .line 43
    .line 44
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    new-instance p1, Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->getDSID()J

    .line 65
    .line 66
    .line 67
    move-result-wide v4

    .line 68
    const-string v2, "X-Dsid"

    .line 69
    .line 70
    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    invoke-virtual {p1, v2, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    invoke-direct {p0}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->getUserAgent()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    if-eqz v2, :cond_3

    .line 82
    .line 83
    const-string v6, "User-Agent"

    .line 84
    .line 85
    invoke-virtual {p1, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    :cond_3
    :try_start_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    invoke-virtual {v6}, Llb/b;->k()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    const-string v7, "X-Apple-Store-Front"

    .line 97
    .line 98
    invoke-virtual {p1, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 99
    .line 100
    .line 101
    :catch_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->tokenProvider:LB9/a;

    .line 102
    .line 103
    iput-object p1, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;->L$0:Ljava/lang/Object;

    .line 104
    .line 105
    iput-object v2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;->L$1:Ljava/lang/Object;

    .line 106
    .line 107
    iput-wide v4, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;->J$0:J

    .line 108
    .line 109
    iput v3, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getCommonHeaders$1;->label:I

    .line 110
    .line 111
    invoke-interface {p0, v0}, LB9/a;->b(Lgi/c;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-ne p0, v1, :cond_4

    .line 116
    .line 117
    return-object v1

    .line 118
    :cond_4
    move-object v8, p1

    .line 119
    move-object p1, p0

    .line 120
    move-object p0, v8

    .line 121
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    const-string v1, "Bearer "

    .line 124
    .line 125
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    const-string v0, "Authorization"

    .line 136
    .line 137
    invoke-interface {p0, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    return-object p0
.end method

.method private final getDSID()J
    .locals 2

    .line 1
    invoke-static {}, LJ3/F;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method private final getUserAgent()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->userAgent:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Llb/a;->j()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->userAgent:Ljava/lang/String;

    .line 13
    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->userAgent:Ljava/lang/String;

    .line 15
    .line 16
    return-object p0
.end method


# virtual methods
.method public getBabyToken(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;-><init>(Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x4

    .line 32
    const/4 v4, 0x3

    .line 33
    const/4 v5, 0x2

    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v7, 0x0

    .line 36
    const/4 v8, 0x1

    .line 37
    if-eqz v2, :cond_5

    .line 38
    .line 39
    if-eq v2, v8, :cond_4

    .line 40
    .line 41
    if-eq v2, v5, :cond_3

    .line 42
    .line 43
    if-eq v2, v4, :cond_2

    .line 44
    .line 45
    if-ne v2, v3, :cond_1

    .line 46
    .line 47
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$4:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p0, LJ7/a;

    .line 50
    .line 51
    iget-object p1, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$3:Ljava/lang/Object;

    .line 52
    .line 53
    iget-object p2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p2, Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;

    .line 56
    .line 57
    iget-object v2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v2, Loi/l;

    .line 60
    .line 61
    iget-object v9, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v9, LG7/b;

    .line 64
    .line 65
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto/16 :goto_6

    .line 69
    .line 70
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 71
    .line 72
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 73
    .line 74
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0

    .line 78
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$4:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p0, LJ7/d;

    .line 81
    .line 82
    iget-object p1, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$3:Ljava/lang/Object;

    .line 83
    .line 84
    iget-object p2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast p2, Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;

    .line 87
    .line 88
    iget-object v2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v2, Loi/l;

    .line 91
    .line 92
    iget-object v9, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v9, LG7/b;

    .line 95
    .line 96
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    goto/16 :goto_9

    .line 100
    .line 101
    :cond_3
    iget-object p0, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$4:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast p0, LAk/n;

    .line 104
    .line 105
    iget-object p1, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$3:Ljava/lang/Object;

    .line 106
    .line 107
    iget-object p2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast p2, Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;

    .line 110
    .line 111
    iget-object v2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v2, Loi/l;

    .line 114
    .line 115
    iget-object v9, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v9, LG7/b;

    .line 118
    .line 119
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    goto/16 :goto_c

    .line 123
    .line 124
    :cond_4
    iget p0, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->I$0:I

    .line 125
    .line 126
    iget-object p1, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$3:Ljava/lang/Object;

    .line 127
    .line 128
    iget-object p2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast p2, Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;

    .line 131
    .line 132
    iget-object v2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v2, Loi/l;

    .line 135
    .line 136
    iget-object v9, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v9, LG7/b;

    .line 139
    .line 140
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LAk/n; {:try_start_0 .. :try_end_0} :catch_5
    .catch LJ7/d; {:try_start_0 .. :try_end_0} :catch_4
    .catch LJ7/a; {:try_start_0 .. :try_end_0} :catch_3
    .catch Landroid/accounts/NetworkErrorException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/net/ConnectException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 141
    .line 142
    .line 143
    goto :goto_1

    .line 144
    :catch_0
    move-exception p0

    .line 145
    goto/16 :goto_2

    .line 146
    .line 147
    :catch_1
    move-exception p0

    .line 148
    goto/16 :goto_3

    .line 149
    .line 150
    :catch_2
    move-exception p0

    .line 151
    goto/16 :goto_4

    .line 152
    .line 153
    :catch_3
    move-exception p3

    .line 154
    move-object v11, p1

    .line 155
    move p1, p0

    .line 156
    move-object p0, p3

    .line 157
    move-object p3, p2

    .line 158
    move-object p2, v11

    .line 159
    goto :goto_5

    .line 160
    :catch_4
    move-exception p3

    .line 161
    move-object v11, p1

    .line 162
    move p1, p0

    .line 163
    move-object p0, p3

    .line 164
    move-object p3, p2

    .line 165
    move-object p2, v11

    .line 166
    goto/16 :goto_8

    .line 167
    .line 168
    :catch_5
    move-exception p3

    .line 169
    move-object v11, p1

    .line 170
    move p1, p0

    .line 171
    move-object p0, p3

    .line 172
    move-object p3, p2

    .line 173
    move-object p2, v11

    .line 174
    goto/16 :goto_a

    .line 175
    .line 176
    :cond_5
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 180
    .line 181
    .line 182
    move-result-object p3

    .line 183
    invoke-virtual {p3}, Llb/b;->k()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    iget-object p3, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->api:LG7/b;

    .line 187
    .line 188
    new-instance v2, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;

    .line 189
    .line 190
    invoke-direct {v2, p0, p1, p2, v6}, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$2;-><init>(Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 191
    .line 192
    .line 193
    sget-object p0, Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;->INSTANCE:Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;

    .line 194
    .line 195
    move-object p2, p0

    .line 196
    move-object v9, p3

    .line 197
    move-object p1, v6

    .line 198
    move p0, v7

    .line 199
    :cond_6
    :try_start_1
    iput-object v9, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 200
    .line 201
    iput-object v2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 202
    .line 203
    iput-object p2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 204
    .line 205
    iput-object p1, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$3:Ljava/lang/Object;

    .line 206
    .line 207
    iput-object v6, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$4:Ljava/lang/Object;

    .line 208
    .line 209
    iput p0, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->I$0:I

    .line 210
    .line 211
    iput v8, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->label:I

    .line 212
    .line 213
    invoke-interface {v2, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object p3
    :try_end_1
    .catch LAk/n; {:try_start_1 .. :try_end_1} :catch_5
    .catch LJ7/d; {:try_start_1 .. :try_end_1} :catch_4
    .catch LJ7/a; {:try_start_1 .. :try_end_1} :catch_3
    .catch Landroid/accounts/NetworkErrorException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/net/ConnectException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 217
    if-ne p3, v1, :cond_7

    .line 218
    .line 219
    goto/16 :goto_b

    .line 220
    .line 221
    :cond_7
    :goto_1
    move-object p1, p3

    .line 222
    goto/16 :goto_d

    .line 223
    .line 224
    :goto_2
    iget-object p2, v9, LG7/b;->b:Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    goto/16 :goto_e

    .line 230
    .line 231
    :goto_3
    iget-object p2, v9, LG7/b;->b:Ljava/lang/String;

    .line 232
    .line 233
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    goto/16 :goto_e

    .line 237
    .line 238
    :goto_4
    iget-object p2, v9, LG7/b;->b:Ljava/lang/String;

    .line 239
    .line 240
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    goto/16 :goto_e

    .line 244
    .line 245
    :goto_5
    iget-object v10, v9, LG7/b;->b:Ljava/lang/String;

    .line 246
    .line 247
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    if-nez p1, :cond_9

    .line 251
    .line 252
    iput-object v9, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 253
    .line 254
    iput-object v2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 255
    .line 256
    iput-object p3, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 257
    .line 258
    iput-object p2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$3:Ljava/lang/Object;

    .line 259
    .line 260
    iput-object p0, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$4:Ljava/lang/Object;

    .line 261
    .line 262
    iput v3, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->label:I

    .line 263
    .line 264
    iget-object p1, v9, LG7/b;->a:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 265
    .line 266
    invoke-interface {p1, v7, v0}, LG7/b$a;->shouldRetryApiCall(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    if-ne p1, v1, :cond_8

    .line 271
    .line 272
    goto/16 :goto_b

    .line 273
    .line 274
    :cond_8
    move-object v11, p3

    .line 275
    move-object p3, p1

    .line 276
    move-object p1, p2

    .line 277
    move-object p2, v11

    .line 278
    :goto_6
    check-cast p3, Ljava/lang/Boolean;

    .line 279
    .line 280
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 281
    .line 282
    .line 283
    move-result p3

    .line 284
    if-eqz p3, :cond_9

    .line 285
    .line 286
    :goto_7
    move p0, v8

    .line 287
    goto/16 :goto_d

    .line 288
    .line 289
    :cond_9
    iget-object p1, v9, LG7/b;->a:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 290
    .line 291
    const-class p2, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;

    .line 292
    .line 293
    invoke-interface {p1, p2, p0}, LG7/b$a;->responseFromException(Ljava/lang/Class;LJ7/a;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    goto/16 :goto_e

    .line 298
    .line 299
    :goto_8
    iget-object v10, v9, LG7/b;->b:Ljava/lang/String;

    .line 300
    .line 301
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    if-nez p1, :cond_c

    .line 305
    .line 306
    iput-object v9, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 307
    .line 308
    iput-object v2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 309
    .line 310
    iput-object p3, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 311
    .line 312
    iput-object p2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$3:Ljava/lang/Object;

    .line 313
    .line 314
    iput-object p0, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$4:Ljava/lang/Object;

    .line 315
    .line 316
    iput v4, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->label:I

    .line 317
    .line 318
    iget-object p1, v9, LG7/b;->a:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 319
    .line 320
    invoke-interface {p1, v7, v0}, LG7/b$a;->shouldRetryApiCall(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    if-ne p1, v1, :cond_a

    .line 325
    .line 326
    goto :goto_b

    .line 327
    :cond_a
    move-object v11, p3

    .line 328
    move-object p3, p1

    .line 329
    move-object p1, p2

    .line 330
    move-object p2, v11

    .line 331
    :goto_9
    check-cast p3, Ljava/lang/Boolean;

    .line 332
    .line 333
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 334
    .line 335
    .line 336
    move-result p3

    .line 337
    if-eqz p3, :cond_b

    .line 338
    .line 339
    goto :goto_7

    .line 340
    :cond_b
    move-object p3, p2

    .line 341
    :cond_c
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 342
    .line 343
    .line 344
    invoke-virtual {p3, v7}, Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;->createBabyTokenApiResponse(I)Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;

    .line 345
    .line 346
    .line 347
    move-result-object p1

    .line 348
    goto :goto_e

    .line 349
    :goto_a
    iget-object v10, v9, LG7/b;->b:Ljava/lang/String;

    .line 350
    .line 351
    if-nez p1, :cond_f

    .line 352
    .line 353
    iput-object v9, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$0:Ljava/lang/Object;

    .line 354
    .line 355
    iput-object v2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$1:Ljava/lang/Object;

    .line 356
    .line 357
    iput-object p3, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$2:Ljava/lang/Object;

    .line 358
    .line 359
    iput-object p2, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$3:Ljava/lang/Object;

    .line 360
    .line 361
    iput-object p0, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->L$4:Ljava/lang/Object;

    .line 362
    .line 363
    iput v5, v0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl$getBabyToken$1;->label:I

    .line 364
    .line 365
    iget-object p1, v9, LG7/b;->a:Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;

    .line 366
    .line 367
    iget v10, p0, LAk/n;->a:I

    .line 368
    .line 369
    invoke-interface {p1, v10, v0}, LG7/b$a;->shouldRetryApiCall(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object p1

    .line 373
    if-ne p1, v1, :cond_d

    .line 374
    .line 375
    :goto_b
    return-object v1

    .line 376
    :cond_d
    move-object v11, p3

    .line 377
    move-object p3, p1

    .line 378
    move-object p1, p2

    .line 379
    move-object p2, v11

    .line 380
    :goto_c
    check-cast p3, Ljava/lang/Boolean;

    .line 381
    .line 382
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 383
    .line 384
    .line 385
    move-result p3

    .line 386
    if-eqz p3, :cond_e

    .line 387
    .line 388
    goto :goto_7

    .line 389
    :goto_d
    if-eqz p1, :cond_6

    .line 390
    .line 391
    goto :goto_e

    .line 392
    :cond_e
    move-object p3, p2

    .line 393
    :cond_f
    iget p0, p0, LAk/n;->a:I

    .line 394
    .line 395
    invoke-virtual {p3, p0}, Lcom/apple/android/music/commerce/billing/network/ITunesErrorResponseFactory;->createBabyTokenApiResponse(I)Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;

    .line 396
    .line 397
    .line 398
    move-result-object p1

    .line 399
    :goto_e
    return-object p1
.end method

.method public final getContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/billing/network/ITunesAuthApiImpl;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public responseFromException(Ljava/lang/Class;LJ7/a;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "LJ7/a;",
            ")TT;"
        }
    .end annotation

    .line 1
    const-string p0, "cls"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "exception"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const/4 p2, 0x0

    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_0
    sget-object v0, Lx9/d1$a;->a:Lgk/r;

    .line 23
    .line 24
    const-class v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const-string v2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of com.apple.android.music.commerce.billing.network.ITunesAuthApiImpl.responseFromException>"

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$Companion;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$Companion;->serializer()Lbk/c;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const-class v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    sget-object p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;->serializer()Lbk/c;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const-class v1, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;

    .line 63
    .line 64
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    sget-object p1, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;->Companion:Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$Companion;

    .line 71
    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse$Companion;->serializer()Lbk/c;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :goto_0
    :try_start_0
    invoke-virtual {v0, p0}, Lgk/c;->e(Ljava/lang/String;)Lgk/l;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    instance-of v2, v1, Lgk/y;

    .line 84
    .line 85
    if-eqz v2, :cond_3

    .line 86
    .line 87
    new-instance v2, Lgk/y;

    .line 88
    .line 89
    check-cast v1, Ljava/util/Map;

    .line 90
    .line 91
    const-string v3, "responseCode"

    .line 92
    .line 93
    const/4 v4, 0x0

    .line 94
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-static {v4}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    new-instance v5, Lkotlin/Pair;

    .line 103
    .line 104
    invoke-direct {v5, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v1, v5}, Lbi/H;->w(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-direct {v2, v1}, Lgk/y;-><init>(Ljava/util/Map;)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, p1, v2}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    goto :goto_1

    .line 119
    :cond_3
    invoke-virtual {v0, p1, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 123
    :goto_1
    move-object p2, p0

    .line 124
    goto :goto_2

    .line 125
    :catch_0
    :try_start_1
    invoke-virtual {v0, p1, p0}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 129
    goto :goto_1

    .line 130
    :catch_1
    :cond_4
    :goto_2
    return-object p2
.end method

.method public shouldRetryApiCall(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/16 p0, 0x191

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    if-eq p1, p0, :cond_1

    .line 5
    .line 6
    const/16 p0, 0x193

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eq p1, p0, :cond_0

    .line 10
    .line 11
    const/16 p0, 0x1f7

    .line 12
    .line 13
    if-eq p1, p0, :cond_1

    .line 14
    .line 15
    :cond_0
    move p2, v0

    .line 16
    :cond_1
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
