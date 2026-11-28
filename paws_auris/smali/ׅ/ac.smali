.class public Lׅ/ac;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final P:Z

.field public static final Р:Z


# instance fields
.field public A:Lׅ/xp;

.field public final B:Landroid/app/Activity;

.field public H:Lׅ/yb;

.field public K:Z

.field public X:Landroid/view/VelocityTracker;

.field public final x:Landroid/window/OnBackInvokedCallback;

.field public final y:Lׅ/sm0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    sput-boolean v1, Lׅ/ac;->Р:Z

    .line 13
    .line 14
    const/16 v1, 0x22

    .line 15
    .line 16
    if-lt v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    :cond_1
    sput-boolean v2, Lׅ/ac;->P:Z

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 5
    .line 6
    sget-boolean p1, Lׅ/ac;->P:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    new-instance p1, Lׅ/zb;

    .line 11
    .line 12
    invoke-direct {p1, p0}, Lׅ/zb;-><init>(Lׅ/ac;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-boolean p1, Lׅ/ac;->Р:Z

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    new-instance p1, Lׅ/p6;

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    invoke-direct {p1, v0, p0}, Lׅ/p6;-><init>(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    :goto_0
    iput-object p1, p0, Lׅ/ac;->x:Landroid/window/OnBackInvokedCallback;

    .line 29
    .line 30
    new-instance p1, Lׅ/sm0;

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    const-class v1, Lׅ/yb;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-direct {p1, v2, v0, v1}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lׅ/ac;->y:Lׅ/sm0;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public final B(Lׅ/yb;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/ac;->y:Lׅ/sm0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, v1}, Lׅ/oy;->A(Ljava/lang/Object;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lׅ/oy;->B(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-boolean p1, p0, Lׅ/ac;->K:Z

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    iput-boolean v1, p0, Lׅ/ac;->K:Z

    .line 18
    .line 19
    sget-boolean p1, Lׅ/ac;->Р:Z

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    .line 25
    const/16 v0, 0x21

    .line 26
    .line 27
    if-lt p1, v0, :cond_0

    .line 28
    .line 29
    iget-object p1, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/app/Activity;->getOnBackInvokedDispatcher()Landroid/window/OnBackInvokedDispatcher;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v0, p0, Lׅ/ac;->x:Landroid/window/OnBackInvokedCallback;

    .line 36
    .line 37
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    invoke-interface {p1, v1, v0}, Landroid/window/OnBackInvokedDispatcher;->registerOnBackInvokedCallback(ILandroid/window/OnBackInvokedCallback;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public final А()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/ac;->y:Lׅ/sm0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/sm0;->y()V

    .line 4
    .line 5
    .line 6
    iget v1, v0, Lׅ/oy;->A:I

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lׅ/ac;->Х()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/sm0;->clear()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final Х()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/ac;->K:Z

    .line 3
    .line 4
    sget-boolean v0, Lׅ/ac;->Р:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    .line 10
    const/16 v1, 0x21

    .line 11
    .line 12
    if-lt v0, v1, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/ac;->B:Landroid/app/Activity;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/app/Activity;->getOnBackInvokedDispatcher()Landroid/window/OnBackInvokedDispatcher;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lׅ/ac;->x:Landroid/window/OnBackInvokedCallback;

    .line 21
    .line 22
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0, v1}, Landroid/window/OnBackInvokedDispatcher;->unregisterOnBackInvokedCallback(Landroid/window/OnBackInvokedCallback;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lׅ/ac;->X:Landroid/view/VelocityTracker;

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 33
    .line 34
    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Lׅ/ac;->X:Landroid/view/VelocityTracker;

    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public final х(Lׅ/yb;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lׅ/ac;->y:Lׅ/sm0;

    .line 3
    .line 4
    invoke-virtual {v1, p1, v0}, Lׅ/sm0;->X(Ljava/lang/Object;Z)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    iget-boolean p1, p0, Lׅ/ac;->K:Z

    .line 11
    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    iget-object p1, v1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, [Lׅ/yb;

    .line 17
    .line 18
    iget v0, v1, Lׅ/oy;->A:I

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    :goto_0
    if-ge v1, v0, :cond_1

    .line 22
    .line 23
    aget-object v2, p1, v1

    .line 24
    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {p0}, Lׅ/ac;->Х()V

    .line 32
    .line 33
    .line 34
    :cond_2
    :goto_1
    return-void
.end method
