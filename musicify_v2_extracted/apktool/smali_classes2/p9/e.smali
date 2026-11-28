.class public final synthetic Lp9/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp9/e;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lp9/e;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lp9/e;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    iget-object v1, p0, Lp9/e;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lp9/e;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget p0, p0, Lp9/e;->c:I

    .line 8
    .line 9
    check-cast p1, Lo5/a;

    .line 10
    .line 11
    const-string v3, "_connection"

    .line 12
    .line 13
    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v3, "SELECT * FROM cached_entity WHERE id = ? AND type = ? AND urlParamsHash = ?"

    .line 17
    .line 18
    invoke-interface {p1, v3}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const/4 v3, 0x1

    .line 23
    :try_start_0
    invoke-interface {p1, v3, v1}, Lo5/c;->J(ILjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    invoke-interface {p1, v1, v2}, Lo5/c;->J(ILjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x3

    .line 31
    int-to-long v2, p0

    .line 32
    invoke-interface {p1, v1, v2, v3}, Lo5/c;->y(IJ)V

    .line 33
    .line 34
    .line 35
    const-string p0, "id"

    .line 36
    .line 37
    invoke-static {p1, p0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    const-string v1, "type"

    .line 42
    .line 43
    invoke-static {p1, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const-string v2, "urlParamsHash"

    .line 48
    .line 49
    invoke-static {p1, v2}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    const-string v3, "expiration"

    .line 54
    .line 55
    invoke-static {p1, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    const-string v4, "data"

    .line 60
    .line 61
    invoke-static {p1, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    const-string v5, "dataSize"

    .line 66
    .line 67
    invoke-static {p1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    const-string v6, "customPath"

    .line 72
    .line 73
    invoke-static {p1, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    invoke-interface {p1}, Lo5/c;->H0()Z

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    const/4 v8, 0x0

    .line 82
    if-eqz v7, :cond_4

    .line 83
    .line 84
    new-instance v7, Lp9/a;

    .line 85
    .line 86
    invoke-direct {v7}, Lp9/a;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-interface {p1, p0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iput-object p0, v7, Lp9/a;->a:Ljava/lang/String;

    .line 97
    .line 98
    invoke-interface {p1, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iput-object p0, v7, Lp9/a;->b:Ljava/lang/String;

    .line 106
    .line 107
    invoke-interface {p1, v2}, Lo5/c;->n0(I)J

    .line 108
    .line 109
    .line 110
    move-result-wide v0

    .line 111
    long-to-int p0, v0

    .line 112
    iput p0, v7, Lp9/a;->c:I

    .line 113
    .line 114
    invoke-interface {p1, v3}, Lo5/c;->N(I)Z

    .line 115
    .line 116
    .line 117
    move-result p0

    .line 118
    if-eqz p0, :cond_0

    .line 119
    .line 120
    iput-object v8, v7, Lp9/a;->d:Ljava/lang/Long;

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_0
    invoke-interface {p1, v3}, Lo5/c;->n0(I)J

    .line 124
    .line 125
    .line 126
    move-result-wide v0

    .line 127
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    iput-object p0, v7, Lp9/a;->d:Ljava/lang/Long;

    .line 132
    .line 133
    :goto_0
    invoke-interface {p1, v4}, Lo5/c;->N(I)Z

    .line 134
    .line 135
    .line 136
    move-result p0

    .line 137
    if-eqz p0, :cond_1

    .line 138
    .line 139
    iput-object v8, v7, Lp9/a;->e:Ljava/lang/String;

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_1
    invoke-interface {p1, v4}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    iput-object p0, v7, Lp9/a;->e:Ljava/lang/String;

    .line 147
    .line 148
    :goto_1
    invoke-interface {p1, v5}, Lo5/c;->N(I)Z

    .line 149
    .line 150
    .line 151
    move-result p0

    .line 152
    if-eqz p0, :cond_2

    .line 153
    .line 154
    iput-object v8, v7, Lp9/a;->f:Ljava/lang/Integer;

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_2
    invoke-interface {p1, v5}, Lo5/c;->n0(I)J

    .line 158
    .line 159
    .line 160
    move-result-wide v0

    .line 161
    long-to-int p0, v0

    .line 162
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    iput-object p0, v7, Lp9/a;->f:Ljava/lang/Integer;

    .line 167
    .line 168
    :goto_2
    invoke-interface {p1, v6}, Lo5/c;->N(I)Z

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    if-eqz p0, :cond_3

    .line 173
    .line 174
    iput-object v8, v7, Lp9/a;->g:Ljava/lang/String;

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_3
    invoke-interface {p1, v6}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    iput-object p0, v7, Lp9/a;->g:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 182
    .line 183
    :goto_3
    move-object v8, v7

    .line 184
    goto :goto_4

    .line 185
    :catchall_0
    move-exception p0

    .line 186
    goto :goto_5

    .line 187
    :cond_4
    :goto_4
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 188
    .line 189
    .line 190
    return-object v8

    .line 191
    :goto_5
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 192
    .line 193
    .line 194
    throw p0
.end method
