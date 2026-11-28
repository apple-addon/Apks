.class public final LI/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LI/A;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI/X$a;,
        LI/X$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LI/A<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LI/X$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/X$b<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LI/X$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/X$b<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/X;->a:LI/X$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(LI/S0;)LI/j1;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LI/X;->f(LI/S0;)LI/t1;

    move-result-object p0

    return-object p0
.end method

.method public final bridge synthetic a(LI/S0;)LI/n1;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LI/X;->f(LI/S0;)LI/t1;

    move-result-object p0

    return-object p0
.end method

.method public final f(LI/S0;)LI/t1;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "LI/s;",
            ">(",
            "LI/S0<",
            "TT;TV;>;)",
            "LI/t1<",
            "TV;>;"
        }
    .end annotation

    .line 1
    new-instance v1, LF/A;

    .line 2
    .line 3
    move-object/from16 v0, p0

    .line 4
    .line 5
    iget-object v0, v0, LI/X;->a:LI/X$b;

    .line 6
    .line 7
    iget-object v2, v0, LI/Y;->c:LF/B;

    .line 8
    .line 9
    iget v3, v2, LF/k;->e:I

    .line 10
    .line 11
    add-int/lit8 v3, v3, 0x2

    .line 12
    .line 13
    invoke-direct {v1, v3}, LF/A;-><init>(I)V

    .line 14
    .line 15
    .line 16
    new-instance v3, LF/B;

    .line 17
    .line 18
    iget v4, v2, LF/k;->e:I

    .line 19
    .line 20
    invoke-direct {v3, v4}, LF/B;-><init>(I)V

    .line 21
    .line 22
    .line 23
    iget-object v4, v2, LF/k;->b:[I

    .line 24
    .line 25
    iget-object v5, v2, LF/k;->c:[Ljava/lang/Object;

    .line 26
    .line 27
    iget-object v6, v2, LF/k;->a:[J

    .line 28
    .line 29
    array-length v7, v6

    .line 30
    add-int/lit8 v7, v7, -0x2

    .line 31
    .line 32
    if-ltz v7, :cond_2

    .line 33
    .line 34
    const/4 v9, 0x0

    .line 35
    :goto_0
    aget-wide v10, v6, v9

    .line 36
    .line 37
    not-long v12, v10

    .line 38
    const/4 v14, 0x7

    .line 39
    shl-long/2addr v12, v14

    .line 40
    and-long/2addr v12, v10

    .line 41
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    and-long/2addr v12, v14

    .line 47
    cmp-long v12, v12, v14

    .line 48
    .line 49
    if-eqz v12, :cond_3

    .line 50
    .line 51
    sub-int v12, v9, v7

    .line 52
    .line 53
    not-int v12, v12

    .line 54
    ushr-int/lit8 v12, v12, 0x1f

    .line 55
    .line 56
    const/16 v13, 0x8

    .line 57
    .line 58
    rsub-int/lit8 v12, v12, 0x8

    .line 59
    .line 60
    const/4 v14, 0x0

    .line 61
    :goto_1
    if-ge v14, v12, :cond_1

    .line 62
    .line 63
    const-wide/16 v15, 0xff

    .line 64
    .line 65
    and-long/2addr v15, v10

    .line 66
    const-wide/16 v17, 0x80

    .line 67
    .line 68
    cmp-long v15, v15, v17

    .line 69
    .line 70
    if-gez v15, :cond_0

    .line 71
    .line 72
    shl-int/lit8 v15, v9, 0x3

    .line 73
    .line 74
    add-int/2addr v15, v14

    .line 75
    aget v8, v4, v15

    .line 76
    .line 77
    aget-object v15, v5, v15

    .line 78
    .line 79
    check-cast v15, LI/X$a;

    .line 80
    .line 81
    invoke-virtual {v1, v8}, LF/A;->e(I)V

    .line 82
    .line 83
    .line 84
    move/from16 v16, v13

    .line 85
    .line 86
    new-instance v13, LI/s1;

    .line 87
    .line 88
    move-object/from16 v17, v4

    .line 89
    .line 90
    invoke-interface/range {p1 .. p1}, LI/S0;->a()Loi/l;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    move-object/from16 v18, v5

    .line 95
    .line 96
    iget-object v5, v15, LAj/C;->a:Ljava/lang/Object;

    .line 97
    .line 98
    invoke-interface {v4, v5}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    check-cast v4, LI/s;

    .line 103
    .line 104
    iget-object v5, v15, LAj/C;->b:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast v5, LI/B;

    .line 107
    .line 108
    invoke-direct {v13, v4, v5}, LI/s1;-><init>(LI/s;LI/B;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v3, v8, v13}, LF/B;->i(ILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_0
    move-object/from16 v17, v4

    .line 116
    .line 117
    move-object/from16 v18, v5

    .line 118
    .line 119
    move/from16 v16, v13

    .line 120
    .line 121
    :goto_2
    shr-long v10, v10, v16

    .line 122
    .line 123
    add-int/lit8 v14, v14, 0x1

    .line 124
    .line 125
    move/from16 v13, v16

    .line 126
    .line 127
    move-object/from16 v4, v17

    .line 128
    .line 129
    move-object/from16 v5, v18

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_1
    move-object/from16 v17, v4

    .line 133
    .line 134
    move-object/from16 v18, v5

    .line 135
    .line 136
    move v4, v13

    .line 137
    if-ne v12, v4, :cond_2

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_2
    const/4 v4, 0x0

    .line 141
    goto :goto_4

    .line 142
    :cond_3
    move-object/from16 v17, v4

    .line 143
    .line 144
    move-object/from16 v18, v5

    .line 145
    .line 146
    :goto_3
    if-eq v9, v7, :cond_2

    .line 147
    .line 148
    add-int/lit8 v9, v9, 0x1

    .line 149
    .line 150
    move-object/from16 v4, v17

    .line 151
    .line 152
    move-object/from16 v5, v18

    .line 153
    .line 154
    goto :goto_0

    .line 155
    :goto_4
    invoke-virtual {v2, v4}, LF/k;->a(I)Z

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    if-nez v5, :cond_4

    .line 160
    .line 161
    invoke-virtual {v1}, LF/A;->d()V

    .line 162
    .line 163
    .line 164
    :cond_4
    iget v4, v0, LI/Y;->a:I

    .line 165
    .line 166
    invoke-virtual {v2, v4}, LF/k;->a(I)Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-nez v2, :cond_5

    .line 171
    .line 172
    iget v2, v0, LI/Y;->a:I

    .line 173
    .line 174
    invoke-virtual {v1, v2}, LF/A;->e(I)V

    .line 175
    .line 176
    .line 177
    :cond_5
    iget v2, v1, LF/i;->b:I

    .line 178
    .line 179
    if-nez v2, :cond_6

    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_6
    iget-object v4, v1, LF/i;->a:[I

    .line 183
    .line 184
    const-string v5, "<this>"

    .line 185
    .line 186
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    const/4 v5, 0x0

    .line 190
    invoke-static {v4, v5, v2}, Ljava/util/Arrays;->sort([III)V

    .line 191
    .line 192
    .line 193
    :goto_5
    new-instance v2, LI/t1;

    .line 194
    .line 195
    move-object v4, v2

    .line 196
    move-object v2, v3

    .line 197
    iget v3, v0, LI/Y;->a:I

    .line 198
    .line 199
    iget v0, v0, LI/Y;->b:I

    .line 200
    .line 201
    sget-object v5, LI/D;->d:LI/C;

    .line 202
    .line 203
    move-object/from16 v19, v4

    .line 204
    .line 205
    move v4, v0

    .line 206
    move-object/from16 v0, v19

    .line 207
    .line 208
    invoke-direct/range {v0 .. v5}, LI/t1;-><init>(LF/A;LF/B;IILI/C;)V

    .line 209
    .line 210
    .line 211
    return-object v0
.end method
