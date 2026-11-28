.class public final Lcom/apple/android/music/collection/mediaapi/fragment/p$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.fragment.AlbumFragment$scrollToHighlightedTrack$1$1$1$2"
    f = "AlbumFragment.kt"
    l = {
        0x46d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:J

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;


# direct methods
.method public constructor <init>(JLcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/fragment/p$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;->b:J

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;->c:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;->b:J

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;->c:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;-><init>(JLcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;->c:Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    const-string v5, "recyclerView"

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    if-ne v1, v4, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    sget p1, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->a0:I

    .line 31
    .line 32
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 33
    .line 34
    if-eqz p1, :cond_9

    .line 35
    .line 36
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_3

    .line 41
    .line 42
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;->a:I

    .line 43
    .line 44
    iget-wide v6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/p$b;->b:J

    .line 45
    .line 46
    invoke-static {p1, v6, v7, p0}, Lcom/apple/android/music/common/views/G;->c(Landroidx/recyclerview/widget/RecyclerView$f;JLgi/i;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-ne p1, v0, :cond_2

    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Integer;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    move-object p1, v3

    .line 57
    :goto_1
    if-eqz p1, :cond_8

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    sget p1, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->a0:I

    .line 64
    .line 65
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 66
    .line 67
    if-eqz p1, :cond_7

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/view/View;->isShown()Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_5

    .line 74
    .line 75
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 76
    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    if-eqz p1, :cond_8

    .line 84
    .line 85
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView$n;->H0(I)V

    .line 86
    .line 87
    .line 88
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_4
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw v3

    .line 95
    :cond_5
    iget-object p1, v2, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->f:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 96
    .line 97
    if-eqz p1, :cond_6

    .line 98
    .line 99
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/p$b$a;

    .line 100
    .line 101
    invoke-direct {v0, p1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/p$b$a;-><init>(Landroid/view/View;ILcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;)V

    .line 102
    .line 103
    .line 104
    invoke-static {p1, v0}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0

    .line 109
    :cond_6
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    throw v3

    .line 113
    :cond_7
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw v3

    .line 117
    :cond_8
    return-object v3

    .line 118
    :cond_9
    invoke-static {v5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw v3
.end method
