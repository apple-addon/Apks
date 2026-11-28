.class public final Lcom/apple/android/music/common/views/I0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQ2/b$j;


# instance fields
.field public final a:Landroid/animation/ArgbEvaluator;

.field public final b:[I

.field public final synthetic c:Lcom/apple/android/music/common/views/VocalAttenuationControl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/I0;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 5
    .line 6
    new-instance v0, Landroid/animation/ArgbEvaluator;

    .line 7
    .line 8
    invoke-direct {v0}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/common/views/I0;->a:Landroid/animation/ArgbEvaluator;

    .line 12
    .line 13
    sget v0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->T:I

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->n(Z)[I

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/apple/android/music/common/views/I0;->b:[I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(LQ2/b;FF)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ2/b<",
            "*>;FF)V"
        }
    .end annotation

    .line 1
    sget p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->T:I

    .line 2
    .line 3
    iget-object p3, p0, Lcom/apple/android/music/common/views/I0;->a:Landroid/animation/ArgbEvaluator;

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p3, p2, v0, p1}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    instance-of p2, p1, Ljava/lang/Integer;

    .line 19
    .line 20
    if-eqz p2, :cond_2

    .line 21
    .line 22
    iget-object p2, p0, Lcom/apple/android/music/common/views/I0;->b:[I

    .line 23
    .line 24
    array-length p3, p2

    .line 25
    const/4 v0, 0x0

    .line 26
    move v1, v0

    .line 27
    :goto_0
    if-ge v0, p3, :cond_1

    .line 28
    .line 29
    aget v2, p2, v0

    .line 30
    .line 31
    add-int/lit8 v3, v1, 0x1

    .line 32
    .line 33
    sget v4, Lcom/apple/android/music/common/views/VocalAttenuationControl;->U:I

    .line 34
    .line 35
    if-eq v2, v4, :cond_0

    .line 36
    .line 37
    move-object v2, p1

    .line 38
    check-cast v2, Ljava/lang/Number;

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    aput v2, p2, v1

    .line 45
    .line 46
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 47
    .line 48
    move v1, v3

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/views/I0;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->f:Landroid/graphics/drawable/GradientDrawable;

    .line 53
    .line 54
    invoke-virtual {p0, p2}, Landroid/graphics/drawable/GradientDrawable;->setColors([I)V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-void
.end method
