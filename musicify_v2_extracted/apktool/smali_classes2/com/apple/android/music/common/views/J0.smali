.class public final Lcom/apple/android/music/common/views/J0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQ2/b$j;


# instance fields
.field public final a:Landroid/animation/ArgbEvaluator;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/common/views/VocalAttenuationControl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, Lcom/apple/android/music/common/views/J0;->b:Z

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/views/J0;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 7
    .line 8
    new-instance p1, Landroid/animation/ArgbEvaluator;

    .line 9
    .line 10
    invoke-direct {p1}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/music/common/views/J0;->a:Landroid/animation/ArgbEvaluator;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LQ2/b;FF)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ2/b<",
            "*>;FF)V"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    iget-boolean p3, p0, Lcom/apple/android/music/common/views/J0;->b:Z

    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    sget v0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->U:I

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, p1

    .line 10
    :goto_0
    if-eqz p3, :cond_1

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    sget p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->U:I

    .line 14
    .line 15
    :goto_1
    iget-object p3, p0, Lcom/apple/android/music/common/views/J0;->a:Landroid/animation/ArgbEvaluator;

    .line 16
    .line 17
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p3, p2, v0, p1}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    instance-of p2, p1, Ljava/lang/Integer;

    .line 30
    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    check-cast p1, Ljava/lang/Integer;

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    const/4 p1, 0x0

    .line 37
    :goto_2
    if-eqz p1, :cond_3

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iget-object p0, p0, Lcom/apple/android/music/common/views/J0;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 46
    .line 47
    iget-object p0, p0, Lq8/eg;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 50
    .line 51
    .line 52
    :cond_3
    return-void
.end method
