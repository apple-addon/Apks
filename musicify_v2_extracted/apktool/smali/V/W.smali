.class public final LV/W;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final synthetic a:LV/Z;


# direct methods
.method public constructor <init>(LV/Z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/W;->a:LV/Z;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(I)Ljava/util/ArrayList;
    .locals 22

    .line 1
    const/4 v0, 0x1

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 5
    .line 6
    .line 7
    move-object/from16 v2, p0

    .line 8
    .line 9
    iget-object v2, v2, LV/W;->a:LV/Z;

    .line 10
    .line 11
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    const/4 v5, 0x0

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    invoke-virtual {v3}, LM0/g;->e()Loi/l;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    move-object v10, v4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v10, v5

    .line 25
    :goto_0
    invoke-static {v3}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 26
    .line 27
    .line 28
    move-result-object v11

    .line 29
    :try_start_0
    iget-boolean v4, v2, LV/Z;->b:Z

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    iget-object v4, v2, LV/Z;->c:LV/H;

    .line 34
    .line 35
    :goto_1
    move-object v9, v4

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    iget-object v4, v2, LV/Z;->e:Lz0/C0;

    .line 38
    .line 39
    invoke-virtual {v4}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    check-cast v4, LV/H;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :goto_2
    if-eqz v9, :cond_3

    .line 47
    .line 48
    new-instance v6, Lkotlin/jvm/internal/D;

    .line 49
    .line 50
    invoke-direct {v6}, Lkotlin/jvm/internal/D;-><init>()V

    .line 51
    .line 52
    .line 53
    iput v0, v6, Lkotlin/jvm/internal/D;->a:I

    .line 54
    .line 55
    iget-object v4, v9, LV/H;->k:Loi/l;

    .line 56
    .line 57
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    invoke-interface {v4, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    move-object v7, v4

    .line 66
    check-cast v7, Ljava/util/List;

    .line 67
    .line 68
    move-object v4, v7

    .line 69
    check-cast v4, Ljava/util/Collection;

    .line 70
    .line 71
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 72
    .line 73
    .line 74
    move-result v12

    .line 75
    const/4 v4, 0x0

    .line 76
    move v13, v4

    .line 77
    :goto_3
    if-ge v13, v12, :cond_2

    .line 78
    .line 79
    invoke-interface {v7, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    check-cast v4, Lkotlin/Pair;

    .line 84
    .line 85
    iget-object v14, v2, LV/Z;->o:LW/f0;

    .line 86
    .line 87
    invoke-virtual {v4}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    check-cast v8, Ljava/lang/Number;

    .line 92
    .line 93
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 94
    .line 95
    .line 96
    move-result v15

    .line 97
    invoke-virtual {v4}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    check-cast v4, LO1/a;

    .line 102
    .line 103
    move/from16 v20, v0

    .line 104
    .line 105
    move-object/from16 v21, v1

    .line 106
    .line 107
    iget-wide v0, v4, LO1/a;->a:J

    .line 108
    .line 109
    sget-object v4, LV/Z;->w:LL0/u;

    .line 110
    .line 111
    new-instance v19, LV/V;

    .line 112
    .line 113
    move/from16 v8, p1

    .line 114
    .line 115
    move-object/from16 v4, v19

    .line 116
    .line 117
    invoke-direct/range {v4 .. v9}, LV/V;-><init>(Ljava/util/ArrayList;Lkotlin/jvm/internal/D;Ljava/util/List;ILV/H;)V

    .line 118
    .line 119
    .line 120
    move-object/from16 v19, v4

    .line 121
    .line 122
    const/16 v18, 0x0

    .line 123
    .line 124
    move-wide/from16 v16, v0

    .line 125
    .line 126
    invoke-virtual/range {v14 .. v19}, LW/f0;->a(IJZLoi/l;)LW/f0$b;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    move-object/from16 v1, v21

    .line 131
    .line 132
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    add-int/lit8 v13, v13, 0x1

    .line 136
    .line 137
    move/from16 v0, v20

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :catchall_0
    move-exception v0

    .line 141
    goto :goto_4

    .line 142
    :cond_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 143
    .line 144
    :cond_3
    invoke-static {v3, v11, v10}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 145
    .line 146
    .line 147
    return-object v1

    .line 148
    :goto_4
    invoke-static {v3, v11, v10}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 149
    .line 150
    .line 151
    throw v0
.end method
