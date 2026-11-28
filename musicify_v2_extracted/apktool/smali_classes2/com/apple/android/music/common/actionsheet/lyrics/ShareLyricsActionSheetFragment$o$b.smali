.class public final Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;
.super Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

.field public final synthetic b:LPj/c;

.field public final synthetic c:Lkotlin/jvm/internal/B;

.field public final synthetic d:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lcom/apple/android/music/common/actionsheet/v;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:LNj/G;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;LPj/c;Lkotlin/jvm/internal/B;Lkotlin/jvm/internal/F;LNj/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;->a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;->b:LPj/c;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;->c:Lkotlin/jvm/internal/B;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;->d:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;->e:LNj/G;

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b(Landroid/view/View;F)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;->a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "getViewLifecycleOwner(...)"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b$a;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;->b:LPj/c;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-direct {v0, p0, p2, v1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b$a;-><init>(LPj/c;FLkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x3

    .line 25
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final c(Landroid/view/View;I)V
    .locals 1

    .line 1
    const/4 p1, 0x1

    .line 2
    if-eq p2, p1, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p2, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;->b:LPj/c;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p2, v0}, LPj/c;->H(Ljava/lang/Throwable;)Z

    .line 12
    .line 13
    .line 14
    sget-object p2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 15
    .line 16
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;->a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 17
    .line 18
    iget-object p2, p2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Q:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 19
    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    sget-object v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;->VISIBLE:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;

    .line 23
    .line 24
    invoke-virtual {p2, v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->notifyShareLyricsLifetime(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$d;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;->c:Lkotlin/jvm/internal/B;

    .line 28
    .line 29
    iput-boolean p1, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    const-string p0, "mLyricsViewModel"

    .line 33
    .line 34
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0

    .line 38
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;->d:Lkotlin/jvm/internal/F;

    .line 39
    .line 40
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/common/actionsheet/v;

    .line 43
    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    iget-object p1, p1, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 47
    .line 48
    if-eqz p1, :cond_3

    .line 49
    .line 50
    invoke-virtual {p1, p0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$o$b;->e:LNj/G;

    .line 54
    .line 55
    invoke-static {p0}, LNj/H;->g(LNj/G;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    sget-object p1, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 62
    .line 63
    new-instance p1, Ljava/util/concurrent/CancellationException;

    .line 64
    .line 65
    const-string p2, "User is dragging the bottomsheet. Cancel transition animations if not already complete."

    .line 66
    .line 67
    invoke-direct {p1, p2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p0, p1}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 71
    .line 72
    .line 73
    :cond_4
    :goto_0
    return-void
.end method
