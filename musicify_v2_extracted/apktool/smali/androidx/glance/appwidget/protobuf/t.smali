.class public final Landroidx/glance/appwidget/protobuf/t;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/glance/appwidget/protobuf/t$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Landroidx/glance/appwidget/protobuf/t$b<",
        "TT;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field public static final d:Landroidx/glance/appwidget/protobuf/t;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/glance/appwidget/protobuf/t<",
            "*>;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Landroidx/glance/appwidget/protobuf/i0;

.field public b:Z

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroidx/glance/appwidget/protobuf/t;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Landroidx/glance/appwidget/protobuf/t;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Landroidx/glance/appwidget/protobuf/t;->d:Landroidx/glance/appwidget/protobuf/t;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroidx/glance/appwidget/protobuf/j0;->g:I

    .line 3
    new-instance v0, Landroidx/glance/appwidget/protobuf/i0;

    .line 4
    invoke-direct {v0}, Landroidx/glance/appwidget/protobuf/j0;-><init>()V

    .line 5
    iput-object v0, p0, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 6
    sget p1, Landroidx/glance/appwidget/protobuf/j0;->g:I

    .line 7
    new-instance p1, Landroidx/glance/appwidget/protobuf/i0;

    .line 8
    invoke-direct {p1}, Landroidx/glance/appwidget/protobuf/j0;-><init>()V

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 11
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/t;->g()V

    .line 12
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/t;->g()V

    return-void
.end method

.method public static b(Landroidx/glance/appwidget/protobuf/t$b;Ljava/lang/Object;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/glance/appwidget/protobuf/t$b<",
            "*>;",
            "Ljava/lang/Object;",
            ")I"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    invoke-static {p0}, Landroidx/glance/appwidget/protobuf/l;->h(I)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    sget-object v0, Landroidx/glance/appwidget/protobuf/r0;->GROUP:Landroidx/glance/appwidget/protobuf/r0;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    mul-int/lit8 p0, p0, 0x2

    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    sget-object v1, Landroidx/glance/appwidget/protobuf/t$a;->b:[I

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    aget v0, v1, v0

    .line 23
    .line 24
    const/4 v1, 0x4

    .line 25
    const/16 v2, 0x8

    .line 26
    .line 27
    packed-switch v0, :pswitch_data_0

    .line 28
    .line 29
    .line 30
    new-instance p0, Ljava/lang/RuntimeException;

    .line 31
    .line 32
    const-string p1, "There is no way to get here, but the compiler thinks otherwise."

    .line 33
    .line 34
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :pswitch_0
    instance-of v0, p1, Landroidx/glance/appwidget/protobuf/z$a;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    check-cast p1, Landroidx/glance/appwidget/protobuf/z$a;

    .line 43
    .line 44
    invoke-interface {p1}, Landroidx/glance/appwidget/protobuf/z$a;->getNumber()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    int-to-long v0, p1

    .line 49
    invoke-static {v0, v1}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    goto/16 :goto_2

    .line 54
    .line 55
    :cond_1
    check-cast p1, Ljava/lang/Integer;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    int-to-long v0, p1

    .line 62
    invoke-static {v0, v1}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    goto/16 :goto_2

    .line 67
    .line 68
    :pswitch_1
    check-cast p1, Ljava/lang/Long;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 71
    .line 72
    .line 73
    move-result-wide v0

    .line 74
    invoke-static {v0, v1}, Landroidx/glance/appwidget/protobuf/l;->f(J)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    goto/16 :goto_2

    .line 79
    .line 80
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 81
    .line 82
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/l;->e(I)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    goto/16 :goto_2

    .line 91
    .line 92
    :pswitch_3
    check-cast p1, Ljava/lang/Long;

    .line 93
    .line 94
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    sget-object p1, Landroidx/glance/appwidget/protobuf/l;->b:Ljava/util/logging/Logger;

    .line 98
    .line 99
    :goto_0
    move v1, v2

    .line 100
    goto/16 :goto_2

    .line 101
    .line 102
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 105
    .line 106
    .line 107
    sget-object p1, Landroidx/glance/appwidget/protobuf/l;->b:Ljava/util/logging/Logger;

    .line 108
    .line 109
    goto/16 :goto_2

    .line 110
    .line 111
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    goto/16 :goto_2

    .line 122
    .line 123
    :pswitch_6
    instance-of v0, p1, Landroidx/glance/appwidget/protobuf/i;

    .line 124
    .line 125
    if-eqz v0, :cond_2

    .line 126
    .line 127
    check-cast p1, Landroidx/glance/appwidget/protobuf/i;

    .line 128
    .line 129
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/l;->c(Landroidx/glance/appwidget/protobuf/i;)I

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    goto/16 :goto_2

    .line 134
    .line 135
    :cond_2
    check-cast p1, [B

    .line 136
    .line 137
    sget-object v0, Landroidx/glance/appwidget/protobuf/l;->b:Ljava/util/logging/Logger;

    .line 138
    .line 139
    array-length p1, p1

    .line 140
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    :goto_1
    add-int v1, v0, p1

    .line 145
    .line 146
    goto/16 :goto_2

    .line 147
    .line 148
    :pswitch_7
    instance-of v0, p1, Landroidx/glance/appwidget/protobuf/i;

    .line 149
    .line 150
    if-eqz v0, :cond_3

    .line 151
    .line 152
    check-cast p1, Landroidx/glance/appwidget/protobuf/i;

    .line 153
    .line 154
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/l;->c(Landroidx/glance/appwidget/protobuf/i;)I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    goto/16 :goto_2

    .line 159
    .line 160
    :cond_3
    check-cast p1, Ljava/lang/String;

    .line 161
    .line 162
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/l;->g(Ljava/lang/String;)I

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    goto/16 :goto_2

    .line 167
    .line 168
    :pswitch_8
    instance-of v0, p1, Landroidx/glance/appwidget/protobuf/C;

    .line 169
    .line 170
    if-eqz v0, :cond_4

    .line 171
    .line 172
    check-cast p1, Landroidx/glance/appwidget/protobuf/C;

    .line 173
    .line 174
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/l;->d(Landroidx/glance/appwidget/protobuf/D;)I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    goto :goto_2

    .line 179
    :cond_4
    check-cast p1, Landroidx/glance/appwidget/protobuf/S;

    .line 180
    .line 181
    sget-object v0, Landroidx/glance/appwidget/protobuf/l;->b:Ljava/util/logging/Logger;

    .line 182
    .line 183
    invoke-interface {p1}, Landroidx/glance/appwidget/protobuf/S;->getSerializedSize()I

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    invoke-static {p1}, Landroidx/glance/appwidget/protobuf/l;->i(I)I

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    goto :goto_1

    .line 192
    :pswitch_9
    check-cast p1, Landroidx/glance/appwidget/protobuf/S;

    .line 193
    .line 194
    sget-object v0, Landroidx/glance/appwidget/protobuf/l;->b:Ljava/util/logging/Logger;

    .line 195
    .line 196
    invoke-interface {p1}, Landroidx/glance/appwidget/protobuf/S;->getSerializedSize()I

    .line 197
    .line 198
    .line 199
    move-result v1

    .line 200
    goto :goto_2

    .line 201
    :pswitch_a
    check-cast p1, Ljava/lang/Boolean;

    .line 202
    .line 203
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 204
    .line 205
    .line 206
    sget-object p1, Landroidx/glance/appwidget/protobuf/l;->b:Ljava/util/logging/Logger;

    .line 207
    .line 208
    const/4 v1, 0x1

    .line 209
    goto :goto_2

    .line 210
    :pswitch_b
    check-cast p1, Ljava/lang/Integer;

    .line 211
    .line 212
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    sget-object p1, Landroidx/glance/appwidget/protobuf/l;->b:Ljava/util/logging/Logger;

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :pswitch_c
    check-cast p1, Ljava/lang/Long;

    .line 219
    .line 220
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    .line 222
    .line 223
    sget-object p1, Landroidx/glance/appwidget/protobuf/l;->b:Ljava/util/logging/Logger;

    .line 224
    .line 225
    goto :goto_0

    .line 226
    :pswitch_d
    check-cast p1, Ljava/lang/Integer;

    .line 227
    .line 228
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 229
    .line 230
    .line 231
    move-result p1

    .line 232
    int-to-long v0, p1

    .line 233
    invoke-static {v0, v1}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 234
    .line 235
    .line 236
    move-result v1

    .line 237
    goto :goto_2

    .line 238
    :pswitch_e
    check-cast p1, Ljava/lang/Long;

    .line 239
    .line 240
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 241
    .line 242
    .line 243
    move-result-wide v0

    .line 244
    invoke-static {v0, v1}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    goto :goto_2

    .line 249
    :pswitch_f
    check-cast p1, Ljava/lang/Long;

    .line 250
    .line 251
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 252
    .line 253
    .line 254
    move-result-wide v0

    .line 255
    invoke-static {v0, v1}, Landroidx/glance/appwidget/protobuf/l;->j(J)I

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    goto :goto_2

    .line 260
    :pswitch_10
    check-cast p1, Ljava/lang/Float;

    .line 261
    .line 262
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    sget-object p1, Landroidx/glance/appwidget/protobuf/l;->b:Ljava/util/logging/Logger;

    .line 266
    .line 267
    goto :goto_2

    .line 268
    :pswitch_11
    check-cast p1, Ljava/lang/Double;

    .line 269
    .line 270
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 271
    .line 272
    .line 273
    sget-object p1, Landroidx/glance/appwidget/protobuf/l;->b:Ljava/util/logging/Logger;

    .line 274
    .line 275
    goto/16 :goto_0

    .line 276
    .line 277
    :goto_2
    add-int/2addr v1, p0

    .line 278
    return v1

    .line 279
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static c(Ljava/util/Map$Entry;)I
    .locals 1

    .line 1
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/glance/appwidget/protobuf/t$b;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    invoke-interface {v0}, Landroidx/glance/appwidget/protobuf/t$b;->h()Landroidx/glance/appwidget/protobuf/s0;

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    throw p0
.end method

.method public static e(Ljava/util/Map$Entry;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroidx/glance/appwidget/protobuf/t$b<",
            "TT;>;>(",
            "Ljava/util/Map$Entry<",
            "TT;",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/glance/appwidget/protobuf/t$b;

    .line 6
    .line 7
    invoke-interface {p0}, Landroidx/glance/appwidget/protobuf/t$b;->h()Landroidx/glance/appwidget/protobuf/s0;

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    throw p0
.end method


# virtual methods
.method public final a()Landroidx/glance/appwidget/protobuf/t;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/glance/appwidget/protobuf/t<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Landroidx/glance/appwidget/protobuf/t;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/glance/appwidget/protobuf/t;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 7
    .line 8
    iget-object v2, v1, Landroidx/glance/appwidget/protobuf/j0;->a:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x0

    .line 15
    if-gtz v2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Landroidx/glance/appwidget/protobuf/j0;->d()Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    iget-boolean p0, p0, Landroidx/glance/appwidget/protobuf/t;->c:Z

    .line 32
    .line 33
    iput-boolean p0, v0, Landroidx/glance/appwidget/protobuf/t;->c:Z

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Ljava/util/Map$Entry;

    .line 41
    .line 42
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Landroidx/glance/appwidget/protobuf/t$b;

    .line 47
    .line 48
    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {v0, v1, p0}, Landroidx/glance/appwidget/protobuf/t;->i(Landroidx/glance/appwidget/protobuf/t$b;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    throw v3

    .line 56
    :cond_1
    const/4 p0, 0x0

    .line 57
    invoke-virtual {v1, p0}, Landroidx/glance/appwidget/protobuf/j0;->c(I)Ljava/util/Map$Entry;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-interface {p0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, Landroidx/glance/appwidget/protobuf/t$b;

    .line 66
    .line 67
    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {v0, v1, p0}, Landroidx/glance/appwidget/protobuf/t;->i(Landroidx/glance/appwidget/protobuf/t$b;Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    throw v3
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/t;->a()Landroidx/glance/appwidget/protobuf/t;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final d()Z
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/j0;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-gtz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/j0;->d()Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Ljava/util/Map$Entry;

    .line 33
    .line 34
    invoke-static {p0}, Landroidx/glance/appwidget/protobuf/t;->e(Ljava/util/Map$Entry;)Z

    .line 35
    .line 36
    .line 37
    throw v1

    .line 38
    :cond_1
    const/4 v0, 0x0

    .line 39
    invoke-virtual {p0, v0}, Landroidx/glance/appwidget/protobuf/j0;->c(I)Ljava/util/Map$Entry;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, Landroidx/glance/appwidget/protobuf/t;->e(Ljava/util/Map$Entry;)Z

    .line 44
    .line 45
    .line 46
    throw v1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Landroidx/glance/appwidget/protobuf/t;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, Landroidx/glance/appwidget/protobuf/t;

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 14
    .line 15
    iget-object p1, p1, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroidx/glance/appwidget/protobuf/j0;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final f()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "TT;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/util/Collections;->emptyIterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-boolean p0, p0, Landroidx/glance/appwidget/protobuf/t;->c:Z

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    new-instance p0, Landroidx/glance/appwidget/protobuf/C$b;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/j0;->entrySet()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroidx/glance/appwidget/protobuf/j0$e;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/j0$e;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-direct {p0, v0}, Landroidx/glance/appwidget/protobuf/C$b;-><init>(Ljava/util/Iterator;)V

    .line 31
    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_1
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/j0;->entrySet()Ljava/util/Set;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Landroidx/glance/appwidget/protobuf/j0$e;

    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/j0$e;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public final g()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Landroidx/glance/appwidget/protobuf/t;->b:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 7
    .line 8
    iget-object v1, v0, Landroidx/glance/appwidget/protobuf/j0;->a:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v1, :cond_2

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroidx/glance/appwidget/protobuf/j0;->c(I)Ljava/util/Map$Entry;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    instance-of v4, v4, Landroidx/glance/appwidget/protobuf/x;

    .line 26
    .line 27
    if-eqz v4, :cond_1

    .line 28
    .line 29
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Landroidx/glance/appwidget/protobuf/x;

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    sget-object v4, Landroidx/glance/appwidget/protobuf/d0;->c:Landroidx/glance/appwidget/protobuf/d0;

    .line 39
    .line 40
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-virtual {v4, v5}, Landroidx/glance/appwidget/protobuf/d0;->a(Ljava/lang/Class;)Landroidx/glance/appwidget/protobuf/g0;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-interface {v4, v3}, Landroidx/glance/appwidget/protobuf/g0;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Landroidx/glance/appwidget/protobuf/x;->n()V

    .line 55
    .line 56
    .line 57
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {v0}, Landroidx/glance/appwidget/protobuf/i0;->h()V

    .line 61
    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    iput-boolean v0, p0, Landroidx/glance/appwidget/protobuf/t;->b:Z

    .line 65
    .line 66
    return-void
.end method

.method public final h(Ljava/util/Map$Entry;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "TT;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/glance/appwidget/protobuf/t$b;

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    instance-of p1, p1, Landroidx/glance/appwidget/protobuf/C;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Landroidx/glance/appwidget/protobuf/t$b;->h()Landroidx/glance/appwidget/protobuf/s0;

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    throw p0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/glance/appwidget/protobuf/t;->a:Landroidx/glance/appwidget/protobuf/i0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/glance/appwidget/protobuf/j0;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final i(Landroidx/glance/appwidget/protobuf/t$b;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    sget-object p0, Landroidx/glance/appwidget/protobuf/z;->a:Ljava/nio/charset/Charset;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object p0, Landroidx/glance/appwidget/protobuf/t$a;->a:[I

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    throw p0
.end method
