.class public final LL0/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LL0/f;


# static fields
.field public static final e:LL0/u;


# instance fields
.field public final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;>;"
        }
    .end annotation
.end field

.field public final b:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Ljava/lang/Object;",
            "LL0/n;",
            ">;"
        }
    .end annotation
.end field

.field public c:LL0/n;

.field public final d:LL0/g;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LL0/h;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LL0/h;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, LI/d1;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, v2}, LI/d1;-><init>(I)V

    .line 11
    .line 12
    .line 13
    new-instance v2, LL0/u;

    .line 14
    .line 15
    invoke-direct {v2, v0, v1}, LL0/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    sput-object v2, LL0/l;->e:LL0/u;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, LL0/l;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 6
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 7
    invoke-direct {p0, p1}, LL0/l;-><init>(Ljava/util/Map;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Object;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LL0/l;->a:Ljava/util/Map;

    .line 4
    invoke-static {}, LF/W;->b()LF/K;

    move-result-object p1

    iput-object p1, p0, LL0/l;->b:LF/K;

    .line 5
    new-instance p1, LL0/g;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LL0/g;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LL0/l;->d:LL0/g;

    return-void
.end method


# virtual methods
.method public final e(Ljava/lang/Object;LH0/h;Lz0/n;I)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const v2, 0x1fcd8740

    .line 4
    .line 5
    .line 6
    invoke-interface {p3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 7
    .line 8
    .line 9
    move-result-object p3

    .line 10
    and-int/lit8 v2, p4, 0x6

    .line 11
    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    invoke-virtual {p3, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    const/4 v2, 0x4

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v2, 0x2

    .line 23
    :goto_0
    or-int/2addr v2, p4

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v2, p4

    .line 26
    :goto_1
    and-int/lit8 v3, p4, 0x30

    .line 27
    .line 28
    if-nez v3, :cond_3

    .line 29
    .line 30
    invoke-virtual {p3, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    const/16 v3, 0x20

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v3, 0x10

    .line 40
    .line 41
    :goto_2
    or-int/2addr v2, v3

    .line 42
    :cond_3
    and-int/lit16 v3, p4, 0x180

    .line 43
    .line 44
    if-nez v3, :cond_5

    .line 45
    .line 46
    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_4

    .line 51
    .line 52
    const/16 v3, 0x100

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_4
    const/16 v3, 0x80

    .line 56
    .line 57
    :goto_3
    or-int/2addr v2, v3

    .line 58
    :cond_5
    and-int/lit16 v3, v2, 0x93

    .line 59
    .line 60
    const/16 v4, 0x92

    .line 61
    .line 62
    if-eq v3, v4, :cond_6

    .line 63
    .line 64
    move v3, v1

    .line 65
    goto :goto_4

    .line 66
    :cond_6
    move v3, v0

    .line 67
    :goto_4
    and-int/2addr v1, v2

    .line 68
    invoke-virtual {p3, v1, v3}, Lz0/q;->s(IZ)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_b

    .line 73
    .line 74
    invoke-virtual {p3, p1}, Lz0/q;->E(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 82
    .line 83
    if-ne v1, v3, :cond_8

    .line 84
    .line 85
    iget-object v1, p0, LL0/l;->d:LL0/g;

    .line 86
    .line 87
    invoke-virtual {v1, p1}, LL0/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, Ljava/lang/Boolean;

    .line 92
    .line 93
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_7

    .line 98
    .line 99
    new-instance v4, LL0/r;

    .line 100
    .line 101
    iget-object v5, p0, LL0/l;->a:Ljava/util/Map;

    .line 102
    .line 103
    invoke-interface {v5, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    check-cast v5, Ljava/util/Map;

    .line 108
    .line 109
    sget-object v6, LL0/q;->a:Lz0/E1;

    .line 110
    .line 111
    new-instance v6, LL0/o;

    .line 112
    .line 113
    invoke-direct {v6, v5, v1}, LL0/o;-><init>(Ljava/util/Map;Loi/l;)V

    .line 114
    .line 115
    .line 116
    invoke-direct {v4, v6}, LL0/r;-><init>(LL0/o;)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p3, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    move-object v1, v4

    .line 123
    goto :goto_5

    .line 124
    :cond_7
    new-instance p0, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    const-string p2, "Type of the key "

    .line 127
    .line 128
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string p1, " is not supported. On Android you can only use types which can be stored inside the Bundle."

    .line 135
    .line 136
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 144
    .line 145
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    throw p1

    .line 153
    :cond_8
    :goto_5
    check-cast v1, LL0/r;

    .line 154
    .line 155
    sget-object v4, LL0/q;->a:Lz0/E1;

    .line 156
    .line 157
    invoke-virtual {v4, v1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    sget-object v5, Ll5/a;->a:Lz0/O0;

    .line 162
    .line 163
    invoke-virtual {v5, v1}, Lz0/O0;->b(Ljava/lang/Object;)Lz0/P0;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    filled-new-array {v4, v5}, [Lz0/P0;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    and-int/lit8 v2, v2, 0x70

    .line 172
    .line 173
    const/16 v5, 0x8

    .line 174
    .line 175
    or-int/2addr v2, v5

    .line 176
    invoke-static {v4, p2, p3, v2}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 177
    .line 178
    .line 179
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 180
    .line 181
    invoke-virtual {p3, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    invoke-virtual {p3, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    or-int/2addr v4, v5

    .line 190
    invoke-virtual {p3, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    or-int/2addr v4, v5

    .line 195
    invoke-virtual {p3}, Lz0/q;->A()Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    if-nez v4, :cond_9

    .line 200
    .line 201
    if-ne v5, v3, :cond_a

    .line 202
    .line 203
    :cond_9
    new-instance v5, LL0/i;

    .line 204
    .line 205
    invoke-direct {v5, p0, p1, v1, v0}, LL0/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p3, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    :cond_a
    check-cast v5, Loi/l;

    .line 212
    .line 213
    invoke-static {v2, v5, p3}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p3}, Lz0/q;->x()V

    .line 217
    .line 218
    .line 219
    goto :goto_6

    .line 220
    :cond_b
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 221
    .line 222
    .line 223
    :goto_6
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 224
    .line 225
    .line 226
    move-result-object p3

    .line 227
    if-eqz p3, :cond_c

    .line 228
    .line 229
    new-instance v0, LL0/j;

    .line 230
    .line 231
    invoke-direct {v0, p0, p1, p2, p4}, LL0/j;-><init>(LL0/l;Ljava/lang/Object;LH0/h;I)V

    .line 232
    .line 233
    .line 234
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 235
    .line 236
    :cond_c
    return-void
.end method
