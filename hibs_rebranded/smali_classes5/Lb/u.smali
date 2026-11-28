.class public abstract LLb/u;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static c:LLb/u;


# instance fields
.field public a:Ljava/lang/String;

.field public b:LLb/K;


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

.method public static a()LLb/u;
    .locals 1

    .line 1
    sget-object v0, LLb/u;->c:LLb/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public static e(LLb/u;Ljava/lang/String;LLb/K;)LLb/z;
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    monitor-enter p0

    .line 6
    :try_start_0
    iput-object p1, p0, LLb/u;->a:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, LLb/u;->b:LLb/K;

    .line 9
    .line 10
    invoke-virtual {p0}, LLb/u;->b()LLb/z;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    monitor-exit p0

    .line 15
    return-object p1

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw p1
.end method

.method public static f(Ljava/lang/String;LLb/K;)LLb/z;
    .locals 1

    .line 1
    sget-object v0, LLb/u;->c:LLb/u;

    .line 2
    .line 3
    invoke-static {v0, p0, p1}, LLb/u;->e(LLb/u;Ljava/lang/String;LLb/K;)LLb/z;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static declared-synchronized g(LLb/u;)V
    .locals 2

    .line 1
    const-class v0, LLb/u;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LLb/u;->c:LLb/u;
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
    sput-object p0, LLb/u;->c:LLb/u;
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
.method public b()LLb/z;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final c()LLb/K;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/u;->b:LLb/K;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/u;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
