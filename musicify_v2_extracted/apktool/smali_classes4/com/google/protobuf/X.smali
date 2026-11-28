.class public final Lcom/google/protobuf/X;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/X$b;,
        Lcom/google/protobuf/X$a;,
        Lcom/google/protobuf/X$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public volatile a:Z

.field public volatile b:Lcom/google/protobuf/X$c;

.field public c:Lcom/google/protobuf/X$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/X$b<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public d:Ljava/util/ArrayList;

.field public final e:Lcom/google/protobuf/X$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lcom/google/protobuf/X$a;Lcom/google/protobuf/X$c;Ljava/util/LinkedHashMap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/protobuf/X;->e:Lcom/google/protobuf/X$a;

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lcom/google/protobuf/X;->a:Z

    .line 4
    iput-object p2, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 5
    new-instance p1, Lcom/google/protobuf/X$b;

    invoke-direct {p1, p0, p3}, Lcom/google/protobuf/X$b;-><init>(Lcom/google/protobuf/X;Ljava/util/LinkedHashMap;)V

    iput-object p1, p0, Lcom/google/protobuf/X;->c:Lcom/google/protobuf/X$b;

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/google/protobuf/X;->d:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/ArrayList;)Lcom/google/protobuf/X$b;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/google/protobuf/d0;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/google/protobuf/X;->e:Lcom/google/protobuf/X$a;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    check-cast v1, Lcom/google/protobuf/V;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-interface {v0, v1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance p1, Lcom/google/protobuf/X$b;

    .line 38
    .line 39
    invoke-direct {p1, p0, v0}, Lcom/google/protobuf/X$b;-><init>(Lcom/google/protobuf/X;Ljava/util/LinkedHashMap;)V

    .line 40
    .line 41
    .line 42
    return-object p1
.end method

.method public final b(Lcom/google/protobuf/X$b;)Ljava/util/ArrayList;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/google/protobuf/X$b;->entrySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/google/protobuf/X$b$c;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/google/protobuf/X$b$c;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lcom/google/protobuf/X$b$b;

    .line 17
    .line 18
    iget-object p1, p1, Lcom/google/protobuf/X$b$b;->b:Ljava/util/Iterator;

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Ljava/util/Map$Entry;

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Lcom/google/protobuf/X;->e:Lcom/google/protobuf/X$a;

    .line 40
    .line 41
    iget-object p0, p0, Lcom/google/protobuf/X$a;->a:Lcom/google/protobuf/V;

    .line 42
    .line 43
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    const/4 p0, 0x0

    .line 47
    throw p0
.end method

.method public final c()V
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/protobuf/X;->a:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 9
    .line 10
    .line 11
    throw p0
.end method

.method public final d()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/protobuf/d0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 2
    .line 3
    sget-object v1, Lcom/google/protobuf/X$c;->MAP:Lcom/google/protobuf/X$c;

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/google/protobuf/X;->c:Lcom/google/protobuf/X$b;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/google/protobuf/X;->b(Lcom/google/protobuf/X$b;)Ljava/util/ArrayList;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/google/protobuf/X;->d:Ljava/util/ArrayList;

    .line 19
    .line 20
    sget-object v0, Lcom/google/protobuf/X$c;->BOTH:Lcom/google/protobuf/X$c;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    monitor-exit p0

    .line 28
    goto :goto_2

    .line 29
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw v0

    .line 31
    :cond_1
    :goto_2
    iget-object p0, p0, Lcom/google/protobuf/X;->d:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public final e()Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 2
    .line 3
    sget-object v1, Lcom/google/protobuf/X$c;->LIST:Lcom/google/protobuf/X$c;

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/google/protobuf/X;->d:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/google/protobuf/X;->a(Ljava/util/ArrayList;)Lcom/google/protobuf/X$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/google/protobuf/X;->c:Lcom/google/protobuf/X$b;

    .line 19
    .line 20
    sget-object v0, Lcom/google/protobuf/X$c;->BOTH:Lcom/google/protobuf/X$c;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    monitor-exit p0

    .line 28
    goto :goto_2

    .line 29
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw v0

    .line 31
    :cond_1
    :goto_2
    iget-object p0, p0, Lcom/google/protobuf/X;->c:Lcom/google/protobuf/X$b;

    .line 32
    .line 33
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/google/protobuf/X;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    check-cast p1, Lcom/google/protobuf/X;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/X;->e()Ljava/util/Map;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1}, Lcom/google/protobuf/X;->e()Ljava/util/Map;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p0, p1}, Lcom/google/protobuf/Y;->h(Ljava/util/Map;Ljava/util/Map;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final f()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/protobuf/d0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 2
    .line 3
    sget-object v1, Lcom/google/protobuf/X$c;->LIST:Lcom/google/protobuf/X$c;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 8
    .line 9
    sget-object v2, Lcom/google/protobuf/X$c;->MAP:Lcom/google/protobuf/X$c;

    .line 10
    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/google/protobuf/X;->c:Lcom/google/protobuf/X$b;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/google/protobuf/X;->b(Lcom/google/protobuf/X$b;)Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/google/protobuf/X;->d:Ljava/util/ArrayList;

    .line 20
    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lcom/google/protobuf/X;->c:Lcom/google/protobuf/X$b;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 25
    .line 26
    :cond_1
    iget-object p0, p0, Lcom/google/protobuf/X;->d:Ljava/util/ArrayList;

    .line 27
    .line 28
    return-object p0
.end method

.method public final g()Lcom/google/protobuf/X$b;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 2
    .line 3
    sget-object v1, Lcom/google/protobuf/X$c;->MAP:Lcom/google/protobuf/X$c;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 8
    .line 9
    sget-object v2, Lcom/google/protobuf/X$c;->LIST:Lcom/google/protobuf/X$c;

    .line 10
    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/google/protobuf/X;->d:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/google/protobuf/X;->a(Ljava/util/ArrayList;)Lcom/google/protobuf/X$b;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/google/protobuf/X;->c:Lcom/google/protobuf/X$b;

    .line 20
    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lcom/google/protobuf/X;->d:Ljava/util/ArrayList;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/google/protobuf/X;->b:Lcom/google/protobuf/X$c;

    .line 25
    .line 26
    :cond_1
    iget-object p0, p0, Lcom/google/protobuf/X;->c:Lcom/google/protobuf/X$b;

    .line 27
    .line 28
    return-object p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/X;->e()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/google/protobuf/Y;->a(Ljava/util/Map;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
