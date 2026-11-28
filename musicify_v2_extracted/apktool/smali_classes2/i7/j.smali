.class public final enum Li7/j;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Li7/j;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Li7/j;

.field public static final enum INSTANCE:Li7/j;

.field private static final MEMORY_CACHE_MAX_ENTRIES:I = 0x7d0

.field private static final TAG:Ljava/lang/String;

.field private static final imageDir:Ljava/lang/String; = "imageUrlCache"

.field private static final versionDir:Ljava/lang/String; = "versionCache"


# instance fields
.field private lruCache:Lkh/a;

.field private final memoryCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private versionCache:Lkh/a;

.field private final writeCount:Ljava/util/concurrent/atomic/AtomicLong;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Li7/j;

    .line 2
    .line 3
    invoke-direct {v0}, Li7/j;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Li7/j;->INSTANCE:Li7/j;

    .line 7
    .line 8
    filled-new-array {v0}, [Li7/j;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Li7/j;->$VALUES:[Li7/j;

    .line 13
    .line 14
    const-class v0, Li7/j;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Li7/j;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "INSTANCE"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Landroid/util/LruCache;

    .line 8
    .line 9
    const/16 v1, 0x7d0

    .line 10
    .line 11
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 15
    .line 16
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Li7/j;->writeCount:Ljava/util/concurrent/atomic/AtomicLong;

    .line 22
    .line 23
    return-void
.end method

.method public static bridge synthetic a(Li7/j;Lkh/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li7/j;->lruCache:Lkh/a;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e(Li7/j;Lkh/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li7/j;->versionCache:Lkh/a;

    .line 2
    .line 3
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Li7/j;
    .locals 1

    .line 1
    const-class v0, Li7/j;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Li7/j;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Li7/j;
    .locals 1

    .line 1
    sget-object v0, Li7/j;->$VALUES:[Li7/j;

    .line 2
    .line 3
    invoke-virtual {v0}, [Li7/j;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Li7/j;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final g(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li7/j;->lruCache:Lkh/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    invoke-virtual {v0, p1}, Lkh/a;->c(Ljava/lang/String;)Lkh/a$c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    invoke-virtual {v0, p2}, Lkh/a$c;->c(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-boolean p2, v0, Lkh/a$c;->c:Z

    .line 16
    .line 17
    iget-object v1, v0, Lkh/a$c;->d:Lkh/a;

    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-static {v1, v0, p2}, Lkh/a;->a(Lkh/a;Lkh/a$c;Z)V

    .line 23
    .line 24
    .line 25
    iget-object p2, v0, Lkh/a$c;->a:Lkh/a$d;

    .line 26
    .line 27
    iget-object p2, p2, Lkh/a$d;->a:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v1, p2}, Lkh/a;->o(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p2, 0x1

    .line 34
    invoke-static {v1, v0, p2}, Lkh/a;->a(Lkh/a;Lkh/a$c;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception p2

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    :goto_0
    invoke-virtual {p0, p1}, Li7/j;->o(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :goto_1
    invoke-virtual {p0, p1}, Li7/j;->o(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p2
.end method

.method public final n(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Li7/j;->lruCache:Lkh/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-virtual {v0, p1}, Lkh/a;->o(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 10
    .line 11
    monitor-enter v0

    .line 12
    :try_start_1
    iget-object v1, p0, Li7/j;->writeCount:Ljava/util/concurrent/atomic/AtomicLong;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    monitor-exit v0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p0

    .line 27
    :catchall_1
    move-exception v0

    .line 28
    iget-object v1, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 29
    .line 30
    monitor-enter v1

    .line 31
    :try_start_2
    iget-object v2, p0, Li7/j;->writeCount:Ljava/util/concurrent/atomic/AtomicLong;

    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 37
    .line 38
    invoke-virtual {p0, p1, p2}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 42
    throw v0

    .line 43
    :catchall_2
    move-exception p0

    .line 44
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 45
    throw p0

    .line 46
    :catch_0
    iget-object v0, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 47
    .line 48
    monitor-enter v0

    .line 49
    :try_start_4
    iget-object v1, p0, Li7/j;->writeCount:Ljava/util/concurrent/atomic/AtomicLong;

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 52
    .line 53
    .line 54
    iget-object p0, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 55
    .line 56
    invoke-virtual {p0, p1, p2}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    monitor-exit v0

    .line 60
    :goto_0
    return-void

    .line 61
    :catchall_3
    move-exception p0

    .line 62
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 63
    throw p0
.end method

.method public final o(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Li7/j;->writeCount:Ljava/util/concurrent/atomic/AtomicLong;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 7
    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroid/util/LruCache;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    monitor-exit v0

    .line 20
    return-void

    .line 21
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p0
.end method

.method public final p(J)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li7/j;->lruCache:Lkh/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_2

    .line 7
    :cond_0
    :try_start_0
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Ljava/lang/String;

    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    return-object p2

    .line 22
    :cond_1
    iget-object p2, p0, Li7/j;->writeCount:Ljava/util/concurrent/atomic/AtomicLong;

    .line 23
    .line 24
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 25
    .line 26
    .line 27
    move-result-wide v2

    .line 28
    iget-object p2, p0, Li7/j;->lruCache:Lkh/a;

    .line 29
    .line 30
    invoke-virtual {p2, p1}, Lkh/a;->h(Ljava/lang/String;)Lkh/a$e;

    .line 31
    .line 32
    .line 33
    move-result-object p2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 34
    if-eqz p2, :cond_2

    .line 35
    .line 36
    :try_start_1
    invoke-virtual {p2}, Lkh/a$e;->a()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p0, v2, v3, p1, v0}, Li7/j;->w(JLjava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    :try_start_2
    invoke-virtual {p2}, Lkh/a$e;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 44
    .line 45
    .line 46
    :catch_0
    return-object v0

    .line 47
    :catchall_0
    move-exception p0

    .line 48
    move-object v1, p2

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    if-eqz p2, :cond_4

    .line 51
    .line 52
    :try_start_3
    invoke-virtual {p2}, Lkh/a$e;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4

    .line 53
    .line 54
    .line 55
    return-object v1

    .line 56
    :catchall_1
    move-exception p0

    .line 57
    goto :goto_0

    .line 58
    :catch_1
    move-object p2, v1

    .line 59
    goto :goto_1

    .line 60
    :goto_0
    if-eqz v1, :cond_3

    .line 61
    .line 62
    :try_start_4
    invoke-virtual {v1}, Lkh/a$e;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 63
    .line 64
    .line 65
    :catch_2
    :cond_3
    throw p0

    .line 66
    :catch_3
    :goto_1
    if-eqz p2, :cond_4

    .line 67
    .line 68
    :try_start_5
    invoke-virtual {p2}, Lkh/a$e;->close()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    .line 69
    .line 70
    .line 71
    :catch_4
    :cond_4
    :goto_2
    return-object v1
.end method

.method public final q(Ljava/lang/String;)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    goto :goto_2

    .line 9
    :cond_0
    iget-object v0, p0, Li7/j;->lruCache:Lkh/a;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_1
    iget-object v0, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Ljava/lang/String;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_2
    iget-object v0, p0, Li7/j;->writeCount:Ljava/util/concurrent/atomic/AtomicLong;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    :try_start_0
    iget-object v0, p0, Li7/j;->lruCache:Lkh/a;

    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lkh/a;->h(Ljava/lang/String;)Lkh/a$e;

    .line 34
    .line 35
    .line 36
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    :try_start_1
    invoke-virtual {v0}, Lkh/a$e;->a()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {p0, v2, v3, p1, v4}, Li7/j;->w(JLjava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    .line 45
    .line 46
    :try_start_2
    invoke-virtual {v0}, Lkh/a$e;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 47
    .line 48
    .line 49
    :catch_0
    return-object v4

    .line 50
    :catchall_0
    move-exception p0

    .line 51
    move-object v1, v0

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    if-eqz v0, :cond_5

    .line 54
    .line 55
    :try_start_3
    invoke-virtual {v0}, Lkh/a$e;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4

    .line 56
    .line 57
    .line 58
    return-object v1

    .line 59
    :catchall_1
    move-exception p0

    .line 60
    goto :goto_0

    .line 61
    :catch_1
    move-object v0, v1

    .line 62
    goto :goto_1

    .line 63
    :goto_0
    if-eqz v1, :cond_4

    .line 64
    .line 65
    :try_start_4
    invoke-virtual {v1}, Lkh/a$e;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    .line 66
    .line 67
    .line 68
    :catch_2
    :cond_4
    throw p0

    .line 69
    :catch_3
    :goto_1
    if-eqz v0, :cond_5

    .line 70
    .line 71
    :try_start_5
    invoke-virtual {v0}, Lkh/a$e;->close()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    .line 72
    .line 73
    .line 74
    :catch_4
    :cond_5
    :goto_2
    return-object v1
.end method

.method public final r(J)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object p0, p0, Li7/j;->versionCache:Lkh/a;

    .line 3
    .line 4
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0, p1}, Lkh/a;->h(Ljava/lang/String;)Lkh/a$e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Lkh/a$e;->a()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    invoke-virtual {v0}, Lkh/a$e;->close()V

    .line 19
    .line 20
    .line 21
    return-object p0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    if-eqz v0, :cond_2

    .line 25
    .line 26
    :goto_0
    invoke-virtual {v0}, Lkh/a$e;->close()V

    .line 27
    .line 28
    .line 29
    goto :goto_2

    .line 30
    :goto_1
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Lkh/a$e;->close()V

    .line 33
    .line 34
    .line 35
    :cond_1
    throw p0

    .line 36
    :catch_0
    if-eqz v0, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    :goto_2
    const-string p0, "1"

    .line 40
    .line 41
    return-object p0
.end method

.method public final s(J)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Li7/j;->versionCache:Lkh/a;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lkh/a;->c(Ljava/lang/String;)Lkh/a$c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Li7/j;->r(J)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const/4 p1, 0x0

    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move p0, p1

    .line 30
    :goto_0
    const/4 p2, 0x1

    .line 31
    add-int/2addr p0, p2

    .line 32
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0, p0}, Lkh/a$c;->c(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-boolean p0, v0, Lkh/a$c;->c:Z

    .line 40
    .line 41
    iget-object v1, v0, Lkh/a$c;->d:Lkh/a;

    .line 42
    .line 43
    if-eqz p0, :cond_1

    .line 44
    .line 45
    invoke-static {v1, v0, p1}, Lkh/a;->a(Lkh/a;Lkh/a$c;Z)V

    .line 46
    .line 47
    .line 48
    iget-object p0, v0, Lkh/a$c;->a:Lkh/a$d;

    .line 49
    .line 50
    iget-object p0, p0, Lkh/a$d;->a:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v1, p0}, Lkh/a;->o(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    invoke-static {v1, v0, p2}, Lkh/a;->a(Lkh/a;Lkh/a$c;Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    :catch_0
    :cond_2
    return-void
.end method

.method public final t()V
    .locals 2

    .line 1
    iget-object v0, p0, Li7/j;->lruCache:Lkh/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/Thread;

    .line 6
    .line 7
    new-instance v1, Li7/j$a;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Li7/j$a;-><init>(Li7/j;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final u(J)V
    .locals 2

    .line 1
    iget-object v0, p0, Li7/j;->lruCache:Lkh/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Lkh/a;->o(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1}, Li7/j;->o(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Li7/j;->o(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0

    .line 30
    :catch_0
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p0, p1}, Li7/j;->o(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
.end method

.method public final v(Ljava/lang/String;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Li7/j;->lruCache:Lkh/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lkh/a;->o(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Li7/j;->o(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    invoke-virtual {p0, p1}, Li7/j;->o(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    throw v0

    .line 15
    :catch_0
    invoke-virtual {p0, p1}, Li7/j;->o(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final w(JLjava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p0, Li7/j;->writeCount:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    cmp-long p1, v1, p1

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    iget-object p0, p0, Li7/j;->memoryCache:Landroid/util/LruCache;

    .line 18
    .line 19
    invoke-virtual {p0, p3, p4}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    monitor-exit v0

    .line 26
    return-void

    .line 27
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw p0
.end method
