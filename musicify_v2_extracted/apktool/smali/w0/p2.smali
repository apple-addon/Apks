.class public final Lw0/p2;
.super Le/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw0/p2$b;,
        Lw0/p2$c;
    }
.end annotation


# instance fields
.field public d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public e:Lw0/O2;

.field public f:J

.field public final g:Landroid/view/View;

.field public final h:Lw0/o2;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Loi/a;Lw0/O2;JLandroid/view/View;LO1/n;LO1/c;Ljava/util/UUID;LI/c;LNj/G;)V
    .locals 12

    .line 1
    new-instance v0, Landroid/view/ContextThemeWrapper;

    .line 2
    invoke-virtual/range {p5 .. p5}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const v2, 0x7f1501ae

    .line 3
    invoke-direct {v0, v1, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Le/m;-><init>(Landroid/content/Context;I)V

    .line 5
    iput-object p1, p0, Lw0/p2;->d:Loi/a;

    .line 6
    iput-object p2, p0, Lw0/p2;->e:Lw0/O2;

    move-wide p1, p3

    .line 7
    iput-wide p1, p0, Lw0/p2;->f:J

    move-object/from16 p1, p5

    .line 8
    iput-object p1, p0, Lw0/p2;->g:Landroid/view/View;

    const/16 p2, 0x8

    int-to-float v0, p2

    .line 9
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object v2

    if-eqz v2, :cond_9

    const/4 v3, 0x1

    .line 10
    invoke-virtual {v2, v3}, Landroid/view/Window;->requestFeature(I)Z

    const v4, 0x106000d

    .line 11
    invoke-virtual {v2, v4}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 12
    invoke-static {v2, v1}, Lx2/T;->a(Landroid/view/Window;Z)V

    .line 13
    new-instance v4, Lw0/o2;

    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v5

    invoke-direct {v4, v5, v2}, Lw0/o2;-><init>(Landroid/content/Context;Landroid/view/Window;)V

    .line 14
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Dialog:"

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v6, p8

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const v6, 0x7f0a0292

    invoke-virtual {v4, v6, v5}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 15
    invoke-virtual {v4, v1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    move-object/from16 v5, p7

    .line 16
    invoke-interface {v5, v0}, LO1/c;->A1(F)F

    move-result v0

    invoke-virtual {v4, v0}, Landroid/view/View;->setElevation(F)V

    .line 17
    new-instance v0, Lw0/p2$a;

    .line 18
    invoke-direct {v0}, Landroid/view/ViewOutlineProvider;-><init>()V

    .line 19
    invoke-virtual {v4, v0}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 20
    iput-object v4, p0, Lw0/p2;->h:Lw0/o2;

    .line 21
    invoke-virtual {p0, v4}, Le/m;->setContentView(Landroid/view/View;)V

    .line 22
    invoke-static {p1}, LJc/a;->b(Landroid/view/View;)Landroidx/lifecycle/C;

    move-result-object v0

    invoke-static {v4, v0}, LJc/a;->e(Landroid/view/View;Landroidx/lifecycle/C;)V

    .line 23
    invoke-static {p1}, LD1/v;->d(Landroid/view/View;)Landroidx/lifecycle/g0;

    move-result-object v0

    invoke-static {v4, v0}, LD1/v;->k(Landroid/view/View;Landroidx/lifecycle/g0;)V

    .line 24
    invoke-static {p1}, LW/K;->d(Landroid/view/View;)Lk5/e;

    move-result-object p1

    .line 25
    invoke-static {v4, p1}, LW/K;->h(Landroid/view/View;Lk5/e;)V

    .line 26
    iget-object v6, p0, Lw0/p2;->d:Loi/a;

    iget-object v7, p0, Lw0/p2;->e:Lw0/O2;

    iget-wide v8, p0, Lw0/p2;->f:J

    move-object v5, p0

    move-object/from16 v10, p6

    invoke-virtual/range {v5 .. v10}, Lw0/p2;->c(Loi/a;Lw0/O2;JLO1/n;)V

    .line 27
    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    .line 28
    new-instance v0, Lx2/v;

    invoke-direct {v0, p1}, Lx2/v;-><init>(Landroid/view/View;)V

    .line 29
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x23

    if-lt p1, v4, :cond_0

    .line 30
    new-instance p1, Lx2/W$c;

    .line 31
    invoke-direct {p1, v2, v0}, Lx2/W$a;-><init>(Landroid/view/Window;Lx2/v;)V

    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Lx2/W$a;

    invoke-direct {p1, v2, v0}, Lx2/W$a;-><init>(Landroid/view/Window;Lx2/v;)V

    .line 33
    :goto_0
    iget-object v0, p0, Lw0/p2;->e:Lw0/O2;

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    iget-wide v6, p0, Lw0/p2;->f:J

    .line 36
    sget-wide v8, LV0/y;->h:J

    .line 37
    invoke-static {v6, v7, v8, v9}, LV0/y;->c(JJ)Z

    move-result v0

    const-wide/high16 v10, 0x3fe0000000000000L    # 0.5

    if-nez v0, :cond_1

    invoke-static {v6, v7}, LF3/m;->D(J)F

    move-result v0

    float-to-double v6, v0

    cmpg-double v0, v6, v10

    if-gtz v0, :cond_1

    move v0, v3

    goto :goto_1

    :cond_1
    move v0, v1

    .line 38
    :goto_1
    iget-object v2, p1, Lx2/W$a;->c:Landroid/view/Window;

    iget-object v4, p1, Lx2/W$a;->a:Landroid/view/WindowInsetsController;

    const/16 v6, 0x2000

    if-eqz v0, :cond_3

    if-eqz v2, :cond_2

    .line 39
    invoke-virtual {p1, v6}, Lx2/W$a;->d(I)V

    .line 40
    :cond_2
    invoke-interface {v4, p2, p2}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    goto :goto_2

    :cond_3
    if-eqz v2, :cond_4

    .line 41
    invoke-virtual {p1, v6}, Lx2/W$a;->e(I)V

    .line 42
    :cond_4
    invoke-interface {v4, v1, p2}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 43
    :goto_2
    iget-object p2, p0, Lw0/p2;->e:Lw0/O2;

    .line 44
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    iget-wide v6, p0, Lw0/p2;->f:J

    .line 46
    invoke-static {v6, v7, v8, v9}, LV0/y;->c(JJ)Z

    move-result p2

    if-nez p2, :cond_5

    invoke-static {v6, v7}, LF3/m;->D(J)F

    move-result p2

    float-to-double v6, p2

    cmpg-double p2, v6, v10

    if-gtz p2, :cond_5

    goto :goto_3

    :cond_5
    move v3, v1

    .line 47
    :goto_3
    iget-object p2, p1, Lx2/W$a;->c:Landroid/view/Window;

    const/16 v0, 0x10

    if-eqz v3, :cond_7

    if-eqz p2, :cond_6

    .line 48
    invoke-virtual {p1, v0}, Lx2/W$a;->d(I)V

    .line 49
    :cond_6
    invoke-interface {v4, v0, v0}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    goto :goto_4

    :cond_7
    if-eqz p2, :cond_8

    .line 50
    invoke-virtual {p1, v0}, Lx2/W$a;->e(I)V

    .line 51
    :cond_8
    invoke-interface {v4, v1, v0}, Landroid/view/WindowInsetsController;->setSystemBarsAppearance(II)V

    .line 52
    :goto_4
    iget-object p1, p0, Le/m;->c:Le/y;

    .line 53
    new-instance p2, Lw0/p2$b;

    .line 54
    iget-object v0, p0, Lw0/p2;->e:Lw0/O2;

    .line 55
    iget-boolean v0, v0, Lw0/O2;->b:Z

    .line 56
    new-instance v1, LO/l;

    const/16 v2, 0x9

    invoke-direct {v1, p0, v2}, LO/l;-><init>(Ljava/lang/Object;I)V

    move-object/from16 v2, p9

    move-object/from16 v3, p10

    .line 57
    invoke-direct {p2, v0, v3, v2, v1}, Lw0/p2$b;-><init>(ZLNj/G;LI/c;LO/l;)V

    .line 58
    invoke-virtual {p1, p0, p2}, Le/y;->a(Landroidx/lifecycle/C;Le/t;)V

    return-void

    .line 59
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Dialog has no window"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final c(Loi/a;Lw0/O2;JLO1/n;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lw0/O2;",
            "J",
            "LO1/n;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw0/p2;->d:Loi/a;

    .line 2
    .line 3
    iput-object p2, p0, Lw0/p2;->e:Lw0/O2;

    .line 4
    .line 5
    iput-wide p3, p0, Lw0/p2;->f:J

    .line 6
    .line 7
    iget-object p1, p2, Lw0/O2;->a:LS1/U;

    .line 8
    .line 9
    iget-object p2, p0, Lw0/p2;->g:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    instance-of p3, p2, Landroid/view/WindowManager$LayoutParams;

    .line 20
    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    check-cast p2, Landroid/view/WindowManager$LayoutParams;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p2, 0x0

    .line 27
    :goto_0
    const/4 p3, 0x0

    .line 28
    const/4 p4, 0x1

    .line 29
    const/16 v0, 0x2000

    .line 30
    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    iget p2, p2, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 34
    .line 35
    and-int/2addr p2, v0

    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    move p2, p4

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move p2, p3

    .line 41
    :goto_1
    sget-object v1, Lx0/x;->a:[I

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    aget p1, v1, p1

    .line 48
    .line 49
    const/4 v1, 0x2

    .line 50
    if-eq p1, p4, :cond_4

    .line 51
    .line 52
    if-eq p1, v1, :cond_3

    .line 53
    .line 54
    const/4 v2, 0x3

    .line 55
    if-ne p1, v2, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    new-instance p0, Lai/n;

    .line 59
    .line 60
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 61
    .line 62
    .line 63
    throw p0

    .line 64
    :cond_3
    move p2, p4

    .line 65
    goto :goto_2

    .line 66
    :cond_4
    move p2, p3

    .line 67
    :goto_2
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    if-eqz p2, :cond_5

    .line 75
    .line 76
    move p2, v0

    .line 77
    goto :goto_3

    .line 78
    :cond_5
    const/16 p2, -0x2001

    .line 79
    .line 80
    :goto_3
    invoke-virtual {p1, p2, v0}, Landroid/view/Window;->setFlags(II)V

    .line 81
    .line 82
    .line 83
    sget-object p1, Lw0/p2$c;->a:[I

    .line 84
    .line 85
    invoke-virtual {p5}, Ljava/lang/Enum;->ordinal()I

    .line 86
    .line 87
    .line 88
    move-result p2

    .line 89
    aget p1, p1, p2

    .line 90
    .line 91
    if-eq p1, p4, :cond_7

    .line 92
    .line 93
    if-ne p1, v1, :cond_6

    .line 94
    .line 95
    move p3, p4

    .line 96
    goto :goto_4

    .line 97
    :cond_6
    new-instance p0, Lai/n;

    .line 98
    .line 99
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 100
    .line 101
    .line 102
    throw p0

    .line 103
    :cond_7
    :goto_4
    iget-object p1, p0, Lw0/p2;->h:Lw0/o2;

    .line 104
    .line 105
    invoke-virtual {p1, p3}, Landroid/view/View;->setLayoutDirection(I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-eqz p1, :cond_8

    .line 113
    .line 114
    const/4 p2, -0x1

    .line 115
    invoke-virtual {p1, p2, p2}, Landroid/view/Window;->setLayout(II)V

    .line 116
    .line 117
    .line 118
    :cond_8
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    if-eqz p0, :cond_9

    .line 123
    .line 124
    const/16 p1, 0x30

    .line 125
    .line 126
    invoke-virtual {p0, p1}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 127
    .line 128
    .line 129
    :cond_9
    return-void
.end method

.method public final cancel()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lw0/p2;->d:Loi/a;

    .line 8
    .line 9
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    :cond_0
    return p1
.end method
