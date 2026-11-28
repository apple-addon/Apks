.class public final Lw0/A5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lk0/c;


# instance fields
.field public final synthetic a:Lk0/e;

.field public final synthetic b:Lk0/d;

.field public final synthetic c:Lw0/J5$b;

.field public final synthetic d:LH0/h;

.field public final synthetic e:Z

.field public final synthetic f:LQ/k;

.field public final synthetic g:LS/T0;

.field public final synthetic h:Lw0/u5;

.field public final synthetic i:LH0/h;


# direct methods
.method public constructor <init>(Lk0/e;Lk0/d;Lw0/J5$b;LH0/h;ZLQ/k;LS/T0;Lw0/u5;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/A5;->a:Lk0/e;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/A5;->b:Lk0/d;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/A5;->c:Lw0/J5$b;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/A5;->d:LH0/h;

    .line 11
    .line 12
    iput-boolean p5, p0, Lw0/A5;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lw0/A5;->f:LQ/k;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/A5;->g:LS/T0;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/A5;->h:Lw0/u5;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/A5;->i:LH0/h;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final a(LH0/h;Lz0/n;I)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    const v2, -0x5a45073

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_0

    .line 19
    .line 20
    const/16 v3, 0x20

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/16 v3, 0x10

    .line 24
    .line 25
    :goto_0
    or-int/2addr v3, v1

    .line 26
    and-int/lit8 v4, v3, 0x13

    .line 27
    .line 28
    const/16 v5, 0x12

    .line 29
    .line 30
    const/4 v6, 0x1

    .line 31
    if-eq v4, v5, :cond_1

    .line 32
    .line 33
    move v4, v6

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v4, 0x0

    .line 36
    :goto_1
    and-int/2addr v3, v6

    .line 37
    invoke-virtual {v2, v3, v4}, Lz0/q;->s(IZ)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    iget-object v3, v0, Lw0/A5;->a:Lk0/e;

    .line 44
    .line 45
    invoke-virtual {v3}, Lk0/e;->b()Lk0/b;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    iget-object v4, v3, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 50
    .line 51
    sget-object v3, Lx0/H0;->Filled:Lx0/H0;

    .line 52
    .line 53
    sget-object v5, Lk0/d$c;->b:Lk0/d$c;

    .line 54
    .line 55
    iget-object v6, v0, Lw0/A5;->b:Lk0/d;

    .line 56
    .line 57
    invoke-static {v6, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v13

    .line 61
    iget-object v5, v0, Lw0/A5;->h:Lw0/u5;

    .line 62
    .line 63
    iget-object v6, v0, Lw0/A5;->i:LH0/h;

    .line 64
    .line 65
    move-object/from16 v19, v6

    .line 66
    .line 67
    iget-object v6, v0, Lw0/A5;->c:Lw0/J5$b;

    .line 68
    .line 69
    iget-object v8, v0, Lw0/A5;->d:LH0/h;

    .line 70
    .line 71
    const/4 v10, 0x0

    .line 72
    const/4 v11, 0x0

    .line 73
    const/4 v12, 0x0

    .line 74
    iget-boolean v14, v0, Lw0/A5;->e:Z

    .line 75
    .line 76
    const/4 v15, 0x0

    .line 77
    iget-object v7, v0, Lw0/A5;->f:LQ/k;

    .line 78
    .line 79
    iget-object v9, v0, Lw0/A5;->g:LS/T0;

    .line 80
    .line 81
    const/16 v21, 0x186

    .line 82
    .line 83
    const/16 v22, 0x0

    .line 84
    .line 85
    move-object/from16 v20, v2

    .line 86
    .line 87
    move-object/from16 v18, v5

    .line 88
    .line 89
    move-object/from16 v16, v7

    .line 90
    .line 91
    move-object/from16 v17, v9

    .line 92
    .line 93
    const/4 v7, 0x0

    .line 94
    const/4 v9, 0x0

    .line 95
    move-object/from16 v5, p1

    .line 96
    .line 97
    invoke-static/range {v3 .. v22}, Lx0/G0;->a(Lx0/H0;Ljava/lang/CharSequence;Loi/p;Lw0/J5$b;LH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LH0/h;ZZZLQ/k;LS/T0;Lw0/u5;LH0/h;Lz0/n;II)V

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_2
    move-object/from16 v20, v2

    .line 102
    .line 103
    invoke-virtual/range {v20 .. v20}, Lz0/q;->I()V

    .line 104
    .line 105
    .line 106
    :goto_2
    invoke-virtual/range {v20 .. v20}, Lz0/q;->a0()Lz0/S0;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    if-eqz v2, :cond_3

    .line 111
    .line 112
    new-instance v3, LX2/u;

    .line 113
    .line 114
    const/4 v4, 0x1

    .line 115
    move-object/from16 v5, p1

    .line 116
    .line 117
    invoke-direct {v3, v1, v4, v0, v5}, LX2/u;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 121
    .line 122
    :cond_3
    return-void
.end method
