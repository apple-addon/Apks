.class public final synthetic Lp9/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp9/d;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lp9/d;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    iget-object v1, p0, Lp9/d;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget p0, p0, Lp9/d;->b:I

    .line 6
    .line 7
    check-cast p1, Lo5/a;

    .line 8
    .line 9
    const-string v2, "_connection"

    .line 10
    .line 11
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "SELECT * FROM cached_entity WHERE customPath = ? AND urlParamsHash = ?"

    .line 15
    .line 16
    invoke-interface {p1, v2}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const/4 v2, 0x1

    .line 21
    :try_start_0
    invoke-interface {p1, v2, v1}, Lo5/c;->J(ILjava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    int-to-long v2, p0

    .line 26
    invoke-interface {p1, v1, v2, v3}, Lo5/c;->y(IJ)V

    .line 27
    .line 28
    .line 29
    const-string p0, "id"

    .line 30
    .line 31
    invoke-static {p1, p0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    const-string v1, "type"

    .line 36
    .line 37
    invoke-static {p1, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const-string v2, "urlParamsHash"

    .line 42
    .line 43
    invoke-static {p1, v2}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const-string v3, "expiration"

    .line 48
    .line 49
    invoke-static {p1, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    const-string v4, "data"

    .line 54
    .line 55
    invoke-static {p1, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    const-string v5, "dataSize"

    .line 60
    .line 61
    invoke-static {p1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    const-string v6, "customPath"

    .line 66
    .line 67
    invoke-static {p1, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    invoke-interface {p1}, Lo5/c;->H0()Z

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    const/4 v8, 0x0

    .line 76
    if-eqz v7, :cond_4

    .line 77
    .line 78
    new-instance v7, Lp9/a;

    .line 79
    .line 80
    invoke-direct {v7}, Lp9/a;-><init>()V

    .line 81
    .line 82
    .line 83
    invoke-interface {p1, p0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iput-object p0, v7, Lp9/a;->a:Ljava/lang/String;

    .line 91
    .line 92
    invoke-interface {p1, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    iput-object p0, v7, Lp9/a;->b:Ljava/lang/String;

    .line 100
    .line 101
    invoke-interface {p1, v2}, Lo5/c;->n0(I)J

    .line 102
    .line 103
    .line 104
    move-result-wide v0

    .line 105
    long-to-int p0, v0

    .line 106
    iput p0, v7, Lp9/a;->c:I

    .line 107
    .line 108
    invoke-interface {p1, v3}, Lo5/c;->N(I)Z

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    if-eqz p0, :cond_0

    .line 113
    .line 114
    iput-object v8, v7, Lp9/a;->d:Ljava/lang/Long;

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_0
    invoke-interface {p1, v3}, Lo5/c;->n0(I)J

    .line 118
    .line 119
    .line 120
    move-result-wide v0

    .line 121
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    iput-object p0, v7, Lp9/a;->d:Ljava/lang/Long;

    .line 126
    .line 127
    :goto_0
    invoke-interface {p1, v4}, Lo5/c;->N(I)Z

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    if-eqz p0, :cond_1

    .line 132
    .line 133
    iput-object v8, v7, Lp9/a;->e:Ljava/lang/String;

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_1
    invoke-interface {p1, v4}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    iput-object p0, v7, Lp9/a;->e:Ljava/lang/String;

    .line 141
    .line 142
    :goto_1
    invoke-interface {p1, v5}, Lo5/c;->N(I)Z

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    if-eqz p0, :cond_2

    .line 147
    .line 148
    iput-object v8, v7, Lp9/a;->f:Ljava/lang/Integer;

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_2
    invoke-interface {p1, v5}, Lo5/c;->n0(I)J

    .line 152
    .line 153
    .line 154
    move-result-wide v0

    .line 155
    long-to-int p0, v0

    .line 156
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    iput-object p0, v7, Lp9/a;->f:Ljava/lang/Integer;

    .line 161
    .line 162
    :goto_2
    invoke-interface {p1, v6}, Lo5/c;->N(I)Z

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    if-eqz p0, :cond_3

    .line 167
    .line 168
    iput-object v8, v7, Lp9/a;->g:Ljava/lang/String;

    .line 169
    .line 170
    goto :goto_3

    .line 171
    :cond_3
    invoke-interface {p1, v6}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    iput-object p0, v7, Lp9/a;->g:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 176
    .line 177
    :goto_3
    move-object v8, v7

    .line 178
    goto :goto_4

    .line 179
    :catchall_0
    move-exception p0

    .line 180
    goto :goto_5

    .line 181
    :cond_4
    :goto_4
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 182
    .line 183
    .line 184
    return-object v8

    .line 185
    :goto_5
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 186
    .line 187
    .line 188
    throw p0
.end method
