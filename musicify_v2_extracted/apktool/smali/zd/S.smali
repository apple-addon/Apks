.class public abstract Lzd/S;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lzd/S$c;,
        Lzd/S$d;,
        Lzd/S$b;,
        Lzd/S$a;
    }
.end annotation


# static fields
.field public static final a:Lzd/S$d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lzd/Q;

    .line 2
    .line 3
    const-class v1, Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lzd/S$d;

    .line 9
    .line 10
    const-class v1, Ljava/lang/String;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v0, v2, v1}, Lzd/U;-><init>(ILjava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lzd/S;->a:Lzd/S$d;

    .line 17
    .line 18
    return-void
.end method

.method public static a(Ljava/lang/Class;Z)Lzd/U;
    .locals 3

    .line 1
    if-eqz p0, :cond_15

    .line 2
    .line 3
    const-class v0, Ljava/lang/Object;

    .line 4
    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    const-class v0, Ljava/lang/String;

    .line 10
    .line 11
    if-ne p0, v0, :cond_1

    .line 12
    .line 13
    sget-object p0, Lzd/S;->a:Lzd/S$d;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const-class v1, Ljava/lang/Long;

    .line 21
    .line 22
    const-class v2, Ljava/lang/Integer;

    .line 23
    .line 24
    if-eqz v0, :cond_a

    .line 25
    .line 26
    sget-object v0, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 27
    .line 28
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 29
    .line 30
    if-ne p0, v0, :cond_2

    .line 31
    .line 32
    move-object p0, v2

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    sget-object v0, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 35
    .line 36
    if-ne p0, v0, :cond_3

    .line 37
    .line 38
    move-object p0, v1

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 41
    .line 42
    if-ne p0, v0, :cond_4

    .line 43
    .line 44
    const-class p0, Ljava/lang/Boolean;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_4
    sget-object v0, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 48
    .line 49
    if-ne p0, v0, :cond_5

    .line 50
    .line 51
    const-class p0, Ljava/lang/Double;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_5
    sget-object v0, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 55
    .line 56
    if-ne p0, v0, :cond_6

    .line 57
    .line 58
    const-class p0, Ljava/lang/Float;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_6
    sget-object v0, Ljava/lang/Byte;->TYPE:Ljava/lang/Class;

    .line 62
    .line 63
    if-ne p0, v0, :cond_7

    .line 64
    .line 65
    const-class p0, Ljava/lang/Byte;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_7
    sget-object v0, Ljava/lang/Short;->TYPE:Ljava/lang/Class;

    .line 69
    .line 70
    if-ne p0, v0, :cond_8

    .line 71
    .line 72
    const-class p0, Ljava/lang/Short;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_8
    sget-object v0, Ljava/lang/Character;->TYPE:Ljava/lang/Class;

    .line 76
    .line 77
    if-ne p0, v0, :cond_9

    .line 78
    .line 79
    const-class p0, Ljava/lang/Character;

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 83
    .line 84
    new-instance v0, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    const-string v1, "Class "

    .line 87
    .line 88
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string p0, " is not a primitive type"

    .line 99
    .line 100
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw p1

    .line 111
    :cond_a
    :goto_0
    if-ne p0, v2, :cond_b

    .line 112
    .line 113
    new-instance p1, Lzd/S$a;

    .line 114
    .line 115
    const/4 v0, 0x5

    .line 116
    invoke-direct {p1, v0, p0}, Lzd/S$a;-><init>(ILjava/lang/Class;)V

    .line 117
    .line 118
    .line 119
    return-object p1

    .line 120
    :cond_b
    if-ne p0, v1, :cond_c

    .line 121
    .line 122
    new-instance p1, Lzd/S$a;

    .line 123
    .line 124
    const/4 v0, 0x6

    .line 125
    invoke-direct {p1, v0, p0}, Lzd/S$a;-><init>(ILjava/lang/Class;)V

    .line 126
    .line 127
    .line 128
    return-object p1

    .line 129
    :cond_c
    invoke-virtual {p0}, Ljava/lang/Class;->isPrimitive()Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    const/16 v1, 0x8

    .line 134
    .line 135
    if-nez v0, :cond_14

    .line 136
    .line 137
    const-class v0, Ljava/lang/Number;

    .line 138
    .line 139
    invoke-virtual {v0, p0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 140
    .line 141
    .line 142
    move-result v0

    .line 143
    if-eqz v0, :cond_d

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_d
    const-class v0, Ljava/lang/Class;

    .line 147
    .line 148
    if-ne p0, v0, :cond_e

    .line 149
    .line 150
    new-instance p1, Lzd/S$a;

    .line 151
    .line 152
    const/4 v0, 0x3

    .line 153
    invoke-direct {p1, v0, p0}, Lzd/S$a;-><init>(ILjava/lang/Class;)V

    .line 154
    .line 155
    .line 156
    return-object p1

    .line 157
    :cond_e
    const-class v0, Ljava/util/Date;

    .line 158
    .line 159
    invoke-virtual {v0, p0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_f

    .line 164
    .line 165
    new-instance p1, Lzd/S$a;

    .line 166
    .line 167
    const/4 v0, 0x1

    .line 168
    invoke-direct {p1, v0, p0}, Lzd/S$a;-><init>(ILjava/lang/Class;)V

    .line 169
    .line 170
    .line 171
    return-object p1

    .line 172
    :cond_f
    const-class v0, Ljava/util/Calendar;

    .line 173
    .line 174
    invoke-virtual {v0, p0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-eqz v0, :cond_10

    .line 179
    .line 180
    new-instance p1, Lzd/S$a;

    .line 181
    .line 182
    const/4 v0, 0x2

    .line 183
    invoke-direct {p1, v0, p0}, Lzd/S$a;-><init>(ILjava/lang/Class;)V

    .line 184
    .line 185
    .line 186
    return-object p1

    .line 187
    :cond_10
    const-class v0, Ljava/util/UUID;

    .line 188
    .line 189
    if-ne p0, v0, :cond_11

    .line 190
    .line 191
    new-instance p1, Lzd/S$a;

    .line 192
    .line 193
    invoke-direct {p1, v1, p0}, Lzd/S$a;-><init>(ILjava/lang/Class;)V

    .line 194
    .line 195
    .line 196
    return-object p1

    .line 197
    :cond_11
    const-class v0, [B

    .line 198
    .line 199
    if-ne p0, v0, :cond_12

    .line 200
    .line 201
    new-instance p1, Lzd/S$a;

    .line 202
    .line 203
    const/4 v0, 0x7

    .line 204
    invoke-direct {p1, v0, p0}, Lzd/S$a;-><init>(ILjava/lang/Class;)V

    .line 205
    .line 206
    .line 207
    return-object p1

    .line 208
    :cond_12
    if-eqz p1, :cond_13

    .line 209
    .line 210
    new-instance p1, Lzd/S$a;

    .line 211
    .line 212
    invoke-direct {p1, v1, p0}, Lzd/S$a;-><init>(ILjava/lang/Class;)V

    .line 213
    .line 214
    .line 215
    return-object p1

    .line 216
    :cond_13
    const/4 p0, 0x0

    .line 217
    return-object p0

    .line 218
    :cond_14
    :goto_1
    new-instance p1, Lzd/S$a;

    .line 219
    .line 220
    invoke-direct {p1, v1, p0}, Lzd/S$a;-><init>(ILjava/lang/Class;)V

    .line 221
    .line 222
    .line 223
    return-object p1

    .line 224
    :cond_15
    :goto_2
    new-instance p0, Lzd/S$b;

    .line 225
    .line 226
    invoke-direct {p0}, Lzd/S$b;-><init>()V

    .line 227
    .line 228
    .line 229
    return-object p0
.end method
