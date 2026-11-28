.class public final Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;
.super Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player2/FullScreenVideoViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/accessibility/CaptioningManager$CaptioningChangeListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onFontScaleChanged(F)V
    .locals 14

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->getSelectedSubtitleStyle()LQj/x0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/apple/android/music/player2/a;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    new-instance v1, Lcom/apple/android/music/player2/a;

    .line 16
    .line 17
    iget-boolean v11, v0, Lcom/apple/android/music/player2/a;->j:Z

    .line 18
    .line 19
    iget-object v12, v0, Lcom/apple/android/music/player2/a;->k:Landroid/graphics/Typeface;

    .line 20
    .line 21
    iget v2, v0, Lcom/apple/android/music/player2/a;->a:I

    .line 22
    .line 23
    iget-boolean v3, v0, Lcom/apple/android/music/player2/a;->b:Z

    .line 24
    .line 25
    iget v4, v0, Lcom/apple/android/music/player2/a;->c:I

    .line 26
    .line 27
    iget-boolean v5, v0, Lcom/apple/android/music/player2/a;->d:Z

    .line 28
    .line 29
    iget v6, v0, Lcom/apple/android/music/player2/a;->e:I

    .line 30
    .line 31
    iget-boolean v7, v0, Lcom/apple/android/music/player2/a;->f:Z

    .line 32
    .line 33
    iget v8, v0, Lcom/apple/android/music/player2/a;->g:I

    .line 34
    .line 35
    iget-boolean v9, v0, Lcom/apple/android/music/player2/a;->h:Z

    .line 36
    .line 37
    iget v10, v0, Lcom/apple/android/music/player2/a;->i:I

    .line 38
    .line 39
    move v13, p1

    .line 40
    invoke-direct/range {v1 .. v13}, Lcom/apple/android/music/player2/a;-><init>(IZIZIZIZIZLandroid/graphics/Typeface;F)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move v13, p1

    .line 45
    new-instance v1, Lcom/apple/android/music/player2/a;

    .line 46
    .line 47
    const/16 p1, 0x7ff

    .line 48
    .line 49
    invoke-direct {v1, v13, p1}, Lcom/apple/android/music/player2/a;-><init>(FI)V

    .line 50
    .line 51
    .line 52
    :goto_0
    invoke-static {p0, v1}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->access$setCaptionStyle(Lcom/apple/android/music/player2/FullScreenVideoViewModel;Lcom/apple/android/music/player2/a;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final onUserStyleChanged(Landroid/view/accessibility/CaptioningManager$CaptionStyle;)V
    .locals 1

    .line 1
    const-string v0, "userStyle"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/player2/FullScreenVideoViewModel$c;->a:Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->access$getCaptionMgr$p(Lcom/apple/android/music/player2/FullScreenVideoViewModel;)Landroid/view/accessibility/CaptioningManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/accessibility/CaptioningManager;->getFontScale()F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    :goto_0
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->setCaptionStyle(Landroid/view/accessibility/CaptioningManager$CaptionStyle;Ljava/lang/Float;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
