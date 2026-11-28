.class public final synthetic Lq0/u0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Lq0/k0;

.field public final synthetic b:LS/K;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:I

.field public final synthetic f:LH0/h;

.field public final synthetic g:LH0/h;

.field public final synthetic h:LH0/h;

.field public final synthetic j:LH0/h;

.field public final synthetic k:LH0/h;

.field public final synthetic l:Lq0/B0;


# direct methods
.method public synthetic constructor <init>(Lq0/k0;LS/K;JJILH0/h;LH0/h;LH0/h;LH0/h;LH0/h;Lq0/B0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/u0;->a:Lq0/k0;

    .line 5
    .line 6
    iput-object p2, p0, Lq0/u0;->b:LS/K;

    .line 7
    .line 8
    iput-wide p3, p0, Lq0/u0;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, Lq0/u0;->d:J

    .line 11
    .line 12
    iput p7, p0, Lq0/u0;->e:I

    .line 13
    .line 14
    iput-object p8, p0, Lq0/u0;->f:LH0/h;

    .line 15
    .line 16
    iput-object p9, p0, Lq0/u0;->g:LH0/h;

    .line 17
    .line 18
    iput-object p10, p0, Lq0/u0;->h:LH0/h;

    .line 19
    .line 20
    iput-object p11, p0, Lq0/u0;->j:LH0/h;

    .line 21
    .line 22
    iput-object p12, p0, Lq0/u0;->k:LH0/h;

    .line 23
    .line 24
    iput-object p13, p0, Lq0/u0;->l:Lq0/B0;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LO0/i;

    .line 6
    .line 7
    move-object/from16 v10, p2

    .line 8
    .line 9
    check-cast v10, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    and-int/lit8 v3, v2, 0x6

    .line 20
    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    invoke-interface {v10, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    const/4 v3, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v3, 0x2

    .line 32
    :goto_0
    or-int/2addr v2, v3

    .line 33
    :cond_1
    and-int/lit8 v3, v2, 0x13

    .line 34
    .line 35
    const/16 v4, 0x12

    .line 36
    .line 37
    const/4 v5, 0x1

    .line 38
    if-eq v3, v4, :cond_2

    .line 39
    .line 40
    move v3, v5

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    const/4 v3, 0x0

    .line 43
    :goto_1
    and-int/2addr v2, v5

    .line 44
    invoke-interface {v10, v2, v3}, Lz0/n;->s(IZ)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_5

    .line 49
    .line 50
    iget-object v2, v0, Lq0/u0;->a:Lq0/k0;

    .line 51
    .line 52
    invoke-interface {v10, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    iget-object v4, v0, Lq0/u0;->b:LS/K;

    .line 57
    .line 58
    invoke-interface {v10, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    or-int/2addr v3, v6

    .line 63
    invoke-interface {v10}, Lz0/n;->A()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    if-nez v3, :cond_3

    .line 68
    .line 69
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 70
    .line 71
    if-ne v6, v3, :cond_4

    .line 72
    .line 73
    :cond_3
    new-instance v6, LO4/v;

    .line 74
    .line 75
    const/4 v3, 0x2

    .line 76
    invoke-direct {v6, v2, v3, v4}, LO4/v;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v10, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    check-cast v6, Loi/l;

    .line 83
    .line 84
    invoke-static {v1, v6}, LS/y1;->b(LO0/i;Loi/l;)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    new-instance v11, Lq0/w0;

    .line 89
    .line 90
    iget-object v14, v0, Lq0/u0;->g:LH0/h;

    .line 91
    .line 92
    iget-object v15, v0, Lq0/u0;->h:LH0/h;

    .line 93
    .line 94
    iget-object v3, v0, Lq0/u0;->k:LH0/h;

    .line 95
    .line 96
    iget-object v4, v0, Lq0/u0;->l:Lq0/B0;

    .line 97
    .line 98
    iget v12, v0, Lq0/u0;->e:I

    .line 99
    .line 100
    iget-object v13, v0, Lq0/u0;->f:LH0/h;

    .line 101
    .line 102
    iget-object v6, v0, Lq0/u0;->j:LH0/h;

    .line 103
    .line 104
    move-object/from16 v16, v2

    .line 105
    .line 106
    move-object/from16 v18, v3

    .line 107
    .line 108
    move-object/from16 v19, v4

    .line 109
    .line 110
    move-object/from16 v17, v6

    .line 111
    .line 112
    invoke-direct/range {v11 .. v19}, Lq0/w0;-><init>(ILH0/h;LH0/h;LH0/h;Lq0/k0;LH0/h;LH0/h;Lq0/B0;)V

    .line 113
    .line 114
    .line 115
    const v2, -0x68f9b348

    .line 116
    .line 117
    .line 118
    invoke-static {v2, v5, v11, v10}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    iget-wide v6, v0, Lq0/u0;->d:J

    .line 123
    .line 124
    const/4 v8, 0x0

    .line 125
    const/4 v3, 0x0

    .line 126
    iget-wide v4, v0, Lq0/u0;->c:J

    .line 127
    .line 128
    const/high16 v11, 0x180000

    .line 129
    .line 130
    const/16 v12, 0x32

    .line 131
    .line 132
    move-object v2, v1

    .line 133
    invoke-static/range {v2 .. v12}, Lq0/c1;->a(LO0/i;LV0/f0;JJFLH0/h;Lz0/n;II)V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_5
    invoke-interface {v10}, Lz0/n;->I()V

    .line 138
    .line 139
    .line 140
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object v0
.end method
