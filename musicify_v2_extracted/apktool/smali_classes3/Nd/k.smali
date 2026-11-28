.class public final synthetic LNd/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LPd/b$a;


# instance fields
.field public final synthetic a:LNd/l;

.field public final synthetic b:LHd/l;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(LNd/l;LHd/l;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LNd/k;->a:LNd/l;

    .line 5
    .line 6
    iput-object p2, p0, LNd/k;->b:LHd/l;

    .line 7
    .line 8
    iput-wide p3, p0, LNd/k;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final d()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LNd/k;->a:LNd/l;

    .line 2
    .line 3
    iget-object v1, v0, LNd/l;->g:LQd/a;

    .line 4
    .line 5
    invoke-interface {v1}, LQd/a;->b()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    iget-wide v3, p0, LNd/k;->c:J

    .line 10
    .line 11
    add-long/2addr v1, v3

    .line 12
    iget-object p0, p0, LNd/k;->b:LHd/l;

    .line 13
    .line 14
    iget-object v0, v0, LNd/l;->c:LOd/d;

    .line 15
    .line 16
    invoke-interface {v0, v1, v2, p0}, LOd/d;->H(JLHd/l;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method
