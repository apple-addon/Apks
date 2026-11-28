.class public final Lcom/apple/android/music/player/fragment/PlayerMainFragment$g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerMainFragment;->j1(Lcom/apple/android/music/storeapi/model/BagConfig;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/a;

.field public final synthetic b:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;Lcom/apple/android/music/common/fragment/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$g;->b:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$g;->a:Lcom/apple/android/music/common/fragment/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$g;->a:Lcom/apple/android/music/common/fragment/a;

    .line 2
    .line 3
    instance-of v1, v0, Lcom/apple/android/music/player/fragment/m;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/music/player/fragment/m;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/m;->D1()V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$g;->b:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/m;->a:Lcom/apple/android/music/player/e1;

    .line 17
    .line 18
    iput-object p0, v0, Lcom/apple/android/music/player/e1;->T:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 19
    .line 20
    :cond_0
    return-void
.end method
