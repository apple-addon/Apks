.class public Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;
.super Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;
.source "SourceFile"


# instance fields
.field public final ADJUST_NUM_LETTER:I

.field public final ADJUST_NUM_NUMBER:I

.field public final ADJUST_NUM_SYMBOL:I

.field public final ADJUST_NUM_WORDS:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->ADJUST_NUM_LETTER:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->ADJUST_NUM_WORDS:I

    .line 8
    .line 9
    const/16 v0, 0x3c

    .line 10
    .line 11
    iput v0, p0, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->ADJUST_NUM_NUMBER:I

    .line 12
    .line 13
    const/16 v0, 0x14

    .line 14
    .line 15
    iput v0, p0, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->ADJUST_NUM_SYMBOL:I

    .line 16
    .line 17
    return-void
.end method

.method public static synthetic a(I)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->lambda$containsChinese$0(I)Z

    move-result p0

    return p0
.end method

.method private compareUnicodeStringArray([Ljava/lang/String;[Ljava/lang/String;)I
    .locals 8

    .line 1
    array-length v0, p1

    .line 2
    array-length v1, p2

    .line 3
    if-ge v0, v1, :cond_0

    .line 4
    .line 5
    array-length v0, p1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    array-length v0, p2

    .line 8
    :goto_0
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_1
    const/4 v3, -0x1

    .line 11
    const/4 v4, 0x1

    .line 12
    if-ge v2, v0, :cond_6

    .line 13
    .line 14
    aget-object v5, p1, v2

    .line 15
    .line 16
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    if-eqz v5, :cond_1

    .line 21
    .line 22
    aget-object v5, p2, v2

    .line 23
    .line 24
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_1

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    aget-object v5, p1, v2

    .line 32
    .line 33
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-nez v5, :cond_5

    .line 38
    .line 39
    aget-object v5, p2, v2

    .line 40
    .line 41
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-eqz v5, :cond_2

    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_2
    aget-object v5, p1, v2

    .line 49
    .line 50
    const/16 v6, 0x10

    .line 51
    .line 52
    invoke-static {v5, v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    aget-object v7, p2, v2

    .line 57
    .line 58
    invoke-static {v7, v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-ne v5, v6, :cond_3

    .line 63
    .line 64
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    if-le v5, v6, :cond_4

    .line 68
    .line 69
    :goto_3
    const/4 v1, 0x1

    .line 70
    goto :goto_5

    .line 71
    :cond_4
    const/4 v1, -0x1

    .line 72
    goto :goto_5

    .line 73
    :cond_5
    :goto_4
    aget-object v0, p1, v2

    .line 74
    .line 75
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_4

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_6
    :goto_5
    if-nez v1, :cond_8

    .line 83
    .line 84
    array-length v0, p1

    .line 85
    array-length v2, p2

    .line 86
    if-eq v0, v2, :cond_8

    .line 87
    .line 88
    array-length p1, p1

    .line 89
    array-length p2, p2

    .line 90
    if-ge p1, p2, :cond_7

    .line 91
    .line 92
    const/4 v3, 0x1

    .line 93
    :cond_7
    move v1, v3

    .line 94
    :cond_8
    return v1
.end method

.method private containsChinese(Ljava/lang/String;)Z
    .locals 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/sort/a;->a(Ljava/lang/String;)Ljava/util/stream/IntStream;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/sort/c;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/sort/c;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/sort/b;->a(Ljava/util/stream/IntStream;Ljava/util/function/IntPredicate;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->toCharArray()[C

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    array-length v0, p1

    .line 26
    const/4 v1, 0x0

    .line 27
    const/4 v2, 0x0

    .line 28
    :goto_0
    if-ge v2, v0, :cond_2

    .line 29
    .line 30
    aget-char v3, p1, v2

    .line 31
    .line 32
    sget-object v4, Ljava/lang/Character$UnicodeBlock;->CJK_UNIFIED_IDEOGRAPHS:Ljava/lang/Character$UnicodeBlock;

    .line 33
    .line 34
    invoke-static {v3}, Ljava/lang/Character$UnicodeBlock;->of(C)Ljava/lang/Character$UnicodeBlock;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v4, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    return v1
.end method

.method private getAllCharKey(Ljava/lang/String;)J
    .locals 4

    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_5

    .line 7
    .line 8
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_5

    .line 13
    .line 14
    const-string v2, "sDefaultsArtistsName"

    .line 15
    .line 16
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_5

    .line 21
    .line 22
    const-string v2, "sDefaultsAlbumsName"

    .line 23
    .line 24
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_5

    .line 29
    .line 30
    const-string v2, "sDefaultsStylesName"

    .line 31
    .line 32
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    return-wide v0

    .line 50
    :cond_1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getUnicode(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-nez p1, :cond_2

    .line 55
    .line 56
    return-wide v0

    .line 57
    :cond_2
    const-string v0, "\\\\u"

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    new-instance v0, Ljava/lang/StringBuffer;

    .line 64
    .line 65
    const-string v1, ""

    .line 66
    .line 67
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    const/4 v1, 0x0

    .line 71
    :goto_0
    array-length v2, p1

    .line 72
    if-ge v1, v2, :cond_4

    .line 73
    .line 74
    aget-object v2, p1, v1

    .line 75
    .line 76
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-eqz v3, :cond_3

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    const/16 v3, 0x10

    .line 84
    .line 85
    invoke-static {v2, v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    int-to-char v3, v2

    .line 90
    invoke-direct {p0, v2, v3}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getKeyForChar(IC)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    invoke-static {v2}, Lcom/hiby/music/sdk/util/PinyinUtil;->addStartZero(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 99
    .line 100
    .line 101
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-static {p1}, Lcom/hiby/music/sdk/util/PinyinUtil;->addEndZero(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 113
    .line 114
    .line 115
    move-result-wide v0

    .line 116
    :cond_5
    :goto_2
    return-wide v0
.end method

.method private getAllCharKeyForUnlimitedLength(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    const-string v0, "sort_max"

    .line 2
    .line 3
    if-eqz p1, :cond_5

    .line 4
    .line 5
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_5

    .line 10
    .line 11
    const-string v1, "sDefaultsArtistsName"

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_5

    .line 18
    .line 19
    const-string v1, "sDefaultsAlbumsName"

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_5

    .line 26
    .line 27
    const-string v1, "sDefaultsStylesName"

    .line 28
    .line 29
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    goto :goto_3

    .line 36
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    return-object v0

    .line 47
    :cond_1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getUnicode(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-nez p1, :cond_2

    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_2
    const-string v0, "\\\\u"

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    new-instance v0, Ljava/lang/StringBuffer;

    .line 61
    .line 62
    const-string v1, ""

    .line 63
    .line 64
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    const/4 v2, 0x0

    .line 69
    :goto_0
    array-length v3, p1

    .line 70
    if-ge v2, v3, :cond_4

    .line 71
    .line 72
    aget-object v3, p1, v2

    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    if-eqz v4, :cond_3

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    const/16 v4, 0x10

    .line 82
    .line 83
    :try_start_0
    invoke-static {v3, v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 84
    .line 85
    .line 86
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    goto :goto_1

    .line 88
    :catchall_0
    move-exception v3

    .line 89
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    :goto_1
    int-to-char v4, v3

    .line 94
    invoke-direct {p0, v3, v4}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getKeyForChar(IC)I

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    invoke-static {v3}, Lcom/hiby/music/sdk/util/PinyinUtil;->addStartZero(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 103
    .line 104
    .line 105
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    return-object p1

    .line 113
    :cond_5
    :goto_3
    return-object v0
.end method

.method private getFirstCharKey(Ljava/lang/String;)I
    .locals 3

    .line 1
    const/16 v0, 0x32

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    return v0

    .line 23
    :cond_1
    const/4 v1, 0x0

    .line 24
    const/4 v2, 0x1

    .line 25
    :try_start_0
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getKeyForChar(Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception p1

    .line 35
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_0
    return v0
.end method

.method private getKeyForChar(IC)I
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/util/PinyinUtil;->isNum(I)Z

    move-result v0

    if-eqz v0, :cond_0

    add-int/lit8 p1, p1, 0xc

    goto :goto_1

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/util/PinyinUtil;->isLetter(I)I

    move-result v0

    if-eqz v0, :cond_3

    const/16 p2, 0x41

    if-lt p1, p2, :cond_1

    const/16 p2, 0x5a

    if-gt p1, p2, :cond_1

    add-int/lit8 p1, p1, 0x20

    :cond_1
    const/16 p2, 0x61

    if-lt p1, p2, :cond_2

    const/16 p2, 0x7a

    if-gt p1, p2, :cond_2

    :goto_0
    add-int/lit8 p1, p1, -0x57

    goto :goto_1

    :cond_2
    const/16 p1, 0x32

    goto :goto_1

    .line 5
    :cond_3
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->checkIsSymbol(C)Z

    move-result p1

    if-eqz p1, :cond_4

    const/16 p1, 0x46

    goto :goto_1

    .line 6
    :cond_4
    sget-object p1, Ljava/lang/Character$UnicodeBlock;->CJK_UNIFIED_IDEOGRAPHS:Ljava/lang/Character$UnicodeBlock;

    invoke-static {p2}, Ljava/lang/Character$UnicodeBlock;->of(C)Ljava/lang/Character$UnicodeBlock;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

    invoke-static {p2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/hiby/music/sdk/util/PinyinUtil;->getPinyinRealFirstchar(Ljava/lang/String;)I

    move-result p1

    int-to-char p1, p1

    .line 8
    invoke-static {p1}, Ljava/lang/Character;->toLowerCase(C)C

    move-result p1

    goto :goto_0

    :cond_5
    const/16 p1, 0x33

    :goto_1
    return p1
.end method

.method private getKeyForChar(Ljava/lang/String;)I
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->string2ShortUnicode(Ljava/lang/String;)I

    move-result p1

    int-to-char v0, p1

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getKeyForChar(IC)I

    move-result p1

    return p1
.end method

.method private static synthetic lambda$containsChinese$0(I)Z
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Character$UnicodeBlock;->CJK_UNIFIED_IDEOGRAPHS:Ljava/lang/Character$UnicodeBlock;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Character$UnicodeBlock;->of(I)Ljava/lang/Character$UnicodeBlock;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {v0, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private string2ShortUnicode(Ljava/lang/String;)I
    .locals 2

    .line 1
    const/16 v0, 0x32

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getUnicode(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const-string v1, "\\\\u"

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v1, 0x1

    .line 20
    aget-object p1, p1, v1

    .line 21
    .line 22
    const/16 v1, 0x10

    .line 23
    .line 24
    invoke-static {p1, v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 25
    .line 26
    .line 27
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception p1

    .line 30
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    :goto_0
    return v0
.end method


# virtual methods
.method public StringToAscII3(Ljava/lang/String;)J
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getAllCharKey(Ljava/lang/String;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public compare(Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    iget-object p2, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    return p1
.end method

.method public compare(Ljava/lang/String;Ljava/lang/String;)I
    .locals 9

    .line 2
    const-string v0, ""

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    move-object p2, v0

    .line 3
    :goto_1
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v7, 0x0

    if-eqz v0, :cond_2

    return v7

    .line 4
    :cond_2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v8, 0x4

    if-le v0, v8, :cond_3

    const/4 v5, 0x0

    const/4 v6, 0x4

    const/4 v2, 0x1

    const/4 v3, 0x0

    const-string v4, "the "

    move-object v1, p1

    invoke-virtual/range {v1 .. v6}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 5
    :try_start_0
    invoke-virtual {p1, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    .line 6
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 7
    :cond_3
    :goto_2
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-le v0, v8, :cond_4

    const/4 v5, 0x0

    const/4 v6, 0x4

    const/4 v2, 0x1

    const/4 v3, 0x0

    const-string v4, "the "

    move-object v1, p2

    invoke-virtual/range {v1 .. v6}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 8
    :try_start_1
    invoke-virtual {p2, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    move-exception v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 10
    :cond_4
    :goto_3
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    .line 11
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p2

    .line 12
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getFirstCharKey(Ljava/lang/String;)I

    move-result v0

    .line 13
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getFirstCharKey(Ljava/lang/String;)I

    move-result v1

    const/16 v2, 0x33

    if-eq v0, v2, :cond_6

    if-ne v1, v2, :cond_5

    goto :goto_4

    .line 14
    :cond_5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/sdk/util/PinyinUtil;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    goto :goto_8

    .line 15
    :cond_6
    :goto_4
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->containsChinese(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_c

    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->containsChinese(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_7

    .line 16
    :cond_7
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getUnicode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 17
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getUnicode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p1, :cond_9

    if-nez p2, :cond_8

    goto :goto_5

    .line 18
    :cond_8
    const-string v0, "\\\\u"

    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    .line 19
    invoke-virtual {p2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p2

    .line 20
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->compareUnicodeStringArray([Ljava/lang/String;[Ljava/lang/String;)I

    move-result p1

    goto :goto_8

    :cond_9
    :goto_5
    if-nez p1, :cond_a

    if-nez p2, :cond_a

    return v7

    :cond_a
    if-eqz p1, :cond_b

    const/4 p1, 0x1

    goto :goto_6

    :cond_b
    const/4 p1, -0x1

    :goto_6
    return p1

    .line 21
    :cond_c
    :goto_7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->mPinyinUtil:Lcom/hiby/music/sdk/util/PinyinUtil;

    invoke-virtual {v0, p1, p2}, Lcom/hiby/music/sdk/util/PinyinUtil;->compare(Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    :goto_8
    return p1
.end method

.method public getKeyForSort(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getFirstCharKey(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getPositionForSectionInNormal(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I
    .locals 6

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/16 p1, 0x33

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    add-int/lit8 p1, p1, 0xa

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    return v1

    .line 18
    :cond_1
    const/16 v2, -0x3e8

    .line 19
    .line 20
    const/16 v3, -0x3e8

    .line 21
    .line 22
    :goto_1
    if-eq v3, p1, :cond_4

    .line 23
    .line 24
    add-int/lit8 v4, v0, -0x1

    .line 25
    .line 26
    if-eq v1, v4, :cond_4

    .line 27
    .line 28
    if-eq v3, v2, :cond_3

    .line 29
    .line 30
    if-le v3, p1, :cond_2

    .line 31
    .line 32
    add-int/2addr v0, v1

    .line 33
    div-int/lit8 v0, v0, 0x2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    add-int/2addr v1, v0

    .line 37
    div-int/lit8 v1, v1, 0x2

    .line 38
    .line 39
    :cond_3
    :goto_2
    add-int v3, v1, v0

    .line 40
    .line 41
    div-int/lit8 v3, v3, 0x2

    .line 42
    .line 43
    invoke-virtual {p0, p2, v3}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getMediaInfoName(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-direct {p0, v3}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getFirstCharKey(Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    goto :goto_1

    .line 52
    :cond_4
    add-int/2addr v1, v0

    .line 53
    div-int/lit8 v1, v1, 0x2

    .line 54
    .line 55
    const/4 p1, -0x1

    .line 56
    if-nez v1, :cond_5

    .line 57
    .line 58
    goto :goto_5

    .line 59
    :cond_5
    add-int/lit8 v0, v1, -0x1

    .line 60
    .line 61
    invoke-virtual {p0, p2, v0}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getMediaInfoName(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getFirstCharKey(Ljava/lang/String;)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    :goto_3
    if-ne v3, v0, :cond_8

    .line 70
    .line 71
    if-eqz v1, :cond_8

    .line 72
    .line 73
    add-int/lit8 v0, v1, -0x1

    .line 74
    .line 75
    const-string v2, "!@#$%null"

    .line 76
    .line 77
    if-nez v0, :cond_6

    .line 78
    .line 79
    move-object v1, v2

    .line 80
    goto :goto_4

    .line 81
    :cond_6
    add-int/lit8 v1, v1, -0x2

    .line 82
    .line 83
    invoke-virtual {p0, p2, v1}, Lcom/auraudio/music/smartplayer/sort/DefaultSortPolicy;->getMediaInfoName(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    :goto_4
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_7

    .line 92
    .line 93
    move v1, v0

    .line 94
    :goto_5
    const/4 v0, -0x1

    .line 95
    goto :goto_3

    .line 96
    :cond_7
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getFirstCharKey(Ljava/lang/String;)I

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    move v5, v1

    .line 101
    move v1, v0

    .line 102
    move v0, v5

    .line 103
    goto :goto_3

    .line 104
    :cond_8
    return v1
.end method

.method public getPositionForSectionInSpecialSort(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getPositionForSectionInNormal(ILcom/auraudio/music/smartplayer/medialist/MediaList;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public stringToAscII3ForUnlimitedLength(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/sort/InternationalSortPolicy;->getAllCharKeyForUnlimitedLength(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
