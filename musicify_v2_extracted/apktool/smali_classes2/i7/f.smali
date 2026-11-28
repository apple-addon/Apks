.class public final enum Li7/f;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Li7/f;",
        ">;"
    }
.end annotation

.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final synthetic $VALUES:[Li7/f;

.field public static final DISK_LRU_CACHE_SCHEME:Ljava/lang/String; = "disk_lru_cache:"

.field public static final enum INSTANCE:Li7/f;

.field private static TAG:Ljava/lang/String;

.field private static final locks:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/concurrent/locks/ReentrantLock;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private isInitializing:Z

.field private lruCache:Lkh/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Li7/f;

    .line 2
    .line 3
    const-string v1, "INSTANCE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    iput-boolean v2, v0, Li7/f;->isInitializing:Z

    .line 10
    .line 11
    sput-object v0, Li7/f;->INSTANCE:Li7/f;

    .line 12
    .line 13
    filled-new-array {v0}, [Li7/f;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Li7/f;->$VALUES:[Li7/f;

    .line 18
    .line 19
    const-class v0, Li7/f;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Li7/f;->TAG:Ljava/lang/String;

    .line 26
    .line 27
    new-instance v0, Ljava/util/HashMap;

    .line 28
    .line 29
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 30
    .line 31
    .line 32
    sput-object v0, Li7/f;->locks:Ljava/util/Map;

    .line 33
    .line 34
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static bridge synthetic a(Li7/f;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Li7/f;->isInitializing:Z

    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic e(Li7/f;Lkh/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li7/f;->lruCache:Lkh/a;

    .line 2
    .line 3
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Li7/f;
    .locals 1

    .line 1
    const-class v0, Li7/f;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Li7/f;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Li7/f;
    .locals 1

    .line 1
    sget-object v0, Li7/f;->$VALUES:[Li7/f;

    .line 2
    .line 3
    invoke-virtual {v0}, [Li7/f;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Li7/f;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final g(J)Ljava/io/InputStream;
    .locals 0

    .line 1
    :try_start_0
    iget-object p0, p0, Li7/f;->lruCache:Lkh/a;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lkh/a;->h(Ljava/lang/String;)Lkh/a$e;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lkh/a$e;->a:[Ljava/io/InputStream;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    aget-object p0, p0, p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    return-object p0

    .line 19
    :catch_0
    :cond_0
    const/4 p0, 0x0

    .line 20
    return-object p0
.end method

.method public final declared-synchronized n()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Li7/f;->lruCache:Lkh/a;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-boolean v0, p0, Li7/f;->isInitializing:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Li7/f;->isInitializing:Z

    .line 12
    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lzh/i;->h(Ljava/lang/Object;)LKh/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, LWh/a;->c:LOh/f;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lzh/i;->i(Lzh/l;)LKh/p;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Li7/f$a;

    .line 28
    .line 29
    invoke-direct {v1, p0}, Li7/f$a;-><init>(Li7/f;)V

    .line 30
    .line 31
    .line 32
    sget-object v2, LFh/a;->e:LFh/a$j;

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    :goto_0
    monitor-exit p0

    .line 41
    return-void

    .line 42
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    throw v0
.end method
