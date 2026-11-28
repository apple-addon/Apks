.class public final synthetic Lׅ/kb2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic A:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic y:Lkotlin/jvm/internal/Ref$ObjectRef;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, Lׅ/kb2;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/kb2;->A:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object p2, p0, Lׅ/kb2;->x:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object p3, p0, Lׅ/kb2;->y:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object p4, p0, Lׅ/kb2;->X:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lokio/BufferedSource;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lׅ/kb2;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/kb2;->A:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object p2, p0, Lׅ/kb2;->X:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/kb2;->x:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object p4, p0, Lׅ/kb2;->y:Lkotlin/jvm/internal/Ref$ObjectRef;

    return-void
.end method

.method public synthetic constructor <init>(Lokio/BufferedSource;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;)V
    .locals 1

    .line 3
    const/4 v0, 0x0

    iput v0, p0, Lׅ/kb2;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/kb2;->X:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/kb2;->A:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object p3, p0, Lׅ/kb2;->x:Lkotlin/jvm/internal/Ref$ObjectRef;

    iput-object p4, p0, Lׅ/kb2;->y:Lkotlin/jvm/internal/Ref$ObjectRef;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, Lׅ/kb2;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/String;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/kb2;->A:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 11
    .line 12
    iput-object p1, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object p1, p0, Lׅ/kb2;->x:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 15
    .line 16
    iput-object p2, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 17
    .line 18
    iget-object p1, p0, Lׅ/kb2;->y:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 19
    .line 20
    iget-object p2, p0, Lׅ/kb2;->X:Ljava/lang/Object;

    .line 21
    .line 22
    iput-object p2, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 23
    .line 24
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_0
    iget-object v0, p0, Lׅ/kb2;->X:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lokio/BufferedSource;

    .line 30
    .line 31
    check-cast p1, Ljava/lang/Integer;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    check-cast p2, Ljava/lang/Long;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 40
    .line 41
    .line 42
    move-result-wide v1

    .line 43
    const/4 p2, 0x1

    .line 44
    if-ne p1, p2, :cond_2

    .line 45
    .line 46
    iget-object p1, p0, Lׅ/kb2;->A:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 47
    .line 48
    iget-object p2, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 49
    .line 50
    if-nez p2, :cond_1

    .line 51
    .line 52
    const-wide/16 v3, 0x18

    .line 53
    .line 54
    cmp-long p2, v1, v3

    .line 55
    .line 56
    if-nez p2, :cond_0

    .line 57
    .line 58
    invoke-interface {v0}, Lokio/BufferedSource;->readLongLe()J

    .line 59
    .line 60
    .line 61
    move-result-wide v1

    .line 62
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    iput-object p2, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 67
    .line 68
    invoke-interface {v0}, Lokio/BufferedSource;->readLongLe()J

    .line 69
    .line 70
    .line 71
    move-result-wide p1

    .line 72
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget-object p2, p0, Lׅ/kb2;->x:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 77
    .line 78
    iput-object p1, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 79
    .line 80
    invoke-interface {v0}, Lokio/BufferedSource;->readLongLe()J

    .line 81
    .line 82
    .line 83
    move-result-wide p1

    .line 84
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iget-object p2, p0, Lׅ/kb2;->y:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 89
    .line 90
    iput-object p1, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 94
    .line 95
    const-string p2, "bad zip: NTFS extra attribute tag 0x0001 size != 24"

    .line 96
    .line 97
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw p1

    .line 101
    :cond_1
    new-instance p1, Ljava/io/IOException;

    .line 102
    .line 103
    const-string p2, "bad zip: NTFS extra attribute tag 0x0001 repeated"

    .line 104
    .line 105
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw p1

    .line 109
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 110
    .line 111
    return-object p1

    .line 112
    :pswitch_1
    iget-object v0, p0, Lׅ/kb2;->X:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v0, Lokio/BufferedSource;

    .line 115
    .line 116
    check-cast p1, Ljava/lang/Integer;

    .line 117
    .line 118
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    check-cast p2, Ljava/lang/Long;

    .line 123
    .line 124
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 125
    .line 126
    .line 127
    move-result-wide v1

    .line 128
    const/16 p2, 0x5455

    .line 129
    .line 130
    if-ne p1, p2, :cond_d

    .line 131
    .line 132
    const-string p1, "bad zip: extended timestamp extra too short"

    .line 133
    .line 134
    const-wide/16 v3, 0x1

    .line 135
    .line 136
    cmp-long p2, v1, v3

    .line 137
    .line 138
    if-ltz p2, :cond_c

    .line 139
    .line 140
    invoke-interface {v0}, Lokio/BufferedSource;->readByte()B

    .line 141
    .line 142
    .line 143
    move-result p2

    .line 144
    and-int/lit8 v5, p2, 0x1

    .line 145
    .line 146
    const/4 v6, 0x0

    .line 147
    const/4 v7, 0x1

    .line 148
    if-ne v5, v7, :cond_3

    .line 149
    .line 150
    const/4 v5, 0x1

    .line 151
    goto :goto_1

    .line 152
    :cond_3
    const/4 v5, 0x0

    .line 153
    :goto_1
    and-int/lit8 v8, p2, 0x2

    .line 154
    .line 155
    const/4 v9, 0x2

    .line 156
    if-ne v8, v9, :cond_4

    .line 157
    .line 158
    const/4 v8, 0x1

    .line 159
    goto :goto_2

    .line 160
    :cond_4
    const/4 v8, 0x0

    .line 161
    :goto_2
    const/4 v9, 0x4

    .line 162
    and-int/2addr p2, v9

    .line 163
    if-ne p2, v9, :cond_5

    .line 164
    .line 165
    const/4 v6, 0x1

    .line 166
    :cond_5
    if-eqz v5, :cond_6

    .line 167
    .line 168
    const-wide/16 v3, 0x5

    .line 169
    .line 170
    :cond_6
    const-wide/16 v9, 0x4

    .line 171
    .line 172
    if-eqz v8, :cond_7

    .line 173
    .line 174
    add-long/2addr v3, v9

    .line 175
    :cond_7
    if-eqz v6, :cond_8

    .line 176
    .line 177
    add-long/2addr v3, v9

    .line 178
    :cond_8
    cmp-long p2, v1, v3

    .line 179
    .line 180
    if-ltz p2, :cond_b

    .line 181
    .line 182
    if-eqz v5, :cond_9

    .line 183
    .line 184
    invoke-interface {v0}, Lokio/BufferedSource;->readIntLe()I

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    iget-object p2, p0, Lׅ/kb2;->A:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 193
    .line 194
    iput-object p1, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 195
    .line 196
    :cond_9
    if-eqz v8, :cond_a

    .line 197
    .line 198
    invoke-interface {v0}, Lokio/BufferedSource;->readIntLe()I

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    iget-object p2, p0, Lׅ/kb2;->x:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 207
    .line 208
    iput-object p1, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 209
    .line 210
    :cond_a
    if-eqz v6, :cond_d

    .line 211
    .line 212
    invoke-interface {v0}, Lokio/BufferedSource;->readIntLe()I

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    iget-object p2, p0, Lׅ/kb2;->y:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 221
    .line 222
    iput-object p1, p2, Lkotlin/jvm/internal/Ref$ObjectRef;->element:Ljava/lang/Object;

    .line 223
    .line 224
    goto :goto_3

    .line 225
    :cond_b
    new-instance p2, Ljava/io/IOException;

    .line 226
    .line 227
    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    throw p2

    .line 231
    :cond_c
    new-instance p2, Ljava/io/IOException;

    .line 232
    .line 233
    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    throw p2

    .line 237
    :cond_d
    :goto_3
    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    .line 238
    .line 239
    return-object p1

    .line 240
    nop

    .line 241
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
