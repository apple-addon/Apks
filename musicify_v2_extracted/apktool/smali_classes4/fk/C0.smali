.class public final Lfk/C0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "LIj/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lfk/C0;

.field public static final b:Lfk/g0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lfk/C0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfk/C0;->a:Lfk/C0;

    .line 7
    .line 8
    new-instance v0, Lfk/g0;

    .line 9
    .line 10
    const-string v1, "kotlin.uuid.Uuid"

    .line 11
    .line 12
    sget-object v2, Ldk/d$i;->a:Ldk/d$i;

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Lfk/g0;-><init>(Ljava/lang/String;Ldk/d;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lfk/C0;->b:Lfk/g0;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final deserialize(Lek/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    const-string v0, "decoder"

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v1}, Lek/c;->p0()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "uuidString"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    sget-object v2, LIj/a;->c:LIj/a;

    .line 22
    .line 23
    const/16 v3, 0x20

    .line 24
    .line 25
    const/16 v4, 0x10

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    const-wide/16 v6, 0x0

    .line 29
    .line 30
    if-eq v1, v3, :cond_3

    .line 31
    .line 32
    const/16 v8, 0x24

    .line 33
    .line 34
    if-eq v1, v8, :cond_1

    .line 35
    .line 36
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 37
    .line 38
    new-instance v2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v3, "Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \""

    .line 41
    .line 42
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    const/16 v4, 0x40

    .line 50
    .line 51
    if-gt v3, v4, :cond_0

    .line 52
    .line 53
    move-object v3, v0

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {v0, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    const-string v4, "substring(...)"

    .line 60
    .line 61
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-string v4, "..."

    .line 65
    .line 66
    invoke-virtual {v3, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    :goto_0
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v3, "\" of length "

    .line 74
    .line 75
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw v1

    .line 93
    :cond_1
    const/16 v1, 0x8

    .line 94
    .line 95
    invoke-static {v5, v1, v0}, LGj/d;->d(IILjava/lang/String;)J

    .line 96
    .line 97
    .line 98
    move-result-wide v9

    .line 99
    invoke-static {v1, v0}, LIj/b;->d(ILjava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const/16 v1, 0x9

    .line 103
    .line 104
    const/16 v5, 0xd

    .line 105
    .line 106
    invoke-static {v1, v5, v0}, LGj/d;->d(IILjava/lang/String;)J

    .line 107
    .line 108
    .line 109
    move-result-wide v11

    .line 110
    invoke-static {v5, v0}, LIj/b;->d(ILjava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const/16 v1, 0xe

    .line 114
    .line 115
    const/16 v5, 0x12

    .line 116
    .line 117
    invoke-static {v1, v5, v0}, LGj/d;->d(IILjava/lang/String;)J

    .line 118
    .line 119
    .line 120
    move-result-wide v13

    .line 121
    invoke-static {v5, v0}, LIj/b;->d(ILjava/lang/String;)V

    .line 122
    .line 123
    .line 124
    const/16 v1, 0x13

    .line 125
    .line 126
    const/16 v5, 0x17

    .line 127
    .line 128
    invoke-static {v1, v5, v0}, LGj/d;->d(IILjava/lang/String;)J

    .line 129
    .line 130
    .line 131
    move-result-wide v15

    .line 132
    invoke-static {v5, v0}, LIj/b;->d(ILjava/lang/String;)V

    .line 133
    .line 134
    .line 135
    const/16 v1, 0x18

    .line 136
    .line 137
    invoke-static {v1, v8, v0}, LGj/d;->d(IILjava/lang/String;)J

    .line 138
    .line 139
    .line 140
    move-result-wide v0

    .line 141
    shl-long v8, v9, v3

    .line 142
    .line 143
    shl-long v3, v11, v4

    .line 144
    .line 145
    or-long/2addr v3, v8

    .line 146
    or-long/2addr v3, v13

    .line 147
    const/16 v5, 0x30

    .line 148
    .line 149
    shl-long v8, v15, v5

    .line 150
    .line 151
    or-long/2addr v0, v8

    .line 152
    cmp-long v5, v3, v6

    .line 153
    .line 154
    if-nez v5, :cond_2

    .line 155
    .line 156
    cmp-long v5, v0, v6

    .line 157
    .line 158
    if-nez v5, :cond_2

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_2
    new-instance v2, LIj/a;

    .line 162
    .line 163
    invoke-direct {v2, v3, v4, v0, v1}, LIj/a;-><init>(JJ)V

    .line 164
    .line 165
    .line 166
    return-object v2

    .line 167
    :cond_3
    invoke-static {v5, v4, v0}, LGj/d;->d(IILjava/lang/String;)J

    .line 168
    .line 169
    .line 170
    move-result-wide v8

    .line 171
    invoke-static {v4, v3, v0}, LGj/d;->d(IILjava/lang/String;)J

    .line 172
    .line 173
    .line 174
    move-result-wide v0

    .line 175
    cmp-long v3, v8, v6

    .line 176
    .line 177
    if-nez v3, :cond_4

    .line 178
    .line 179
    cmp-long v3, v0, v6

    .line 180
    .line 181
    if-nez v3, :cond_4

    .line 182
    .line 183
    :goto_1
    return-object v2

    .line 184
    :cond_4
    new-instance v2, LIj/a;

    .line 185
    .line 186
    invoke-direct {v2, v8, v9, v0, v1}, LIj/a;-><init>(JJ)V

    .line 187
    .line 188
    .line 189
    return-object v2
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lfk/C0;->b:Lfk/g0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, LIj/a;

    .line 2
    .line 3
    const-string p0, "encoder"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "value"

    .line 9
    .line 10
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, LIj/a;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p1, p0}, Lek/d;->D0(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
