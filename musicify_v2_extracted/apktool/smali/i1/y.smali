.class public final Li1/y;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li1/y$a;
    }
.end annotation


# instance fields
.field public final a:LF/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/u<",
            "Li1/y$a;",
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
    new-instance v0, LF/u;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, LF/u;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Li1/y;->a:LF/u;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Li1/z;Landroidx/compose/ui/platform/a;)Li1/j;
    .locals 38

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    new-instance v1, LF/u;

    .line 4
    .line 5
    iget-object v2, v0, Li1/z;->a:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    invoke-direct {v1, v3}, LF/u;-><init>(I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_0
    if-ge v5, v3, :cond_2

    .line 20
    .line 21
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    check-cast v6, Li1/A;

    .line 26
    .line 27
    move-object/from16 v7, p0

    .line 28
    .line 29
    iget-object v8, v7, Li1/y;->a:LF/u;

    .line 30
    .line 31
    iget-wide v9, v6, Li1/A;->a:J

    .line 32
    .line 33
    invoke-virtual {v8, v9, v10}, LF/u;->b(J)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v9

    .line 37
    check-cast v9, Li1/y$a;

    .line 38
    .line 39
    if-nez v9, :cond_0

    .line 40
    .line 41
    iget-wide v9, v6, Li1/A;->b:J

    .line 42
    .line 43
    iget-wide v11, v6, Li1/A;->d:J

    .line 44
    .line 45
    move-wide/from16 v24, v9

    .line 46
    .line 47
    move-wide/from16 v26, v11

    .line 48
    .line 49
    const/16 v28, 0x0

    .line 50
    .line 51
    move-object/from16 v12, p2

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_0
    iget-wide v10, v9, Li1/y$a;->b:J

    .line 55
    .line 56
    move-object/from16 v12, p2

    .line 57
    .line 58
    invoke-virtual {v12, v10, v11}, Landroidx/compose/ui/platform/a;->M(J)J

    .line 59
    .line 60
    .line 61
    move-result-wide v10

    .line 62
    iget-wide v13, v9, Li1/y$a;->a:J

    .line 63
    .line 64
    iget-boolean v9, v9, Li1/y$a;->c:Z

    .line 65
    .line 66
    move/from16 v28, v9

    .line 67
    .line 68
    move-wide/from16 v26, v10

    .line 69
    .line 70
    move-wide/from16 v24, v13

    .line 71
    .line 72
    :goto_1
    new-instance v15, Li1/x;

    .line 73
    .line 74
    iget-object v9, v6, Li1/A;->i:Ljava/util/ArrayList;

    .line 75
    .line 76
    iget-wide v10, v6, Li1/A;->j:J

    .line 77
    .line 78
    iget-wide v13, v6, Li1/A;->k:J

    .line 79
    .line 80
    move/from16 v35, v5

    .line 81
    .line 82
    iget-wide v4, v6, Li1/A;->a:J

    .line 83
    .line 84
    move-object/from16 v36, v2

    .line 85
    .line 86
    move/from16 v37, v3

    .line 87
    .line 88
    iget-wide v2, v6, Li1/A;->b:J

    .line 89
    .line 90
    move-wide/from16 v18, v2

    .line 91
    .line 92
    iget-wide v2, v6, Li1/A;->d:J

    .line 93
    .line 94
    move-wide/from16 v20, v2

    .line 95
    .line 96
    iget-boolean v2, v6, Li1/A;->e:Z

    .line 97
    .line 98
    iget v3, v6, Li1/A;->f:F

    .line 99
    .line 100
    move/from16 v22, v2

    .line 101
    .line 102
    iget v2, v6, Li1/A;->g:I

    .line 103
    .line 104
    move/from16 v29, v2

    .line 105
    .line 106
    move/from16 v23, v3

    .line 107
    .line 108
    move-wide/from16 v16, v4

    .line 109
    .line 110
    move-object/from16 v30, v9

    .line 111
    .line 112
    move-wide/from16 v31, v10

    .line 113
    .line 114
    move-wide/from16 v33, v13

    .line 115
    .line 116
    invoke-direct/range {v15 .. v34}, Li1/x;-><init>(JJJZFJJZILjava/util/ArrayList;JJ)V

    .line 117
    .line 118
    .line 119
    move-wide/from16 v2, v16

    .line 120
    .line 121
    invoke-virtual {v1, v2, v3, v15}, LF/u;->i(JLjava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget-wide v2, v6, Li1/A;->a:J

    .line 125
    .line 126
    iget-boolean v4, v6, Li1/A;->e:Z

    .line 127
    .line 128
    if-eqz v4, :cond_1

    .line 129
    .line 130
    new-instance v13, Li1/y$a;

    .line 131
    .line 132
    iget-wide v14, v6, Li1/A;->b:J

    .line 133
    .line 134
    iget-wide v5, v6, Li1/A;->c:J

    .line 135
    .line 136
    move/from16 v18, v4

    .line 137
    .line 138
    move-wide/from16 v16, v5

    .line 139
    .line 140
    invoke-direct/range {v13 .. v18}, Li1/y$a;-><init>(JJZ)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v8, v2, v3, v13}, LF/u;->i(JLjava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_1
    invoke-virtual {v8, v2, v3}, LF/u;->j(J)V

    .line 148
    .line 149
    .line 150
    :goto_2
    add-int/lit8 v5, v35, 0x1

    .line 151
    .line 152
    move-object/from16 v2, v36

    .line 153
    .line 154
    move/from16 v3, v37

    .line 155
    .line 156
    goto/16 :goto_0

    .line 157
    .line 158
    :cond_2
    new-instance v2, Li1/j;

    .line 159
    .line 160
    invoke-direct {v2, v1, v0}, Li1/j;-><init>(LF/u;Li1/z;)V

    .line 161
    .line 162
    .line 163
    return-object v2
.end method
