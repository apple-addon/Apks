.class public final Lcom/apple/android/music/library/fragments/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

.field public final synthetic b:Lm1/A;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;Lm1/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/m;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/m;->b:Lm1/A;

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
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/m;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 5
    .line 6
    iget-object p2, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->o0:Lq8/s8;

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iget-object p2, p2, Lq8/s8;->g0:Lq8/T0;

    .line 11
    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    iget-object p2, p2, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    iget-object p3, p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->j0:Landroid/view/View;

    .line 19
    .line 20
    const/4 p4, 0x0

    .line 21
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/m;->b:Lm1/A;

    .line 22
    .line 23
    invoke-virtual {p1, p2, p3, p4, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer(LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-static {}, Lja/Y;->w()V

    .line 27
    .line 28
    .line 29
    return-void
.end method
