.class public final Lm1/S$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm1/S;->h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lm1/b0;

.field public final synthetic b:Lm1/P;

.field public final synthetic c:I

.field public final synthetic d:Lm1/b0;


# direct methods
.method public constructor <init>(Lm1/b0;Lm1/P;ILm1/b0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lm1/S$a;->b:Lm1/P;

    .line 5
    .line 6
    iput p3, p0, Lm1/S$a;->c:I

    .line 7
    .line 8
    iput-object p4, p0, Lm1/S$a;->d:Lm1/b0;

    .line 9
    .line 10
    iput-object p1, p0, Lm1/S$a;->a:Lm1/b0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final e()I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/S$a;->a:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->e()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final g()I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/S$a;->a:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->g()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final j()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lm1/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lm1/S$a;->a:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->j()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final n()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lm1/S$a;->b:Lm1/P;

    .line 4
    .line 5
    iget v2, v0, Lm1/S$a;->c:I

    .line 6
    .line 7
    iput v2, v1, Lm1/P;->e:I

    .line 8
    .line 9
    iget-object v0, v0, Lm1/S$a;->d:Lm1/b0;

    .line 10
    .line 11
    invoke-interface {v0}, Lm1/b0;->n()V

    .line 12
    .line 13
    .line 14
    iget-object v0, v1, Lm1/P;->x:LF/K;

    .line 15
    .line 16
    iget-object v2, v0, LF/V;->a:[J

    .line 17
    .line 18
    array-length v3, v2

    .line 19
    add-int/lit8 v3, v3, -0x2

    .line 20
    .line 21
    if-ltz v3, :cond_6

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    :goto_0
    aget-wide v6, v2, v5

    .line 25
    .line 26
    not-long v8, v6

    .line 27
    const/4 v10, 0x7

    .line 28
    shl-long/2addr v8, v10

    .line 29
    and-long/2addr v8, v6

    .line 30
    const-wide v10, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    and-long/2addr v8, v10

    .line 36
    cmp-long v8, v8, v10

    .line 37
    .line 38
    if-eqz v8, :cond_5

    .line 39
    .line 40
    sub-int v8, v5, v3

    .line 41
    .line 42
    not-int v8, v8

    .line 43
    ushr-int/lit8 v8, v8, 0x1f

    .line 44
    .line 45
    const/16 v9, 0x8

    .line 46
    .line 47
    rsub-int/lit8 v8, v8, 0x8

    .line 48
    .line 49
    const/4 v10, 0x0

    .line 50
    :goto_1
    if-ge v10, v8, :cond_4

    .line 51
    .line 52
    const-wide/16 v11, 0xff

    .line 53
    .line 54
    and-long/2addr v11, v6

    .line 55
    const-wide/16 v13, 0x80

    .line 56
    .line 57
    cmp-long v11, v11, v13

    .line 58
    .line 59
    if-gez v11, :cond_3

    .line 60
    .line 61
    shl-int/lit8 v11, v5, 0x3

    .line 62
    .line 63
    add-int/2addr v11, v10

    .line 64
    iget-object v12, v0, LF/V;->b:[Ljava/lang/Object;

    .line 65
    .line 66
    aget-object v12, v12, v11

    .line 67
    .line 68
    iget-object v13, v0, LF/V;->c:[Ljava/lang/Object;

    .line 69
    .line 70
    aget-object v13, v13, v11

    .line 71
    .line 72
    check-cast v13, Lm1/M0$b;

    .line 73
    .line 74
    iget-object v14, v1, Lm1/P;->y:LB0/c;

    .line 75
    .line 76
    invoke-virtual {v14, v12}, LB0/c;->r(Ljava/lang/Object;)I

    .line 77
    .line 78
    .line 79
    move-result v15

    .line 80
    if-ltz v15, :cond_0

    .line 81
    .line 82
    iget v4, v1, Lm1/P;->e:I

    .line 83
    .line 84
    if-lt v15, v4, :cond_3

    .line 85
    .line 86
    :cond_0
    if-ltz v15, :cond_1

    .line 87
    .line 88
    sget-object v4, Lm1/K0;->b:Ljava/lang/Object;

    .line 89
    .line 90
    iget-object v14, v14, LB0/c;->a:[Ljava/lang/Object;

    .line 91
    .line 92
    aget-object v16, v14, v15

    .line 93
    .line 94
    aput-object v4, v14, v15

    .line 95
    .line 96
    :cond_1
    iget-object v4, v1, Lm1/P;->k:LF/K;

    .line 97
    .line 98
    invoke-virtual {v4, v12}, LF/V;->a(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-eqz v4, :cond_2

    .line 103
    .line 104
    invoke-interface {v13}, Lm1/M0$b;->dispose()V

    .line 105
    .line 106
    .line 107
    :cond_2
    invoke-virtual {v0, v11}, LF/K;->l(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    :cond_3
    shr-long/2addr v6, v9

    .line 111
    add-int/lit8 v10, v10, 0x1

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_4
    if-ne v8, v9, :cond_6

    .line 115
    .line 116
    :cond_5
    if-eq v5, v3, :cond_6

    .line 117
    .line 118
    add-int/lit8 v5, v5, 0x1

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_6
    iget v0, v1, Lm1/P;->d:I

    .line 122
    .line 123
    invoke-virtual {v1, v0}, Lm1/P;->h(I)V

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method public final o()Loi/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Lm1/H0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lm1/S$a;->a:Lm1/b0;

    .line 2
    .line 3
    invoke-interface {p0}, Lm1/b0;->o()Loi/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
