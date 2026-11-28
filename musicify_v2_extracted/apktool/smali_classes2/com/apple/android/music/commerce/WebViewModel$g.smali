.class public final Lcom/apple/android/music/commerce/WebViewModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/WebViewModel;->doRequestAfterInitData()V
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
    c = "com.apple.android.music.commerce.WebViewModel$doRequestAfterInitData$1"
    f = "WebViewModel.kt"
    l = {
        0x1df,
        0x1e2
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/commerce/WebViewModel;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/commerce/WebViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/WebViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/WebViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/WebViewModel$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/WebViewModel$g;->c:Lcom/apple/android/music/commerce/WebViewModel;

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
    new-instance p1, Lcom/apple/android/music/commerce/WebViewModel$g;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/commerce/WebViewModel$g;->c:Lcom/apple/android/music/commerce/WebViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/commerce/WebViewModel$g;-><init>(Lcom/apple/android/music/commerce/WebViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/WebViewModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/commerce/WebViewModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/WebViewModel$g;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/commerce/WebViewModel$g;->c:Lcom/apple/android/music/commerce/WebViewModel;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v5, :cond_1

    .line 13
    .line 14
    if-ne v1, v4, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/commerce/WebViewModel$g;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 29
    .line 30
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object v2, p0, Lcom/apple/android/music/commerce/WebViewModel$g;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 42
    .line 43
    iput v5, p0, Lcom/apple/android/music/commerce/WebViewModel$g;->b:I

    .line 44
    .line 45
    const/4 v1, 0x3

    .line 46
    invoke-static {p1, v3, p0, v1}, Llb/b;->b(Llb/b;Llb/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-ne p1, v0, :cond_3

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_3
    move-object v1, v2

    .line 54
    :goto_0
    check-cast p1, Lcom/apple/android/music/storeapi/model/Bag;

    .line 55
    .line 56
    invoke-virtual {v1, p1}, Lcom/apple/android/music/commerce/WebViewModel;->setBag(Lcom/apple/android/music/storeapi/model/Bag;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/WebViewModel;->isIntegrityVerificationNeeded()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const-string v1, "getApplicationContext(...)"

    .line 74
    .line 75
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-static {p1}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_4

    .line 83
    .line 84
    invoke-static {}, Lcom/apple/android/music/commerce/WebViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/WebViewModel;->isIntegrityVerificationNeeded()Z

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-static {p1}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 102
    .line 103
    .line 104
    new-instance p1, LG7/f;

    .line 105
    .line 106
    const/4 v1, 0x0

    .line 107
    invoke-direct {p1, v2, v1}, LG7/f;-><init>(Ljava/lang/Object;I)V

    .line 108
    .line 109
    .line 110
    iput-object v3, p0, Lcom/apple/android/music/commerce/WebViewModel$g;->a:Lcom/apple/android/music/commerce/WebViewModel;

    .line 111
    .line 112
    iput v4, p0, Lcom/apple/android/music/commerce/WebViewModel$g;->b:I

    .line 113
    .line 114
    invoke-static {v2, p1, p0}, Lcom/apple/android/music/commerce/WebViewModel;->access$createIntegrityToken(Lcom/apple/android/music/commerce/WebViewModel;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    if-ne p0, v0, :cond_5

    .line 119
    .line 120
    :goto_1
    return-object v0

    .line 121
    :cond_4
    invoke-static {v2, v3, v5, v3}, Lcom/apple/android/music/commerce/WebViewModel;->initiateRequest$default(Lcom/apple/android/music/commerce/WebViewModel;Ljava/lang/String;ILjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0
.end method
