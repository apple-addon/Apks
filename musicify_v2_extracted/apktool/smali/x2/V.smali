.class public final Lx2/V;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx2/V$j;,
        Lx2/V$k;,
        Lx2/V$i;,
        Lx2/V$h;,
        Lx2/V$g;,
        Lx2/V$f;,
        Lx2/V$e;,
        Lx2/V$l;,
        Lx2/V$n;,
        Lx2/V$m;,
        Lx2/V$c;,
        Lx2/V$b;,
        Lx2/V$a;,
        Lx2/V$d;
    }
.end annotation


# static fields
.field public static final b:Lx2/V;


# instance fields
.field public final a:Lx2/V$k;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, Lx2/V$j;->n:Lx2/V;

    .line 8
    .line 9
    sput-object v0, Lx2/V;->b:Lx2/V;

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    sget-object v0, Lx2/V$i;->m:Lx2/V;

    .line 13
    .line 14
    sput-object v0, Lx2/V;->b:Lx2/V;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsets;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, Lx2/V$j;

    invoke-direct {v0, p0, p1}, Lx2/V$j;-><init>(Lx2/V;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Lx2/V;->a:Lx2/V$k;

    return-void

    .line 4
    :cond_0
    new-instance v0, Lx2/V$i;

    invoke-direct {v0, p0, p1}, Lx2/V$i;-><init>(Lx2/V;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Lx2/V;->a:Lx2/V$k;

    return-void
.end method

.method public constructor <init>(Lx2/V;)V
    .locals 2

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_6

    .line 6
    iget-object p1, p1, Lx2/V;->a:Lx2/V$k;

    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    instance-of v0, p1, Lx2/V$j;

    if-eqz v0, :cond_0

    .line 8
    new-instance v0, Lx2/V$j;

    move-object v1, p1

    check-cast v1, Lx2/V$j;

    invoke-direct {v0, p0, v1}, Lx2/V$j;-><init>(Lx2/V;Lx2/V$j;)V

    iput-object v0, p0, Lx2/V;->a:Lx2/V$k;

    goto :goto_0

    .line 9
    :cond_0
    instance-of v0, p1, Lx2/V$i;

    if-eqz v0, :cond_1

    .line 10
    new-instance v0, Lx2/V$i;

    move-object v1, p1

    check-cast v1, Lx2/V$i;

    invoke-direct {v0, p0, v1}, Lx2/V$i;-><init>(Lx2/V;Lx2/V$i;)V

    iput-object v0, p0, Lx2/V;->a:Lx2/V$k;

    goto :goto_0

    .line 11
    :cond_1
    instance-of v0, p1, Lx2/V$h;

    if-eqz v0, :cond_2

    .line 12
    new-instance v0, Lx2/V$h;

    move-object v1, p1

    check-cast v1, Lx2/V$h;

    invoke-direct {v0, p0, v1}, Lx2/V$h;-><init>(Lx2/V;Lx2/V$h;)V

    iput-object v0, p0, Lx2/V;->a:Lx2/V$k;

    goto :goto_0

    .line 13
    :cond_2
    instance-of v0, p1, Lx2/V$g;

    if-eqz v0, :cond_3

    .line 14
    new-instance v0, Lx2/V$g;

    move-object v1, p1

    check-cast v1, Lx2/V$g;

    invoke-direct {v0, p0, v1}, Lx2/V$g;-><init>(Lx2/V;Lx2/V$g;)V

    iput-object v0, p0, Lx2/V;->a:Lx2/V$k;

    goto :goto_0

    .line 15
    :cond_3
    instance-of v0, p1, Lx2/V$f;

    if-eqz v0, :cond_4

    .line 16
    new-instance v0, Lx2/V$f;

    move-object v1, p1

    check-cast v1, Lx2/V$f;

    invoke-direct {v0, p0, v1}, Lx2/V$f;-><init>(Lx2/V;Lx2/V$f;)V

    iput-object v0, p0, Lx2/V;->a:Lx2/V$k;

    goto :goto_0

    .line 17
    :cond_4
    instance-of v0, p1, Lx2/V$e;

    if-eqz v0, :cond_5

    .line 18
    new-instance v0, Lx2/V$e;

    move-object v1, p1

    check-cast v1, Lx2/V$e;

    invoke-direct {v0, p0, v1}, Lx2/V$e;-><init>(Lx2/V;Lx2/V$e;)V

    iput-object v0, p0, Lx2/V;->a:Lx2/V$k;

    goto :goto_0

    .line 19
    :cond_5
    new-instance v0, Lx2/V$k;

    invoke-direct {v0, p0}, Lx2/V$k;-><init>(Lx2/V;)V

    iput-object v0, p0, Lx2/V;->a:Lx2/V$k;

    .line 20
    :goto_0
    invoke-virtual {p1, p0}, Lx2/V$k;->e(Lx2/V;)V

    return-void

    .line 21
    :cond_6
    new-instance p1, Lx2/V$k;

    invoke-direct {p1, p0}, Lx2/V$k;-><init>(Lx2/V;)V

    iput-object p1, p0, Lx2/V;->a:Lx2/V$k;

    return-void
.end method

.method public static e(Ln2/b;IIII)Ln2/b;
    .locals 5

    .line 1
    iget v0, p0, Ln2/b;->a:I

    .line 2
    .line 3
    sub-int/2addr v0, p1

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget v2, p0, Ln2/b;->b:I

    .line 10
    .line 11
    sub-int/2addr v2, p2

    .line 12
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget v3, p0, Ln2/b;->c:I

    .line 17
    .line 18
    sub-int/2addr v3, p3

    .line 19
    invoke-static {v1, v3}, Ljava/lang/Math;->max(II)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    iget v4, p0, Ln2/b;->d:I

    .line 24
    .line 25
    sub-int/2addr v4, p4

    .line 26
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-ne v0, p1, :cond_0

    .line 31
    .line 32
    if-ne v2, p2, :cond_0

    .line 33
    .line 34
    if-ne v3, p3, :cond_0

    .line 35
    .line 36
    if-ne v1, p4, :cond_0

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_0
    invoke-static {v0, v2, v3, v1}, Ln2/b;->a(IIII)Ln2/b;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public static h(Landroid/view/View;Landroid/view/WindowInsets;)Lx2/V;
    .locals 2

    .line 1
    new-instance v0, Lx2/V;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p1}, Lx2/V;-><init>(Landroid/view/WindowInsets;)V

    .line 7
    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    sget-object p1, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 18
    .line 19
    invoke-static {p0}, Lx2/E$e;->a(Landroid/view/View;)Lx2/V;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v1, v0, Lx2/V;->a:Lx2/V$k;

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Lx2/V$k;->t(Lx2/V;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v1, p1}, Lx2/V$k;->d(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getWindowSystemUiVisibility()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    invoke-virtual {v1, p0}, Lx2/V$k;->u(I)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object p0, p0, Lx2/V;->a:Lx2/V$k;

    .line 2
    .line 3
    invoke-virtual {p0}, Lx2/V$k;->l()Ln2/b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget p0, p0, Ln2/b;->d:I

    .line 8
    .line 9
    return p0
.end method

.method public final b()I
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object p0, p0, Lx2/V;->a:Lx2/V$k;

    .line 2
    .line 3
    invoke-virtual {p0}, Lx2/V$k;->l()Ln2/b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget p0, p0, Ln2/b;->a:I

    .line 8
    .line 9
    return p0
.end method

.method public final c()I
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object p0, p0, Lx2/V;->a:Lx2/V$k;

    .line 2
    .line 3
    invoke-virtual {p0}, Lx2/V$k;->l()Ln2/b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget p0, p0, Ln2/b;->c:I

    .line 8
    .line 9
    return p0
.end method

.method public final d()I
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object p0, p0, Lx2/V;->a:Lx2/V$k;

    .line 2
    .line 3
    invoke-virtual {p0}, Lx2/V$k;->l()Ln2/b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget p0, p0, Ln2/b;->b:I

    .line 8
    .line 9
    return p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Lx2/V;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, Lx2/V;

    .line 12
    .line 13
    iget-object p1, p1, Lx2/V;->a:Lx2/V$k;

    .line 14
    .line 15
    iget-object p0, p0, Lx2/V;->a:Lx2/V$k;

    .line 16
    .line 17
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final f(IIII)Lx2/V;
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lx2/V$c;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lx2/V$c;-><init>(Lx2/V;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, Lx2/V$b;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lx2/V$b;-><init>(Lx2/V;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-static {p1, p2, p3, p4}, Ln2/b;->a(IIII)Ln2/b;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {v0, p0}, Lx2/V$d;->f(Ln2/b;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Lx2/V$d;->b()Lx2/V;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public final g()Landroid/view/WindowInsets;
    .locals 1

    .line 1
    iget-object p0, p0, Lx2/V;->a:Lx2/V$k;

    .line 2
    .line 3
    instance-of v0, p0, Lx2/V$e;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lx2/V$e;

    .line 8
    .line 9
    iget-object p0, p0, Lx2/V$e;->c:Landroid/view/WindowInsets;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lx2/V;->a:Lx2/V$k;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lx2/V$k;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
