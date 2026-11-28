.class public Lcom/auraudio/music/soundeffect/PeqDataManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/soundeffect/PeqDataManager$InstanceHolder;,
        Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;,
        Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;,
        Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;,
        Lcom/auraudio/music/soundeffect/PeqDataManager$PeqInfo;
    }
.end annotation


# static fields
.field private static final PEQ_DATA_ON_LOCAL_KEY:Ljava/lang/String; = "PEQ_DATA_ON_LOCAL_KEY"

.field private static final TEMP_PEQ_DATA_KEY:Ljava/lang/String; = "__temp__"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/soundeffect/PeqDataManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/soundeffect/PeqDataManager;-><init>()V

    return-void
.end method

.method private getCurrentSelectedPeqDataItemPosition(Ljava/util/List;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;",
            ">;)I"
        }
    .end annotation

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;

    .line 26
    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    iget-boolean v1, v1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;->ischecked:Z

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    :cond_2
    :goto_0
    return v0
.end method

.method public static getInstance()Lcom/auraudio/music/soundeffect/PeqDataManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/soundeffect/PeqDataManager$InstanceHolder;->access$100()Lcom/auraudio/music/soundeffect/PeqDataManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public deletePeqDatas()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "PEQ_DATA_ON_LOCAL_KEY"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->delete(Ljava/lang/String;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public getCurrentSelectedPeqData(Ljava/util/List;)Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;",
            ">;)",
            "Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/soundeffect/PeqDataManager;->getCurrentSelectedPeqDataItemPosition(Ljava/util/List;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/soundeffect/PeqDataManager;->getInstance()Lcom/auraudio/music/soundeffect/PeqDataManager;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PeqDataManager;->initNonePeqData()Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/soundeffect/PeqDataManager;->getCurrentSelectedPeqDataItem(Ljava/util/List;)Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object p1, p1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;->name:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lcom/auraudio/music/soundeffect/PeqDataManager;->readPeqData(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v0, Lcom/google/gson/Gson;

    .line 27
    .line 28
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 29
    .line 30
    .line 31
    const-class v1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;

    .line 32
    .line 33
    invoke-virtual {v0, p1, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;

    .line 38
    .line 39
    :goto_0
    return-object p1
.end method

.method public getCurrentSelectedPeqDataItem(Ljava/util/List;)Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;",
            ">;)",
            "Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_3

    .line 3
    .line 4
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_2

    .line 20
    .line 21
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;

    .line 26
    .line 27
    iget-boolean v3, v2, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;->ischecked:Z

    .line 28
    .line 29
    if-eqz v3, :cond_1

    .line 30
    .line 31
    move-object v0, v2

    .line 32
    :cond_2
    if-nez v0, :cond_3

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    move-object v0, p1

    .line 40
    check-cast v0, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;

    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    iput-boolean p1, v0, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;->ischecked:Z

    .line 44
    .line 45
    :cond_3
    :goto_0
    return-object v0
.end method

.method public getPeqData(Ljava/lang/String;)Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/soundeffect/PeqDataManager;->readPeqData(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "###peqDataJson:"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v0, Lcom/google/gson/Gson;

    .line 26
    .line 27
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 28
    .line 29
    .line 30
    const-class v1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;

    .line 31
    .line 32
    invoke-virtual {v0, p1, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    move-exception p1

    .line 40
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    :goto_0
    return-object p1
.end method

.method public initNonePeqData()Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;
    .locals 11

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    const-string v1, "__temp__"

    .line 4
    .line 5
    invoke-virtual {p0, v1}, Lcom/auraudio/music/soundeffect/PeqDataManager;->readPeqData(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    new-instance v2, Lcom/google/gson/Gson;

    .line 16
    .line 17
    invoke-direct {v2}, Lcom/google/gson/Gson;-><init>()V

    .line 18
    .line 19
    .line 20
    const-class v3, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;

    .line 21
    .line 22
    invoke-virtual {v2, v1, v3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v1, 0x0

    .line 30
    :goto_0
    if-nez v1, :cond_1

    .line 31
    .line 32
    new-instance v1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;

    .line 33
    .line 34
    invoke-direct {v1}, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const v3, 0x7f1303fe

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    iput-object v2, v1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;->name:Ljava/lang/String;

    .line 49
    .line 50
    const-wide/16 v2, 0x0

    .line 51
    .line 52
    iput-wide v2, v1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;->pre_amp:D

    .line 53
    .line 54
    new-instance v4, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v4, v1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;->bands:Ljava/util/List;

    .line 60
    .line 61
    new-array v4, v0, [I

    .line 62
    .line 63
    fill-array-data v4, :array_0

    .line 64
    .line 65
    .line 66
    const/4 v5, 0x0

    .line 67
    const/4 v6, 0x0

    .line 68
    :goto_1
    if-ge v6, v0, :cond_1

    .line 69
    .line 70
    aget v7, v4, v6

    .line 71
    .line 72
    new-instance v8, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;

    .line 73
    .line 74
    invoke-direct {v8}, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;-><init>()V

    .line 75
    .line 76
    .line 77
    iput v5, v8, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;->filter:I

    .line 78
    .line 79
    int-to-double v9, v7

    .line 80
    iput-wide v9, v8, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;->freq:D

    .line 81
    .line 82
    iput v5, v8, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;->on:I

    .line 83
    .line 84
    iput-wide v2, v8, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;->gain:D

    .line 85
    .line 86
    const-wide v9, 0x3fc999999999999aL    # 0.2

    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    iput-wide v9, v8, Lcom/auraudio/music/soundeffect/PeqDataManager$BandItem;->q:D

    .line 92
    .line 93
    iget-object v7, v1, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqData;->bands:Ljava/util/List;

    .line 94
    .line 95
    invoke-interface {v7, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    add-int/lit8 v6, v6, 0x1

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_1
    return-object v1

    .line 102
    nop

    .line 103
    :array_0
    .array-data 4
        0x1f
        0x3e
        0x7d
        0xfa
        0x1f4
        0x3e8
        0x7d0
        0xfa0
        0x1f40
        0x3e80
    .end array-data
.end method

.method public loadPeqDataListFromLocal()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;",
            ">;"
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const-string v3, ""

    .line 15
    .line 16
    const-string v4, "PEQ_DATA_ON_LOCAL_KEY"

    .line 17
    .line 18
    invoke-virtual {v1, v4, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :try_start_0
    new-instance v2, Lcom/auraudio/music/soundeffect/PeqDataManager$1;

    .line 23
    .line 24
    invoke-direct {v2, p0}, Lcom/auraudio/music/soundeffect/PeqDataManager$1;-><init>(Lcom/auraudio/music/soundeffect/PeqDataManager;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    new-instance v3, Lcom/google/gson/Gson;

    .line 32
    .line 33
    invoke-direct {v3}, Lcom/google/gson/Gson;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3, v1, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    return-object v2

    .line 43
    :catch_0
    move-exception v2

    .line 44
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    :try_start_1
    new-instance v2, Lorg/json/JSONArray;

    .line 48
    .line 49
    invoke-direct {v2, v1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    new-instance v1, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    const/4 v4, 0x0

    .line 66
    :goto_0
    if-ge v4, v3, :cond_0

    .line 67
    .line 68
    invoke-virtual {v2, v4}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    check-cast v5, Lorg/json/JSONObject;

    .line 73
    .line 74
    new-instance v6, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;

    .line 75
    .line 76
    invoke-direct {v6}, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v7, "a"

    .line 80
    .line 81
    invoke-virtual {v5, v7}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    iput-object v7, v6, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;->name:Ljava/lang/String;

    .line 86
    .line 87
    const-string v7, "b"

    .line 88
    .line 89
    invoke-virtual {v5, v7}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    iput-boolean v5, v6, Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;->ischecked:Z

    .line 94
    .line 95
    invoke-interface {v1, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 96
    .line 97
    .line 98
    add-int/lit8 v4, v4, 0x1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :catch_1
    move-exception v1

    .line 102
    goto :goto_1

    .line 103
    :cond_0
    return-object v1

    .line 104
    :goto_1
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 105
    .line 106
    .line 107
    return-object v0
.end method

.method public readPeqData(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, ""

    .line 10
    .line 11
    invoke-virtual {v0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    :cond_0
    return-object p1
.end method

.method public savePeqData(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, p1, p2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public savePeqDatasToLocal(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/PeqDataManager$PeqDataItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "PEQ_DATA_ON_LOCAL_KEY"

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
