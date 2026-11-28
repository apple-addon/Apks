.class public final synthetic Lp9/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/util/List;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp9/g;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lp9/g;->b:Ljava/util/List;

    .line 7
    .line 8
    iput p3, p0, Lp9/g;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lp9/g;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    iget-object v1, p0, Lp9/g;->b:Ljava/util/List;

    .line 4
    .line 5
    iget v2, p0, Lp9/g;->c:I

    .line 6
    .line 7
    iget-object v3, p0, Lp9/g;->d:Ljava/lang/String;

    .line 8
    .line 9
    check-cast p1, Lo5/a;

    .line 10
    .line 11
    const-string v4, "_connection"

    .line 12
    .line 13
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lp9/g;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    :try_start_0
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 v1, 0x1

    .line 27
    move v4, v1

    .line 28
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v5

    .line 32
    if-eqz v5, :cond_0

    .line 33
    .line 34
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    check-cast v5, Ljava/lang/String;

    .line 39
    .line 40
    invoke-interface {p0, v4, v5}, Lo5/c;->J(ILjava/lang/String;)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v4, v4, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto/16 :goto_6

    .line 48
    .line 49
    :cond_0
    add-int/2addr v2, v1

    .line 50
    invoke-interface {p0, v2, v3}, Lo5/c;->J(ILjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string p1, "id"

    .line 54
    .line 55
    invoke-static {p0, p1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    const-string v1, "type"

    .line 60
    .line 61
    invoke-static {p0, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    const-string v2, "urlParamsHash"

    .line 66
    .line 67
    invoke-static {p0, v2}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    const-string v3, "expiration"

    .line 72
    .line 73
    invoke-static {p0, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    const-string v4, "data"

    .line 78
    .line 79
    invoke-static {p0, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    const-string v5, "dataSize"

    .line 84
    .line 85
    invoke-static {p0, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    const-string v6, "customPath"

    .line 90
    .line 91
    invoke-static {p0, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    new-instance v7, Ljava/util/ArrayList;

    .line 96
    .line 97
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 98
    .line 99
    .line 100
    :goto_1
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    if-eqz v8, :cond_5

    .line 105
    .line 106
    new-instance v8, Lp9/a;

    .line 107
    .line 108
    invoke-direct {v8}, Lp9/a;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-interface {p0, p1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v9

    .line 115
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iput-object v9, v8, Lp9/a;->a:Ljava/lang/String;

    .line 119
    .line 120
    invoke-interface {p0, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v9

    .line 124
    invoke-static {v9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iput-object v9, v8, Lp9/a;->b:Ljava/lang/String;

    .line 128
    .line 129
    invoke-interface {p0, v2}, Lo5/c;->n0(I)J

    .line 130
    .line 131
    .line 132
    move-result-wide v9

    .line 133
    long-to-int v9, v9

    .line 134
    iput v9, v8, Lp9/a;->c:I

    .line 135
    .line 136
    invoke-interface {p0, v3}, Lo5/c;->N(I)Z

    .line 137
    .line 138
    .line 139
    move-result v9

    .line 140
    const/4 v10, 0x0

    .line 141
    if-eqz v9, :cond_1

    .line 142
    .line 143
    iput-object v10, v8, Lp9/a;->d:Ljava/lang/Long;

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_1
    invoke-interface {p0, v3}, Lo5/c;->n0(I)J

    .line 147
    .line 148
    .line 149
    move-result-wide v11

    .line 150
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 151
    .line 152
    .line 153
    move-result-object v9

    .line 154
    iput-object v9, v8, Lp9/a;->d:Ljava/lang/Long;

    .line 155
    .line 156
    :goto_2
    invoke-interface {p0, v4}, Lo5/c;->N(I)Z

    .line 157
    .line 158
    .line 159
    move-result v9

    .line 160
    if-eqz v9, :cond_2

    .line 161
    .line 162
    iput-object v10, v8, Lp9/a;->e:Ljava/lang/String;

    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_2
    invoke-interface {p0, v4}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v9

    .line 169
    iput-object v9, v8, Lp9/a;->e:Ljava/lang/String;

    .line 170
    .line 171
    :goto_3
    invoke-interface {p0, v5}, Lo5/c;->N(I)Z

    .line 172
    .line 173
    .line 174
    move-result v9

    .line 175
    if-eqz v9, :cond_3

    .line 176
    .line 177
    iput-object v10, v8, Lp9/a;->f:Ljava/lang/Integer;

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :cond_3
    invoke-interface {p0, v5}, Lo5/c;->n0(I)J

    .line 181
    .line 182
    .line 183
    move-result-wide v11

    .line 184
    long-to-int v9, v11

    .line 185
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    iput-object v9, v8, Lp9/a;->f:Ljava/lang/Integer;

    .line 190
    .line 191
    :goto_4
    invoke-interface {p0, v6}, Lo5/c;->N(I)Z

    .line 192
    .line 193
    .line 194
    move-result v9

    .line 195
    if-eqz v9, :cond_4

    .line 196
    .line 197
    iput-object v10, v8, Lp9/a;->g:Ljava/lang/String;

    .line 198
    .line 199
    goto :goto_5

    .line 200
    :cond_4
    invoke-interface {p0, v6}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    iput-object v9, v8, Lp9/a;->g:Ljava/lang/String;

    .line 205
    .line 206
    :goto_5
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 207
    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_5
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 211
    .line 212
    .line 213
    return-object v7

    .line 214
    :goto_6
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 215
    .line 216
    .line 217
    throw p1
.end method
