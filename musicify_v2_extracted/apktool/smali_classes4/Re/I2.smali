.class public final LRe/I2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/D2;

.field public final synthetic b:J

.field public final synthetic c:LRe/F2;


# direct methods
.method public constructor <init>(LRe/F2;LRe/D2;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/I2;->a:LRe/D2;

    .line 5
    .line 6
    iput-wide p3, p0, LRe/I2;->b:J

    .line 7
    .line 8
    iput-object p1, p0, LRe/I2;->c:LRe/F2;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LRe/I2;->c:LRe/F2;

    .line 2
    .line 3
    iget-object v1, p0, LRe/I2;->a:LRe/D2;

    .line 4
    .line 5
    iget-wide v2, p0, LRe/I2;->b:J

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    invoke-virtual {v0, v1, p0, v2, v3}, LRe/F2;->r(LRe/D2;ZJ)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    iput-object p0, v0, LRe/F2;->e:LRe/D2;

    .line 13
    .line 14
    iget-object v0, v0, LRe/u1;->a:LRe/R0;

    .line 15
    .line 16
    invoke-static {v0}, LJ3/j;->d(LRe/R0;)LRe/K2;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, LRe/e3;

    .line 21
    .line 22
    invoke-direct {v1, v0, p0}, LRe/e3;-><init>(LRe/K2;LRe/D2;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, LRe/K2;->t(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
