.class public final Lw0/g1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lw0/p1;

.field public final synthetic b:Lx0/M;

.field public final synthetic c:Lw0/H0;

.field public final synthetic d:Lw0/F0;

.field public final synthetic e:LT0/A;


# direct methods
.method public constructor <init>(Lw0/p1;Lx0/M;Lw0/H0;Lw0/F0;LT0/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/g1;->a:Lw0/p1;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/g1;->b:Lx0/M;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/g1;->c:Lw0/H0;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/g1;->d:Lw0/F0;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/g1;->e:LT0/A;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v13, p1

    .line 4
    .line 5
    check-cast v13, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v2, v1, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    const/4 v4, 0x1

    .line 19
    if-eq v2, v3, :cond_0

    .line 20
    .line 21
    move v2, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x0

    .line 24
    :goto_0
    and-int/2addr v1, v4

    .line 25
    invoke-interface {v13, v1, v2}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_5

    .line 30
    .line 31
    iget-object v1, v0, Lw0/g1;->a:Lw0/p1;

    .line 32
    .line 33
    invoke-virtual {v1}, Lw0/p1;->d()Ljava/lang/Long;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1}, Lw0/p1;->c()Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    move-object v4, v2

    .line 42
    move-object v5, v3

    .line 43
    invoke-virtual {v1}, Lw0/p1;->b()J

    .line 44
    .line 45
    .line 46
    move-result-wide v2

    .line 47
    move-object v6, v4

    .line 48
    invoke-virtual {v1}, Lw0/p1;->a()I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    invoke-interface {v13, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v8

    .line 60
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 61
    .line 62
    if-nez v7, :cond_1

    .line 63
    .line 64
    if-ne v8, v9, :cond_2

    .line 65
    .line 66
    :cond_1
    new-instance v8, Lq0/b0;

    .line 67
    .line 68
    const/4 v7, 0x2

    .line 69
    invoke-direct {v8, v1, v7}, Lq0/b0;-><init>(Ljava/lang/Object;I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v13, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    check-cast v8, Loi/p;

    .line 76
    .line 77
    invoke-interface {v13, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    invoke-interface {v13}, Lz0/n;->A()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v10

    .line 85
    if-nez v7, :cond_3

    .line 86
    .line 87
    if-ne v10, v9, :cond_4

    .line 88
    .line 89
    :cond_3
    new-instance v10, LI/t0;

    .line 90
    .line 91
    const/16 v7, 0x9

    .line 92
    .line 93
    invoke-direct {v10, v1, v7}, LI/t0;-><init>(Ljava/lang/Object;I)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v13, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    check-cast v10, Loi/l;

    .line 100
    .line 101
    iget-object v7, v1, Lw0/p1;->d:Lz0/C0;

    .line 102
    .line 103
    invoke-virtual {v7}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    check-cast v7, Lw0/Z3;

    .line 108
    .line 109
    iget-object v11, v0, Lw0/g1;->d:Lw0/F0;

    .line 110
    .line 111
    iget-object v12, v0, Lw0/g1;->e:LT0/A;

    .line 112
    .line 113
    move-object v9, v6

    .line 114
    move-object v6, v10

    .line 115
    move-object v10, v7

    .line 116
    iget-object v7, v0, Lw0/g1;->b:Lx0/M;

    .line 117
    .line 118
    iget-object v1, v1, Lw0/p1;->a:Lui/f;

    .line 119
    .line 120
    iget-object v0, v0, Lw0/g1;->c:Lw0/H0;

    .line 121
    .line 122
    const/4 v14, 0x0

    .line 123
    move-object v15, v9

    .line 124
    move-object v9, v0

    .line 125
    move-object v0, v15

    .line 126
    move-object v15, v8

    .line 127
    move-object v8, v1

    .line 128
    move-object v1, v5

    .line 129
    move-object v5, v15

    .line 130
    invoke-static/range {v0 .. v14}, Lw0/h1;->c(Ljava/lang/Long;Ljava/lang/Long;JILoi/p;Loi/l;Lx0/M;Lui/f;Lw0/H0;Lw0/Z3;Lw0/F0;LT0/A;Lz0/n;I)V

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_5
    invoke-interface {v13}, Lz0/n;->I()V

    .line 135
    .line 136
    .line 137
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    .line 139
    return-object v0
.end method
