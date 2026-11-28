.class public abstract LW/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LF/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/B<",
            "Ljava/util/List<",
            "LW/f0$b;",
            ">;>;"
        }
    .end annotation
.end field

.field public final b:LF/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/B<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>(LC3/b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object p1, LF/l;->a:LF/B;

    .line 5
    .line 6
    new-instance p1, LF/B;

    .line 7
    .line 8
    invoke-direct {p1}, LF/B;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LW/d;->a:LF/B;

    .line 12
    .line 13
    sget-object p1, LF/n;->a:[I

    .line 14
    .line 15
    new-instance p1, LF/C;

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-direct {p1, v0}, LF/C;-><init>(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    new-instance p1, LF/B;

    .line 22
    .line 23
    invoke-direct {p1}, LF/B;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LW/d;->b:LF/B;

    .line 27
    .line 28
    const p1, 0x7fffffff

    .line 29
    .line 30
    .line 31
    iput p1, p0, LW/d;->c:I

    .line 32
    .line 33
    const/high16 p1, -0x80000000

    .line 34
    .line 35
    iput p1, p0, LW/d;->d:I

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    .line 1
    iget v0, p0, LW/d;->c:I

    .line 2
    .line 3
    const v1, 0x7fffffff

    .line 4
    .line 5
    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget p0, p0, LW/d;->d:I

    .line 9
    .line 10
    const/high16 v0, -0x80000000

    .line 11
    .line 12
    if-eq p0, v0, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public final b()V
    .locals 14

    .line 1
    const v0, 0x7fffffff

    .line 2
    .line 3
    .line 4
    iput v0, p0, LW/d;->c:I

    .line 5
    .line 6
    const/high16 v0, -0x80000000

    .line 7
    .line 8
    iput v0, p0, LW/d;->d:I

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iget-object v1, p0, LW/d;->b:LF/B;

    .line 12
    .line 13
    invoke-virtual {v1}, LF/B;->c()V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, LW/d;->a:LF/B;

    .line 17
    .line 18
    iget-object v1, p0, LF/k;->a:[J

    .line 19
    .line 20
    array-length v2, v1

    .line 21
    add-int/lit8 v2, v2, -0x2

    .line 22
    .line 23
    if-ltz v2, :cond_4

    .line 24
    .line 25
    move v3, v0

    .line 26
    :goto_0
    aget-wide v4, v1, v3

    .line 27
    .line 28
    not-long v6, v4

    .line 29
    const/4 v8, 0x7

    .line 30
    shl-long/2addr v6, v8

    .line 31
    and-long/2addr v6, v4

    .line 32
    const-wide v8, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    and-long/2addr v6, v8

    .line 38
    cmp-long v6, v6, v8

    .line 39
    .line 40
    if-eqz v6, :cond_3

    .line 41
    .line 42
    sub-int v6, v3, v2

    .line 43
    .line 44
    not-int v6, v6

    .line 45
    ushr-int/lit8 v6, v6, 0x1f

    .line 46
    .line 47
    const/16 v7, 0x8

    .line 48
    .line 49
    rsub-int/lit8 v6, v6, 0x8

    .line 50
    .line 51
    move v8, v0

    .line 52
    :goto_1
    if-ge v8, v6, :cond_2

    .line 53
    .line 54
    const-wide/16 v9, 0xff

    .line 55
    .line 56
    and-long/2addr v9, v4

    .line 57
    const-wide/16 v11, 0x80

    .line 58
    .line 59
    cmp-long v9, v9, v11

    .line 60
    .line 61
    if-gez v9, :cond_1

    .line 62
    .line 63
    shl-int/lit8 v9, v3, 0x3

    .line 64
    .line 65
    add-int/2addr v9, v8

    .line 66
    iget-object v10, p0, LF/k;->b:[I

    .line 67
    .line 68
    aget v10, v10, v9

    .line 69
    .line 70
    iget-object v10, p0, LF/k;->c:[Ljava/lang/Object;

    .line 71
    .line 72
    aget-object v10, v10, v9

    .line 73
    .line 74
    check-cast v10, Ljava/util/List;

    .line 75
    .line 76
    move-object v11, v10

    .line 77
    check-cast v11, Ljava/util/Collection;

    .line 78
    .line 79
    invoke-interface {v11}, Ljava/util/Collection;->size()I

    .line 80
    .line 81
    .line 82
    move-result v11

    .line 83
    move v12, v0

    .line 84
    :goto_2
    if-ge v12, v11, :cond_0

    .line 85
    .line 86
    invoke-interface {v10, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v13

    .line 90
    check-cast v13, LW/f0$b;

    .line 91
    .line 92
    invoke-interface {v13}, LW/f0$b;->cancel()V

    .line 93
    .line 94
    .line 95
    add-int/lit8 v12, v12, 0x1

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_0
    invoke-virtual {p0, v9}, LF/B;->h(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    :cond_1
    shr-long/2addr v4, v7

    .line 102
    add-int/lit8 v8, v8, 0x1

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_2
    if-ne v6, v7, :cond_4

    .line 106
    .line 107
    :cond_3
    if-eq v3, v2, :cond_4

    .line 108
    .line 109
    add-int/lit8 v3, v3, 0x1

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_4
    return-void
.end method
