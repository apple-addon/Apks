.class public final Lcom/apple/android/music/player/A$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/A;->W(Lcom/apple/android/music/player/A$a;IIIZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public a:Ljava/lang/Float;

.field public b:Ljava/lang/Integer;

.field public final synthetic c:Lcom/apple/android/music/common/views/CustomTextView;

.field public final synthetic d:Lcom/apple/android/music/player/h;

.field public final synthetic e:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/player/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/A$f;->c:Lcom/apple/android/music/common/views/CustomTextView;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/A$f;->d:Lcom/apple/android/music/player/h;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/player/A$f;->e:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 3

    .line 1
    const-string v0, "animation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/player/A$f;->a:Ljava/lang/Float;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/player/A$f;->c:Lcom/apple/android/music/common/views/CustomTextView;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1}, Landroid/view/View;->getScaleX()F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/apple/android/music/player/A$f;->a:Ljava/lang/Float;

    .line 21
    .line 22
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/A$f;->b:Ljava/lang/Integer;

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/widget/TextView;->getShadowColor()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/apple/android/music/player/A$f;->b:Ljava/lang/Integer;

    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/player/A$f;->a:Ljava/lang/Float;

    .line 41
    .line 42
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/player/A$f;->b:Ljava/lang/Integer;

    .line 46
    .line 47
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    int-to-float v2, v2

    .line 52
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    sub-float/2addr v2, p1

    .line 57
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget v2, p0, Lcom/apple/android/music/player/A$f;->e:I

    .line 62
    .line 63
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget-object p0, p0, Lcom/apple/android/music/player/A$f;->d:Lcom/apple/android/music/player/h;

    .line 68
    .line 69
    invoke-virtual {p0, v0, v1, p1, v2}, Lcom/apple/android/music/player/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    return-void
.end method
