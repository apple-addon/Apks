.class public final Lha/c;
.super Lv5/p;
.source "MusicApp"


# static fields
.field public static final f0:[Ljava/lang/String;


# instance fields
.field public final e0:Lha/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "ChangeCornerRadius:radius"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lha/c;->f0:[Ljava/lang/String;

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
    new-instance v0, Lha/c$a;

    .line 5
    .line 6
    const-class v1, Ljava/lang/Float;

    .line 7
    .line 8
    const-string v2, "cornerRadius"

    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lha/c;->e0:Lha/c$a;

    .line 14
    .line 15
    return-void
.end method

.method public static K(Lv5/v;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lv5/v;->b:Landroid/view/View;

    .line 2
    .line 3
    instance-of v1, v0, Landroidx/cardview/widget/CardView;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Landroidx/cardview/widget/CardView;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/cardview/widget/CardView;->getRadius()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v1, Landroid/graphics/Outline;

    .line 15
    .line 16
    invoke-direct {v1}, Landroid/graphics/Outline;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getOutlineProvider()Landroid/view/ViewOutlineProvider;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v2, v0, v1}, Landroid/view/ViewOutlineProvider;->getOutline(Landroid/view/View;Landroid/graphics/Outline;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/graphics/Outline;->getRadius()F

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    :goto_0
    iget-object p0, p0, Lv5/v;->a:Ljava/util/HashMap;

    .line 31
    .line 32
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    const-string v1, "ChangeCornerRadius:radius"

    .line 37
    .line 38
    invoke-virtual {p0, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final e(Lv5/v;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lha/c;->K(Lv5/v;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final h(Lv5/v;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lha/c;->K(Lv5/v;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final l(Landroid/view/ViewGroup;Lv5/v;Lv5/v;)Landroid/animation/Animator;
    .locals 3

    .line 1
    const/4 p1, 0x1

    .line 2
    if-eqz p2, :cond_1

    .line 3
    .line 4
    if-nez p3, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p3, Lv5/v;->b:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p2, Lv5/v;->a:Ljava/util/HashMap;

    .line 13
    .line 14
    const-string v1, "ChangeCornerRadius:radius"

    .line 15
    .line 16
    invoke-virtual {p2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Ljava/lang/Float;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    iget-object p3, p3, Lv5/v;->a:Ljava/util/HashMap;

    .line 27
    .line 28
    invoke-virtual {p3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    check-cast p3, Ljava/lang/Float;

    .line 33
    .line 34
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 35
    .line 36
    .line 37
    move-result p3

    .line 38
    iget-object p0, p0, Lha/c;->e0:Lha/c$a;

    .line 39
    .line 40
    const/4 v1, 0x2

    .line 41
    new-array v1, v1, [F

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    aput p2, v1, v2

    .line 45
    .line 46
    aput p3, v1, p1

    .line 47
    .line 48
    invoke-static {v0, p0, v1}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Landroid/util/Property;[F)Landroid/animation/ObjectAnimator;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 54
    return-object p0
.end method

.method public final r()[Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lha/c;->f0:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
