.class public final Lcom/apple/android/music/collection/mediaapi/fragment/V1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

.field public final synthetic b:Lm1/A;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;Lm1/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/V1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/V1;->b:Lm1/A;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object p0, p1, Lcom/apple/android/music/collection/mediaapi/fragment/V1;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 6
    .line 7
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->d:Lq8/tb;

    .line 8
    .line 9
    const/4 p3, 0x0

    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    iget-object p2, p2, Lq8/tb;->Z:Lq8/T0;

    .line 13
    .line 14
    iget-object p2, p2, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 15
    .line 16
    move-object p4, p1

    .line 17
    move-object p1, p2

    .line 18
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->c:Landroid/view/View;

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    const/4 p5, 0x4

    .line 23
    const/4 p6, 0x0

    .line 24
    const/4 p3, 0x0

    .line 25
    iget-object p4, p4, Lcom/apple/android/music/collection/mediaapi/fragment/V1;->b:Lm1/A;

    .line 26
    .line 27
    invoke-static/range {p0 .. p6}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer$default(Lcom/apple/android/music/common/BaseActivityFragment;LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    const-string p0, "collaborationToolbarTooltipViewLayout"

    .line 32
    .line 33
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p3

    .line 37
    :cond_1
    const-string p0, "mBinding"

    .line 38
    .line 39
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p3
.end method
