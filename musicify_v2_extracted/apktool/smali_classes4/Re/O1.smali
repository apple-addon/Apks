.class public final synthetic LRe/O1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public synthetic a:LRe/I1;

.field public synthetic b:Ljava/util/List;


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LRe/O1;->a:LRe/I1;

    .line 2
    .line 3
    invoke-virtual {v0}, LRe/O;->g()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, LRe/u1;->d()LRe/x0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, LRe/x0;->r()Landroid/util/SparseArray;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object p0, p0, LRe/O1;->b:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, LRe/O3;

    .line 31
    .line 32
    iget v3, v2, LRe/O3;->c:I

    .line 33
    .line 34
    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->contains(I)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    iget v3, v2, LRe/O3;->c:I

    .line 41
    .line 42
    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Ljava/lang/Long;

    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 49
    .line 50
    .line 51
    move-result-wide v3

    .line 52
    iget-wide v5, v2, LRe/O3;->b:J

    .line 53
    .line 54
    cmp-long v3, v3, v5

    .line 55
    .line 56
    if-gez v3, :cond_0

    .line 57
    .line 58
    :cond_1
    invoke-virtual {v0}, LRe/I1;->C()Ljava/util/PriorityQueue;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v3, v2}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    invoke-virtual {v0}, LRe/I1;->H()V

    .line 67
    .line 68
    .line 69
    return-void
.end method
