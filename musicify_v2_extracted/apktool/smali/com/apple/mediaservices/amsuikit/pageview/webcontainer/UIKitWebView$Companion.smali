.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003Jl\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00040\u00100\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u0014H\u0086\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion;",
        "",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "applicationContext",
        "LNj/G;",
        "scope",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
        "webClientContext",
        "",
        "",
        "scripts",
        "LQj/j0;",
        "LV0/y;",
        "tintColorHint",
        "Ljava/lang/ref/WeakReference;",
        "activityContext",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bag",
        "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;",
        "events",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;",
        "invoke",
        "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion;-><init>()V

    return-void
.end method

.method public static synthetic invoke$default(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;
    .locals 10

    .line 1
    move/from16 v0, p9

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x80

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;->None:Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents$None;

    .line 8
    .line 9
    move-object v9, v0

    .line 10
    :goto_0
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    move-object v3, p2

    .line 13
    move-object v4, p3

    .line 14
    move-object v5, p4

    .line 15
    move-object v6, p5

    .line 16
    move-object/from16 v7, p6

    .line 17
    .line 18
    move-object/from16 v8, p7

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    move-object/from16 v9, p8

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :goto_1
    invoke-virtual/range {v1 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion;->invoke(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method


# virtual methods
.method public final invoke(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Ljava/util/List;LQj/j0;LQj/j0;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LNj/G;",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "LQj/j0<",
            "LV0/y;",
            ">;",
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;",
            ")",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;"
        }
    .end annotation

    .line 1
    const-string p0, "applicationContext"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "scope"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "webClientContext"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "scripts"

    .line 17
    .line 18
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "tintColorHint"

    .line 22
    .line 23
    move-object/from16 v9, p5

    .line 24
    .line 25
    invoke-static {v9, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const-string p0, "activityContext"

    .line 29
    .line 30
    move-object/from16 v1, p6

    .line 31
    .line 32
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string p0, "bag"

    .line 36
    .line 37
    move-object/from16 v7, p7

    .line 38
    .line 39
    invoke-static {v7, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    const-string p0, "events"

    .line 43
    .line 44
    move-object/from16 v10, p8

    .line 45
    .line 46
    invoke-static {v10, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    new-instance v3, Lz0/z0;

    .line 50
    .line 51
    const/4 p0, 0x0

    .line 52
    invoke-direct {v3, p0}, Lz0/z0;-><init>(F)V

    .line 53
    .line 54
    .line 55
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 56
    .line 57
    sget-object p0, LUj/q;->a:LOj/e;

    .line 58
    .line 59
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;

    .line 60
    .line 61
    const/4 v8, 0x0

    .line 62
    move-object v2, p1

    .line 63
    move-object v4, p2

    .line 64
    move-object v5, p4

    .line 65
    move-object v6, v3

    .line 66
    move-object v3, p3

    .line 67
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView$Companion$invoke$webViewCompletable$1;-><init>(LQj/j0;Landroid/content/Context;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;LNj/G;Ljava/util/List;Lz0/q0;Lcom/apple/mediaservices/amskit/bag/Bag;Lkotlin/coroutines/Continuation;)V

    .line 68
    .line 69
    .line 70
    move-object v3, v6

    .line 71
    const/4 p1, 0x2

    .line 72
    const/4 v2, 0x0

    .line 73
    invoke-static {p2, p0, v2, v0, p1}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;

    .line 78
    .line 79
    move-object v1, p2

    .line 80
    move-object v4, p3

    .line 81
    move-object v5, v9

    .line 82
    move-object v6, v10

    .line 83
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebView;-><init>(LNj/G;LNj/N;Lz0/q0;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;LQj/j0;Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V

    .line 84
    .line 85
    .line 86
    return-object v0
.end method
