.class public Lcom/apple/android/music/common/views/ViewPagerSlidingTab;
.super Lcom/apple/android/music/common/views/q0;
.source "MusicApp"


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/views/ViewPagerSlidingTab;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/ViewPagerSlidingTab;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/common/views/q0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const p1, 0x7f0d0785

    .line 4
    iput p1, p0, Lcom/apple/android/music/common/views/q0;->d:I

    const p1, 0x7f0a0a9b

    .line 5
    iput p1, p0, Lcom/apple/android/music/common/views/q0;->e:I

    .line 6
    new-instance p1, Lcom/apple/android/music/common/views/t0;

    invoke-direct {p1, p0}, Lcom/apple/android/music/common/views/t0;-><init>(Lcom/apple/android/music/common/views/ViewPagerSlidingTab;)V

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/q0;->setCustomTabColorizer(Lcom/apple/android/music/common/views/q0$c;)V

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const p2, 0x7f060031

    .line 8
    invoke-virtual {p1, p2}, Landroid/content/Context;->getColor(I)I

    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    return-void
.end method
