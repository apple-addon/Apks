.class public Lf7/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements Lf7/n$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf7/k$d;,
        Lf7/k$c;,
        Lf7/k$b;,
        Lf7/k$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<X:",
        "Lf7/k<",
        "*>;>",
        "Ljava/lang/Object;",
        "Ljava/lang/Runnable;",
        "Lf7/n$a;"
    }
.end annotation


# static fields
.field public static final m:Landroid/os/Handler;

.field public static final n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lf7/k<",
            "*>;>;"
        }
    .end annotation
.end field


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/view/ViewGroup;

.field public c:Landroid/view/WindowManager;

.field public d:Landroid/view/WindowManager$LayoutParams;

.field public e:Z

.field public f:I

.field public g:Ljava/lang/String;

.field public h:Lf7/b;

.field public i:Lg7/d;

.field public j:Lf7/k$d;

.field public k:Lf7/n;

.field public final l:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lf7/k;->m:Landroid/os/Handler;

    .line 11
    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lf7/k;->n:Ljava/util/List;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Lf7/k;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    .line 4
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v1

    .line 5
    iget v2, v1, Landroid/view/WindowManager$LayoutParams;->flags:I

    const/16 v3, 0x400

    and-int/2addr v2, v3

    if-nez v2, :cond_0

    .line 6
    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v2

    and-int/lit8 v2, v2, 0x4

    if-eqz v2, :cond_1

    .line 7
    :cond_0
    invoke-virtual {p0, v3}, Lf7/k;->e(I)Lf7/k;

    .line 8
    :cond_1
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1c

    if-lt v2, v3, :cond_2

    .line 9
    invoke-static {v1}, Lf7/c;->a(Landroid/view/WindowManager$LayoutParams;)I

    move-result v2

    invoke-virtual {p0, v2}, Lf7/k;->e0(I)Lf7/k;

    .line 10
    :cond_2
    iget v1, v1, Landroid/view/WindowManager$LayoutParams;->systemUiVisibility:I

    if-eqz v1, :cond_3

    .line 11
    invoke-virtual {p0, v1}, Lf7/k;->w0(I)Lf7/k;

    .line 12
    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v1

    if-eqz v1, :cond_4

    .line 13
    iget-object v1, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 14
    :cond_4
    new-instance v0, Lf7/b;

    invoke-direct {v0, p0, p1}, Lf7/b;-><init>(Lf7/k;Landroid/app/Activity;)V

    iput-object v0, p0, Lf7/k;->h:Lf7/b;

    .line 15
    invoke-virtual {v0}, Lf7/b;->a()V

    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 16
    invoke-direct {p0, p1}, Lf7/k;-><init>(Landroid/content/Context;)V

    .line 17
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1a

    if-lt p1, v0, :cond_0

    const/16 p1, 0x7f6

    .line 18
    invoke-virtual {p0, p1}, Lf7/k;->O0(I)Lf7/k;

    goto :goto_0

    :cond_0
    const/16 p1, 0x7d3

    .line 19
    invoke-virtual {p0, p1}, Lf7/k;->O0(I)Lf7/k;

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    new-instance v0, Lf7/j;

    invoke-direct {v0, p0}, Lf7/j;-><init>(Lf7/k;)V

    iput-object v0, p0, Lf7/k;->l:Ljava/lang/Runnable;

    .line 22
    iput-object p1, p0, Lf7/k;->a:Landroid/content/Context;

    .line 23
    new-instance v0, Lcom/auraudio/window/WindowLayout;

    invoke-direct {v0, p1}, Lcom/auraudio/window/WindowLayout;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 24
    const-string v0, "window"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    iput-object v0, p0, Lf7/k;->c:Landroid/view/WindowManager;

    .line 25
    new-instance v0, Landroid/view/WindowManager$LayoutParams;

    invoke-direct {v0}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    iput-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    const/4 v1, -0x2

    .line 26
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 27
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    const/4 v1, -0x3

    .line 28
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->format:I

    const v1, 0x1030004

    .line 29
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Landroid/view/WindowManager$LayoutParams;->packageName:Ljava/lang/String;

    .line 31
    iget-object p1, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    const/16 v0, 0x28

    iput v0, p1, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 32
    sget-object p1, Lf7/k;->n:Ljava/util/List;

    invoke-interface {p1, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public static declared-synchronized C()V
    .locals 3

    .line 1
    const-class v0, Lf7/k;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lf7/k;->n:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lf7/k;

    .line 21
    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Lf7/k;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    monitor-exit v0

    .line 35
    return-void

    .line 36
    :goto_1
    monitor-exit v0

    .line 37
    throw v1
.end method

.method public static D(Ljava/lang/Class;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "Lf7/k<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object v0, Lf7/k;->n:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_3

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lf7/k;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {p0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Lf7/k;->B()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    return-void
.end method

.method public static E(Ljava/lang/String;)V
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object v0, Lf7/k;->n:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_3

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lf7/k;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {v1}, Lf7/k;->p()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {p0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Lf7/k;->B()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    return-void
.end method

.method public static Y0(Landroid/app/Activity;)Lf7/k;
    .locals 1

    .line 1
    new-instance v0, Lf7/k;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lf7/k;-><init>(Landroid/app/Activity;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static Z0(Landroid/app/Application;)Lf7/k;
    .locals 1

    .line 1
    new-instance v0, Lf7/k;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lf7/k;-><init>(Landroid/app/Application;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static synthetic b(Lf7/k;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf7/k;->w()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lf7/k;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf7/k;->v()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lf7/k;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf7/k;->u()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static declared-synchronized g()V
    .locals 3

    .line 1
    const-class v0, Lf7/k;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lf7/k;->n:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lf7/k;

    .line 21
    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {v2}, Lf7/k;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    monitor-exit v0

    .line 32
    return-void

    .line 33
    :goto_1
    monitor-exit v0

    .line 34
    throw v1
.end method

.method public static declared-synchronized h(Ljava/lang/Class;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "Lf7/k<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    const-class v0, Lf7/k;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    sget-object v1, Lf7/k;->n:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_3

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lf7/k;

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {p0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-virtual {v2}, Lf7/k;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    goto :goto_1

    .line 46
    :cond_3
    monitor-exit v0

    .line 47
    return-void

    .line 48
    :goto_1
    monitor-exit v0

    .line 49
    throw p0
.end method

.method public static declared-synchronized i(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-class v0, Lf7/k;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    sget-object v1, Lf7/k;->n:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_3

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lf7/k;

    .line 25
    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v2}, Lf7/k;->p()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-virtual {v2}, Lf7/k;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catchall_0
    move-exception p0

    .line 45
    goto :goto_1

    .line 46
    :cond_3
    monitor-exit v0

    .line 47
    return-void

    .line 48
    :goto_1
    monitor-exit v0

    .line 49
    throw p0
.end method


# virtual methods
.method public A()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lf7/k;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lf7/k;->l:Ljava/lang/Runnable;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lf7/k;->F(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lf7/k;->l:Ljava/lang/Runnable;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lf7/k;->x(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public A0(ILjava/lang/CharSequence;)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/CharSequence;",
            ")TX;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lf7/k;->j(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public B()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lf7/k;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lf7/k;->f()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lf7/k;->k:Lf7/n;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, Lf7/k;->a:Landroid/content/Context;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lf7/n;->b(Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, Lf7/k;->j:Lf7/k$d;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-interface {v0, p0}, Lf7/k$d;->c(Lf7/k;)V

    .line 24
    .line 25
    .line 26
    :cond_2
    iget-object v0, p0, Lf7/k;->h:Lf7/b;

    .line 27
    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {v0}, Lf7/b;->b()V

    .line 31
    .line 32
    .line 33
    :cond_3
    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, Lf7/k;->j:Lf7/k$d;

    .line 35
    .line 36
    iput-object v0, p0, Lf7/k;->a:Landroid/content/Context;

    .line 37
    .line 38
    iput-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 39
    .line 40
    iput-object v0, p0, Lf7/k;->c:Landroid/view/WindowManager;

    .line 41
    .line 42
    iput-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 43
    .line 44
    iput-object v0, p0, Lf7/k;->h:Lf7/b;

    .line 45
    .line 46
    iput-object v0, p0, Lf7/k;->i:Lg7/d;

    .line 47
    .line 48
    iput-object v0, p0, Lf7/k;->k:Lf7/n;

    .line 49
    .line 50
    sget-object v0, Lf7/k;->n:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public B0(Ljava/lang/CharSequence;)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            ")TX;"
        }
    .end annotation

    .line 1
    const v0, 0x102000b

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0, p1}, Lf7/k;->A0(ILjava/lang/CharSequence;)Lf7/k;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public C0(II)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)TX;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lf7/k;->j(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public D0(IF)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IF)TX;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lf7/k;->j(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public E0(IIF)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIF)TX;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lf7/k;->j(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {p1, p2, p3}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public F(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    sget-object v0, Lf7/k;->m:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public F0(F)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->verticalMargin:F

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public G()V
    .locals 1

    .line 1
    sget-object v0, Lf7/k;->m:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public G0(F)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->verticalWeight:F

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public H(I)Lf7/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 4
    .line 5
    not-int p1, p1

    .line 6
    and-int/2addr p1, v1

    .line 7
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public H0(II)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)TX;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lf7/k;->j(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public I(I)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public I0(I)Lf7/k;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 4
    .line 5
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget v2, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 27
    .line 28
    if-eq v2, p1, :cond_0

    .line 29
    .line 30
    iput p1, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 36
    .line 37
    .line 38
    return-object p0
.end method

.method public J(II)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1, p2}, Lf7/k;->K(ILandroid/graphics/drawable/Drawable;)Lf7/k;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public J0(F)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->alpha:F

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public K(ILandroid/graphics/drawable/Drawable;)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroid/graphics/drawable/Drawable;",
            ")TX;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lf7/k;->j(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public K0(I)Lf7/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###falgs:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "FloatingWindows"

    .line 19
    .line 20
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 24
    .line 25
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 26
    .line 27
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public L(F)Lf7/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TX;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 3
    .line 4
    if-ltz v1, :cond_1

    .line 5
    .line 6
    const/high16 v1, 0x3f800000    # 1.0f

    .line 7
    .line 8
    cmpl-float v1, p1, v1

    .line 9
    .line 10
    if-gtz v1, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 13
    .line 14
    iput p1, v1, Landroid/view/WindowManager$LayoutParams;->dimAmount:F

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    cmpl-float p1, p1, v0

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Lf7/k;->e(I)Lf7/k;

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0, v1}, Lf7/k;->H(I)Lf7/k;

    .line 26
    .line 27
    .line 28
    :goto_0
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 29
    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    const-string v0, "amount must be a value between 0 and 1"

    .line 35
    .line 36
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1
.end method

.method public L0(Landroid/view/WindowManager$LayoutParams;)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/WindowManager$LayoutParams;",
            ")TX;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public M(I)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->format:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public M0(Ljava/lang/CharSequence;)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            ")TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/WindowManager$LayoutParams;->setTitle(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 7
    .line 8
    .line 9
    return-object p0
.end method

.method public N(I)Lf7/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1f

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 8
    .line 9
    invoke-static {v0, p1}, Lf7/d;->a(Landroid/view/WindowManager$LayoutParams;I)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x4

    .line 13
    invoke-virtual {p0, p1}, Lf7/k;->e(I)Lf7/k;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-object p0
.end method

.method public N0(Landroid/os/IBinder;)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/IBinder;",
            ")TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput-object p1, v0, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public O(F)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->buttonBrightness:F

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public O0(I)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->type:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public P(I)Lf7/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 8
    .line 9
    invoke-static {v0, p1}, Lf7/f;->a(Landroid/view/WindowManager$LayoutParams;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-object p0
.end method

.method public P0(I)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lf7/i;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Lf7/i;-><init>(Lf7/k;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lf7/k;->x(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public Q(I)Lf7/k;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, p1, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lf7/k;->R(Landroid/view/View;)Lf7/k;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public Q0(I)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lf7/g;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Lf7/g;-><init>(Lf7/k;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lf7/k;->x(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public R(Landroid/view/View;)Lf7/k;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            ")TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    instance-of v0, p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    move-object v0, p1

    .line 28
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 32
    .line 33
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 34
    .line 35
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 36
    .line 37
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 38
    .line 39
    :cond_1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 40
    .line 41
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 42
    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    instance-of v1, p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 46
    .line 47
    const/4 v2, -0x1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    move-object v1, p1

    .line 51
    check-cast v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 52
    .line 53
    iget v1, v1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 54
    .line 55
    if-eq v1, v2, :cond_3

    .line 56
    .line 57
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    instance-of v1, p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 61
    .line 62
    if-eqz v1, :cond_3

    .line 63
    .line 64
    move-object v1, p1

    .line 65
    check-cast v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 66
    .line 67
    iget v1, v1, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 68
    .line 69
    if-eq v1, v2, :cond_3

    .line 70
    .line 71
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 72
    .line 73
    :cond_3
    :goto_0
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 74
    .line 75
    if-nez v1, :cond_4

    .line 76
    .line 77
    const/16 v1, 0x11

    .line 78
    .line 79
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 80
    .line 81
    :cond_4
    if-eqz p1, :cond_6

    .line 82
    .line 83
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 84
    .line 85
    const/4 v2, -0x2

    .line 86
    if-ne v1, v2, :cond_5

    .line 87
    .line 88
    iget v3, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 89
    .line 90
    if-ne v3, v2, :cond_5

    .line 91
    .line 92
    iget v1, p1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 93
    .line 94
    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 95
    .line 96
    iget p1, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 97
    .line 98
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_5
    iput v1, p1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 102
    .line 103
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 104
    .line 105
    iput v0, p1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 106
    .line 107
    :cond_6
    :goto_1
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 108
    .line 109
    .line 110
    return-object p0
.end method

.method public R0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_7

    .line 8
    .line 9
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 10
    .line 11
    if-eqz v0, :cond_7

    .line 12
    .line 13
    iget-boolean v0, p0, Lf7/k;->e:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lf7/k;->X0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Lf7/k;->a:Landroid/content/Context;

    .line 22
    .line 23
    instance-of v1, v0, Landroid/app/Activity;

    .line 24
    .line 25
    if-eqz v1, :cond_2

    .line 26
    .line 27
    check-cast v0, Landroid/app/Activity;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    :cond_1
    return-void

    .line 42
    :cond_2
    :try_start_0
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    iget-object v0, p0, Lf7/k;->c:Landroid/view/WindowManager;

    .line 51
    .line 52
    iget-object v1, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 53
    .line 54
    invoke-interface {v0, v1}, Landroid/view/WindowManager;->removeViewImmediate(Landroid/view/View;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catch_0
    move-exception v0

    .line 59
    goto :goto_1

    .line 60
    :catch_1
    move-exception v0

    .line 61
    goto :goto_1

    .line 62
    :catch_2
    move-exception v0

    .line 63
    goto :goto_1

    .line 64
    :catch_3
    move-exception v0

    .line 65
    goto :goto_1

    .line 66
    :cond_3
    :goto_0
    iget-object v0, p0, Lf7/k;->c:Landroid/view/WindowManager;

    .line 67
    .line 68
    iget-object v1, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 69
    .line 70
    iget-object v2, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 71
    .line 72
    invoke-interface {v0, v1, v2}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 73
    .line 74
    .line 75
    const/4 v0, 0x1

    .line 76
    iput-boolean v0, p0, Lf7/k;->e:Z

    .line 77
    .line 78
    iget v0, p0, Lf7/k;->f:I

    .line 79
    .line 80
    if-eqz v0, :cond_4

    .line 81
    .line 82
    invoke-virtual {p0, p0}, Lf7/k;->F(Ljava/lang/Runnable;)V

    .line 83
    .line 84
    .line 85
    iget v0, p0, Lf7/k;->f:I

    .line 86
    .line 87
    int-to-long v0, v0

    .line 88
    invoke-virtual {p0, p0, v0, v1}, Lf7/k;->z(Ljava/lang/Runnable;J)Z

    .line 89
    .line 90
    .line 91
    :cond_4
    iget-object v0, p0, Lf7/k;->i:Lg7/d;

    .line 92
    .line 93
    if-eqz v0, :cond_5

    .line 94
    .line 95
    invoke-virtual {v0, p0}, Lg7/d;->o(Lf7/k;)V

    .line 96
    .line 97
    .line 98
    :cond_5
    iget-object v0, p0, Lf7/k;->j:Lf7/k$d;

    .line 99
    .line 100
    if-eqz v0, :cond_6

    .line 101
    .line 102
    invoke-interface {v0, p0}, Lf7/k$d;->b(Lf7/k;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/view/WindowManager$BadTokenException; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    .line 104
    .line 105
    goto :goto_2

    .line 106
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 107
    .line 108
    .line 109
    :cond_6
    :goto_2
    return-void

    .line 110
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 111
    .line 112
    const-string v1, "WindowParams and view cannot be empty"

    .line 113
    .line 114
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw v0
.end method

.method public S(Landroid/view/ViewGroup;)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            ")TX;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 2
    .line 3
    return-object p0
.end method

.method public S0(Landroid/view/View;)V
    .locals 1

    .line 1
    const/16 v0, 0x50

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lf7/k;->T0(Landroid/view/View;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public T()Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TX;"
        }
    .end annotation

    .line 1
    new-instance v0, Lg7/e;

    .line 2
    .line 3
    invoke-direct {v0}, Lg7/e;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lf7/k;->U(Lg7/d;)Lf7/k;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public T0(Landroid/view/View;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0, v0}, Lf7/k;->U0(Landroid/view/View;III)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public U(Lg7/d;)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg7/d;",
            ")TX;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf7/k;->i:Lg7/d;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x10

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lf7/k;->H(I)Lf7/k;

    .line 8
    .line 9
    .line 10
    const/16 v0, 0x200

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lf7/k;->H(I)Lf7/k;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lf7/k;->t()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lf7/k;->X0()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p0}, Lg7/d;->o(Lf7/k;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object p1, p0, Lf7/k;->k:Lf7/n;

    .line 28
    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    new-instance p1, Lf7/n;

    .line 32
    .line 33
    iget-object v0, p0, Lf7/k;->a:Landroid/content/Context;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-direct {p1, v0}, Lf7/n;-><init>(Landroid/content/res/Configuration;)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lf7/k;->k:Lf7/n;

    .line 47
    .line 48
    :cond_1
    iget-object p1, p0, Lf7/k;->k:Lf7/n;

    .line 49
    .line 50
    iget-object v0, p0, Lf7/k;->a:Landroid/content/Context;

    .line 51
    .line 52
    invoke-virtual {p1, v0, p0}, Lf7/n;->a(Landroid/content/Context;Lf7/n$a;)V

    .line 53
    .line 54
    .line 55
    return-object p0
.end method

.method public U0(Landroid/view/View;III)V
    .locals 6

    .line 1
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_8

    .line 8
    .line 9
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 10
    .line 11
    if-eqz v0, :cond_8

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/content/res/Configuration;->getLayoutDirection()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {p2, v0}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    const/4 v0, 0x2

    .line 30
    new-array v0, v0, [I

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 33
    .line 34
    .line 35
    new-instance v1, Landroid/graphics/Rect;

    .line 36
    .line 37
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v1}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 44
    .line 45
    const v3, 0x800033

    .line 46
    .line 47
    .line 48
    iput v3, v2, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 49
    .line 50
    const/4 v3, 0x0

    .line 51
    aget v4, v0, v3

    .line 52
    .line 53
    iget v5, v1, Landroid/graphics/Rect;->left:I

    .line 54
    .line 55
    sub-int/2addr v4, v5

    .line 56
    add-int/2addr v4, p3

    .line 57
    iput v4, v2, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 58
    .line 59
    const/4 p3, 0x1

    .line 60
    aget p3, v0, p3

    .line 61
    .line 62
    iget v0, v1, Landroid/graphics/Rect;->top:I

    .line 63
    .line 64
    sub-int/2addr p3, v0

    .line 65
    add-int/2addr p3, p4

    .line 66
    iput p3, v2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 67
    .line 68
    and-int/lit8 p3, p2, 0x3

    .line 69
    .line 70
    const/4 p4, 0x3

    .line 71
    if-ne p3, p4, :cond_2

    .line 72
    .line 73
    iget-object p3, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 74
    .line 75
    invoke-virtual {p3}, Landroid/view/View;->getWidth()I

    .line 76
    .line 77
    .line 78
    move-result p3

    .line 79
    if-nez p3, :cond_0

    .line 80
    .line 81
    iget-object p3, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 82
    .line 83
    invoke-virtual {p3}, Landroid/view/View;->getMeasuredWidth()I

    .line 84
    .line 85
    .line 86
    move-result p3

    .line 87
    :cond_0
    if-nez p3, :cond_1

    .line 88
    .line 89
    iget-object p3, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 90
    .line 91
    invoke-static {v3, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 92
    .line 93
    .line 94
    move-result p4

    .line 95
    invoke-static {v3, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    invoke-virtual {p3, p4, v0}, Landroid/view/View;->measure(II)V

    .line 100
    .line 101
    .line 102
    iget-object p3, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 103
    .line 104
    invoke-virtual {p3}, Landroid/view/View;->getMeasuredWidth()I

    .line 105
    .line 106
    .line 107
    move-result p3

    .line 108
    :cond_1
    iget-object p4, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 109
    .line 110
    iget v0, p4, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 111
    .line 112
    sub-int/2addr v0, p3

    .line 113
    iput v0, p4, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_2
    and-int/lit8 p3, p2, 0x5

    .line 117
    .line 118
    const/4 p4, 0x5

    .line 119
    if-ne p3, p4, :cond_3

    .line 120
    .line 121
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 122
    .line 123
    .line 124
    move-result p3

    .line 125
    add-int/2addr v4, p3

    .line 126
    iput v4, v2, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 127
    .line 128
    :cond_3
    :goto_0
    and-int/lit8 p3, p2, 0x30

    .line 129
    .line 130
    const/16 p4, 0x30

    .line 131
    .line 132
    if-ne p3, p4, :cond_6

    .line 133
    .line 134
    iget-object p1, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 135
    .line 136
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    if-nez p1, :cond_4

    .line 141
    .line 142
    iget-object p1, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 143
    .line 144
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    :cond_4
    if-nez p1, :cond_5

    .line 149
    .line 150
    iget-object p1, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 151
    .line 152
    invoke-static {v3, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 153
    .line 154
    .line 155
    move-result p2

    .line 156
    invoke-static {v3, v3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 157
    .line 158
    .line 159
    move-result p3

    .line 160
    invoke-virtual {p1, p2, p3}, Landroid/view/View;->measure(II)V

    .line 161
    .line 162
    .line 163
    iget-object p1, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 164
    .line 165
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    :cond_5
    iget-object p2, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 170
    .line 171
    iget p3, p2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 172
    .line 173
    sub-int/2addr p3, p1

    .line 174
    iput p3, p2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 175
    .line 176
    goto :goto_1

    .line 177
    :cond_6
    const/16 p3, 0x50

    .line 178
    .line 179
    and-int/2addr p2, p3

    .line 180
    if-ne p2, p3, :cond_7

    .line 181
    .line 182
    iget-object p2, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 183
    .line 184
    iget p3, p2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 185
    .line 186
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    add-int/2addr p3, p1

    .line 191
    iput p3, p2, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 192
    .line 193
    :cond_7
    :goto_1
    invoke-virtual {p0}, Lf7/k;->R0()V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 198
    .line 199
    const-string p2, "WindowParams and view cannot be empty"

    .line 200
    .line 201
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw p1
.end method

.method public V(I)Lf7/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iput p1, p0, Lf7/k;->f:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lf7/k;->t()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget p1, p0, Lf7/k;->f:I

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p0}, Lf7/k;->F(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    iget p1, p0, Lf7/k;->f:I

    .line 17
    .line 18
    int-to-long v0, p1

    .line 19
    invoke-virtual {p0, p0, v0, v1}, Lf7/k;->z(Ljava/lang/Runnable;J)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    return-object p0
.end method

.method public V0(Landroid/content/Intent;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/k;->a:Landroid/content/Context;

    .line 2
    .line 3
    instance-of v0, v0, Landroid/app/Activity;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/high16 v0, 0x10000000

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lf7/k;->a:Landroid/content/Context;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public W(I)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lf7/h;

    .line 9
    .line 10
    invoke-direct {p1, p0}, Lf7/h;-><init>(Lf7/k;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lf7/k;->x(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-object p0
.end method

.method public W0(Ljava/lang/Class;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroid/app/Activity;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object v1, p0, Lf7/k;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lf7/k;->V0(Landroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public X(I)Lf7/k;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 4
    .line 5
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget v2, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 27
    .line 28
    if-eq v2, p1, :cond_0

    .line 29
    .line 30
    iput p1, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 36
    .line 37
    .line 38
    return-object p0
.end method

.method public X0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lf7/k;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    iget-object v0, p0, Lf7/k;->c:Landroid/view/WindowManager;

    .line 9
    .line 10
    iget-object v1, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 11
    .line 12
    iget-object v2, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 13
    .line 14
    invoke-interface {v0, v1, v2}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lf7/k;->r()Landroid/view/WindowManager$LayoutParams;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catch_0
    move-exception v0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public Y(II)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p0, p1, p2}, Lf7/k;->Z(ILjava/lang/CharSequence;)Lf7/k;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public Z(ILjava/lang/CharSequence;)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/CharSequence;",
            ")TX;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lf7/k;->j(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public a(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf7/k;->t()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, Lf7/k;->i:Lg7/d;

    .line 9
    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    invoke-virtual {p1}, Lg7/d;->m()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public a0(II)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)TX;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lf7/k;->j(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/widget/TextView;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setHintTextColor(I)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public b0(F)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->horizontalMargin:F

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public c0(II)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1, p2}, Lf7/k;->d0(ILandroid/graphics/drawable/Drawable;)Lf7/k;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public d0(ILandroid/graphics/drawable/Drawable;)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroid/graphics/drawable/Drawable;",
            ")TX;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lf7/k;->j(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/widget/ImageView;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public e(I)Lf7/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 4
    .line 5
    or-int/2addr p1, v1

    .line 6
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public e0(I)Lf7/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 8
    .line 9
    invoke-static {v0, p1}, LP6/M;->a(Landroid/view/WindowManager$LayoutParams;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-object p0
.end method

.method public f()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lf7/k;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :try_start_0
    iget-object v1, p0, Lf7/k;->c:Landroid/view/WindowManager;

    .line 8
    .line 9
    iget-object v2, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 10
    .line 11
    invoke-interface {v1, v2}, Landroid/view/WindowManager;->removeViewImmediate(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p0}, Lf7/k;->F(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lf7/k;->j:Lf7/k$d;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {v1, p0}, Lf7/k$d;->a(Lf7/k;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    goto :goto_3

    .line 27
    :catch_0
    move-exception v1

    .line 28
    goto :goto_1

    .line 29
    :catch_1
    move-exception v1

    .line 30
    goto :goto_1

    .line 31
    :catch_2
    move-exception v1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    iput-boolean v0, p0, Lf7/k;->e:Z

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :goto_1
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :goto_2
    return-void

    .line 41
    :goto_3
    iput-boolean v0, p0, Lf7/k;->e:Z

    .line 42
    .line 43
    throw v1
.end method

.method public f0(F)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->alpha:F

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public g0(ILf7/k$a;)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lf7/k$a<",
            "+",
            "Landroid/view/View;",
            ">;)TX;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lf7/k;->j(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lf7/k;->h0(Landroid/view/View;Lf7/k$a;)Lf7/k;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final h0(Landroid/view/View;Lf7/k$a;)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Lf7/k$a<",
            "+",
            "Landroid/view/View;",
            ">;)TX;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lf7/k;->H(I)Lf7/k;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lf7/o;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2}, Lf7/o;-><init>(Lf7/k;Lf7/k$a;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public i0(Lf7/k$a;)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf7/k$a<",
            "+",
            "Landroid/view/View;",
            ">;)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lf7/k;->h0(Landroid/view/View;Lf7/k$a;)Lf7/k;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public j(I)Landroid/view/View;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Landroid/view/View;",
            ">(I)TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public j0(ILf7/k$b;)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lf7/k$b<",
            "+",
            "Landroid/view/View;",
            ">;)TX;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lf7/k;->j(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lf7/k;->k0(Landroid/view/View;Lf7/k$b;)Lf7/k;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public k()Landroid/view/View;
    .locals 2

    .line 1
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public final k0(Landroid/view/View;Lf7/k$b;)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Lf7/k$b<",
            "+",
            "Landroid/view/View;",
            ">;)TX;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lf7/k;->H(I)Lf7/k;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lf7/p;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2}, Lf7/p;-><init>(Lf7/k;Lf7/k$b;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public l()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/k;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public l0(Lf7/k$b;)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf7/k$b<",
            "+",
            "Landroid/view/View;",
            ">;)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lf7/k;->k0(Landroid/view/View;Lf7/k$b;)Lf7/k;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public m()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 2
    .line 3
    return-object v0
.end method

.method public m0(Lf7/k$d;)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf7/k$d;",
            ")TX;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf7/k;->j:Lf7/k$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public n()Lg7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/k;->i:Lg7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public n0(ILf7/k$c;)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lf7/k$c<",
            "+",
            "Landroid/view/View;",
            ">;)TX;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lf7/k;->j(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lf7/k;->o0(Landroid/view/View;Lf7/k$c;)Lf7/k;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public o()Landroid/os/Handler;
    .locals 1

    .line 1
    sget-object v0, Lf7/k;->m:Landroid/os/Handler;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o0(Landroid/view/View;Lf7/k$c;)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Lf7/k$c<",
            "+",
            "Landroid/view/View;",
            ">;)TX;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lf7/k;->H(I)Lf7/k;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lf7/q;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2}, Lf7/q;-><init>(Lf7/k;Lf7/k$c;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 16
    .line 17
    .line 18
    return-object p0
.end method

.method public p()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/k;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public p0(Lf7/k$c;)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf7/k$c<",
            "+",
            "Landroid/view/View;",
            ">;)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->b:Landroid/view/ViewGroup;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lf7/k;->o0(Landroid/view/View;Lf7/k$c;)Lf7/k;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public q()Landroid/view/WindowManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/k;->c:Landroid/view/WindowManager;

    .line 2
    .line 3
    return-object v0
.end method

.method public q0(Z)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)TX;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x28

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lf7/k;->e(I)Lf7/k;

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0, v0}, Lf7/k;->H(I)Lf7/k;

    .line 10
    .line 11
    .line 12
    :goto_0
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public r()Landroid/view/WindowManager$LayoutParams;
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    return-object v0
.end method

.method public r0(I)Lf7/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 8
    .line 9
    invoke-static {v0, p1}, Lf7/e;->a(Landroid/view/WindowManager$LayoutParams;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-object p0
.end method

.method public run()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lf7/k;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public s(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    .line 4
    .line 5
    and-int/2addr p1, v0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public s0(F)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->preferredRefreshRate:F

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public t()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lf7/k;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public t0(F)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->screenBrightness:F

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final synthetic u()V
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/k;->i:Lg7/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lg7/d;->n()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public u0(I)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->screenOrientation:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final synthetic v()V
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/k;->i:Lg7/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lg7/d;->n()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public v0(I)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->softInputMode:I

    .line 4
    .line 5
    const/16 p1, 0x8

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lf7/k;->H(I)Lf7/k;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public final synthetic w()V
    .locals 1

    .line 1
    iget-object v0, p0, Lf7/k;->i:Lg7/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lg7/d;->n()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public w0(I)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->d:Landroid/view/WindowManager$LayoutParams;

    .line 2
    .line 3
    iput p1, v0, Landroid/view/WindowManager$LayoutParams;->systemUiVisibility:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lf7/k;->A()V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public x(Ljava/lang/Runnable;)Z
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, v1}, Lf7/k;->z(Ljava/lang/Runnable;J)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public x0(Ljava/lang/String;)Lf7/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TX;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lf7/k;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public y(Ljava/lang/Runnable;J)Z
    .locals 1

    .line 1
    sget-object v0, Lf7/k;->m:Landroid/os/Handler;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p0, p2, p3}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;Ljava/lang/Object;J)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public y0(I)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TX;"
        }
    .end annotation

    .line 1
    const v0, 0x102000b

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0, p1}, Lf7/k;->z0(II)Lf7/k;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public z(Ljava/lang/Runnable;J)Z
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-gez v2, :cond_0

    .line 6
    .line 7
    move-wide p2, v0

    .line 8
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    add-long/2addr v0, p2

    .line 13
    invoke-virtual {p0, p1, v0, v1}, Lf7/k;->y(Ljava/lang/Runnable;J)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public z0(II)Lf7/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)TX;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf7/k;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p0, p1, p2}, Lf7/k;->A0(ILjava/lang/CharSequence;)Lf7/k;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
