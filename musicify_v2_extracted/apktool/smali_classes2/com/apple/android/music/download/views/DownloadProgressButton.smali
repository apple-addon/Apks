.class public Lcom/apple/android/music/download/views/DownloadProgressButton;
.super Lcom/apple/android/music/common/views/i0;
.source "MusicApp"


# static fields
.field public static final synthetic e:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/views/i0;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/common/views/i0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/common/views/i0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method


# virtual methods
.method public getLayoutResource()I
    .locals 0

    .line 1
    const p0, 0x7f0d079c

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public getPauseIconResource()I
    .locals 0

    .line 1
    const p0, 0x7f080430

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public getPressedColor()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f060081

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public getProgressIconResource()I
    .locals 0

    .line 1
    const p0, 0x7f080431

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public getTintColor()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f060081

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getColor(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public setDownloadProgress(F)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v1, p1, v0

    .line 3
    .line 4
    if-lez v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, LK8/a;

    .line 24
    .line 25
    invoke-direct {v1, p0, p1}, LK8/a;-><init>(Lcom/apple/android/music/download/views/DownloadProgressButton;F)V

    .line 26
    .line 27
    .line 28
    sget-object p0, LFh/a;->e:LFh/a$j;

    .line 29
    .line 30
    invoke-virtual {v0, v1, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/i0;->setProgress(F)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/common/views/i0;->b:Lcom/apple/android/music/common/views/CircleView;

    .line 38
    .line 39
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->m(Landroid/view/View;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public setLoading(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/views/i0;->d:Landroid/widget/ProgressBar;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/i0;->d:Landroid/widget/ProgressBar;

    .line 11
    .line 12
    const/16 p1, 0x8

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
