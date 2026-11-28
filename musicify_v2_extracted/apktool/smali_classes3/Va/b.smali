.class public final synthetic LVa/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LV0/j0;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:LX0/j;

.field public final synthetic e:LTa/m0;


# direct methods
.method public synthetic constructor <init>(LV0/j0;JJLX0/j;LTa/m0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVa/b;->a:LV0/j0;

    .line 5
    .line 6
    iput-wide p2, p0, LVa/b;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, LVa/b;->c:J

    .line 9
    .line 10
    iput-object p6, p0, LVa/b;->d:LX0/j;

    .line 11
    .line 12
    iput-object p7, p0, LVa/b;->e:LTa/m0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-wide v2, v0, LVa/b;->b:J

    .line 4
    .line 5
    iget-wide v4, v0, LVa/b;->c:J

    .line 6
    .line 7
    iget-object v1, v0, LVa/b;->e:LTa/m0;

    .line 8
    .line 9
    move-object/from16 v6, p1

    .line 10
    .line 11
    check-cast v6, LX0/c;

    .line 12
    .line 13
    const-string v7, "$this$onDrawWithContent"

    .line 14
    .line 15
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v6}, LX0/e;->E1()LX0/a$b;

    .line 19
    .line 20
    .line 21
    move-result-object v15

    .line 22
    invoke-virtual {v15}, LX0/a$b;->d()J

    .line 23
    .line 24
    .line 25
    move-result-wide v7

    .line 26
    invoke-virtual {v15}, LX0/a$b;->a()LV0/x;

    .line 27
    .line 28
    .line 29
    move-result-object v9

    .line 30
    invoke-interface {v9}, LV0/x;->save()V

    .line 31
    .line 32
    .line 33
    :try_start_0
    iget-object v9, v15, LX0/a$b;->a:LX0/b;

    .line 34
    .line 35
    invoke-virtual {v9}, LX0/b;->t()J

    .line 36
    .line 37
    .line 38
    move-result-wide v10

    .line 39
    const/high16 v12, 0x42340000    # 45.0f

    .line 40
    .line 41
    invoke-virtual {v9, v10, v11, v12}, LX0/b;->d(JF)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v9}, LX0/b;->t()J

    .line 45
    .line 46
    .line 47
    move-result-wide v10

    .line 48
    const/high16 v12, 0x3e800000    # 0.25f

    .line 49
    .line 50
    const v13, 0x3e99999a    # 0.3f

    .line 51
    .line 52
    .line 53
    invoke-virtual {v9, v13, v12, v10, v11}, LX0/b;->b(FFJ)V

    .line 54
    .line 55
    .line 56
    const/high16 v10, -0x3d380000    # -100.0f

    .line 57
    .line 58
    const/4 v11, 0x0

    .line 59
    const/4 v12, 0x2

    .line 60
    invoke-static {v9, v10, v11, v12}, LX0/g;->e(LX0/g;FFI)V

    .line 61
    .line 62
    .line 63
    iget-wide v9, v1, LTa/m0;->n:J

    .line 64
    .line 65
    invoke-static {v9, v10, v13}, LV0/y;->b(JF)J

    .line 66
    .line 67
    .line 68
    move-result-wide v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 69
    move-wide v11, v7

    .line 70
    move-wide v7, v2

    .line 71
    move-wide v2, v9

    .line 72
    move-wide v9, v4

    .line 73
    const/high16 v5, 0x43b40000    # 360.0f

    .line 74
    .line 75
    move-object v1, v6

    .line 76
    const/4 v6, 0x0

    .line 77
    move-wide v12, v11

    .line 78
    const/4 v11, 0x0

    .line 79
    move-wide v13, v12

    .line 80
    const/4 v12, 0x0

    .line 81
    move-wide/from16 v16, v13

    .line 82
    .line 83
    const/4 v13, 0x0

    .line 84
    const/16 v14, 0x3c0

    .line 85
    .line 86
    const/high16 v4, 0x43480000    # 200.0f

    .line 87
    .line 88
    move-wide/from16 v18, v16

    .line 89
    .line 90
    :try_start_1
    invoke-static/range {v1 .. v14}, LX0/e;->w1(LX0/e;JFFZJJFLX0/f;II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 91
    .line 92
    .line 93
    move-wide/from16 v11, v18

    .line 94
    .line 95
    invoke-static {v15, v11, v12}, LH/a;->i(LX0/a$b;J)V

    .line 96
    .line 97
    .line 98
    move-object v2, v1

    .line 99
    iget-object v1, v0, LVa/b;->a:LV0/j0;

    .line 100
    .line 101
    iget-object v6, v0, LVa/b;->d:LX0/j;

    .line 102
    .line 103
    invoke-interface {v2}, LX0/e;->E1()LX0/a$b;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    invoke-virtual {v11}, LX0/a$b;->d()J

    .line 108
    .line 109
    .line 110
    move-result-wide v12

    .line 111
    invoke-virtual {v11}, LX0/a$b;->a()LV0/x;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-interface {v0}, LV0/x;->save()V

    .line 116
    .line 117
    .line 118
    :try_start_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    move-object v0, v2

    .line 121
    move-wide v2, v7

    .line 122
    move-wide v4, v9

    .line 123
    invoke-interface/range {v0 .. v6}, LX0/e;->E0(LV0/j0;JJLX0/f;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 124
    .line 125
    .line 126
    invoke-static {v11, v12, v13}, LH/a;->i(LX0/a$b;J)V

    .line 127
    .line 128
    .line 129
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 130
    .line 131
    return-object v0

    .line 132
    :catchall_0
    move-exception v0

    .line 133
    invoke-static {v11, v12, v13}, LH/a;->i(LX0/a$b;J)V

    .line 134
    .line 135
    .line 136
    throw v0

    .line 137
    :catchall_1
    move-exception v0

    .line 138
    move-wide/from16 v11, v18

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :catchall_2
    move-exception v0

    .line 142
    move-wide v11, v7

    .line 143
    :goto_0
    invoke-static {v15, v11, v12}, LH/a;->i(LX0/a$b;J)V

    .line 144
    .line 145
    .line 146
    throw v0
.end method
