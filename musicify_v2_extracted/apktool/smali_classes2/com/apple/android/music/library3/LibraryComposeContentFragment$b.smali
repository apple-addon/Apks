.class public final Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/LibraryComposeContentFragment;->v1(Ljava/util/List;Lz0/n;I)V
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
    c = "com.apple.android.music.library3.LibraryComposeContentFragment$AppBarButtons$2$1"
    f = "LibraryComposeContentFragment.kt"
    l = {
        0x526
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library3/LibraryComposeContentFragment;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;->c:Lz0/t0;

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
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;->c:Lz0/t0;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;->a:I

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
    goto :goto_0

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
    iget-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;->b:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getMediaLibraryInitializedFlow()LQj/g;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;

    .line 36
    .line 37
    iget-object v4, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;->c:Lz0/t0;

    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    invoke-direct {v3, p1, v4, v5}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b$a;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    new-instance p1, LQj/v;

    .line 44
    .line 45
    invoke-direct {p1, v1, v3}, LQj/v;-><init>(LQj/g;Loi/q;)V

    .line 46
    .line 47
    .line 48
    iput v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;->a:I

    .line 49
    .line 50
    invoke-static {p1, p0}, Lcom/apple/android/music/library3/Q0;->j(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    if-ne p0, v0, :cond_2

    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0
.end method
