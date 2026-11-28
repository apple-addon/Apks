.class public LK5/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK5/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LK5/g<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

.field public b:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/util/List<",
            "LK5/g<",
            "Ljava/lang/String;",
            ">;>;>;"
        }
    .end annotation
.end field

.field public final c:LOa/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOa/f<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public d:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;Landroid/util/SparseArray;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;",
            "Landroid/util/SparseArray<",
            "Ljava/util/List<",
            "LK5/g<",
            "Ljava/lang/String;",
            ">;>;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LK5/n;->d:I

    .line 6
    .line 7
    iput-object p1, p0, LK5/n;->a:Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 8
    .line 9
    iput-object p2, p0, LK5/n;->b:Landroid/util/SparseArray;

    .line 10
    .line 11
    invoke-static {}, LOa/f;->k()LOa/f;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, LK5/n;->c:LOa/f;

    .line 16
    .line 17
    return-void
.end method

.method public static synthetic c(LK5/n;)LOa/f;
    .locals 0

    .line 1
    iget-object p0, p0, LK5/n;->c:LOa/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(LK5/n;)I
    .locals 2

    .line 1
    iget v0, p0, LK5/n;->d:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, LK5/n;->d:I

    .line 6
    .line 7
    return v0
.end method


# virtual methods
.method public bridge synthetic a()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LK5/n;->e()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b()Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lja/B<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK5/n;->b:Landroid/util/SparseArray;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, LK5/n;->c:LOa/f;

    .line 13
    .line 14
    new-instance v1, LK5/n$b;

    .line 15
    .line 16
    invoke-direct {v1, p0}, LK5/n$b;-><init>(LK5/n;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lja/B;->doOnSubscribe(Lra/g;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_1
    :goto_0
    iget-object v0, p0, LK5/n;->c:LOa/f;

    .line 25
    .line 26
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, LK5/n;->b:Landroid/util/SparseArray;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_2

    .line 9
    .line 10
    iget-object v1, p0, LK5/n;->b:Landroid/util/SparseArray;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    check-cast v2, LK5/g;

    .line 33
    .line 34
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 35
    .line 36
    .line 37
    invoke-interface {v2}, LK5/g;->a()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Ljava/lang/String;

    .line 42
    .line 43
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_0

    .line 48
    .line 49
    return-object v2

    .line 50
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const/4 v0, 0x0

    .line 54
    return-object v0
.end method

.method public final f(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LK5/g<",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, LOa/f;->k()LOa/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, LK5/g;

    .line 25
    .line 26
    invoke-interface {v2}, LK5/g;->b()Lja/B;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    new-instance v3, LK5/n$c;

    .line 31
    .line 32
    invoke-direct {v3, p0, v0}, LK5/n$c;-><init>(LK5/n;LOa/f;)V

    .line 33
    .line 34
    .line 35
    new-instance v4, LK5/n$d;

    .line 36
    .line 37
    invoke-direct {v4, p0, v0}, LK5/n$d;-><init>(LK5/n;LOa/f;)V

    .line 38
    .line 39
    .line 40
    new-instance v5, LK5/n$e;

    .line 41
    .line 42
    invoke-direct {v5, p0, v0}, LK5/n$e;-><init>(LK5/n;LOa/f;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, v3, v4, v5}, Lja/B;->subscribe(Lra/g;Lra/g;Lra/a;)Loa/c;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    new-instance p1, LK5/n$f;

    .line 54
    .line 55
    invoke-direct {p1, p0, v1}, LK5/n$f;-><init>(LK5/n;Ljava/util/List;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, p1}, Lja/B;->doOnNext(Lra/g;)Lja/B;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Lja/B;->blockingFirst()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    check-cast p1, Ljava/lang/String;

    .line 67
    .line 68
    iget-object v0, p0, LK5/n;->c:LOa/f;

    .line 69
    .line 70
    invoke-virtual {v0, p1}, LOa/f;->onNext(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, LK5/n;->c:LOa/f;

    .line 74
    .line 75
    invoke-virtual {p1}, LOa/f;->onComplete()V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public g()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, LK5/n;->b:Landroid/util/SparseArray;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, LK5/n;->b:Landroid/util/SparseArray;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/util/List;

    .line 17
    .line 18
    invoke-static {}, LOa/f;->k()LOa/f;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, LK5/g;

    .line 37
    .line 38
    invoke-interface {v3}, LK5/g;->b()Lja/B;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v3, v2}, Lja/B;->subscribe(Lja/I;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    new-instance v1, LK5/n$a;

    .line 47
    .line 48
    invoke-direct {v1, p0}, LK5/n$a;-><init>(LK5/n;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v1}, Lja/B;->blockingSubscribe(Lja/I;)V

    .line 52
    .line 53
    .line 54
    add-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    iget-object v0, p0, LK5/n;->c:LOa/f;

    .line 58
    .line 59
    invoke-virtual {v0}, LOa/f;->onComplete()V

    .line 60
    .line 61
    .line 62
    return-void
.end method
