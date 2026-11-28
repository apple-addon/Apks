.class public final Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->onChanged(Landroidx/lifecycle/C;)V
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
    c = "com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$onChanged$1"
    f = "MusicContentFragment.kt"
    l = {
        0x784
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Landroidx/lifecycle/C;

.field public final synthetic d:Lcom/apple/android/music/common/fragment/MusicContentFragment;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/C;Lcom/apple/android/music/common/fragment/MusicContentFragment;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/C;",
            "Lcom/apple/android/music/common/fragment/MusicContentFragment;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;->c:Landroidx/lifecycle/C;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;->c:Landroidx/lifecycle/C;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;-><init>(Landroidx/lifecycle/C;Lcom/apple/android/music/common/fragment/MusicContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;->a:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LNj/G;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;->c:Landroidx/lifecycle/C;

    .line 30
    .line 31
    invoke-interface {v1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    sget-object v4, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 36
    .line 37
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 38
    .line 39
    sget-object v1, LUj/q;->a:LOj/e;

    .line 40
    .line 41
    invoke-virtual {v1}, LOj/e;->z0()LOj/e;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    invoke-interface {p0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v6, v1}, LNj/C;->o0(Lei/e;)Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;->d:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 54
    .line 55
    if-nez v5, :cond_4

    .line 56
    .line 57
    invoke-virtual {v3}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    sget-object v8, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 62
    .line 63
    if-eq v7, v8, :cond_3

    .line 64
    .line 65
    invoke-virtual {v3}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-virtual {v7, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 70
    .line 71
    .line 72
    move-result v7

    .line 73
    if-ltz v7, :cond_4

    .line 74
    .line 75
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->q1()Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-eqz p0, :cond_2

    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->r1()V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 86
    .line 87
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 88
    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    new-instance p0, Landroidx/lifecycle/y;

    .line 96
    .line 97
    const/4 p1, 0x0

    .line 98
    invoke-direct {p0, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p0

    .line 102
    :cond_4
    new-instance v7, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a$a;

    .line 103
    .line 104
    invoke-direct {v7, v1, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a$a;-><init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;LNj/G;)V

    .line 105
    .line 106
    .line 107
    iput v2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;->a:I

    .line 108
    .line 109
    move-object v8, p0

    .line 110
    invoke-static/range {v3 .. v8}, Landroidx/lifecycle/k0;->a(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;ZLOj/e;Loi/a;Lgi/i;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    if-ne p0, v0, :cond_5

    .line 115
    .line 116
    return-object v0

    .line 117
    :cond_5
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    .line 119
    return-object p0
.end method
