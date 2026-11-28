.class public final LZ7/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/o;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lzh/o<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "Lcom/apple/android/music/model/CollectionItemView;",
        ">;>;"
    }
.end annotation


# instance fields
.field public a:LAh/b;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:LZ7/d$a;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:LI3/v;

.field public final synthetic g:LZ7/d;


# direct methods
.method public constructor <init>(LZ7/d;Ljava/util/ArrayList;LZ7/d$a;IILI3/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ7/c;->g:LZ7/d;

    .line 5
    .line 6
    iput-object p2, p0, LZ7/c;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, LZ7/c;->c:LZ7/d$a;

    .line 9
    .line 10
    iput p4, p0, LZ7/c;->d:I

    .line 11
    .line 12
    iput p5, p0, LZ7/c;->e:I

    .line 13
    .line 14
    iput-object p6, p0, LZ7/c;->f:LI3/v;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ7/c;->a:LAh/b;

    .line 2
    .line 3
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lcom/apple/android/music/common/D0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LZ7/c;->f:LI3/v;

    .line 7
    .line 8
    iput-object v1, v0, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/D0$a;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    :catchall_0
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 18
    .line 19
    iget-object v0, p0, LZ7/c;->g:LZ7/d;

    .line 20
    .line 21
    iget v1, p0, LZ7/c;->d:I

    .line 22
    .line 23
    iget v2, p0, LZ7/c;->e:I

    .line 24
    .line 25
    invoke-virtual {v0, v1, v2, p1}, LZ7/d;->r(IILjava/util/List;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-object p0, p0, LZ7/c;->c:LZ7/d$a;

    .line 30
    .line 31
    invoke-interface {p0, p1}, LZ7/d$a;->b(Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 6

    .line 1
    check-cast p1, Ljava/util/Map;

    .line 2
    .line 3
    iget-object v0, p0, LZ7/c;->b:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v1, p0, LZ7/c;->g:LZ7/d;

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Ljava/lang/String;

    .line 29
    .line 30
    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 35
    .line 36
    iget-object v5, v1, LZ7/d;->e:Ljava/util/HashMap;

    .line 37
    .line 38
    invoke-virtual {v5, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    invoke-static {v4}, LZ7/d;->k(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v5, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->removeAll(Ljava/util/Collection;)Z

    .line 59
    .line 60
    .line 61
    iget-object p1, v1, LZ7/d;->c:LZ6/f;

    .line 62
    .line 63
    invoke-static {v1, p1, v2}, LZ7/d;->i(LZ7/d;LZ6/f;Ljava/util/ArrayList;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, LZ7/c;->c:LZ7/d$a;

    .line 67
    .line 68
    iget v2, p0, LZ7/c;->d:I

    .line 69
    .line 70
    iget v3, p0, LZ7/c;->e:I

    .line 71
    .line 72
    invoke-virtual {v1, v0}, LZ7/d;->q(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v1, v2, v3, v0}, LZ7/d;->r(IILjava/util/List;)Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-interface {p1, v0}, LZ7/d$a;->b(Ljava/util/List;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, LZ7/c;->a:LAh/b;

    .line 84
    .line 85
    invoke-interface {p1}, LAh/b;->dispose()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :catch_0
    move-exception p1

    .line 90
    iget-object p0, p0, LZ7/c;->a:LAh/b;

    .line 91
    .line 92
    if-eqz p0, :cond_2

    .line 93
    .line 94
    invoke-interface {p0}, LAh/b;->e()Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    if-eqz p0, :cond_1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    throw p1

    .line 102
    :cond_2
    :goto_1
    return-void
.end method
