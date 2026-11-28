.class public final Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1;->I0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I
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
    c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$setupSearchFilterListeners$1$scrollVerticallyBy$2"
    f = "PlaylistFragment.kt"
    l = {
        0x208
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;->b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;->b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;->a:I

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
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;->b:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 26
    .line 27
    iget-object p1, p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->e:Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;

    .line 28
    .line 29
    if-eqz p1, :cond_4

    .line 30
    .line 31
    iput v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$setupSearchFilterListeners$1$a;->a:I

    .line 32
    .line 33
    new-instance v1, LNj/l;

    .line 34
    .line 35
    invoke-static {p0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {v1, v2, p0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1}, LNj/l;->s()V

    .line 43
    .line 44
    .line 45
    new-instance p0, Lcom/apple/android/music/common/views/q;

    .line 46
    .line 47
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/common/views/q;-><init>(Landroidx/recyclerview/widget/RecyclerView;LNj/l;)V

    .line 48
    .line 49
    .line 50
    new-instance v2, Lcom/apple/android/music/common/views/p;

    .line 51
    .line 52
    invoke-direct {v2, p1, p0}, Lcom/apple/android/music/common/views/p;-><init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/common/views/q;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v2}, LNj/l;->u(Loi/l;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView;->i(Landroidx/recyclerview/widget/RecyclerView$r;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1}, LNj/l;->r()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-ne p0, v0, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    :goto_0
    if-ne p0, v0, :cond_3

    .line 71
    .line 72
    return-object v0

    .line 73
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_4
    const-string p0, "recyclerView"

    .line 77
    .line 78
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const/4 p0, 0x0

    .line 82
    throw p0
.end method
