.class public final Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0000\u0018\u0000 !2\u00020\u0001:\u0001!BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001e\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u001bR#\u0010\t\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00080\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u001fR\u0016\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010 R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u001f\u00a8\u0006\""
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;",
        "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bag",
        "LQj/j0;",
        "Ljava/lang/ref/WeakReference;",
        "Landroid/content/Context;",
        "activityContextHint",
        "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;",
        "externalStoreSKU",
        "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;",
        "externalOfferTag",
        "Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;",
        "accountOption",
        "",
        "redeemCode",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;LQj/j0;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;Ljava/lang/String;Lkotlin/jvm/internal/g;)V",
        "Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;",
        "webActionContext",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
        "runAction",
        "(Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "LQj/j0;",
        "getActivityContextHint",
        "()LQj/j0;",
        "Ljava/lang/String;",
        "Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;",
        "Companion",
        "AMSKit_fullRelease"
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;

.field private static final json:Lgk/c;


# instance fields
.field private final accountOption:Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;

.field private final activityContextHint:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;"
        }
    .end annotation
.end field

.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field private final bag:Lcom/apple/mediaservices/amskit/bag/Bag;

.field private final externalOfferTag:Ljava/lang/String;

.field private final externalStoreSKU:Ljava/lang/String;

.field private final redeemCode:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$Companion;

    .line 8
    .line 9
    new-instance v0, LI/U0;

    .line 10
    .line 11
    const/4 v1, 0x6

    .line 12
    invoke-direct {v0, v1}, LI/U0;-><init>(I)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->json:Lgk/c;

    .line 20
    .line 21
    return-void
.end method

.method private constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;LQj/j0;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bag"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "activityContextHint"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "externalStoreSKU"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "accountOption"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 4
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->bag:Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->activityContextHint:LQj/j0;

    .line 6
    iput-object p4, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->externalStoreSKU:Ljava/lang/String;

    .line 7
    iput-object p5, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->externalOfferTag:Ljava/lang/String;

    .line 8
    iput-object p6, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->accountOption:Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;

    .line 9
    iput-object p7, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->redeemCode:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;LQj/j0;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;Ljava/lang/String;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p7}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;LQj/j0;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic a(Lgk/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->json$lambda$3(Lgk/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getJson$cp()Lgk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->json:Lgk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final json$lambda$3(Lgk/g;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$Json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lgk/g;->c:Z

    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method


# virtual methods
.method public final getActivityContextHint()LQj/j0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/j0<",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->activityContextHint:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public runAction(Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->label:I

    .line 22
    .line 23
    :goto_0
    move-object v12, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance v2, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;

    .line 26
    .line 27
    invoke-direct {v2, v0, v1}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :goto_1
    iget-object v1, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->result:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v3, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->label:I

    .line 36
    .line 37
    const/4 v4, 0x3

    .line 38
    const/4 v5, 0x1

    .line 39
    const/4 v6, 0x2

    .line 40
    const/4 v15, 0x0

    .line 41
    if-eqz v3, :cond_4

    .line 42
    .line 43
    if-eq v3, v5, :cond_3

    .line 44
    .line 45
    if-eq v3, v6, :cond_2

    .line 46
    .line 47
    if-ne v3, v4, :cond_1

    .line 48
    .line 49
    iget-object v0, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$2:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 52
    .line 53
    iget-object v2, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$1:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v2, Ljava/lang/AutoCloseable;

    .line 56
    .line 57
    iget-object v3, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$0:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v3, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 60
    .line 61
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    .line 64
    goto/16 :goto_7

    .line 65
    .line 66
    :catchall_0
    move-exception v0

    .line 67
    move-object v1, v0

    .line 68
    goto/16 :goto_9

    .line 69
    .line 70
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 71
    .line 72
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 73
    .line 74
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw v0

    .line 78
    :cond_2
    iget-object v3, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$3:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v3, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 81
    .line 82
    iget-object v5, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$2:Ljava/lang/Object;

    .line 83
    .line 84
    check-cast v5, Landroid/app/Activity;

    .line 85
    .line 86
    iget-object v6, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$1:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v6, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 89
    .line 90
    iget-object v7, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$0:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v7, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;

    .line 93
    .line 94
    :try_start_1
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 95
    .line 96
    .line 97
    move-object/from16 v17, v6

    .line 98
    .line 99
    move-object v6, v1

    .line 100
    :goto_2
    move-object v1, v3

    .line 101
    move-object/from16 v3, v17

    .line 102
    .line 103
    goto/16 :goto_5

    .line 104
    .line 105
    :catchall_1
    move-exception v0

    .line 106
    goto/16 :goto_10

    .line 107
    .line 108
    :catch_0
    move-exception v0

    .line 109
    goto/16 :goto_12

    .line 110
    .line 111
    :cond_3
    iget-object v3, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$2:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v3, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 114
    .line 115
    iget-object v5, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$1:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v5, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 118
    .line 119
    iget-object v7, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$0:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v7, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;

    .line 122
    .line 123
    :try_start_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch LNj/Q0; {:try_start_2 .. :try_end_2} :catch_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 124
    .line 125
    .line 126
    goto :goto_3

    .line 127
    :catchall_2
    move-exception v0

    .line 128
    move-object v6, v5

    .line 129
    goto/16 :goto_10

    .line 130
    .line 131
    :catch_1
    move-exception v0

    .line 132
    move-object v6, v5

    .line 133
    goto/16 :goto_12

    .line 134
    .line 135
    :catch_2
    move-exception v0

    .line 136
    goto/16 :goto_c

    .line 137
    .line 138
    :cond_4
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    sget-object v3, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 142
    .line 143
    :try_start_3
    sget v1, LHj/a;->d:I

    .line 144
    .line 145
    sget-object v1, LHj/c;->SECONDS:LHj/c;

    .line 146
    .line 147
    invoke-static {v6, v1}, LGj/a;->u(ILHj/c;)J

    .line 148
    .line 149
    .line 150
    move-result-wide v7

    .line 151
    new-instance v1, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$2$context$1;

    .line 152
    .line 153
    invoke-direct {v1, v0, v15}, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$2$context$1;-><init>(Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;Lkotlin/coroutines/Continuation;)V

    .line 154
    .line 155
    .line 156
    move-object/from16 v9, p1

    .line 157
    .line 158
    iput-object v9, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$0:Ljava/lang/Object;

    .line 159
    .line 160
    iput-object v3, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$1:Ljava/lang/Object;

    .line 161
    .line 162
    iput-object v3, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$2:Ljava/lang/Object;

    .line 163
    .line 164
    iput v5, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->label:I

    .line 165
    .line 166
    invoke-static {v7, v8, v1, v12}, LNj/S0;->c(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v1
    :try_end_3
    .catch LNj/Q0; {:try_start_3 .. :try_end_3} :catch_7
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_3 .. :try_end_3} :catch_6
    .catchall {:try_start_3 .. :try_end_3} :catchall_9

    .line 170
    if-ne v1, v2, :cond_5

    .line 171
    .line 172
    goto/16 :goto_6

    .line 173
    .line 174
    :cond_5
    move-object v5, v3

    .line 175
    move-object v7, v9

    .line 176
    :goto_3
    :try_start_4
    check-cast v1, Landroid/content/Context;
    :try_end_4
    .catch LNj/Q0; {:try_start_4 .. :try_end_4} :catch_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 177
    .line 178
    :try_start_5
    instance-of v8, v1, Landroid/app/Activity;

    .line 179
    .line 180
    if-eqz v8, :cond_6

    .line 181
    .line 182
    check-cast v1, Landroid/app/Activity;

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_6
    move-object v1, v15

    .line 186
    :goto_4
    if-eqz v1, :cond_a

    .line 187
    .line 188
    iget-object v8, v0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->accountOption:Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;

    .line 189
    .line 190
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->getContext()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;

    .line 191
    .line 192
    .line 193
    move-result-object v9

    .line 194
    iput-object v7, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$0:Ljava/lang/Object;

    .line 195
    .line 196
    iput-object v5, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$1:Ljava/lang/Object;

    .line 197
    .line 198
    iput-object v1, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$2:Ljava/lang/Object;

    .line 199
    .line 200
    iput-object v3, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$3:Ljava/lang/Object;

    .line 201
    .line 202
    iput v6, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->label:I

    .line 203
    .line 204
    invoke-virtual {v8, v9, v12}, Lcom/apple/mediaservices/amskit/webcontainers/JSAccountOption;->resolveAccount(Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v6
    :try_end_5
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 208
    if-ne v6, v2, :cond_7

    .line 209
    .line 210
    goto :goto_6

    .line 211
    :cond_7
    move-object/from16 v17, v5

    .line 212
    .line 213
    move-object v5, v1

    .line 214
    goto :goto_2

    .line 215
    :goto_5
    :try_start_6
    check-cast v6, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 216
    .line 217
    invoke-interface {v6}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v6

    .line 221
    check-cast v6, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 222
    .line 223
    sget-object v8, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->Companion:Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;

    .line 224
    .line 225
    iget-object v9, v0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->redeemCode:Ljava/lang/String;

    .line 226
    .line 227
    invoke-virtual {v8, v9}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;->purchaseOrFreeTrial(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 228
    .line 229
    .line 230
    move-result-object v11

    .line 231
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/webcontainers/WebActionContext;->getContext()Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;

    .line 232
    .line 233
    .line 234
    move-result-object v7

    .line 235
    invoke-virtual {v7}, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;->getFinanceRequestHandler$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;

    .line 236
    .line 237
    .line 238
    move-result-object v10

    .line 239
    if-eqz v10, :cond_9

    .line 240
    .line 241
    new-instance v7, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 242
    .line 243
    iget-object v8, v0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 244
    .line 245
    invoke-virtual {v5}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 246
    .line 247
    .line 248
    move-result-object v9

    .line 249
    const-string v13, "getApplicationContext(...)"

    .line 250
    .line 251
    invoke-static {v9, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    invoke-direct {v7, v8, v9}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/content/Context;)V
    :try_end_6
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_7

    .line 255
    .line 256
    .line 257
    move-object v8, v5

    .line 258
    :try_start_7
    iget-object v5, v0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->bag:Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 259
    .line 260
    iget-object v9, v0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->externalStoreSKU:Ljava/lang/String;

    .line 261
    .line 262
    iget-object v0, v0, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction;->externalOfferTag:Ljava/lang/String;

    .line 263
    .line 264
    iput-object v3, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$0:Ljava/lang/Object;

    .line 265
    .line 266
    iput-object v7, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$1:Ljava/lang/Object;

    .line 267
    .line 268
    iput-object v1, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$2:Ljava/lang/Object;

    .line 269
    .line 270
    iput-object v15, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->L$3:Ljava/lang/Object;

    .line 271
    .line 272
    iput v4, v12, Lcom/apple/mediaservices/amskit/webcontainers/action/PlayStoreBuyAction$runAction$1;->label:I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 273
    .line 274
    move-object v4, v3

    .line 275
    move-object v3, v7

    .line 276
    move-object v7, v9

    .line 277
    const/4 v9, 0x0

    .line 278
    const/16 v13, 0x20

    .line 279
    .line 280
    const/4 v14, 0x0

    .line 281
    move-object/from16 v16, v4

    .line 282
    .line 283
    move-object v4, v8

    .line 284
    move-object v8, v0

    .line 285
    :try_start_8
    invoke-static/range {v3 .. v14}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->purchase-DFOHRDs$AMSKit_fullRelease$default(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 289
    if-ne v0, v2, :cond_8

    .line 290
    .line 291
    :goto_6
    return-object v2

    .line 292
    :cond_8
    move-object v2, v1

    .line 293
    move-object v1, v0

    .line 294
    move-object v0, v2

    .line 295
    move-object v2, v3

    .line 296
    move-object/from16 v3, v16

    .line 297
    .line 298
    :goto_7
    :try_start_9
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 299
    .line 300
    invoke-interface {v1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    check-cast v1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 305
    .line 306
    :try_start_a
    invoke-static {v2, v15}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 307
    .line 308
    .line 309
    new-instance v1, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;

    .line 310
    .line 311
    invoke-direct {v1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;-><init>()V

    .line 312
    .line 313
    .line 314
    const-string v2, "success"

    .line 315
    .line 316
    const-string v4, "true"

    .line 317
    .line 318
    invoke-virtual {v1, v2, v4}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;->build()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    new-instance v2, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;

    .line 326
    .line 327
    invoke-direct {v2, v1}, Lcom/apple/mediaservices/amskit/datastorage/AMSAny;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 331
    .line 332
    .line 333
    move-result-object v0
    :try_end_a
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_a .. :try_end_a} :catch_3
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 334
    return-object v0

    .line 335
    :catchall_3
    move-exception v0

    .line 336
    move-object v6, v3

    .line 337
    goto/16 :goto_10

    .line 338
    .line 339
    :catch_3
    move-exception v0

    .line 340
    move-object v6, v3

    .line 341
    goto/16 :goto_12

    .line 342
    .line 343
    :catchall_4
    move-exception v0

    .line 344
    goto :goto_8

    .line 345
    :catchall_5
    move-exception v0

    .line 346
    move-object/from16 v16, v3

    .line 347
    .line 348
    move-object v3, v7

    .line 349
    :goto_8
    move-object v1, v0

    .line 350
    move-object v2, v3

    .line 351
    move-object/from16 v3, v16

    .line 352
    .line 353
    :goto_9
    :try_start_b
    throw v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 354
    :catchall_6
    move-exception v0

    .line 355
    :try_start_c
    invoke-static {v2, v1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 356
    .line 357
    .line 358
    throw v0
    :try_end_c
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_c .. :try_end_c} :catch_3
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 359
    :catchall_7
    move-exception v0

    .line 360
    move-object/from16 v16, v3

    .line 361
    .line 362
    :goto_a
    move-object/from16 v6, v16

    .line 363
    .line 364
    goto :goto_10

    .line 365
    :catch_4
    move-exception v0

    .line 366
    move-object/from16 v16, v3

    .line 367
    .line 368
    :goto_b
    move-object/from16 v6, v16

    .line 369
    .line 370
    goto :goto_12

    .line 371
    :cond_9
    move-object/from16 v16, v3

    .line 372
    .line 373
    :try_start_d
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSErrorCode$Network;->FinanceError:Lcom/apple/mediaservices/amskit/AMSErrorCode$Network;

    .line 374
    .line 375
    const-string v3, "The webActionContext.context.networkHandler was not a FinanceRequestHandler"

    .line 376
    .line 377
    const-string v4, ""

    .line 378
    .line 379
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 380
    .line 381
    const/4 v5, 0x0

    .line 382
    const/4 v6, 0x0

    .line 383
    invoke-direct/range {v1 .. v6}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V

    .line 384
    .line 385
    .line 386
    throw v1
    :try_end_d
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_d .. :try_end_d} :catch_5
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    .line 387
    :catchall_8
    move-exception v0

    .line 388
    goto :goto_a

    .line 389
    :catch_5
    move-exception v0

    .line 390
    goto :goto_b

    .line 391
    :cond_a
    :try_start_e
    new-instance v6, Lcom/apple/mediaservices/amskit/AMSException;

    .line 392
    .line 393
    sget-object v7, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->invalidArgument:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 394
    .line 395
    sget-object v8, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 396
    .line 397
    const-string v9, "requires an Activity Context"

    .line 398
    .line 399
    const/16 v13, 0x38

    .line 400
    .line 401
    const/4 v14, 0x0

    .line 402
    const/4 v10, 0x0

    .line 403
    const/4 v11, 0x0

    .line 404
    const/4 v12, 0x0

    .line 405
    invoke-direct/range {v6 .. v14}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 406
    .line 407
    .line 408
    throw v6
    :try_end_e
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_e .. :try_end_e} :catch_1
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 409
    :goto_c
    move-object v3, v5

    .line 410
    :goto_d
    move-object v9, v0

    .line 411
    goto :goto_f

    .line 412
    :catchall_9
    move-exception v0

    .line 413
    goto :goto_e

    .line 414
    :catch_6
    move-exception v0

    .line 415
    goto :goto_13

    .line 416
    :catch_7
    move-exception v0

    .line 417
    goto :goto_d

    .line 418
    :goto_e
    move-object v12, v0

    .line 419
    goto :goto_11

    .line 420
    :goto_f
    :try_start_f
    new-instance v4, Lcom/apple/mediaservices/amskit/AMSException;

    .line 421
    .line 422
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->invalidArgument:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 423
    .line 424
    sget-object v6, Lcom/apple/mediaservices/amskit/AMSException$Category;->Generic:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 425
    .line 426
    const-string v7, "PlayStoreBuyAction requires an Activity Context;"

    .line 427
    .line 428
    const/16 v11, 0x28

    .line 429
    .line 430
    const/4 v12, 0x0

    .line 431
    const/4 v8, 0x0

    .line 432
    const/4 v10, 0x0

    .line 433
    invoke-direct/range {v4 .. v12}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 434
    .line 435
    .line 436
    throw v4
    :try_end_f
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_f .. :try_end_f} :catch_3
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    .line 437
    :goto_10
    move-object v3, v6

    .line 438
    goto :goto_e

    .line 439
    :goto_11
    new-instance v7, Lcom/apple/mediaservices/amskit/AMSException;

    .line 440
    .line 441
    sget-object v8, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 442
    .line 443
    sget-object v9, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 444
    .line 445
    const/16 v14, 0x28

    .line 446
    .line 447
    const/4 v15, 0x0

    .line 448
    const-string v10, "unknown jni error"

    .line 449
    .line 450
    const/4 v11, 0x0

    .line 451
    const/4 v13, 0x0

    .line 452
    invoke-direct/range {v7 .. v15}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v3, v7}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    goto :goto_14

    .line 460
    :goto_12
    move-object v3, v6

    .line 461
    :goto_13
    invoke-virtual {v3, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    :goto_14
    return-object v0
.end method
