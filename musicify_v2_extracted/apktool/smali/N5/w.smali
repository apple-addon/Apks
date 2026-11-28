.class public final LN5/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/e;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LE6/a;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN5/w;->a:Ljava/lang/Object;

    .line 4
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN5/w;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/android/billingclient/api/d;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LN5/w;->a:Ljava/lang/Object;

    iput-object p1, p0, LN5/w;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lle/r;LVe/l;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LN5/w;->a:Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, LN5/w;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(LU5/r;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LN5/w;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LN5/w;->a:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast p0, LE6/a;

    .line 7
    .line 8
    iget-object p0, p0, LE6/a;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Ljava/util/LinkedHashMap;

    .line 11
    .line 12
    invoke-interface {p0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    monitor-exit v0

    .line 17
    return p0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    monitor-exit v0

    .line 20
    throw p0
.end method

.method public b(LVe/k;)V
    .locals 0

    .line 1
    iget-object p1, p0, LN5/w;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lle/r;

    .line 4
    .line 5
    iget-object p1, p1, Lle/r;->b:Ljava/util/Map;

    .line 6
    .line 7
    iget-object p0, p0, LN5/w;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, LVe/l;

    .line 10
    .line 11
    invoke-interface {p1, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public c(LU5/r;)LN5/v;
    .locals 1

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN5/w;->b:Ljava/lang/Object;

    .line 7
    .line 8
    monitor-enter v0

    .line 9
    :try_start_0
    iget-object p0, p0, LN5/w;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, LE6/a;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LE6/a;->a(LU5/r;)LN5/v;

    .line 14
    .line 15
    .line 16
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    monitor-exit v0

    .line 18
    return-object p0

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    monitor-exit v0

    .line 21
    throw p0
.end method

.method public d(LU5/r;)LN5/v;
    .locals 1

    .line 1
    iget-object v0, p0, LN5/w;->b:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LN5/w;->a:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast p0, LE6/a;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LE6/a;->d(LU5/r;)LN5/v;

    .line 9
    .line 10
    .line 11
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    monitor-exit v0

    .line 13
    return-object p0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    monitor-exit v0

    .line 16
    throw p0
.end method
