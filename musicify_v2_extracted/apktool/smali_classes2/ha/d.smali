.class public final Lha/d;
.super Lv5/p;
.source "MusicApp"


# static fields
.field public static final g0:[Ljava/lang/String;


# instance fields
.field public final e0:Lha/d$a;

.field public final f0:Lha/d$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "ChangeTextureViewTransform:matrix"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lha/d;->g0:[Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lv5/p;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lha/d$a;

    .line 5
    .line 6
    const-class v1, Landroid/graphics/Matrix;

    .line 7
    .line 8
    const-string v2, "transform"

    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lha/d;->e0:Lha/d$a;

    .line 14
    .line 15
    new-instance v0, Lha/d$b;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v1, Landroid/animation/FloatEvaluator;

    .line 21
    .line 22
    invoke-direct {v1}, Landroid/animation/FloatEvaluator;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v1, v0, Lha/d$b;->a:Landroid/animation/FloatEvaluator;

    .line 26
    .line 27
    iput-object v0, p0, Lha/d;->f0:Lha/d$b;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final e(Lv5/v;)V
    .locals 1

    .line 1
    iget-object p0, p1, Lv5/v;->b:Landroid/view/View;

    .line 2
    .line 3
    instance-of v0, p0, Landroid/view/TextureView;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Landroid/view/TextureView;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v0}, Landroid/view/TextureView;->getTransform(Landroid/graphics/Matrix;)Landroid/graphics/Matrix;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget-object p1, p1, Lv5/v;->a:Ljava/util/HashMap;

    .line 15
    .line 16
    const-string v0, "ChangeTextureViewTransform:matrix"

    .line 17
    .line 18
    invoke-virtual {p1, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final h(Lv5/v;)V
    .locals 1

    .line 1
    iget-object p0, p1, Lv5/v;->b:Landroid/view/View;

    .line 2
    .line 3
    instance-of v0, p0, Landroid/view/TextureView;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Landroid/view/TextureView;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v0}, Landroid/view/TextureView;->getTransform(Landroid/graphics/Matrix;)Landroid/graphics/Matrix;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget-object p1, p1, Lv5/v;->a:Ljava/util/HashMap;

    .line 15
    .line 16
    const-string v0, "ChangeTextureViewTransform:matrix"

    .line 17
    .line 18
    invoke-virtual {p1, v0, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final l(Landroid/view/ViewGroup;Lv5/v;Lv5/v;)Landroid/animation/Animator;
    .locals 2

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    if-eqz p3, :cond_1

    .line 4
    .line 5
    iget-object p1, p2, Lv5/v;->a:Ljava/util/HashMap;

    .line 6
    .line 7
    const-string p2, "ChangeTextureViewTransform:matrix"

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p3, Lv5/v;->a:Ljava/util/HashMap;

    .line 16
    .line 17
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Landroid/graphics/Matrix;

    .line 29
    .line 30
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Landroid/graphics/Matrix;

    .line 35
    .line 36
    iget-object v0, p0, Lha/d;->e0:Lha/d$a;

    .line 37
    .line 38
    iget-object p0, p0, Lha/d;->f0:Lha/d$b;

    .line 39
    .line 40
    filled-new-array {p1, p2}, [Landroid/graphics/Matrix;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object p2, p3, Lv5/v;->b:Landroid/view/View;

    .line 45
    .line 46
    invoke-static {p2, v0, p0, p1}, Landroid/animation/ObjectAnimator;->ofObject(Ljava/lang/Object;Landroid/util/Property;Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ObjectAnimator;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 52
    return-object p0
.end method

.method public final r()[Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lha/d;->g0:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
