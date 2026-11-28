.class public final LYi/m$b;
.super Lej/h$c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LYi/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lej/h$c<",
        "LYi/m;",
        "LYi/m$b;",
        ">;"
    }
.end annotation


# instance fields
.field public H:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public L:LYi/t;

.field public M:I

.field public Q:I

.field public T:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:LYi/p;

.field public j:I

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LYi/r;",
            ">;"
        }
    .end annotation
.end field

.field public l:LYi/p;

.field public x:I

.field public y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LYi/p;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lej/h$c;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x206

    .line 5
    .line 6
    iput v0, p0, LYi/m$b;->e:I

    .line 7
    .line 8
    const/16 v0, 0x806

    .line 9
    .line 10
    iput v0, p0, LYi/m$b;->f:I

    .line 11
    .line 12
    sget-object v0, LYi/p;->V:LYi/p;

    .line 13
    .line 14
    iput-object v0, p0, LYi/m$b;->h:LYi/p;

    .line 15
    .line 16
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 17
    .line 18
    iput-object v1, p0, LYi/m$b;->k:Ljava/util/List;

    .line 19
    .line 20
    iput-object v0, p0, LYi/m$b;->l:LYi/p;

    .line 21
    .line 22
    iput-object v1, p0, LYi/m$b;->y:Ljava/util/List;

    .line 23
    .line 24
    iput-object v1, p0, LYi/m$b;->H:Ljava/util/List;

    .line 25
    .line 26
    sget-object v0, LYi/t;->x:LYi/t;

    .line 27
    .line 28
    iput-object v0, p0, LYi/m$b;->L:LYi/t;

    .line 29
    .line 30
    iput-object v1, p0, LYi/m$b;->T:Ljava/util/List;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final bridge synthetic b(Lej/d;Lej/f;)Lej/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LYi/m$b;->i(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final build()Lej/p;
    .locals 1

    .line 1
    invoke-virtual {p0}, LYi/m$b;->g()LYi/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LYi/m;->isInitialized()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Lej/v;

    .line 13
    .line 14
    invoke-direct {p0}, Lej/v;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public final c()Lej/h$b;
    .locals 1

    .line 1
    new-instance v0, LYi/m$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/m$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LYi/m$b;->g()LYi/m;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, LYi/m$b;->h(LYi/m;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    new-instance v0, LYi/m$b;

    .line 2
    .line 3
    invoke-direct {v0}, LYi/m$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LYi/m$b;->g()LYi/m;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, LYi/m$b;->h(LYi/m;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final bridge synthetic d0(Lej/d;Lej/f;)Lej/p$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LYi/m$b;->i(Lej/d;Lej/f;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final bridge synthetic e(Lej/h;)Lej/h$b;
    .locals 0

    .line 1
    check-cast p1, LYi/m;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LYi/m$b;->h(LYi/m;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final g()LYi/m;
    .locals 5

    .line 1
    new-instance v0, LYi/m;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LYi/m;-><init>(LYi/m$b;)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, LYi/m$b;->d:I

    .line 7
    .line 8
    and-int/lit8 v2, v1, 0x1

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    if-ne v2, v3, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v3, 0x0

    .line 15
    :goto_0
    iget v2, p0, LYi/m$b;->e:I

    .line 16
    .line 17
    iput v2, v0, LYi/m;->d:I

    .line 18
    .line 19
    and-int/lit8 v2, v1, 0x2

    .line 20
    .line 21
    const/4 v4, 0x2

    .line 22
    if-ne v2, v4, :cond_1

    .line 23
    .line 24
    or-int/lit8 v3, v3, 0x2

    .line 25
    .line 26
    :cond_1
    iget v2, p0, LYi/m$b;->f:I

    .line 27
    .line 28
    iput v2, v0, LYi/m;->e:I

    .line 29
    .line 30
    and-int/lit8 v2, v1, 0x4

    .line 31
    .line 32
    const/4 v4, 0x4

    .line 33
    if-ne v2, v4, :cond_2

    .line 34
    .line 35
    or-int/lit8 v3, v3, 0x4

    .line 36
    .line 37
    :cond_2
    iget v2, p0, LYi/m$b;->g:I

    .line 38
    .line 39
    iput v2, v0, LYi/m;->f:I

    .line 40
    .line 41
    and-int/lit8 v2, v1, 0x8

    .line 42
    .line 43
    const/16 v4, 0x8

    .line 44
    .line 45
    if-ne v2, v4, :cond_3

    .line 46
    .line 47
    or-int/lit8 v3, v3, 0x8

    .line 48
    .line 49
    :cond_3
    iget-object v2, p0, LYi/m$b;->h:LYi/p;

    .line 50
    .line 51
    iput-object v2, v0, LYi/m;->g:LYi/p;

    .line 52
    .line 53
    and-int/lit8 v2, v1, 0x10

    .line 54
    .line 55
    const/16 v4, 0x10

    .line 56
    .line 57
    if-ne v2, v4, :cond_4

    .line 58
    .line 59
    or-int/lit8 v3, v3, 0x10

    .line 60
    .line 61
    :cond_4
    iget v2, p0, LYi/m$b;->j:I

    .line 62
    .line 63
    iput v2, v0, LYi/m;->h:I

    .line 64
    .line 65
    and-int/lit8 v2, v1, 0x20

    .line 66
    .line 67
    const/16 v4, 0x20

    .line 68
    .line 69
    if-ne v2, v4, :cond_5

    .line 70
    .line 71
    iget-object v2, p0, LYi/m$b;->k:Ljava/util/List;

    .line 72
    .line 73
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    iput-object v2, p0, LYi/m$b;->k:Ljava/util/List;

    .line 78
    .line 79
    iget v2, p0, LYi/m$b;->d:I

    .line 80
    .line 81
    and-int/lit8 v2, v2, -0x21

    .line 82
    .line 83
    iput v2, p0, LYi/m$b;->d:I

    .line 84
    .line 85
    :cond_5
    iget-object v2, p0, LYi/m$b;->k:Ljava/util/List;

    .line 86
    .line 87
    iput-object v2, v0, LYi/m;->j:Ljava/util/List;

    .line 88
    .line 89
    and-int/lit8 v2, v1, 0x40

    .line 90
    .line 91
    const/16 v4, 0x40

    .line 92
    .line 93
    if-ne v2, v4, :cond_6

    .line 94
    .line 95
    or-int/lit8 v3, v3, 0x20

    .line 96
    .line 97
    :cond_6
    iget-object v2, p0, LYi/m$b;->l:LYi/p;

    .line 98
    .line 99
    iput-object v2, v0, LYi/m;->k:LYi/p;

    .line 100
    .line 101
    and-int/lit16 v2, v1, 0x80

    .line 102
    .line 103
    const/16 v4, 0x80

    .line 104
    .line 105
    if-ne v2, v4, :cond_7

    .line 106
    .line 107
    or-int/lit8 v3, v3, 0x40

    .line 108
    .line 109
    :cond_7
    iget v2, p0, LYi/m$b;->x:I

    .line 110
    .line 111
    iput v2, v0, LYi/m;->l:I

    .line 112
    .line 113
    iget v2, p0, LYi/m$b;->d:I

    .line 114
    .line 115
    const/16 v4, 0x100

    .line 116
    .line 117
    and-int/2addr v2, v4

    .line 118
    if-ne v2, v4, :cond_8

    .line 119
    .line 120
    iget-object v2, p0, LYi/m$b;->y:Ljava/util/List;

    .line 121
    .line 122
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    iput-object v2, p0, LYi/m$b;->y:Ljava/util/List;

    .line 127
    .line 128
    iget v2, p0, LYi/m$b;->d:I

    .line 129
    .line 130
    and-int/lit16 v2, v2, -0x101

    .line 131
    .line 132
    iput v2, p0, LYi/m$b;->d:I

    .line 133
    .line 134
    :cond_8
    iget-object v2, p0, LYi/m$b;->y:Ljava/util/List;

    .line 135
    .line 136
    iput-object v2, v0, LYi/m;->x:Ljava/util/List;

    .line 137
    .line 138
    iget v2, p0, LYi/m$b;->d:I

    .line 139
    .line 140
    const/16 v4, 0x200

    .line 141
    .line 142
    and-int/2addr v2, v4

    .line 143
    if-ne v2, v4, :cond_9

    .line 144
    .line 145
    iget-object v2, p0, LYi/m$b;->H:Ljava/util/List;

    .line 146
    .line 147
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    iput-object v2, p0, LYi/m$b;->H:Ljava/util/List;

    .line 152
    .line 153
    iget v2, p0, LYi/m$b;->d:I

    .line 154
    .line 155
    and-int/lit16 v2, v2, -0x201

    .line 156
    .line 157
    iput v2, p0, LYi/m$b;->d:I

    .line 158
    .line 159
    :cond_9
    iget-object v2, p0, LYi/m$b;->H:Ljava/util/List;

    .line 160
    .line 161
    iput-object v2, v0, LYi/m;->y:Ljava/util/List;

    .line 162
    .line 163
    and-int/lit16 v2, v1, 0x400

    .line 164
    .line 165
    const/16 v4, 0x400

    .line 166
    .line 167
    if-ne v2, v4, :cond_a

    .line 168
    .line 169
    or-int/lit16 v3, v3, 0x80

    .line 170
    .line 171
    :cond_a
    iget-object v2, p0, LYi/m$b;->L:LYi/t;

    .line 172
    .line 173
    iput-object v2, v0, LYi/m;->L:LYi/t;

    .line 174
    .line 175
    and-int/lit16 v2, v1, 0x800

    .line 176
    .line 177
    const/16 v4, 0x800

    .line 178
    .line 179
    if-ne v2, v4, :cond_b

    .line 180
    .line 181
    or-int/lit16 v3, v3, 0x100

    .line 182
    .line 183
    :cond_b
    iget v2, p0, LYi/m$b;->M:I

    .line 184
    .line 185
    iput v2, v0, LYi/m;->M:I

    .line 186
    .line 187
    const/16 v2, 0x1000

    .line 188
    .line 189
    and-int/2addr v1, v2

    .line 190
    if-ne v1, v2, :cond_c

    .line 191
    .line 192
    or-int/lit16 v3, v3, 0x200

    .line 193
    .line 194
    :cond_c
    iget v1, p0, LYi/m$b;->Q:I

    .line 195
    .line 196
    iput v1, v0, LYi/m;->Q:I

    .line 197
    .line 198
    iget v1, p0, LYi/m$b;->d:I

    .line 199
    .line 200
    const/16 v2, 0x2000

    .line 201
    .line 202
    and-int/2addr v1, v2

    .line 203
    if-ne v1, v2, :cond_d

    .line 204
    .line 205
    iget-object v1, p0, LYi/m$b;->T:Ljava/util/List;

    .line 206
    .line 207
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    iput-object v1, p0, LYi/m$b;->T:Ljava/util/List;

    .line 212
    .line 213
    iget v1, p0, LYi/m$b;->d:I

    .line 214
    .line 215
    and-int/lit16 v1, v1, -0x2001

    .line 216
    .line 217
    iput v1, p0, LYi/m$b;->d:I

    .line 218
    .line 219
    :cond_d
    iget-object p0, p0, LYi/m$b;->T:Ljava/util/List;

    .line 220
    .line 221
    iput-object p0, v0, LYi/m;->T:Ljava/util/List;

    .line 222
    .line 223
    iput v3, v0, LYi/m;->c:I

    .line 224
    .line 225
    return-object v0
.end method

.method public final h(LYi/m;)V
    .locals 6

    .line 1
    sget-object v0, LYi/m;->W:LYi/m;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p1, LYi/m;->c:I

    .line 7
    .line 8
    and-int/lit8 v1, v0, 0x1

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    if-ne v1, v2, :cond_1

    .line 12
    .line 13
    iget v1, p1, LYi/m;->d:I

    .line 14
    .line 15
    iget v3, p0, LYi/m$b;->d:I

    .line 16
    .line 17
    or-int/2addr v2, v3

    .line 18
    iput v2, p0, LYi/m$b;->d:I

    .line 19
    .line 20
    iput v1, p0, LYi/m$b;->e:I

    .line 21
    .line 22
    :cond_1
    and-int/lit8 v1, v0, 0x2

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    if-ne v1, v2, :cond_2

    .line 26
    .line 27
    iget v1, p1, LYi/m;->e:I

    .line 28
    .line 29
    iget v3, p0, LYi/m$b;->d:I

    .line 30
    .line 31
    or-int/2addr v2, v3

    .line 32
    iput v2, p0, LYi/m$b;->d:I

    .line 33
    .line 34
    iput v1, p0, LYi/m$b;->f:I

    .line 35
    .line 36
    :cond_2
    and-int/lit8 v1, v0, 0x4

    .line 37
    .line 38
    const/4 v2, 0x4

    .line 39
    if-ne v1, v2, :cond_3

    .line 40
    .line 41
    iget v1, p1, LYi/m;->f:I

    .line 42
    .line 43
    iget v3, p0, LYi/m$b;->d:I

    .line 44
    .line 45
    or-int/2addr v2, v3

    .line 46
    iput v2, p0, LYi/m$b;->d:I

    .line 47
    .line 48
    iput v1, p0, LYi/m$b;->g:I

    .line 49
    .line 50
    :cond_3
    const/16 v1, 0x8

    .line 51
    .line 52
    and-int/2addr v0, v1

    .line 53
    if-ne v0, v1, :cond_5

    .line 54
    .line 55
    iget-object v0, p1, LYi/m;->g:LYi/p;

    .line 56
    .line 57
    iget v2, p0, LYi/m$b;->d:I

    .line 58
    .line 59
    and-int/2addr v2, v1

    .line 60
    if-ne v2, v1, :cond_4

    .line 61
    .line 62
    iget-object v2, p0, LYi/m$b;->h:LYi/p;

    .line 63
    .line 64
    sget-object v3, LYi/p;->V:LYi/p;

    .line 65
    .line 66
    if-eq v2, v3, :cond_4

    .line 67
    .line 68
    invoke-static {v2}, LYi/p;->l(LYi/p;)LYi/p$c;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v2, v0}, LYi/p$c;->h(LYi/p;)LYi/p$c;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2}, LYi/p$c;->g()LYi/p;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, LYi/m$b;->h:LYi/p;

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_4
    iput-object v0, p0, LYi/m$b;->h:LYi/p;

    .line 83
    .line 84
    :goto_0
    iget v0, p0, LYi/m$b;->d:I

    .line 85
    .line 86
    or-int/2addr v0, v1

    .line 87
    iput v0, p0, LYi/m$b;->d:I

    .line 88
    .line 89
    :cond_5
    iget v0, p1, LYi/m;->c:I

    .line 90
    .line 91
    const/16 v1, 0x10

    .line 92
    .line 93
    and-int/2addr v0, v1

    .line 94
    if-ne v0, v1, :cond_6

    .line 95
    .line 96
    iget v0, p1, LYi/m;->h:I

    .line 97
    .line 98
    iget v2, p0, LYi/m$b;->d:I

    .line 99
    .line 100
    or-int/2addr v1, v2

    .line 101
    iput v1, p0, LYi/m$b;->d:I

    .line 102
    .line 103
    iput v0, p0, LYi/m$b;->j:I

    .line 104
    .line 105
    :cond_6
    iget-object v0, p1, LYi/m;->j:Ljava/util/List;

    .line 106
    .line 107
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    const/16 v1, 0x20

    .line 112
    .line 113
    if-nez v0, :cond_9

    .line 114
    .line 115
    iget-object v0, p0, LYi/m$b;->k:Ljava/util/List;

    .line 116
    .line 117
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_7

    .line 122
    .line 123
    iget-object v0, p1, LYi/m;->j:Ljava/util/List;

    .line 124
    .line 125
    iput-object v0, p0, LYi/m$b;->k:Ljava/util/List;

    .line 126
    .line 127
    iget v0, p0, LYi/m$b;->d:I

    .line 128
    .line 129
    and-int/lit8 v0, v0, -0x21

    .line 130
    .line 131
    iput v0, p0, LYi/m$b;->d:I

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_7
    iget v0, p0, LYi/m$b;->d:I

    .line 135
    .line 136
    and-int/2addr v0, v1

    .line 137
    if-eq v0, v1, :cond_8

    .line 138
    .line 139
    new-instance v0, Ljava/util/ArrayList;

    .line 140
    .line 141
    iget-object v2, p0, LYi/m$b;->k:Ljava/util/List;

    .line 142
    .line 143
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 144
    .line 145
    .line 146
    iput-object v0, p0, LYi/m$b;->k:Ljava/util/List;

    .line 147
    .line 148
    iget v0, p0, LYi/m$b;->d:I

    .line 149
    .line 150
    or-int/2addr v0, v1

    .line 151
    iput v0, p0, LYi/m$b;->d:I

    .line 152
    .line 153
    :cond_8
    iget-object v0, p0, LYi/m$b;->k:Ljava/util/List;

    .line 154
    .line 155
    iget-object v2, p1, LYi/m;->j:Ljava/util/List;

    .line 156
    .line 157
    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 158
    .line 159
    .line 160
    :cond_9
    :goto_1
    iget v0, p1, LYi/m;->c:I

    .line 161
    .line 162
    and-int/2addr v0, v1

    .line 163
    const/16 v2, 0x40

    .line 164
    .line 165
    if-ne v0, v1, :cond_b

    .line 166
    .line 167
    iget-object v0, p1, LYi/m;->k:LYi/p;

    .line 168
    .line 169
    iget v1, p0, LYi/m$b;->d:I

    .line 170
    .line 171
    and-int/2addr v1, v2

    .line 172
    if-ne v1, v2, :cond_a

    .line 173
    .line 174
    iget-object v1, p0, LYi/m$b;->l:LYi/p;

    .line 175
    .line 176
    sget-object v3, LYi/p;->V:LYi/p;

    .line 177
    .line 178
    if-eq v1, v3, :cond_a

    .line 179
    .line 180
    invoke-static {v1}, LYi/p;->l(LYi/p;)LYi/p$c;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {v1, v0}, LYi/p$c;->h(LYi/p;)LYi/p$c;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v1}, LYi/p$c;->g()LYi/p;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    iput-object v0, p0, LYi/m$b;->l:LYi/p;

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_a
    iput-object v0, p0, LYi/m$b;->l:LYi/p;

    .line 195
    .line 196
    :goto_2
    iget v0, p0, LYi/m$b;->d:I

    .line 197
    .line 198
    or-int/2addr v0, v2

    .line 199
    iput v0, p0, LYi/m$b;->d:I

    .line 200
    .line 201
    :cond_b
    iget v0, p1, LYi/m;->c:I

    .line 202
    .line 203
    and-int/2addr v0, v2

    .line 204
    const/16 v1, 0x80

    .line 205
    .line 206
    if-ne v0, v2, :cond_c

    .line 207
    .line 208
    iget v0, p1, LYi/m;->l:I

    .line 209
    .line 210
    iget v2, p0, LYi/m$b;->d:I

    .line 211
    .line 212
    or-int/2addr v2, v1

    .line 213
    iput v2, p0, LYi/m$b;->d:I

    .line 214
    .line 215
    iput v0, p0, LYi/m$b;->x:I

    .line 216
    .line 217
    :cond_c
    iget-object v0, p1, LYi/m;->x:Ljava/util/List;

    .line 218
    .line 219
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    const/16 v2, 0x100

    .line 224
    .line 225
    if-nez v0, :cond_f

    .line 226
    .line 227
    iget-object v0, p0, LYi/m$b;->y:Ljava/util/List;

    .line 228
    .line 229
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-eqz v0, :cond_d

    .line 234
    .line 235
    iget-object v0, p1, LYi/m;->x:Ljava/util/List;

    .line 236
    .line 237
    iput-object v0, p0, LYi/m$b;->y:Ljava/util/List;

    .line 238
    .line 239
    iget v0, p0, LYi/m$b;->d:I

    .line 240
    .line 241
    and-int/lit16 v0, v0, -0x101

    .line 242
    .line 243
    iput v0, p0, LYi/m$b;->d:I

    .line 244
    .line 245
    goto :goto_3

    .line 246
    :cond_d
    iget v0, p0, LYi/m$b;->d:I

    .line 247
    .line 248
    and-int/2addr v0, v2

    .line 249
    if-eq v0, v2, :cond_e

    .line 250
    .line 251
    new-instance v0, Ljava/util/ArrayList;

    .line 252
    .line 253
    iget-object v3, p0, LYi/m$b;->y:Ljava/util/List;

    .line 254
    .line 255
    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 256
    .line 257
    .line 258
    iput-object v0, p0, LYi/m$b;->y:Ljava/util/List;

    .line 259
    .line 260
    iget v0, p0, LYi/m$b;->d:I

    .line 261
    .line 262
    or-int/2addr v0, v2

    .line 263
    iput v0, p0, LYi/m$b;->d:I

    .line 264
    .line 265
    :cond_e
    iget-object v0, p0, LYi/m$b;->y:Ljava/util/List;

    .line 266
    .line 267
    iget-object v3, p1, LYi/m;->x:Ljava/util/List;

    .line 268
    .line 269
    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 270
    .line 271
    .line 272
    :cond_f
    :goto_3
    iget-object v0, p1, LYi/m;->y:Ljava/util/List;

    .line 273
    .line 274
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 275
    .line 276
    .line 277
    move-result v0

    .line 278
    const/16 v3, 0x200

    .line 279
    .line 280
    if-nez v0, :cond_12

    .line 281
    .line 282
    iget-object v0, p0, LYi/m$b;->H:Ljava/util/List;

    .line 283
    .line 284
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 285
    .line 286
    .line 287
    move-result v0

    .line 288
    if-eqz v0, :cond_10

    .line 289
    .line 290
    iget-object v0, p1, LYi/m;->y:Ljava/util/List;

    .line 291
    .line 292
    iput-object v0, p0, LYi/m$b;->H:Ljava/util/List;

    .line 293
    .line 294
    iget v0, p0, LYi/m$b;->d:I

    .line 295
    .line 296
    and-int/lit16 v0, v0, -0x201

    .line 297
    .line 298
    iput v0, p0, LYi/m$b;->d:I

    .line 299
    .line 300
    goto :goto_4

    .line 301
    :cond_10
    iget v0, p0, LYi/m$b;->d:I

    .line 302
    .line 303
    and-int/2addr v0, v3

    .line 304
    if-eq v0, v3, :cond_11

    .line 305
    .line 306
    new-instance v0, Ljava/util/ArrayList;

    .line 307
    .line 308
    iget-object v4, p0, LYi/m$b;->H:Ljava/util/List;

    .line 309
    .line 310
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 311
    .line 312
    .line 313
    iput-object v0, p0, LYi/m$b;->H:Ljava/util/List;

    .line 314
    .line 315
    iget v0, p0, LYi/m$b;->d:I

    .line 316
    .line 317
    or-int/2addr v0, v3

    .line 318
    iput v0, p0, LYi/m$b;->d:I

    .line 319
    .line 320
    :cond_11
    iget-object v0, p0, LYi/m$b;->H:Ljava/util/List;

    .line 321
    .line 322
    iget-object v4, p1, LYi/m;->y:Ljava/util/List;

    .line 323
    .line 324
    invoke-interface {v0, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 325
    .line 326
    .line 327
    :cond_12
    :goto_4
    iget v0, p1, LYi/m;->c:I

    .line 328
    .line 329
    and-int/2addr v0, v1

    .line 330
    if-ne v0, v1, :cond_14

    .line 331
    .line 332
    iget-object v0, p1, LYi/m;->L:LYi/t;

    .line 333
    .line 334
    iget v1, p0, LYi/m$b;->d:I

    .line 335
    .line 336
    const/16 v4, 0x400

    .line 337
    .line 338
    and-int/2addr v1, v4

    .line 339
    if-ne v1, v4, :cond_13

    .line 340
    .line 341
    iget-object v1, p0, LYi/m$b;->L:LYi/t;

    .line 342
    .line 343
    sget-object v5, LYi/t;->x:LYi/t;

    .line 344
    .line 345
    if-eq v1, v5, :cond_13

    .line 346
    .line 347
    new-instance v5, LYi/t$b;

    .line 348
    .line 349
    invoke-direct {v5}, LYi/t$b;-><init>()V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v5, v1}, LYi/t$b;->h(LYi/t;)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v5, v0}, LYi/t$b;->h(LYi/t;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v5}, LYi/t$b;->g()LYi/t;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    iput-object v0, p0, LYi/m$b;->L:LYi/t;

    .line 363
    .line 364
    goto :goto_5

    .line 365
    :cond_13
    iput-object v0, p0, LYi/m$b;->L:LYi/t;

    .line 366
    .line 367
    :goto_5
    iget v0, p0, LYi/m$b;->d:I

    .line 368
    .line 369
    or-int/2addr v0, v4

    .line 370
    iput v0, p0, LYi/m$b;->d:I

    .line 371
    .line 372
    :cond_14
    iget v0, p1, LYi/m;->c:I

    .line 373
    .line 374
    and-int/lit16 v1, v0, 0x100

    .line 375
    .line 376
    if-ne v1, v2, :cond_15

    .line 377
    .line 378
    iget v1, p1, LYi/m;->M:I

    .line 379
    .line 380
    iget v2, p0, LYi/m$b;->d:I

    .line 381
    .line 382
    or-int/lit16 v2, v2, 0x800

    .line 383
    .line 384
    iput v2, p0, LYi/m$b;->d:I

    .line 385
    .line 386
    iput v1, p0, LYi/m$b;->M:I

    .line 387
    .line 388
    :cond_15
    and-int/2addr v0, v3

    .line 389
    if-ne v0, v3, :cond_16

    .line 390
    .line 391
    iget v0, p1, LYi/m;->Q:I

    .line 392
    .line 393
    iget v1, p0, LYi/m$b;->d:I

    .line 394
    .line 395
    or-int/lit16 v1, v1, 0x1000

    .line 396
    .line 397
    iput v1, p0, LYi/m$b;->d:I

    .line 398
    .line 399
    iput v0, p0, LYi/m$b;->Q:I

    .line 400
    .line 401
    :cond_16
    iget-object v0, p1, LYi/m;->T:Ljava/util/List;

    .line 402
    .line 403
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 404
    .line 405
    .line 406
    move-result v0

    .line 407
    if-nez v0, :cond_19

    .line 408
    .line 409
    iget-object v0, p0, LYi/m$b;->T:Ljava/util/List;

    .line 410
    .line 411
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 412
    .line 413
    .line 414
    move-result v0

    .line 415
    if-eqz v0, :cond_17

    .line 416
    .line 417
    iget-object v0, p1, LYi/m;->T:Ljava/util/List;

    .line 418
    .line 419
    iput-object v0, p0, LYi/m$b;->T:Ljava/util/List;

    .line 420
    .line 421
    iget v0, p0, LYi/m$b;->d:I

    .line 422
    .line 423
    and-int/lit16 v0, v0, -0x2001

    .line 424
    .line 425
    iput v0, p0, LYi/m$b;->d:I

    .line 426
    .line 427
    goto :goto_6

    .line 428
    :cond_17
    iget v0, p0, LYi/m$b;->d:I

    .line 429
    .line 430
    const/16 v1, 0x2000

    .line 431
    .line 432
    and-int/2addr v0, v1

    .line 433
    if-eq v0, v1, :cond_18

    .line 434
    .line 435
    new-instance v0, Ljava/util/ArrayList;

    .line 436
    .line 437
    iget-object v2, p0, LYi/m$b;->T:Ljava/util/List;

    .line 438
    .line 439
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 440
    .line 441
    .line 442
    iput-object v0, p0, LYi/m$b;->T:Ljava/util/List;

    .line 443
    .line 444
    iget v0, p0, LYi/m$b;->d:I

    .line 445
    .line 446
    or-int/2addr v0, v1

    .line 447
    iput v0, p0, LYi/m$b;->d:I

    .line 448
    .line 449
    :cond_18
    iget-object v0, p0, LYi/m$b;->T:Ljava/util/List;

    .line 450
    .line 451
    iget-object v1, p1, LYi/m;->T:Ljava/util/List;

    .line 452
    .line 453
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 454
    .line 455
    .line 456
    :cond_19
    :goto_6
    invoke-virtual {p0, p1}, Lej/h$c;->f(Lej/h$d;)V

    .line 457
    .line 458
    .line 459
    iget-object v0, p0, Lej/h$b;->a:Lej/c;

    .line 460
    .line 461
    iget-object p1, p1, LYi/m;->b:Lej/c;

    .line 462
    .line 463
    invoke-virtual {v0, p1}, Lej/c;->e(Lej/c;)Lej/c;

    .line 464
    .line 465
    .line 466
    move-result-object p1

    .line 467
    iput-object p1, p0, Lej/h$b;->a:Lej/c;

    .line 468
    .line 469
    return-void
.end method

.method public final i(Lej/d;Lej/f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sget-object v1, LYi/m;->X:LYi/m$a;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v1, LYi/m;

    .line 8
    .line 9
    invoke-direct {v1, p1, p2}, LYi/m;-><init>(Lej/d;Lej/f;)V
    :try_end_0
    .catch Lej/j; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v1}, LYi/m$b;->h(LYi/m;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception p1

    .line 19
    :try_start_1
    iget-object p2, p1, Lej/j;->a:Lej/p;

    .line 20
    .line 21
    check-cast p2, LYi/m;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 24
    :catchall_1
    move-exception p1

    .line 25
    move-object v0, p2

    .line 26
    :goto_0
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0, v0}, LYi/m$b;->h(LYi/m;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    throw p1
.end method
