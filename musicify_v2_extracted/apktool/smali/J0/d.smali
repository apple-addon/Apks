.class public final LJ0/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ0/f;


# instance fields
.field public a:Z

.field public b:Z

.field public c:Z

.field public final d:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LJ0/d;->a:Z

    .line 6
    .line 7
    new-instance v0, LF/K;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, v1}, LF/K;-><init>(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LJ0/d;->d:LF/K;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 15

    .line 1
    iget-object p0, p0, LJ0/d;->d:LF/K;

    .line 2
    .line 3
    iget-object v0, p0, LF/V;->c:[Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v1, p0, LF/V;->a:[J

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    add-int/lit8 v2, v2, -0x2

    .line 9
    .line 10
    if-ltz v2, :cond_5

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    move v4, v3

    .line 14
    :goto_0
    aget-wide v5, v1, v4

    .line 15
    .line 16
    not-long v7, v5

    .line 17
    const/4 v9, 0x7

    .line 18
    shl-long/2addr v7, v9

    .line 19
    and-long/2addr v7, v5

    .line 20
    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    and-long/2addr v7, v9

    .line 26
    cmp-long v7, v7, v9

    .line 27
    .line 28
    if-eqz v7, :cond_4

    .line 29
    .line 30
    sub-int v7, v4, v2

    .line 31
    .line 32
    not-int v7, v7

    .line 33
    ushr-int/lit8 v7, v7, 0x1f

    .line 34
    .line 35
    const/16 v8, 0x8

    .line 36
    .line 37
    rsub-int/lit8 v7, v7, 0x8

    .line 38
    .line 39
    move v9, v3

    .line 40
    :goto_1
    if-ge v9, v7, :cond_3

    .line 41
    .line 42
    const-wide/16 v10, 0xff

    .line 43
    .line 44
    and-long/2addr v10, v5

    .line 45
    const-wide/16 v12, 0x80

    .line 46
    .line 47
    cmp-long v10, v10, v12

    .line 48
    .line 49
    if-gez v10, :cond_2

    .line 50
    .line 51
    shl-int/lit8 v10, v4, 0x3

    .line 52
    .line 53
    add-int/2addr v10, v9

    .line 54
    aget-object v10, v0, v10

    .line 55
    .line 56
    instance-of v11, v10, LF/H;

    .line 57
    .line 58
    if-eqz v11, :cond_1

    .line 59
    .line 60
    const-string v11, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.retain.impl.SafeMultiValueMap>"

    .line 61
    .line 62
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    check-cast v10, LF/H;

    .line 66
    .line 67
    iget-object v11, v10, LF/P;->a:[Ljava/lang/Object;

    .line 68
    .line 69
    iget v10, v10, LF/P;->b:I

    .line 70
    .line 71
    move v12, v3

    .line 72
    :goto_2
    if-ge v12, v10, :cond_2

    .line 73
    .line 74
    aget-object v13, v11, v12

    .line 75
    .line 76
    instance-of v14, v13, LJ0/e;

    .line 77
    .line 78
    if-eqz v14, :cond_0

    .line 79
    .line 80
    check-cast v13, LJ0/e;

    .line 81
    .line 82
    invoke-interface {v13}, LJ0/e;->a()V

    .line 83
    .line 84
    .line 85
    :cond_0
    add-int/lit8 v12, v12, 0x1

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_1
    instance-of v11, v10, LJ0/e;

    .line 89
    .line 90
    if-eqz v11, :cond_2

    .line 91
    .line 92
    check-cast v10, LJ0/e;

    .line 93
    .line 94
    invoke-interface {v10}, LJ0/e;->a()V

    .line 95
    .line 96
    .line 97
    :cond_2
    shr-long/2addr v5, v8

    .line 98
    add-int/lit8 v9, v9, 0x1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_3
    if-ne v7, v8, :cond_5

    .line 102
    .line 103
    :cond_4
    if-eq v4, v2, :cond_5

    .line 104
    .line 105
    add-int/lit8 v4, v4, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_5
    invoke-virtual {p0}, LF/K;->g()V

    .line 109
    .line 110
    .line 111
    return-void
.end method
