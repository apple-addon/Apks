.class public Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;,
        Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;
    }
.end annotation


# static fields
.field private static mInstance:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;


# instance fields
.field private final TAG:Ljava/lang/String;

.field curSortProgress:I

.field isSorting:Z

.field private logger:Lorg/apache/log4j/Logger;

.field private mSortStateListener:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

.field mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

.field maxSortProgress:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 5
    .line 6
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->logger:Lorg/apache/log4j/Logger;

    .line 11
    .line 12
    const-string v0, "SortPolicyManager"

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->TAG:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->isSorting:Z

    .line 18
    .line 19
    iput v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->maxSortProgress:I

    .line 20
    .line 21
    iput v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->curSortProgress:I

    .line 22
    .line 23
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->notifySortStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)Lorg/apache/log4j/Logger;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Ljava/util/Map;ILcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->addAudioToMap(Ljava/util/Map;ILcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)Landroid/content/Context;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->sortAudiosByLetter(Ljava/util/Map;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->notifySortCompleted()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static addAudioToMap(Ljava/util/Map;ILcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;>;I",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/util/List;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p0, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private getAPPLanguage()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getAPPLanguageSave()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getAPPLanguageCurrent()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->saveAPPLanguageValue(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-object v0
.end method

.method private getAPPLanguageCurrent()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v0, v0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "tag-n debug 4-21 getAPPLanguage : "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const-string v2, "SortPolicyManager"

    .line 37
    .line 38
    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    return-object v0
.end method

.method private getAPPLanguageSave()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, ""

    .line 10
    .line 11
    const-string v3, "sp_key_sort_policy_language"

    .line 12
    .line 13
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method private getContext()Landroid/content/Context;
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mInstance:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mInstance:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mInstance:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 13
    .line 14
    return-object v0
.end method

.method public static getSortPolicySettingSave(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "sp_key_sort_policy_setting"

    .line 6
    .line 7
    const-string v2, "sort_setting_first_letter"

    .line 8
    .line 9
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private notifySortCompleted()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortStateListener:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;->onSortCompleted()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private notifySortStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortStateListener:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;->onSortStart()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private notifySortState(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortStateListener:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;->onSorting(II)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method private saveAPPLanguageValue(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p1, ""

    .line 8
    .line 9
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "sp_key_sort_policy_language"

    .line 14
    .line 15
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private sortAudiosByLetter(Ljava/util/Map;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_6

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_5

    .line 10
    .line 11
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$1;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$1;-><init>(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_6

    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Ljava/util/List;

    .line 45
    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    :try_start_0
    invoke-static {v2, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :catch_0
    move-exception v4

    .line 60
    invoke-static {v4}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    :goto_1
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    const/4 v5, 0x1

    .line 68
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    if-eqz v6, :cond_5

    .line 73
    .line 74
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    check-cast v6, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 79
    .line 80
    iget-object v7, v6, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 81
    .line 82
    if-eqz v7, :cond_4

    .line 83
    .line 84
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-eqz v7, :cond_3

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    add-int/lit8 v8, v5, 0x1

    .line 96
    .line 97
    invoke-interface {v7, v3, v5}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getSortValue(II)J

    .line 98
    .line 99
    .line 100
    move-result-wide v9

    .line 101
    iput-wide v9, v6, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 102
    .line 103
    move v5, v8

    .line 104
    goto :goto_4

    .line 105
    :cond_4
    :goto_3
    const-wide v7, 0x7fffffffffffffffL

    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    iput-wide v7, v6, Lcom/auraudio/music/smartplayer/meta/AudioItem;->asciiname:J

    .line 111
    .line 112
    :goto_4
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->save()Ljava/lang/Long;

    .line 113
    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_5
    iget v3, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->curSortProgress:I

    .line 117
    .line 118
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    add-int/2addr v3, v2

    .line 123
    iput v3, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->curSortProgress:I

    .line 124
    .line 125
    iget v2, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->maxSortProgress:I

    .line 126
    .line 127
    invoke-direct {p0, v2, v3}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->notifySortState(II)V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_6
    :goto_5
    return-void
.end method


# virtual methods
.method public clearSortPolicy()V
    .locals 2

    .line 1
    const-string v0, "SortPolicyManager"

    .line 2
    .line 3
    const-string v1, "tag-n debug 4-21 Clear sort policy start ..."

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 10
    .line 11
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->saveAPPLanguageValue(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->updateAll()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicySettingSave(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 10
    .line 11
    if-nez v1, :cond_9

    .line 12
    .line 13
    const-string v1, "sort_setting_first_letter"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getAPPLanguage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "zh"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;

    .line 34
    .line 35
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 39
    .line 40
    goto/16 :goto_0

    .line 41
    .line 42
    :cond_0
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;

    .line 43
    .line 44
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 48
    .line 49
    goto/16 :goto_0

    .line 50
    .line 51
    :cond_1
    const-string v1, "sort_setting_last_modify_DESC"

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/ModifyTimeDESCSortPolicy;

    .line 60
    .line 61
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/sort/ModifyTimeDESCSortPolicy;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    const-string v1, "sort_setting_last_modify_ASC"

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_3

    .line 74
    .line 75
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/ModifyTimeASCSortPolicy;

    .line 76
    .line 77
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/sort/ModifyTimeASCSortPolicy;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_3
    const-string v1, "sort_setting_file_size_DESC"

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    if-eqz v1, :cond_4

    .line 90
    .line 91
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/FileSizeSortDESCPolicy;

    .line 92
    .line 93
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/sort/FileSizeSortDESCPolicy;-><init>()V

    .line 94
    .line 95
    .line 96
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_4
    const-string v1, "sort_setting_file_size_ASC"

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_5

    .line 106
    .line 107
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/FileSizeSortASCPolicy;

    .line 108
    .line 109
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/sort/FileSizeSortASCPolicy;-><init>()V

    .line 110
    .line 111
    .line 112
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_5
    const-string v1, "sort_setting_audio_length_DESC"

    .line 116
    .line 117
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_6

    .line 122
    .line 123
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/AudioLengthSortDESCPolicy;

    .line 124
    .line 125
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/sort/AudioLengthSortDESCPolicy;-><init>()V

    .line 126
    .line 127
    .line 128
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_6
    const-string v1, "sort_setting_audio_length_ASC"

    .line 132
    .line 133
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    if-eqz v1, :cond_7

    .line 138
    .line 139
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/AudioLengthSortASCPolicy;

    .line 140
    .line 141
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/sort/AudioLengthSortASCPolicy;-><init>()V

    .line 142
    .line 143
    .line 144
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_7
    const-string v1, "sort_setting_audio_format"

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-eqz v0, :cond_8

    .line 154
    .line 155
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/AudioFormatSortPolicy;

    .line 156
    .line 157
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/sort/AudioFormatSortPolicy;-><init>()V

    .line 158
    .line 159
    .line 160
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 161
    .line 162
    :cond_8
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->logger:Lorg/apache/log4j/Logger;

    .line 163
    .line 164
    new-instance v1, Ljava/lang/StringBuilder;

    .line 165
    .line 166
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 167
    .line 168
    .line 169
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 170
    .line 171
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    const-string v2, " init completed."

    .line 179
    .line 180
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    :cond_9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortUtil:Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 191
    .line 192
    return-object v0
.end method

.method public setSortStateListener(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->mSortStateListener:Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortStateListener;

    .line 2
    .line 3
    return-void
.end method

.method public startSortAllAudioItem()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager$SortAllAudioItemThread;-><init>(Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
