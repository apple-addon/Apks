.class public final Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/LibraryComposeContentFragment;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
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
    c = "com.apple.android.music.library3.LibraryComposeContentFragment$showLibraryLoadingError$2"
    f = "LibraryComposeContentFragment.kt"
    l = {
        0x9b8
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library3/LibraryComposeContentFragment;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->c:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->d:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->e:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->f:Ljava/lang/String;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;

    .line 2
    .line 3
    iget-object v4, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->e:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v5, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->f:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->d:Ljava/lang/String;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->a:I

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
    goto/16 :goto_0

    .line 14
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
    iget-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 27
    .line 28
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    sget-object v4, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 37
    .line 38
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 39
    .line 40
    sget-object p1, LUj/q;->a:LOj/e;

    .line 41
    .line 42
    invoke-virtual {p1}, LOj/e;->z0()LOj/e;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    invoke-interface {p0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {v6, p1}, LNj/C;->o0(Lei/e;)Z

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    iget-object v9, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->f:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v8, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->c:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v10, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->e:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v11, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 61
    .line 62
    if-nez v5, :cond_3

    .line 63
    .line 64
    invoke-virtual {v3}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    sget-object v1, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 69
    .line 70
    if-eq p1, v1, :cond_2

    .line 71
    .line 72
    invoke-virtual {v3}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1, v4}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-ltz p1, :cond_3

    .line 81
    .line 82
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 83
    .line 84
    invoke-virtual {v11}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    new-instance v7, Lcom/apple/android/music/library3/H;

    .line 89
    .line 90
    new-instance v12, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$a;

    .line 91
    .line 92
    invoke-direct {v12, v11}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$a;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)V

    .line 93
    .line 94
    .line 95
    move-object v11, v10

    .line 96
    const/4 v10, 0x0

    .line 97
    invoke-direct/range {v7 .. v12}, Lcom/apple/android/music/library3/H;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Loi/a;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v7}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyLibraryLoadingErrorChanged(Lcom/apple/android/music/library3/H;)V

    .line 101
    .line 102
    .line 103
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_2
    new-instance p0, Landroidx/lifecycle/y;

    .line 107
    .line 108
    const/4 p1, 0x0

    .line 109
    invoke-direct {p0, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw p0

    .line 113
    :cond_3
    new-instance v7, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$b;

    .line 114
    .line 115
    move-object v12, v9

    .line 116
    iget-object v9, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->d:Ljava/lang/String;

    .line 117
    .line 118
    invoke-direct/range {v7 .. v12}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/library3/LibraryComposeContentFragment;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    iput v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->a:I

    .line 122
    .line 123
    move-object v8, p0

    .line 124
    invoke-static/range {v3 .. v8}, Landroidx/lifecycle/k0;->a(Landroidx/lifecycle/u;Landroidx/lifecycle/u$b;ZLOj/e;Loi/a;Lgi/i;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    if-ne p0, v0, :cond_4

    .line 129
    .line 130
    return-object v0

    .line 131
    :cond_4
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0
.end method
