.class public abstract LXb/s;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static c:LXb/s;


# instance fields
.field public a:Ljava/lang/String;

.field public b:LXb/A;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static d(Ljava/lang/String;LXb/A;)LXb/v;
    .locals 2

    .line 1
    sget-object v0, LXb/s;->c:LXb/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LXb/s;->c:LXb/s;

    .line 9
    .line 10
    iput-object p0, v1, LXb/s;->a:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p1, v1, LXb/s;->b:LXb/A;

    .line 13
    .line 14
    invoke-virtual {v1}, LXb/s;->a()LXb/v;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    monitor-exit v0

    .line 19
    return-object p0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p0
.end method

.method public static declared-synchronized f(LXb/s;)V
    .locals 2

    .line 1
    const-class v0, LXb/s;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LXb/s;->c:LXb/s;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    sput-object p0, LXb/s;->c:LXb/s;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    monitor-exit v0

    .line 16
    throw p0
.end method


# virtual methods
.method public a()LXb/v;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final b()LXb/A;
    .locals 1

    .line 1
    iget-object v0, p0, LXb/s;->b:LXb/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LXb/s;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LXb/s;->a:Ljava/lang/String;

    .line 3
    .line 4
    iput-object v0, p0, LXb/s;->b:LXb/A;

    .line 5
    .line 6
    return-void
.end method
