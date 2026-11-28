.class public final Lm8/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static volatile c:Lm8/e;


# instance fields
.field public volatile a:Ljava/util/HashSet;

.field public final b:Lm8/e$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lm8/e;->a:Ljava/util/HashSet;

    .line 10
    .line 11
    new-instance v0, Lm8/e$a;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lm8/e$a;-><init>(Lm8/e;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lm8/e;->b:Lm8/e$a;

    .line 17
    .line 18
    return-void
.end method

.method public static a(Ljava/lang/String;)LMh/a;
    .locals 2

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lkb/g;

    .line 22
    .line 23
    invoke-direct {v1, v0, p0}, Lkb/g;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance p0, LMh/a;

    .line 27
    .line 28
    invoke-direct {p0, v1}, LMh/a;-><init>(Lzh/p;)V

    .line 29
    .line 30
    .line 31
    return-object p0
.end method

.method public static declared-synchronized b()Lm8/e;
    .locals 2

    .line 1
    const-class v0, Lm8/e;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lm8/e;->c:Lm8/e;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lm8/e;

    .line 9
    .line 10
    invoke-direct {v1}, Lm8/e;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lm8/e;->c:Lm8/e;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    sget-object v1, Lm8/e;->c:Lm8/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object v1

    .line 22
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v1
.end method
