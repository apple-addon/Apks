.class public final Lcom/apple/android/music/common/actionsheet/lyrics/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/v;

.field public final synthetic b:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/v;Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/h;->a:Lcom/apple/android/music/common/actionsheet/v;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/lyrics/h;->b:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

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
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/h;->a:Lcom/apple/android/music/common/actionsheet/v;

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/h;->b:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const p3, 0x7f060032

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p3}, Landroid/content/Context;->getColor(I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    invoke-virtual {p2, p0}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object p0, p1, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 29
    .line 30
    const/4 p1, 0x3

    .line 31
    invoke-virtual {p0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 32
    .line 33
    .line 34
    return-void
.end method
