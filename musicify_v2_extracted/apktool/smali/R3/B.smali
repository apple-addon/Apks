.class public final LR3/B;
.super LR3/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/B$a;,
        LR3/B$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LR3/g<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# static fields
.field public static final s:Lz3/w;


# instance fields
.field public final k:[LR3/v;

.field public final l:Ljava/util/ArrayList;

.field public final m:[Lz3/M;

.field public final n:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LR3/v;",
            ">;"
        }
    .end annotation
.end field

.field public final o:Lcom/apple/android/music/library3/W;

.field public p:I

.field public q:[[J

.field public r:LR3/B$a;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lz3/w$c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lz3/w$c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LUf/m0;->g:LUf/m0;

    .line 7
    .line 8
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 9
    .line 10
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 11
    .line 12
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 13
    .line 14
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 15
    .line 16
    new-instance v1, Lz3/w$f$a;

    .line 17
    .line 18
    invoke-direct {v1}, Lz3/w$f$a;-><init>()V

    .line 19
    .line 20
    .line 21
    sget-object v8, Lz3/w$h;->d:Lz3/w$h;

    .line 22
    .line 23
    new-instance v2, Lz3/w;

    .line 24
    .line 25
    new-instance v4, Lz3/w$d;

    .line 26
    .line 27
    invoke-direct {v4, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 28
    .line 29
    .line 30
    new-instance v6, Lz3/w$f;

    .line 31
    .line 32
    invoke-direct {v6, v1}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 33
    .line 34
    .line 35
    sget-object v7, Lz3/y;->L:Lz3/y;

    .line 36
    .line 37
    const-string v3, "MergingMediaSource"

    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    invoke-direct/range {v2 .. v8}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 41
    .line 42
    .line 43
    sput-object v2, LR3/B;->s:Lz3/w;

    .line 44
    .line 45
    return-void
.end method

.method public varargs constructor <init>([LR3/v;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/library3/W;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LR3/g;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LR3/B;->k:[LR3/v;

    .line 10
    .line 11
    iput-object v0, p0, LR3/B;->o:Lcom/apple/android/music/library3/W;

    .line 12
    .line 13
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, LR3/B;->n:Ljava/util/ArrayList;

    .line 23
    .line 24
    const/4 v0, -0x1

    .line 25
    iput v0, p0, LR3/B;->p:I

    .line 26
    .line 27
    new-instance v0, Ljava/util/ArrayList;

    .line 28
    .line 29
    array-length v1, p1

    .line 30
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, LR3/B;->l:Ljava/util/ArrayList;

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    move v1, v0

    .line 37
    :goto_0
    array-length v2, p1

    .line 38
    if-ge v1, v2, :cond_0

    .line 39
    .line 40
    iget-object v2, p0, LR3/B;->l:Ljava/util/ArrayList;

    .line 41
    .line 42
    new-instance v3, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    array-length p1, p1

    .line 54
    new-array p1, p1, [Lz3/M;

    .line 55
    .line 56
    iput-object p1, p0, LR3/B;->m:[Lz3/M;

    .line 57
    .line 58
    new-array p1, v0, [[J

    .line 59
    .line 60
    iput-object p1, p0, LR3/B;->q:[[J

    .line 61
    .line 62
    new-instance p0, Ljava/util/HashMap;

    .line 63
    .line 64
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string p0, "expectedKeys"

    .line 68
    .line 69
    const/16 p1, 0x8

    .line 70
    .line 71
    invoke-static {p1, p0}, LFi/i;->d(ILjava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const-string p0, "expectedValuesPerKey"

    .line 75
    .line 76
    const/4 v0, 0x2

    .line 77
    invoke-static {v0, p0}, LFi/i;->d(ILjava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-static {p1}, LUf/s;->b(I)LUf/s;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    new-instance p1, LUf/a0;

    .line 85
    .line 86
    invoke-direct {p1}, LUf/a0;-><init>()V

    .line 87
    .line 88
    .line 89
    new-instance v0, LUf/b0;

    .line 90
    .line 91
    invoke-direct {v0, p0}, LUf/e;-><init>(Ljava/util/Map;)V

    .line 92
    .line 93
    .line 94
    iput-object p1, v0, LUf/b0;->g:LTf/r;

    .line 95
    .line 96
    return-void
.end method


# virtual methods
.method public final b()Lz3/w;
    .locals 1

    .line 1
    iget-object p0, p0, LR3/B;->k:[LR3/v;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aget-object p0, p0, v0

    .line 8
    .line 9
    invoke-interface {p0}, LR3/v;->b()Lz3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    sget-object p0, LR3/B;->s:Lz3/w;

    .line 15
    .line 16
    return-object p0
.end method

.method public final g(Lz3/w;)Z
    .locals 2

    .line 1
    iget-object p0, p0, LR3/B;->k:[LR3/v;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    aget-object p0, p0, v1

    .line 8
    .line 9
    invoke-interface {p0, p1}, LR3/v;->g(Lz3/w;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    return v1
.end method

.method public final h(LR3/v$b;LV3/b;J)LR3/u;
    .locals 10

    .line 1
    iget-object v0, p0, LR3/B;->k:[LR3/v;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    new-array v2, v1, [LR3/u;

    .line 5
    .line 6
    iget-object v3, p0, LR3/B;->m:[Lz3/M;

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    aget-object v5, v3, v4

    .line 10
    .line 11
    iget-object v6, p1, LR3/v$b;->a:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-virtual {v5, v6}, Lz3/M;->b(Ljava/lang/Object;)I

    .line 14
    .line 15
    .line 16
    move-result v5

    .line 17
    :goto_0
    if-ge v4, v1, :cond_0

    .line 18
    .line 19
    aget-object v6, v3, v4

    .line 20
    .line 21
    invoke-virtual {v6, v5}, Lz3/M;->l(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    invoke-virtual {p1, v6}, LR3/v$b;->a(Ljava/lang/Object;)LR3/v$b;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    aget-object v7, v0, v4

    .line 30
    .line 31
    iget-object v8, p0, LR3/B;->q:[[J

    .line 32
    .line 33
    aget-object v8, v8, v5

    .line 34
    .line 35
    aget-wide v8, v8, v4

    .line 36
    .line 37
    sub-long v8, p3, v8

    .line 38
    .line 39
    invoke-interface {v7, v6, p2, v8, v9}, LR3/v;->h(LR3/v$b;LV3/b;J)LR3/u;

    .line 40
    .line 41
    .line 42
    move-result-object v7

    .line 43
    aput-object v7, v2, v4

    .line 44
    .line 45
    iget-object v7, p0, LR3/B;->l:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    check-cast v7, Ljava/util/List;

    .line 52
    .line 53
    new-instance v8, LR3/B$b;

    .line 54
    .line 55
    aget-object v9, v2, v4

    .line 56
    .line 57
    invoke-direct {v8, v6, v9}, LR3/B$b;-><init>(LR3/v$b;LR3/u;)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    add-int/lit8 v4, v4, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    new-instance p1, LR3/A;

    .line 67
    .line 68
    iget-object p2, p0, LR3/B;->q:[[J

    .line 69
    .line 70
    aget-object p2, p2, v5

    .line 71
    .line 72
    iget-object p0, p0, LR3/B;->o:Lcom/apple/android/music/library3/W;

    .line 73
    .line 74
    invoke-direct {p1, p0, p2, v2}, LR3/A;-><init>(Lcom/apple/android/music/library3/W;[J[LR3/u;)V

    .line 75
    .line 76
    .line 77
    return-object p1
.end method

.method public final i(Lz3/w;)V
    .locals 1

    .line 1
    iget-object p0, p0, LR3/B;->k:[LR3/v;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    aget-object p0, p0, v0

    .line 5
    .line 6
    invoke-interface {p0, p1}, LR3/v;->i(Lz3/w;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final j(LR3/u;)V
    .locals 8

    .line 1
    check-cast p1, LR3/A;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    move v1, v0

    .line 5
    :goto_0
    iget-object v2, p0, LR3/B;->k:[LR3/v;

    .line 6
    .line 7
    array-length v3, v2

    .line 8
    if-ge v1, v3, :cond_4

    .line 9
    .line 10
    iget-object v3, p0, LR3/B;->l:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    check-cast v3, Ljava/util/List;

    .line 17
    .line 18
    iget-object v4, p1, LR3/A;->b:[Z

    .line 19
    .line 20
    aget-boolean v4, v4, v1

    .line 21
    .line 22
    iget-object v5, p1, LR3/A;->a:[LR3/u;

    .line 23
    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    aget-object v4, v5, v1

    .line 27
    .line 28
    check-cast v4, LR3/Q;

    .line 29
    .line 30
    iget-object v4, v4, LR3/Q;->a:LR3/u;

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    aget-object v4, v5, v1

    .line 34
    .line 35
    :goto_1
    move v6, v0

    .line 36
    :goto_2
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    if-ge v6, v7, :cond_2

    .line 41
    .line 42
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    check-cast v7, LR3/B$b;

    .line 47
    .line 48
    iget-object v7, v7, LR3/B$b;->b:LR3/u;

    .line 49
    .line 50
    invoke-virtual {v7, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    if-eqz v7, :cond_1

    .line 55
    .line 56
    invoke-interface {v3, v6}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    :goto_3
    aget-object v2, v2, v1

    .line 64
    .line 65
    iget-object v3, p1, LR3/A;->b:[Z

    .line 66
    .line 67
    aget-boolean v3, v3, v1

    .line 68
    .line 69
    if-eqz v3, :cond_3

    .line 70
    .line 71
    aget-object v3, v5, v1

    .line 72
    .line 73
    check-cast v3, LR3/Q;

    .line 74
    .line 75
    iget-object v3, v3, LR3/Q;->a:LR3/u;

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_3
    aget-object v3, v5, v1

    .line 79
    .line 80
    :goto_4
    invoke-interface {v2, v3}, LR3/v;->j(LR3/u;)V

    .line 81
    .line 82
    .line 83
    add-int/lit8 v1, v1, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    return-void
.end method

.method public final maybeThrowSourceInfoRefreshError()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR3/B;->r:LR3/B$a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, LR3/g;->maybeThrowSourceInfoRefreshError()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    throw v0
.end method

.method public final r(LF3/C;)V
    .locals 2

    .line 1
    iput-object p1, p0, LR3/g;->j:LF3/C;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-static {p1}, LC3/d0;->p(LX3/i$e;)Landroid/os/Handler;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LR3/g;->i:Landroid/os/Handler;

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    :goto_0
    iget-object v0, p0, LR3/B;->k:[LR3/v;

    .line 12
    .line 13
    array-length v1, v0

    .line 14
    if-ge p1, v1, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    aget-object v0, v0, p1

    .line 21
    .line 22
    invoke-virtual {p0, v1, v0}, LR3/g;->y(Ljava/lang/Object;LR3/v;)V

    .line 23
    .line 24
    .line 25
    add-int/lit8 p1, p1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void
.end method

.method public final t()V
    .locals 2

    .line 1
    invoke-super {p0}, LR3/g;->t()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LR3/B;->m:[Lz3/M;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, -0x1

    .line 11
    iput v0, p0, LR3/B;->p:I

    .line 12
    .line 13
    iput-object v1, p0, LR3/B;->r:LR3/B$a;

    .line 14
    .line 15
    iget-object v0, p0, LR3/B;->n:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, LR3/B;->k:[LR3/v;

    .line 21
    .line 22
    invoke-static {v0, p0}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final u(Ljava/lang/Object;LR3/v$b;)LR3/v$b;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    iget-object p0, p0, LR3/B;->l:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/util/List;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    move v1, v0

    .line 17
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-ge v1, v2, :cond_1

    .line 22
    .line 23
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, LR3/B$b;

    .line 28
    .line 29
    iget-object v2, v2, LR3/B$b;->a:LR3/v$b;

    .line 30
    .line 31
    invoke-virtual {v2, p2}, LR3/v$b;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Ljava/util/List;

    .line 42
    .line 43
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, LR3/B$b;

    .line 48
    .line 49
    iget-object p0, p0, LR3/B$b;->a:LR3/v$b;

    .line 50
    .line 51
    return-object p0

    .line 52
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 p0, 0x0

    .line 56
    return-object p0
.end method

.method public final x(Ljava/lang/Object;LR3/a;Lz3/M;)V
    .locals 6

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    iget-object v0, p0, LR3/B;->r:LR3/B$a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget v0, p0, LR3/B;->p:I

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    invoke-virtual {p3}, Lz3/M;->h()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iput v0, p0, LR3/B;->p:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p3}, Lz3/M;->h()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget v1, p0, LR3/B;->p:I

    .line 25
    .line 26
    if-eq v0, v1, :cond_2

    .line 27
    .line 28
    new-instance p1, LR3/B$a;

    .line 29
    .line 30
    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, LR3/B;->r:LR3/B$a;

    .line 34
    .line 35
    return-void

    .line 36
    :cond_2
    :goto_0
    iget-object v0, p0, LR3/B;->q:[[J

    .line 37
    .line 38
    array-length v0, v0

    .line 39
    const/4 v1, 0x0

    .line 40
    iget-object v2, p0, LR3/B;->m:[Lz3/M;

    .line 41
    .line 42
    if-nez v0, :cond_3

    .line 43
    .line 44
    iget v0, p0, LR3/B;->p:I

    .line 45
    .line 46
    array-length v3, v2

    .line 47
    const/4 v4, 0x2

    .line 48
    new-array v4, v4, [I

    .line 49
    .line 50
    const/4 v5, 0x1

    .line 51
    aput v3, v4, v5

    .line 52
    .line 53
    aput v0, v4, v1

    .line 54
    .line 55
    sget-object v0, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 56
    .line 57
    invoke-static {v0, v4}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, [[J

    .line 62
    .line 63
    iput-object v0, p0, LR3/B;->q:[[J

    .line 64
    .line 65
    :cond_3
    iget-object v0, p0, LR3/B;->n:Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    aput-object p3, v2, p1

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_4

    .line 81
    .line 82
    aget-object p1, v2, v1

    .line 83
    .line 84
    invoke-virtual {p0, p1}, LR3/a;->s(Lz3/M;)V

    .line 85
    .line 86
    .line 87
    :cond_4
    :goto_1
    return-void
.end method
