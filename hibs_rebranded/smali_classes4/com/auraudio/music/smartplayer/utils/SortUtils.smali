.class public Lcom/auraudio/music/smartplayer/utils/SortUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/utils/SortUtils$MergeSort;
    }
.end annotation


# static fields
.field private static mSort:Lcom/auraudio/music/smartplayer/utils/SortUtils;


# instance fields
.field private pinyinComparator:Lcom/auraudio/music/smartplayer/utils/PinyinComparator;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/SortUtils;->pinyinComparator:Lcom/auraudio/music/smartplayer/utils/PinyinComparator;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/PinyinComparator;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/utils/PinyinComparator;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/SortUtils;->pinyinComparator:Lcom/auraudio/music/smartplayer/utils/PinyinComparator;

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method private SmbFileToModels(Ljava/util/List;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;",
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
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_1

    .line 16
    .line 17
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;->getName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    new-instance v3, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;

    .line 28
    .line 29
    invoke-direct {v3}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setName(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 40
    .line 41
    invoke-virtual {v3, v2}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setSmbFile(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    add-int/lit8 v1, v1, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return-object v0
.end method

.method private fileToModels(Ljava/util/List;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 2
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_5

    .line 3
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/io/File;

    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v3

    .line 4
    new-instance v4, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;

    invoke-direct {v4}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;-><init>()V

    .line 5
    const-string v5, "#"

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_2

    :cond_1
    move-object v3, v5

    .line 6
    :cond_2
    invoke-virtual {v4, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setName(Ljava/lang/String;)V

    .line 7
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/io/File;

    invoke-virtual {v4, v6}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setFilsitems(Ljava/io/File;)V

    .line 8
    invoke-static {}, Lcom/hiby/music/sdk/util/PinyinUtil;->getInstance()Lcom/hiby/music/sdk/util/PinyinUtil;

    move-result-object v6

    const/4 v7, 0x1

    invoke-virtual {v3, v1, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v3}, Lcom/hiby/music/sdk/util/PinyinUtil;->hanziToFirstPinyin(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_3

    .line 9
    invoke-virtual {v3, v1, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    goto :goto_1

    :cond_3
    move-object v3, v5

    .line 10
    :goto_1
    invoke-virtual {v3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v6

    const-string v7, "[A-Z]"

    invoke-virtual {v6, v7}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_4

    .line 11
    invoke-virtual {v4, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setSortLetters(Ljava/lang/String;)V

    goto :goto_2

    .line 12
    :cond_4
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setSortLetters(Ljava/lang/String;)V

    .line 13
    :goto_2
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_5
    return-object v0
.end method

.method private fileToModels(Ljava/util/List;Ljava/util/List;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "TT;>;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p1, :cond_6

    if-nez p2, :cond_0

    goto :goto_3

    .line 14
    :cond_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    if-eq v1, v2, :cond_1

    return-object v0

    .line 15
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 16
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_6

    .line 17
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 18
    new-instance v4, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;

    invoke-direct {v4}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;-><init>()V

    .line 19
    const-string v5, "#"

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_3

    :cond_2
    move-object v3, v5

    .line 20
    :cond_3
    invoke-virtual {v4, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setName(Ljava/lang/String;)V

    .line 21
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v4, v6}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setObj(Ljava/lang/Object;)V

    .line 22
    invoke-static {}, Lcom/hiby/music/sdk/util/PinyinUtil;->getInstance()Lcom/hiby/music/sdk/util/PinyinUtil;

    move-result-object v6

    const/4 v7, 0x1

    invoke-virtual {v3, v1, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v3}, Lcom/hiby/music/sdk/util/PinyinUtil;->hanziToFirstPinyin(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_4

    .line 23
    invoke-virtual {v3, v1, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    goto :goto_1

    :cond_4
    move-object v3, v5

    .line 24
    :goto_1
    invoke-virtual {v3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v6

    const-string v7, "[A-Z]"

    invoke-virtual {v6, v7}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_5

    .line 25
    invoke-virtual {v4, v3}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setSortLetters(Ljava/lang/String;)V

    goto :goto_2

    .line 26
    :cond_5
    invoke-virtual {v4, v5}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setSortLetters(Ljava/lang/String;)V

    .line 27
    :goto_2
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_6
    :goto_3
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/SortUtils;->mSort:Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/utils/SortUtils;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/SortUtils;->mSort:Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/SortUtils;->mSort:Lcom/auraudio/music/smartplayer/utils/SortUtils;

    .line 13
    .line 14
    return-object v0
.end method

.method private stringsToModels(Ljava/util/List;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;",
            ">;"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v2, v3, :cond_5

    .line 17
    .line 18
    new-instance v3, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;

    .line 19
    .line 20
    invoke-direct {v3}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Ljava/lang/String;

    .line 28
    .line 29
    const-string v5, "#"

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-eqz v6, :cond_2

    .line 38
    .line 39
    :cond_1
    move-object v4, v5

    .line 40
    :cond_2
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setName(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lcom/hiby/music/sdk/util/PinyinUtil;->getInstance()Lcom/hiby/music/sdk/util/PinyinUtil;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    const/4 v7, 0x1

    .line 48
    invoke-virtual {v4, v1, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v6, v4}, Lcom/hiby/music/sdk/util/PinyinUtil;->hanziToFirstPinyin(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    if-eqz v4, :cond_3

    .line 57
    .line 58
    invoke-virtual {v4, v1, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    move-object v4, v5

    .line 64
    :goto_1
    invoke-virtual {v4}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    const-string v7, "[A-Z]"

    .line 69
    .line 70
    invoke-virtual {v6, v7}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-eqz v6, :cond_4

    .line 75
    .line 76
    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setSortLetters(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_4
    invoke-virtual {v3, v5}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->setSortLetters(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :goto_2
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    add-int/lit8 v2, v2, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_5
    return-object v0
.end method


# virtual methods
.method public getFileUrissort(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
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
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->fileToModels(Ljava/util/List;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/SortUtils;->pinyinComparator:Lcom/auraudio/music/smartplayer/utils/PinyinComparator;

    .line 11
    .line 12
    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-ge v1, v2, :cond_0

    .line 21
    .line 22
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->getFilsitems()Ljava/io/File;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-object v0
.end method

.method public getFilesort(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->fileToModels(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/SortUtils;->pinyinComparator:Lcom/auraudio/music/smartplayer/utils/PinyinComparator;

    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    const/4 v1, 0x0

    .line 4
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_0

    .line 5
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;

    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->getFilsitems()Ljava/io/File;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public getFilesort(Ljava/util/List;Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "TT;>;)",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->fileToModels(Ljava/util/List;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    .line 8
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/utils/SortUtils;->pinyinComparator:Lcom/auraudio/music/smartplayer/utils/PinyinComparator;

    invoke-static {p1, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    const/4 p2, 0x0

    .line 9
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    if-ge p2, v1, :cond_0

    .line 10
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->getObj()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public getStringsort(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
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
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->stringsToModels(Ljava/util/List;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/SortUtils;->pinyinComparator:Lcom/auraudio/music/smartplayer/utils/PinyinComparator;

    .line 11
    .line 12
    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-ge v1, v2, :cond_0

    .line 21
    .line 22
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    return-object v0
.end method

.method public sortSmbFile(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->SmbFileToModels(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/SortUtils;->pinyinComparator:Lcom/auraudio/music/smartplayer/utils/PinyinComparator;

    .line 6
    .line 7
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-ge v1, v2, :cond_0

    .line 19
    .line 20
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;

    .line 25
    .line 26
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/userlogin/model/SortModel;->getSmbFile()Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbFileInfo;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-object p1
.end method
