.class public LD7/i;
.super LD7/p;
.source "SourceFile"


# instance fields
.field public c:Ljava/lang/Runnable;

.field public d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/os/Handler;J)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, LD7/p;-><init>(Landroid/os/Handler;J)V

    return-void
.end method

.method public constructor <init>(Lr7/y;J)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LD7/p;-><init>(Lr7/y;J)V

    return-void
.end method

.method public static synthetic c(LD7/i;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LD7/i;->e()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public d()V
    .locals 2

    .line 1
    iget-object v0, p0, LD7/p;->a:LD7/p$c;

    .line 2
    .line 3
    new-instance v1, LD7/h;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LD7/h;-><init>(LD7/i;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, LD7/p$c;->a(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic e()V
    .locals 2

    .line 1
    iget-object v0, p0, LD7/p;->a:LD7/p$c;

    .line 2
    .line 3
    iget-object v1, p0, LD7/i;->d:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-interface {v0, v1}, LD7/p$c;->c(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public f()V
    .locals 4

    .line 1
    iget-object v0, p0, LD7/p;->a:LD7/p$c;

    .line 2
    .line 3
    iget-object v1, p0, LD7/i;->d:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-interface {v0, v1}, LD7/p$c;->c(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LD7/p;->a:LD7/p$c;

    .line 9
    .line 10
    iget-object v1, p0, LD7/i;->c:Ljava/lang/Runnable;

    .line 11
    .line 12
    iget-wide v2, p0, LD7/p;->b:J

    .line 13
    .line 14
    invoke-interface {v0, v1, v2, v3}, LD7/p$c;->b(Ljava/lang/Runnable;J)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, LD7/i;->d:Ljava/lang/Object;

    .line 19
    .line 20
    return-void
.end method

.method public g(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD7/i;->c:Ljava/lang/Runnable;

    .line 2
    .line 3
    return-void
.end method
