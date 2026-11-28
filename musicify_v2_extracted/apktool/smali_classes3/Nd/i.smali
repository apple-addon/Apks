.class public final synthetic LNd/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LPd/b$a;


# instance fields
.field public final synthetic a:LNd/l;

.field public final synthetic b:Ljava/lang/Iterable;

.field public final synthetic c:LHd/l;

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(LNd/l;Ljava/lang/Iterable;LHd/l;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LNd/i;->a:LNd/l;

    .line 5
    .line 6
    iput-object p2, p0, LNd/i;->b:Ljava/lang/Iterable;

    .line 7
    .line 8
    iput-object p3, p0, LNd/i;->c:LHd/l;

    .line 9
    .line 10
    iput-wide p4, p0, LNd/i;->d:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final d()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LNd/i;->a:LNd/l;

    .line 2
    .line 3
    iget-object v1, v0, LNd/l;->c:LOd/d;

    .line 4
    .line 5
    iget-object v2, p0, LNd/i;->b:Ljava/lang/Iterable;

    .line 6
    .line 7
    invoke-interface {v1, v2}, LOd/d;->Y(Ljava/lang/Iterable;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, v0, LNd/l;->g:LQd/a;

    .line 11
    .line 12
    invoke-interface {v0}, LQd/a;->b()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    iget-wide v4, p0, LNd/i;->d:J

    .line 17
    .line 18
    add-long/2addr v2, v4

    .line 19
    iget-object p0, p0, LNd/i;->c:LHd/l;

    .line 20
    .line 21
    invoke-interface {v1, v2, v3, p0}, LOd/d;->H(JLHd/l;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method
