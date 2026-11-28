.class public final synthetic LJ4/X1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/G2$e;


# instance fields
.field public final synthetic a:LJ4/b2;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:LJ4/A1$a;


# direct methods
.method public synthetic constructor <init>(LJ4/b2;Ljava/lang/String;ILJ4/A1$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/X1;->a:LJ4/b2;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/X1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, LJ4/X1;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LJ4/X1;->d:LJ4/A1$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final c(LJ4/q2$d;I)V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/X1;->a:LJ4/b2;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/X1;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, LJ4/X1;->c:I

    .line 6
    .line 7
    iget-object p0, p0, LJ4/X1;->d:LJ4/A1$a;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    iget-object v3, v0, LJ4/b2;->J:LUf/A;

    .line 11
    .line 12
    invoke-virtual {v3, p1, v1}, LUf/j;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    monitor-exit v0

    .line 17
    if-nez v3, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-interface {p1, p2, v2, p0, v1}, LJ4/q2$d;->g(IILJ4/A1$a;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p0
.end method
