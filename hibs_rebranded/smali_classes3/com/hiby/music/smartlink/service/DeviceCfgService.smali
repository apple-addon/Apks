.class public Lcom/hiby/music/smartlink/service/DeviceCfgService;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getConfigs(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/hiby/music/smartlink/service/DeviceCfgService;->getJsonString(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static getJsonString(Ljava/lang/String;)Ljava/lang/String;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static/range {p0 .. p0}, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->getMenuLayoutById(Ljava/lang/String;)Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-static {v1}, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->toJsonObject(Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;)Lorg/json/JSONObject;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    new-instance v1, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;

    .line 19
    .line 20
    const-string v2, ""

    .line 21
    .line 22
    const-string v3, "Menu"

    .line 23
    .line 24
    invoke-direct {v1, v0, v2, v2, v3}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string v4, "0x1001"

    .line 28
    .line 29
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    const-string v6, "0x1104"

    .line 34
    .line 35
    if-eqz v5, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->setParentId(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const-string v2, "rootMenu"

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->setName(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    new-instance v2, Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v5, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;

    .line 51
    .line 52
    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 53
    .line 54
    const-string v8, "0x1101"

    .line 55
    .line 56
    const-string v9, "0x1001"

    .line 57
    .line 58
    const-string v10, "switch"

    .line 59
    .line 60
    const-string v11, "Switch"

    .line 61
    .line 62
    const-string v12, "bool"

    .line 63
    .line 64
    move-object v7, v5

    .line 65
    invoke-direct/range {v7 .. v13}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    new-instance v5, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;

    .line 72
    .line 73
    const-string v19, "string"

    .line 74
    .line 75
    const-string v20, "edit"

    .line 76
    .line 77
    const-string v15, "0x1102"

    .line 78
    .line 79
    const-string v16, "0x1001"

    .line 80
    .line 81
    const-string v17, "edit"

    .line 82
    .line 83
    const-string v18, "EditText"

    .line 84
    .line 85
    move-object v14, v5

    .line 86
    invoke-direct/range {v14 .. v20}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    new-instance v14, Ljava/util/ArrayList;

    .line 93
    .line 94
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 95
    .line 96
    .line 97
    const-string v5, "abc"

    .line 98
    .line 99
    invoke-interface {v14, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    const-string v5, "def"

    .line 103
    .line 104
    invoke-interface {v14, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    const-string v5, "ghi"

    .line 108
    .line 109
    invoke-interface {v14, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    new-instance v5, Lcom/hiby/music/smartlink/source/menu/MenuListDataItem;

    .line 113
    .line 114
    const-string v12, "string"

    .line 115
    .line 116
    const-string v13, "abc"

    .line 117
    .line 118
    const-string v8, "0x1103"

    .line 119
    .line 120
    const-string v9, "0x1001"

    .line 121
    .line 122
    const-string v10, "listbox"

    .line 123
    .line 124
    const-string v11, "ListBox"

    .line 125
    .line 126
    move-object v7, v5

    .line 127
    invoke-direct/range {v7 .. v14}, Lcom/hiby/music/smartlink/source/menu/MenuListDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/util/List;)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    new-instance v5, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;

    .line 134
    .line 135
    const/4 v7, 0x0

    .line 136
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v21

    .line 140
    const/16 v7, 0xa

    .line 141
    .line 142
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v22

    .line 146
    const/16 v7, -0xa

    .line 147
    .line 148
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object v23

    .line 152
    const/4 v7, 0x1

    .line 153
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    .line 155
    .line 156
    move-result-object v24

    .line 157
    const-string v25, "dB"

    .line 158
    .line 159
    const-string v16, "0x1105"

    .line 160
    .line 161
    const-string v17, "0x1001"

    .line 162
    .line 163
    const-string v18, "seekbar"

    .line 164
    .line 165
    const-string v19, "SeekBarH"

    .line 166
    .line 167
    const-string v20, "int32"

    .line 168
    .line 169
    move-object v15, v5

    .line 170
    invoke-direct/range {v15 .. v25}, Lcom/hiby/music/smartlink/source/menu/MenuStepDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    new-instance v5, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;

    .line 177
    .line 178
    const-string v7, "childMenu"

    .line 179
    .line 180
    invoke-direct {v5, v6, v4, v7, v3}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    invoke-interface {v2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->setChilds(Ljava/util/List;)V

    .line 187
    .line 188
    .line 189
    goto :goto_0

    .line 190
    :cond_1
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    if-eqz v2, :cond_2

    .line 195
    .line 196
    invoke-virtual {v1, v4}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->setParentId(Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    const-string v2, "child1"

    .line 200
    .line 201
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->setName(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    new-instance v2, Ljava/util/ArrayList;

    .line 205
    .line 206
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 207
    .line 208
    .line 209
    new-instance v10, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;

    .line 210
    .line 211
    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 212
    .line 213
    const-string v4, "0x1201"

    .line 214
    .line 215
    const-string v5, "0x1104"

    .line 216
    .line 217
    const-string v6, "switch"

    .line 218
    .line 219
    const-string v7, "CheckBox"

    .line 220
    .line 221
    const-string v8, "bool"

    .line 222
    .line 223
    move-object v3, v10

    .line 224
    invoke-direct/range {v3 .. v9}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    invoke-interface {v2, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    new-instance v3, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;

    .line 231
    .line 232
    const-string v16, "string"

    .line 233
    .line 234
    const-string v17, "edit"

    .line 235
    .line 236
    const-string v12, "0x1202"

    .line 237
    .line 238
    const-string v13, "0x1104"

    .line 239
    .line 240
    const-string v14, "edit"

    .line 241
    .line 242
    const-string v15, "EditText"

    .line 243
    .line 244
    move-object v11, v3

    .line 245
    invoke-direct/range {v11 .. v17}, Lcom/hiby/music/smartlink/source/menu/MenuBaseDataItem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->setChilds(Ljava/util/List;)V

    .line 252
    .line 253
    .line 254
    :cond_2
    :goto_0
    sget-object v2, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->menuMap:Ljava/util/HashMap;

    .line 255
    .line 256
    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    invoke-static {v1}, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->toJsonObject(Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;)Lorg/json/JSONObject;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    return-object v0
.end method

.method public static setConfigs(Ljava/lang/String;Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/hiby/music/smartlink/service/DeviceCfgService;->setJsonString(Ljava/lang/String;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, -0x1

    .line 10
    return p0
.end method

.method private static setJsonString(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-static {p1}, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->getMenuItem(Ljava/lang/String;)Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->getParentId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1}, Lcom/hiby/music/smartlink/tools/MenuJsonUtils;->getMenuLayoutById(Ljava/lang/String;)Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->getChilds()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-lez v2, :cond_2

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-ge v2, v3, :cond_2

    .line 38
    .line 39
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;

    .line 44
    .line 45
    invoke-virtual {v3}, Lcom/hiby/music/smartlink/source/menu/MenuBaseItem;->getId()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v3, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    if-eqz v3, :cond_1

    .line 54
    .line 55
    invoke-interface {v1, v2, p1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    const/4 p0, 0x1

    .line 59
    return p0

    .line 60
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    return v0
.end method
