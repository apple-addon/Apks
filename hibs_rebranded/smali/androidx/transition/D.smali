.class public Landroidx/transition/D;
.super Landroidx/transition/q0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/transition/D$g;,
        Landroidx/transition/D$i;,
        Landroidx/transition/D$h;,
        Landroidx/transition/D$j;
    }
.end annotation


# static fields
.field public static final c:Landroid/animation/TimeInterpolator;

.field public static final d:Landroid/animation/TimeInterpolator;

.field public static final e:Ljava/lang/String; = "android:slide:screenPosition"

.field public static final f:Landroidx/transition/D$g;

.field public static final g:Landroidx/transition/D$g;

.field public static final h:Landroidx/transition/D$g;

.field public static final i:Landroidx/transition/D$g;

.field public static final j:Landroidx/transition/D$g;

.field public static final k:Landroidx/transition/D$g;


# instance fields
.field public a:Landroidx/transition/D$g;

.field public b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/transition/D;->c:Landroid/animation/TimeInterpolator;

    .line 7
    .line 8
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Landroidx/transition/D;->d:Landroid/animation/TimeInterpolator;

    .line 14
    .line 15
    new-instance v0, Landroidx/transition/D$a;

    .line 16
    .line 17
    invoke-direct {v0}, Landroidx/transition/D$a;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Landroidx/transition/D;->f:Landroidx/transition/D$g;

    .line 21
    .line 22
    new-instance v0, Landroidx/transition/D$b;

    .line 23
    .line 24
    invoke-direct {v0}, Landroidx/transition/D$b;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Landroidx/transition/D;->g:Landroidx/transition/D$g;

    .line 28
    .line 29
    new-instance v0, Landroidx/transition/D$c;

    .line 30
    .line 31
    invoke-direct {v0}, Landroidx/transition/D$c;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Landroidx/transition/D;->h:Landroidx/transition/D$g;

    .line 35
    .line 36
    new-instance v0, Landroidx/transition/D$d;

    .line 37
    .line 38
    invoke-direct {v0}, Landroidx/transition/D$d;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Landroidx/transition/D;->i:Landroidx/transition/D$g;

    .line 42
    .line 43
    new-instance v0, Landroidx/transition/D$e;

    .line 44
    .line 45
    invoke-direct {v0}, Landroidx/transition/D$e;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Landroidx/transition/D;->j:Landroidx/transition/D$g;

    .line 49
    .line 50
    new-instance v0, Landroidx/transition/D$f;

    .line 51
    .line 52
    invoke-direct {v0}, Landroidx/transition/D$f;-><init>()V

    .line 53
    .line 54
    .line 55
    sput-object v0, Landroidx/transition/D;->k:Landroidx/transition/D$g;

    .line 56
    .line 57
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/transition/q0;-><init>()V

    .line 2
    sget-object v0, Landroidx/transition/D;->k:Landroidx/transition/D$g;

    iput-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    const/16 v0, 0x50

    .line 3
    iput v0, p0, Landroidx/transition/D;->b:I

    .line 4
    invoke-virtual {p0, v0}, Landroidx/transition/D;->w(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 5
    invoke-direct {p0}, Landroidx/transition/q0;-><init>()V

    .line 6
    sget-object v0, Landroidx/transition/D;->k:Landroidx/transition/D$g;

    iput-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    const/16 v0, 0x50

    .line 7
    iput v0, p0, Landroidx/transition/D;->b:I

    .line 8
    invoke-virtual {p0, p1}, Landroidx/transition/D;->w(I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3
    .param p1    # Landroid/content/Context;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 9
    invoke-direct {p0, p1, p2}, Landroidx/transition/q0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 10
    sget-object v0, Landroidx/transition/D;->k:Landroidx/transition/D$g;

    iput-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    const/16 v0, 0x50

    .line 11
    iput v0, p0, Landroidx/transition/D;->b:I

    .line 12
    sget-object v1, Landroidx/transition/E;->h:[I

    invoke-virtual {p1, p2, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 13
    check-cast p2, Lorg/xmlpull/v1/XmlPullParser;

    const-string v1, "slideEdge"

    const/4 v2, 0x0

    invoke-static {p1, p2, v1, v2, v0}, LL/n;->k(Landroid/content/res/TypedArray;Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;II)I

    move-result p2

    .line 14
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 15
    invoke-virtual {p0, p2}, Landroidx/transition/D;->w(I)V

    return-void
.end method

.method private captureValues(Landroidx/transition/Y;)V
    .locals 2

    .line 1
    iget-object v0, p1, Landroidx/transition/Y;->b:Landroid/view/View;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    new-array v1, v1, [I

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p1, Landroidx/transition/Y;->a:Ljava/util/Map;

    .line 10
    .line 11
    const-string v0, "android:slide:screenPosition"

    .line 12
    .line 13
    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public captureEndValues(Landroidx/transition/Y;)V
    .locals 0
    .param p1    # Landroidx/transition/Y;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/q0;->captureEndValues(Landroidx/transition/Y;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Landroidx/transition/D;->captureValues(Landroidx/transition/Y;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public captureStartValues(Landroidx/transition/Y;)V
    .locals 0
    .param p1    # Landroidx/transition/Y;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/q0;->captureStartValues(Landroidx/transition/Y;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Landroidx/transition/D;->captureValues(Landroidx/transition/Y;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public isSeekingSupported()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public onAppear(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/Y;Landroidx/transition/Y;)Landroid/animation/Animator;
    .locals 10
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Landroidx/transition/Y;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p4    # Landroidx/transition/Y;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    iget-object p3, p4, Landroidx/transition/Y;->a:Ljava/util/Map;

    .line 6
    .line 7
    const-string v0, "android:slide:screenPosition"

    .line 8
    .line 9
    invoke-interface {p3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    check-cast p3, [I

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getTranslationX()F

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    invoke-virtual {p2}, Landroid/view/View;->getTranslationY()F

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    iget-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    .line 24
    .line 25
    invoke-interface {v0, p1, p2}, Landroidx/transition/D$g;->b(Landroid/view/ViewGroup;Landroid/view/View;)F

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    iget-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    .line 30
    .line 31
    invoke-interface {v0, p1, p2}, Landroidx/transition/D$g;->a(Landroid/view/ViewGroup;Landroid/view/View;)F

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    const/4 p1, 0x0

    .line 36
    aget v2, p3, p1

    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    aget v3, p3, p1

    .line 40
    .line 41
    sget-object v8, Landroidx/transition/D;->c:Landroid/animation/TimeInterpolator;

    .line 42
    .line 43
    move-object v0, p2

    .line 44
    move-object v1, p4

    .line 45
    move-object v9, p0

    .line 46
    invoke-static/range {v0 .. v9}, Landroidx/transition/a0;->a(Landroid/view/View;Landroidx/transition/Y;IIFFFFLandroid/animation/TimeInterpolator;Landroidx/transition/F;)Landroid/animation/Animator;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

.method public onDisappear(Landroid/view/ViewGroup;Landroid/view/View;Landroidx/transition/Y;Landroidx/transition/Y;)Landroid/animation/Animator;
    .locals 10
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p3    # Landroidx/transition/Y;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p4    # Landroidx/transition/Y;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    iget-object p4, p3, Landroidx/transition/Y;->a:Ljava/util/Map;

    .line 6
    .line 7
    const-string v0, "android:slide:screenPosition"

    .line 8
    .line 9
    invoke-interface {p4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p4

    .line 13
    check-cast p4, [I

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getTranslationX()F

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    invoke-virtual {p2}, Landroid/view/View;->getTranslationY()F

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    iget-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    .line 24
    .line 25
    invoke-interface {v0, p1, p2}, Landroidx/transition/D$g;->b(Landroid/view/ViewGroup;Landroid/view/View;)F

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    iget-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    .line 30
    .line 31
    invoke-interface {v0, p1, p2}, Landroidx/transition/D$g;->a(Landroid/view/ViewGroup;Landroid/view/View;)F

    .line 32
    .line 33
    .line 34
    move-result v7

    .line 35
    const/4 p1, 0x0

    .line 36
    aget v2, p4, p1

    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    aget v3, p4, p1

    .line 40
    .line 41
    sget-object v8, Landroidx/transition/D;->d:Landroid/animation/TimeInterpolator;

    .line 42
    .line 43
    move-object v0, p2

    .line 44
    move-object v1, p3

    .line 45
    move-object v9, p0

    .line 46
    invoke-static/range {v0 .. v9}, Landroidx/transition/a0;->a(Landroid/view/View;Landroidx/transition/Y;IIFFFFLandroid/animation/TimeInterpolator;Landroidx/transition/F;)Landroid/animation/Animator;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

.method public v()I
    .locals 1

    .line 1
    iget v0, p0, Landroidx/transition/D;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public w(I)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p1, v0, :cond_5

    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    if-eq p1, v0, :cond_4

    .line 6
    .line 7
    const/16 v0, 0x30

    .line 8
    .line 9
    if-eq p1, v0, :cond_3

    .line 10
    .line 11
    const/16 v0, 0x50

    .line 12
    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const v0, 0x800003

    .line 16
    .line 17
    .line 18
    if-eq p1, v0, :cond_1

    .line 19
    .line 20
    const v0, 0x800005

    .line 21
    .line 22
    .line 23
    if-ne p1, v0, :cond_0

    .line 24
    .line 25
    sget-object v0, Landroidx/transition/D;->j:Landroidx/transition/D$g;

    .line 26
    .line 27
    iput-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 31
    .line 32
    const-string v0, "Invalid slide direction"

    .line 33
    .line 34
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_1
    sget-object v0, Landroidx/transition/D;->g:Landroidx/transition/D$g;

    .line 39
    .line 40
    iput-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    sget-object v0, Landroidx/transition/D;->k:Landroidx/transition/D$g;

    .line 44
    .line 45
    iput-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    sget-object v0, Landroidx/transition/D;->h:Landroidx/transition/D$g;

    .line 49
    .line 50
    iput-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_4
    sget-object v0, Landroidx/transition/D;->i:Landroidx/transition/D$g;

    .line 54
    .line 55
    iput-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_5
    sget-object v0, Landroidx/transition/D;->f:Landroidx/transition/D$g;

    .line 59
    .line 60
    iput-object v0, p0, Landroidx/transition/D;->a:Landroidx/transition/D$g;

    .line 61
    .line 62
    :goto_0
    iput p1, p0, Landroidx/transition/D;->b:I

    .line 63
    .line 64
    new-instance v0, Landroidx/transition/C;

    .line 65
    .line 66
    invoke-direct {v0}, Landroidx/transition/C;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, p1}, Landroidx/transition/C;->k(I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v0}, Landroidx/transition/F;->setPropagation(Landroidx/transition/U;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method
