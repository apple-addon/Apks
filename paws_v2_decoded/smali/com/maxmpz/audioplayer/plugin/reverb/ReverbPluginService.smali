.class public Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;
.super Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;
.source "_"


# static fields
.field public static final p:[F


# instance fields
.field public р:Lׅ/yi1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    new-array v0, v0, [F

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->p:[F

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->p:[F

    .line 2
    .line 3
    const-string v1, "plugins.reverb"

    .line 4
    .line 5
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;[FLjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-object p1, p0, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->р:Lׅ/yi1;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final O(Lׅ/d51;Ljava/lang/String;JLjava/lang/String;Z)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Lׅ/yi1;

    .line 3
    .line 4
    invoke-direct {v0, p3, p4, p2, p6}, Lׅ/yi1;-><init>(JLjava/lang/String;Z)V

    .line 5
    .line 6
    .line 7
    iput-object v0, p0, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->р:Lׅ/yi1;

    .line 8
    .line 9
    iget p2, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Р:I

    .line 10
    .line 11
    const/4 p3, 0x1

    .line 12
    add-int/2addr p2, p3

    .line 13
    iput p2, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Р:I

    .line 14
    .line 15
    invoke-virtual {p0, p5}, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->о(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-boolean p2, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 19
    .line 20
    if-nez p2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0, p1, p3}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->р(Lׅ/d51;Z)Z

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->P(Lׅ/d51;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    monitor-exit p0

    .line 32
    return-void

    .line 33
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    throw p1
.end method

.method public final К()V
    .locals 6

    .line 1
    invoke-super {p0}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->К()V

    .line 2
    .line 3
    .line 4
    const-string v0, "preset_name"

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iget-object v2, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->H:Lׅ/c20;

    .line 8
    .line 9
    invoke-virtual {v2, v0, v1}, Lׅ/l20;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "preset_id"

    .line 14
    .line 15
    const-wide/16 v3, 0x0

    .line 16
    .line 17
    invoke-virtual {v2, v1, v3, v4}, Lׅ/l20;->getLong(Ljava/lang/String;J)J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-nez v5, :cond_0

    .line 26
    .line 27
    cmp-long v5, v1, v3

    .line 28
    .line 29
    if-eqz v5, :cond_0

    .line 30
    .line 31
    new-instance v3, Lׅ/yi1;

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-direct {v3, v1, v2, v0, v4}, Lׅ/yi1;-><init>(JLjava/lang/String;Z)V

    .line 35
    .line 36
    .line 37
    iput-object v3, p0, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->р:Lׅ/yi1;

    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public final Н(Lׅ/d20;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Н(Lׅ/d20;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->р:Lׅ/yi1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const-string v1, "preset_name"

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/yi1;->В:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1, v1, v0}, Lׅ/d20;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->р:Lׅ/yi1;

    .line 16
    .line 17
    iget-wide v0, v0, Lׅ/yi1;->B:J

    .line 18
    .line 19
    const-string v2, "preset_id"

    .line 20
    .line 21
    invoke-virtual {p1, v2, v0, v1}, Lׅ/d20;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final О(Lׅ/d51;JZ)V
    .locals 9

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-eqz v2, :cond_4

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/jg0;->B:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    instance-of v2, v0, Landroid/app/Application;

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_0
    const-string v2, "RestLibrary"

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lׅ/bf1;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    invoke-virtual {v0}, Lׅ/bf1;->getReverbPresets()Lׅ/vh1;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    const-string v0, "_data"

    .line 40
    .line 41
    const-string v3, "name"

    .line 42
    .line 43
    filled-new-array {v0, v3}, [Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-static {p2, p3}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    filled-new-array {v0}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    const/4 v6, 0x0

    .line 56
    const-string v4, "_id=?"

    .line 57
    .line 58
    invoke-virtual/range {v1 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_4

    .line 63
    .line 64
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    const/4 v1, 0x0

    .line 71
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    const/4 v1, 0x1

    .line 76
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    if-eqz v1, :cond_1

    .line 81
    .line 82
    :goto_0
    move-object v2, p0

    .line 83
    move-object v3, p1

    .line 84
    move-wide v5, p2

    .line 85
    move v8, p4

    .line 86
    move-object v4, v1

    .line 87
    goto :goto_1

    .line 88
    :cond_1
    const-string v1, ""

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :goto_1
    invoke-virtual/range {v2 .. v8}, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->O(Lׅ/d51;Ljava/lang/String;JLjava/lang/String;Z)V

    .line 92
    .line 93
    .line 94
    :cond_2
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_3
    new-instance p1, Ljava/lang/AssertionError;

    .line 99
    .line 100
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 101
    .line 102
    .line 103
    throw p1

    .line 104
    :cond_4
    return-void
.end method

.method public final Р(Lׅ/d51;IF)Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/maxmpz/audioplayer/plugin/reverb/ReverbPluginService;->р:Lׅ/yi1;

    .line 3
    .line 4
    invoke-super {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Р(Lׅ/d51;IF)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public final о(Ljava/lang/String;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->x:[F

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    const-string v1, ";"

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    array-length v2, v1

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    :goto_0
    if-ge v4, v2, :cond_2

    .line 22
    .line 23
    aget-object v5, v1, v4

    .line 24
    .line 25
    const-string v6, "="

    .line 26
    .line 27
    const/4 v7, 0x2

    .line 28
    invoke-virtual {v5, v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    array-length v6, v5

    .line 33
    if-ne v6, v7, :cond_1

    .line 34
    .line 35
    const/4 v6, 0x1

    .line 36
    :try_start_0
    aget-object v7, v5, v3

    .line 37
    .line 38
    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v7

    .line 42
    const/16 v8, 0xa

    .line 43
    .line 44
    invoke-static {v7, v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 45
    .line 46
    .line 47
    move-result v7

    .line 48
    if-lt v7, v6, :cond_1

    .line 49
    .line 50
    array-length v8, v0

    .line 51
    if-gt v7, v8, :cond_1

    .line 52
    .line 53
    aget-object v8, v5, v6

    .line 54
    .line 55
    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    invoke-static {v8}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    add-int/lit8 v7, v7, -0x1

    .line 64
    .line 65
    aput v8, v0, v7
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :catch_0
    new-instance v7, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    const-string v8, "failed to parse preset value="

    .line 71
    .line 72
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    aget-object v5, v5, v6

    .line 76
    .line 77
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v5, " preset="

    .line 81
    .line 82
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    const-string v6, "ReverbPluginService"

    .line 93
    .line 94
    invoke-static {v6, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    :cond_1
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_2
    :goto_2
    return-void
.end method
