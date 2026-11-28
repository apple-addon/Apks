.class public final Landroidx/datastore/preferences/protobuf/c0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final c:Landroidx/datastore/preferences/protobuf/c0;


# instance fields
.field public final a:Landroidx/datastore/preferences/protobuf/I;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroidx/datastore/preferences/protobuf/c0;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/datastore/preferences/protobuf/c0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Landroidx/datastore/preferences/protobuf/c0;->c:Landroidx/datastore/preferences/protobuf/c0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/datastore/preferences/protobuf/c0;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    new-instance v0, Landroidx/datastore/preferences/protobuf/I;

    .line 12
    .line 13
    invoke-direct {v0}, Landroidx/datastore/preferences/protobuf/I;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Landroidx/datastore/preferences/protobuf/c0;->a:Landroidx/datastore/preferences/protobuf/I;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/f0;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Landroidx/datastore/preferences/protobuf/f0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "messageType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Landroidx/datastore/preferences/protobuf/y;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/datastore/preferences/protobuf/c0;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroidx/datastore/preferences/protobuf/f0;

    .line 13
    .line 14
    if-nez v1, :cond_c

    .line 15
    .line 16
    iget-object p0, p0, Landroidx/datastore/preferences/protobuf/c0;->a:Landroidx/datastore/preferences/protobuf/I;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    sget-object v1, Landroidx/datastore/preferences/protobuf/g0;->a:Ljava/lang/Class;

    .line 22
    .line 23
    const-class v1, Landroidx/datastore/preferences/protobuf/w;

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_1

    .line 30
    .line 31
    sget-object v2, Landroidx/datastore/preferences/protobuf/g0;->a:Ljava/lang/Class;

    .line 32
    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    const-string p1, "Message classes must extend GeneratedMessage or GeneratedMessageLite"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_1
    :goto_0
    iget-object p0, p0, Landroidx/datastore/preferences/protobuf/I;->a:Landroidx/datastore/preferences/protobuf/I$c;

    .line 51
    .line 52
    invoke-virtual {p0, p1}, Landroidx/datastore/preferences/protobuf/I$c;->a(Ljava/lang/Class;)Landroidx/datastore/preferences/protobuf/O;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-interface {p0}, Landroidx/datastore/preferences/protobuf/O;->a()Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    const-string v3, "Protobuf runtime is not correctly loaded."

    .line 61
    .line 62
    if-eqz v2, :cond_4

    .line 63
    .line 64
    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    sget-object v1, Landroidx/datastore/preferences/protobuf/g0;->c:Landroidx/datastore/preferences/protobuf/n0;

    .line 71
    .line 72
    sget-object v2, Landroidx/datastore/preferences/protobuf/r;->a:Landroidx/datastore/preferences/protobuf/q;

    .line 73
    .line 74
    invoke-interface {p0}, Landroidx/datastore/preferences/protobuf/O;->b()Landroidx/datastore/preferences/protobuf/Q;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    new-instance v3, Landroidx/datastore/preferences/protobuf/V;

    .line 79
    .line 80
    invoke-direct {v3, v1, v2, p0}, Landroidx/datastore/preferences/protobuf/V;-><init>(Landroidx/datastore/preferences/protobuf/l0;Landroidx/datastore/preferences/protobuf/p;Landroidx/datastore/preferences/protobuf/Q;)V

    .line 81
    .line 82
    .line 83
    goto/16 :goto_3

    .line 84
    .line 85
    :cond_2
    sget-object v1, Landroidx/datastore/preferences/protobuf/g0;->b:Landroidx/datastore/preferences/protobuf/l0;

    .line 86
    .line 87
    sget-object v2, Landroidx/datastore/preferences/protobuf/r;->b:Landroidx/datastore/preferences/protobuf/p;

    .line 88
    .line 89
    if-eqz v2, :cond_3

    .line 90
    .line 91
    invoke-interface {p0}, Landroidx/datastore/preferences/protobuf/O;->b()Landroidx/datastore/preferences/protobuf/Q;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    new-instance v3, Landroidx/datastore/preferences/protobuf/V;

    .line 96
    .line 97
    invoke-direct {v3, v1, v2, p0}, Landroidx/datastore/preferences/protobuf/V;-><init>(Landroidx/datastore/preferences/protobuf/l0;Landroidx/datastore/preferences/protobuf/p;Landroidx/datastore/preferences/protobuf/Q;)V

    .line 98
    .line 99
    .line 100
    goto/16 :goto_3

    .line 101
    .line 102
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 103
    .line 104
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw p0

    .line 108
    :cond_4
    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    const/4 v2, 0x1

    .line 113
    const/4 v4, 0x0

    .line 114
    if-eqz v1, :cond_7

    .line 115
    .line 116
    sget-object v6, Landroidx/datastore/preferences/protobuf/Y;->b:Landroidx/datastore/preferences/protobuf/X;

    .line 117
    .line 118
    sget-object v7, Landroidx/datastore/preferences/protobuf/G;->b:Landroidx/datastore/preferences/protobuf/F;

    .line 119
    .line 120
    sget-object v8, Landroidx/datastore/preferences/protobuf/g0;->c:Landroidx/datastore/preferences/protobuf/n0;

    .line 121
    .line 122
    sget-object v1, Landroidx/datastore/preferences/protobuf/I$b;->a:[I

    .line 123
    .line 124
    invoke-interface {p0}, Landroidx/datastore/preferences/protobuf/O;->c()Landroidx/datastore/preferences/protobuf/b0;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    aget v1, v1, v3

    .line 133
    .line 134
    if-eq v1, v2, :cond_5

    .line 135
    .line 136
    sget-object v1, Landroidx/datastore/preferences/protobuf/r;->a:Landroidx/datastore/preferences/protobuf/q;

    .line 137
    .line 138
    move-object v9, v1

    .line 139
    goto :goto_1

    .line 140
    :cond_5
    move-object v9, v4

    .line 141
    :goto_1
    sget-object v10, Landroidx/datastore/preferences/protobuf/N;->b:Landroidx/datastore/preferences/protobuf/M;

    .line 142
    .line 143
    sget-object v1, Landroidx/datastore/preferences/protobuf/U;->p:[I

    .line 144
    .line 145
    instance-of v1, p0, Landroidx/datastore/preferences/protobuf/e0;

    .line 146
    .line 147
    if-eqz v1, :cond_6

    .line 148
    .line 149
    move-object v5, p0

    .line 150
    check-cast v5, Landroidx/datastore/preferences/protobuf/e0;

    .line 151
    .line 152
    invoke-static/range {v5 .. v10}, Landroidx/datastore/preferences/protobuf/U;->y(Landroidx/datastore/preferences/protobuf/e0;Landroidx/datastore/preferences/protobuf/W;Landroidx/datastore/preferences/protobuf/E;Landroidx/datastore/preferences/protobuf/l0;Landroidx/datastore/preferences/protobuf/p;Landroidx/datastore/preferences/protobuf/L;)Landroidx/datastore/preferences/protobuf/U;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    goto :goto_3

    .line 157
    :cond_6
    check-cast p0, Landroidx/datastore/preferences/protobuf/j0;

    .line 158
    .line 159
    throw v4

    .line 160
    :cond_7
    sget-object v6, Landroidx/datastore/preferences/protobuf/Y;->a:Landroidx/datastore/preferences/protobuf/W;

    .line 161
    .line 162
    sget-object v7, Landroidx/datastore/preferences/protobuf/G;->a:Landroidx/datastore/preferences/protobuf/E;

    .line 163
    .line 164
    sget-object v8, Landroidx/datastore/preferences/protobuf/g0;->b:Landroidx/datastore/preferences/protobuf/l0;

    .line 165
    .line 166
    sget-object v1, Landroidx/datastore/preferences/protobuf/I$b;->a:[I

    .line 167
    .line 168
    invoke-interface {p0}, Landroidx/datastore/preferences/protobuf/O;->c()Landroidx/datastore/preferences/protobuf/b0;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    aget v1, v1, v5

    .line 177
    .line 178
    if-eq v1, v2, :cond_9

    .line 179
    .line 180
    sget-object v1, Landroidx/datastore/preferences/protobuf/r;->b:Landroidx/datastore/preferences/protobuf/p;

    .line 181
    .line 182
    if-eqz v1, :cond_8

    .line 183
    .line 184
    move-object v9, v1

    .line 185
    goto :goto_2

    .line 186
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 187
    .line 188
    invoke-direct {p0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    throw p0

    .line 192
    :cond_9
    move-object v9, v4

    .line 193
    :goto_2
    sget-object v10, Landroidx/datastore/preferences/protobuf/N;->a:Landroidx/datastore/preferences/protobuf/L;

    .line 194
    .line 195
    sget-object v1, Landroidx/datastore/preferences/protobuf/U;->p:[I

    .line 196
    .line 197
    instance-of v1, p0, Landroidx/datastore/preferences/protobuf/e0;

    .line 198
    .line 199
    if-eqz v1, :cond_b

    .line 200
    .line 201
    move-object v5, p0

    .line 202
    check-cast v5, Landroidx/datastore/preferences/protobuf/e0;

    .line 203
    .line 204
    invoke-static/range {v5 .. v10}, Landroidx/datastore/preferences/protobuf/U;->y(Landroidx/datastore/preferences/protobuf/e0;Landroidx/datastore/preferences/protobuf/W;Landroidx/datastore/preferences/protobuf/E;Landroidx/datastore/preferences/protobuf/l0;Landroidx/datastore/preferences/protobuf/p;Landroidx/datastore/preferences/protobuf/L;)Landroidx/datastore/preferences/protobuf/U;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    :goto_3
    invoke-virtual {v0, p1, v3}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    check-cast p0, Landroidx/datastore/preferences/protobuf/f0;

    .line 213
    .line 214
    if-eqz p0, :cond_a

    .line 215
    .line 216
    return-object p0

    .line 217
    :cond_a
    return-object v3

    .line 218
    :cond_b
    check-cast p0, Landroidx/datastore/preferences/protobuf/j0;

    .line 219
    .line 220
    throw v4

    .line 221
    :cond_c
    return-object v1
.end method
