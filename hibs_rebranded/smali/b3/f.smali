.class public Lb3/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb3/f$e;,
        Lb3/f$b;,
        Lb3/f$d;,
        Lb3/f$c;
    }
.end annotation


# instance fields
.field public final a:Lb3/f$c;

.field public final b:LK2/a;

.field public final c:Landroid/os/Handler;

.field public d:Z

.field public e:Z

.field public f:LI2/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI2/h<",
            "LK2/a;",
            "LK2/a;",
            "Landroid/graphics/Bitmap;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public g:Lb3/f$b;

.field public h:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lb3/f$c;LK2/a;II)V
    .locals 1

    .line 1
    invoke-static {p1}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    move-result-object v0

    invoke-virtual {v0}, LI2/l;->r()LP2/c;

    move-result-object v0

    invoke-static {p1, p3, p4, p5, v0}, Lb3/f;->c(Landroid/content/Context;LK2/a;IILP2/c;)LI2/h;

    move-result-object p1

    const/4 p4, 0x0

    invoke-direct {p0, p2, p3, p4, p1}, Lb3/f;-><init>(Lb3/f$c;LK2/a;Landroid/os/Handler;LI2/h;)V

    return-void
.end method

.method public constructor <init>(Lb3/f$c;LK2/a;Landroid/os/Handler;LI2/h;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lb3/f$c;",
            "LK2/a;",
            "Landroid/os/Handler;",
            "LI2/h<",
            "LK2/a;",
            "LK2/a;",
            "Landroid/graphics/Bitmap;",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lb3/f;->d:Z

    .line 4
    iput-boolean v0, p0, Lb3/f;->e:Z

    if-nez p3, :cond_0

    .line 5
    new-instance p3, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    new-instance v1, Lb3/f$d;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lb3/f$d;-><init>(Lb3/f;Lb3/f$a;)V

    invoke-direct {p3, v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 6
    :cond_0
    iput-object p1, p0, Lb3/f;->a:Lb3/f$c;

    .line 7
    iput-object p2, p0, Lb3/f;->b:LK2/a;

    .line 8
    iput-object p3, p0, Lb3/f;->c:Landroid/os/Handler;

    .line 9
    iput-object p4, p0, Lb3/f;->f:LI2/h;

    return-void
.end method

.method public static c(Landroid/content/Context;LK2/a;IILP2/c;)LI2/h;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LK2/a;",
            "II",
            "LP2/c;",
            ")",
            "LI2/h<",
            "LK2/a;",
            "LK2/a;",
            "Landroid/graphics/Bitmap;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lb3/h;

    .line 2
    .line 3
    invoke-direct {v0, p4}, Lb3/h;-><init>(LP2/c;)V

    .line 4
    .line 5
    .line 6
    new-instance p4, Lb3/g;

    .line 7
    .line 8
    invoke-direct {p4}, Lb3/g;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, LW2/b;->b()LM2/b;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {p0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-class v2, LK2/a;

    .line 20
    .line 21
    invoke-virtual {p0, p4, v2}, LI2/q;->J(LT2/l;Ljava/lang/Class;)LI2/q$c;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0, p1}, LI2/q$c;->d(Ljava/lang/Object;)LI2/q$c$a;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const-class p1, Landroid/graphics/Bitmap;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, LI2/q$c$a;->a(Ljava/lang/Class;)LI2/i;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0, v1}, LI2/h;->T(LM2/b;)LI2/h;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0, v0}, LI2/h;->t(LM2/e;)LI2/h;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const/4 p1, 0x1

    .line 44
    invoke-virtual {p0, p1}, LI2/h;->S(Z)LI2/h;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    sget-object p1, LO2/c;->d:LO2/c;

    .line 49
    .line 50
    invoke-virtual {p0, p1}, LI2/h;->u(LO2/c;)LI2/h;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0, p2, p3}, LI2/h;->K(II)LI2/h;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb3/f;->h()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lb3/f;->g:Lb3/f$b;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {v0}, LI2/l;->k(Lcom/bumptech/glide/request/target/m;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lb3/f;->g:Lb3/f$b;

    .line 13
    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lb3/f;->h:Z

    .line 16
    .line 17
    return-void
.end method

.method public b()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lb3/f;->g:Lb3/f$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lb3/f$b;->b()Landroid/graphics/Bitmap;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public final d()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lb3/f;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, Lb3/f;->e:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Lb3/f;->e:Z

    .line 12
    .line 13
    iget-object v0, p0, Lb3/f;->b:LK2/a;

    .line 14
    .line 15
    invoke-virtual {v0}, LK2/a;->a()V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    iget-object v2, p0, Lb3/f;->b:LK2/a;

    .line 23
    .line 24
    invoke-virtual {v2}, LK2/a;->l()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    int-to-long v2, v2

    .line 29
    add-long/2addr v0, v2

    .line 30
    new-instance v2, Lb3/f$b;

    .line 31
    .line 32
    iget-object v3, p0, Lb3/f;->c:Landroid/os/Handler;

    .line 33
    .line 34
    iget-object v4, p0, Lb3/f;->b:LK2/a;

    .line 35
    .line 36
    invoke-virtual {v4}, LK2/a;->d()I

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    invoke-direct {v2, v3, v4, v0, v1}, Lb3/f$b;-><init>(Landroid/os/Handler;IJ)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lb3/f;->f:LI2/h;

    .line 44
    .line 45
    new-instance v1, Lb3/f$e;

    .line 46
    .line 47
    invoke-direct {v1}, Lb3/f$e;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, LI2/h;->Q(LM2/c;)LI2/h;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0, v2}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 55
    .line 56
    .line 57
    :cond_1
    :goto_0
    return-void
.end method

.method public e(Lb3/f$b;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lb3/f;->h:Z

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lb3/f;->c:Landroid/os/Handler;

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lb3/f;->g:Lb3/f$b;

    .line 17
    .line 18
    iput-object p1, p0, Lb3/f;->g:Lb3/f$b;

    .line 19
    .line 20
    iget-object v2, p0, Lb3/f;->a:Lb3/f$c;

    .line 21
    .line 22
    invoke-static {p1}, Lb3/f$b;->a(Lb3/f$b;)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-interface {v2, p1}, Lb3/f$c;->a(I)V

    .line 27
    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object p1, p0, Lb3/f;->c:Landroid/os/Handler;

    .line 32
    .line 33
    invoke-virtual {p1, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 38
    .line 39
    .line 40
    :cond_1
    const/4 p1, 0x0

    .line 41
    iput-boolean p1, p0, Lb3/f;->e:Z

    .line 42
    .line 43
    invoke-virtual {p0}, Lb3/f;->d()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public f(LM2/g;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/g<",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lb3/f;->f:LI2/h;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    new-array v1, v1, [LM2/g;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object p1, v1, v2

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LI2/h;->Y([LM2/g;)LI2/h;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lb3/f;->f:LI2/h;

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 19
    .line 20
    const-string v0, "Transformation must not be null"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public g()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb3/f;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lb3/f;->d:Z

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lb3/f;->h:Z

    .line 11
    .line 12
    invoke-virtual {p0}, Lb3/f;->d()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public h()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lb3/f;->d:Z

    .line 3
    .line 4
    return-void
.end method
