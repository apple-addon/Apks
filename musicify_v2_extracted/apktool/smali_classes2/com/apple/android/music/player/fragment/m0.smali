.class public final Lcom/apple/android/music/player/fragment/m0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/a;

.field public final synthetic b:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

.field public final synthetic c:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;Lcom/apple/android/music/common/fragment/a;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/m0;->c:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/m0;->a:Lcom/apple/android/music/common/fragment/a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/m0;->b:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m0;->a:Lcom/apple/android/music/common/fragment/a;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/apple/android/music/player/fragment/m;

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/player/fragment/m;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/m;->D1()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/m0;->c:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 13
    .line 14
    iget-object v2, v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 15
    .line 16
    iget-object v3, v0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 17
    .line 18
    iput-object v2, v3, Lcom/apple/android/music/player/e1;->T:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 19
    .line 20
    sget-object v2, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->SONG:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/m0;->b:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 23
    .line 24
    if-eq p0, v2, :cond_0

    .line 25
    .line 26
    iget-object p0, v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 27
    .line 28
    if-ne p0, v2, :cond_2

    .line 29
    .line 30
    :cond_0
    iget-object p0, v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 31
    .line 32
    if-ne p0, v2, :cond_1

    .line 33
    .line 34
    const/4 p0, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 p0, 0x0

    .line 37
    :goto_0
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getSharedElementEnterTransition()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lv5/p;

    .line 42
    .line 43
    invoke-static {v1, p0, v0}, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->h1(Lcom/apple/android/music/player/fragment/PlayerMainFragment;ZLv5/p;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    return-void
.end method
