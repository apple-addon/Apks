.class public final Lzg/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lzg/a$a;
    }
.end annotation


# static fields
.field public static final a:LCk/q0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LKg/d;

    .line 2
    .line 3
    invoke-direct {v0}, LKg/d;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lyg/a;->a:Lyg/a;

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Lyg/a;->configure(LJg/b;)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, v0, LKg/d;->d:Z

    .line 13
    .line 14
    new-instance v1, LCk/q0;

    .line 15
    .line 16
    invoke-direct {v1, v0}, LCk/q0;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lzg/a;->a:LCk/q0;

    .line 20
    .line 21
    return-void
.end method

.method public static a(Landroid/util/JsonReader;)Lyg/s;
    .locals 7

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x1

    .line 4
    new-instance v3, Lyg/s$a;

    .line 5
    .line 6
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 10
    .line 11
    .line 12
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-eqz v4, :cond_6

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    const/4 v5, -0x1

    .line 26
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    sparse-switch v6, :sswitch_data_0

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :sswitch_0
    const-string v6, "importance"

    .line 35
    .line 36
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_0

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    move v5, v0

    .line 44
    goto :goto_1

    .line 45
    :sswitch_1
    const-string v6, "file"

    .line 46
    .line 47
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    if-nez v4, :cond_1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const/4 v5, 0x3

    .line 55
    goto :goto_1

    .line 56
    :sswitch_2
    const-string v6, "pc"

    .line 57
    .line 58
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-nez v4, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    move v5, v1

    .line 66
    goto :goto_1

    .line 67
    :sswitch_3
    const-string v6, "symbol"

    .line 68
    .line 69
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    if-nez v4, :cond_3

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    move v5, v2

    .line 77
    goto :goto_1

    .line 78
    :sswitch_4
    const-string v6, "offset"

    .line 79
    .line 80
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-nez v4, :cond_4

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    const/4 v5, 0x0

    .line 88
    :goto_1
    packed-switch v5, :pswitch_data_0

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :pswitch_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextInt()I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    iput v4, v3, Lyg/s$a;->e:I

    .line 100
    .line 101
    iget-byte v4, v3, Lyg/s$a;->f:B

    .line 102
    .line 103
    or-int/2addr v4, v0

    .line 104
    int-to-byte v4, v4

    .line 105
    iput-byte v4, v3, Lyg/s$a;->f:B

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :pswitch_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    iput-object v4, v3, Lyg/s$a;->c:Ljava/lang/String;

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :pswitch_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextLong()J

    .line 116
    .line 117
    .line 118
    move-result-wide v4

    .line 119
    iput-wide v4, v3, Lyg/s$a;->a:J

    .line 120
    .line 121
    iget-byte v4, v3, Lyg/s$a;->f:B

    .line 122
    .line 123
    or-int/2addr v4, v2

    .line 124
    int-to-byte v4, v4

    .line 125
    iput-byte v4, v3, Lyg/s$a;->f:B

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :pswitch_3
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    if-eqz v4, :cond_5

    .line 133
    .line 134
    iput-object v4, v3, Lyg/s$a;->b:Ljava/lang/String;

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_5
    new-instance p0, Ljava/lang/NullPointerException;

    .line 138
    .line 139
    const-string v0, "Null symbol"

    .line 140
    .line 141
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    throw p0

    .line 145
    :pswitch_4
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextLong()J

    .line 146
    .line 147
    .line 148
    move-result-wide v4

    .line 149
    iput-wide v4, v3, Lyg/s$a;->d:J

    .line 150
    .line 151
    iget-byte v4, v3, Lyg/s$a;->f:B

    .line 152
    .line 153
    or-int/2addr v4, v1

    .line 154
    int-to-byte v4, v4

    .line 155
    iput-byte v4, v3, Lyg/s$a;->f:B

    .line 156
    .line 157
    goto/16 :goto_0

    .line 158
    .line 159
    :cond_6
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v3}, Lyg/s$a;->a()Lyg/s;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    return-object p0

    .line 167
    :sswitch_data_0
    .sparse-switch
        -0x3cc89b6d -> :sswitch_4
        -0x34e68a68 -> :sswitch_3
        0xdf3 -> :sswitch_2
        0x2ff57c -> :sswitch_1
        0x7eb2da74 -> :sswitch_0
    .end sparse-switch

    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static b(Landroid/util/JsonReader;)Lyg/e;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    move-object v1, v0

    .line 6
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-eqz v2, :cond_4

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    const-string v3, "key"

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_2

    .line 26
    .line 27
    const-string v3, "value"

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 47
    .line 48
    const-string v0, "Null value"

    .line 49
    .line 50
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    new-instance p0, Ljava/lang/NullPointerException;

    .line 62
    .line 63
    const-string v0, "Null key"

    .line 64
    .line 65
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_4
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 70
    .line 71
    .line 72
    if-eqz v0, :cond_6

    .line 73
    .line 74
    if-nez v1, :cond_5

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_5
    new-instance p0, Lyg/e;

    .line 78
    .line 79
    invoke-direct {p0, v0, v1}, Lyg/e;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    return-object p0

    .line 83
    :cond_6
    :goto_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 84
    .line 85
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 86
    .line 87
    .line 88
    if-nez v0, :cond_7

    .line 89
    .line 90
    const-string v0, " key"

    .line 91
    .line 92
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    :cond_7
    if-nez v1, :cond_8

    .line 96
    .line 97
    const-string v0, " value"

    .line 98
    .line 99
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 103
    .line 104
    const-string v1, "Missing required properties:"

    .line 105
    .line 106
    invoke-static {v1, p0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw v0
.end method

.method public static c(Landroid/util/JsonReader;)Lyg/c;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x1

    .line 6
    new-instance v4, Lyg/c$a;

    .line 7
    .line 8
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 12
    .line 13
    .line 14
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-eqz v5, :cond_a

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    const/4 v6, -0x1

    .line 28
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    sparse-switch v7, :sswitch_data_0

    .line 33
    .line 34
    .line 35
    goto/16 :goto_1

    .line 36
    .line 37
    :sswitch_0
    const-string v7, "importance"

    .line 38
    .line 39
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-nez v5, :cond_0

    .line 44
    .line 45
    goto/16 :goto_1

    .line 46
    .line 47
    :cond_0
    move v6, v0

    .line 48
    goto/16 :goto_1

    .line 49
    .line 50
    :sswitch_1
    const-string v7, "traceFile"

    .line 51
    .line 52
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-nez v5, :cond_1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    const/4 v6, 0x7

    .line 60
    goto :goto_1

    .line 61
    :sswitch_2
    const-string v7, "reasonCode"

    .line 62
    .line 63
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-nez v5, :cond_2

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    const/4 v6, 0x6

    .line 71
    goto :goto_1

    .line 72
    :sswitch_3
    const-string v7, "processName"

    .line 73
    .line 74
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-nez v5, :cond_3

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    const/4 v6, 0x5

    .line 82
    goto :goto_1

    .line 83
    :sswitch_4
    const-string v7, "timestamp"

    .line 84
    .line 85
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-nez v5, :cond_4

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_4
    move v6, v1

    .line 93
    goto :goto_1

    .line 94
    :sswitch_5
    const-string v7, "rss"

    .line 95
    .line 96
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-nez v5, :cond_5

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_5
    const/4 v6, 0x3

    .line 104
    goto :goto_1

    .line 105
    :sswitch_6
    const-string v7, "pss"

    .line 106
    .line 107
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-nez v5, :cond_6

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_6
    move v6, v2

    .line 115
    goto :goto_1

    .line 116
    :sswitch_7
    const-string v7, "pid"

    .line 117
    .line 118
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    if-nez v5, :cond_7

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_7
    move v6, v3

    .line 126
    goto :goto_1

    .line 127
    :sswitch_8
    const-string v7, "buildIdMappingForArch"

    .line 128
    .line 129
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    if-nez v5, :cond_8

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_8
    const/4 v6, 0x0

    .line 137
    :goto_1
    packed-switch v6, :pswitch_data_0

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_0

    .line 144
    .line 145
    :pswitch_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextInt()I

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    iput v5, v4, Lyg/c$a;->d:I

    .line 150
    .line 151
    iget-byte v5, v4, Lyg/c$a;->j:B

    .line 152
    .line 153
    or-int/2addr v5, v1

    .line 154
    int-to-byte v5, v5

    .line 155
    iput-byte v5, v4, Lyg/c$a;->j:B

    .line 156
    .line 157
    goto/16 :goto_0

    .line 158
    .line 159
    :pswitch_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    iput-object v5, v4, Lyg/c$a;->h:Ljava/lang/String;

    .line 164
    .line 165
    goto/16 :goto_0

    .line 166
    .line 167
    :pswitch_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextInt()I

    .line 168
    .line 169
    .line 170
    move-result v5

    .line 171
    iput v5, v4, Lyg/c$a;->c:I

    .line 172
    .line 173
    iget-byte v5, v4, Lyg/c$a;->j:B

    .line 174
    .line 175
    or-int/2addr v5, v2

    .line 176
    int-to-byte v5, v5

    .line 177
    iput-byte v5, v4, Lyg/c$a;->j:B

    .line 178
    .line 179
    goto/16 :goto_0

    .line 180
    .line 181
    :pswitch_3
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    if-eqz v5, :cond_9

    .line 186
    .line 187
    iput-object v5, v4, Lyg/c$a;->b:Ljava/lang/String;

    .line 188
    .line 189
    goto/16 :goto_0

    .line 190
    .line 191
    :cond_9
    new-instance p0, Ljava/lang/NullPointerException;

    .line 192
    .line 193
    const-string v0, "Null processName"

    .line 194
    .line 195
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p0

    .line 199
    :pswitch_4
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextLong()J

    .line 200
    .line 201
    .line 202
    move-result-wide v5

    .line 203
    iput-wide v5, v4, Lyg/c$a;->g:J

    .line 204
    .line 205
    iget-byte v5, v4, Lyg/c$a;->j:B

    .line 206
    .line 207
    or-int/lit8 v5, v5, 0x20

    .line 208
    .line 209
    int-to-byte v5, v5

    .line 210
    iput-byte v5, v4, Lyg/c$a;->j:B

    .line 211
    .line 212
    goto/16 :goto_0

    .line 213
    .line 214
    :pswitch_5
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextLong()J

    .line 215
    .line 216
    .line 217
    move-result-wide v5

    .line 218
    iput-wide v5, v4, Lyg/c$a;->f:J

    .line 219
    .line 220
    iget-byte v5, v4, Lyg/c$a;->j:B

    .line 221
    .line 222
    or-int/lit8 v5, v5, 0x10

    .line 223
    .line 224
    int-to-byte v5, v5

    .line 225
    iput-byte v5, v4, Lyg/c$a;->j:B

    .line 226
    .line 227
    goto/16 :goto_0

    .line 228
    .line 229
    :pswitch_6
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextLong()J

    .line 230
    .line 231
    .line 232
    move-result-wide v5

    .line 233
    iput-wide v5, v4, Lyg/c$a;->e:J

    .line 234
    .line 235
    iget-byte v5, v4, Lyg/c$a;->j:B

    .line 236
    .line 237
    or-int/2addr v5, v0

    .line 238
    int-to-byte v5, v5

    .line 239
    iput-byte v5, v4, Lyg/c$a;->j:B

    .line 240
    .line 241
    goto/16 :goto_0

    .line 242
    .line 243
    :pswitch_7
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextInt()I

    .line 244
    .line 245
    .line 246
    move-result v5

    .line 247
    iput v5, v4, Lyg/c$a;->a:I

    .line 248
    .line 249
    iget-byte v5, v4, Lyg/c$a;->j:B

    .line 250
    .line 251
    or-int/2addr v5, v3

    .line 252
    int-to-byte v5, v5

    .line 253
    iput-byte v5, v4, Lyg/c$a;->j:B

    .line 254
    .line 255
    goto/16 :goto_0

    .line 256
    .line 257
    :pswitch_8
    new-instance v5, LF9/f;

    .line 258
    .line 259
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 260
    .line 261
    .line 262
    invoke-static {p0, v5}, Lzg/a;->d(Landroid/util/JsonReader;Lzg/a$a;)Ljava/util/List;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    iput-object v5, v4, Lyg/c$a;->i:Ljava/util/List;

    .line 267
    .line 268
    goto/16 :goto_0

    .line 269
    .line 270
    :cond_a
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v4}, Lyg/c$a;->a()Lyg/c;

    .line 274
    .line 275
    .line 276
    move-result-object p0

    .line 277
    return-object p0

    .line 278
    nop

    .line 279
    :sswitch_data_0
    .sparse-switch
        -0x5a5f6366 -> :sswitch_8
        0x1b18b -> :sswitch_7
        0x1b2d0 -> :sswitch_6
        0x1ba52 -> :sswitch_5
        0x3492916 -> :sswitch_4
        0xc0f3d9a -> :sswitch_3
        0x2b0af251 -> :sswitch_2
        0x2b253061 -> :sswitch_1
        0x7eb2da74 -> :sswitch_0
    .end sparse-switch

    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    :pswitch_data_0
    .packed-switch 0x0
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

.method public static d(Landroid/util/JsonReader;Lzg/a$a;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/util/JsonReader;",
            "Lzg/a$a<",
            "TT;>;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginArray()V

    .line 7
    .line 8
    .line 9
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {p1, p0}, Lzg/a$a;->a(Landroid/util/JsonReader;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->endArray()V

    .line 24
    .line 25
    .line 26
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static e(Landroid/util/JsonReader;)Lyg/l;
    .locals 29
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    const/4 v8, 0x1

    .line 5
    new-instance v9, Lyg/l$a;

    .line 6
    .line 7
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/util/JsonReader;->beginObject()V

    .line 11
    .line 12
    .line 13
    :goto_0
    invoke-virtual {v0}, Landroid/util/JsonReader;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v10

    .line 17
    if-eqz v10, :cond_3b

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v10

    .line 23
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    const/4 v11, 0x0

    .line 27
    invoke-virtual {v10}, Ljava/lang/String;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v12

    .line 31
    sparse-switch v12, :sswitch_data_0

    .line 32
    .line 33
    .line 34
    :goto_1
    const/4 v10, -0x1

    .line 35
    goto :goto_2

    .line 36
    :sswitch_0
    const-string v12, "timestamp"

    .line 37
    .line 38
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v10

    .line 42
    if-nez v10, :cond_0

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_0
    const/4 v10, 0x5

    .line 46
    goto :goto_2

    .line 47
    :sswitch_1
    const-string v12, "type"

    .line 48
    .line 49
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v10

    .line 53
    if-nez v10, :cond_1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    const/4 v10, 0x4

    .line 57
    goto :goto_2

    .line 58
    :sswitch_2
    const-string v12, "log"

    .line 59
    .line 60
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v10

    .line 64
    if-nez v10, :cond_2

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    const/4 v10, 0x3

    .line 68
    goto :goto_2

    .line 69
    :sswitch_3
    const-string v12, "app"

    .line 70
    .line 71
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    if-nez v10, :cond_3

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    const/4 v10, 0x2

    .line 79
    goto :goto_2

    .line 80
    :sswitch_4
    const-string v12, "rollouts"

    .line 81
    .line 82
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    if-nez v10, :cond_4

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_4
    move v10, v8

    .line 90
    goto :goto_2

    .line 91
    :sswitch_5
    const-string v12, "device"

    .line 92
    .line 93
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v10

    .line 97
    if-nez v10, :cond_5

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_5
    const/4 v10, 0x0

    .line 101
    :goto_2
    packed-switch v10, :pswitch_data_0

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, Landroid/util/JsonReader;->skipValue()V

    .line 105
    .line 106
    .line 107
    :goto_3
    const/16 v27, 0x4

    .line 108
    .line 109
    const/16 v28, 0x2

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :pswitch_0
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextLong()J

    .line 113
    .line 114
    .line 115
    move-result-wide v10

    .line 116
    iput-wide v10, v9, Lyg/l$a;->a:J

    .line 117
    .line 118
    iget-byte v10, v9, Lyg/l$a;->g:B

    .line 119
    .line 120
    or-int/2addr v10, v8

    .line 121
    int-to-byte v10, v10

    .line 122
    iput-byte v10, v9, Lyg/l$a;->g:B

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :pswitch_1
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v10

    .line 129
    if-eqz v10, :cond_6

    .line 130
    .line 131
    iput-object v10, v9, Lyg/l$a;->b:Ljava/lang/String;

    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_6
    new-instance v0, Ljava/lang/NullPointerException;

    .line 135
    .line 136
    const-string v1, "Null type"

    .line 137
    .line 138
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    throw v0

    .line 142
    :pswitch_2
    invoke-virtual {v0}, Landroid/util/JsonReader;->beginObject()V

    .line 143
    .line 144
    .line 145
    :goto_4
    invoke-virtual {v0}, Landroid/util/JsonReader;->hasNext()Z

    .line 146
    .line 147
    .line 148
    move-result v10

    .line 149
    if-eqz v10, :cond_9

    .line 150
    .line 151
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v10

    .line 155
    const-string v12, "content"

    .line 156
    .line 157
    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v10

    .line 161
    if-eqz v10, :cond_8

    .line 162
    .line 163
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    if-eqz v10, :cond_7

    .line 168
    .line 169
    move-object v11, v10

    .line 170
    goto :goto_4

    .line 171
    :cond_7
    new-instance v0, Ljava/lang/NullPointerException;

    .line 172
    .line 173
    const-string v1, "Null content"

    .line 174
    .line 175
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw v0

    .line 179
    :cond_8
    invoke-virtual {v0}, Landroid/util/JsonReader;->skipValue()V

    .line 180
    .line 181
    .line 182
    goto :goto_4

    .line 183
    :cond_9
    invoke-virtual {v0}, Landroid/util/JsonReader;->endObject()V

    .line 184
    .line 185
    .line 186
    if-eqz v11, :cond_a

    .line 187
    .line 188
    new-instance v10, Lyg/v;

    .line 189
    .line 190
    invoke-direct {v10, v11}, Lyg/v;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    iput-object v10, v9, Lyg/l$a;->e:Lyg/F$e$d$d;

    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 197
    .line 198
    const-string v1, "Missing required properties: content"

    .line 199
    .line 200
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    throw v0

    .line 204
    :pswitch_3
    invoke-virtual {v0}, Landroid/util/JsonReader;->beginObject()V

    .line 205
    .line 206
    .line 207
    move-object v13, v11

    .line 208
    move-object v14, v13

    .line 209
    move-object v15, v14

    .line 210
    move-object/from16 v16, v15

    .line 211
    .line 212
    move-object/from16 v17, v16

    .line 213
    .line 214
    move-object/from16 v18, v17

    .line 215
    .line 216
    const/4 v10, 0x0

    .line 217
    const/16 v19, 0x0

    .line 218
    .line 219
    :goto_5
    invoke-virtual {v0}, Landroid/util/JsonReader;->hasNext()Z

    .line 220
    .line 221
    .line 222
    move-result v12

    .line 223
    const-string v2, "Missing required properties:"

    .line 224
    .line 225
    if-eqz v12, :cond_2b

    .line 226
    .line 227
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v12

    .line 231
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v12}, Ljava/lang/String;->hashCode()I

    .line 235
    .line 236
    .line 237
    move-result v20

    .line 238
    sparse-switch v20, :sswitch_data_1

    .line 239
    .line 240
    .line 241
    :goto_6
    const/4 v3, -0x1

    .line 242
    goto :goto_7

    .line 243
    :sswitch_6
    const-string v3, "currentProcessDetails"

    .line 244
    .line 245
    invoke-virtual {v12, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    if-nez v3, :cond_b

    .line 250
    .line 251
    goto :goto_6

    .line 252
    :cond_b
    move v3, v1

    .line 253
    goto :goto_7

    .line 254
    :sswitch_7
    const-string v3, "uiOrientation"

    .line 255
    .line 256
    invoke-virtual {v12, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    if-nez v3, :cond_c

    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_c
    const/4 v3, 0x5

    .line 264
    goto :goto_7

    .line 265
    :sswitch_8
    const-string v3, "customAttributes"

    .line 266
    .line 267
    invoke-virtual {v12, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v3

    .line 271
    if-nez v3, :cond_d

    .line 272
    .line 273
    goto :goto_6

    .line 274
    :cond_d
    const/4 v3, 0x4

    .line 275
    goto :goto_7

    .line 276
    :sswitch_9
    const-string v3, "internalKeys"

    .line 277
    .line 278
    invoke-virtual {v12, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v3

    .line 282
    if-nez v3, :cond_e

    .line 283
    .line 284
    goto :goto_6

    .line 285
    :cond_e
    const/4 v3, 0x3

    .line 286
    goto :goto_7

    .line 287
    :sswitch_a
    const-string v3, "execution"

    .line 288
    .line 289
    invoke-virtual {v12, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v3

    .line 293
    if-nez v3, :cond_f

    .line 294
    .line 295
    goto :goto_6

    .line 296
    :cond_f
    const/4 v3, 0x2

    .line 297
    goto :goto_7

    .line 298
    :sswitch_b
    const-string v3, "background"

    .line 299
    .line 300
    invoke-virtual {v12, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    if-nez v3, :cond_10

    .line 305
    .line 306
    goto :goto_6

    .line 307
    :cond_10
    move v3, v8

    .line 308
    goto :goto_7

    .line 309
    :sswitch_c
    const-string v3, "appProcessDetails"

    .line 310
    .line 311
    invoke-virtual {v12, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v3

    .line 315
    if-nez v3, :cond_11

    .line 316
    .line 317
    goto :goto_6

    .line 318
    :cond_11
    const/4 v3, 0x0

    .line 319
    :goto_7
    packed-switch v3, :pswitch_data_1

    .line 320
    .line 321
    .line 322
    invoke-virtual {v0}, Landroid/util/JsonReader;->skipValue()V

    .line 323
    .line 324
    .line 325
    :goto_8
    const/16 v27, 0x4

    .line 326
    .line 327
    const/16 v28, 0x2

    .line 328
    .line 329
    goto :goto_5

    .line 330
    :pswitch_4
    invoke-static {v0}, Lzg/a;->g(Landroid/util/JsonReader;)Lyg/t;

    .line 331
    .line 332
    .line 333
    move-result-object v17

    .line 334
    goto :goto_8

    .line 335
    :pswitch_5
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextInt()I

    .line 336
    .line 337
    .line 338
    move-result v19

    .line 339
    int-to-byte v10, v8

    .line 340
    goto :goto_8

    .line 341
    :pswitch_6
    new-instance v2, Ljava/util/ArrayList;

    .line 342
    .line 343
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v0}, Landroid/util/JsonReader;->beginArray()V

    .line 347
    .line 348
    .line 349
    :goto_9
    invoke-virtual {v0}, Landroid/util/JsonReader;->hasNext()Z

    .line 350
    .line 351
    .line 352
    move-result v3

    .line 353
    if-eqz v3, :cond_12

    .line 354
    .line 355
    invoke-static {v0}, Lzg/a;->b(Landroid/util/JsonReader;)Lyg/e;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 360
    .line 361
    .line 362
    goto :goto_9

    .line 363
    :cond_12
    invoke-virtual {v0}, Landroid/util/JsonReader;->endArray()V

    .line 364
    .line 365
    .line 366
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 367
    .line 368
    .line 369
    move-result-object v14

    .line 370
    goto :goto_8

    .line 371
    :pswitch_7
    new-instance v2, Ljava/util/ArrayList;

    .line 372
    .line 373
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v0}, Landroid/util/JsonReader;->beginArray()V

    .line 377
    .line 378
    .line 379
    :goto_a
    invoke-virtual {v0}, Landroid/util/JsonReader;->hasNext()Z

    .line 380
    .line 381
    .line 382
    move-result v3

    .line 383
    if-eqz v3, :cond_13

    .line 384
    .line 385
    invoke-static {v0}, Lzg/a;->b(Landroid/util/JsonReader;)Lyg/e;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    goto :goto_a

    .line 393
    :cond_13
    invoke-virtual {v0}, Landroid/util/JsonReader;->endArray()V

    .line 394
    .line 395
    .line 396
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 397
    .line 398
    .line 399
    move-result-object v15

    .line 400
    goto :goto_8

    .line 401
    :pswitch_8
    invoke-virtual {v0}, Landroid/util/JsonReader;->beginObject()V

    .line 402
    .line 403
    .line 404
    move-object/from16 v22, v11

    .line 405
    .line 406
    move-object/from16 v23, v22

    .line 407
    .line 408
    move-object/from16 v24, v23

    .line 409
    .line 410
    move-object/from16 v25, v24

    .line 411
    .line 412
    move-object/from16 v26, v25

    .line 413
    .line 414
    :goto_b
    invoke-virtual {v0}, Landroid/util/JsonReader;->hasNext()Z

    .line 415
    .line 416
    .line 417
    move-result v3

    .line 418
    if-eqz v3, :cond_25

    .line 419
    .line 420
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v3

    .line 424
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 425
    .line 426
    .line 427
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 428
    .line 429
    .line 430
    move-result v12

    .line 431
    sparse-switch v12, :sswitch_data_2

    .line 432
    .line 433
    .line 434
    :goto_c
    const/4 v3, -0x1

    .line 435
    goto :goto_d

    .line 436
    :sswitch_d
    const-string v12, "exception"

    .line 437
    .line 438
    invoke-virtual {v3, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    move-result v3

    .line 442
    if-nez v3, :cond_14

    .line 443
    .line 444
    goto :goto_c

    .line 445
    :cond_14
    const/4 v3, 0x4

    .line 446
    goto :goto_d

    .line 447
    :sswitch_e
    const-string v12, "binaries"

    .line 448
    .line 449
    invoke-virtual {v3, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    move-result v3

    .line 453
    if-nez v3, :cond_15

    .line 454
    .line 455
    goto :goto_c

    .line 456
    :cond_15
    const/4 v3, 0x3

    .line 457
    goto :goto_d

    .line 458
    :sswitch_f
    const-string v12, "signal"

    .line 459
    .line 460
    invoke-virtual {v3, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 461
    .line 462
    .line 463
    move-result v3

    .line 464
    if-nez v3, :cond_16

    .line 465
    .line 466
    goto :goto_c

    .line 467
    :cond_16
    const/4 v3, 0x2

    .line 468
    goto :goto_d

    .line 469
    :sswitch_10
    const-string v12, "threads"

    .line 470
    .line 471
    invoke-virtual {v3, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 472
    .line 473
    .line 474
    move-result v3

    .line 475
    if-nez v3, :cond_17

    .line 476
    .line 477
    goto :goto_c

    .line 478
    :cond_17
    move v3, v8

    .line 479
    goto :goto_d

    .line 480
    :sswitch_11
    const-string v12, "appExitInfo"

    .line 481
    .line 482
    invoke-virtual {v3, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 483
    .line 484
    .line 485
    move-result v3

    .line 486
    if-nez v3, :cond_18

    .line 487
    .line 488
    goto :goto_c

    .line 489
    :cond_18
    const/4 v3, 0x0

    .line 490
    :goto_d
    packed-switch v3, :pswitch_data_2

    .line 491
    .line 492
    .line 493
    invoke-virtual {v0}, Landroid/util/JsonReader;->skipValue()V

    .line 494
    .line 495
    .line 496
    :goto_e
    const/16 v27, 0x4

    .line 497
    .line 498
    const/16 v28, 0x2

    .line 499
    .line 500
    goto :goto_b

    .line 501
    :pswitch_9
    invoke-static {v0}, Lzg/a;->f(Landroid/util/JsonReader;)Lyg/p;

    .line 502
    .line 503
    .line 504
    move-result-object v23

    .line 505
    goto :goto_e

    .line 506
    :pswitch_a
    new-instance v3, LF9/j;

    .line 507
    .line 508
    invoke-direct {v3, v1}, LF9/j;-><init>(I)V

    .line 509
    .line 510
    .line 511
    invoke-static {v0, v3}, Lzg/a;->d(Landroid/util/JsonReader;Lzg/a$a;)Ljava/util/List;

    .line 512
    .line 513
    .line 514
    move-result-object v26

    .line 515
    if-eqz v26, :cond_19

    .line 516
    .line 517
    goto :goto_e

    .line 518
    :cond_19
    new-instance v0, Ljava/lang/NullPointerException;

    .line 519
    .line 520
    const-string v1, "Null binaries"

    .line 521
    .line 522
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 523
    .line 524
    .line 525
    throw v0

    .line 526
    :pswitch_b
    invoke-virtual {v0}, Landroid/util/JsonReader;->beginObject()V

    .line 527
    .line 528
    .line 529
    const-wide/16 v12, 0x0

    .line 530
    .line 531
    move-object v4, v11

    .line 532
    move-object v5, v4

    .line 533
    const/4 v3, 0x0

    .line 534
    const/16 v27, 0x4

    .line 535
    .line 536
    :goto_f
    invoke-virtual {v0}, Landroid/util/JsonReader;->hasNext()Z

    .line 537
    .line 538
    .line 539
    move-result v21

    .line 540
    if-eqz v21, :cond_1f

    .line 541
    .line 542
    const/16 v28, 0x2

    .line 543
    .line 544
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v6

    .line 548
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 549
    .line 550
    .line 551
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 552
    .line 553
    .line 554
    move-result v21

    .line 555
    sparse-switch v21, :sswitch_data_3

    .line 556
    .line 557
    .line 558
    :goto_10
    const/4 v6, -0x1

    .line 559
    goto :goto_11

    .line 560
    :sswitch_12
    const-string v7, "name"

    .line 561
    .line 562
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 563
    .line 564
    .line 565
    move-result v6

    .line 566
    if-nez v6, :cond_1a

    .line 567
    .line 568
    goto :goto_10

    .line 569
    :cond_1a
    move/from16 v6, v28

    .line 570
    .line 571
    goto :goto_11

    .line 572
    :sswitch_13
    const-string v7, "code"

    .line 573
    .line 574
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 575
    .line 576
    .line 577
    move-result v6

    .line 578
    if-nez v6, :cond_1b

    .line 579
    .line 580
    goto :goto_10

    .line 581
    :cond_1b
    move v6, v8

    .line 582
    goto :goto_11

    .line 583
    :sswitch_14
    const-string v7, "address"

    .line 584
    .line 585
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 586
    .line 587
    .line 588
    move-result v6

    .line 589
    if-nez v6, :cond_1c

    .line 590
    .line 591
    goto :goto_10

    .line 592
    :cond_1c
    const/4 v6, 0x0

    .line 593
    :goto_11
    packed-switch v6, :pswitch_data_3

    .line 594
    .line 595
    .line 596
    invoke-virtual {v0}, Landroid/util/JsonReader;->skipValue()V

    .line 597
    .line 598
    .line 599
    goto :goto_f

    .line 600
    :pswitch_c
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object v4

    .line 604
    if-eqz v4, :cond_1d

    .line 605
    .line 606
    goto :goto_f

    .line 607
    :cond_1d
    new-instance v0, Ljava/lang/NullPointerException;

    .line 608
    .line 609
    const-string v1, "Null name"

    .line 610
    .line 611
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 612
    .line 613
    .line 614
    throw v0

    .line 615
    :pswitch_d
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object v5

    .line 619
    if-eqz v5, :cond_1e

    .line 620
    .line 621
    goto :goto_f

    .line 622
    :cond_1e
    new-instance v0, Ljava/lang/NullPointerException;

    .line 623
    .line 624
    const-string v1, "Null code"

    .line 625
    .line 626
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    throw v0

    .line 630
    :pswitch_e
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextLong()J

    .line 631
    .line 632
    .line 633
    move-result-wide v6

    .line 634
    or-int/2addr v3, v8

    .line 635
    int-to-byte v3, v3

    .line 636
    move-wide v12, v6

    .line 637
    goto :goto_f

    .line 638
    :cond_1f
    const/16 v28, 0x2

    .line 639
    .line 640
    invoke-virtual {v0}, Landroid/util/JsonReader;->endObject()V

    .line 641
    .line 642
    .line 643
    if-ne v3, v8, :cond_21

    .line 644
    .line 645
    if-eqz v4, :cond_21

    .line 646
    .line 647
    if-nez v5, :cond_20

    .line 648
    .line 649
    goto :goto_12

    .line 650
    :cond_20
    new-instance v3, Lyg/q;

    .line 651
    .line 652
    invoke-direct {v3, v4, v5, v12, v13}, Lyg/q;-><init>(Ljava/lang/String;Ljava/lang/String;J)V

    .line 653
    .line 654
    .line 655
    move-object/from16 v25, v3

    .line 656
    .line 657
    goto/16 :goto_b

    .line 658
    .line 659
    :cond_21
    :goto_12
    new-instance v0, Ljava/lang/StringBuilder;

    .line 660
    .line 661
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 662
    .line 663
    .line 664
    if-nez v4, :cond_22

    .line 665
    .line 666
    const-string v1, " name"

    .line 667
    .line 668
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 669
    .line 670
    .line 671
    :cond_22
    if-nez v5, :cond_23

    .line 672
    .line 673
    const-string v1, " code"

    .line 674
    .line 675
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 676
    .line 677
    .line 678
    :cond_23
    and-int/lit8 v1, v3, 0x1

    .line 679
    .line 680
    if-nez v1, :cond_24

    .line 681
    .line 682
    const-string v1, " address"

    .line 683
    .line 684
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 685
    .line 686
    .line 687
    :cond_24
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 688
    .line 689
    invoke-static {v2, v0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 690
    .line 691
    .line 692
    move-result-object v0

    .line 693
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 694
    .line 695
    .line 696
    throw v1

    .line 697
    :pswitch_f
    const/16 v27, 0x4

    .line 698
    .line 699
    const/16 v28, 0x2

    .line 700
    .line 701
    new-instance v3, LF9/i;

    .line 702
    .line 703
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 704
    .line 705
    .line 706
    invoke-static {v0, v3}, Lzg/a;->d(Landroid/util/JsonReader;Lzg/a$a;)Ljava/util/List;

    .line 707
    .line 708
    .line 709
    move-result-object v22

    .line 710
    goto/16 :goto_b

    .line 711
    .line 712
    :pswitch_10
    const/16 v27, 0x4

    .line 713
    .line 714
    const/16 v28, 0x2

    .line 715
    .line 716
    invoke-static {v0}, Lzg/a;->c(Landroid/util/JsonReader;)Lyg/c;

    .line 717
    .line 718
    .line 719
    move-result-object v24

    .line 720
    goto/16 :goto_b

    .line 721
    .line 722
    :cond_25
    const/16 v27, 0x4

    .line 723
    .line 724
    const/16 v28, 0x2

    .line 725
    .line 726
    invoke-virtual {v0}, Landroid/util/JsonReader;->endObject()V

    .line 727
    .line 728
    .line 729
    if-eqz v25, :cond_27

    .line 730
    .line 731
    if-nez v26, :cond_26

    .line 732
    .line 733
    goto :goto_13

    .line 734
    :cond_26
    new-instance v21, Lyg/n;

    .line 735
    .line 736
    invoke-direct/range {v21 .. v26}, Lyg/n;-><init>(Ljava/util/List;Lyg/p;Lyg/F$a;Lyg/q;Ljava/util/List;)V

    .line 737
    .line 738
    .line 739
    move-object/from16 v13, v21

    .line 740
    .line 741
    goto/16 :goto_5

    .line 742
    .line 743
    :cond_27
    :goto_13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 744
    .line 745
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 746
    .line 747
    .line 748
    if-nez v25, :cond_28

    .line 749
    .line 750
    const-string v1, " signal"

    .line 751
    .line 752
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 753
    .line 754
    .line 755
    :cond_28
    if-nez v26, :cond_29

    .line 756
    .line 757
    const-string v1, " binaries"

    .line 758
    .line 759
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 760
    .line 761
    .line 762
    :cond_29
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 763
    .line 764
    invoke-static {v2, v0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 765
    .line 766
    .line 767
    move-result-object v0

    .line 768
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 769
    .line 770
    .line 771
    throw v1

    .line 772
    :pswitch_11
    const/16 v27, 0x4

    .line 773
    .line 774
    const/16 v28, 0x2

    .line 775
    .line 776
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextBoolean()Z

    .line 777
    .line 778
    .line 779
    move-result v2

    .line 780
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 781
    .line 782
    .line 783
    move-result-object v16

    .line 784
    goto/16 :goto_5

    .line 785
    .line 786
    :pswitch_12
    const/16 v27, 0x4

    .line 787
    .line 788
    const/16 v28, 0x2

    .line 789
    .line 790
    new-instance v2, Ljava/util/ArrayList;

    .line 791
    .line 792
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 793
    .line 794
    .line 795
    invoke-virtual {v0}, Landroid/util/JsonReader;->beginArray()V

    .line 796
    .line 797
    .line 798
    :goto_14
    invoke-virtual {v0}, Landroid/util/JsonReader;->hasNext()Z

    .line 799
    .line 800
    .line 801
    move-result v3

    .line 802
    if-eqz v3, :cond_2a

    .line 803
    .line 804
    invoke-static {v0}, Lzg/a;->g(Landroid/util/JsonReader;)Lyg/t;

    .line 805
    .line 806
    .line 807
    move-result-object v3

    .line 808
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 809
    .line 810
    .line 811
    goto :goto_14

    .line 812
    :cond_2a
    invoke-virtual {v0}, Landroid/util/JsonReader;->endArray()V

    .line 813
    .line 814
    .line 815
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 816
    .line 817
    .line 818
    move-result-object v18

    .line 819
    goto/16 :goto_5

    .line 820
    .line 821
    :cond_2b
    const/16 v27, 0x4

    .line 822
    .line 823
    const/16 v28, 0x2

    .line 824
    .line 825
    invoke-virtual {v0}, Landroid/util/JsonReader;->endObject()V

    .line 826
    .line 827
    .line 828
    if-ne v10, v8, :cond_2d

    .line 829
    .line 830
    if-nez v13, :cond_2c

    .line 831
    .line 832
    goto :goto_15

    .line 833
    :cond_2c
    new-instance v12, Lyg/m;

    .line 834
    .line 835
    invoke-direct/range {v12 .. v19}, Lyg/m;-><init>(Lyg/F$e$d$a$b;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Lyg/F$e$d$a$c;Ljava/util/List;I)V

    .line 836
    .line 837
    .line 838
    iput-object v12, v9, Lyg/l$a;->c:Lyg/F$e$d$a;

    .line 839
    .line 840
    goto/16 :goto_0

    .line 841
    .line 842
    :cond_2d
    :goto_15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 843
    .line 844
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 845
    .line 846
    .line 847
    if-nez v13, :cond_2e

    .line 848
    .line 849
    const-string v1, " execution"

    .line 850
    .line 851
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 852
    .line 853
    .line 854
    :cond_2e
    if-nez v10, :cond_2f

    .line 855
    .line 856
    const-string v1, " uiOrientation"

    .line 857
    .line 858
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 859
    .line 860
    .line 861
    :cond_2f
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 862
    .line 863
    invoke-static {v2, v0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 864
    .line 865
    .line 866
    move-result-object v0

    .line 867
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 868
    .line 869
    .line 870
    throw v1

    .line 871
    :pswitch_13
    const/16 v27, 0x4

    .line 872
    .line 873
    const/16 v28, 0x2

    .line 874
    .line 875
    invoke-virtual {v0}, Landroid/util/JsonReader;->beginObject()V

    .line 876
    .line 877
    .line 878
    :goto_16
    invoke-virtual {v0}, Landroid/util/JsonReader;->hasNext()Z

    .line 879
    .line 880
    .line 881
    move-result v2

    .line 882
    if-eqz v2, :cond_32

    .line 883
    .line 884
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 885
    .line 886
    .line 887
    move-result-object v2

    .line 888
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 889
    .line 890
    .line 891
    const-string v3, "assignments"

    .line 892
    .line 893
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 894
    .line 895
    .line 896
    move-result v2

    .line 897
    if-nez v2, :cond_30

    .line 898
    .line 899
    invoke-virtual {v0}, Landroid/util/JsonReader;->skipValue()V

    .line 900
    .line 901
    .line 902
    goto :goto_16

    .line 903
    :cond_30
    new-instance v2, LF9/h;

    .line 904
    .line 905
    invoke-direct {v2, v1}, LF9/h;-><init>(I)V

    .line 906
    .line 907
    .line 908
    invoke-static {v0, v2}, Lzg/a;->d(Landroid/util/JsonReader;Lzg/a$a;)Ljava/util/List;

    .line 909
    .line 910
    .line 911
    move-result-object v2

    .line 912
    if-eqz v2, :cond_31

    .line 913
    .line 914
    move-object v11, v2

    .line 915
    goto :goto_16

    .line 916
    :cond_31
    new-instance v0, Ljava/lang/NullPointerException;

    .line 917
    .line 918
    const-string v1, "Null rolloutAssignments"

    .line 919
    .line 920
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 921
    .line 922
    .line 923
    throw v0

    .line 924
    :cond_32
    invoke-virtual {v0}, Landroid/util/JsonReader;->endObject()V

    .line 925
    .line 926
    .line 927
    if-eqz v11, :cond_33

    .line 928
    .line 929
    new-instance v2, Lyg/y;

    .line 930
    .line 931
    invoke-direct {v2, v11}, Lyg/y;-><init>(Ljava/util/List;)V

    .line 932
    .line 933
    .line 934
    iput-object v2, v9, Lyg/l$a;->f:Lyg/F$e$d$f;

    .line 935
    .line 936
    goto/16 :goto_0

    .line 937
    .line 938
    :cond_33
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 939
    .line 940
    const-string v1, "Missing required properties: rolloutAssignments"

    .line 941
    .line 942
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 943
    .line 944
    .line 945
    throw v0

    .line 946
    :pswitch_14
    const/16 v27, 0x4

    .line 947
    .line 948
    const/16 v28, 0x2

    .line 949
    .line 950
    new-instance v2, Lyg/u$a;

    .line 951
    .line 952
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 953
    .line 954
    .line 955
    invoke-virtual {v0}, Landroid/util/JsonReader;->beginObject()V

    .line 956
    .line 957
    .line 958
    :goto_17
    invoke-virtual {v0}, Landroid/util/JsonReader;->hasNext()Z

    .line 959
    .line 960
    .line 961
    move-result v3

    .line 962
    if-eqz v3, :cond_3a

    .line 963
    .line 964
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 965
    .line 966
    .line 967
    move-result-object v3

    .line 968
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 969
    .line 970
    .line 971
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 972
    .line 973
    .line 974
    move-result v4

    .line 975
    sparse-switch v4, :sswitch_data_4

    .line 976
    .line 977
    .line 978
    :goto_18
    const/4 v3, -0x1

    .line 979
    goto :goto_19

    .line 980
    :sswitch_15
    const-string v4, "proximityOn"

    .line 981
    .line 982
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 983
    .line 984
    .line 985
    move-result v3

    .line 986
    if-nez v3, :cond_34

    .line 987
    .line 988
    goto :goto_18

    .line 989
    :cond_34
    const/4 v3, 0x5

    .line 990
    goto :goto_19

    .line 991
    :sswitch_16
    const-string v4, "ramUsed"

    .line 992
    .line 993
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 994
    .line 995
    .line 996
    move-result v3

    .line 997
    if-nez v3, :cond_35

    .line 998
    .line 999
    goto :goto_18

    .line 1000
    :cond_35
    move/from16 v3, v27

    .line 1001
    .line 1002
    goto :goto_19

    .line 1003
    :sswitch_17
    const-string v4, "diskUsed"

    .line 1004
    .line 1005
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1006
    .line 1007
    .line 1008
    move-result v3

    .line 1009
    if-nez v3, :cond_36

    .line 1010
    .line 1011
    goto :goto_18

    .line 1012
    :cond_36
    const/4 v3, 0x3

    .line 1013
    goto :goto_19

    .line 1014
    :sswitch_18
    const-string v4, "orientation"

    .line 1015
    .line 1016
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1017
    .line 1018
    .line 1019
    move-result v3

    .line 1020
    if-nez v3, :cond_37

    .line 1021
    .line 1022
    goto :goto_18

    .line 1023
    :cond_37
    move/from16 v3, v28

    .line 1024
    .line 1025
    goto :goto_19

    .line 1026
    :sswitch_19
    const-string v4, "batteryVelocity"

    .line 1027
    .line 1028
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1029
    .line 1030
    .line 1031
    move-result v3

    .line 1032
    if-nez v3, :cond_38

    .line 1033
    .line 1034
    goto :goto_18

    .line 1035
    :cond_38
    move v3, v8

    .line 1036
    goto :goto_19

    .line 1037
    :sswitch_1a
    const-string v4, "batteryLevel"

    .line 1038
    .line 1039
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1040
    .line 1041
    .line 1042
    move-result v3

    .line 1043
    if-nez v3, :cond_39

    .line 1044
    .line 1045
    goto :goto_18

    .line 1046
    :cond_39
    const/4 v3, 0x0

    .line 1047
    :goto_19
    packed-switch v3, :pswitch_data_4

    .line 1048
    .line 1049
    .line 1050
    invoke-virtual {v0}, Landroid/util/JsonReader;->skipValue()V

    .line 1051
    .line 1052
    .line 1053
    goto :goto_17

    .line 1054
    :pswitch_15
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextBoolean()Z

    .line 1055
    .line 1056
    .line 1057
    move-result v3

    .line 1058
    iput-boolean v3, v2, Lyg/u$a;->c:Z

    .line 1059
    .line 1060
    iget-byte v3, v2, Lyg/u$a;->g:B

    .line 1061
    .line 1062
    or-int/lit8 v3, v3, 0x2

    .line 1063
    .line 1064
    int-to-byte v3, v3

    .line 1065
    iput-byte v3, v2, Lyg/u$a;->g:B

    .line 1066
    .line 1067
    goto :goto_17

    .line 1068
    :pswitch_16
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextLong()J

    .line 1069
    .line 1070
    .line 1071
    move-result-wide v3

    .line 1072
    iput-wide v3, v2, Lyg/u$a;->e:J

    .line 1073
    .line 1074
    iget-byte v3, v2, Lyg/u$a;->g:B

    .line 1075
    .line 1076
    or-int/lit8 v3, v3, 0x8

    .line 1077
    .line 1078
    int-to-byte v3, v3

    .line 1079
    iput-byte v3, v2, Lyg/u$a;->g:B

    .line 1080
    .line 1081
    goto :goto_17

    .line 1082
    :pswitch_17
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextLong()J

    .line 1083
    .line 1084
    .line 1085
    move-result-wide v3

    .line 1086
    iput-wide v3, v2, Lyg/u$a;->f:J

    .line 1087
    .line 1088
    iget-byte v3, v2, Lyg/u$a;->g:B

    .line 1089
    .line 1090
    or-int/lit8 v3, v3, 0x10

    .line 1091
    .line 1092
    int-to-byte v3, v3

    .line 1093
    iput-byte v3, v2, Lyg/u$a;->g:B

    .line 1094
    .line 1095
    goto/16 :goto_17

    .line 1096
    .line 1097
    :pswitch_18
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextInt()I

    .line 1098
    .line 1099
    .line 1100
    move-result v3

    .line 1101
    iput v3, v2, Lyg/u$a;->d:I

    .line 1102
    .line 1103
    iget-byte v3, v2, Lyg/u$a;->g:B

    .line 1104
    .line 1105
    or-int/lit8 v3, v3, 0x4

    .line 1106
    .line 1107
    int-to-byte v3, v3

    .line 1108
    iput-byte v3, v2, Lyg/u$a;->g:B

    .line 1109
    .line 1110
    goto/16 :goto_17

    .line 1111
    .line 1112
    :pswitch_19
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextInt()I

    .line 1113
    .line 1114
    .line 1115
    move-result v3

    .line 1116
    iput v3, v2, Lyg/u$a;->b:I

    .line 1117
    .line 1118
    iget-byte v3, v2, Lyg/u$a;->g:B

    .line 1119
    .line 1120
    or-int/2addr v3, v8

    .line 1121
    int-to-byte v3, v3

    .line 1122
    iput-byte v3, v2, Lyg/u$a;->g:B

    .line 1123
    .line 1124
    goto/16 :goto_17

    .line 1125
    .line 1126
    :pswitch_1a
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextDouble()D

    .line 1127
    .line 1128
    .line 1129
    move-result-wide v3

    .line 1130
    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 1131
    .line 1132
    .line 1133
    move-result-object v3

    .line 1134
    iput-object v3, v2, Lyg/u$a;->a:Ljava/lang/Double;

    .line 1135
    .line 1136
    goto/16 :goto_17

    .line 1137
    .line 1138
    :cond_3a
    invoke-virtual {v0}, Landroid/util/JsonReader;->endObject()V

    .line 1139
    .line 1140
    .line 1141
    invoke-virtual {v2}, Lyg/u$a;->a()Lyg/u;

    .line 1142
    .line 1143
    .line 1144
    move-result-object v2

    .line 1145
    iput-object v2, v9, Lyg/l$a;->d:Lyg/F$e$d$c;

    .line 1146
    .line 1147
    goto/16 :goto_0

    .line 1148
    .line 1149
    :cond_3b
    invoke-virtual {v0}, Landroid/util/JsonReader;->endObject()V

    .line 1150
    .line 1151
    .line 1152
    invoke-virtual {v9}, Lyg/l$a;->a()Lyg/l;

    .line 1153
    .line 1154
    .line 1155
    move-result-object v0

    .line 1156
    return-object v0

    .line 1157
    :sswitch_data_0
    .sparse-switch
        -0x4f94e1aa -> :sswitch_5
        -0xf74cb1e -> :sswitch_4
        0x17a21 -> :sswitch_3
        0x1a344 -> :sswitch_2
        0x368f3a -> :sswitch_1
        0x3492916 -> :sswitch_0
    .end sparse-switch

    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_14
        :pswitch_13
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    :sswitch_data_1
    .sparse-switch
        -0x53c366ac -> :sswitch_c
        -0x4f67aad2 -> :sswitch_b
        -0x4106f4e8 -> :sswitch_a
        -0x4c83daf -> :sswitch_9
        0x211737a8 -> :sswitch_8
        0x375b6a9c -> :sswitch_7
        0x6e2222ac -> :sswitch_6
    .end sparse-switch

    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_12
        :pswitch_11
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    :sswitch_data_2
    .sparse-switch
        -0x51f6ffd3 -> :sswitch_11
        -0x4fbf4c57 -> :sswitch_10
        -0x35ca9158 -> :sswitch_f
        0x37e2e05f -> :sswitch_e
        0x584fd04f -> :sswitch_d
    .end sparse-switch

    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
        :pswitch_b
        :pswitch_a
        :pswitch_9
    .end packed-switch

    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    :sswitch_data_3
    .sparse-switch
        -0x4468640c -> :sswitch_14
        0x2eaded -> :sswitch_13
        0x337a8b -> :sswitch_12
    .end sparse-switch

    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_e
        :pswitch_d
        :pswitch_c
    .end packed-switch

    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    :sswitch_data_4
    .sparse-switch
        -0x65d74289 -> :sswitch_1a
        -0x56c20df6 -> :sswitch_19
        -0x55cd0a30 -> :sswitch_18
        0x10ad56fa -> :sswitch_17
        0x3a34d8fb -> :sswitch_16
        0x5a6876be -> :sswitch_15
    .end sparse-switch

    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    :pswitch_data_4
    .packed-switch 0x0
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
    .end packed-switch
.end method

.method public static f(Landroid/util/JsonReader;)Lyg/p;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    move v8, v0

    .line 8
    move-object v4, v2

    .line 9
    move-object v5, v4

    .line 10
    move-object v6, v5

    .line 11
    move-object v7, v6

    .line 12
    move v2, v8

    .line 13
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    if-eqz v3, :cond_7

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    const/4 v9, -0x1

    .line 27
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v10

    .line 31
    sparse-switch v10, :sswitch_data_0

    .line 32
    .line 33
    .line 34
    goto :goto_1

    .line 35
    :sswitch_0
    const-string v10, "overflowCount"

    .line 36
    .line 37
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_0

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    const/4 v9, 0x4

    .line 45
    goto :goto_1

    .line 46
    :sswitch_1
    const-string v10, "causedBy"

    .line 47
    .line 48
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-nez v3, :cond_1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    const/4 v9, 0x3

    .line 56
    goto :goto_1

    .line 57
    :sswitch_2
    const-string v10, "type"

    .line 58
    .line 59
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-nez v3, :cond_2

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    const/4 v9, 0x2

    .line 67
    goto :goto_1

    .line 68
    :sswitch_3
    const-string v10, "reason"

    .line 69
    .line 70
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-nez v3, :cond_3

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    move v9, v1

    .line 78
    goto :goto_1

    .line 79
    :sswitch_4
    const-string v10, "frames"

    .line 80
    .line 81
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-nez v3, :cond_4

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_4
    move v9, v0

    .line 89
    :goto_1
    packed-switch v9, :pswitch_data_0

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :pswitch_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextInt()I

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    or-int/2addr v2, v1

    .line 101
    int-to-byte v2, v2

    .line 102
    goto :goto_0

    .line 103
    :pswitch_1
    invoke-static {p0}, Lzg/a;->f(Landroid/util/JsonReader;)Lyg/p;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    move-object v7, v3

    .line 108
    goto :goto_0

    .line 109
    :pswitch_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    if-eqz v3, :cond_5

    .line 114
    .line 115
    move-object v4, v3

    .line 116
    goto :goto_0

    .line 117
    :cond_5
    new-instance p0, Ljava/lang/NullPointerException;

    .line 118
    .line 119
    const-string v0, "Null type"

    .line 120
    .line 121
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p0

    .line 125
    :pswitch_3
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    move-object v5, v3

    .line 130
    goto :goto_0

    .line 131
    :pswitch_4
    new-instance v3, LF9/k;

    .line 132
    .line 133
    const/16 v6, 0xa

    .line 134
    .line 135
    invoke-direct {v3, v6}, LF9/k;-><init>(I)V

    .line 136
    .line 137
    .line 138
    invoke-static {p0, v3}, Lzg/a;->d(Landroid/util/JsonReader;Lzg/a$a;)Ljava/util/List;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    if-eqz v3, :cond_6

    .line 143
    .line 144
    move-object v6, v3

    .line 145
    goto/16 :goto_0

    .line 146
    .line 147
    :cond_6
    new-instance p0, Ljava/lang/NullPointerException;

    .line 148
    .line 149
    const-string v0, "Null frames"

    .line 150
    .line 151
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw p0

    .line 155
    :cond_7
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 156
    .line 157
    .line 158
    if-ne v2, v1, :cond_9

    .line 159
    .line 160
    if-eqz v4, :cond_9

    .line 161
    .line 162
    if-nez v6, :cond_8

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_8
    new-instance v3, Lyg/p;

    .line 166
    .line 167
    invoke-direct/range {v3 .. v8}, Lyg/p;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lyg/F$e$d$a$b$b;I)V

    .line 168
    .line 169
    .line 170
    return-object v3

    .line 171
    :cond_9
    :goto_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 172
    .line 173
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 174
    .line 175
    .line 176
    if-nez v4, :cond_a

    .line 177
    .line 178
    const-string v0, " type"

    .line 179
    .line 180
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    :cond_a
    if-nez v6, :cond_b

    .line 184
    .line 185
    const-string v0, " frames"

    .line 186
    .line 187
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    :cond_b
    and-int/lit8 v0, v2, 0x1

    .line 191
    .line 192
    if-nez v0, :cond_c

    .line 193
    .line 194
    const-string v0, " overflowCount"

    .line 195
    .line 196
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 200
    .line 201
    const-string v1, "Missing required properties:"

    .line 202
    .line 203
    invoke-static {v1, p0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    throw v0

    .line 211
    :sswitch_data_0
    .sparse-switch
        -0x4b7d7b5a -> :sswitch_4
        -0x37ba6dbc -> :sswitch_3
        0x368f3a -> :sswitch_2
        0x57bc6d2 -> :sswitch_1
        0x22acde2d -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static g(Landroid/util/JsonReader;)Lyg/t;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    new-instance v2, Lyg/t$a;

    .line 4
    .line 5
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 9
    .line 10
    .line 11
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_5

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    const/4 v4, -0x1

    .line 25
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    sparse-switch v5, :sswitch_data_0

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :sswitch_0
    const-string v5, "importance"

    .line 34
    .line 35
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const/4 v4, 0x3

    .line 43
    goto :goto_1

    .line 44
    :sswitch_1
    const-string v5, "defaultProcess"

    .line 45
    .line 46
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move v4, v0

    .line 54
    goto :goto_1

    .line 55
    :sswitch_2
    const-string v5, "processName"

    .line 56
    .line 57
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    if-nez v3, :cond_2

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    move v4, v1

    .line 65
    goto :goto_1

    .line 66
    :sswitch_3
    const-string v5, "pid"

    .line 67
    .line 68
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-nez v3, :cond_3

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    const/4 v4, 0x0

    .line 76
    :goto_1
    packed-switch v4, :pswitch_data_0

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :pswitch_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextInt()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    iput v3, v2, Lyg/t$a;->c:I

    .line 88
    .line 89
    iget-byte v3, v2, Lyg/t$a;->e:B

    .line 90
    .line 91
    or-int/2addr v3, v0

    .line 92
    int-to-byte v3, v3

    .line 93
    iput-byte v3, v2, Lyg/t$a;->e:B

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :pswitch_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextBoolean()Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    iput-boolean v3, v2, Lyg/t$a;->d:Z

    .line 101
    .line 102
    iget-byte v3, v2, Lyg/t$a;->e:B

    .line 103
    .line 104
    or-int/lit8 v3, v3, 0x4

    .line 105
    .line 106
    int-to-byte v3, v3

    .line 107
    iput-byte v3, v2, Lyg/t$a;->e:B

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :pswitch_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    if-eqz v3, :cond_4

    .line 115
    .line 116
    iput-object v3, v2, Lyg/t$a;->a:Ljava/lang/String;

    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_4
    new-instance p0, Ljava/lang/NullPointerException;

    .line 120
    .line 121
    const-string v0, "Null processName"

    .line 122
    .line 123
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw p0

    .line 127
    :pswitch_3
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextInt()I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    iput v3, v2, Lyg/t$a;->b:I

    .line 132
    .line 133
    iget-byte v3, v2, Lyg/t$a;->e:B

    .line 134
    .line 135
    or-int/2addr v3, v1

    .line 136
    int-to-byte v3, v3

    .line 137
    iput-byte v3, v2, Lyg/t$a;->e:B

    .line 138
    .line 139
    goto/16 :goto_0

    .line 140
    .line 141
    :cond_5
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v2}, Lyg/t$a;->a()Lyg/t;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0

    .line 149
    :sswitch_data_0
    .sparse-switch
        0x1b18b -> :sswitch_3
        0xc0f3d9a -> :sswitch_2
        0x650184ee -> :sswitch_1
        0x7eb2da74 -> :sswitch_0
    .end sparse-switch

    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static h(Landroid/util/JsonReader;)Lyg/b;
    .locals 32
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "version"

    .line 2
    .line 3
    const-string v3, "displayVersion"

    .line 4
    .line 5
    const-string v4, "platform"

    .line 6
    .line 7
    const-string v5, "installationUuid"

    .line 8
    .line 9
    const-string v6, "buildVersion"

    .line 10
    .line 11
    const-string v7, "appQualitySessionId"

    .line 12
    .line 13
    const-string v8, "identifier"

    .line 14
    .line 15
    const/16 v9, 0x9

    .line 16
    .line 17
    const/16 v16, -0x1

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    const/4 v2, 0x0

    .line 21
    const/16 v17, 0x1

    .line 22
    .line 23
    sget-object v18, Lyg/F;->a:Ljava/nio/charset/Charset;

    .line 24
    .line 25
    new-instance v10, Lyg/b$a;

    .line 26
    .line 27
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->beginObject()V

    .line 31
    .line 32
    .line 33
    :goto_0
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v19

    .line 37
    if-eqz v19, :cond_4a

    .line 38
    .line 39
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v11

    .line 43
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    const/16 v20, 0x8

    .line 47
    .line 48
    const-string v12, "Null buildVersion"

    .line 49
    .line 50
    const/16 v21, 0x0

    .line 51
    .line 52
    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v22

    .line 56
    sparse-switch v22, :sswitch_data_0

    .line 57
    .line 58
    .line 59
    :goto_1
    move/from16 v11, v16

    .line 60
    .line 61
    goto/16 :goto_2

    .line 62
    .line 63
    :sswitch_0
    const-string v13, "session"

    .line 64
    .line 65
    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v11

    .line 69
    if-nez v11, :cond_0

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_0
    const/16 v11, 0xb

    .line 73
    .line 74
    goto/16 :goto_2

    .line 75
    .line 76
    :sswitch_1
    invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v11

    .line 80
    if-nez v11, :cond_1

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    const/16 v11, 0xa

    .line 84
    .line 85
    goto/16 :goto_2

    .line 86
    .line 87
    :sswitch_2
    invoke-virtual {v11, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v11

    .line 91
    if-nez v11, :cond_2

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_2
    move v11, v9

    .line 95
    goto/16 :goto_2

    .line 96
    .line 97
    :sswitch_3
    const-string v13, "firebaseInstallationId"

    .line 98
    .line 99
    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v11

    .line 103
    if-nez v11, :cond_3

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_3
    move/from16 v11, v20

    .line 107
    .line 108
    goto/16 :goto_2

    .line 109
    .line 110
    :sswitch_4
    invoke-virtual {v11, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v11

    .line 114
    if-nez v11, :cond_4

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_4
    const/4 v11, 0x7

    .line 118
    goto :goto_2

    .line 119
    :sswitch_5
    const-string v13, "gmpAppId"

    .line 120
    .line 121
    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v11

    .line 125
    if-nez v11, :cond_5

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_5
    const/4 v11, 0x6

    .line 129
    goto :goto_2

    .line 130
    :sswitch_6
    const-string v13, "firebaseAuthenticationToken"

    .line 131
    .line 132
    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v11

    .line 136
    if-nez v11, :cond_6

    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_6
    const/4 v11, 0x5

    .line 140
    goto :goto_2

    .line 141
    :sswitch_7
    invoke-virtual {v11, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v11

    .line 145
    if-nez v11, :cond_7

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_7
    const/4 v11, 0x4

    .line 149
    goto :goto_2

    .line 150
    :sswitch_8
    const-string v13, "appExitInfo"

    .line 151
    .line 152
    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v11

    .line 156
    if-nez v11, :cond_8

    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_8
    const/4 v11, 0x3

    .line 160
    goto :goto_2

    .line 161
    :sswitch_9
    invoke-virtual {v11, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v11

    .line 165
    if-nez v11, :cond_9

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_9
    move v11, v1

    .line 169
    goto :goto_2

    .line 170
    :sswitch_a
    const-string v13, "sdkVersion"

    .line 171
    .line 172
    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v11

    .line 176
    if-nez v11, :cond_a

    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_a
    move/from16 v11, v17

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :sswitch_b
    const-string v13, "ndkPayload"

    .line 183
    .line 184
    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    if-nez v11, :cond_b

    .line 189
    .line 190
    goto/16 :goto_1

    .line 191
    .line 192
    :cond_b
    move v11, v2

    .line 193
    :goto_2
    packed-switch v11, :pswitch_data_0

    .line 194
    .line 195
    .line 196
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->skipValue()V

    .line 197
    .line 198
    .line 199
    const/16 v23, 0x4

    .line 200
    .line 201
    :goto_3
    move-object/from16 v12, p0

    .line 202
    .line 203
    goto/16 :goto_16

    .line 204
    .line 205
    :pswitch_0
    new-instance v11, Lyg/h$a;

    .line 206
    .line 207
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 208
    .line 209
    .line 210
    iput-boolean v2, v11, Lyg/h$a;->f:Z

    .line 211
    .line 212
    iget-byte v13, v11, Lyg/h$a;->m:B

    .line 213
    .line 214
    or-int/2addr v13, v1

    .line 215
    int-to-byte v13, v13

    .line 216
    iput-byte v13, v11, Lyg/h$a;->m:B

    .line 217
    .line 218
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->beginObject()V

    .line 219
    .line 220
    .line 221
    :goto_4
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 222
    .line 223
    .line 224
    move-result v13

    .line 225
    if-eqz v13, :cond_3f

    .line 226
    .line 227
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v13

    .line 231
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 232
    .line 233
    .line 234
    const-string v2, "Null version"

    .line 235
    .line 236
    const/16 v23, 0x4

    .line 237
    .line 238
    const-string v14, "Null identifier"

    .line 239
    .line 240
    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    .line 241
    .line 242
    .line 243
    move-result v24

    .line 244
    sparse-switch v24, :sswitch_data_1

    .line 245
    .line 246
    .line 247
    :goto_5
    move/from16 v13, v16

    .line 248
    .line 249
    goto/16 :goto_6

    .line 250
    .line 251
    :sswitch_c
    const-string v15, "generatorType"

    .line 252
    .line 253
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v13

    .line 257
    if-nez v13, :cond_c

    .line 258
    .line 259
    goto :goto_5

    .line 260
    :cond_c
    const/16 v13, 0xb

    .line 261
    .line 262
    goto/16 :goto_6

    .line 263
    .line 264
    :sswitch_d
    const-string v15, "crashed"

    .line 265
    .line 266
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v13

    .line 270
    if-nez v13, :cond_d

    .line 271
    .line 272
    goto :goto_5

    .line 273
    :cond_d
    const/16 v13, 0xa

    .line 274
    .line 275
    goto/16 :goto_6

    .line 276
    .line 277
    :sswitch_e
    const-string v15, "generator"

    .line 278
    .line 279
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result v13

    .line 283
    if-nez v13, :cond_e

    .line 284
    .line 285
    goto :goto_5

    .line 286
    :cond_e
    move v13, v9

    .line 287
    goto/16 :goto_6

    .line 288
    .line 289
    :sswitch_f
    const-string v15, "user"

    .line 290
    .line 291
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v13

    .line 295
    if-nez v13, :cond_f

    .line 296
    .line 297
    goto :goto_5

    .line 298
    :cond_f
    move/from16 v13, v20

    .line 299
    .line 300
    goto/16 :goto_6

    .line 301
    .line 302
    :sswitch_10
    const-string v15, "app"

    .line 303
    .line 304
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 305
    .line 306
    .line 307
    move-result v13

    .line 308
    if-nez v13, :cond_10

    .line 309
    .line 310
    goto :goto_5

    .line 311
    :cond_10
    const/4 v13, 0x7

    .line 312
    goto :goto_6

    .line 313
    :sswitch_11
    const-string v15, "os"

    .line 314
    .line 315
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v13

    .line 319
    if-nez v13, :cond_11

    .line 320
    .line 321
    goto :goto_5

    .line 322
    :cond_11
    const/4 v13, 0x6

    .line 323
    goto :goto_6

    .line 324
    :sswitch_12
    const-string v15, "events"

    .line 325
    .line 326
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v13

    .line 330
    if-nez v13, :cond_12

    .line 331
    .line 332
    goto :goto_5

    .line 333
    :cond_12
    const/4 v13, 0x5

    .line 334
    goto :goto_6

    .line 335
    :sswitch_13
    const-string v15, "device"

    .line 336
    .line 337
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-result v13

    .line 341
    if-nez v13, :cond_13

    .line 342
    .line 343
    goto :goto_5

    .line 344
    :cond_13
    move/from16 v13, v23

    .line 345
    .line 346
    goto :goto_6

    .line 347
    :sswitch_14
    const-string v15, "endedAt"

    .line 348
    .line 349
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v13

    .line 353
    if-nez v13, :cond_14

    .line 354
    .line 355
    goto :goto_5

    .line 356
    :cond_14
    const/4 v13, 0x3

    .line 357
    goto :goto_6

    .line 358
    :sswitch_15
    invoke-virtual {v13, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 359
    .line 360
    .line 361
    move-result v13

    .line 362
    if-nez v13, :cond_15

    .line 363
    .line 364
    goto :goto_5

    .line 365
    :cond_15
    move v13, v1

    .line 366
    goto :goto_6

    .line 367
    :sswitch_16
    invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v13

    .line 371
    if-nez v13, :cond_16

    .line 372
    .line 373
    goto :goto_5

    .line 374
    :cond_16
    move/from16 v13, v17

    .line 375
    .line 376
    goto :goto_6

    .line 377
    :sswitch_17
    const-string v15, "startedAt"

    .line 378
    .line 379
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v13

    .line 383
    if-nez v13, :cond_17

    .line 384
    .line 385
    goto/16 :goto_5

    .line 386
    .line 387
    :cond_17
    const/4 v13, 0x0

    .line 388
    :goto_6
    packed-switch v13, :pswitch_data_1

    .line 389
    .line 390
    .line 391
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->skipValue()V

    .line 392
    .line 393
    .line 394
    goto/16 :goto_13

    .line 395
    .line 396
    :pswitch_1
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextInt()I

    .line 397
    .line 398
    .line 399
    move-result v2

    .line 400
    iput v2, v11, Lyg/h$a;->l:I

    .line 401
    .line 402
    iget-byte v2, v11, Lyg/h$a;->m:B

    .line 403
    .line 404
    or-int/lit8 v2, v2, 0x4

    .line 405
    .line 406
    int-to-byte v2, v2

    .line 407
    iput-byte v2, v11, Lyg/h$a;->m:B

    .line 408
    .line 409
    goto/16 :goto_13

    .line 410
    .line 411
    :pswitch_2
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextBoolean()Z

    .line 412
    .line 413
    .line 414
    move-result v2

    .line 415
    iput-boolean v2, v11, Lyg/h$a;->f:Z

    .line 416
    .line 417
    iget-byte v2, v11, Lyg/h$a;->m:B

    .line 418
    .line 419
    or-int/2addr v2, v1

    .line 420
    int-to-byte v2, v2

    .line 421
    iput-byte v2, v11, Lyg/h$a;->m:B

    .line 422
    .line 423
    goto/16 :goto_13

    .line 424
    .line 425
    :pswitch_3
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v2

    .line 429
    if-eqz v2, :cond_18

    .line 430
    .line 431
    iput-object v2, v11, Lyg/h$a;->a:Ljava/lang/String;

    .line 432
    .line 433
    goto/16 :goto_13

    .line 434
    .line 435
    :cond_18
    new-instance v0, Ljava/lang/NullPointerException;

    .line 436
    .line 437
    const-string v1, "Null generator"

    .line 438
    .line 439
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 440
    .line 441
    .line 442
    throw v0

    .line 443
    :pswitch_4
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->beginObject()V

    .line 444
    .line 445
    .line 446
    move-object/from16 v2, v21

    .line 447
    .line 448
    :goto_7
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 449
    .line 450
    .line 451
    move-result v13

    .line 452
    if-eqz v13, :cond_1b

    .line 453
    .line 454
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v13

    .line 458
    invoke-virtual {v13, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 459
    .line 460
    .line 461
    move-result v13

    .line 462
    if-eqz v13, :cond_1a

    .line 463
    .line 464
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v2

    .line 468
    if-eqz v2, :cond_19

    .line 469
    .line 470
    goto :goto_7

    .line 471
    :cond_19
    new-instance v0, Ljava/lang/NullPointerException;

    .line 472
    .line 473
    invoke-direct {v0, v14}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 474
    .line 475
    .line 476
    throw v0

    .line 477
    :cond_1a
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->skipValue()V

    .line 478
    .line 479
    .line 480
    goto :goto_7

    .line 481
    :cond_1b
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->endObject()V

    .line 482
    .line 483
    .line 484
    if-eqz v2, :cond_1c

    .line 485
    .line 486
    new-instance v13, Lyg/A;

    .line 487
    .line 488
    invoke-direct {v13, v2}, Lyg/A;-><init>(Ljava/lang/String;)V

    .line 489
    .line 490
    .line 491
    iput-object v13, v11, Lyg/h$a;->h:Lyg/F$e$f;

    .line 492
    .line 493
    goto/16 :goto_13

    .line 494
    .line 495
    :cond_1c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 496
    .line 497
    const-string v1, "Missing required properties: identifier"

    .line 498
    .line 499
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    throw v0

    .line 503
    :pswitch_5
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->beginObject()V

    .line 504
    .line 505
    .line 506
    move-object/from16 v26, v21

    .line 507
    .line 508
    move-object/from16 v27, v26

    .line 509
    .line 510
    move-object/from16 v28, v27

    .line 511
    .line 512
    move-object/from16 v29, v28

    .line 513
    .line 514
    move-object/from16 v30, v29

    .line 515
    .line 516
    move-object/from16 v31, v30

    .line 517
    .line 518
    :goto_8
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 519
    .line 520
    .line 521
    move-result v13

    .line 522
    if-eqz v13, :cond_25

    .line 523
    .line 524
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 525
    .line 526
    .line 527
    move-result-object v13

    .line 528
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 529
    .line 530
    .line 531
    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    .line 532
    .line 533
    .line 534
    move-result v15

    .line 535
    sparse-switch v15, :sswitch_data_2

    .line 536
    .line 537
    .line 538
    :goto_9
    move/from16 v13, v16

    .line 539
    .line 540
    goto :goto_a

    .line 541
    :sswitch_18
    invoke-virtual {v13, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 542
    .line 543
    .line 544
    move-result v13

    .line 545
    if-nez v13, :cond_1d

    .line 546
    .line 547
    goto :goto_9

    .line 548
    :cond_1d
    const/4 v13, 0x5

    .line 549
    goto :goto_a

    .line 550
    :sswitch_19
    invoke-virtual {v13, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 551
    .line 552
    .line 553
    move-result v13

    .line 554
    if-nez v13, :cond_1e

    .line 555
    .line 556
    goto :goto_9

    .line 557
    :cond_1e
    move/from16 v13, v23

    .line 558
    .line 559
    goto :goto_a

    .line 560
    :sswitch_1a
    invoke-virtual {v13, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 561
    .line 562
    .line 563
    move-result v13

    .line 564
    if-nez v13, :cond_1f

    .line 565
    .line 566
    goto :goto_9

    .line 567
    :cond_1f
    const/4 v13, 0x3

    .line 568
    goto :goto_a

    .line 569
    :sswitch_1b
    const-string v15, "developmentPlatformVersion"

    .line 570
    .line 571
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 572
    .line 573
    .line 574
    move-result v13

    .line 575
    if-nez v13, :cond_20

    .line 576
    .line 577
    goto :goto_9

    .line 578
    :cond_20
    move v13, v1

    .line 579
    goto :goto_a

    .line 580
    :sswitch_1c
    const-string v15, "developmentPlatform"

    .line 581
    .line 582
    invoke-virtual {v13, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    move-result v13

    .line 586
    if-nez v13, :cond_21

    .line 587
    .line 588
    goto :goto_9

    .line 589
    :cond_21
    move/from16 v13, v17

    .line 590
    .line 591
    goto :goto_a

    .line 592
    :sswitch_1d
    invoke-virtual {v13, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 593
    .line 594
    .line 595
    move-result v13

    .line 596
    if-nez v13, :cond_22

    .line 597
    .line 598
    goto :goto_9

    .line 599
    :cond_22
    const/4 v13, 0x0

    .line 600
    :goto_a
    packed-switch v13, :pswitch_data_2

    .line 601
    .line 602
    .line 603
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->skipValue()V

    .line 604
    .line 605
    .line 606
    goto :goto_8

    .line 607
    :pswitch_6
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 608
    .line 609
    .line 610
    move-result-object v28

    .line 611
    goto :goto_8

    .line 612
    :pswitch_7
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 613
    .line 614
    .line 615
    move-result-object v29

    .line 616
    goto :goto_8

    .line 617
    :pswitch_8
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object v27

    .line 621
    if-eqz v27, :cond_23

    .line 622
    .line 623
    goto :goto_8

    .line 624
    :cond_23
    new-instance v0, Ljava/lang/NullPointerException;

    .line 625
    .line 626
    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    throw v0

    .line 630
    :pswitch_9
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    move-result-object v31

    .line 634
    goto :goto_8

    .line 635
    :pswitch_a
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v30

    .line 639
    goto :goto_8

    .line 640
    :pswitch_b
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v26

    .line 644
    if-eqz v26, :cond_24

    .line 645
    .line 646
    goto/16 :goto_8

    .line 647
    .line 648
    :cond_24
    new-instance v0, Ljava/lang/NullPointerException;

    .line 649
    .line 650
    invoke-direct {v0, v14}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 651
    .line 652
    .line 653
    throw v0

    .line 654
    :cond_25
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->endObject()V

    .line 655
    .line 656
    .line 657
    if-eqz v26, :cond_27

    .line 658
    .line 659
    if-nez v27, :cond_26

    .line 660
    .line 661
    goto :goto_b

    .line 662
    :cond_26
    new-instance v25, Lyg/i;

    .line 663
    .line 664
    invoke-direct/range {v25 .. v31}, Lyg/i;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 665
    .line 666
    .line 667
    move-object/from16 v2, v25

    .line 668
    .line 669
    iput-object v2, v11, Lyg/h$a;->g:Lyg/F$e$a;

    .line 670
    .line 671
    goto/16 :goto_13

    .line 672
    .line 673
    :cond_27
    :goto_b
    new-instance v0, Ljava/lang/StringBuilder;

    .line 674
    .line 675
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 676
    .line 677
    .line 678
    if-nez v26, :cond_28

    .line 679
    .line 680
    const-string v1, " identifier"

    .line 681
    .line 682
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 683
    .line 684
    .line 685
    :cond_28
    if-nez v27, :cond_29

    .line 686
    .line 687
    const-string v1, " version"

    .line 688
    .line 689
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 690
    .line 691
    .line 692
    :cond_29
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 693
    .line 694
    const-string v2, "Missing required properties:"

    .line 695
    .line 696
    invoke-static {v2, v0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 697
    .line 698
    .line 699
    move-result-object v0

    .line 700
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 701
    .line 702
    .line 703
    throw v1

    .line 704
    :pswitch_c
    new-instance v13, Lyg/z$a;

    .line 705
    .line 706
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 707
    .line 708
    .line 709
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->beginObject()V

    .line 710
    .line 711
    .line 712
    :goto_c
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 713
    .line 714
    .line 715
    move-result v14

    .line 716
    if-eqz v14, :cond_30

    .line 717
    .line 718
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 719
    .line 720
    .line 721
    move-result-object v14

    .line 722
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 723
    .line 724
    .line 725
    invoke-virtual {v14}, Ljava/lang/String;->hashCode()I

    .line 726
    .line 727
    .line 728
    move-result v15

    .line 729
    sparse-switch v15, :sswitch_data_3

    .line 730
    .line 731
    .line 732
    :goto_d
    move/from16 v14, v16

    .line 733
    .line 734
    goto :goto_e

    .line 735
    :sswitch_1e
    invoke-virtual {v14, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 736
    .line 737
    .line 738
    move-result v14

    .line 739
    if-nez v14, :cond_2a

    .line 740
    .line 741
    goto :goto_d

    .line 742
    :cond_2a
    const/4 v14, 0x3

    .line 743
    goto :goto_e

    .line 744
    :sswitch_1f
    invoke-virtual {v14, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 745
    .line 746
    .line 747
    move-result v14

    .line 748
    if-nez v14, :cond_2b

    .line 749
    .line 750
    goto :goto_d

    .line 751
    :cond_2b
    move v14, v1

    .line 752
    goto :goto_e

    .line 753
    :sswitch_20
    const-string v15, "jailbroken"

    .line 754
    .line 755
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 756
    .line 757
    .line 758
    move-result v14

    .line 759
    if-nez v14, :cond_2c

    .line 760
    .line 761
    goto :goto_d

    .line 762
    :cond_2c
    move/from16 v14, v17

    .line 763
    .line 764
    goto :goto_e

    .line 765
    :sswitch_21
    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 766
    .line 767
    .line 768
    move-result v14

    .line 769
    if-nez v14, :cond_2d

    .line 770
    .line 771
    goto :goto_d

    .line 772
    :cond_2d
    const/4 v14, 0x0

    .line 773
    :goto_e
    packed-switch v14, :pswitch_data_3

    .line 774
    .line 775
    .line 776
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->skipValue()V

    .line 777
    .line 778
    .line 779
    goto :goto_c

    .line 780
    :pswitch_d
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextInt()I

    .line 781
    .line 782
    .line 783
    move-result v14

    .line 784
    iput v14, v13, Lyg/z$a;->a:I

    .line 785
    .line 786
    iget-byte v14, v13, Lyg/z$a;->e:B

    .line 787
    .line 788
    or-int/lit8 v14, v14, 0x1

    .line 789
    .line 790
    int-to-byte v14, v14

    .line 791
    iput-byte v14, v13, Lyg/z$a;->e:B

    .line 792
    .line 793
    goto :goto_c

    .line 794
    :pswitch_e
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 795
    .line 796
    .line 797
    move-result-object v14

    .line 798
    if-eqz v14, :cond_2e

    .line 799
    .line 800
    iput-object v14, v13, Lyg/z$a;->b:Ljava/lang/String;

    .line 801
    .line 802
    goto :goto_c

    .line 803
    :cond_2e
    new-instance v0, Ljava/lang/NullPointerException;

    .line 804
    .line 805
    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 806
    .line 807
    .line 808
    throw v0

    .line 809
    :pswitch_f
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextBoolean()Z

    .line 810
    .line 811
    .line 812
    move-result v14

    .line 813
    iput-boolean v14, v13, Lyg/z$a;->d:Z

    .line 814
    .line 815
    iget-byte v14, v13, Lyg/z$a;->e:B

    .line 816
    .line 817
    or-int/2addr v14, v1

    .line 818
    int-to-byte v14, v14

    .line 819
    iput-byte v14, v13, Lyg/z$a;->e:B

    .line 820
    .line 821
    goto :goto_c

    .line 822
    :pswitch_10
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 823
    .line 824
    .line 825
    move-result-object v14

    .line 826
    if-eqz v14, :cond_2f

    .line 827
    .line 828
    iput-object v14, v13, Lyg/z$a;->c:Ljava/lang/String;

    .line 829
    .line 830
    goto :goto_c

    .line 831
    :cond_2f
    new-instance v0, Ljava/lang/NullPointerException;

    .line 832
    .line 833
    invoke-direct {v0, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 834
    .line 835
    .line 836
    throw v0

    .line 837
    :cond_30
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->endObject()V

    .line 838
    .line 839
    .line 840
    invoke-virtual {v13}, Lyg/z$a;->a()Lyg/z;

    .line 841
    .line 842
    .line 843
    move-result-object v2

    .line 844
    iput-object v2, v11, Lyg/h$a;->i:Lyg/F$e$e;

    .line 845
    .line 846
    goto/16 :goto_13

    .line 847
    .line 848
    :pswitch_11
    new-instance v2, Ljava/util/ArrayList;

    .line 849
    .line 850
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 851
    .line 852
    .line 853
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->beginArray()V

    .line 854
    .line 855
    .line 856
    :goto_f
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 857
    .line 858
    .line 859
    move-result v13

    .line 860
    if-eqz v13, :cond_31

    .line 861
    .line 862
    invoke-static/range {p0 .. p0}, Lzg/a;->e(Landroid/util/JsonReader;)Lyg/l;

    .line 863
    .line 864
    .line 865
    move-result-object v13

    .line 866
    invoke-virtual {v2, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 867
    .line 868
    .line 869
    goto :goto_f

    .line 870
    :cond_31
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->endArray()V

    .line 871
    .line 872
    .line 873
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 874
    .line 875
    .line 876
    move-result-object v2

    .line 877
    iput-object v2, v11, Lyg/h$a;->k:Ljava/util/List;

    .line 878
    .line 879
    goto/16 :goto_13

    .line 880
    .line 881
    :pswitch_12
    new-instance v2, Lyg/k$a;

    .line 882
    .line 883
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 884
    .line 885
    .line 886
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->beginObject()V

    .line 887
    .line 888
    .line 889
    :goto_10
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 890
    .line 891
    .line 892
    move-result v13

    .line 893
    if-eqz v13, :cond_3e

    .line 894
    .line 895
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 896
    .line 897
    .line 898
    move-result-object v13

    .line 899
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 900
    .line 901
    .line 902
    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    .line 903
    .line 904
    .line 905
    move-result v14

    .line 906
    sparse-switch v14, :sswitch_data_4

    .line 907
    .line 908
    .line 909
    :goto_11
    move/from16 v13, v16

    .line 910
    .line 911
    goto/16 :goto_12

    .line 912
    .line 913
    :sswitch_22
    const-string v14, "modelClass"

    .line 914
    .line 915
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 916
    .line 917
    .line 918
    move-result v13

    .line 919
    if-nez v13, :cond_32

    .line 920
    .line 921
    goto :goto_11

    .line 922
    :cond_32
    move/from16 v13, v20

    .line 923
    .line 924
    goto/16 :goto_12

    .line 925
    .line 926
    :sswitch_23
    const-string v14, "state"

    .line 927
    .line 928
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 929
    .line 930
    .line 931
    move-result v13

    .line 932
    if-nez v13, :cond_33

    .line 933
    .line 934
    goto :goto_11

    .line 935
    :cond_33
    const/4 v13, 0x7

    .line 936
    goto :goto_12

    .line 937
    :sswitch_24
    const-string v14, "model"

    .line 938
    .line 939
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 940
    .line 941
    .line 942
    move-result v13

    .line 943
    if-nez v13, :cond_34

    .line 944
    .line 945
    goto :goto_11

    .line 946
    :cond_34
    const/4 v13, 0x6

    .line 947
    goto :goto_12

    .line 948
    :sswitch_25
    const-string v14, "cores"

    .line 949
    .line 950
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 951
    .line 952
    .line 953
    move-result v13

    .line 954
    if-nez v13, :cond_35

    .line 955
    .line 956
    goto :goto_11

    .line 957
    :cond_35
    const/4 v13, 0x5

    .line 958
    goto :goto_12

    .line 959
    :sswitch_26
    const-string v14, "diskSpace"

    .line 960
    .line 961
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 962
    .line 963
    .line 964
    move-result v13

    .line 965
    if-nez v13, :cond_36

    .line 966
    .line 967
    goto :goto_11

    .line 968
    :cond_36
    move/from16 v13, v23

    .line 969
    .line 970
    goto :goto_12

    .line 971
    :sswitch_27
    const-string v14, "arch"

    .line 972
    .line 973
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 974
    .line 975
    .line 976
    move-result v13

    .line 977
    if-nez v13, :cond_37

    .line 978
    .line 979
    goto :goto_11

    .line 980
    :cond_37
    const/4 v13, 0x3

    .line 981
    goto :goto_12

    .line 982
    :sswitch_28
    const-string v14, "ram"

    .line 983
    .line 984
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 985
    .line 986
    .line 987
    move-result v13

    .line 988
    if-nez v13, :cond_38

    .line 989
    .line 990
    goto :goto_11

    .line 991
    :cond_38
    move v13, v1

    .line 992
    goto :goto_12

    .line 993
    :sswitch_29
    const-string v14, "manufacturer"

    .line 994
    .line 995
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 996
    .line 997
    .line 998
    move-result v13

    .line 999
    if-nez v13, :cond_39

    .line 1000
    .line 1001
    goto :goto_11

    .line 1002
    :cond_39
    move/from16 v13, v17

    .line 1003
    .line 1004
    goto :goto_12

    .line 1005
    :sswitch_2a
    const-string v14, "simulator"

    .line 1006
    .line 1007
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1008
    .line 1009
    .line 1010
    move-result v13

    .line 1011
    if-nez v13, :cond_3a

    .line 1012
    .line 1013
    goto :goto_11

    .line 1014
    :cond_3a
    const/4 v13, 0x0

    .line 1015
    :goto_12
    packed-switch v13, :pswitch_data_4

    .line 1016
    .line 1017
    .line 1018
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->skipValue()V

    .line 1019
    .line 1020
    .line 1021
    goto/16 :goto_10

    .line 1022
    .line 1023
    :pswitch_13
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v13

    .line 1027
    if-eqz v13, :cond_3b

    .line 1028
    .line 1029
    iput-object v13, v2, Lyg/k$a;->i:Ljava/lang/String;

    .line 1030
    .line 1031
    goto/16 :goto_10

    .line 1032
    .line 1033
    :cond_3b
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1034
    .line 1035
    const-string v1, "Null modelClass"

    .line 1036
    .line 1037
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1038
    .line 1039
    .line 1040
    throw v0

    .line 1041
    :pswitch_14
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextInt()I

    .line 1042
    .line 1043
    .line 1044
    move-result v13

    .line 1045
    iput v13, v2, Lyg/k$a;->g:I

    .line 1046
    .line 1047
    iget-byte v13, v2, Lyg/k$a;->j:B

    .line 1048
    .line 1049
    or-int/lit8 v13, v13, 0x20

    .line 1050
    .line 1051
    int-to-byte v13, v13

    .line 1052
    iput-byte v13, v2, Lyg/k$a;->j:B

    .line 1053
    .line 1054
    goto/16 :goto_10

    .line 1055
    .line 1056
    :pswitch_15
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v13

    .line 1060
    if-eqz v13, :cond_3c

    .line 1061
    .line 1062
    iput-object v13, v2, Lyg/k$a;->b:Ljava/lang/String;

    .line 1063
    .line 1064
    goto/16 :goto_10

    .line 1065
    .line 1066
    :cond_3c
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1067
    .line 1068
    const-string v1, "Null model"

    .line 1069
    .line 1070
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1071
    .line 1072
    .line 1073
    throw v0

    .line 1074
    :pswitch_16
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextInt()I

    .line 1075
    .line 1076
    .line 1077
    move-result v13

    .line 1078
    iput v13, v2, Lyg/k$a;->c:I

    .line 1079
    .line 1080
    iget-byte v13, v2, Lyg/k$a;->j:B

    .line 1081
    .line 1082
    or-int/2addr v13, v1

    .line 1083
    int-to-byte v13, v13

    .line 1084
    iput-byte v13, v2, Lyg/k$a;->j:B

    .line 1085
    .line 1086
    goto/16 :goto_10

    .line 1087
    .line 1088
    :pswitch_17
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextLong()J

    .line 1089
    .line 1090
    .line 1091
    move-result-wide v13

    .line 1092
    iput-wide v13, v2, Lyg/k$a;->e:J

    .line 1093
    .line 1094
    iget-byte v13, v2, Lyg/k$a;->j:B

    .line 1095
    .line 1096
    or-int/lit8 v13, v13, 0x8

    .line 1097
    .line 1098
    int-to-byte v13, v13

    .line 1099
    iput-byte v13, v2, Lyg/k$a;->j:B

    .line 1100
    .line 1101
    goto/16 :goto_10

    .line 1102
    .line 1103
    :pswitch_18
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextInt()I

    .line 1104
    .line 1105
    .line 1106
    move-result v13

    .line 1107
    iput v13, v2, Lyg/k$a;->a:I

    .line 1108
    .line 1109
    iget-byte v13, v2, Lyg/k$a;->j:B

    .line 1110
    .line 1111
    or-int/lit8 v13, v13, 0x1

    .line 1112
    .line 1113
    int-to-byte v13, v13

    .line 1114
    iput-byte v13, v2, Lyg/k$a;->j:B

    .line 1115
    .line 1116
    goto/16 :goto_10

    .line 1117
    .line 1118
    :pswitch_19
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextLong()J

    .line 1119
    .line 1120
    .line 1121
    move-result-wide v13

    .line 1122
    iput-wide v13, v2, Lyg/k$a;->d:J

    .line 1123
    .line 1124
    iget-byte v13, v2, Lyg/k$a;->j:B

    .line 1125
    .line 1126
    or-int/lit8 v13, v13, 0x4

    .line 1127
    .line 1128
    int-to-byte v13, v13

    .line 1129
    iput-byte v13, v2, Lyg/k$a;->j:B

    .line 1130
    .line 1131
    goto/16 :goto_10

    .line 1132
    .line 1133
    :pswitch_1a
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v13

    .line 1137
    if-eqz v13, :cond_3d

    .line 1138
    .line 1139
    iput-object v13, v2, Lyg/k$a;->h:Ljava/lang/String;

    .line 1140
    .line 1141
    goto/16 :goto_10

    .line 1142
    .line 1143
    :cond_3d
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1144
    .line 1145
    const-string v1, "Null manufacturer"

    .line 1146
    .line 1147
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1148
    .line 1149
    .line 1150
    throw v0

    .line 1151
    :pswitch_1b
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextBoolean()Z

    .line 1152
    .line 1153
    .line 1154
    move-result v13

    .line 1155
    iput-boolean v13, v2, Lyg/k$a;->f:Z

    .line 1156
    .line 1157
    iget-byte v13, v2, Lyg/k$a;->j:B

    .line 1158
    .line 1159
    or-int/lit8 v13, v13, 0x10

    .line 1160
    .line 1161
    int-to-byte v13, v13

    .line 1162
    iput-byte v13, v2, Lyg/k$a;->j:B

    .line 1163
    .line 1164
    goto/16 :goto_10

    .line 1165
    .line 1166
    :cond_3e
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->endObject()V

    .line 1167
    .line 1168
    .line 1169
    invoke-virtual {v2}, Lyg/k$a;->a()Lyg/k;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v2

    .line 1173
    iput-object v2, v11, Lyg/h$a;->j:Lyg/F$e$c;

    .line 1174
    .line 1175
    goto :goto_13

    .line 1176
    :pswitch_1c
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextLong()J

    .line 1177
    .line 1178
    .line 1179
    move-result-wide v13

    .line 1180
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v2

    .line 1184
    iput-object v2, v11, Lyg/h$a;->e:Ljava/lang/Long;

    .line 1185
    .line 1186
    goto :goto_13

    .line 1187
    :pswitch_1d
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v2

    .line 1191
    invoke-static {v2, v1}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 1192
    .line 1193
    .line 1194
    move-result-object v2

    .line 1195
    new-instance v13, Ljava/lang/String;

    .line 1196
    .line 1197
    sget-object v14, Lyg/F;->a:Ljava/nio/charset/Charset;

    .line 1198
    .line 1199
    invoke-direct {v13, v2, v14}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 1200
    .line 1201
    .line 1202
    iput-object v13, v11, Lyg/h$a;->b:Ljava/lang/String;

    .line 1203
    .line 1204
    goto :goto_13

    .line 1205
    :pswitch_1e
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v2

    .line 1209
    iput-object v2, v11, Lyg/h$a;->c:Ljava/lang/String;

    .line 1210
    .line 1211
    goto :goto_13

    .line 1212
    :pswitch_1f
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextLong()J

    .line 1213
    .line 1214
    .line 1215
    move-result-wide v13

    .line 1216
    iput-wide v13, v11, Lyg/h$a;->d:J

    .line 1217
    .line 1218
    iget-byte v2, v11, Lyg/h$a;->m:B

    .line 1219
    .line 1220
    or-int/lit8 v2, v2, 0x1

    .line 1221
    .line 1222
    int-to-byte v2, v2

    .line 1223
    iput-byte v2, v11, Lyg/h$a;->m:B

    .line 1224
    .line 1225
    :goto_13
    const/4 v2, 0x0

    .line 1226
    goto/16 :goto_4

    .line 1227
    .line 1228
    :cond_3f
    const/16 v23, 0x4

    .line 1229
    .line 1230
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->endObject()V

    .line 1231
    .line 1232
    .line 1233
    invoke-virtual {v11}, Lyg/h$a;->a()Lyg/h;

    .line 1234
    .line 1235
    .line 1236
    move-result-object v2

    .line 1237
    iput-object v2, v10, Lyg/b$a;->j:Lyg/F$e;

    .line 1238
    .line 1239
    goto/16 :goto_3

    .line 1240
    .line 1241
    :pswitch_20
    const/16 v23, 0x4

    .line 1242
    .line 1243
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1244
    .line 1245
    .line 1246
    move-result-object v2

    .line 1247
    if-eqz v2, :cond_40

    .line 1248
    .line 1249
    iput-object v2, v10, Lyg/b$a;->i:Ljava/lang/String;

    .line 1250
    .line 1251
    goto/16 :goto_3

    .line 1252
    .line 1253
    :cond_40
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1254
    .line 1255
    const-string v1, "Null displayVersion"

    .line 1256
    .line 1257
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1258
    .line 1259
    .line 1260
    throw v0

    .line 1261
    :pswitch_21
    const/16 v23, 0x4

    .line 1262
    .line 1263
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextInt()I

    .line 1264
    .line 1265
    .line 1266
    move-result v2

    .line 1267
    iput v2, v10, Lyg/b$a;->c:I

    .line 1268
    .line 1269
    iget-byte v2, v10, Lyg/b$a;->m:B

    .line 1270
    .line 1271
    or-int/lit8 v2, v2, 0x1

    .line 1272
    .line 1273
    int-to-byte v2, v2

    .line 1274
    iput-byte v2, v10, Lyg/b$a;->m:B

    .line 1275
    .line 1276
    goto/16 :goto_3

    .line 1277
    .line 1278
    :pswitch_22
    const/16 v23, 0x4

    .line 1279
    .line 1280
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1281
    .line 1282
    .line 1283
    move-result-object v2

    .line 1284
    iput-object v2, v10, Lyg/b$a;->e:Ljava/lang/String;

    .line 1285
    .line 1286
    goto/16 :goto_3

    .line 1287
    .line 1288
    :pswitch_23
    const/16 v23, 0x4

    .line 1289
    .line 1290
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v2

    .line 1294
    if-eqz v2, :cond_41

    .line 1295
    .line 1296
    iput-object v2, v10, Lyg/b$a;->d:Ljava/lang/String;

    .line 1297
    .line 1298
    goto/16 :goto_3

    .line 1299
    .line 1300
    :cond_41
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1301
    .line 1302
    const-string v1, "Null installationUuid"

    .line 1303
    .line 1304
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1305
    .line 1306
    .line 1307
    throw v0

    .line 1308
    :pswitch_24
    const/16 v23, 0x4

    .line 1309
    .line 1310
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1311
    .line 1312
    .line 1313
    move-result-object v2

    .line 1314
    if-eqz v2, :cond_42

    .line 1315
    .line 1316
    iput-object v2, v10, Lyg/b$a;->b:Ljava/lang/String;

    .line 1317
    .line 1318
    goto/16 :goto_3

    .line 1319
    .line 1320
    :cond_42
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1321
    .line 1322
    const-string v1, "Null gmpAppId"

    .line 1323
    .line 1324
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1325
    .line 1326
    .line 1327
    throw v0

    .line 1328
    :pswitch_25
    const/16 v23, 0x4

    .line 1329
    .line 1330
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1331
    .line 1332
    .line 1333
    move-result-object v2

    .line 1334
    iput-object v2, v10, Lyg/b$a;->f:Ljava/lang/String;

    .line 1335
    .line 1336
    goto/16 :goto_3

    .line 1337
    .line 1338
    :pswitch_26
    const/16 v23, 0x4

    .line 1339
    .line 1340
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1341
    .line 1342
    .line 1343
    move-result-object v2

    .line 1344
    if-eqz v2, :cond_43

    .line 1345
    .line 1346
    iput-object v2, v10, Lyg/b$a;->h:Ljava/lang/String;

    .line 1347
    .line 1348
    goto/16 :goto_3

    .line 1349
    .line 1350
    :cond_43
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1351
    .line 1352
    invoke-direct {v0, v12}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1353
    .line 1354
    .line 1355
    throw v0

    .line 1356
    :pswitch_27
    const/16 v23, 0x4

    .line 1357
    .line 1358
    invoke-static/range {p0 .. p0}, Lzg/a;->c(Landroid/util/JsonReader;)Lyg/c;

    .line 1359
    .line 1360
    .line 1361
    move-result-object v2

    .line 1362
    iput-object v2, v10, Lyg/b$a;->l:Lyg/F$a;

    .line 1363
    .line 1364
    goto/16 :goto_3

    .line 1365
    .line 1366
    :pswitch_28
    const/16 v23, 0x4

    .line 1367
    .line 1368
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1369
    .line 1370
    .line 1371
    move-result-object v2

    .line 1372
    iput-object v2, v10, Lyg/b$a;->g:Ljava/lang/String;

    .line 1373
    .line 1374
    goto/16 :goto_3

    .line 1375
    .line 1376
    :pswitch_29
    const/16 v23, 0x4

    .line 1377
    .line 1378
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v2

    .line 1382
    if-eqz v2, :cond_44

    .line 1383
    .line 1384
    iput-object v2, v10, Lyg/b$a;->a:Ljava/lang/String;

    .line 1385
    .line 1386
    goto/16 :goto_3

    .line 1387
    .line 1388
    :cond_44
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1389
    .line 1390
    const-string v1, "Null sdkVersion"

    .line 1391
    .line 1392
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1393
    .line 1394
    .line 1395
    throw v0

    .line 1396
    :pswitch_2a
    const/16 v23, 0x4

    .line 1397
    .line 1398
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->beginObject()V

    .line 1399
    .line 1400
    .line 1401
    move-object/from16 v2, v21

    .line 1402
    .line 1403
    move-object v11, v2

    .line 1404
    :goto_14
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 1405
    .line 1406
    .line 1407
    move-result v12

    .line 1408
    if-eqz v12, :cond_48

    .line 1409
    .line 1410
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 1411
    .line 1412
    .line 1413
    move-result-object v12

    .line 1414
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1415
    .line 1416
    .line 1417
    const-string v13, "files"

    .line 1418
    .line 1419
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1420
    .line 1421
    .line 1422
    move-result v13

    .line 1423
    if-nez v13, :cond_46

    .line 1424
    .line 1425
    const-string v13, "orgId"

    .line 1426
    .line 1427
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1428
    .line 1429
    .line 1430
    move-result v12

    .line 1431
    if-nez v12, :cond_45

    .line 1432
    .line 1433
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->skipValue()V

    .line 1434
    .line 1435
    .line 1436
    :goto_15
    move-object/from16 v12, p0

    .line 1437
    .line 1438
    goto :goto_14

    .line 1439
    :cond_45
    invoke-virtual/range {p0 .. p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 1440
    .line 1441
    .line 1442
    move-result-object v11

    .line 1443
    goto :goto_15

    .line 1444
    :cond_46
    new-instance v2, LF9/g;

    .line 1445
    .line 1446
    invoke-direct {v2, v9}, LF9/g;-><init>(I)V

    .line 1447
    .line 1448
    .line 1449
    move-object/from16 v12, p0

    .line 1450
    .line 1451
    invoke-static {v12, v2}, Lzg/a;->d(Landroid/util/JsonReader;Lzg/a$a;)Ljava/util/List;

    .line 1452
    .line 1453
    .line 1454
    move-result-object v2

    .line 1455
    if-eqz v2, :cond_47

    .line 1456
    .line 1457
    goto :goto_14

    .line 1458
    :cond_47
    new-instance v0, Ljava/lang/NullPointerException;

    .line 1459
    .line 1460
    const-string v1, "Null files"

    .line 1461
    .line 1462
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 1463
    .line 1464
    .line 1465
    throw v0

    .line 1466
    :cond_48
    move-object/from16 v12, p0

    .line 1467
    .line 1468
    invoke-virtual {v12}, Landroid/util/JsonReader;->endObject()V

    .line 1469
    .line 1470
    .line 1471
    if-eqz v2, :cond_49

    .line 1472
    .line 1473
    new-instance v13, Lyg/f;

    .line 1474
    .line 1475
    invoke-direct {v13, v2, v11}, Lyg/f;-><init>(Ljava/util/List;Ljava/lang/String;)V

    .line 1476
    .line 1477
    .line 1478
    iput-object v13, v10, Lyg/b$a;->k:Lyg/F$d;

    .line 1479
    .line 1480
    :goto_16
    const/4 v2, 0x0

    .line 1481
    goto/16 :goto_0

    .line 1482
    .line 1483
    :cond_49
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1484
    .line 1485
    const-string v1, "Missing required properties: files"

    .line 1486
    .line 1487
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1488
    .line 1489
    .line 1490
    throw v0

    .line 1491
    :cond_4a
    move-object/from16 v12, p0

    .line 1492
    .line 1493
    invoke-virtual {v12}, Landroid/util/JsonReader;->endObject()V

    .line 1494
    .line 1495
    .line 1496
    invoke-virtual {v10}, Lyg/b$a;->a()Lyg/b;

    .line 1497
    .line 1498
    .line 1499
    move-result-object v0

    .line 1500
    return-object v0

    .line 1501
    :sswitch_data_0
    .sparse-switch
        -0x7e43cda7 -> :sswitch_b
        -0x74fb5cc2 -> :sswitch_a
        -0x71ad57ad -> :sswitch_9
        -0x51f6ffd3 -> :sswitch_8
        -0x36578976 -> :sswitch_7
        -0x17f5db26 -> :sswitch_6
        0x14879cf2 -> :sswitch_5
        0x2ae81915 -> :sswitch_4
        0x3e71e6dc -> :sswitch_3
        0x6fbd6873 -> :sswitch_2
        0x75c19db6 -> :sswitch_1
        0x76508296 -> :sswitch_0
    .end sparse-switch

    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_0
    .end packed-switch

    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    :sswitch_data_1
    .sparse-switch
        -0x7ee2d36c -> :sswitch_17
        -0x71ad57ad -> :sswitch_16
        -0x60775357 -> :sswitch_15
        -0x5fc4f373 -> :sswitch_14
        -0x4f94e1aa -> :sswitch_13
        -0x4cf81ee7 -> :sswitch_12
        0xde4 -> :sswitch_11
        0x17a21 -> :sswitch_10
        0x36ebcb -> :sswitch_f
        0x111a9ad3 -> :sswitch_e
        0x3d1e2286 -> :sswitch_d
        0x7a02fcad -> :sswitch_c
    .end sparse-switch

    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_12
        :pswitch_11
        :pswitch_c
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    :sswitch_data_2
    .sparse-switch
        -0x60775357 -> :sswitch_1d
        -0x1ef60132 -> :sswitch_1c
        0xcbc122a -> :sswitch_1b
        0x14f51cd8 -> :sswitch_1a
        0x2ae81915 -> :sswitch_19
        0x75c19db6 -> :sswitch_18
    .end sparse-switch

    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    :sswitch_data_3
    .sparse-switch
        -0x36578976 -> :sswitch_21
        -0x11773b11 -> :sswitch_20
        0x14f51cd8 -> :sswitch_1f
        0x6fbd6873 -> :sswitch_1e
    .end sparse-switch

    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
    .end packed-switch

    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    :sswitch_data_4
    .sparse-switch
        -0x7618bbfc -> :sswitch_2a
        -0x7561dc2f -> :sswitch_29
        0x1b81e -> :sswitch_28
        0x2dd056 -> :sswitch_27
        0x4dfed69 -> :sswitch_26
        0x5a744b4 -> :sswitch_25
        0x633fb29 -> :sswitch_24
        0x68ac491 -> :sswitch_23
        0x7bea4fcf -> :sswitch_22
    .end sparse-switch

    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    :pswitch_data_4
    .packed-switch 0x0
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
    .end packed-switch
.end method

.method public static i(Ljava/lang/String;)Lyg/b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Landroid/util/JsonReader;

    .line 2
    .line 3
    new-instance v1, Ljava/io/StringReader;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Landroid/util/JsonReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    :try_start_1
    invoke-static {v0}, Lzg/a;->h(Landroid/util/JsonReader;)Lyg/b;

    .line 12
    .line 13
    .line 14
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    :try_start_2
    invoke-virtual {v0}, Landroid/util/JsonReader;->close()V
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_0

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    :try_start_3
    invoke-virtual {v0}, Landroid/util/JsonReader;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_1
    move-exception v0

    .line 25
    :try_start_4
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    throw p0
    :try_end_4
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_0

    .line 29
    :catch_0
    move-exception p0

    .line 30
    new-instance v0, Ljava/io/IOException;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    throw v0
.end method
