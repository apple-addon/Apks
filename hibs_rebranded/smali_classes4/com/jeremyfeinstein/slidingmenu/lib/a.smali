.class public Lcom/jeremyfeinstein/slidingmenu/lib/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static b:Landroid/view/animation/Interpolator;


# instance fields
.field public a:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/jeremyfeinstein/slidingmenu/lib/a$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/jeremyfeinstein/slidingmenu/lib/a$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/jeremyfeinstein/slidingmenu/lib/a;->b:Landroid/view/animation/Interpolator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/jeremyfeinstein/slidingmenu/lib/a;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a;->a:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public b(Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/jeremyfeinstein/slidingmenu/lib/a;->c()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/jeremyfeinstein/slidingmenu/lib/a$f;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, Lcom/jeremyfeinstein/slidingmenu/lib/a$f;-><init>(Lcom/jeremyfeinstein/slidingmenu/lib/a;Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a;->a:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 10
    .line 11
    return-object v0
.end method

.method public final c()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a;->a:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/jeremyfeinstein/slidingmenu/lib/a$b;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/jeremyfeinstein/slidingmenu/lib/a$b;-><init>(Lcom/jeremyfeinstein/slidingmenu/lib/a;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a;->a:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public d(IIII)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;
    .locals 6

    .line 1
    sget-object v5, Lcom/jeremyfeinstein/slidingmenu/lib/a;->b:Landroid/view/animation/Interpolator;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    invoke-virtual/range {v0 .. v5}, Lcom/jeremyfeinstein/slidingmenu/lib/a;->e(IIIILandroid/view/animation/Interpolator;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public e(IIIILandroid/view/animation/Interpolator;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/jeremyfeinstein/slidingmenu/lib/a;->c()V

    .line 2
    .line 3
    .line 4
    new-instance v7, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;

    .line 5
    .line 6
    move-object v0, v7

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p5

    .line 9
    move v3, p1

    .line 10
    move v4, p2

    .line 11
    move v5, p3

    .line 12
    move v6, p4

    .line 13
    invoke-direct/range {v0 .. v6}, Lcom/jeremyfeinstein/slidingmenu/lib/a$d;-><init>(Lcom/jeremyfeinstein/slidingmenu/lib/a;Landroid/view/animation/Interpolator;IIII)V

    .line 14
    .line 15
    .line 16
    iput-object v7, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a;->a:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 17
    .line 18
    return-object v7
.end method

.method public f(IIII)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;
    .locals 6

    .line 1
    sget-object v5, Lcom/jeremyfeinstein/slidingmenu/lib/a;->b:Landroid/view/animation/Interpolator;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    invoke-virtual/range {v0 .. v5}, Lcom/jeremyfeinstein/slidingmenu/lib/a;->g(IIIILandroid/view/animation/Interpolator;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public g(IIIILandroid/view/animation/Interpolator;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/jeremyfeinstein/slidingmenu/lib/a;->c()V

    .line 2
    .line 3
    .line 4
    new-instance v7, Lcom/jeremyfeinstein/slidingmenu/lib/a$e;

    .line 5
    .line 6
    move-object v0, v7

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p5

    .line 9
    move v3, p1

    .line 10
    move v4, p2

    .line 11
    move v5, p3

    .line 12
    move v6, p4

    .line 13
    invoke-direct/range {v0 .. v6}, Lcom/jeremyfeinstein/slidingmenu/lib/a$e;-><init>(Lcom/jeremyfeinstein/slidingmenu/lib/a;Landroid/view/animation/Interpolator;IIII)V

    .line 14
    .line 15
    .line 16
    iput-object v7, p0, Lcom/jeremyfeinstein/slidingmenu/lib/a;->a:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 17
    .line 18
    return-object v7
.end method

.method public h(IIIIII)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;
    .locals 8

    .line 1
    sget-object v7, Lcom/jeremyfeinstein/slidingmenu/lib/a;->b:Landroid/view/animation/Interpolator;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    move v5, p5

    .line 9
    move v6, p6

    .line 10
    invoke-virtual/range {v0 .. v7}, Lcom/jeremyfeinstein/slidingmenu/lib/a;->i(IIIIIILandroid/view/animation/Interpolator;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public i(IIIIIILandroid/view/animation/Interpolator;)Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;
    .locals 10

    .line 1
    invoke-virtual {p0}, Lcom/jeremyfeinstein/slidingmenu/lib/a;->c()V

    .line 2
    .line 3
    .line 4
    new-instance v9, Lcom/jeremyfeinstein/slidingmenu/lib/a$c;

    .line 5
    .line 6
    move-object v0, v9

    .line 7
    move-object v1, p0

    .line 8
    move-object/from16 v2, p7

    .line 9
    .line 10
    move v3, p1

    .line 11
    move v4, p2

    .line 12
    move v5, p3

    .line 13
    move v6, p4

    .line 14
    move v7, p5

    .line 15
    move/from16 v8, p6

    .line 16
    .line 17
    invoke-direct/range {v0 .. v8}, Lcom/jeremyfeinstein/slidingmenu/lib/a$c;-><init>(Lcom/jeremyfeinstein/slidingmenu/lib/a;Landroid/view/animation/Interpolator;IIIIII)V

    .line 18
    .line 19
    .line 20
    move-object v0, p0

    .line 21
    iput-object v9, v0, Lcom/jeremyfeinstein/slidingmenu/lib/a;->a:Lcom/jeremyfeinstein/slidingmenu/lib/SlidingMenu$c;

    .line 22
    .line 23
    return-object v9
.end method
