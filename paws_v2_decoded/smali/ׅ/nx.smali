.class public final Lׅ/nx;
.super Lׅ/ez0;
.source "_"


# instance fields
.field public final synthetic H:Lׅ/yq;

.field public final synthetic K:I

.field public final synthetic Р:Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;Lׅ/yq;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/nx;->K:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/nx;->Р:Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/nx;->H:Lׅ/yq;

    .line 6
    .line 7
    invoke-direct {p0}, Lׅ/ez0;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)Z
    .locals 12

    .line 1
    iget v0, p0, Lׅ/nx;->K:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lׅ/qx;

    .line 7
    .line 8
    iget-object v0, p0, Lׅ/nx;->H:Lׅ/yq;

    .line 9
    .line 10
    iget-object v1, v0, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 11
    .line 12
    iget-object v2, p1, Lׅ/qx;->А:Landroid/net/Uri;

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/nx;->Р:Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;

    .line 15
    .line 16
    iget-object v3, v0, Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;->m:[Ljava/lang/String;

    .line 17
    .line 18
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-object v4, p1, Lׅ/qx;->В:Ljava/lang/String;

    .line 24
    .line 25
    const-string v5, "=?"

    .line 26
    .line 27
    invoke-static {v0, v4, v5}, Lׅ/hw1;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    iget-object v0, p1, Lׅ/qx;->B:Ljava/lang/String;

    .line 32
    .line 33
    filled-new-array {v0}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    const/4 v6, 0x0

    .line 38
    const/4 v7, 0x0

    .line 39
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p1, Lׅ/qx;->A:Landroid/database/Cursor;

    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    return p1

    .line 47
    :pswitch_0
    check-cast p1, Lׅ/qx;

    .line 48
    .line 49
    iget-object v0, p1, Lׅ/qx;->B:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    const/4 v2, 0x1

    .line 56
    add-int/2addr v1, v2

    .line 57
    iget-object v3, p0, Lׅ/nx;->Р:Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;

    .line 58
    .line 59
    iget-boolean v3, v3, Lcom/maxmpz/audioplayer/dialogs/EditNameActivity;->g:Z

    .line 60
    .line 61
    if-eqz v3, :cond_0

    .line 62
    .line 63
    const-string v3, " 1"

    .line 64
    .line 65
    invoke-virtual {v0, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    iput-object v3, p1, Lׅ/qx;->B:Ljava/lang/String;

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    iput-object v0, p1, Lׅ/qx;->B:Ljava/lang/String;

    .line 73
    .line 74
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string v4, "SUBSTR("

    .line 77
    .line 78
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object v4, p1, Lׅ/qx;->В:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v4, ", "

    .line 87
    .line 88
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v5, ") AS _endEdigits"

    .line 95
    .line 96
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    filled-new-array {v3}, [Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    iget-object v3, p0, Lׅ/nx;->H:Lׅ/yq;

    .line 108
    .line 109
    iget-object v5, v3, Lׅ/yq;->В:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 110
    .line 111
    iget-object v6, p1, Lׅ/qx;->А:Landroid/net/Uri;

    .line 112
    .line 113
    new-instance v3, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    iget-object v8, p1, Lׅ/qx;->В:Ljava/lang/String;

    .line 119
    .line 120
    const-string v9, " LIKE ? ESCAPE \'\\\' COLLATE NOCASE"

    .line 121
    .line 122
    invoke-static {v3, v8, v9}, Lׅ/hw1;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v8

    .line 126
    new-instance v3, Ljava/lang/StringBuilder;

    .line 127
    .line 128
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 129
    .line 130
    .line 131
    invoke-static {v0}, Lׅ/i2;->Х(Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    const-string v9, "%"

    .line 139
    .line 140
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    filled-new-array {v3}, [Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v9

    .line 151
    new-instance v3, Ljava/lang/StringBuilder;

    .line 152
    .line 153
    const-string v10, "CAST(SUBSTR("

    .line 154
    .line 155
    invoke-direct {v3, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    iget-object v10, p1, Lׅ/qx;->В:Ljava/lang/String;

    .line 159
    .line 160
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    const-string v1, ") AS INTEGER) DESC LIMIT 1"

    .line 170
    .line 171
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v10

    .line 178
    const/4 v11, 0x0

    .line 179
    invoke-virtual/range {v5 .. v11}, Lcom/maxmpz/audioplayer/rest/RestProvider;->A(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Z)Landroid/database/Cursor;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    iput-object v1, p1, Lׅ/qx;->A:Landroid/database/Cursor;

    .line 184
    .line 185
    if-eqz v1, :cond_4

    .line 186
    .line 187
    :try_start_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    if-eqz v3, :cond_3

    .line 192
    .line 193
    const/4 v3, 0x0

    .line 194
    invoke-interface {v1, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    if-eqz v4, :cond_1

    .line 199
    .line 200
    iput-object v0, p1, Lׅ/qx;->B:Ljava/lang/String;

    .line 201
    .line 202
    goto :goto_1

    .line 203
    :catchall_0
    move-exception v0

    .line 204
    move-object p1, v0

    .line 205
    goto :goto_2

    .line 206
    :cond_1
    invoke-interface {v1, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    if-nez v3, :cond_2

    .line 211
    .line 212
    add-int/lit8 v3, v3, 0x1

    .line 213
    .line 214
    :cond_2
    new-instance v4, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    const-string v0, " "

    .line 223
    .line 224
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    add-int/2addr v3, v2

    .line 228
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    iput-object v0, p1, Lׅ/qx;->B:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 236
    .line 237
    :cond_3
    :goto_1
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 238
    .line 239
    .line 240
    goto :goto_3

    .line 241
    :goto_2
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 242
    .line 243
    .line 244
    throw p1

    .line 245
    :cond_4
    :goto_3
    return v2

    .line 246
    nop

    .line 247
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
