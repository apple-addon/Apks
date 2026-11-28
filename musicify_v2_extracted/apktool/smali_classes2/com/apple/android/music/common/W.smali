.class public final Lcom/apple/android/music/common/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/MainActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/W;->a:Lcom/apple/android/music/common/MainActivity;

    .line 5
    .line 6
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
    iget-object p0, p0, Lcom/apple/android/music/common/W;->a:Lcom/apple/android/music/common/MainActivity;

    .line 5
    .line 6
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    const p3, 0x7f050016

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    iget-object p3, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 18
    .line 19
    const/4 p4, 0x0

    .line 20
    const-string p5, "binding"

    .line 21
    .line 22
    if-eqz p3, :cond_7

    .line 23
    .line 24
    iget-object p3, p3, Lq8/S;->Z:Leightbitlab/com/blurview/BlurView;

    .line 25
    .line 26
    if-eqz p3, :cond_3

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->f1()Landroidx/drawerlayout/widget/DrawerLayout;

    .line 29
    .line 30
    .line 31
    move-result-object p6

    .line 32
    const/4 p7, 0x1

    .line 33
    if-eqz p6, :cond_1

    .line 34
    .line 35
    const p8, 0x800003

    .line 36
    .line 37
    .line 38
    invoke-virtual {p6, p8}, Landroidx/drawerlayout/widget/DrawerLayout;->e(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p6

    .line 42
    if-eqz p6, :cond_0

    .line 43
    .line 44
    invoke-static {p6}, Landroidx/drawerlayout/widget/DrawerLayout;->l(Landroid/view/View;)Z

    .line 45
    .line 46
    .line 47
    move-result p6

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 p6, 0x0

    .line 50
    :goto_0
    if-ne p6, p7, :cond_1

    .line 51
    .line 52
    const/4 p2, 0x0

    .line 53
    goto :goto_2

    .line 54
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 55
    .line 56
    .line 57
    move-result p6

    .line 58
    int-to-float p6, p6

    .line 59
    if-eqz p2, :cond_2

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    const/4 p7, -0x1

    .line 63
    :goto_1
    int-to-float p2, p7

    .line 64
    mul-float/2addr p2, p6

    .line 65
    :goto_2
    invoke-virtual {p3, p2}, Landroid/view/View;->setTranslationX(F)V

    .line 66
    .line 67
    .line 68
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 69
    .line 70
    if-eqz p0, :cond_6

    .line 71
    .line 72
    iget-object p0, p0, Lq8/S;->Z:Leightbitlab/com/blurview/BlurView;

    .line 73
    .line 74
    if-eqz p0, :cond_5

    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    if-eqz p2, :cond_4

    .line 81
    .line 82
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 83
    .line 84
    .line 85
    move-result p3

    .line 86
    iput p3, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 87
    .line 88
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    iput p1, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 93
    .line 94
    invoke-virtual {p0, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_4
    new-instance p0, Ljava/lang/NullPointerException;

    .line 99
    .line 100
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 101
    .line 102
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw p0

    .line 106
    :cond_5
    return-void

    .line 107
    :cond_6
    invoke-static {p5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p4

    .line 111
    :cond_7
    invoke-static {p5}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw p4
.end method
