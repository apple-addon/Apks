.class public final Lׅ/so0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:J

.field public final B:Lׅ/tf1;

.field public H:Ljava/lang/String;

.field public K:Ljava/lang/String;

.field public P:Ljava/lang/String;

.field public X:Ljava/lang/String;

.field public p:J

.field public x:Z

.field public y:Ljava/lang/String;

.field public А:Z

.field public final В:J

.field public К:J

.field public Н:Ljava/lang/String;

.field public О:Lׅ/po0;

.field public Р:Ljava/lang/String;

.field public Х:I

.field public р:J

.field public у:Ljava/lang/String;

.field public х:J


# direct methods
.method public constructor <init>(Lׅ/tf1;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Lׅ/so0;->В:J

    .line 5
    .line 6
    iput-object p1, p0, Lׅ/so0;->B:Lׅ/tf1;

    .line 7
    .line 8
    const/4 p1, -0x1

    .line 9
    iput p1, p0, Lׅ/so0;->Х:I

    .line 10
    .line 11
    const-wide/high16 p1, -0x8000000000000000L

    .line 12
    .line 13
    iput-wide p1, p0, Lׅ/so0;->К:J

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/so0;->А:Z

    .line 4
    .line 5
    iget-wide v2, v0, Lׅ/so0;->A:J

    .line 6
    .line 7
    iget-wide v4, v0, Lׅ/so0;->х:J

    .line 8
    .line 9
    iget v6, v0, Lׅ/so0;->Х:I

    .line 10
    .line 11
    iget-object v7, v0, Lׅ/so0;->X:Ljava/lang/String;

    .line 12
    .line 13
    iget-boolean v8, v0, Lׅ/so0;->x:Z

    .line 14
    .line 15
    iget-object v9, v0, Lׅ/so0;->y:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v10, v0, Lׅ/so0;->у:Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v10, :cond_0

    .line 20
    .line 21
    const/16 v11, 0x20

    .line 22
    .line 23
    invoke-static {v10, v11}, Lkotlin/text/StringsKt;->take(Ljava/lang/String;I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v10

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v10, 0x0

    .line 29
    :goto_0
    iget-wide v11, v0, Lׅ/so0;->К:J

    .line 30
    .line 31
    iget-object v13, v0, Lׅ/so0;->K:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v14, v0, Lׅ/so0;->Н:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v15, v0, Lׅ/so0;->H:Ljava/lang/String;

    .line 36
    .line 37
    move-object/from16 v16, v15

    .line 38
    .line 39
    iget-object v15, v0, Lׅ/so0;->Р:Ljava/lang/String;

    .line 40
    .line 41
    move-object/from16 v17, v15

    .line 42
    .line 43
    iget-object v15, v0, Lׅ/so0;->P:Ljava/lang/String;

    .line 44
    .line 45
    move-object/from16 v18, v15

    .line 46
    .line 47
    iget-object v15, v0, Lׅ/so0;->О:Lׅ/po0;

    .line 48
    .line 49
    move-object/from16 v19, v15

    .line 50
    .line 51
    new-instance v15, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    move-object/from16 v20, v13

    .line 54
    .line 55
    const-string v13, "LyricsResolveCtx(trackId="

    .line 56
    .line 57
    invoke-direct {v15, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    move-object/from16 v21, v14

    .line 61
    .line 62
    iget-wide v13, v0, Lׅ/so0;->В:J

    .line 63
    .line 64
    invoke-virtual {v15, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v13, ", entity="

    .line 68
    .line 69
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-object v13, v0, Lׅ/so0;->B:Lׅ/tf1;

    .line 73
    .line 74
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v13, ", hasLyricsTag="

    .line 78
    .line 79
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v1, ", lrcFilesId="

    .line 86
    .line 87
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v15, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", cachedLyricsId="

    .line 94
    .line 95
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v15, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v1, ", fileType="

    .line 102
    .line 103
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v15, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v1, ", trackPath="

    .line 110
    .line 111
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v15, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v1, ", lrcIsUtf8="

    .line 118
    .line 119
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v15, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string v1, ", lrcPath="

    .line 126
    .line 127
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v15, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v1, ", cachedContent="

    .line 134
    .line 135
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v15, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string v1, ", cachedLoadingStartedAt="

    .line 142
    .line 143
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v15, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v1, ", cachedPluginPak="

    .line 150
    .line 151
    const-string v2, ", pluginInfoLine="

    .line 152
    .line 153
    move-object/from16 v3, v20

    .line 154
    .line 155
    move-object/from16 v4, v21

    .line 156
    .line 157
    invoke-static {v15, v1, v3, v2, v4}, Lׅ/su0;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    const-string v1, ", titleTag="

    .line 161
    .line 162
    const-string v2, ", albumTag="

    .line 163
    .line 164
    move-object/from16 v3, v16

    .line 165
    .line 166
    move-object/from16 v4, v17

    .line 167
    .line 168
    invoke-static {v15, v1, v3, v2, v4}, Lׅ/su0;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    const-string v1, ", artistTag="

    .line 172
    .line 173
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    move-object/from16 v1, v18

    .line 177
    .line 178
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    const-string v1, ", lyrics="

    .line 182
    .line 183
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    move-object/from16 v1, v19

    .line 187
    .line 188
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    const-string v1, ")"

    .line 192
    .line 193
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    return-object v1
.end method
