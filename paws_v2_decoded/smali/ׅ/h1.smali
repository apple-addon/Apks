.class public final Lׅ/h1;
.super Ljava/util/TimerTask;
.source "_"


# instance fields
.field public final synthetic A:Lׅ/i1;

.field public final B:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lׅ/i1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/h1;->A:Lׅ/i1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lׅ/h1;->B:Ljava/util/ArrayList;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/h1;->A:Lׅ/i1;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/h1;->B:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    move-object v2, v0

    .line 9
    check-cast v2, Lׅ/j92;

    .line 10
    .line 11
    new-instance v3, Ljava/util/ArrayList;

    .line 12
    .line 13
    iget-object v2, v2, Lׅ/j92;->р:Ljava/util/HashSet;

    .line 14
    .line 15
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 16
    .line 17
    .line 18
    invoke-static {v3}, Lj$/util/DesugarCollections;->unmodifiableCollection(Ljava/util/Collection;)Ljava/util/Collection;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 23
    .line 24
    .line 25
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    iget v4, v0, Lׅ/i1;->K:I

    .line 30
    .line 31
    mul-int/lit16 v4, v4, 0x5dc

    .line 32
    .line 33
    int-to-long v4, v4

    .line 34
    sub-long/2addr v2, v4

    .line 35
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    const/4 v5, 0x0

    .line 40
    :goto_0
    if-ge v5, v4, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    add-int/lit8 v5, v5, 0x1

    .line 47
    .line 48
    check-cast v6, Lׅ/c92;

    .line 49
    .line 50
    invoke-static {v0, v6, v2, v3}, Lׅ/i1;->a(Lׅ/i1;Lׅ/c92;J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    :cond_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 55
    .line 56
    .line 57
    return-void
.end method
