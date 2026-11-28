.class public final LS1/L;
.super Lp1/a;
.source "MusicApp"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ViewConstructor"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS1/L$c;
    }
.end annotation


# static fields
.field public static final i0:LS1/L$a;


# instance fields
.field public final H:Z

.field public final L:LS1/P;

.field public final M:Landroid/view/WindowManager;

.field public final Q:Landroid/view/WindowManager$LayoutParams;

.field public T:LS1/S;

.field public U:LO1/n;

.field public final V:Lz0/C0;

.field public final W:Lz0/C0;

.field public a0:LO1/k;

.field public final b0:Lz0/M;

.field public final c0:Landroid/graphics/Rect;

.field public final d0:LM0/t;

.field public e0:LS1/C;

.field public final f0:Lz0/C0;

.field public g0:Z

.field public final h0:[I

.field public k:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public l:LS1/T;

.field public x:Ljava/lang/String;

.field public final y:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LS1/L$a;->a:LS1/L$a;

    .line 2
    .line 3
    sput-object v0, LS1/L;->i0:LS1/L$a;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Loi/a;LS1/T;Ljava/lang/String;Landroid/view/View;LO1/c;LS1/S;Ljava/util/UUID;Z)V
    .locals 5

    .line 1
    new-instance v0, LS1/P;

    .line 2
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x6

    const/4 v3, 0x0

    const/4 v4, 0x0

    .line 4
    invoke-direct {p0, v1, v3, v2, v4}, Lp1/a;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    iput-object p1, p0, LS1/L;->k:Loi/a;

    .line 6
    iput-object p2, p0, LS1/L;->l:LS1/T;

    .line 7
    iput-object p3, p0, LS1/L;->x:Ljava/lang/String;

    .line 8
    iput-object p4, p0, LS1/L;->y:Landroid/view/View;

    .line 9
    iput-boolean p8, p0, LS1/L;->H:Z

    .line 10
    iput-object v0, p0, LS1/L;->L:LS1/P;

    .line 11
    invoke-virtual {p4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    const-string p2, "window"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type android.view.WindowManager"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/view/WindowManager;

    iput-object p1, p0, LS1/L;->M:Landroid/view/WindowManager;

    .line 12
    new-instance p1, Landroid/view/WindowManager$LayoutParams;

    invoke-direct {p1}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    const p2, 0x800033

    .line 13
    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 14
    iget-object p2, p0, LS1/L;->l:LS1/T;

    invoke-static {p4}, LS1/k;->b(Landroid/view/View;)Z

    move-result p3

    .line 15
    iget-boolean p8, p2, LS1/T;->b:Z

    .line 16
    iget p2, p2, LS1/T;->a:I

    if-eqz p8, :cond_0

    if-eqz p3, :cond_0

    or-int/lit16 p2, p2, 0x2000

    goto :goto_0

    :cond_0
    if-eqz p8, :cond_1

    if-nez p3, :cond_1

    and-int/lit16 p2, p2, -0x2001

    .line 17
    :cond_1
    :goto_0
    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->flags:I

    const/16 p2, 0x3ea

    .line 18
    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->type:I

    .line 19
    invoke-virtual {p4}, Landroid/view/View;->getApplicationWindowToken()Landroid/os/IBinder;

    move-result-object p2

    iput-object p2, p1, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    const/4 p2, -0x2

    .line 20
    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 21
    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->height:I

    const/4 p2, -0x3

    .line 22
    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->format:I

    .line 23
    invoke-virtual {p4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f14040b

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/view/WindowManager$LayoutParams;->setTitle(Ljava/lang/CharSequence;)V

    .line 24
    iput-object p1, p0, LS1/L;->Q:Landroid/view/WindowManager$LayoutParams;

    .line 25
    iput-object p6, p0, LS1/L;->T:LS1/S;

    .line 26
    sget-object p1, LO1/n;->Ltr:LO1/n;

    iput-object p1, p0, LS1/L;->U:LO1/n;

    .line 27
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, LS1/L;->V:Lz0/C0;

    .line 28
    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, LS1/L;->W:Lz0/C0;

    .line 29
    new-instance p1, LS1/M;

    invoke-direct {p1, p0}, LS1/M;-><init>(LS1/L;)V

    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    move-result-object p1

    iput-object p1, p0, LS1/L;->b0:Lz0/M;

    const/16 p1, 0x8

    int-to-float p1, p1

    .line 30
    new-instance p2, Landroid/graphics/Rect;

    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    iput-object p2, p0, LS1/L;->c0:Landroid/graphics/Rect;

    .line 31
    new-instance p2, LM0/t;

    .line 32
    new-instance p3, LS1/O;

    const/4 p6, 0x0

    invoke-direct {p3, p0, p6}, LS1/O;-><init>(Ljava/lang/Object;I)V

    .line 33
    invoke-direct {p2, p3}, LM0/t;-><init>(Loi/l;)V

    iput-object p2, p0, LS1/L;->d0:LM0/t;

    const p2, 0x1020002

    .line 34
    invoke-virtual {p0, p2}, Landroid/view/View;->setId(I)V

    .line 35
    invoke-static {p4}, LJc/a;->b(Landroid/view/View;)Landroidx/lifecycle/C;

    move-result-object p2

    invoke-static {p0, p2}, LJc/a;->e(Landroid/view/View;Landroidx/lifecycle/C;)V

    .line 36
    invoke-static {p4}, LD1/v;->d(Landroid/view/View;)Landroidx/lifecycle/g0;

    move-result-object p2

    invoke-static {p0, p2}, LD1/v;->k(Landroid/view/View;Landroidx/lifecycle/g0;)V

    .line 37
    invoke-static {p4}, LW/K;->d(Landroid/view/View;)Lk5/e;

    move-result-object p2

    invoke-static {p0, p2}, LW/K;->h(Landroid/view/View;Lk5/e;)V

    .line 38
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Popup:"

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const p3, 0x7f0a0292

    invoke-virtual {p0, p3, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 39
    invoke-virtual {p0, v4}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 40
    invoke-interface {p5, p1}, LO1/c;->A1(F)F

    move-result p1

    invoke-virtual {p0, p1}, Landroid/view/View;->setElevation(F)V

    .line 41
    new-instance p1, LS1/K;

    .line 42
    invoke-direct {p1}, Landroid/view/ViewOutlineProvider;-><init>()V

    .line 43
    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 44
    sget-object p1, LS1/F;->a:LH0/h;

    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, LS1/L;->f0:Lz0/C0;

    const/4 p1, 0x2

    .line 45
    new-array p1, p1, [I

    iput-object p1, p0, LS1/L;->h0:[I

    return-void
.end method

.method private final getContent()Loi/p;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LS1/L;->f0:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Loi/p;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic getParams$ui$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final getParentLayoutCoordinates()Lm1/A;
    .locals 0

    .line 1
    iget-object p0, p0, LS1/L;->W:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lm1/A;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getVisibleDisplayBounds()LO1/k;
    .locals 4

    .line 1
    iget-object v0, p0, LS1/L;->L:LS1/P;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS1/L;->y:Landroid/view/View;

    .line 7
    .line 8
    iget-object p0, p0, LS1/L;->c0:Landroid/graphics/Rect;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 11
    .line 12
    .line 13
    sget-object v0, LS1/k;->a:Lz0/T;

    .line 14
    .line 15
    new-instance v0, LO1/k;

    .line 16
    .line 17
    iget v1, p0, Landroid/graphics/Rect;->left:I

    .line 18
    .line 19
    iget v2, p0, Landroid/graphics/Rect;->top:I

    .line 20
    .line 21
    iget v3, p0, Landroid/graphics/Rect;->right:I

    .line 22
    .line 23
    iget p0, p0, Landroid/graphics/Rect;->bottom:I

    .line 24
    .line 25
    invoke-direct {v0, v1, v2, v3, p0}, LO1/k;-><init>(IIII)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public static final synthetic j(LS1/L;)Lm1/A;
    .locals 0

    .line 1
    invoke-direct {p0}, LS1/L;->getParentLayoutCoordinates()Lm1/A;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final setContent(Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LS1/L;->f0:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setParentLayoutCoordinates(Lm1/A;)V
    .locals 0

    .line 1
    iget-object p0, p0, LS1/L;->W:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lz0/n;I)V
    .locals 5

    .line 1
    const v0, -0x331e2520

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x2

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v0, v1

    .line 18
    :goto_0
    or-int/2addr v0, p2

    .line 19
    and-int/lit8 v2, v0, 0x3

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v4, 0x1

    .line 23
    if-eq v2, v1, :cond_1

    .line 24
    .line 25
    move v1, v4

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move v1, v3

    .line 28
    :goto_1
    and-int/2addr v0, v4

    .line 29
    invoke-virtual {p1, v0, v1}, Lz0/q;->s(IZ)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-direct {p0}, LS1/L;->getContent()Loi/p;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v0, p1, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    invoke-virtual {p1}, Lz0/q;->I()V

    .line 48
    .line 49
    .line 50
    :goto_2
    invoke-virtual {p1}, Lz0/q;->a0()Lz0/S0;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    new-instance v0, LS1/L$b;

    .line 57
    .line 58
    invoke-direct {v0, p0, p2}, LS1/L$b;-><init>(LS1/L;I)V

    .line 59
    .line 60
    .line 61
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 62
    .line 63
    :cond_3
    return-void
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 3

    .line 1
    iget-object v0, p0, LS1/L;->l:LS1/T;

    .line 2
    .line 3
    iget-boolean v0, v0, LS1/T;->c:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x4

    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/16 v1, 0x6f

    .line 24
    .line 25
    if-ne v0, v1, :cond_5

    .line 26
    .line 27
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getKeyDispatcherState()Landroid/view/KeyEvent$DispatcherState;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_2
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v2, 0x1

    .line 43
    if-nez v1, :cond_3

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_3

    .line 50
    .line 51
    invoke-virtual {v0, p1, p0}, Landroid/view/KeyEvent$DispatcherState;->startTracking(Landroid/view/KeyEvent;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    return v2

    .line 55
    :cond_3
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-ne v1, v2, :cond_5

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Landroid/view/KeyEvent$DispatcherState;->isTracking(Landroid/view/KeyEvent;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_5

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCanceled()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-nez v0, :cond_5

    .line 72
    .line 73
    iget-object p0, p0, LS1/L;->k:Loi/a;

    .line 74
    .line 75
    if-eqz p0, :cond_4

    .line 76
    .line 77
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    :cond_4
    return v2

    .line 81
    :cond_5
    invoke-super {p0, p1}, Landroid/view/View;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    return p0
.end method

.method public final g(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lp1/a;->g(ZIIII)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LS1/L;->l:LS1/T;

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object p2, p0, LS1/L;->Q:Landroid/view/WindowManager$LayoutParams;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    iput p3, p2, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iput p1, p2, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 30
    .line 31
    iget-object p1, p0, LS1/L;->L:LS1/P;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, LS1/L;->M:Landroid/view/WindowManager;

    .line 37
    .line 38
    invoke-interface {p1, p0, p2}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final getCanCalculatePosition()Z
    .locals 0

    .line 1
    iget-object p0, p0, LS1/L;->b0:Lz0/M;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final getParams$ui()Landroid/view/WindowManager$LayoutParams;
    .locals 0

    .line 1
    iget-object p0, p0, LS1/L;->Q:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getParentLayoutDirection()LO1/n;
    .locals 0

    .line 1
    iget-object p0, p0, LS1/L;->U:LO1/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPopupContentSize-bOM6tXw()LO1/l;
    .locals 0

    .line 1
    iget-object p0, p0, LS1/L;->V:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LO1/l;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getPositionProvider()LS1/S;
    .locals 0

    .line 1
    iget-object p0, p0, LS1/L;->T:LS1/S;

    .line 2
    .line 3
    return-object p0
.end method

.method public getShouldCreateCompositionOnAttachedToWindow()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LS1/L;->g0:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSubCompositionView()Lp1/a;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getTestTag()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LS1/L;->x:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic getViewRoot()Landroid/view/View;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final h(II)V
    .locals 1

    .line 1
    iget-object p1, p0, LS1/L;->l:LS1/T;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LS1/L;->getVisibleDisplayBounds()LO1/k;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, LO1/k;->d()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    const/high16 v0, -0x80000000

    .line 15
    .line 16
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-virtual {p1}, LO1/k;->b()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    invoke-static {p1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-super {p0, p2, p1}, Lp1/a;->h(II)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final k(Lz0/x;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/x;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lp1/a;->setParentCompositionContext(Lz0/x;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p2}, LS1/L;->setContent(Loi/p;)V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, LS1/L;->g0:Z

    .line 9
    .line 10
    return-void
.end method

.method public final l(Loi/a;LS1/T;Ljava/lang/String;LO1/n;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LS1/T;",
            "Ljava/lang/String;",
            "LO1/n;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS1/L;->k:Loi/a;

    .line 2
    .line 3
    iput-object p3, p0, LS1/L;->x:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p1, p0, LS1/L;->l:LS1/T;

    .line 6
    .line 7
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, LS1/L;->Q:Landroid/view/WindowManager$LayoutParams;

    .line 18
    .line 19
    iput-object p2, p0, LS1/L;->l:LS1/T;

    .line 20
    .line 21
    iget-object p3, p0, LS1/L;->y:Landroid/view/View;

    .line 22
    .line 23
    invoke-static {p3}, LS1/k;->b(Landroid/view/View;)Z

    .line 24
    .line 25
    .line 26
    move-result p3

    .line 27
    iget-boolean v0, p2, LS1/T;->b:Z

    .line 28
    .line 29
    iget p2, p2, LS1/T;->a:I

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    if-eqz p3, :cond_1

    .line 34
    .line 35
    or-int/lit16 p2, p2, 0x2000

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    if-eqz v0, :cond_2

    .line 39
    .line 40
    if-nez p3, :cond_2

    .line 41
    .line 42
    and-int/lit16 p2, p2, -0x2001

    .line 43
    .line 44
    :cond_2
    :goto_0
    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 45
    .line 46
    iget-object p2, p0, LS1/L;->L:LS1/P;

    .line 47
    .line 48
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, LS1/L;->M:Landroid/view/WindowManager;

    .line 52
    .line 53
    invoke-interface {p2, p0, p1}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 54
    .line 55
    .line 56
    :goto_1
    sget-object p1, LS1/L$c;->a:[I

    .line 57
    .line 58
    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    aget p1, p1, p2

    .line 63
    .line 64
    const/4 p2, 0x1

    .line 65
    if-eq p1, p2, :cond_4

    .line 66
    .line 67
    const/4 p3, 0x2

    .line 68
    if-ne p1, p3, :cond_3

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    new-instance p0, Lai/n;

    .line 72
    .line 73
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 74
    .line 75
    .line 76
    throw p0

    .line 77
    :cond_4
    const/4 p2, 0x0

    .line 78
    :goto_2
    invoke-super {p0, p2}, Landroid/view/View;->setLayoutDirection(I)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final m()V
    .locals 10

    .line 1
    invoke-direct {p0}, LS1/L;->getParentLayoutCoordinates()Lm1/A;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-interface {v0}, Lm1/A;->b()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-nez v0, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-interface {v0}, Lm1/A;->a()J

    .line 19
    .line 20
    .line 21
    move-result-wide v1

    .line 22
    const-wide/16 v3, 0x0

    .line 23
    .line 24
    invoke-interface {v0, v3, v4}, Lm1/A;->y(J)J

    .line 25
    .line 26
    .line 27
    move-result-wide v3

    .line 28
    const/16 v0, 0x20

    .line 29
    .line 30
    shr-long v5, v3, v0

    .line 31
    .line 32
    long-to-int v5, v5

    .line 33
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    const-wide v6, 0xffffffffL

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    and-long/2addr v3, v6

    .line 47
    long-to-int v3, v3

    .line 48
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    int-to-long v4, v5

    .line 57
    shl-long/2addr v4, v0

    .line 58
    int-to-long v8, v3

    .line 59
    and-long/2addr v6, v8

    .line 60
    or-long v3, v4, v6

    .line 61
    .line 62
    invoke-static {v3, v4, v1, v2}, LC3/b;->b(JJ)LO1/k;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-object v1, p0, LS1/L;->a0:LO1/k;

    .line 67
    .line 68
    invoke-virtual {v0, v1}, LO1/k;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-nez v1, :cond_2

    .line 73
    .line 74
    iput-object v0, p0, LS1/L;->a0:LO1/k;

    .line 75
    .line 76
    invoke-virtual {p0}, LS1/L;->o()V

    .line 77
    .line 78
    .line 79
    :cond_2
    :goto_1
    return-void
.end method

.method public final n(Lm1/A;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LS1/L;->setParentLayoutCoordinates(Lm1/A;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LS1/L;->m()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final o()V
    .locals 13

    .line 1
    iget-object v3, p0, LS1/L;->a0:LO1/k;

    .line 2
    .line 3
    if-nez v3, :cond_0

    .line 4
    .line 5
    goto/16 :goto_1

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0}, LS1/L;->getPopupContentSize-bOM6tXw()LO1/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    invoke-direct {p0}, LS1/L;->getVisibleDisplayBounds()LO1/k;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, LO1/k;->d()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v1}, LO1/k;->b()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    int-to-long v4, v2

    .line 26
    const/16 v8, 0x20

    .line 27
    .line 28
    shl-long/2addr v4, v8

    .line 29
    int-to-long v1, v1

    .line 30
    const-wide v9, 0xffffffffL

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    and-long/2addr v1, v9

    .line 36
    or-long/2addr v4, v1

    .line 37
    new-instance v1, Lkotlin/jvm/internal/E;

    .line 38
    .line 39
    invoke-direct {v1}, Lkotlin/jvm/internal/E;-><init>()V

    .line 40
    .line 41
    .line 42
    const-wide/16 v6, 0x0

    .line 43
    .line 44
    iput-wide v6, v1, Lkotlin/jvm/internal/E;->a:J

    .line 45
    .line 46
    move-object v2, v0

    .line 47
    new-instance v0, LS1/L$d;

    .line 48
    .line 49
    iget-wide v6, v2, LO1/l;->a:J

    .line 50
    .line 51
    move-object v2, p0

    .line 52
    invoke-direct/range {v0 .. v7}, LS1/L$d;-><init>(Lkotlin/jvm/internal/E;LS1/L;LO1/k;JJ)V

    .line 53
    .line 54
    .line 55
    iget-object p0, v2, LS1/L;->d0:LM0/t;

    .line 56
    .line 57
    sget-object v3, LS1/L;->i0:LS1/L$a;

    .line 58
    .line 59
    invoke-virtual {p0, v2, v3, v0}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 60
    .line 61
    .line 62
    const/4 p0, 0x2

    .line 63
    new-array p0, p0, [I

    .line 64
    .line 65
    iget-object v0, v2, LS1/L;->y:Landroid/view/View;

    .line 66
    .line 67
    invoke-virtual {v0, p0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 68
    .line 69
    .line 70
    iget-object v0, v2, LS1/L;->Q:Landroid/view/WindowManager$LayoutParams;

    .line 71
    .line 72
    const/4 v3, 0x0

    .line 73
    iget-boolean v6, v2, LS1/L;->H:Z

    .line 74
    .line 75
    if-eqz v6, :cond_1

    .line 76
    .line 77
    iget-wide v6, v1, Lkotlin/jvm/internal/E;->a:J

    .line 78
    .line 79
    shr-long v11, v6, v8

    .line 80
    .line 81
    long-to-int p0, v11

    .line 82
    iput p0, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 83
    .line 84
    and-long/2addr v6, v9

    .line 85
    long-to-int p0, v6

    .line 86
    iput p0, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    iget-wide v6, v1, Lkotlin/jvm/internal/E;->a:J

    .line 90
    .line 91
    shr-long v11, v6, v8

    .line 92
    .line 93
    long-to-int v1, v11

    .line 94
    aget v11, p0, v3

    .line 95
    .line 96
    sub-int/2addr v1, v11

    .line 97
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 98
    .line 99
    and-long/2addr v6, v9

    .line 100
    long-to-int v1, v6

    .line 101
    const/4 v6, 0x1

    .line 102
    aget p0, p0, v6

    .line 103
    .line 104
    sub-int/2addr v1, p0

    .line 105
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 106
    .line 107
    :goto_0
    iget-object p0, v2, LS1/L;->l:LS1/T;

    .line 108
    .line 109
    iget-boolean p0, p0, LS1/T;->e:Z

    .line 110
    .line 111
    iget-object v1, v2, LS1/L;->L:LS1/P;

    .line 112
    .line 113
    if-eqz p0, :cond_2

    .line 114
    .line 115
    shr-long v6, v4, v8

    .line 116
    .line 117
    long-to-int p0, v6

    .line 118
    and-long/2addr v4, v9

    .line 119
    long-to-int v4, v4

    .line 120
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 121
    .line 122
    .line 123
    new-instance v5, Landroid/graphics/Rect;

    .line 124
    .line 125
    invoke-direct {v5, v3, v3, p0, v4}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 126
    .line 127
    .line 128
    filled-new-array {v5}, [Landroid/graphics/Rect;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-static {p0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-virtual {v2, p0}, Landroid/view/View;->setSystemGestureExclusionRects(Ljava/util/List;)V

    .line 137
    .line 138
    .line 139
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    iget-object p0, v2, LS1/L;->M:Landroid/view/WindowManager;

    .line 143
    .line 144
    invoke-interface {p0, v2, v0}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 145
    .line 146
    .line 147
    :cond_3
    :goto_1
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lp1/a;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LS1/L;->d0:LM0/t;

    .line 5
    .line 6
    invoke-virtual {v0}, LM0/t;->d()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LS1/L;->l:LS1/T;

    .line 10
    .line 11
    iget-boolean v0, v0, LS1/T;->c:Z

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v1, 0x21

    .line 18
    .line 19
    if-ge v0, v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, LS1/L;->e0:LS1/C;

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, LS1/L;->k:Loi/a;

    .line 27
    .line 28
    new-instance v1, LS1/C;

    .line 29
    .line 30
    invoke-direct {v1, v0}, LS1/C;-><init>(Loi/a;)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, LS1/L;->e0:LS1/C;

    .line 34
    .line 35
    :cond_1
    iget-object v0, p0, LS1/L;->e0:LS1/C;

    .line 36
    .line 37
    invoke-static {p0, v0}, LS1/D;->a(LS1/L;LS1/C;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    :goto_0
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LS1/L;->d0:LM0/t;

    .line 5
    .line 6
    iget-object v1, v0, LM0/t;->h:LJ4/o3;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, LJ4/o3;->dispose()V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {v0}, LM0/t;->a()V

    .line 14
    .line 15
    .line 16
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    .line 18
    const/16 v1, 0x21

    .line 19
    .line 20
    if-lt v0, v1, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, LS1/L;->e0:LS1/C;

    .line 23
    .line 24
    invoke-static {p0, v0}, LS1/D;->b(LS1/L;LS1/C;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, LS1/L;->e0:LS1/C;

    .line 29
    .line 30
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    iget-object v0, p0, LS1/L;->l:LS1/T;

    .line 2
    .line 3
    iget-boolean v0, v0, LS1/T;->d:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    if-eqz p1, :cond_2

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x0

    .line 26
    cmpg-float v1, v1, v2

    .line 27
    .line 28
    if-ltz v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    int-to-float v3, v3

    .line 39
    cmpl-float v1, v1, v3

    .line 40
    .line 41
    if-gez v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    cmpg-float v1, v1, v2

    .line 48
    .line 49
    if-ltz v1, :cond_1

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    int-to-float v2, v2

    .line 60
    cmpl-float v1, v1, v2

    .line 61
    .line 62
    if-ltz v1, :cond_2

    .line 63
    .line 64
    :cond_1
    iget-object p0, p0, LS1/L;->k:Loi/a;

    .line 65
    .line 66
    if-eqz p0, :cond_3

    .line 67
    .line 68
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    return v0

    .line 72
    :cond_2
    if-eqz p1, :cond_4

    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    const/4 v2, 0x4

    .line 79
    if-ne v1, v2, :cond_4

    .line 80
    .line 81
    iget-object p0, p0, LS1/L;->k:Loi/a;

    .line 82
    .line 83
    if-eqz p0, :cond_3

    .line 84
    .line 85
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    :cond_3
    return v0

    .line 89
    :cond_4
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    return p0
.end method

.method public setLayoutDirection(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final setParentLayoutDirection(LO1/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/L;->U:LO1/n;

    .line 2
    .line 3
    return-void
.end method

.method public final setPopupContentSize-fhxjrPA(LO1/l;)V
    .locals 0

    .line 1
    iget-object p0, p0, LS1/L;->V:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setPositionProvider(LS1/S;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/L;->T:LS1/S;

    .line 2
    .line 3
    return-void
.end method

.method public final setTestTag(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/L;->x:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
