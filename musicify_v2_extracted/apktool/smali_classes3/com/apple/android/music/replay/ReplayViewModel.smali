.class public final Lcom/apple/android/music/replay/ReplayViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/replay/ReplayViewModel$a;,
        Lcom/apple/android/music/replay/ReplayViewModel$b;,
        Lcom/apple/android/music/replay/ReplayViewModel$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000 22\u00020\u0001:\u0003345B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0082@\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000b2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0012\u0010\rJ\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001b\u0010\u001aJ\'\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006\u00a2\u0006\u0004\u0008 \u0010\u001aR\u001a\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u001d\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00060$8\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101\u00a8\u00066"
    }
    d2 = {
        "Lcom/apple/android/music/replay/ReplayViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "getDevToken",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "payload",
        "callbackFn",
        "",
        "callBridgeReply",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "js",
        "getJSParameter",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "url",
        "fetchPageData",
        "Lcom/apple/android/music/replay/ReplayViewModel$b;",
        "callback",
        "setCallbacks",
        "(Lcom/apple/android/music/replay/ReplayViewModel$b;)V",
        "close",
        "()V",
        "openURLInApp",
        "(Ljava/lang/String;)V",
        "openURLInBrowser",
        "base64String",
        "type",
        "shareFromWebView",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "shareMetricsData",
        "LPj/h;",
        "_postJsChannel",
        "LPj/h;",
        "LPj/v;",
        "postJsChannel",
        "LPj/v;",
        "getPostJsChannel",
        "()LPj/v;",
        "Lcom/apple/android/music/replay/ReplayViewModel$b;",
        "devToken",
        "Ljava/lang/String;",
        "LB9/a;",
        "tokenProvider",
        "LB9/a;",
        "LNj/D;",
        "exceptionHandler",
        "LNj/D;",
        "Companion",
        "a",
        "c",
        "b",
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
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/replay/ReplayViewModel$a;

.field private static final TAG:Ljava/lang/String; = "ReplayViewModel"


# instance fields
.field private final _postJsChannel:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private callback:Lcom/apple/android/music/replay/ReplayViewModel$b;

.field private devToken:Ljava/lang/String;

.field private final exceptionHandler:LNj/D;

.field private final postJsChannel:LPj/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/v<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private tokenProvider:LB9/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/replay/ReplayViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/replay/ReplayViewModel;->Companion:Lcom/apple/android/music/replay/ReplayViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 2

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    const p1, 0x7fffffff

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x6

    .line 14
    invoke-static {p1, v1, v0}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/apple/android/music/replay/ReplayViewModel;->_postJsChannel:LPj/h;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/replay/ReplayViewModel;->postJsChannel:LPj/v;

    .line 21
    .line 22
    new-instance p1, LB9/h;

    .line 23
    .line 24
    invoke-direct {p1}, LB9/h;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lcom/apple/android/music/replay/ReplayViewModel;->tokenProvider:LB9/a;

    .line 28
    .line 29
    sget-object p1, LNj/D$a;->a:LNj/D$a;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/android/music/replay/ReplayViewModel$h;

    .line 32
    .line 33
    invoke-direct {v0, p1}, Lei/a;-><init>(Lei/e$b;)V

    .line 34
    .line 35
    .line 36
    iput-object v0, p0, Lcom/apple/android/music/replay/ReplayViewModel;->exceptionHandler:LNj/D;

    .line 37
    .line 38
    return-void
.end method

.method public static final synthetic access$callBridgeReply(Lcom/apple/android/music/replay/ReplayViewModel;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/replay/ReplayViewModel;->callBridgeReply(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getCallback$p(Lcom/apple/android/music/replay/ReplayViewModel;)Lcom/apple/android/music/replay/ReplayViewModel$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayViewModel;->callback:Lcom/apple/android/music/replay/ReplayViewModel$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getDevToken(Lcom/apple/android/music/replay/ReplayViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/replay/ReplayViewModel;->getDevToken(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/replay/ReplayViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_postJsChannel$p(Lcom/apple/android/music/replay/ReplayViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayViewModel;->_postJsChannel:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method private final callBridgeReply(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/replay/ReplayViewModel;->getJSParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "javascript:"

    .line 6
    .line 7
    const-string v1, "(\'"

    .line 8
    .line 9
    const-string v2, "\');"

    .line 10
    .line 11
    invoke-static {v0, p2, v1, p1, v2}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    new-instance v0, Lcom/apple/android/music/replay/ReplayViewModel$d;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, p0, p1, v1}, Lcom/apple/android/music/replay/ReplayViewModel$d;-><init>(Lcom/apple/android/music/replay/ReplayViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x3

    .line 26
    invoke-static {p2, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method private final getDevToken(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    instance-of v0, p1, Lcom/apple/android/music/replay/ReplayViewModel$f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/replay/ReplayViewModel$f;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/replay/ReplayViewModel$f;->e:I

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
    iput v1, v0, Lcom/apple/android/music/replay/ReplayViewModel$f;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/replay/ReplayViewModel$f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/replay/ReplayViewModel$f;-><init>(Lcom/apple/android/music/replay/ReplayViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/replay/ReplayViewModel$f;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/replay/ReplayViewModel$f;->e:I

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
    iget-object p0, v0, Lcom/apple/android/music/replay/ReplayViewModel$f;->b:Lcom/apple/android/music/replay/ReplayViewModel;

    .line 37
    .line 38
    iget-object v0, v0, Lcom/apple/android/music/replay/ReplayViewModel$f;->a:Lcom/apple/android/music/replay/ReplayViewModel;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/apple/android/music/replay/ReplayViewModel;->devToken:Ljava/lang/String;

    .line 56
    .line 57
    if-nez p1, :cond_4

    .line 58
    .line 59
    iget-object p1, p0, Lcom/apple/android/music/replay/ReplayViewModel;->tokenProvider:LB9/a;

    .line 60
    .line 61
    iput-object p0, v0, Lcom/apple/android/music/replay/ReplayViewModel$f;->a:Lcom/apple/android/music/replay/ReplayViewModel;

    .line 62
    .line 63
    iput-object p0, v0, Lcom/apple/android/music/replay/ReplayViewModel$f;->b:Lcom/apple/android/music/replay/ReplayViewModel;

    .line 64
    .line 65
    iput v3, v0, Lcom/apple/android/music/replay/ReplayViewModel$f;->e:I

    .line 66
    .line 67
    invoke-interface {p1, v0}, LB9/a;->b(Lgi/c;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    if-ne p1, v1, :cond_3

    .line 72
    .line 73
    return-object v1

    .line 74
    :cond_3
    move-object v0, p0

    .line 75
    :goto_1
    const-string v1, "Bearer "

    .line 76
    .line 77
    invoke-static {p1, v1}, LG4/A;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, p0, Lcom/apple/android/music/replay/ReplayViewModel;->devToken:Ljava/lang/String;

    .line 82
    .line 83
    move-object p0, v0

    .line 84
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayViewModel;->devToken:Ljava/lang/String;

    .line 85
    .line 86
    return-object p0
.end method

.method private final getJSParameter(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string p0, "\\"

    .line 2
    .line 3
    const-string v0, "\\\\"

    .line 4
    .line 5
    invoke-static {p1, p0, v0}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string p1, "\'"

    .line 10
    .line 11
    const-string v0, "\\\'"

    .line 12
    .line 13
    invoke-static {p0, p1, v0}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final close()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayViewModel;->callback:Lcom/apple/android/music/replay/ReplayViewModel$b;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/replay/ReplayViewModel$b;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final fetchPageData(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "callbackFn"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/apple/android/music/replay/ReplayViewModel;->exceptionHandler:LNj/D;

    .line 20
    .line 21
    new-instance v2, Lcom/apple/android/music/replay/ReplayViewModel$e;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-direct {v2, p0, p1, p2, v3}, Lcom/apple/android/music/replay/ReplayViewModel$e;-><init>(Lcom/apple/android/music/replay/ReplayViewModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x2

    .line 28
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
.end method

.method public final getPostJsChannel()LPj/v;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LPj/v<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayViewModel;->postJsChannel:LPj/v;

    .line 2
    .line 3
    return-object p0
.end method

.method public final openURLInApp(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayViewModel;->callback:Lcom/apple/android/music/replay/ReplayViewModel$b;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0, p1}, Lcom/apple/android/music/replay/ReplayViewModel$b;->J(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final openURLInBrowser(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayViewModel;->callback:Lcom/apple/android/music/replay/ReplayViewModel$b;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p0, p1}, Lcom/apple/android/music/replay/ReplayViewModel$b;->R(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final setCallbacks(Lcom/apple/android/music/replay/ReplayViewModel$b;)V
    .locals 1

    .line 1
    const-string v0, "callback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/replay/ReplayViewModel;->callback:Lcom/apple/android/music/replay/ReplayViewModel$b;

    .line 7
    .line 8
    return-void
.end method

.method public final shareFromWebView(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "base64String"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "type"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/apple/android/music/replay/ReplayViewModel$g;

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    move-object v4, p0

    .line 19
    move-object v3, p1

    .line 20
    move-object v2, p2

    .line 21
    move-object v5, p3

    .line 22
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/replay/ReplayViewModel$g;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/replay/ReplayViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x3

    .line 26
    const/4 p1, 0x0

    .line 27
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final shareMetricsData(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "callbackFn"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lva/c;

    .line 7
    .line 8
    invoke-direct {v0}, Lva/c;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 20
    .line 21
    .line 22
    move-result-wide v1

    .line 23
    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iput-object v1, v0, Lva/c;->a:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iput-object v1, v0, Lva/c;->c:Ljava/lang/Boolean;

    .line 46
    .line 47
    sget-object v1, LQb/a;->a:LQb/a;

    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {}, LQb/a;->j()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iput-object v1, v0, Lva/c;->b:Ljava/lang/Boolean;

    .line 61
    .line 62
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->countryCodeOrDefault()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iput-object v1, v0, Lva/c;->d:Ljava/lang/String;

    .line 75
    .line 76
    invoke-static {v0}, Lcom/apple/android/music/utils/B0;->v(Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/replay/ReplayViewModel;->callBridgeReply(Ljava/lang/String;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method
