.class public final Lcom/apple/android/music/player/A$h;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/A;->W(Lcom/apple/android/music/player/A$a;IIIZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/CustomTextView;

.field public final synthetic b:Lcom/apple/android/music/player/A;

.field public final synthetic c:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/player/A;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/A$h;->a:Lcom/apple/android/music/common/views/CustomTextView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/A$h;->b:Lcom/apple/android/music/player/A;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/A$h;->c:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onAnimationStart(Landroid/animation/Animator;)V
    .locals 4

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/A$h;->a:Lcom/apple/android/music/common/views/CustomTextView;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, Lcom/apple/android/music/player/A$h;->b:Lcom/apple/android/music/player/A;

    .line 13
    .line 14
    iget v2, v1, Lcom/apple/android/music/player/A;->J:F

    .line 15
    .line 16
    cmpg-float v0, v0, v2

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/player/A$h;->c:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 22
    .line 23
    iget-boolean v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->q:Z

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/4 v2, 0x1

    .line 32
    new-array v2, v2, [Landroid/view/View;

    .line 33
    .line 34
    const/4 v3, 0x0

    .line 35
    aput-object p1, v2, v3

    .line 36
    .line 37
    iget p1, v1, Lcom/apple/android/music/player/A;->J:F

    .line 38
    .line 39
    invoke-static {v0, p1, v2}, Lcom/apple/android/music/player/A;->f0(FF[Landroid/view/View;)LN7/b;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    new-instance v0, Lcom/apple/android/music/player/A$h$a;

    .line 46
    .line 47
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/A$h$a;-><init>(Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, LN7/b;->start()V

    .line 54
    .line 55
    .line 56
    :cond_1
    :goto_0
    return-void
.end method
