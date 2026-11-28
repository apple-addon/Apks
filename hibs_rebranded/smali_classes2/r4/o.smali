.class public Lr4/o;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lq4/e;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-static {}, Lq4/h;->a()Lq4/e;

    move-result-object v0

    invoke-direct {p0, v0}, Lr4/o;-><init>(Lq4/e;)V

    return-void
.end method

.method public constructor <init>(Lq4/e;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lr4/o;->a:Lq4/e;

    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p29}, Lr4/o;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/a;)Lb9/e;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v15, p0

    .line 2
    .line 3
    move-object/from16 v14, p30

    .line 4
    .line 5
    if-eqz v14, :cond_0

    .line 6
    .line 7
    new-instance v0, Lr4/o$h;

    .line 8
    .line 9
    invoke-direct {v0, v15, v14}, Lr4/o$h;-><init>(Lr4/o;Lq4/a;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lr4/o$i;

    .line 13
    .line 14
    invoke-direct {v1, v15, v14}, Lr4/o$i;-><init>(Lr4/o;Lq4/a;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v30, v0

    .line 18
    .line 19
    move-object/from16 v31, v1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    move-object/from16 v30, v0

    .line 24
    .line 25
    move-object/from16 v31, v30

    .line 26
    .line 27
    :goto_0
    move-object/from16 v0, p0

    .line 28
    .line 29
    move-object/from16 v1, p1

    .line 30
    .line 31
    move-object/from16 v2, p2

    .line 32
    .line 33
    move-object/from16 v3, p3

    .line 34
    .line 35
    move-object/from16 v4, p4

    .line 36
    .line 37
    move-object/from16 v5, p5

    .line 38
    .line 39
    move-object/from16 v6, p6

    .line 40
    .line 41
    move-object/from16 v7, p7

    .line 42
    .line 43
    move-object/from16 v8, p8

    .line 44
    .line 45
    move-object/from16 v9, p9

    .line 46
    .line 47
    move-object/from16 v10, p10

    .line 48
    .line 49
    move-object/from16 v11, p11

    .line 50
    .line 51
    move-object/from16 v12, p12

    .line 52
    .line 53
    move-object/from16 v13, p13

    .line 54
    .line 55
    move-object/from16 v14, p14

    .line 56
    .line 57
    move-object/from16 v15, p15

    .line 58
    .line 59
    move-object/from16 v16, p16

    .line 60
    .line 61
    move-object/from16 v17, p17

    .line 62
    .line 63
    move-object/from16 v18, p18

    .line 64
    .line 65
    move-object/from16 v19, p19

    .line 66
    .line 67
    move-object/from16 v20, p20

    .line 68
    .line 69
    move-object/from16 v21, p21

    .line 70
    .line 71
    move-object/from16 v22, p22

    .line 72
    .line 73
    move-object/from16 v23, p23

    .line 74
    .line 75
    move-object/from16 v24, p24

    .line 76
    .line 77
    move-object/from16 v25, p25

    .line 78
    .line 79
    move-object/from16 v26, p26

    .line 80
    .line 81
    move-object/from16 v27, p27

    .line 82
    .line 83
    move-object/from16 v28, p28

    .line 84
    .line 85
    move-object/from16 v29, p29

    .line 86
    .line 87
    invoke-virtual/range {v0 .. v31}, Lr4/o;->D(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object/from16 v1, p0

    .line 92
    .line 93
    iget-object v2, v1, Lr4/o;->a:Lq4/e;

    .line 94
    .line 95
    move-object/from16 v3, p30

    .line 96
    .line 97
    invoke-virtual {v2, v0, v3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method public C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    move-object/from16 v5, p6

    .line 12
    .line 13
    move-object/from16 v6, p7

    .line 14
    .line 15
    move-object/from16 v7, p8

    .line 16
    .line 17
    move-object/from16 v8, p9

    .line 18
    .line 19
    move-object/from16 v9, p10

    .line 20
    .line 21
    move-object/from16 v10, p11

    .line 22
    .line 23
    move-object/from16 v11, p12

    .line 24
    .line 25
    move-object/from16 v12, p13

    .line 26
    .line 27
    move-object/from16 v13, p14

    .line 28
    .line 29
    move-object/from16 v14, p15

    .line 30
    .line 31
    move-object/from16 v15, p16

    .line 32
    .line 33
    iget-object v15, v0, Lr4/o;->a:Lq4/e;

    .line 34
    .line 35
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v15, v14}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    const-string v15, "/Videos/{Id}/main.m3u8"

    .line 44
    .line 45
    const-string v13, "\\{Id\\}"

    .line 46
    .line 47
    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    new-instance v14, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v15, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    move-object/from16 v16, v15

    .line 64
    .line 65
    iget-object v15, v0, Lr4/o;->a:Lq4/e;

    .line 66
    .line 67
    move-object/from16 v17, v13

    .line 68
    .line 69
    const-string v13, "DeviceProfileId"

    .line 70
    .line 71
    invoke-virtual {v15, v13, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    move-object/from16 v17, v13

    .line 80
    .line 81
    move-object/from16 v16, v15

    .line 82
    .line 83
    :goto_0
    if-eqz v3, :cond_1

    .line 84
    .line 85
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 86
    .line 87
    const-string v13, "DeviceId"

    .line 88
    .line 89
    invoke-virtual {v2, v13, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    .line 95
    .line 96
    :cond_1
    if-eqz v1, :cond_2

    .line 97
    .line 98
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 99
    .line 100
    const-string v3, "Container"

    .line 101
    .line 102
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 107
    .line 108
    .line 109
    :cond_2
    if-eqz v4, :cond_3

    .line 110
    .line 111
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 112
    .line 113
    const-string v2, "AudioCodec"

    .line 114
    .line 115
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 120
    .line 121
    .line 122
    :cond_3
    if-eqz v5, :cond_4

    .line 123
    .line 124
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 125
    .line 126
    const-string v2, "EnableAutoStreamCopy"

    .line 127
    .line 128
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 133
    .line 134
    .line 135
    :cond_4
    if-eqz v6, :cond_5

    .line 136
    .line 137
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 138
    .line 139
    const-string v2, "AudioSampleRate"

    .line 140
    .line 141
    invoke-virtual {v1, v2, v6}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 146
    .line 147
    .line 148
    :cond_5
    if-eqz v7, :cond_6

    .line 149
    .line 150
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 151
    .line 152
    const-string v2, "AudioBitRate"

    .line 153
    .line 154
    invoke-virtual {v1, v2, v7}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 159
    .line 160
    .line 161
    :cond_6
    if-eqz v8, :cond_7

    .line 162
    .line 163
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 164
    .line 165
    const-string v2, "AudioChannels"

    .line 166
    .line 167
    invoke-virtual {v1, v2, v8}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 172
    .line 173
    .line 174
    :cond_7
    if-eqz v9, :cond_8

    .line 175
    .line 176
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 177
    .line 178
    const-string v2, "MaxAudioChannels"

    .line 179
    .line 180
    invoke-virtual {v1, v2, v9}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 185
    .line 186
    .line 187
    :cond_8
    if-eqz v10, :cond_9

    .line 188
    .line 189
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 190
    .line 191
    const-string v2, "Static"

    .line 192
    .line 193
    invoke-virtual {v1, v2, v10}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 198
    .line 199
    .line 200
    :cond_9
    if-eqz v11, :cond_a

    .line 201
    .line 202
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 203
    .line 204
    const-string v2, "Profile"

    .line 205
    .line 206
    invoke-virtual {v1, v2, v11}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 211
    .line 212
    .line 213
    :cond_a
    if-eqz v12, :cond_b

    .line 214
    .line 215
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 216
    .line 217
    const-string v2, "Level"

    .line 218
    .line 219
    invoke-virtual {v1, v2, v12}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 224
    .line 225
    .line 226
    :cond_b
    move-object/from16 v1, p14

    .line 227
    .line 228
    if-eqz v1, :cond_c

    .line 229
    .line 230
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 231
    .line 232
    const-string v3, "Framerate"

    .line 233
    .line 234
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 239
    .line 240
    .line 241
    :cond_c
    move-object/from16 v1, p15

    .line 242
    .line 243
    if-eqz v1, :cond_d

    .line 244
    .line 245
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 246
    .line 247
    const-string v3, "MaxFramerate"

    .line 248
    .line 249
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 254
    .line 255
    .line 256
    :cond_d
    move-object/from16 v1, p16

    .line 257
    .line 258
    if-eqz v1, :cond_e

    .line 259
    .line 260
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 261
    .line 262
    const-string v3, "CopyTimestamps"

    .line 263
    .line 264
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 269
    .line 270
    .line 271
    :cond_e
    move-object/from16 v1, p17

    .line 272
    .line 273
    if-eqz v1, :cond_f

    .line 274
    .line 275
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 276
    .line 277
    const-string v3, "StartTimeTicks"

    .line 278
    .line 279
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 284
    .line 285
    .line 286
    :cond_f
    move-object/from16 v1, p18

    .line 287
    .line 288
    if-eqz v1, :cond_10

    .line 289
    .line 290
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 291
    .line 292
    const-string v3, "Width"

    .line 293
    .line 294
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 299
    .line 300
    .line 301
    :cond_10
    move-object/from16 v1, p19

    .line 302
    .line 303
    if-eqz v1, :cond_11

    .line 304
    .line 305
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 306
    .line 307
    const-string v3, "Height"

    .line 308
    .line 309
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 314
    .line 315
    .line 316
    :cond_11
    move-object/from16 v1, p20

    .line 317
    .line 318
    if-eqz v1, :cond_12

    .line 319
    .line 320
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 321
    .line 322
    const-string v3, "MaxWidth"

    .line 323
    .line 324
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 329
    .line 330
    .line 331
    :cond_12
    move-object/from16 v1, p21

    .line 332
    .line 333
    if-eqz v1, :cond_13

    .line 334
    .line 335
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 336
    .line 337
    const-string v3, "MaxHeight"

    .line 338
    .line 339
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 344
    .line 345
    .line 346
    :cond_13
    move-object/from16 v1, p22

    .line 347
    .line 348
    if-eqz v1, :cond_14

    .line 349
    .line 350
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 351
    .line 352
    const-string v3, "VideoBitRate"

    .line 353
    .line 354
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 359
    .line 360
    .line 361
    :cond_14
    move-object/from16 v1, p23

    .line 362
    .line 363
    if-eqz v1, :cond_15

    .line 364
    .line 365
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 366
    .line 367
    const-string v3, "SubtitleStreamIndex"

    .line 368
    .line 369
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 374
    .line 375
    .line 376
    :cond_15
    move-object/from16 v1, p24

    .line 377
    .line 378
    if-eqz v1, :cond_16

    .line 379
    .line 380
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 381
    .line 382
    const-string v3, "SubtitleMethod"

    .line 383
    .line 384
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 389
    .line 390
    .line 391
    :cond_16
    move-object/from16 v1, p25

    .line 392
    .line 393
    if-eqz v1, :cond_17

    .line 394
    .line 395
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 396
    .line 397
    const-string v3, "MaxRefFrames"

    .line 398
    .line 399
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 404
    .line 405
    .line 406
    :cond_17
    move-object/from16 v1, p26

    .line 407
    .line 408
    if-eqz v1, :cond_18

    .line 409
    .line 410
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 411
    .line 412
    const-string v3, "MaxVideoBitDepth"

    .line 413
    .line 414
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 419
    .line 420
    .line 421
    :cond_18
    move-object/from16 v1, p27

    .line 422
    .line 423
    if-eqz v1, :cond_19

    .line 424
    .line 425
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 426
    .line 427
    const-string v3, "VideoCodec"

    .line 428
    .line 429
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 434
    .line 435
    .line 436
    :cond_19
    move-object/from16 v1, p28

    .line 437
    .line 438
    if-eqz v1, :cond_1a

    .line 439
    .line 440
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 441
    .line 442
    const-string v3, "AudioStreamIndex"

    .line 443
    .line 444
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 449
    .line 450
    .line 451
    :cond_1a
    move-object/from16 v1, p29

    .line 452
    .line 453
    if-eqz v1, :cond_1b

    .line 454
    .line 455
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 456
    .line 457
    const-string v3, "VideoStreamIndex"

    .line 458
    .line 459
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 464
    .line 465
    .line 466
    :cond_1b
    new-instance v1, Ljava/util/HashMap;

    .line 467
    .line 468
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 469
    .line 470
    .line 471
    new-instance v2, Ljava/util/HashMap;

    .line 472
    .line 473
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 474
    .line 475
    .line 476
    const/4 v3, 0x0

    .line 477
    new-array v4, v3, [Ljava/lang/String;

    .line 478
    .line 479
    iget-object v5, v0, Lr4/o;->a:Lq4/e;

    .line 480
    .line 481
    invoke-virtual {v5, v4}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    if-eqz v4, :cond_1c

    .line 486
    .line 487
    const-string v5, "Accept"

    .line 488
    .line 489
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    :cond_1c
    new-array v3, v3, [Ljava/lang/String;

    .line 493
    .line 494
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 495
    .line 496
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    const-string v4, "Content-Type"

    .line 501
    .line 502
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-object/from16 v3, p30

    .line 506
    .line 507
    if-eqz v3, :cond_1d

    .line 508
    .line 509
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 510
    .line 511
    invoke-virtual {v4}, Lq4/e;->u()Lb9/w;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    new-instance v5, Lr4/o$g;

    .line 520
    .line 521
    invoke-direct {v5, v0, v3}, Lr4/o$g;-><init>(Lr4/o;Lq4/l$b;)V

    .line 522
    .line 523
    .line 524
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    :cond_1d
    const-string v3, "apikeyauth"

    .line 528
    .line 529
    const-string v4, "embyauth"

    .line 530
    .line 531
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 536
    .line 537
    const-string v5, "GET"

    .line 538
    .line 539
    const/4 v6, 0x0

    .line 540
    move-object/from16 p1, v4

    .line 541
    .line 542
    move-object/from16 p2, v17

    .line 543
    .line 544
    move-object/from16 p3, v5

    .line 545
    .line 546
    move-object/from16 p4, v14

    .line 547
    .line 548
    move-object/from16 p5, v16

    .line 549
    .line 550
    move-object/from16 p6, v6

    .line 551
    .line 552
    move-object/from16 p7, v1

    .line 553
    .line 554
    move-object/from16 p8, v2

    .line 555
    .line 556
    move-object/from16 p9, v3

    .line 557
    .line 558
    move-object/from16 p10, p31

    .line 559
    .line 560
    invoke-virtual/range {p1 .. p10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    return-object v1
.end method

.method public final D(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p31}, Lr4/o;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lq4/f;

    .line 11
    .line 12
    const-string v1, "Missing the required parameter \'container\' when calling getVideosByIdMainM3u8(Async)"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    new-instance v0, Lq4/f;

    .line 19
    .line 20
    const-string v1, "Missing the required parameter \'id\' when calling getVideosByIdMainM3u8(Async)"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v12, p12

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move-object/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    move-object/from16 v16, p16

    .line 34
    .line 35
    move-object/from16 v17, p17

    .line 36
    .line 37
    move-object/from16 v18, p18

    .line 38
    .line 39
    move-object/from16 v19, p19

    .line 40
    .line 41
    move-object/from16 v20, p20

    .line 42
    .line 43
    move-object/from16 v21, p21

    .line 44
    .line 45
    move-object/from16 v22, p22

    .line 46
    .line 47
    move-object/from16 v23, p23

    .line 48
    .line 49
    move-object/from16 v24, p24

    .line 50
    .line 51
    move-object/from16 v25, p25

    .line 52
    .line 53
    move-object/from16 v26, p26

    .line 54
    .line 55
    move-object/from16 v27, p27

    .line 56
    .line 57
    move-object/from16 v28, p28

    .line 58
    .line 59
    move-object/from16 v29, p29

    .line 60
    .line 61
    const/16 v30, 0x0

    .line 62
    .line 63
    const/16 v31, 0x0

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v31}, Lr4/o;->D(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    move-object/from16 v1, p0

    .line 70
    .line 71
    iget-object v2, v1, Lr4/o;->a:Lq4/e;

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public F(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p29}, Lr4/o;->J(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public G(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/a;)Lb9/e;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v15, p0

    .line 2
    .line 3
    move-object/from16 v14, p30

    .line 4
    .line 5
    if-eqz v14, :cond_0

    .line 6
    .line 7
    new-instance v0, Lr4/o$l;

    .line 8
    .line 9
    invoke-direct {v0, v15, v14}, Lr4/o$l;-><init>(Lr4/o;Lq4/a;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lr4/o$m;

    .line 13
    .line 14
    invoke-direct {v1, v15, v14}, Lr4/o$m;-><init>(Lr4/o;Lq4/a;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v30, v0

    .line 18
    .line 19
    move-object/from16 v31, v1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    move-object/from16 v30, v0

    .line 24
    .line 25
    move-object/from16 v31, v30

    .line 26
    .line 27
    :goto_0
    move-object/from16 v0, p0

    .line 28
    .line 29
    move-object/from16 v1, p1

    .line 30
    .line 31
    move-object/from16 v2, p2

    .line 32
    .line 33
    move-object/from16 v3, p3

    .line 34
    .line 35
    move-object/from16 v4, p4

    .line 36
    .line 37
    move-object/from16 v5, p5

    .line 38
    .line 39
    move-object/from16 v6, p6

    .line 40
    .line 41
    move-object/from16 v7, p7

    .line 42
    .line 43
    move-object/from16 v8, p8

    .line 44
    .line 45
    move-object/from16 v9, p9

    .line 46
    .line 47
    move-object/from16 v10, p10

    .line 48
    .line 49
    move-object/from16 v11, p11

    .line 50
    .line 51
    move-object/from16 v12, p12

    .line 52
    .line 53
    move-object/from16 v13, p13

    .line 54
    .line 55
    move-object/from16 v14, p14

    .line 56
    .line 57
    move-object/from16 v15, p15

    .line 58
    .line 59
    move-object/from16 v16, p16

    .line 60
    .line 61
    move-object/from16 v17, p17

    .line 62
    .line 63
    move-object/from16 v18, p18

    .line 64
    .line 65
    move-object/from16 v19, p19

    .line 66
    .line 67
    move-object/from16 v20, p20

    .line 68
    .line 69
    move-object/from16 v21, p21

    .line 70
    .line 71
    move-object/from16 v22, p22

    .line 72
    .line 73
    move-object/from16 v23, p23

    .line 74
    .line 75
    move-object/from16 v24, p24

    .line 76
    .line 77
    move-object/from16 v25, p25

    .line 78
    .line 79
    move-object/from16 v26, p26

    .line 80
    .line 81
    move-object/from16 v27, p27

    .line 82
    .line 83
    move-object/from16 v28, p28

    .line 84
    .line 85
    move-object/from16 v29, p29

    .line 86
    .line 87
    invoke-virtual/range {v0 .. v31}, Lr4/o;->I(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object/from16 v1, p0

    .line 92
    .line 93
    iget-object v2, v1, Lr4/o;->a:Lq4/e;

    .line 94
    .line 95
    move-object/from16 v3, p30

    .line 96
    .line 97
    invoke-virtual {v2, v0, v3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method public H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    move-object/from16 v5, p6

    .line 12
    .line 13
    move-object/from16 v6, p7

    .line 14
    .line 15
    move-object/from16 v7, p8

    .line 16
    .line 17
    move-object/from16 v8, p9

    .line 18
    .line 19
    move-object/from16 v9, p10

    .line 20
    .line 21
    move-object/from16 v10, p11

    .line 22
    .line 23
    move-object/from16 v11, p12

    .line 24
    .line 25
    move-object/from16 v12, p13

    .line 26
    .line 27
    move-object/from16 v13, p14

    .line 28
    .line 29
    move-object/from16 v14, p15

    .line 30
    .line 31
    move-object/from16 v15, p16

    .line 32
    .line 33
    iget-object v15, v0, Lr4/o;->a:Lq4/e;

    .line 34
    .line 35
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v15, v14}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    const-string v15, "/Videos/{Id}/master.m3u8"

    .line 44
    .line 45
    const-string v13, "\\{Id\\}"

    .line 46
    .line 47
    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    new-instance v14, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v15, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    move-object/from16 v16, v15

    .line 64
    .line 65
    iget-object v15, v0, Lr4/o;->a:Lq4/e;

    .line 66
    .line 67
    move-object/from16 v17, v13

    .line 68
    .line 69
    const-string v13, "DeviceProfileId"

    .line 70
    .line 71
    invoke-virtual {v15, v13, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    move-object/from16 v17, v13

    .line 80
    .line 81
    move-object/from16 v16, v15

    .line 82
    .line 83
    :goto_0
    if-eqz v3, :cond_1

    .line 84
    .line 85
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 86
    .line 87
    const-string v13, "DeviceId"

    .line 88
    .line 89
    invoke-virtual {v2, v13, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    .line 95
    .line 96
    :cond_1
    if-eqz v1, :cond_2

    .line 97
    .line 98
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 99
    .line 100
    const-string v3, "Container"

    .line 101
    .line 102
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 107
    .line 108
    .line 109
    :cond_2
    if-eqz v4, :cond_3

    .line 110
    .line 111
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 112
    .line 113
    const-string v2, "AudioCodec"

    .line 114
    .line 115
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 120
    .line 121
    .line 122
    :cond_3
    if-eqz v5, :cond_4

    .line 123
    .line 124
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 125
    .line 126
    const-string v2, "EnableAutoStreamCopy"

    .line 127
    .line 128
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 133
    .line 134
    .line 135
    :cond_4
    if-eqz v6, :cond_5

    .line 136
    .line 137
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 138
    .line 139
    const-string v2, "AudioSampleRate"

    .line 140
    .line 141
    invoke-virtual {v1, v2, v6}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 146
    .line 147
    .line 148
    :cond_5
    if-eqz v7, :cond_6

    .line 149
    .line 150
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 151
    .line 152
    const-string v2, "AudioBitRate"

    .line 153
    .line 154
    invoke-virtual {v1, v2, v7}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 159
    .line 160
    .line 161
    :cond_6
    if-eqz v8, :cond_7

    .line 162
    .line 163
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 164
    .line 165
    const-string v2, "AudioChannels"

    .line 166
    .line 167
    invoke-virtual {v1, v2, v8}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 172
    .line 173
    .line 174
    :cond_7
    if-eqz v9, :cond_8

    .line 175
    .line 176
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 177
    .line 178
    const-string v2, "MaxAudioChannels"

    .line 179
    .line 180
    invoke-virtual {v1, v2, v9}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 185
    .line 186
    .line 187
    :cond_8
    if-eqz v10, :cond_9

    .line 188
    .line 189
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 190
    .line 191
    const-string v2, "Static"

    .line 192
    .line 193
    invoke-virtual {v1, v2, v10}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 198
    .line 199
    .line 200
    :cond_9
    if-eqz v11, :cond_a

    .line 201
    .line 202
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 203
    .line 204
    const-string v2, "Profile"

    .line 205
    .line 206
    invoke-virtual {v1, v2, v11}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 211
    .line 212
    .line 213
    :cond_a
    if-eqz v12, :cond_b

    .line 214
    .line 215
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 216
    .line 217
    const-string v2, "Level"

    .line 218
    .line 219
    invoke-virtual {v1, v2, v12}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 224
    .line 225
    .line 226
    :cond_b
    move-object/from16 v1, p14

    .line 227
    .line 228
    if-eqz v1, :cond_c

    .line 229
    .line 230
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 231
    .line 232
    const-string v3, "Framerate"

    .line 233
    .line 234
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 239
    .line 240
    .line 241
    :cond_c
    move-object/from16 v1, p15

    .line 242
    .line 243
    if-eqz v1, :cond_d

    .line 244
    .line 245
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 246
    .line 247
    const-string v3, "MaxFramerate"

    .line 248
    .line 249
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 254
    .line 255
    .line 256
    :cond_d
    move-object/from16 v1, p16

    .line 257
    .line 258
    if-eqz v1, :cond_e

    .line 259
    .line 260
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 261
    .line 262
    const-string v3, "CopyTimestamps"

    .line 263
    .line 264
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 269
    .line 270
    .line 271
    :cond_e
    move-object/from16 v1, p17

    .line 272
    .line 273
    if-eqz v1, :cond_f

    .line 274
    .line 275
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 276
    .line 277
    const-string v3, "StartTimeTicks"

    .line 278
    .line 279
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 284
    .line 285
    .line 286
    :cond_f
    move-object/from16 v1, p18

    .line 287
    .line 288
    if-eqz v1, :cond_10

    .line 289
    .line 290
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 291
    .line 292
    const-string v3, "Width"

    .line 293
    .line 294
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 299
    .line 300
    .line 301
    :cond_10
    move-object/from16 v1, p19

    .line 302
    .line 303
    if-eqz v1, :cond_11

    .line 304
    .line 305
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 306
    .line 307
    const-string v3, "Height"

    .line 308
    .line 309
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 314
    .line 315
    .line 316
    :cond_11
    move-object/from16 v1, p20

    .line 317
    .line 318
    if-eqz v1, :cond_12

    .line 319
    .line 320
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 321
    .line 322
    const-string v3, "MaxWidth"

    .line 323
    .line 324
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 329
    .line 330
    .line 331
    :cond_12
    move-object/from16 v1, p21

    .line 332
    .line 333
    if-eqz v1, :cond_13

    .line 334
    .line 335
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 336
    .line 337
    const-string v3, "MaxHeight"

    .line 338
    .line 339
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 344
    .line 345
    .line 346
    :cond_13
    move-object/from16 v1, p22

    .line 347
    .line 348
    if-eqz v1, :cond_14

    .line 349
    .line 350
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 351
    .line 352
    const-string v3, "VideoBitRate"

    .line 353
    .line 354
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 359
    .line 360
    .line 361
    :cond_14
    move-object/from16 v1, p23

    .line 362
    .line 363
    if-eqz v1, :cond_15

    .line 364
    .line 365
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 366
    .line 367
    const-string v3, "SubtitleStreamIndex"

    .line 368
    .line 369
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 374
    .line 375
    .line 376
    :cond_15
    move-object/from16 v1, p24

    .line 377
    .line 378
    if-eqz v1, :cond_16

    .line 379
    .line 380
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 381
    .line 382
    const-string v3, "SubtitleMethod"

    .line 383
    .line 384
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 389
    .line 390
    .line 391
    :cond_16
    move-object/from16 v1, p25

    .line 392
    .line 393
    if-eqz v1, :cond_17

    .line 394
    .line 395
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 396
    .line 397
    const-string v3, "MaxRefFrames"

    .line 398
    .line 399
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 404
    .line 405
    .line 406
    :cond_17
    move-object/from16 v1, p26

    .line 407
    .line 408
    if-eqz v1, :cond_18

    .line 409
    .line 410
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 411
    .line 412
    const-string v3, "MaxVideoBitDepth"

    .line 413
    .line 414
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 419
    .line 420
    .line 421
    :cond_18
    move-object/from16 v1, p27

    .line 422
    .line 423
    if-eqz v1, :cond_19

    .line 424
    .line 425
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 426
    .line 427
    const-string v3, "VideoCodec"

    .line 428
    .line 429
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 434
    .line 435
    .line 436
    :cond_19
    move-object/from16 v1, p28

    .line 437
    .line 438
    if-eqz v1, :cond_1a

    .line 439
    .line 440
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 441
    .line 442
    const-string v3, "AudioStreamIndex"

    .line 443
    .line 444
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 449
    .line 450
    .line 451
    :cond_1a
    move-object/from16 v1, p29

    .line 452
    .line 453
    if-eqz v1, :cond_1b

    .line 454
    .line 455
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 456
    .line 457
    const-string v3, "VideoStreamIndex"

    .line 458
    .line 459
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 464
    .line 465
    .line 466
    :cond_1b
    new-instance v1, Ljava/util/HashMap;

    .line 467
    .line 468
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 469
    .line 470
    .line 471
    new-instance v2, Ljava/util/HashMap;

    .line 472
    .line 473
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 474
    .line 475
    .line 476
    const/4 v3, 0x0

    .line 477
    new-array v4, v3, [Ljava/lang/String;

    .line 478
    .line 479
    iget-object v5, v0, Lr4/o;->a:Lq4/e;

    .line 480
    .line 481
    invoke-virtual {v5, v4}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    if-eqz v4, :cond_1c

    .line 486
    .line 487
    const-string v5, "Accept"

    .line 488
    .line 489
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    :cond_1c
    new-array v3, v3, [Ljava/lang/String;

    .line 493
    .line 494
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 495
    .line 496
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    const-string v4, "Content-Type"

    .line 501
    .line 502
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-object/from16 v3, p30

    .line 506
    .line 507
    if-eqz v3, :cond_1d

    .line 508
    .line 509
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 510
    .line 511
    invoke-virtual {v4}, Lq4/e;->u()Lb9/w;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    new-instance v5, Lr4/o$j;

    .line 520
    .line 521
    invoke-direct {v5, v0, v3}, Lr4/o$j;-><init>(Lr4/o;Lq4/l$b;)V

    .line 522
    .line 523
    .line 524
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    :cond_1d
    const-string v3, "apikeyauth"

    .line 528
    .line 529
    const-string v4, "embyauth"

    .line 530
    .line 531
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 536
    .line 537
    const-string v5, "GET"

    .line 538
    .line 539
    const/4 v6, 0x0

    .line 540
    move-object/from16 p1, v4

    .line 541
    .line 542
    move-object/from16 p2, v17

    .line 543
    .line 544
    move-object/from16 p3, v5

    .line 545
    .line 546
    move-object/from16 p4, v14

    .line 547
    .line 548
    move-object/from16 p5, v16

    .line 549
    .line 550
    move-object/from16 p6, v6

    .line 551
    .line 552
    move-object/from16 p7, v1

    .line 553
    .line 554
    move-object/from16 p8, v2

    .line 555
    .line 556
    move-object/from16 p9, v3

    .line 557
    .line 558
    move-object/from16 p10, p31

    .line 559
    .line 560
    invoke-virtual/range {p1 .. p10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    return-object v1
.end method

.method public final I(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p31}, Lr4/o;->H(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lq4/f;

    .line 11
    .line 12
    const-string v1, "Missing the required parameter \'container\' when calling getVideosByIdMasterM3u8(Async)"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    new-instance v0, Lq4/f;

    .line 19
    .line 20
    const-string v1, "Missing the required parameter \'id\' when calling getVideosByIdMasterM3u8(Async)"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public J(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v12, p12

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move-object/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    move-object/from16 v16, p16

    .line 34
    .line 35
    move-object/from16 v17, p17

    .line 36
    .line 37
    move-object/from16 v18, p18

    .line 38
    .line 39
    move-object/from16 v19, p19

    .line 40
    .line 41
    move-object/from16 v20, p20

    .line 42
    .line 43
    move-object/from16 v21, p21

    .line 44
    .line 45
    move-object/from16 v22, p22

    .line 46
    .line 47
    move-object/from16 v23, p23

    .line 48
    .line 49
    move-object/from16 v24, p24

    .line 50
    .line 51
    move-object/from16 v25, p25

    .line 52
    .line 53
    move-object/from16 v26, p26

    .line 54
    .line 55
    move-object/from16 v27, p27

    .line 56
    .line 57
    move-object/from16 v28, p28

    .line 58
    .line 59
    move-object/from16 v29, p29

    .line 60
    .line 61
    const/16 v30, 0x0

    .line 62
    .line 63
    const/16 v31, 0x0

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v31}, Lr4/o;->I(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    move-object/from16 v1, p0

    .line 70
    .line 71
    iget-object v2, v1, Lr4/o;->a:Lq4/e;

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public K(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lr4/o;->O(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public L(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/o$o;

    .line 4
    .line 5
    invoke-direct {v0, p0, p4}, Lr4/o$o;-><init>(Lr4/o;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/o$p;

    .line 9
    .line 10
    invoke-direct {v1, p0, p4}, Lr4/o$p;-><init>(Lr4/o;Lq4/a;)V

    .line 11
    .line 12
    .line 13
    move-object v5, v0

    .line 14
    move-object v6, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    move-object v5, v0

    .line 18
    move-object v6, v5

    .line 19
    :goto_0
    move-object v1, p0

    .line 20
    move-object v2, p1

    .line 21
    move-object v3, p2

    .line 22
    move-object v4, p3

    .line 23
    invoke-virtual/range {v1 .. v6}, Lr4/o;->N(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object p2, p0, Lr4/o;->a:Lq4/e;

    .line 28
    .line 29
    invoke-virtual {p2, p1, p4}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 30
    .line 31
    .line 32
    return-object p1
.end method

.method public M(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 10
    .line 11
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v4, v5}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const-string v5, "/Videos/{Id}/subtitles.m3u8"

    .line 20
    .line 21
    const-string v6, "\\{Id\\}"

    .line 22
    .line 23
    invoke-virtual {v5, v6, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    new-instance v10, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v11, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 40
    .line 41
    const-string v5, "SubtitleSegmentLength"

    .line 42
    .line 43
    invoke-virtual {v4, v5, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 48
    .line 49
    .line 50
    :cond_0
    if-eqz v2, :cond_1

    .line 51
    .line 52
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 53
    .line 54
    const-string v4, "ManifestSubtitles"

    .line 55
    .line 56
    invoke-virtual {v1, v4, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 61
    .line 62
    .line 63
    :cond_1
    new-instance v13, Ljava/util/HashMap;

    .line 64
    .line 65
    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 66
    .line 67
    .line 68
    new-instance v14, Ljava/util/HashMap;

    .line 69
    .line 70
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 71
    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    new-array v2, v1, [Ljava/lang/String;

    .line 75
    .line 76
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 77
    .line 78
    invoke-virtual {v4, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    if-eqz v2, :cond_2

    .line 83
    .line 84
    const-string v4, "Accept"

    .line 85
    .line 86
    invoke-interface {v13, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    :cond_2
    new-array v1, v1, [Ljava/lang/String;

    .line 90
    .line 91
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 92
    .line 93
    invoke-virtual {v2, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    const-string v2, "Content-Type"

    .line 98
    .line 99
    invoke-interface {v13, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    if-eqz v3, :cond_3

    .line 103
    .line 104
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 105
    .line 106
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    new-instance v2, Lr4/o$n;

    .line 115
    .line 116
    invoke-direct {v2, v0, v3}, Lr4/o$n;-><init>(Lr4/o;Lq4/l$b;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    :cond_3
    const-string v1, "apikeyauth"

    .line 123
    .line 124
    const-string v2, "embyauth"

    .line 125
    .line 126
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v15

    .line 130
    iget-object v7, v0, Lr4/o;->a:Lq4/e;

    .line 131
    .line 132
    const-string v9, "GET"

    .line 133
    .line 134
    const/4 v12, 0x0

    .line 135
    move-object/from16 v16, p5

    .line 136
    .line 137
    invoke-virtual/range {v7 .. v16}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    return-object v1
.end method

.method public final N(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    invoke-virtual/range {p0 .. p5}, Lr4/o;->M(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Lq4/f;

    .line 13
    .line 14
    const-string p2, "Missing the required parameter \'manifestSubtitles\' when calling getVideosByIdSubtitlesM3u8(Async)"

    .line 15
    .line 16
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    new-instance p1, Lq4/f;

    .line 21
    .line 22
    const-string p2, "Missing the required parameter \'subtitleSegmentLength\' when calling getVideosByIdSubtitlesM3u8(Async)"

    .line 23
    .line 24
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_2
    new-instance p1, Lq4/f;

    .line 29
    .line 30
    const-string p2, "Missing the required parameter \'id\' when calling getVideosByIdSubtitlesM3u8(Async)"

    .line 31
    .line 32
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1
.end method

.method public O(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lq4/g;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, Lr4/o;->N(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lr4/o;->a:Lq4/e;

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/o;->T(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public Q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p5, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/o$r;

    .line 4
    .line 5
    invoke-direct {v0, p0, p5}, Lr4/o$r;-><init>(Lr4/o;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/o$s;

    .line 9
    .line 10
    invoke-direct {v1, p0, p5}, Lr4/o$s;-><init>(Lr4/o;Lq4/a;)V

    .line 11
    .line 12
    .line 13
    move-object v6, v0

    .line 14
    move-object v7, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    move-object v6, v0

    .line 18
    move-object v7, v6

    .line 19
    :goto_0
    move-object v1, p0

    .line 20
    move-object v2, p1

    .line 21
    move-object v3, p2

    .line 22
    move-object v4, p3

    .line 23
    move-object v5, p4

    .line 24
    invoke-virtual/range {v1 .. v7}, Lr4/o;->S(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p2, p0, Lr4/o;->a:Lq4/e;

    .line 29
    .line 30
    invoke-virtual {p2, p1, p5}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 31
    .line 32
    .line 33
    return-object p1
.end method

.method public R(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p5

    .line 3
    .line 4
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 5
    .line 6
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-virtual {v2, v3}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, "/Audio/{Id}/hls1/{PlaylistId}/{SegmentId}.{SegmentContainer}"

    .line 15
    .line 16
    const-string v4, "\\{SegmentContainer\\}"

    .line 17
    .line 18
    invoke-virtual {v3, v4, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 23
    .line 24
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const-string v4, "\\{SegmentId\\}"

    .line 33
    .line 34
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 39
    .line 40
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const-string v4, "\\{Id\\}"

    .line 49
    .line 50
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 55
    .line 56
    invoke-virtual/range {p4 .. p4}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    const-string v4, "\\{PlaylistId\\}"

    .line 65
    .line 66
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    new-instance v8, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    new-instance v9, Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    new-instance v11, Ljava/util/HashMap;

    .line 81
    .line 82
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 83
    .line 84
    .line 85
    new-instance v12, Ljava/util/HashMap;

    .line 86
    .line 87
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 88
    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    new-array v3, v2, [Ljava/lang/String;

    .line 92
    .line 93
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 94
    .line 95
    invoke-virtual {v4, v3}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    if-eqz v3, :cond_0

    .line 100
    .line 101
    const-string v4, "Accept"

    .line 102
    .line 103
    invoke-interface {v11, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    :cond_0
    new-array v3, v2, [Ljava/lang/String;

    .line 107
    .line 108
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 109
    .line 110
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    const-string v4, "Content-Type"

    .line 115
    .line 116
    invoke-interface {v11, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    if-eqz v1, :cond_1

    .line 120
    .line 121
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 122
    .line 123
    invoke-virtual {v3}, Lq4/e;->u()Lb9/w;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    new-instance v4, Lr4/o$q;

    .line 132
    .line 133
    invoke-direct {v4, p0, v1}, Lr4/o$q;-><init>(Lr4/o;Lq4/l$b;)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    :cond_1
    new-array v13, v2, [Ljava/lang/String;

    .line 140
    .line 141
    iget-object v5, v0, Lr4/o;->a:Lq4/e;

    .line 142
    .line 143
    const-string v7, "HEAD"

    .line 144
    .line 145
    const/4 v10, 0x0

    .line 146
    move-object/from16 v14, p6

    .line 147
    .line 148
    invoke-virtual/range {v5 .. v14}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    return-object v1
.end method

.method public final S(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    if-eqz p3, :cond_1

    .line 6
    .line 7
    if-eqz p4, :cond_0

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p6}, Lr4/o;->R(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p1, Lq4/f;

    .line 15
    .line 16
    const-string p2, "Missing the required parameter \'playlistId\' when calling headAudioByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 17
    .line 18
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    new-instance p1, Lq4/f;

    .line 23
    .line 24
    const-string p2, "Missing the required parameter \'id\' when calling headAudioByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 25
    .line 26
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_2
    new-instance p1, Lq4/f;

    .line 31
    .line 32
    const-string p2, "Missing the required parameter \'segmentId\' when calling headAudioByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 33
    .line 34
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_3
    new-instance p1, Lq4/f;

    .line 39
    .line 40
    const-string p2, "Missing the required parameter \'segmentContainer\' when calling headAudioByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 41
    .line 42
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1
.end method

.method public T(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v6, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v4, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lr4/o;->S(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, Lr4/o;->a:Lq4/e;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public U(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p29}, Lr4/o;->Y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/a;)Lb9/e;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v15, p0

    .line 2
    .line 3
    move-object/from16 v14, p30

    .line 4
    .line 5
    if-eqz v14, :cond_0

    .line 6
    .line 7
    new-instance v0, Lr4/o$u;

    .line 8
    .line 9
    invoke-direct {v0, v15, v14}, Lr4/o$u;-><init>(Lr4/o;Lq4/a;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lr4/o$w;

    .line 13
    .line 14
    invoke-direct {v1, v15, v14}, Lr4/o$w;-><init>(Lr4/o;Lq4/a;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v30, v0

    .line 18
    .line 19
    move-object/from16 v31, v1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    move-object/from16 v30, v0

    .line 24
    .line 25
    move-object/from16 v31, v30

    .line 26
    .line 27
    :goto_0
    move-object/from16 v0, p0

    .line 28
    .line 29
    move-object/from16 v1, p1

    .line 30
    .line 31
    move-object/from16 v2, p2

    .line 32
    .line 33
    move-object/from16 v3, p3

    .line 34
    .line 35
    move-object/from16 v4, p4

    .line 36
    .line 37
    move-object/from16 v5, p5

    .line 38
    .line 39
    move-object/from16 v6, p6

    .line 40
    .line 41
    move-object/from16 v7, p7

    .line 42
    .line 43
    move-object/from16 v8, p8

    .line 44
    .line 45
    move-object/from16 v9, p9

    .line 46
    .line 47
    move-object/from16 v10, p10

    .line 48
    .line 49
    move-object/from16 v11, p11

    .line 50
    .line 51
    move-object/from16 v12, p12

    .line 52
    .line 53
    move-object/from16 v13, p13

    .line 54
    .line 55
    move-object/from16 v14, p14

    .line 56
    .line 57
    move-object/from16 v15, p15

    .line 58
    .line 59
    move-object/from16 v16, p16

    .line 60
    .line 61
    move-object/from16 v17, p17

    .line 62
    .line 63
    move-object/from16 v18, p18

    .line 64
    .line 65
    move-object/from16 v19, p19

    .line 66
    .line 67
    move-object/from16 v20, p20

    .line 68
    .line 69
    move-object/from16 v21, p21

    .line 70
    .line 71
    move-object/from16 v22, p22

    .line 72
    .line 73
    move-object/from16 v23, p23

    .line 74
    .line 75
    move-object/from16 v24, p24

    .line 76
    .line 77
    move-object/from16 v25, p25

    .line 78
    .line 79
    move-object/from16 v26, p26

    .line 80
    .line 81
    move-object/from16 v27, p27

    .line 82
    .line 83
    move-object/from16 v28, p28

    .line 84
    .line 85
    move-object/from16 v29, p29

    .line 86
    .line 87
    invoke-virtual/range {v0 .. v31}, Lr4/o;->X(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object/from16 v1, p0

    .line 92
    .line 93
    iget-object v2, v1, Lr4/o;->a:Lq4/e;

    .line 94
    .line 95
    move-object/from16 v3, p30

    .line 96
    .line 97
    invoke-virtual {v2, v0, v3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method public W(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    move-object/from16 v5, p6

    .line 12
    .line 13
    move-object/from16 v6, p7

    .line 14
    .line 15
    move-object/from16 v7, p8

    .line 16
    .line 17
    move-object/from16 v8, p9

    .line 18
    .line 19
    move-object/from16 v9, p10

    .line 20
    .line 21
    move-object/from16 v10, p11

    .line 22
    .line 23
    move-object/from16 v11, p12

    .line 24
    .line 25
    move-object/from16 v12, p13

    .line 26
    .line 27
    move-object/from16 v13, p14

    .line 28
    .line 29
    move-object/from16 v14, p15

    .line 30
    .line 31
    move-object/from16 v15, p16

    .line 32
    .line 33
    iget-object v15, v0, Lr4/o;->a:Lq4/e;

    .line 34
    .line 35
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v15, v14}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    const-string v15, "/Audio/{Id}/master.m3u8"

    .line 44
    .line 45
    const-string v13, "\\{Id\\}"

    .line 46
    .line 47
    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    new-instance v14, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v15, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    move-object/from16 v16, v15

    .line 64
    .line 65
    iget-object v15, v0, Lr4/o;->a:Lq4/e;

    .line 66
    .line 67
    move-object/from16 v17, v13

    .line 68
    .line 69
    const-string v13, "DeviceProfileId"

    .line 70
    .line 71
    invoke-virtual {v15, v13, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    move-object/from16 v17, v13

    .line 80
    .line 81
    move-object/from16 v16, v15

    .line 82
    .line 83
    :goto_0
    if-eqz v3, :cond_1

    .line 84
    .line 85
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 86
    .line 87
    const-string v13, "DeviceId"

    .line 88
    .line 89
    invoke-virtual {v2, v13, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    .line 95
    .line 96
    :cond_1
    if-eqz v1, :cond_2

    .line 97
    .line 98
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 99
    .line 100
    const-string v3, "Container"

    .line 101
    .line 102
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 107
    .line 108
    .line 109
    :cond_2
    if-eqz v4, :cond_3

    .line 110
    .line 111
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 112
    .line 113
    const-string v2, "AudioCodec"

    .line 114
    .line 115
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 120
    .line 121
    .line 122
    :cond_3
    if-eqz v5, :cond_4

    .line 123
    .line 124
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 125
    .line 126
    const-string v2, "EnableAutoStreamCopy"

    .line 127
    .line 128
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 133
    .line 134
    .line 135
    :cond_4
    if-eqz v6, :cond_5

    .line 136
    .line 137
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 138
    .line 139
    const-string v2, "AudioSampleRate"

    .line 140
    .line 141
    invoke-virtual {v1, v2, v6}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 146
    .line 147
    .line 148
    :cond_5
    if-eqz v7, :cond_6

    .line 149
    .line 150
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 151
    .line 152
    const-string v2, "AudioBitRate"

    .line 153
    .line 154
    invoke-virtual {v1, v2, v7}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 159
    .line 160
    .line 161
    :cond_6
    if-eqz v8, :cond_7

    .line 162
    .line 163
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 164
    .line 165
    const-string v2, "AudioChannels"

    .line 166
    .line 167
    invoke-virtual {v1, v2, v8}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 172
    .line 173
    .line 174
    :cond_7
    if-eqz v9, :cond_8

    .line 175
    .line 176
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 177
    .line 178
    const-string v2, "MaxAudioChannels"

    .line 179
    .line 180
    invoke-virtual {v1, v2, v9}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 185
    .line 186
    .line 187
    :cond_8
    if-eqz v10, :cond_9

    .line 188
    .line 189
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 190
    .line 191
    const-string v2, "Static"

    .line 192
    .line 193
    invoke-virtual {v1, v2, v10}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 198
    .line 199
    .line 200
    :cond_9
    if-eqz v11, :cond_a

    .line 201
    .line 202
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 203
    .line 204
    const-string v2, "Profile"

    .line 205
    .line 206
    invoke-virtual {v1, v2, v11}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 211
    .line 212
    .line 213
    :cond_a
    if-eqz v12, :cond_b

    .line 214
    .line 215
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 216
    .line 217
    const-string v2, "Level"

    .line 218
    .line 219
    invoke-virtual {v1, v2, v12}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 224
    .line 225
    .line 226
    :cond_b
    move-object/from16 v1, p14

    .line 227
    .line 228
    if-eqz v1, :cond_c

    .line 229
    .line 230
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 231
    .line 232
    const-string v3, "Framerate"

    .line 233
    .line 234
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 239
    .line 240
    .line 241
    :cond_c
    move-object/from16 v1, p15

    .line 242
    .line 243
    if-eqz v1, :cond_d

    .line 244
    .line 245
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 246
    .line 247
    const-string v3, "MaxFramerate"

    .line 248
    .line 249
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 254
    .line 255
    .line 256
    :cond_d
    move-object/from16 v1, p16

    .line 257
    .line 258
    if-eqz v1, :cond_e

    .line 259
    .line 260
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 261
    .line 262
    const-string v3, "CopyTimestamps"

    .line 263
    .line 264
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 269
    .line 270
    .line 271
    :cond_e
    move-object/from16 v1, p17

    .line 272
    .line 273
    if-eqz v1, :cond_f

    .line 274
    .line 275
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 276
    .line 277
    const-string v3, "StartTimeTicks"

    .line 278
    .line 279
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 284
    .line 285
    .line 286
    :cond_f
    move-object/from16 v1, p18

    .line 287
    .line 288
    if-eqz v1, :cond_10

    .line 289
    .line 290
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 291
    .line 292
    const-string v3, "Width"

    .line 293
    .line 294
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 299
    .line 300
    .line 301
    :cond_10
    move-object/from16 v1, p19

    .line 302
    .line 303
    if-eqz v1, :cond_11

    .line 304
    .line 305
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 306
    .line 307
    const-string v3, "Height"

    .line 308
    .line 309
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 314
    .line 315
    .line 316
    :cond_11
    move-object/from16 v1, p20

    .line 317
    .line 318
    if-eqz v1, :cond_12

    .line 319
    .line 320
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 321
    .line 322
    const-string v3, "MaxWidth"

    .line 323
    .line 324
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 329
    .line 330
    .line 331
    :cond_12
    move-object/from16 v1, p21

    .line 332
    .line 333
    if-eqz v1, :cond_13

    .line 334
    .line 335
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 336
    .line 337
    const-string v3, "MaxHeight"

    .line 338
    .line 339
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 344
    .line 345
    .line 346
    :cond_13
    move-object/from16 v1, p22

    .line 347
    .line 348
    if-eqz v1, :cond_14

    .line 349
    .line 350
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 351
    .line 352
    const-string v3, "VideoBitRate"

    .line 353
    .line 354
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 359
    .line 360
    .line 361
    :cond_14
    move-object/from16 v1, p23

    .line 362
    .line 363
    if-eqz v1, :cond_15

    .line 364
    .line 365
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 366
    .line 367
    const-string v3, "SubtitleStreamIndex"

    .line 368
    .line 369
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 374
    .line 375
    .line 376
    :cond_15
    move-object/from16 v1, p24

    .line 377
    .line 378
    if-eqz v1, :cond_16

    .line 379
    .line 380
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 381
    .line 382
    const-string v3, "SubtitleMethod"

    .line 383
    .line 384
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 389
    .line 390
    .line 391
    :cond_16
    move-object/from16 v1, p25

    .line 392
    .line 393
    if-eqz v1, :cond_17

    .line 394
    .line 395
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 396
    .line 397
    const-string v3, "MaxRefFrames"

    .line 398
    .line 399
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 404
    .line 405
    .line 406
    :cond_17
    move-object/from16 v1, p26

    .line 407
    .line 408
    if-eqz v1, :cond_18

    .line 409
    .line 410
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 411
    .line 412
    const-string v3, "MaxVideoBitDepth"

    .line 413
    .line 414
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 419
    .line 420
    .line 421
    :cond_18
    move-object/from16 v1, p27

    .line 422
    .line 423
    if-eqz v1, :cond_19

    .line 424
    .line 425
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 426
    .line 427
    const-string v3, "VideoCodec"

    .line 428
    .line 429
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 434
    .line 435
    .line 436
    :cond_19
    move-object/from16 v1, p28

    .line 437
    .line 438
    if-eqz v1, :cond_1a

    .line 439
    .line 440
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 441
    .line 442
    const-string v3, "AudioStreamIndex"

    .line 443
    .line 444
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 449
    .line 450
    .line 451
    :cond_1a
    move-object/from16 v1, p29

    .line 452
    .line 453
    if-eqz v1, :cond_1b

    .line 454
    .line 455
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 456
    .line 457
    const-string v3, "VideoStreamIndex"

    .line 458
    .line 459
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 464
    .line 465
    .line 466
    :cond_1b
    new-instance v1, Ljava/util/HashMap;

    .line 467
    .line 468
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 469
    .line 470
    .line 471
    new-instance v2, Ljava/util/HashMap;

    .line 472
    .line 473
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 474
    .line 475
    .line 476
    const/4 v3, 0x0

    .line 477
    new-array v4, v3, [Ljava/lang/String;

    .line 478
    .line 479
    iget-object v5, v0, Lr4/o;->a:Lq4/e;

    .line 480
    .line 481
    invoke-virtual {v5, v4}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    if-eqz v4, :cond_1c

    .line 486
    .line 487
    const-string v5, "Accept"

    .line 488
    .line 489
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    :cond_1c
    new-array v3, v3, [Ljava/lang/String;

    .line 493
    .line 494
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 495
    .line 496
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    const-string v4, "Content-Type"

    .line 501
    .line 502
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-object/from16 v3, p30

    .line 506
    .line 507
    if-eqz v3, :cond_1d

    .line 508
    .line 509
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 510
    .line 511
    invoke-virtual {v4}, Lq4/e;->u()Lb9/w;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    new-instance v5, Lr4/o$t;

    .line 520
    .line 521
    invoke-direct {v5, v0, v3}, Lr4/o$t;-><init>(Lr4/o;Lq4/l$b;)V

    .line 522
    .line 523
    .line 524
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    :cond_1d
    const-string v3, "apikeyauth"

    .line 528
    .line 529
    const-string v4, "embyauth"

    .line 530
    .line 531
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 536
    .line 537
    const-string v5, "HEAD"

    .line 538
    .line 539
    const/4 v6, 0x0

    .line 540
    move-object/from16 p1, v4

    .line 541
    .line 542
    move-object/from16 p2, v17

    .line 543
    .line 544
    move-object/from16 p3, v5

    .line 545
    .line 546
    move-object/from16 p4, v14

    .line 547
    .line 548
    move-object/from16 p5, v16

    .line 549
    .line 550
    move-object/from16 p6, v6

    .line 551
    .line 552
    move-object/from16 p7, v1

    .line 553
    .line 554
    move-object/from16 p8, v2

    .line 555
    .line 556
    move-object/from16 p9, v3

    .line 557
    .line 558
    move-object/from16 p10, p31

    .line 559
    .line 560
    invoke-virtual/range {p1 .. p10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    return-object v1
.end method

.method public final X(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p31}, Lr4/o;->W(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lq4/f;

    .line 11
    .line 12
    const-string v1, "Missing the required parameter \'container\' when calling headAudioByIdMasterM3u8(Async)"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    new-instance v0, Lq4/f;

    .line 19
    .line 20
    const-string v1, "Missing the required parameter \'id\' when calling headAudioByIdMasterM3u8(Async)"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public Y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v12, p12

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move-object/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    move-object/from16 v16, p16

    .line 34
    .line 35
    move-object/from16 v17, p17

    .line 36
    .line 37
    move-object/from16 v18, p18

    .line 38
    .line 39
    move-object/from16 v19, p19

    .line 40
    .line 41
    move-object/from16 v20, p20

    .line 42
    .line 43
    move-object/from16 v21, p21

    .line 44
    .line 45
    move-object/from16 v22, p22

    .line 46
    .line 47
    move-object/from16 v23, p23

    .line 48
    .line 49
    move-object/from16 v24, p24

    .line 50
    .line 51
    move-object/from16 v25, p25

    .line 52
    .line 53
    move-object/from16 v26, p26

    .line 54
    .line 55
    move-object/from16 v27, p27

    .line 56
    .line 57
    move-object/from16 v28, p28

    .line 58
    .line 59
    move-object/from16 v29, p29

    .line 60
    .line 61
    const/16 v30, 0x0

    .line 62
    .line 63
    const/16 v31, 0x0

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v31}, Lr4/o;->X(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    move-object/from16 v1, p0

    .line 70
    .line 71
    iget-object v2, v1, Lr4/o;->a:Lq4/e;

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public Z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/o;->d0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public a()Lq4/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lr4/o;->a:Lq4/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public a0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p5, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/o$y;

    .line 4
    .line 5
    invoke-direct {v0, p0, p5}, Lr4/o$y;-><init>(Lr4/o;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/o$z;

    .line 9
    .line 10
    invoke-direct {v1, p0, p5}, Lr4/o$z;-><init>(Lr4/o;Lq4/a;)V

    .line 11
    .line 12
    .line 13
    move-object v6, v0

    .line 14
    move-object v7, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    move-object v6, v0

    .line 18
    move-object v7, v6

    .line 19
    :goto_0
    move-object v1, p0

    .line 20
    move-object v2, p1

    .line 21
    move-object v3, p2

    .line 22
    move-object v4, p3

    .line 23
    move-object v5, p4

    .line 24
    invoke-virtual/range {v1 .. v7}, Lr4/o;->c0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p2, p0, Lr4/o;->a:Lq4/e;

    .line 29
    .line 30
    invoke-virtual {p2, p1, p5}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 31
    .line 32
    .line 33
    return-object p1
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/o;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public b0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p5

    .line 3
    .line 4
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 5
    .line 6
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-virtual {v2, v3}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, "/Videos/{Id}/hls1/{PlaylistId}/{SegmentId}.{SegmentContainer}"

    .line 15
    .line 16
    const-string v4, "\\{SegmentContainer\\}"

    .line 17
    .line 18
    invoke-virtual {v3, v4, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 23
    .line 24
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const-string v4, "\\{SegmentId\\}"

    .line 33
    .line 34
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 39
    .line 40
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const-string v4, "\\{Id\\}"

    .line 49
    .line 50
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 55
    .line 56
    invoke-virtual/range {p4 .. p4}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    const-string v4, "\\{PlaylistId\\}"

    .line 65
    .line 66
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    new-instance v8, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    new-instance v9, Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    new-instance v11, Ljava/util/HashMap;

    .line 81
    .line 82
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 83
    .line 84
    .line 85
    new-instance v12, Ljava/util/HashMap;

    .line 86
    .line 87
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 88
    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    new-array v3, v2, [Ljava/lang/String;

    .line 92
    .line 93
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 94
    .line 95
    invoke-virtual {v4, v3}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    if-eqz v3, :cond_0

    .line 100
    .line 101
    const-string v4, "Accept"

    .line 102
    .line 103
    invoke-interface {v11, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    :cond_0
    new-array v3, v2, [Ljava/lang/String;

    .line 107
    .line 108
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 109
    .line 110
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    const-string v4, "Content-Type"

    .line 115
    .line 116
    invoke-interface {v11, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    if-eqz v1, :cond_1

    .line 120
    .line 121
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 122
    .line 123
    invoke-virtual {v3}, Lq4/e;->u()Lb9/w;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    new-instance v4, Lr4/o$x;

    .line 132
    .line 133
    invoke-direct {v4, p0, v1}, Lr4/o$x;-><init>(Lr4/o;Lq4/l$b;)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    :cond_1
    new-array v13, v2, [Ljava/lang/String;

    .line 140
    .line 141
    iget-object v5, v0, Lr4/o;->a:Lq4/e;

    .line 142
    .line 143
    const-string v7, "HEAD"

    .line 144
    .line 145
    const/4 v10, 0x0

    .line 146
    move-object/from16 v14, p6

    .line 147
    .line 148
    invoke-virtual/range {v5 .. v14}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    return-object v1
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p5, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/o$v;

    .line 4
    .line 5
    invoke-direct {v0, p0, p5}, Lr4/o$v;-><init>(Lr4/o;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/o$D;

    .line 9
    .line 10
    invoke-direct {v1, p0, p5}, Lr4/o$D;-><init>(Lr4/o;Lq4/a;)V

    .line 11
    .line 12
    .line 13
    move-object v6, v0

    .line 14
    move-object v7, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    move-object v6, v0

    .line 18
    move-object v7, v6

    .line 19
    :goto_0
    move-object v1, p0

    .line 20
    move-object v2, p1

    .line 21
    move-object v3, p2

    .line 22
    move-object v4, p3

    .line 23
    move-object v5, p4

    .line 24
    invoke-virtual/range {v1 .. v7}, Lr4/o;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p2, p0, Lr4/o;->a:Lq4/e;

    .line 29
    .line 30
    invoke-virtual {p2, p1, p5}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 31
    .line 32
    .line 33
    return-object p1
.end method

.method public final c0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    if-eqz p3, :cond_1

    .line 6
    .line 7
    if-eqz p4, :cond_0

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p6}, Lr4/o;->b0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p1, Lq4/f;

    .line 15
    .line 16
    const-string p2, "Missing the required parameter \'playlistId\' when calling headVideosByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 17
    .line 18
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    new-instance p1, Lq4/f;

    .line 23
    .line 24
    const-string p2, "Missing the required parameter \'id\' when calling headVideosByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 25
    .line 26
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_2
    new-instance p1, Lq4/f;

    .line 31
    .line 32
    const-string p2, "Missing the required parameter \'segmentId\' when calling headVideosByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 33
    .line 34
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_3
    new-instance p1, Lq4/f;

    .line 39
    .line 40
    const-string p2, "Missing the required parameter \'segmentContainer\' when calling headVideosByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 41
    .line 42
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p5

    .line 3
    .line 4
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 5
    .line 6
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-virtual {v2, v3}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, "/Audio/{Id}/hls1/{PlaylistId}/{SegmentId}.{SegmentContainer}"

    .line 15
    .line 16
    const-string v4, "\\{SegmentContainer\\}"

    .line 17
    .line 18
    invoke-virtual {v3, v4, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 23
    .line 24
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const-string v4, "\\{SegmentId\\}"

    .line 33
    .line 34
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 39
    .line 40
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const-string v4, "\\{Id\\}"

    .line 49
    .line 50
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 55
    .line 56
    invoke-virtual/range {p4 .. p4}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    const-string v4, "\\{PlaylistId\\}"

    .line 65
    .line 66
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    new-instance v8, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    new-instance v9, Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    new-instance v11, Ljava/util/HashMap;

    .line 81
    .line 82
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 83
    .line 84
    .line 85
    new-instance v12, Ljava/util/HashMap;

    .line 86
    .line 87
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 88
    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    new-array v3, v2, [Ljava/lang/String;

    .line 92
    .line 93
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 94
    .line 95
    invoke-virtual {v4, v3}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    if-eqz v3, :cond_0

    .line 100
    .line 101
    const-string v4, "Accept"

    .line 102
    .line 103
    invoke-interface {v11, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    :cond_0
    new-array v3, v2, [Ljava/lang/String;

    .line 107
    .line 108
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 109
    .line 110
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    const-string v4, "Content-Type"

    .line 115
    .line 116
    invoke-interface {v11, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    if-eqz v1, :cond_1

    .line 120
    .line 121
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 122
    .line 123
    invoke-virtual {v3}, Lq4/e;->u()Lb9/w;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    new-instance v4, Lr4/o$k;

    .line 132
    .line 133
    invoke-direct {v4, p0, v1}, Lr4/o$k;-><init>(Lr4/o;Lq4/l$b;)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    :cond_1
    new-array v13, v2, [Ljava/lang/String;

    .line 140
    .line 141
    iget-object v5, v0, Lr4/o;->a:Lq4/e;

    .line 142
    .line 143
    const-string v7, "GET"

    .line 144
    .line 145
    const/4 v10, 0x0

    .line 146
    move-object/from16 v14, p6

    .line 147
    .line 148
    invoke-virtual/range {v5 .. v14}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    return-object v1
.end method

.method public d0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v6, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v4, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lr4/o;->c0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, Lr4/o;->a:Lq4/e;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    if-eqz p3, :cond_1

    .line 6
    .line 7
    if-eqz p4, :cond_0

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p6}, Lr4/o;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p1, Lq4/f;

    .line 15
    .line 16
    const-string p2, "Missing the required parameter \'playlistId\' when calling getAudioByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 17
    .line 18
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    new-instance p1, Lq4/f;

    .line 23
    .line 24
    const-string p2, "Missing the required parameter \'id\' when calling getAudioByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 25
    .line 26
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_2
    new-instance p1, Lq4/f;

    .line 31
    .line 32
    const-string p2, "Missing the required parameter \'segmentId\' when calling getAudioByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 33
    .line 34
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_3
    new-instance p1, Lq4/f;

    .line 39
    .line 40
    const-string p2, "Missing the required parameter \'segmentContainer\' when calling getAudioByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 41
    .line 42
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1
.end method

.method public e0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p29}, Lr4/o;->i0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v6, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v4, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lr4/o;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, Lr4/o;->a:Lq4/e;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public f0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/a;)Lb9/e;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v15, p0

    .line 2
    .line 3
    move-object/from16 v14, p30

    .line 4
    .line 5
    if-eqz v14, :cond_0

    .line 6
    .line 7
    new-instance v0, Lr4/o$B;

    .line 8
    .line 9
    invoke-direct {v0, v15, v14}, Lr4/o$B;-><init>(Lr4/o;Lq4/a;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lr4/o$C;

    .line 13
    .line 14
    invoke-direct {v1, v15, v14}, Lr4/o$C;-><init>(Lr4/o;Lq4/a;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v30, v0

    .line 18
    .line 19
    move-object/from16 v31, v1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    move-object/from16 v30, v0

    .line 24
    .line 25
    move-object/from16 v31, v30

    .line 26
    .line 27
    :goto_0
    move-object/from16 v0, p0

    .line 28
    .line 29
    move-object/from16 v1, p1

    .line 30
    .line 31
    move-object/from16 v2, p2

    .line 32
    .line 33
    move-object/from16 v3, p3

    .line 34
    .line 35
    move-object/from16 v4, p4

    .line 36
    .line 37
    move-object/from16 v5, p5

    .line 38
    .line 39
    move-object/from16 v6, p6

    .line 40
    .line 41
    move-object/from16 v7, p7

    .line 42
    .line 43
    move-object/from16 v8, p8

    .line 44
    .line 45
    move-object/from16 v9, p9

    .line 46
    .line 47
    move-object/from16 v10, p10

    .line 48
    .line 49
    move-object/from16 v11, p11

    .line 50
    .line 51
    move-object/from16 v12, p12

    .line 52
    .line 53
    move-object/from16 v13, p13

    .line 54
    .line 55
    move-object/from16 v14, p14

    .line 56
    .line 57
    move-object/from16 v15, p15

    .line 58
    .line 59
    move-object/from16 v16, p16

    .line 60
    .line 61
    move-object/from16 v17, p17

    .line 62
    .line 63
    move-object/from16 v18, p18

    .line 64
    .line 65
    move-object/from16 v19, p19

    .line 66
    .line 67
    move-object/from16 v20, p20

    .line 68
    .line 69
    move-object/from16 v21, p21

    .line 70
    .line 71
    move-object/from16 v22, p22

    .line 72
    .line 73
    move-object/from16 v23, p23

    .line 74
    .line 75
    move-object/from16 v24, p24

    .line 76
    .line 77
    move-object/from16 v25, p25

    .line 78
    .line 79
    move-object/from16 v26, p26

    .line 80
    .line 81
    move-object/from16 v27, p27

    .line 82
    .line 83
    move-object/from16 v28, p28

    .line 84
    .line 85
    move-object/from16 v29, p29

    .line 86
    .line 87
    invoke-virtual/range {v0 .. v31}, Lr4/o;->h0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object/from16 v1, p0

    .line 92
    .line 93
    iget-object v2, v1, Lr4/o;->a:Lq4/e;

    .line 94
    .line 95
    move-object/from16 v3, p30

    .line 96
    .line 97
    invoke-virtual {v2, v0, v3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method public g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p29}, Lr4/o;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    move-object/from16 v5, p6

    .line 12
    .line 13
    move-object/from16 v6, p7

    .line 14
    .line 15
    move-object/from16 v7, p8

    .line 16
    .line 17
    move-object/from16 v8, p9

    .line 18
    .line 19
    move-object/from16 v9, p10

    .line 20
    .line 21
    move-object/from16 v10, p11

    .line 22
    .line 23
    move-object/from16 v11, p12

    .line 24
    .line 25
    move-object/from16 v12, p13

    .line 26
    .line 27
    move-object/from16 v13, p14

    .line 28
    .line 29
    move-object/from16 v14, p15

    .line 30
    .line 31
    move-object/from16 v15, p16

    .line 32
    .line 33
    iget-object v15, v0, Lr4/o;->a:Lq4/e;

    .line 34
    .line 35
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v15, v14}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    const-string v15, "/Videos/{Id}/master.m3u8"

    .line 44
    .line 45
    const-string v13, "\\{Id\\}"

    .line 46
    .line 47
    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    new-instance v14, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v15, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    move-object/from16 v16, v15

    .line 64
    .line 65
    iget-object v15, v0, Lr4/o;->a:Lq4/e;

    .line 66
    .line 67
    move-object/from16 v17, v13

    .line 68
    .line 69
    const-string v13, "DeviceProfileId"

    .line 70
    .line 71
    invoke-virtual {v15, v13, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    move-object/from16 v17, v13

    .line 80
    .line 81
    move-object/from16 v16, v15

    .line 82
    .line 83
    :goto_0
    if-eqz v3, :cond_1

    .line 84
    .line 85
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 86
    .line 87
    const-string v13, "DeviceId"

    .line 88
    .line 89
    invoke-virtual {v2, v13, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    .line 95
    .line 96
    :cond_1
    if-eqz v1, :cond_2

    .line 97
    .line 98
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 99
    .line 100
    const-string v3, "Container"

    .line 101
    .line 102
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 107
    .line 108
    .line 109
    :cond_2
    if-eqz v4, :cond_3

    .line 110
    .line 111
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 112
    .line 113
    const-string v2, "AudioCodec"

    .line 114
    .line 115
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 120
    .line 121
    .line 122
    :cond_3
    if-eqz v5, :cond_4

    .line 123
    .line 124
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 125
    .line 126
    const-string v2, "EnableAutoStreamCopy"

    .line 127
    .line 128
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 133
    .line 134
    .line 135
    :cond_4
    if-eqz v6, :cond_5

    .line 136
    .line 137
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 138
    .line 139
    const-string v2, "AudioSampleRate"

    .line 140
    .line 141
    invoke-virtual {v1, v2, v6}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 146
    .line 147
    .line 148
    :cond_5
    if-eqz v7, :cond_6

    .line 149
    .line 150
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 151
    .line 152
    const-string v2, "AudioBitRate"

    .line 153
    .line 154
    invoke-virtual {v1, v2, v7}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 159
    .line 160
    .line 161
    :cond_6
    if-eqz v8, :cond_7

    .line 162
    .line 163
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 164
    .line 165
    const-string v2, "AudioChannels"

    .line 166
    .line 167
    invoke-virtual {v1, v2, v8}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 172
    .line 173
    .line 174
    :cond_7
    if-eqz v9, :cond_8

    .line 175
    .line 176
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 177
    .line 178
    const-string v2, "MaxAudioChannels"

    .line 179
    .line 180
    invoke-virtual {v1, v2, v9}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 185
    .line 186
    .line 187
    :cond_8
    if-eqz v10, :cond_9

    .line 188
    .line 189
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 190
    .line 191
    const-string v2, "Static"

    .line 192
    .line 193
    invoke-virtual {v1, v2, v10}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 198
    .line 199
    .line 200
    :cond_9
    if-eqz v11, :cond_a

    .line 201
    .line 202
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 203
    .line 204
    const-string v2, "Profile"

    .line 205
    .line 206
    invoke-virtual {v1, v2, v11}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 211
    .line 212
    .line 213
    :cond_a
    if-eqz v12, :cond_b

    .line 214
    .line 215
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 216
    .line 217
    const-string v2, "Level"

    .line 218
    .line 219
    invoke-virtual {v1, v2, v12}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 224
    .line 225
    .line 226
    :cond_b
    move-object/from16 v1, p14

    .line 227
    .line 228
    if-eqz v1, :cond_c

    .line 229
    .line 230
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 231
    .line 232
    const-string v3, "Framerate"

    .line 233
    .line 234
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 239
    .line 240
    .line 241
    :cond_c
    move-object/from16 v1, p15

    .line 242
    .line 243
    if-eqz v1, :cond_d

    .line 244
    .line 245
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 246
    .line 247
    const-string v3, "MaxFramerate"

    .line 248
    .line 249
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 254
    .line 255
    .line 256
    :cond_d
    move-object/from16 v1, p16

    .line 257
    .line 258
    if-eqz v1, :cond_e

    .line 259
    .line 260
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 261
    .line 262
    const-string v3, "CopyTimestamps"

    .line 263
    .line 264
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 269
    .line 270
    .line 271
    :cond_e
    move-object/from16 v1, p17

    .line 272
    .line 273
    if-eqz v1, :cond_f

    .line 274
    .line 275
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 276
    .line 277
    const-string v3, "StartTimeTicks"

    .line 278
    .line 279
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 284
    .line 285
    .line 286
    :cond_f
    move-object/from16 v1, p18

    .line 287
    .line 288
    if-eqz v1, :cond_10

    .line 289
    .line 290
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 291
    .line 292
    const-string v3, "Width"

    .line 293
    .line 294
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 299
    .line 300
    .line 301
    :cond_10
    move-object/from16 v1, p19

    .line 302
    .line 303
    if-eqz v1, :cond_11

    .line 304
    .line 305
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 306
    .line 307
    const-string v3, "Height"

    .line 308
    .line 309
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 314
    .line 315
    .line 316
    :cond_11
    move-object/from16 v1, p20

    .line 317
    .line 318
    if-eqz v1, :cond_12

    .line 319
    .line 320
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 321
    .line 322
    const-string v3, "MaxWidth"

    .line 323
    .line 324
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 329
    .line 330
    .line 331
    :cond_12
    move-object/from16 v1, p21

    .line 332
    .line 333
    if-eqz v1, :cond_13

    .line 334
    .line 335
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 336
    .line 337
    const-string v3, "MaxHeight"

    .line 338
    .line 339
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 344
    .line 345
    .line 346
    :cond_13
    move-object/from16 v1, p22

    .line 347
    .line 348
    if-eqz v1, :cond_14

    .line 349
    .line 350
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 351
    .line 352
    const-string v3, "VideoBitRate"

    .line 353
    .line 354
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 359
    .line 360
    .line 361
    :cond_14
    move-object/from16 v1, p23

    .line 362
    .line 363
    if-eqz v1, :cond_15

    .line 364
    .line 365
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 366
    .line 367
    const-string v3, "SubtitleStreamIndex"

    .line 368
    .line 369
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 374
    .line 375
    .line 376
    :cond_15
    move-object/from16 v1, p24

    .line 377
    .line 378
    if-eqz v1, :cond_16

    .line 379
    .line 380
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 381
    .line 382
    const-string v3, "SubtitleMethod"

    .line 383
    .line 384
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 389
    .line 390
    .line 391
    :cond_16
    move-object/from16 v1, p25

    .line 392
    .line 393
    if-eqz v1, :cond_17

    .line 394
    .line 395
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 396
    .line 397
    const-string v3, "MaxRefFrames"

    .line 398
    .line 399
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 404
    .line 405
    .line 406
    :cond_17
    move-object/from16 v1, p26

    .line 407
    .line 408
    if-eqz v1, :cond_18

    .line 409
    .line 410
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 411
    .line 412
    const-string v3, "MaxVideoBitDepth"

    .line 413
    .line 414
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 419
    .line 420
    .line 421
    :cond_18
    move-object/from16 v1, p27

    .line 422
    .line 423
    if-eqz v1, :cond_19

    .line 424
    .line 425
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 426
    .line 427
    const-string v3, "VideoCodec"

    .line 428
    .line 429
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 434
    .line 435
    .line 436
    :cond_19
    move-object/from16 v1, p28

    .line 437
    .line 438
    if-eqz v1, :cond_1a

    .line 439
    .line 440
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 441
    .line 442
    const-string v3, "AudioStreamIndex"

    .line 443
    .line 444
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 449
    .line 450
    .line 451
    :cond_1a
    move-object/from16 v1, p29

    .line 452
    .line 453
    if-eqz v1, :cond_1b

    .line 454
    .line 455
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 456
    .line 457
    const-string v3, "VideoStreamIndex"

    .line 458
    .line 459
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 464
    .line 465
    .line 466
    :cond_1b
    new-instance v1, Ljava/util/HashMap;

    .line 467
    .line 468
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 469
    .line 470
    .line 471
    new-instance v2, Ljava/util/HashMap;

    .line 472
    .line 473
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 474
    .line 475
    .line 476
    const/4 v3, 0x0

    .line 477
    new-array v4, v3, [Ljava/lang/String;

    .line 478
    .line 479
    iget-object v5, v0, Lr4/o;->a:Lq4/e;

    .line 480
    .line 481
    invoke-virtual {v5, v4}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    if-eqz v4, :cond_1c

    .line 486
    .line 487
    const-string v5, "Accept"

    .line 488
    .line 489
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    :cond_1c
    new-array v3, v3, [Ljava/lang/String;

    .line 493
    .line 494
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 495
    .line 496
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    const-string v4, "Content-Type"

    .line 501
    .line 502
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-object/from16 v3, p30

    .line 506
    .line 507
    if-eqz v3, :cond_1d

    .line 508
    .line 509
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 510
    .line 511
    invoke-virtual {v4}, Lq4/e;->u()Lb9/w;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    new-instance v5, Lr4/o$A;

    .line 520
    .line 521
    invoke-direct {v5, v0, v3}, Lr4/o$A;-><init>(Lr4/o;Lq4/l$b;)V

    .line 522
    .line 523
    .line 524
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    :cond_1d
    const-string v3, "apikeyauth"

    .line 528
    .line 529
    const-string v4, "embyauth"

    .line 530
    .line 531
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 536
    .line 537
    const-string v5, "HEAD"

    .line 538
    .line 539
    const/4 v6, 0x0

    .line 540
    move-object/from16 p1, v4

    .line 541
    .line 542
    move-object/from16 p2, v17

    .line 543
    .line 544
    move-object/from16 p3, v5

    .line 545
    .line 546
    move-object/from16 p4, v14

    .line 547
    .line 548
    move-object/from16 p5, v16

    .line 549
    .line 550
    move-object/from16 p6, v6

    .line 551
    .line 552
    move-object/from16 p7, v1

    .line 553
    .line 554
    move-object/from16 p8, v2

    .line 555
    .line 556
    move-object/from16 p9, v3

    .line 557
    .line 558
    move-object/from16 p10, p31

    .line 559
    .line 560
    invoke-virtual/range {p1 .. p10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    return-object v1
.end method

.method public h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/a;)Lb9/e;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v15, p0

    .line 2
    .line 3
    move-object/from16 v14, p30

    .line 4
    .line 5
    if-eqz v14, :cond_0

    .line 6
    .line 7
    new-instance v0, Lr4/o$F;

    .line 8
    .line 9
    invoke-direct {v0, v15, v14}, Lr4/o$F;-><init>(Lr4/o;Lq4/a;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lr4/o$G;

    .line 13
    .line 14
    invoke-direct {v1, v15, v14}, Lr4/o$G;-><init>(Lr4/o;Lq4/a;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v30, v0

    .line 18
    .line 19
    move-object/from16 v31, v1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    move-object/from16 v30, v0

    .line 24
    .line 25
    move-object/from16 v31, v30

    .line 26
    .line 27
    :goto_0
    move-object/from16 v0, p0

    .line 28
    .line 29
    move-object/from16 v1, p1

    .line 30
    .line 31
    move-object/from16 v2, p2

    .line 32
    .line 33
    move-object/from16 v3, p3

    .line 34
    .line 35
    move-object/from16 v4, p4

    .line 36
    .line 37
    move-object/from16 v5, p5

    .line 38
    .line 39
    move-object/from16 v6, p6

    .line 40
    .line 41
    move-object/from16 v7, p7

    .line 42
    .line 43
    move-object/from16 v8, p8

    .line 44
    .line 45
    move-object/from16 v9, p9

    .line 46
    .line 47
    move-object/from16 v10, p10

    .line 48
    .line 49
    move-object/from16 v11, p11

    .line 50
    .line 51
    move-object/from16 v12, p12

    .line 52
    .line 53
    move-object/from16 v13, p13

    .line 54
    .line 55
    move-object/from16 v14, p14

    .line 56
    .line 57
    move-object/from16 v15, p15

    .line 58
    .line 59
    move-object/from16 v16, p16

    .line 60
    .line 61
    move-object/from16 v17, p17

    .line 62
    .line 63
    move-object/from16 v18, p18

    .line 64
    .line 65
    move-object/from16 v19, p19

    .line 66
    .line 67
    move-object/from16 v20, p20

    .line 68
    .line 69
    move-object/from16 v21, p21

    .line 70
    .line 71
    move-object/from16 v22, p22

    .line 72
    .line 73
    move-object/from16 v23, p23

    .line 74
    .line 75
    move-object/from16 v24, p24

    .line 76
    .line 77
    move-object/from16 v25, p25

    .line 78
    .line 79
    move-object/from16 v26, p26

    .line 80
    .line 81
    move-object/from16 v27, p27

    .line 82
    .line 83
    move-object/from16 v28, p28

    .line 84
    .line 85
    move-object/from16 v29, p29

    .line 86
    .line 87
    invoke-virtual/range {v0 .. v31}, Lr4/o;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object/from16 v1, p0

    .line 92
    .line 93
    iget-object v2, v1, Lr4/o;->a:Lq4/e;

    .line 94
    .line 95
    move-object/from16 v3, p30

    .line 96
    .line 97
    invoke-virtual {v2, v0, v3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method public final h0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p31}, Lr4/o;->g0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lq4/f;

    .line 11
    .line 12
    const-string v1, "Missing the required parameter \'container\' when calling headVideosByIdMasterM3u8(Async)"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    new-instance v0, Lq4/f;

    .line 19
    .line 20
    const-string v1, "Missing the required parameter \'id\' when calling headVideosByIdMasterM3u8(Async)"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    move-object/from16 v5, p6

    .line 12
    .line 13
    move-object/from16 v6, p7

    .line 14
    .line 15
    move-object/from16 v7, p8

    .line 16
    .line 17
    move-object/from16 v8, p9

    .line 18
    .line 19
    move-object/from16 v9, p10

    .line 20
    .line 21
    move-object/from16 v10, p11

    .line 22
    .line 23
    move-object/from16 v11, p12

    .line 24
    .line 25
    move-object/from16 v12, p13

    .line 26
    .line 27
    move-object/from16 v13, p14

    .line 28
    .line 29
    move-object/from16 v14, p15

    .line 30
    .line 31
    move-object/from16 v15, p16

    .line 32
    .line 33
    iget-object v15, v0, Lr4/o;->a:Lq4/e;

    .line 34
    .line 35
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v15, v14}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    const-string v15, "/Audio/{Id}/main.m3u8"

    .line 44
    .line 45
    const-string v13, "\\{Id\\}"

    .line 46
    .line 47
    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    new-instance v14, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v15, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    move-object/from16 v16, v15

    .line 64
    .line 65
    iget-object v15, v0, Lr4/o;->a:Lq4/e;

    .line 66
    .line 67
    move-object/from16 v17, v13

    .line 68
    .line 69
    const-string v13, "DeviceProfileId"

    .line 70
    .line 71
    invoke-virtual {v15, v13, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    move-object/from16 v17, v13

    .line 80
    .line 81
    move-object/from16 v16, v15

    .line 82
    .line 83
    :goto_0
    if-eqz v3, :cond_1

    .line 84
    .line 85
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 86
    .line 87
    const-string v13, "DeviceId"

    .line 88
    .line 89
    invoke-virtual {v2, v13, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    .line 95
    .line 96
    :cond_1
    if-eqz v1, :cond_2

    .line 97
    .line 98
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 99
    .line 100
    const-string v3, "Container"

    .line 101
    .line 102
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 107
    .line 108
    .line 109
    :cond_2
    if-eqz v4, :cond_3

    .line 110
    .line 111
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 112
    .line 113
    const-string v2, "AudioCodec"

    .line 114
    .line 115
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 120
    .line 121
    .line 122
    :cond_3
    if-eqz v5, :cond_4

    .line 123
    .line 124
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 125
    .line 126
    const-string v2, "EnableAutoStreamCopy"

    .line 127
    .line 128
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 133
    .line 134
    .line 135
    :cond_4
    if-eqz v6, :cond_5

    .line 136
    .line 137
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 138
    .line 139
    const-string v2, "AudioSampleRate"

    .line 140
    .line 141
    invoke-virtual {v1, v2, v6}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 146
    .line 147
    .line 148
    :cond_5
    if-eqz v7, :cond_6

    .line 149
    .line 150
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 151
    .line 152
    const-string v2, "AudioBitRate"

    .line 153
    .line 154
    invoke-virtual {v1, v2, v7}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 159
    .line 160
    .line 161
    :cond_6
    if-eqz v8, :cond_7

    .line 162
    .line 163
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 164
    .line 165
    const-string v2, "AudioChannels"

    .line 166
    .line 167
    invoke-virtual {v1, v2, v8}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 172
    .line 173
    .line 174
    :cond_7
    if-eqz v9, :cond_8

    .line 175
    .line 176
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 177
    .line 178
    const-string v2, "MaxAudioChannels"

    .line 179
    .line 180
    invoke-virtual {v1, v2, v9}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 185
    .line 186
    .line 187
    :cond_8
    if-eqz v10, :cond_9

    .line 188
    .line 189
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 190
    .line 191
    const-string v2, "Static"

    .line 192
    .line 193
    invoke-virtual {v1, v2, v10}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 198
    .line 199
    .line 200
    :cond_9
    if-eqz v11, :cond_a

    .line 201
    .line 202
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 203
    .line 204
    const-string v2, "Profile"

    .line 205
    .line 206
    invoke-virtual {v1, v2, v11}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 211
    .line 212
    .line 213
    :cond_a
    if-eqz v12, :cond_b

    .line 214
    .line 215
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 216
    .line 217
    const-string v2, "Level"

    .line 218
    .line 219
    invoke-virtual {v1, v2, v12}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 224
    .line 225
    .line 226
    :cond_b
    move-object/from16 v1, p14

    .line 227
    .line 228
    if-eqz v1, :cond_c

    .line 229
    .line 230
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 231
    .line 232
    const-string v3, "Framerate"

    .line 233
    .line 234
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 239
    .line 240
    .line 241
    :cond_c
    move-object/from16 v1, p15

    .line 242
    .line 243
    if-eqz v1, :cond_d

    .line 244
    .line 245
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 246
    .line 247
    const-string v3, "MaxFramerate"

    .line 248
    .line 249
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 254
    .line 255
    .line 256
    :cond_d
    move-object/from16 v1, p16

    .line 257
    .line 258
    if-eqz v1, :cond_e

    .line 259
    .line 260
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 261
    .line 262
    const-string v3, "CopyTimestamps"

    .line 263
    .line 264
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 269
    .line 270
    .line 271
    :cond_e
    move-object/from16 v1, p17

    .line 272
    .line 273
    if-eqz v1, :cond_f

    .line 274
    .line 275
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 276
    .line 277
    const-string v3, "StartTimeTicks"

    .line 278
    .line 279
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 284
    .line 285
    .line 286
    :cond_f
    move-object/from16 v1, p18

    .line 287
    .line 288
    if-eqz v1, :cond_10

    .line 289
    .line 290
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 291
    .line 292
    const-string v3, "Width"

    .line 293
    .line 294
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 299
    .line 300
    .line 301
    :cond_10
    move-object/from16 v1, p19

    .line 302
    .line 303
    if-eqz v1, :cond_11

    .line 304
    .line 305
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 306
    .line 307
    const-string v3, "Height"

    .line 308
    .line 309
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 314
    .line 315
    .line 316
    :cond_11
    move-object/from16 v1, p20

    .line 317
    .line 318
    if-eqz v1, :cond_12

    .line 319
    .line 320
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 321
    .line 322
    const-string v3, "MaxWidth"

    .line 323
    .line 324
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 329
    .line 330
    .line 331
    :cond_12
    move-object/from16 v1, p21

    .line 332
    .line 333
    if-eqz v1, :cond_13

    .line 334
    .line 335
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 336
    .line 337
    const-string v3, "MaxHeight"

    .line 338
    .line 339
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 344
    .line 345
    .line 346
    :cond_13
    move-object/from16 v1, p22

    .line 347
    .line 348
    if-eqz v1, :cond_14

    .line 349
    .line 350
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 351
    .line 352
    const-string v3, "VideoBitRate"

    .line 353
    .line 354
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 359
    .line 360
    .line 361
    :cond_14
    move-object/from16 v1, p23

    .line 362
    .line 363
    if-eqz v1, :cond_15

    .line 364
    .line 365
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 366
    .line 367
    const-string v3, "SubtitleStreamIndex"

    .line 368
    .line 369
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 374
    .line 375
    .line 376
    :cond_15
    move-object/from16 v1, p24

    .line 377
    .line 378
    if-eqz v1, :cond_16

    .line 379
    .line 380
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 381
    .line 382
    const-string v3, "SubtitleMethod"

    .line 383
    .line 384
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 389
    .line 390
    .line 391
    :cond_16
    move-object/from16 v1, p25

    .line 392
    .line 393
    if-eqz v1, :cond_17

    .line 394
    .line 395
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 396
    .line 397
    const-string v3, "MaxRefFrames"

    .line 398
    .line 399
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 404
    .line 405
    .line 406
    :cond_17
    move-object/from16 v1, p26

    .line 407
    .line 408
    if-eqz v1, :cond_18

    .line 409
    .line 410
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 411
    .line 412
    const-string v3, "MaxVideoBitDepth"

    .line 413
    .line 414
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 419
    .line 420
    .line 421
    :cond_18
    move-object/from16 v1, p27

    .line 422
    .line 423
    if-eqz v1, :cond_19

    .line 424
    .line 425
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 426
    .line 427
    const-string v3, "VideoCodec"

    .line 428
    .line 429
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 434
    .line 435
    .line 436
    :cond_19
    move-object/from16 v1, p28

    .line 437
    .line 438
    if-eqz v1, :cond_1a

    .line 439
    .line 440
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 441
    .line 442
    const-string v3, "AudioStreamIndex"

    .line 443
    .line 444
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 449
    .line 450
    .line 451
    :cond_1a
    move-object/from16 v1, p29

    .line 452
    .line 453
    if-eqz v1, :cond_1b

    .line 454
    .line 455
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 456
    .line 457
    const-string v3, "VideoStreamIndex"

    .line 458
    .line 459
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 464
    .line 465
    .line 466
    :cond_1b
    new-instance v1, Ljava/util/HashMap;

    .line 467
    .line 468
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 469
    .line 470
    .line 471
    new-instance v2, Ljava/util/HashMap;

    .line 472
    .line 473
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 474
    .line 475
    .line 476
    const/4 v3, 0x0

    .line 477
    new-array v4, v3, [Ljava/lang/String;

    .line 478
    .line 479
    iget-object v5, v0, Lr4/o;->a:Lq4/e;

    .line 480
    .line 481
    invoke-virtual {v5, v4}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    if-eqz v4, :cond_1c

    .line 486
    .line 487
    const-string v5, "Accept"

    .line 488
    .line 489
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    :cond_1c
    new-array v3, v3, [Ljava/lang/String;

    .line 493
    .line 494
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 495
    .line 496
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    const-string v4, "Content-Type"

    .line 501
    .line 502
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-object/from16 v3, p30

    .line 506
    .line 507
    if-eqz v3, :cond_1d

    .line 508
    .line 509
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 510
    .line 511
    invoke-virtual {v4}, Lq4/e;->u()Lb9/w;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    new-instance v5, Lr4/o$E;

    .line 520
    .line 521
    invoke-direct {v5, v0, v3}, Lr4/o$E;-><init>(Lr4/o;Lq4/l$b;)V

    .line 522
    .line 523
    .line 524
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    :cond_1d
    const-string v3, "apikeyauth"

    .line 528
    .line 529
    const-string v4, "embyauth"

    .line 530
    .line 531
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 536
    .line 537
    const-string v5, "GET"

    .line 538
    .line 539
    const/4 v6, 0x0

    .line 540
    move-object/from16 p1, v4

    .line 541
    .line 542
    move-object/from16 p2, v17

    .line 543
    .line 544
    move-object/from16 p3, v5

    .line 545
    .line 546
    move-object/from16 p4, v14

    .line 547
    .line 548
    move-object/from16 p5, v16

    .line 549
    .line 550
    move-object/from16 p6, v6

    .line 551
    .line 552
    move-object/from16 p7, v1

    .line 553
    .line 554
    move-object/from16 p8, v2

    .line 555
    .line 556
    move-object/from16 p9, v3

    .line 557
    .line 558
    move-object/from16 p10, p31

    .line 559
    .line 560
    invoke-virtual/range {p1 .. p10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    return-object v1
.end method

.method public i0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v12, p12

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move-object/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    move-object/from16 v16, p16

    .line 34
    .line 35
    move-object/from16 v17, p17

    .line 36
    .line 37
    move-object/from16 v18, p18

    .line 38
    .line 39
    move-object/from16 v19, p19

    .line 40
    .line 41
    move-object/from16 v20, p20

    .line 42
    .line 43
    move-object/from16 v21, p21

    .line 44
    .line 45
    move-object/from16 v22, p22

    .line 46
    .line 47
    move-object/from16 v23, p23

    .line 48
    .line 49
    move-object/from16 v24, p24

    .line 50
    .line 51
    move-object/from16 v25, p25

    .line 52
    .line 53
    move-object/from16 v26, p26

    .line 54
    .line 55
    move-object/from16 v27, p27

    .line 56
    .line 57
    move-object/from16 v28, p28

    .line 58
    .line 59
    move-object/from16 v29, p29

    .line 60
    .line 61
    const/16 v30, 0x0

    .line 62
    .line 63
    const/16 v31, 0x0

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v31}, Lr4/o;->h0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    move-object/from16 v1, p0

    .line 70
    .line 71
    iget-object v2, v1, Lr4/o;->a:Lq4/e;

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public final j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p31}, Lr4/o;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lq4/f;

    .line 11
    .line 12
    const-string v1, "Missing the required parameter \'container\' when calling getAudioByIdMainM3u8(Async)"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    new-instance v0, Lq4/f;

    .line 19
    .line 20
    const-string v1, "Missing the required parameter \'id\' when calling getAudioByIdMainM3u8(Async)"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public j0(Lq4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr4/o;->a:Lq4/e;

    .line 2
    .line 3
    return-void
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v12, p12

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move-object/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    move-object/from16 v16, p16

    .line 34
    .line 35
    move-object/from16 v17, p17

    .line 36
    .line 37
    move-object/from16 v18, p18

    .line 38
    .line 39
    move-object/from16 v19, p19

    .line 40
    .line 41
    move-object/from16 v20, p20

    .line 42
    .line 43
    move-object/from16 v21, p21

    .line 44
    .line 45
    move-object/from16 v22, p22

    .line 46
    .line 47
    move-object/from16 v23, p23

    .line 48
    .line 49
    move-object/from16 v24, p24

    .line 50
    .line 51
    move-object/from16 v25, p25

    .line 52
    .line 53
    move-object/from16 v26, p26

    .line 54
    .line 55
    move-object/from16 v27, p27

    .line 56
    .line 57
    move-object/from16 v28, p28

    .line 58
    .line 59
    move-object/from16 v29, p29

    .line 60
    .line 61
    const/16 v30, 0x0

    .line 62
    .line 63
    const/16 v31, 0x0

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v31}, Lr4/o;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    move-object/from16 v1, p0

    .line 70
    .line 71
    iget-object v2, v1, Lr4/o;->a:Lq4/e;

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual/range {p0 .. p29}, Lr4/o;->p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public m(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/a;)Lb9/e;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v15, p0

    .line 2
    .line 3
    move-object/from16 v14, p30

    .line 4
    .line 5
    if-eqz v14, :cond_0

    .line 6
    .line 7
    new-instance v0, Lr4/o$I;

    .line 8
    .line 9
    invoke-direct {v0, v15, v14}, Lr4/o$I;-><init>(Lr4/o;Lq4/a;)V

    .line 10
    .line 11
    .line 12
    new-instance v1, Lr4/o$J;

    .line 13
    .line 14
    invoke-direct {v1, v15, v14}, Lr4/o$J;-><init>(Lr4/o;Lq4/a;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v30, v0

    .line 18
    .line 19
    move-object/from16 v31, v1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    move-object/from16 v30, v0

    .line 24
    .line 25
    move-object/from16 v31, v30

    .line 26
    .line 27
    :goto_0
    move-object/from16 v0, p0

    .line 28
    .line 29
    move-object/from16 v1, p1

    .line 30
    .line 31
    move-object/from16 v2, p2

    .line 32
    .line 33
    move-object/from16 v3, p3

    .line 34
    .line 35
    move-object/from16 v4, p4

    .line 36
    .line 37
    move-object/from16 v5, p5

    .line 38
    .line 39
    move-object/from16 v6, p6

    .line 40
    .line 41
    move-object/from16 v7, p7

    .line 42
    .line 43
    move-object/from16 v8, p8

    .line 44
    .line 45
    move-object/from16 v9, p9

    .line 46
    .line 47
    move-object/from16 v10, p10

    .line 48
    .line 49
    move-object/from16 v11, p11

    .line 50
    .line 51
    move-object/from16 v12, p12

    .line 52
    .line 53
    move-object/from16 v13, p13

    .line 54
    .line 55
    move-object/from16 v14, p14

    .line 56
    .line 57
    move-object/from16 v15, p15

    .line 58
    .line 59
    move-object/from16 v16, p16

    .line 60
    .line 61
    move-object/from16 v17, p17

    .line 62
    .line 63
    move-object/from16 v18, p18

    .line 64
    .line 65
    move-object/from16 v19, p19

    .line 66
    .line 67
    move-object/from16 v20, p20

    .line 68
    .line 69
    move-object/from16 v21, p21

    .line 70
    .line 71
    move-object/from16 v22, p22

    .line 72
    .line 73
    move-object/from16 v23, p23

    .line 74
    .line 75
    move-object/from16 v24, p24

    .line 76
    .line 77
    move-object/from16 v25, p25

    .line 78
    .line 79
    move-object/from16 v26, p26

    .line 80
    .line 81
    move-object/from16 v27, p27

    .line 82
    .line 83
    move-object/from16 v28, p28

    .line 84
    .line 85
    move-object/from16 v29, p29

    .line 86
    .line 87
    invoke-virtual/range {v0 .. v31}, Lr4/o;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    move-object/from16 v1, p0

    .line 92
    .line 93
    iget-object v2, v1, Lr4/o;->a:Lq4/e;

    .line 94
    .line 95
    move-object/from16 v3, p30

    .line 96
    .line 97
    invoke-virtual {v2, v0, v3}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 98
    .line 99
    .line 100
    return-object v0
.end method

.method public n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    move-object/from16 v5, p6

    .line 12
    .line 13
    move-object/from16 v6, p7

    .line 14
    .line 15
    move-object/from16 v7, p8

    .line 16
    .line 17
    move-object/from16 v8, p9

    .line 18
    .line 19
    move-object/from16 v9, p10

    .line 20
    .line 21
    move-object/from16 v10, p11

    .line 22
    .line 23
    move-object/from16 v11, p12

    .line 24
    .line 25
    move-object/from16 v12, p13

    .line 26
    .line 27
    move-object/from16 v13, p14

    .line 28
    .line 29
    move-object/from16 v14, p15

    .line 30
    .line 31
    move-object/from16 v15, p16

    .line 32
    .line 33
    iget-object v15, v0, Lr4/o;->a:Lq4/e;

    .line 34
    .line 35
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v14

    .line 39
    invoke-virtual {v15, v14}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v14

    .line 43
    const-string v15, "/Audio/{Id}/master.m3u8"

    .line 44
    .line 45
    const-string v13, "\\{Id\\}"

    .line 46
    .line 47
    invoke-virtual {v15, v13, v14}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    new-instance v14, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v15, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    move-object/from16 v16, v15

    .line 64
    .line 65
    iget-object v15, v0, Lr4/o;->a:Lq4/e;

    .line 66
    .line 67
    move-object/from16 v17, v13

    .line 68
    .line 69
    const-string v13, "DeviceProfileId"

    .line 70
    .line 71
    invoke-virtual {v15, v13, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    move-object/from16 v17, v13

    .line 80
    .line 81
    move-object/from16 v16, v15

    .line 82
    .line 83
    :goto_0
    if-eqz v3, :cond_1

    .line 84
    .line 85
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 86
    .line 87
    const-string v13, "DeviceId"

    .line 88
    .line 89
    invoke-virtual {v2, v13, v3}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-interface {v14, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    .line 95
    .line 96
    :cond_1
    if-eqz v1, :cond_2

    .line 97
    .line 98
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 99
    .line 100
    const-string v3, "Container"

    .line 101
    .line 102
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 107
    .line 108
    .line 109
    :cond_2
    if-eqz v4, :cond_3

    .line 110
    .line 111
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 112
    .line 113
    const-string v2, "AudioCodec"

    .line 114
    .line 115
    invoke-virtual {v1, v2, v4}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 120
    .line 121
    .line 122
    :cond_3
    if-eqz v5, :cond_4

    .line 123
    .line 124
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 125
    .line 126
    const-string v2, "EnableAutoStreamCopy"

    .line 127
    .line 128
    invoke-virtual {v1, v2, v5}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 133
    .line 134
    .line 135
    :cond_4
    if-eqz v6, :cond_5

    .line 136
    .line 137
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 138
    .line 139
    const-string v2, "AudioSampleRate"

    .line 140
    .line 141
    invoke-virtual {v1, v2, v6}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 146
    .line 147
    .line 148
    :cond_5
    if-eqz v7, :cond_6

    .line 149
    .line 150
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 151
    .line 152
    const-string v2, "AudioBitRate"

    .line 153
    .line 154
    invoke-virtual {v1, v2, v7}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 159
    .line 160
    .line 161
    :cond_6
    if-eqz v8, :cond_7

    .line 162
    .line 163
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 164
    .line 165
    const-string v2, "AudioChannels"

    .line 166
    .line 167
    invoke-virtual {v1, v2, v8}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 172
    .line 173
    .line 174
    :cond_7
    if-eqz v9, :cond_8

    .line 175
    .line 176
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 177
    .line 178
    const-string v2, "MaxAudioChannels"

    .line 179
    .line 180
    invoke-virtual {v1, v2, v9}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 185
    .line 186
    .line 187
    :cond_8
    if-eqz v10, :cond_9

    .line 188
    .line 189
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 190
    .line 191
    const-string v2, "Static"

    .line 192
    .line 193
    invoke-virtual {v1, v2, v10}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 198
    .line 199
    .line 200
    :cond_9
    if-eqz v11, :cond_a

    .line 201
    .line 202
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 203
    .line 204
    const-string v2, "Profile"

    .line 205
    .line 206
    invoke-virtual {v1, v2, v11}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 211
    .line 212
    .line 213
    :cond_a
    if-eqz v12, :cond_b

    .line 214
    .line 215
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 216
    .line 217
    const-string v2, "Level"

    .line 218
    .line 219
    invoke-virtual {v1, v2, v12}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 224
    .line 225
    .line 226
    :cond_b
    move-object/from16 v1, p14

    .line 227
    .line 228
    if-eqz v1, :cond_c

    .line 229
    .line 230
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 231
    .line 232
    const-string v3, "Framerate"

    .line 233
    .line 234
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 239
    .line 240
    .line 241
    :cond_c
    move-object/from16 v1, p15

    .line 242
    .line 243
    if-eqz v1, :cond_d

    .line 244
    .line 245
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 246
    .line 247
    const-string v3, "MaxFramerate"

    .line 248
    .line 249
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 254
    .line 255
    .line 256
    :cond_d
    move-object/from16 v1, p16

    .line 257
    .line 258
    if-eqz v1, :cond_e

    .line 259
    .line 260
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 261
    .line 262
    const-string v3, "CopyTimestamps"

    .line 263
    .line 264
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 269
    .line 270
    .line 271
    :cond_e
    move-object/from16 v1, p17

    .line 272
    .line 273
    if-eqz v1, :cond_f

    .line 274
    .line 275
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 276
    .line 277
    const-string v3, "StartTimeTicks"

    .line 278
    .line 279
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 284
    .line 285
    .line 286
    :cond_f
    move-object/from16 v1, p18

    .line 287
    .line 288
    if-eqz v1, :cond_10

    .line 289
    .line 290
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 291
    .line 292
    const-string v3, "Width"

    .line 293
    .line 294
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 299
    .line 300
    .line 301
    :cond_10
    move-object/from16 v1, p19

    .line 302
    .line 303
    if-eqz v1, :cond_11

    .line 304
    .line 305
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 306
    .line 307
    const-string v3, "Height"

    .line 308
    .line 309
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 314
    .line 315
    .line 316
    :cond_11
    move-object/from16 v1, p20

    .line 317
    .line 318
    if-eqz v1, :cond_12

    .line 319
    .line 320
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 321
    .line 322
    const-string v3, "MaxWidth"

    .line 323
    .line 324
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 329
    .line 330
    .line 331
    :cond_12
    move-object/from16 v1, p21

    .line 332
    .line 333
    if-eqz v1, :cond_13

    .line 334
    .line 335
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 336
    .line 337
    const-string v3, "MaxHeight"

    .line 338
    .line 339
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 344
    .line 345
    .line 346
    :cond_13
    move-object/from16 v1, p22

    .line 347
    .line 348
    if-eqz v1, :cond_14

    .line 349
    .line 350
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 351
    .line 352
    const-string v3, "VideoBitRate"

    .line 353
    .line 354
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 359
    .line 360
    .line 361
    :cond_14
    move-object/from16 v1, p23

    .line 362
    .line 363
    if-eqz v1, :cond_15

    .line 364
    .line 365
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 366
    .line 367
    const-string v3, "SubtitleStreamIndex"

    .line 368
    .line 369
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 374
    .line 375
    .line 376
    :cond_15
    move-object/from16 v1, p24

    .line 377
    .line 378
    if-eqz v1, :cond_16

    .line 379
    .line 380
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 381
    .line 382
    const-string v3, "SubtitleMethod"

    .line 383
    .line 384
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 389
    .line 390
    .line 391
    :cond_16
    move-object/from16 v1, p25

    .line 392
    .line 393
    if-eqz v1, :cond_17

    .line 394
    .line 395
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 396
    .line 397
    const-string v3, "MaxRefFrames"

    .line 398
    .line 399
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 404
    .line 405
    .line 406
    :cond_17
    move-object/from16 v1, p26

    .line 407
    .line 408
    if-eqz v1, :cond_18

    .line 409
    .line 410
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 411
    .line 412
    const-string v3, "MaxVideoBitDepth"

    .line 413
    .line 414
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 419
    .line 420
    .line 421
    :cond_18
    move-object/from16 v1, p27

    .line 422
    .line 423
    if-eqz v1, :cond_19

    .line 424
    .line 425
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 426
    .line 427
    const-string v3, "VideoCodec"

    .line 428
    .line 429
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 430
    .line 431
    .line 432
    move-result-object v1

    .line 433
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 434
    .line 435
    .line 436
    :cond_19
    move-object/from16 v1, p28

    .line 437
    .line 438
    if-eqz v1, :cond_1a

    .line 439
    .line 440
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 441
    .line 442
    const-string v3, "AudioStreamIndex"

    .line 443
    .line 444
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 449
    .line 450
    .line 451
    :cond_1a
    move-object/from16 v1, p29

    .line 452
    .line 453
    if-eqz v1, :cond_1b

    .line 454
    .line 455
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 456
    .line 457
    const-string v3, "VideoStreamIndex"

    .line 458
    .line 459
    invoke-virtual {v2, v3, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-interface {v14, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 464
    .line 465
    .line 466
    :cond_1b
    new-instance v1, Ljava/util/HashMap;

    .line 467
    .line 468
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 469
    .line 470
    .line 471
    new-instance v2, Ljava/util/HashMap;

    .line 472
    .line 473
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 474
    .line 475
    .line 476
    const/4 v3, 0x0

    .line 477
    new-array v4, v3, [Ljava/lang/String;

    .line 478
    .line 479
    iget-object v5, v0, Lr4/o;->a:Lq4/e;

    .line 480
    .line 481
    invoke-virtual {v5, v4}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v4

    .line 485
    if-eqz v4, :cond_1c

    .line 486
    .line 487
    const-string v5, "Accept"

    .line 488
    .line 489
    invoke-interface {v1, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    :cond_1c
    new-array v3, v3, [Ljava/lang/String;

    .line 493
    .line 494
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 495
    .line 496
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    const-string v4, "Content-Type"

    .line 501
    .line 502
    invoke-interface {v1, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-object/from16 v3, p30

    .line 506
    .line 507
    if-eqz v3, :cond_1d

    .line 508
    .line 509
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 510
    .line 511
    invoke-virtual {v4}, Lq4/e;->u()Lb9/w;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    invoke-virtual {v4}, Lb9/w;->B()Ljava/util/List;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    new-instance v5, Lr4/o$H;

    .line 520
    .line 521
    invoke-direct {v5, v0, v3}, Lr4/o$H;-><init>(Lr4/o;Lq4/l$b;)V

    .line 522
    .line 523
    .line 524
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    :cond_1d
    const-string v3, "apikeyauth"

    .line 528
    .line 529
    const-string v4, "embyauth"

    .line 530
    .line 531
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 536
    .line 537
    const-string v5, "GET"

    .line 538
    .line 539
    const/4 v6, 0x0

    .line 540
    move-object/from16 p1, v4

    .line 541
    .line 542
    move-object/from16 p2, v17

    .line 543
    .line 544
    move-object/from16 p3, v5

    .line 545
    .line 546
    move-object/from16 p4, v14

    .line 547
    .line 548
    move-object/from16 p5, v16

    .line 549
    .line 550
    move-object/from16 p6, v6

    .line 551
    .line 552
    move-object/from16 p7, v1

    .line 553
    .line 554
    move-object/from16 p8, v2

    .line 555
    .line 556
    move-object/from16 p9, v3

    .line 557
    .line 558
    move-object/from16 p10, p31

    .line 559
    .line 560
    invoke-virtual/range {p1 .. p10}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 561
    .line 562
    .line 563
    move-result-object v1

    .line 564
    return-object v1
.end method

.method public final o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    invoke-virtual/range {p0 .. p31}, Lr4/o;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Lq4/f;

    .line 11
    .line 12
    const-string v1, "Missing the required parameter \'container\' when calling getAudioByIdMasterM3u8(Async)"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    new-instance v0, Lq4/f;

    .line 19
    .line 20
    const-string v1, "Missing the required parameter \'id\' when calling getAudioByIdMasterM3u8(Async)"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public p(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lq4/g;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v12, p12

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move-object/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    move-object/from16 v16, p16

    .line 34
    .line 35
    move-object/from16 v17, p17

    .line 36
    .line 37
    move-object/from16 v18, p18

    .line 38
    .line 39
    move-object/from16 v19, p19

    .line 40
    .line 41
    move-object/from16 v20, p20

    .line 42
    .line 43
    move-object/from16 v21, p21

    .line 44
    .line 45
    move-object/from16 v22, p22

    .line 46
    .line 47
    move-object/from16 v23, p23

    .line 48
    .line 49
    move-object/from16 v24, p24

    .line 50
    .line 51
    move-object/from16 v25, p25

    .line 52
    .line 53
    move-object/from16 v26, p26

    .line 54
    .line 55
    move-object/from16 v27, p27

    .line 56
    .line 57
    move-object/from16 v28, p28

    .line 58
    .line 59
    move-object/from16 v29, p29

    .line 60
    .line 61
    const/16 v30, 0x0

    .line 62
    .line 63
    const/16 v31, 0x0

    .line 64
    .line 65
    invoke-virtual/range {v0 .. v31}, Lr4/o;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/auraudio/eby/io/swagger/client/model/DlnaSubtitleDeliveryMethod;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    move-object/from16 v1, p0

    .line 70
    .line 71
    iget-object v2, v1, Lr4/o;->a:Lq4/e;

    .line 72
    .line 73
    invoke-virtual {v2, v0}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    return-object v0
.end method

.method public q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lr4/o;->u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p5, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/o$b;

    .line 4
    .line 5
    invoke-direct {v0, p0, p5}, Lr4/o$b;-><init>(Lr4/o;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/o$c;

    .line 9
    .line 10
    invoke-direct {v1, p0, p5}, Lr4/o$c;-><init>(Lr4/o;Lq4/a;)V

    .line 11
    .line 12
    .line 13
    move-object v6, v0

    .line 14
    move-object v7, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    move-object v6, v0

    .line 18
    move-object v7, v6

    .line 19
    :goto_0
    move-object v1, p0

    .line 20
    move-object v2, p1

    .line 21
    move-object v3, p2

    .line 22
    move-object v4, p3

    .line 23
    move-object v5, p4

    .line 24
    invoke-virtual/range {v1 .. v7}, Lr4/o;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p2, p0, Lr4/o;->a:Lq4/e;

    .line 29
    .line 30
    invoke-virtual {p2, p1, p5}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 31
    .line 32
    .line 33
    return-object p1
.end method

.method public s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    move-object/from16 v1, p5

    .line 3
    .line 4
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 5
    .line 6
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-virtual {v2, v3}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, "/Videos/{Id}/hls1/{PlaylistId}/{SegmentId}.{SegmentContainer}"

    .line 15
    .line 16
    const-string v4, "\\{SegmentContainer\\}"

    .line 17
    .line 18
    invoke-virtual {v3, v4, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 23
    .line 24
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    const-string v4, "\\{SegmentId\\}"

    .line 33
    .line 34
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 39
    .line 40
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const-string v4, "\\{Id\\}"

    .line 49
    .line 50
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 55
    .line 56
    invoke-virtual/range {p4 .. p4}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v3, v4}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    const-string v4, "\\{PlaylistId\\}"

    .line 65
    .line 66
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    new-instance v8, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 73
    .line 74
    .line 75
    new-instance v9, Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    new-instance v11, Ljava/util/HashMap;

    .line 81
    .line 82
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 83
    .line 84
    .line 85
    new-instance v12, Ljava/util/HashMap;

    .line 86
    .line 87
    invoke-direct {v12}, Ljava/util/HashMap;-><init>()V

    .line 88
    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    new-array v3, v2, [Ljava/lang/String;

    .line 92
    .line 93
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 94
    .line 95
    invoke-virtual {v4, v3}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    if-eqz v3, :cond_0

    .line 100
    .line 101
    const-string v4, "Accept"

    .line 102
    .line 103
    invoke-interface {v11, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    :cond_0
    new-array v3, v2, [Ljava/lang/String;

    .line 107
    .line 108
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 109
    .line 110
    invoke-virtual {v4, v3}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    const-string v4, "Content-Type"

    .line 115
    .line 116
    invoke-interface {v11, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    if-eqz v1, :cond_1

    .line 120
    .line 121
    iget-object v3, v0, Lr4/o;->a:Lq4/e;

    .line 122
    .line 123
    invoke-virtual {v3}, Lq4/e;->u()Lb9/w;

    .line 124
    .line 125
    .line 126
    move-result-object v3

    .line 127
    invoke-virtual {v3}, Lb9/w;->B()Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    new-instance v4, Lr4/o$a;

    .line 132
    .line 133
    invoke-direct {v4, p0, v1}, Lr4/o$a;-><init>(Lr4/o;Lq4/l$b;)V

    .line 134
    .line 135
    .line 136
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    :cond_1
    new-array v13, v2, [Ljava/lang/String;

    .line 140
    .line 141
    iget-object v5, v0, Lr4/o;->a:Lq4/e;

    .line 142
    .line 143
    const-string v7, "GET"

    .line 144
    .line 145
    const/4 v10, 0x0

    .line 146
    move-object/from16 v14, p6

    .line 147
    .line 148
    invoke-virtual/range {v5 .. v14}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    return-object v1
.end method

.method public final t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    if-eqz p2, :cond_2

    .line 4
    .line 5
    if-eqz p3, :cond_1

    .line 6
    .line 7
    if-eqz p4, :cond_0

    .line 8
    .line 9
    invoke-virtual/range {p0 .. p6}, Lr4/o;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance p1, Lq4/f;

    .line 15
    .line 16
    const-string p2, "Missing the required parameter \'playlistId\' when calling getVideosByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 17
    .line 18
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    new-instance p1, Lq4/f;

    .line 23
    .line 24
    const-string p2, "Missing the required parameter \'id\' when calling getVideosByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 25
    .line 26
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_2
    new-instance p1, Lq4/f;

    .line 31
    .line 32
    const-string p2, "Missing the required parameter \'segmentId\' when calling getVideosByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 33
    .line 34
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p1

    .line 38
    :cond_3
    new-instance p1, Lq4/f;

    .line 39
    .line 40
    const-string p2, "Missing the required parameter \'segmentContainer\' when calling getVideosByIdHls1ByPlaylistidBySegmentidBySegmentcontainer(Async)"

    .line 41
    .line 42
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1
.end method

.method public u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq4/g;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v6, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v4, p4

    .line 8
    invoke-virtual/range {v0 .. v6}, Lr4/o;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, Lr4/o;->a:Lq4/e;

    .line 13
    .line 14
    invoke-virtual {p2, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public v(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lr4/o;->z(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lq4/g;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public w(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lq4/a;)Lb9/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            "Lq4/a<",
            "Ljava/lang/Void;",
            ">;)",
            "Lb9/e;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p4, :cond_0

    .line 2
    .line 3
    new-instance v0, Lr4/o$e;

    .line 4
    .line 5
    invoke-direct {v0, p0, p4}, Lr4/o$e;-><init>(Lr4/o;Lq4/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lr4/o$f;

    .line 9
    .line 10
    invoke-direct {v1, p0, p4}, Lr4/o$f;-><init>(Lr4/o;Lq4/a;)V

    .line 11
    .line 12
    .line 13
    move-object v5, v0

    .line 14
    move-object v6, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    move-object v5, v0

    .line 18
    move-object v6, v5

    .line 19
    :goto_0
    move-object v1, p0

    .line 20
    move-object v2, p1

    .line 21
    move-object v3, p2

    .line 22
    move-object v4, p3

    .line 23
    invoke-virtual/range {v1 .. v6}, Lr4/o;->y(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object p2, p0, Lr4/o;->a:Lq4/e;

    .line 28
    .line 29
    invoke-virtual {p2, p1, p4}, Lq4/e;->n(Lb9/e;Lq4/a;)V

    .line 30
    .line 31
    .line 32
    return-object p1
.end method

.method public x(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 10
    .line 11
    invoke-virtual/range {p1 .. p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v4, v5}, Lq4/e;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const-string v5, "/Videos/{Id}/live_subtitles.m3u8"

    .line 20
    .line 21
    const-string v6, "\\{Id\\}"

    .line 22
    .line 23
    invoke-virtual {v5, v6, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    new-instance v10, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v11, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 40
    .line 41
    const-string v5, "SubtitleSegmentLength"

    .line 42
    .line 43
    invoke-virtual {v4, v5, v1}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 48
    .line 49
    .line 50
    :cond_0
    if-eqz v2, :cond_1

    .line 51
    .line 52
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 53
    .line 54
    const-string v4, "ManifestSubtitles"

    .line 55
    .line 56
    invoke-virtual {v1, v4, v2}, Lq4/e;->H(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-interface {v10, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 61
    .line 62
    .line 63
    :cond_1
    new-instance v13, Ljava/util/HashMap;

    .line 64
    .line 65
    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 66
    .line 67
    .line 68
    new-instance v14, Ljava/util/HashMap;

    .line 69
    .line 70
    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 71
    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    new-array v2, v1, [Ljava/lang/String;

    .line 75
    .line 76
    iget-object v4, v0, Lr4/o;->a:Lq4/e;

    .line 77
    .line 78
    invoke-virtual {v4, v2}, Lq4/e;->N([Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    if-eqz v2, :cond_2

    .line 83
    .line 84
    const-string v4, "Accept"

    .line 85
    .line 86
    invoke-interface {v13, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    :cond_2
    new-array v1, v1, [Ljava/lang/String;

    .line 90
    .line 91
    iget-object v2, v0, Lr4/o;->a:Lq4/e;

    .line 92
    .line 93
    invoke-virtual {v2, v1}, Lq4/e;->O([Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    const-string v2, "Content-Type"

    .line 98
    .line 99
    invoke-interface {v13, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    if-eqz v3, :cond_3

    .line 103
    .line 104
    iget-object v1, v0, Lr4/o;->a:Lq4/e;

    .line 105
    .line 106
    invoke-virtual {v1}, Lq4/e;->u()Lb9/w;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {v1}, Lb9/w;->B()Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    new-instance v2, Lr4/o$d;

    .line 115
    .line 116
    invoke-direct {v2, v0, v3}, Lr4/o$d;-><init>(Lr4/o;Lq4/l$b;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    :cond_3
    const-string v1, "apikeyauth"

    .line 123
    .line 124
    const-string v2, "embyauth"

    .line 125
    .line 126
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v15

    .line 130
    iget-object v7, v0, Lr4/o;->a:Lq4/e;

    .line 131
    .line 132
    const-string v9, "GET"

    .line 133
    .line 134
    const/4 v12, 0x0

    .line 135
    move-object/from16 v16, p5

    .line 136
    .line 137
    invoke-virtual/range {v7 .. v16}, Lq4/e;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Object;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;Lq4/k$b;)Lb9/e;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    return-object v1
.end method

.method public final y(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    invoke-virtual/range {p0 .. p5}, Lr4/o;->x(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Lq4/f;

    .line 13
    .line 14
    const-string p2, "Missing the required parameter \'manifestSubtitles\' when calling getVideosByIdLiveSubtitlesM3u8(Async)"

    .line 15
    .line 16
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1

    .line 20
    :cond_1
    new-instance p1, Lq4/f;

    .line 21
    .line 22
    const-string p2, "Missing the required parameter \'subtitleSegmentLength\' when calling getVideosByIdLiveSubtitlesM3u8(Async)"

    .line 23
    .line 24
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p1

    .line 28
    :cond_2
    new-instance p1, Lq4/f;

    .line 29
    .line 30
    const-string p2, "Missing the required parameter \'id\' when calling getVideosByIdLiveSubtitlesM3u8(Async)"

    .line 31
    .line 32
    invoke-direct {p1, p2}, Lq4/f;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw p1
.end method

.method public z(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lq4/g;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ")",
            "Lq4/g<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lq4/f;
        }
    .end annotation

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, Lr4/o;->y(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p2, p0, Lr4/o;->a:Lq4/e;

    .line 12
    .line 13
    invoke-virtual {p2, p1}, Lq4/e;->k(Lb9/e;)Lq4/g;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
