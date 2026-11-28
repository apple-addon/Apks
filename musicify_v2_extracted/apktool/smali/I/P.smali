.class public final synthetic LI/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:LI/O;

.field public final synthetic c:Lkotlin/jvm/internal/C;

.field public final synthetic d:LNj/G;


# direct methods
.method public synthetic constructor <init>(Lz0/t0;LI/O;Lkotlin/jvm/internal/C;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/P;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, LI/P;->b:LI/O;

    .line 7
    .line 8
    iput-object p3, p0, LI/P;->c:Lkotlin/jvm/internal/C;

    .line 9
    .line 10
    iput-object p4, p0, LI/P;->d:LNj/G;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p1, p0, LI/P;->a:Lz0/t0;

    .line 8
    .line 9
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lz0/D1;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-wide v2, v0

    .line 29
    :goto_0
    iget-object p1, p0, LI/P;->b:LI/O;

    .line 30
    .line 31
    iget-wide v4, p1, LI/O;->c:J

    .line 32
    .line 33
    const-wide/high16 v6, -0x8000000000000000L

    .line 34
    .line 35
    cmp-long v4, v4, v6

    .line 36
    .line 37
    iget-object v5, p1, LI/O;->a:LB0/c;

    .line 38
    .line 39
    const/4 v6, 0x1

    .line 40
    iget-object v7, p0, LI/P;->c:Lkotlin/jvm/internal/C;

    .line 41
    .line 42
    iget-object p0, p0, LI/P;->d:LNj/G;

    .line 43
    .line 44
    const/4 v8, 0x0

    .line 45
    if-eqz v4, :cond_1

    .line 46
    .line 47
    iget v4, v7, Lkotlin/jvm/internal/C;->a:F

    .line 48
    .line 49
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    invoke-static {v9}, LI/v0;->h(Lei/e;)F

    .line 54
    .line 55
    .line 56
    move-result v9

    .line 57
    cmpg-float v4, v4, v9

    .line 58
    .line 59
    if-nez v4, :cond_1

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_1
    iput-wide v0, p1, LI/O;->c:J

    .line 63
    .line 64
    iget-object v0, v5, LB0/c;->a:[Ljava/lang/Object;

    .line 65
    .line 66
    iget v1, v5, LB0/c;->c:I

    .line 67
    .line 68
    move v4, v8

    .line 69
    :goto_1
    if-ge v4, v1, :cond_2

    .line 70
    .line 71
    aget-object v9, v0, v4

    .line 72
    .line 73
    check-cast v9, LI/O$a;

    .line 74
    .line 75
    iput-boolean v6, v9, LI/O$a;->h:Z

    .line 76
    .line 77
    add-int/lit8 v4, v4, 0x1

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    invoke-interface {p0}, LNj/G;->getCoroutineContext()Lei/e;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-static {p0}, LI/v0;->h(Lei/e;)F

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    iput p0, v7, Lkotlin/jvm/internal/C;->a:F

    .line 89
    .line 90
    :goto_2
    iget p0, v7, Lkotlin/jvm/internal/C;->a:F

    .line 91
    .line 92
    const/4 v0, 0x0

    .line 93
    cmpg-float v0, p0, v0

    .line 94
    .line 95
    if-nez v0, :cond_3

    .line 96
    .line 97
    iget-object p0, v5, LB0/c;->a:[Ljava/lang/Object;

    .line 98
    .line 99
    iget p1, v5, LB0/c;->c:I

    .line 100
    .line 101
    :goto_3
    if-ge v8, p1, :cond_8

    .line 102
    .line 103
    aget-object v0, p0, v8

    .line 104
    .line 105
    check-cast v0, LI/O$a;

    .line 106
    .line 107
    iget-object v1, v0, LI/O$a;->f:LI/w0;

    .line 108
    .line 109
    iget-object v1, v1, LI/w0;->c:Ljava/lang/Object;

    .line 110
    .line 111
    iget-object v2, v0, LI/O$a;->d:Lz0/C0;

    .line 112
    .line 113
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iput-boolean v6, v0, LI/O$a;->h:Z

    .line 117
    .line 118
    add-int/lit8 v8, v8, 0x1

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_3
    iget-wide v0, p1, LI/O;->c:J

    .line 122
    .line 123
    sub-long/2addr v2, v0

    .line 124
    long-to-float v0, v2

    .line 125
    div-float/2addr v0, p0

    .line 126
    float-to-long v0, v0

    .line 127
    iget-object p0, v5, LB0/c;->a:[Ljava/lang/Object;

    .line 128
    .line 129
    iget v2, v5, LB0/c;->c:I

    .line 130
    .line 131
    move v4, v6

    .line 132
    move v3, v8

    .line 133
    :goto_4
    if-ge v3, v2, :cond_7

    .line 134
    .line 135
    aget-object v5, p0, v3

    .line 136
    .line 137
    check-cast v5, LI/O$a;

    .line 138
    .line 139
    iget-boolean v7, v5, LI/O$a;->g:Z

    .line 140
    .line 141
    if-nez v7, :cond_5

    .line 142
    .line 143
    iget-object v7, v5, LI/O$a;->k:LI/O;

    .line 144
    .line 145
    sget-object v9, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 146
    .line 147
    iget-object v7, v7, LI/O;->b:Lz0/C0;

    .line 148
    .line 149
    invoke-virtual {v7, v9}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    iget-boolean v7, v5, LI/O$a;->h:Z

    .line 153
    .line 154
    if-eqz v7, :cond_4

    .line 155
    .line 156
    iput-boolean v8, v5, LI/O$a;->h:Z

    .line 157
    .line 158
    iput-wide v0, v5, LI/O$a;->j:J

    .line 159
    .line 160
    :cond_4
    iget-wide v9, v5, LI/O$a;->j:J

    .line 161
    .line 162
    sub-long v9, v0, v9

    .line 163
    .line 164
    iget-object v7, v5, LI/O$a;->f:LI/w0;

    .line 165
    .line 166
    invoke-virtual {v7, v9, v10}, LI/w0;->f(J)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v7

    .line 170
    iget-object v11, v5, LI/O$a;->d:Lz0/C0;

    .line 171
    .line 172
    invoke-virtual {v11, v7}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    iget-object v7, v5, LI/O$a;->f:LI/w0;

    .line 176
    .line 177
    invoke-interface {v7, v9, v10}, LI/h;->c(J)Z

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    iput-boolean v7, v5, LI/O$a;->g:Z

    .line 182
    .line 183
    :cond_5
    iget-boolean v5, v5, LI/O$a;->g:Z

    .line 184
    .line 185
    if-nez v5, :cond_6

    .line 186
    .line 187
    move v4, v8

    .line 188
    :cond_6
    add-int/lit8 v3, v3, 0x1

    .line 189
    .line 190
    goto :goto_4

    .line 191
    :cond_7
    xor-int/lit8 p0, v4, 0x1

    .line 192
    .line 193
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    iget-object p1, p1, LI/O;->d:Lz0/C0;

    .line 198
    .line 199
    invoke-virtual {p1, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 203
    .line 204
    return-object p0
.end method
