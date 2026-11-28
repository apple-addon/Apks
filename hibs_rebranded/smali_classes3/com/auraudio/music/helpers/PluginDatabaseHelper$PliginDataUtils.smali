.class public Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/helpers/PluginDatabaseHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "PliginDataUtils"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils$Downloadlistener;
    }
.end annotation


# static fields
.field private static dataUtils:Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;


# instance fields
.field downloadlistener:Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils$Downloadlistener;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;->dataUtils:Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;->dataUtils:Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;->dataUtils:Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public AddDataToDatabase(Ljava/util/List;Landroid/content/Context;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDatabaseHelper;->getInstance()Lcom/auraudio/music/helpers/PluginDatabaseHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/PluginDatabaseHelper;->openDatabase(Landroid/content/Context;)Landroid/database/sqlite/SQLiteDatabase;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDatabaseHelper;->access$000()V

    .line 12
    .line 13
    .line 14
    const-string v1, "delete from Plugin"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 34
    .line 35
    new-instance v3, Landroid/content/ContentValues;

    .line 36
    .line 37
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getCreateTime()J

    .line 53
    .line 54
    .line 55
    move-result-wide v7

    .line 56
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getDescribes()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getLanguage()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v10

    .line 64
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getMd5_code()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v11

    .line 68
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getRealName()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v12

    .line 72
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getSort()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v13

    .line 76
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getStatus()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v14

    .line 80
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getUpdateTime()J

    .line 81
    .line 82
    .line 83
    move-result-wide v15

    .line 84
    move-object/from16 p1, v1

    .line 85
    .line 86
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getUrl()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    move-object/from16 p2, v0

    .line 91
    .line 92
    invoke-virtual {v2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getVersionNumber()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    move-object/from16 v17, v2

    .line 97
    .line 98
    const-string v2, "s_id"

    .line 99
    .line 100
    invoke-virtual {v3, v2, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    const-string v2, "show_name"

    .line 104
    .line 105
    invoke-virtual {v3, v2, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    const-string v2, "plugin_name"

    .line 109
    .line 110
    invoke-virtual {v3, v2, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    const-string v4, "create_time"

    .line 118
    .line 119
    invoke-virtual {v3, v4, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 120
    .line 121
    .line 122
    const-string v2, "describes"

    .line 123
    .line 124
    invoke-virtual {v3, v2, v9}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    const-string v2, "language"

    .line 128
    .line 129
    invoke-virtual {v3, v2, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    const-string v2, "md5_code"

    .line 133
    .line 134
    invoke-virtual {v3, v2, v11}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    const-string v2, "real_name"

    .line 138
    .line 139
    invoke-virtual {v3, v2, v12}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    const-string v2, "sort"

    .line 143
    .line 144
    invoke-virtual {v3, v2, v13}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const-string v2, "status"

    .line 148
    .line 149
    invoke-virtual {v3, v2, v14}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    const-string v4, "update_time"

    .line 157
    .line 158
    invoke-virtual {v3, v4, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 159
    .line 160
    .line 161
    const-string v2, "url"

    .line 162
    .line 163
    invoke-virtual {v3, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    const-string v1, "version_number"

    .line 167
    .line 168
    invoke-virtual {v3, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual/range {v17 .. v17}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getCpuBit()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    if-nez v0, :cond_0

    .line 176
    .line 177
    const-string v0, "armeabi-v7a"

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_0
    invoke-virtual/range {v17 .. v17}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getCpuBit()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    :goto_1
    const-string v1, "cpuBit"

    .line 185
    .line 186
    invoke-virtual {v3, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    const-string v0, "channelType"

    .line 190
    .line 191
    invoke-virtual/range {v17 .. v17}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getChannelType()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-virtual {v3, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    const-string v0, "Plugin"

    .line 199
    .line 200
    const/4 v1, 0x0

    .line 201
    move-object/from16 v2, p2

    .line 202
    .line 203
    invoke-virtual {v2, v0, v1, v3}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 204
    .line 205
    .line 206
    move-object/from16 v1, p1

    .line 207
    .line 208
    move-object v0, v2

    .line 209
    goto/16 :goto_0

    .line 210
    .line 211
    :cond_1
    move-object v2, v0

    .line 212
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 213
    .line 214
    .line 215
    return-void
.end method

.method public SetDownloadlistener(Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils$Downloadlistener;)Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;->downloadlistener:Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils$Downloadlistener;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDataFromDatabase(Landroid/content/Context;)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDatabaseHelper;->access$000()V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/helpers/PluginDatabaseHelper;->getInstance()Lcom/auraudio/music/helpers/PluginDatabaseHelper;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    move-object/from16 v4, p1

    .line 17
    .line 18
    invoke-virtual {v3, v4}, Lcom/auraudio/music/helpers/PluginDatabaseHelper;->openDatabase(Landroid/content/Context;)Landroid/database/sqlite/SQLiteDatabase;

    .line 19
    .line 20
    .line 21
    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_4
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 22
    :try_start_1
    const-string v4, "SELECT * from Plugin"

    .line 23
    .line 24
    invoke-virtual {v3, v4, v2}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-interface {v2}, Landroid/database/Cursor;->getCount()I

    .line 29
    .line 30
    .line 31
    move-result v4
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 32
    if-lez v4, :cond_0

    .line 33
    .line 34
    :try_start_2
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    .line 35
    .line 36
    .line 37
    move-result v4
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    goto/16 :goto_6

    .line 43
    .line 44
    :catch_0
    move-exception v0

    .line 45
    goto/16 :goto_4

    .line 46
    .line 47
    :cond_0
    :goto_0
    :try_start_3
    iget-object v4, v1, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;->downloadlistener:Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils$Downloadlistener;

    .line 48
    .line 49
    invoke-interface {v4}, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils$Downloadlistener;->faild()V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_1
    new-instance v4, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 53
    .line 54
    invoke-direct {v4}, Lcom/auraudio/music/tools/DspPluginItemInfo;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v5, "s_id"

    .line 58
    .line 59
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    invoke-interface {v2, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    const-string v6, "show_name"

    .line 68
    .line 69
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    const-string v7, "plugin_name"

    .line 78
    .line 79
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    invoke-interface {v2, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    const-string v8, "create_time"

    .line 88
    .line 89
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    invoke-interface {v2, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 94
    .line 95
    .line 96
    move-result-wide v8

    .line 97
    const-string v10, "describes"

    .line 98
    .line 99
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result v10

    .line 103
    invoke-interface {v2, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v10

    .line 107
    const-string v11, "language"

    .line 108
    .line 109
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    move-result v11

    .line 113
    invoke-interface {v2, v11}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v11

    .line 117
    const-string v12, "md5_code"

    .line 118
    .line 119
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    move-result v12

    .line 123
    invoke-interface {v2, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v12

    .line 127
    const-string v13, "real_name"

    .line 128
    .line 129
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 130
    .line 131
    .line 132
    move-result v13

    .line 133
    invoke-interface {v2, v13}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v13

    .line 137
    const-string v14, "sort"

    .line 138
    .line 139
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 140
    .line 141
    .line 142
    move-result v14

    .line 143
    invoke-interface {v2, v14}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v14

    .line 147
    const-string v15, "status"

    .line 148
    .line 149
    invoke-interface {v2, v15}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    move-result v15

    .line 153
    invoke-interface {v2, v15}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v15
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 157
    move-object/from16 p1, v3

    .line 158
    .line 159
    :try_start_4
    const-string v3, "update_time"

    .line 160
    .line 161
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    move-result v3
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 165
    move-object/from16 v16, v0

    .line 166
    .line 167
    :try_start_5
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 168
    .line 169
    .line 170
    move-result-wide v0

    .line 171
    const-string v3, "url"

    .line 172
    .line 173
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    move-object/from16 v17, v3

    .line 182
    .line 183
    const-string v3, "version_number"

    .line 184
    .line 185
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    move-object/from16 v18, v3

    .line 194
    .line 195
    const-string v3, "cpuBit"

    .line 196
    .line 197
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 198
    .line 199
    .line 200
    move-result v3

    .line 201
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    move-object/from16 v19, v3

    .line 206
    .line 207
    const-string v3, "channelType"

    .line 208
    .line 209
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    invoke-virtual {v4, v5}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setId(Ljava/lang/String;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v4, v6}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setShowName(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v4, v7}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setPlugin_name(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v4, v8, v9}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCreateTime(J)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v4, v10}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setDescribes(Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    invoke-virtual {v4, v11}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setLanguage(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v4, v12}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setMd5_code(Ljava/lang/String;)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v4, v13}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setRealName(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v4, v14}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setSort(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v4, v15}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setStatus(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v4, v0, v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setUpdateTime(J)V

    .line 248
    .line 249
    .line 250
    move-object/from16 v0, v18

    .line 251
    .line 252
    invoke-virtual {v4, v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setVersionNumber(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    move-object/from16 v0, v17

    .line 256
    .line 257
    invoke-virtual {v4, v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setUrl(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    move-object/from16 v0, v19

    .line 261
    .line 262
    invoke-virtual {v4, v0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setCpuBit(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v4, v3}, Lcom/auraudio/music/tools/DspPluginItemInfo;->setChannelType(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    move-object/from16 v0, v16

    .line 269
    .line 270
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 274
    .line 275
    .line 276
    move-result v1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 277
    if-nez v1, :cond_3

    .line 278
    .line 279
    move-object/from16 v1, p0

    .line 280
    .line 281
    :try_start_6
    iget-object v3, v1, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;->downloadlistener:Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils$Downloadlistener;

    .line 282
    .line 283
    invoke-interface {v3, v0}, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils$Downloadlistener;->succed(Ljava/util/List;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 284
    .line 285
    .line 286
    invoke-interface {v2}, Landroid/database/Cursor;->isClosed()Z

    .line 287
    .line 288
    .line 289
    move-result v0

    .line 290
    if-nez v0, :cond_2

    .line 291
    .line 292
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 293
    .line 294
    .line 295
    :cond_2
    invoke-virtual/range {p1 .. p1}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 296
    .line 297
    .line 298
    move-result v0

    .line 299
    if-eqz v0, :cond_5

    .line 300
    .line 301
    invoke-virtual/range {p1 .. p1}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 302
    .line 303
    .line 304
    goto :goto_5

    .line 305
    :catchall_1
    move-exception v0

    .line 306
    :goto_2
    move-object/from16 v3, p1

    .line 307
    .line 308
    goto :goto_6

    .line 309
    :catch_1
    move-exception v0

    .line 310
    :goto_3
    move-object/from16 v3, p1

    .line 311
    .line 312
    goto :goto_4

    .line 313
    :cond_3
    move-object/from16 v1, p0

    .line 314
    .line 315
    move-object/from16 v3, p1

    .line 316
    .line 317
    goto/16 :goto_1

    .line 318
    .line 319
    :catchall_2
    move-exception v0

    .line 320
    move-object/from16 v1, p0

    .line 321
    .line 322
    goto :goto_2

    .line 323
    :catch_2
    move-exception v0

    .line 324
    move-object/from16 v1, p0

    .line 325
    .line 326
    goto :goto_3

    .line 327
    :catchall_3
    move-exception v0

    .line 328
    move-object/from16 p1, v3

    .line 329
    .line 330
    goto :goto_6

    .line 331
    :catch_3
    move-exception v0

    .line 332
    move-object/from16 p1, v3

    .line 333
    .line 334
    goto :goto_4

    .line 335
    :catchall_4
    move-exception v0

    .line 336
    move-object v3, v2

    .line 337
    goto :goto_6

    .line 338
    :catch_4
    move-exception v0

    .line 339
    move-object v3, v2

    .line 340
    :goto_4
    :try_start_7
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 341
    .line 342
    .line 343
    iget-object v0, v1, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils;->downloadlistener:Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils$Downloadlistener;

    .line 344
    .line 345
    invoke-interface {v0}, Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils$Downloadlistener;->faild()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 346
    .line 347
    .line 348
    if-eqz v2, :cond_4

    .line 349
    .line 350
    invoke-interface {v2}, Landroid/database/Cursor;->isClosed()Z

    .line 351
    .line 352
    .line 353
    move-result v0

    .line 354
    if-nez v0, :cond_4

    .line 355
    .line 356
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 357
    .line 358
    .line 359
    :cond_4
    if-eqz v3, :cond_5

    .line 360
    .line 361
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 362
    .line 363
    .line 364
    move-result v0

    .line 365
    if-eqz v0, :cond_5

    .line 366
    .line 367
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 368
    .line 369
    .line 370
    :cond_5
    :goto_5
    return-void

    .line 371
    :goto_6
    if-eqz v2, :cond_6

    .line 372
    .line 373
    invoke-interface {v2}, Landroid/database/Cursor;->isClosed()Z

    .line 374
    .line 375
    .line 376
    move-result v4

    .line 377
    if-nez v4, :cond_6

    .line 378
    .line 379
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 380
    .line 381
    .line 382
    :cond_6
    if-eqz v3, :cond_7

    .line 383
    .line 384
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteDatabase;->isOpen()Z

    .line 385
    .line 386
    .line 387
    move-result v2

    .line 388
    if-eqz v2, :cond_7

    .line 389
    .line 390
    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteClosable;->close()V

    .line 391
    .line 392
    .line 393
    :cond_7
    throw v0
.end method
