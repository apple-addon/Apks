.class public final Lcom/apple/android/music/player/fragment/r0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/r0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/r0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-static {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->f1(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->f(Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->I(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;)V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->x(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a0:Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Landroid/view/View;

    .line 47
    .line 48
    iget v3, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 49
    .line 50
    invoke-virtual {v2, v1, v3}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$i;->c(Landroid/view/View;I)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->y:Lcom/apple/android/music/player/e1;

    .line 54
    .line 55
    iput-object v0, v1, Lcom/apple/android/music/player/e1;->T:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->m1()Landroidx/fragment/app/o;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    instance-of v1, p0, Lcom/apple/android/music/player/fragment/m;

    .line 62
    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    check-cast p0, Lcom/apple/android/music/player/fragment/m;

    .line 66
    .line 67
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 68
    .line 69
    iput-object v0, p0, Lcom/apple/android/music/player/e1;->T:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 70
    .line 71
    :cond_2
    return-void
.end method
