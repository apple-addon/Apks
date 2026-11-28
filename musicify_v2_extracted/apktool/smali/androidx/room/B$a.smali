.class public final Landroidx/room/B$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/room/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Lp5/a;)Landroidx/room/B;
    .locals 5

    .line 1
    const-string v0, "supportSQLiteQuery"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lp5/a;->a:Ljava/lang/String;

    .line 7
    .line 8
    iget-object v1, p0, Lp5/a;->b:[Ljava/lang/Object;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    array-length v1, v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    const-string v2, "query"

    .line 16
    .line 17
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object v2, Landroidx/room/B;->h:Ljava/util/TreeMap;

    .line 21
    .line 22
    monitor-enter v2

    .line 23
    :try_start_0
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v2, v3}, Ljava/util/TreeMap;->ceilingEntry(Ljava/lang/Object;)Ljava/util/Map$Entry;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-virtual {v2, v4}, Ljava/util/TreeMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Landroidx/room/B;

    .line 45
    .line 46
    iput-object v0, v3, Landroidx/room/B;->a:Ljava/lang/String;

    .line 47
    .line 48
    iput v1, v3, Landroidx/room/B;->g:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    monitor-exit v2

    .line 51
    goto :goto_1

    .line 52
    :catchall_0
    move-exception p0

    .line 53
    goto :goto_2

    .line 54
    :cond_1
    :try_start_1
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    .line 56
    monitor-exit v2

    .line 57
    new-instance v3, Landroidx/room/B;

    .line 58
    .line 59
    invoke-direct {v3, v1}, Landroidx/room/B;-><init>(I)V

    .line 60
    .line 61
    .line 62
    iput-object v0, v3, Landroidx/room/B;->a:Ljava/lang/String;

    .line 63
    .line 64
    iput v1, v3, Landroidx/room/B;->g:I

    .line 65
    .line 66
    :goto_1
    new-instance v0, Landroidx/room/A;

    .line 67
    .line 68
    invoke-direct {v0, v3}, Landroidx/room/A;-><init>(Landroidx/room/B;)V

    .line 69
    .line 70
    .line 71
    iget-object p0, p0, Lp5/a;->b:[Ljava/lang/Object;

    .line 72
    .line 73
    invoke-static {v0, p0}, Lp5/a$a;->a(Lp5/d;[Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    return-object v3

    .line 77
    :goto_2
    monitor-exit v2

    .line 78
    throw p0
.end method
