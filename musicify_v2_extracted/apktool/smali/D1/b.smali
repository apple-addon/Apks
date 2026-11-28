.class public final LD1/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/Q;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LD1/b;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LUj/A;)V
    .locals 0

    const/4 p1, 0x3

    iput p1, p0, LD1/b;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final b(Landroid/graphics/Typeface;)LD1/s;
    .locals 1

    .line 1
    new-instance v0, LE8/d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LE8/d;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, LD1/s;

    .line 7
    .line 8
    invoke-direct {p0, v0}, LD1/s;-><init>(LE8/d;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public static final c(ILjava/lang/StringBuilder;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge v0, p0, :cond_1

    .line 3
    .line 4
    const-string v1, "?"

    .line 5
    .line 6
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    add-int/lit8 v1, p0, -0x1

    .line 10
    .line 11
    if-ge v0, v1, :cond_0

    .line 12
    .line 13
    const-string v1, ","

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-void
.end method

.method public static final d(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/Long;Lcom/apple/android/music/mediaapi/models/internals/Meta;Ljava/util/Map;)Lp9/b;
    .locals 8

    .line 1
    const-string v0, "urlQueryParams"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    :try_start_0
    new-instance v1, Lp9/b;

    .line 8
    .line 9
    invoke-direct {v1}, Lp9/b;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iput-object v2, v1, Lp9/b;->a:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iput-object v2, v1, Lp9/b;->b:Ljava/lang/String;

    .line 29
    .line 30
    instance-of v2, p0, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 31
    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    move-object v2, p0

    .line 35
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object v2, v0

    .line 39
    :goto_0
    if-eqz v2, :cond_1

    .line 40
    .line 41
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Recommendation;->getParentId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    :cond_1
    const-string v2, ""

    .line 48
    .line 49
    :cond_2
    iput-object v2, v1, Lp9/b;->c:Ljava/lang/String;

    .line 50
    .line 51
    iput p1, v1, Lp9/b;->d:I

    .line 52
    .line 53
    invoke-virtual {p4}, Ljava/lang/Object;->hashCode()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    iput p1, v1, Lp9/b;->e:I

    .line 58
    .line 59
    move-object p1, p0

    .line 60
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Recommendation;

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 63
    .line 64
    .line 65
    move-result-object p4

    .line 66
    if-eqz p4, :cond_3

    .line 67
    .line 68
    invoke-virtual {p4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getNextUpdateDate()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    move-object p4, v0

    .line 74
    :goto_1
    const-wide/16 v2, 0x3c

    .line 75
    .line 76
    if-eqz p4, :cond_4

    .line 77
    .line 78
    :try_start_1
    new-instance v4, Ljava/text/SimpleDateFormat;

    .line 79
    .line 80
    const-string v5, "yyyy-MM-dd\'T\'HH:mm:ss\'Z\'"

    .line 81
    .line 82
    invoke-direct {v4, v5}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4, p4}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    .line 86
    .line 87
    .line 88
    move-result-object p4

    .line 89
    invoke-virtual {p4}, Ljava/util/Date;->getTime()J

    .line 90
    .line 91
    .line 92
    move-result-wide v4

    .line 93
    const/16 p4, 0x3e8

    .line 94
    .line 95
    int-to-long v6, p4

    .line 96
    div-long/2addr v4, v6

    .line 97
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    invoke-static {}, LC9/G;->e()J

    .line 101
    .line 102
    .line 103
    invoke-static {}, LC9/G;->e()J

    .line 104
    .line 105
    .line 106
    move-result-wide v6
    :try_end_1
    .catch Ljava/text/ParseException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 107
    sub-long/2addr v4, v6

    .line 108
    goto :goto_2

    .line 109
    :catch_0
    move-exception p1

    .line 110
    :try_start_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    :cond_4
    move-wide v4, v2

    .line 114
    :goto_2
    invoke-static {}, LC9/G;->e()J

    .line 115
    .line 116
    .line 117
    move-result-wide v6

    .line 118
    add-long/2addr v4, v6

    .line 119
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iput-object p1, v1, Lp9/b;->f:Ljava/lang/Long;

    .line 124
    .line 125
    if-eqz p2, :cond_5

    .line 126
    .line 127
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 128
    .line 129
    .line 130
    move-result-wide v2

    .line 131
    :cond_5
    invoke-static {}, LC9/G;->e()J

    .line 132
    .line 133
    .line 134
    move-result-wide p1

    .line 135
    add-long/2addr v2, p1

    .line 136
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    iput-object p1, v1, Lp9/b;->g:Ljava/lang/Long;

    .line 141
    .line 142
    sget-object p1, Lx9/a2;->a:Lgk/r;

    .line 143
    .line 144
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    sget-object p2, Lcom/apple/android/music/mediaapi/models/internals/Meta;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;

    .line 148
    .line 149
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;->serializer()Lbk/c;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    invoke-static {p2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    invoke-virtual {p1, p2, p3}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    iput-object p1, v1, Lp9/b;->h:Ljava/lang/String;

    .line 162
    .line 163
    invoke-static {p0}, Lx9/a2;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    iput-object p0, v1, Lp9/b;->i:Ljava/lang/String;

    .line 168
    .line 169
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    iput-object p0, v1, Lp9/b;->j:Ljava/lang/Integer;

    .line 178
    .line 179
    iget-object p0, v1, Lp9/b;->a:Ljava/lang/String;

    .line 180
    .line 181
    if-eqz p0, :cond_7

    .line 182
    .line 183
    iget-object p0, v1, Lp9/b;->b:Ljava/lang/String;

    .line 184
    .line 185
    if-eqz p0, :cond_6

    .line 186
    .line 187
    return-object v1

    .line 188
    :cond_6
    const-string p0, "type"

    .line 189
    .line 190
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw v0

    .line 194
    :cond_7
    const-string p0, "id"

    .line 195
    .line 196
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    throw v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 200
    :catch_1
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, LD1/b;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->h0()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    long-to-int p0, v0

    .line 19
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/I4;->b:Lcom/google/android/gms/internal/measurement/I4;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/I4;->get()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lcom/google/android/gms/internal/measurement/L4;

    .line 31
    .line 32
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/L4;->q()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
