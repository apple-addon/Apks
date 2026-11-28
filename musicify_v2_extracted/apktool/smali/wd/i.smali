.class public final Lwd/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lvd/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lvd/c<",
        "Lwd/i;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Lhd/A$b;

.field public b:Lhd/A$a;

.field public c:Ljava/lang/String;

.field public d:Lvd/b;


# virtual methods
.method public final a(Lod/u;Lod/g;Ljava/util/ArrayList;)Lwd/l;
    .locals 9

    .line 1
    iget-object v0, p0, Lwd/i;->a:Lhd/A$b;

    .line 2
    .line 3
    sget-object v1, Lhd/A$b;->NONE:Lhd/A$b;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p2, Lod/g;->b:Ljava/lang/Class;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Class;->isPrimitive()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    :goto_0
    return-object v2

    .line 18
    :cond_1
    iget-object v0, p0, Lwd/i;->d:Lvd/b;

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    const/4 v3, 0x4

    .line 22
    const/4 v4, 0x3

    .line 23
    const/4 v5, 0x2

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    goto/16 :goto_3

    .line 27
    .line 28
    :cond_2
    iget-object v0, p0, Lwd/i;->a:Lhd/A$b;

    .line 29
    .line 30
    if-eqz v0, :cond_f

    .line 31
    .line 32
    sget-object v6, Lwd/i$a;->b:[I

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    aget v0, v6, v0

    .line 39
    .line 40
    if-eq v0, v1, :cond_9

    .line 41
    .line 42
    if-eq v0, v5, :cond_8

    .line 43
    .line 44
    if-eq v0, v4, :cond_4

    .line 45
    .line 46
    if-ne v0, v3, :cond_3

    .line 47
    .line 48
    move-object v0, v2

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    new-instance p2, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string p3, "Do not know how to construct standard type id resolver for idType: "

    .line 55
    .line 56
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, p0, Lwd/i;->a:Lhd/A$b;

    .line 60
    .line 61
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p1

    .line 72
    :cond_4
    new-instance v0, Ljava/util/HashMap;

    .line 73
    .line 74
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 75
    .line 76
    .line 77
    if-eqz p3, :cond_7

    .line 78
    .line 79
    invoke-interface {p3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_7

    .line 88
    .line 89
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    check-cast v6, Lvd/a;

    .line 94
    .line 95
    iget-object v7, v6, Lvd/a;->a:Ljava/lang/Class;

    .line 96
    .line 97
    iget-object v6, v6, Lvd/a;->c:Ljava/lang/String;

    .line 98
    .line 99
    if-eqz v6, :cond_5

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_5
    invoke-virtual {v7}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    const/16 v8, 0x2e

    .line 107
    .line 108
    invoke-virtual {v6, v8}, Ljava/lang/String;->lastIndexOf(I)I

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    if-gez v8, :cond_6

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_6
    add-int/lit8 v8, v8, 0x1

    .line 116
    .line 117
    invoke-virtual {v6, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    :goto_2
    invoke-virtual {v7}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    invoke-virtual {v0, v7, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_7
    new-instance p3, Lwd/k;

    .line 130
    .line 131
    invoke-direct {p3, p1, p2, v0, v2}, Lwd/k;-><init>(Lod/u;Lod/g;Ljava/util/AbstractMap;Ljava/util/HashMap;)V

    .line 132
    .line 133
    .line 134
    move-object v0, p3

    .line 135
    goto :goto_3

    .line 136
    :cond_8
    new-instance v0, Lwd/g;

    .line 137
    .line 138
    iget-object p1, p1, Lqd/f;->b:Lqd/a;

    .line 139
    .line 140
    iget-object p1, p1, Lqd/a;->c:LAd/n;

    .line 141
    .line 142
    invoke-direct {v0, p2, p1}, Lwd/g;-><init>(Lod/g;LAd/n;)V

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_9
    new-instance v0, Lwd/f;

    .line 147
    .line 148
    iget-object p1, p1, Lqd/f;->b:Lqd/a;

    .line 149
    .line 150
    iget-object p1, p1, Lqd/a;->c:LAd/n;

    .line 151
    .line 152
    invoke-direct {v0, p2, p1}, Lwd/j;-><init>(Lod/g;LAd/n;)V

    .line 153
    .line 154
    .line 155
    :goto_3
    sget-object p1, Lwd/i$a;->a:[I

    .line 156
    .line 157
    iget-object p2, p0, Lwd/i;->b:Lhd/A$a;

    .line 158
    .line 159
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 160
    .line 161
    .line 162
    move-result p2

    .line 163
    aget p1, p1, p2

    .line 164
    .line 165
    if-eq p1, v1, :cond_e

    .line 166
    .line 167
    if-eq p1, v5, :cond_d

    .line 168
    .line 169
    if-eq p1, v4, :cond_c

    .line 170
    .line 171
    if-eq p1, v3, :cond_b

    .line 172
    .line 173
    const/4 p2, 0x5

    .line 174
    if-ne p1, p2, :cond_a

    .line 175
    .line 176
    new-instance p1, Lwd/b;

    .line 177
    .line 178
    iget-object p0, p0, Lwd/i;->c:Ljava/lang/String;

    .line 179
    .line 180
    invoke-direct {p1, v0, v2, p0}, Lwd/d;-><init>(Lvd/b;Lod/c;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    return-object p1

    .line 184
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 185
    .line 186
    new-instance p2, Ljava/lang/StringBuilder;

    .line 187
    .line 188
    const-string p3, "Do not know how to construct standard type serializer for inclusion type: "

    .line 189
    .line 190
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    iget-object p0, p0, Lwd/i;->b:Lhd/A$a;

    .line 194
    .line 195
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw p1

    .line 206
    :cond_b
    new-instance p1, Lwd/c;

    .line 207
    .line 208
    iget-object p0, p0, Lwd/i;->c:Ljava/lang/String;

    .line 209
    .line 210
    invoke-direct {p1, v0, v2, p0}, Lwd/c;-><init>(Lvd/b;Lod/c;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    return-object p1

    .line 214
    :cond_c
    new-instance p0, Lwd/e;

    .line 215
    .line 216
    invoke-direct {p0, v0, v2}, Lwd/l;-><init>(Lvd/b;Lod/c;)V

    .line 217
    .line 218
    .line 219
    return-object p0

    .line 220
    :cond_d
    new-instance p1, Lwd/d;

    .line 221
    .line 222
    iget-object p0, p0, Lwd/i;->c:Ljava/lang/String;

    .line 223
    .line 224
    invoke-direct {p1, v0, v2, p0}, Lwd/d;-><init>(Lvd/b;Lod/c;Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    return-object p1

    .line 228
    :cond_e
    new-instance p0, Lwd/a;

    .line 229
    .line 230
    invoke-direct {p0, v0, v2}, Lwd/l;-><init>(Lvd/b;Lod/c;)V

    .line 231
    .line 232
    .line 233
    return-object p0

    .line 234
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 235
    .line 236
    const-string p1, "Cannot build, \'init()\' not yet called"

    .line 237
    .line 238
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    throw p0
.end method

.method public final b(Lhd/A$b;Lvd/b;)Lwd/i;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lwd/i;->a:Lhd/A$b;

    .line 4
    .line 5
    iput-object p2, p0, Lwd/i;->d:Lvd/b;

    .line 6
    .line 7
    invoke-virtual {p1}, Lhd/A$b;->a()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lwd/i;->c:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string p1, "idType cannot be null"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method
