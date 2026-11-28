.class public abstract Lcom/apple/android/music/common/views/N;
.super Landroid/widget/FrameLayout;
.source "MusicApp"


# instance fields
.field public final a:Lcom/apple/android/music/common/views/DancingProgressBar;

.field public b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/common/views/N;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/common/views/N;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    invoke-virtual {p0}, Lcom/apple/android/music/common/views/N;->getLayoutResource()I

    move-result p2

    const/4 p3, 0x1

    invoke-virtual {p1, p2, p0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    const p1, 0x7f0a02da

    .line 5
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/apple/android/music/common/views/DancingProgressBar;

    iput-object p1, p0, Lcom/apple/android/music/common/views/N;->a:Lcom/apple/android/music/common/views/DancingProgressBar;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    return-void
.end method

.method public b()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract getLayoutResource()I
.end method

.method public getPlaybackId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/N;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setPlaying(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/views/N;->a:Lcom/apple/android/music/common/views/DancingProgressBar;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/N;->b()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/DancingProgressBar;->b()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/DancingProgressBar;->a()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/N;->a()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public setPosition(I)V
    .locals 0

    .line 1
    return-void
.end method
