.class public final Lq8/H7;
.super Lq8/I8;
.source "MusicApp"


# static fields
.field public static final synthetic c:I


# direct methods
.method public static K(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 4

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/RadioStation;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/RadioStation$StreamingRadioSubType;->EPISODE:Lcom/apple/android/music/mediaapi/models/RadioStation$StreamingRadioSubType;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v2, p0

    .line 13
    check-cast v2, Lcom/apple/android/music/model/RadioStation;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/model/RadioStation;->getStreamingRadioSubType()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v0, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/apple/android/music/model/RadioStation;->getRadioStationTypeId()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    sget-object v2, Lcom/apple/android/music/model/RadioStation$StationType;->Streaming:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 30
    .line 31
    iget v2, v2, Lcom/apple/android/music/model/RadioStation$StationType;->typeId:I

    .line 32
    .line 33
    if-ne v0, v2, :cond_0

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v0, v1

    .line 38
    :goto_0
    invoke-static {p0}, Lq8/W2;->B(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    if-eqz p0, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-nez p0, :cond_1

    .line 51
    .line 52
    return v1

    .line 53
    :cond_1
    const/16 p0, 0x8

    .line 54
    .line 55
    return p0
.end method

.method public static L(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 4

    .line 1
    invoke-static {p0}, Lq8/H7;->O(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    instance-of v1, p0, Lcom/apple/android/music/model/RadioStation;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    sget-object v1, Lcom/apple/android/music/mediaapi/models/RadioStation$StreamingRadioSubType;->EPISODE:Lcom/apple/android/music/mediaapi/models/RadioStation$StreamingRadioSubType;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast p0, Lcom/apple/android/music/model/RadioStation;

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->getStreamingRadioSubType()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->getRadioStationTypeId()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    sget-object v1, Lcom/apple/android/music/model/RadioStation$StationType;->Streaming:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 37
    .line 38
    iget v1, v1, Lcom/apple/android/music/model/RadioStation$StationType;->typeId:I

    .line 39
    .line 40
    if-ne p0, v1, :cond_0

    .line 41
    .line 42
    const/4 p0, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move p0, v2

    .line 45
    :goto_0
    if-nez v0, :cond_2

    .line 46
    .line 47
    if-eqz p0, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    return v2

    .line 51
    :cond_2
    :goto_1
    const/16 p0, 0x8

    .line 52
    .line 53
    return p0
.end method

.method public static M(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;
    .locals 6

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/model/RadioShow;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/model/RadioShow;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioShow;->getStartTime()Ljava/util/Date;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/model/RadioShow;->getEndTime()Ljava/util/Date;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 16
    .line 17
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/16 v1, 0x4000

    .line 26
    .line 27
    filled-new-array {v1}, [I

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {p0, p1, v0, v1}, Lcom/apple/android/music/utils/L0;->d(Ljava/util/Date;Ljava/util/Date;Z[I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/model/RadioStation;

    .line 37
    .line 38
    if-eqz v0, :cond_5

    .line 39
    .line 40
    move-object v0, p1

    .line 41
    check-cast v0, Lcom/apple/android/music/model/RadioStation;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/apple/android/music/model/RadioStation;->getAirTime()Lcom/apple/android/music/model/AirTime;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const/4 v2, 0x0

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/apple/android/music/model/RadioStation;->getAirTime()Lcom/apple/android/music/model/AirTime;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    sget v3, Lcom/apple/android/music/utils/J;->b:I

    .line 55
    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    :try_start_0
    invoke-virtual {v1}, Lcom/apple/android/music/model/AirTime;->getStart()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    move-object v3, v2

    .line 64
    :goto_0
    invoke-static {v3}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-static {v3}, Ljava/util/Date;->from(Ljava/time/Instant;)Ljava/util/Date;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :catch_0
    if-eqz v1, :cond_2

    .line 77
    .line 78
    invoke-virtual {v1}, Lcom/apple/android/music/model/AirTime;->getStart()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    :cond_2
    move-object v3, v2

    .line 82
    :goto_1
    invoke-virtual {v0}, Lcom/apple/android/music/model/RadioStation;->getDescription()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v0}, Lcom/apple/android/music/model/RadioStation;->getEpisodeNumber()I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    const/4 v5, -0x1

    .line 91
    if-eq v4, v5, :cond_3

    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/apple/android/music/model/RadioStation;->getEpisodeNumber()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    const v0, 0x7f1404ab

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v0, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :cond_3
    if-eqz v3, :cond_4

    .line 118
    .line 119
    sget-object p1, Lcom/apple/android/music/utils/J$a;->MONTH_DAY_YEAR:Lcom/apple/android/music/utils/J$a;

    .line 120
    .line 121
    invoke-static {p0, v3, p1, v2}, Lcom/apple/android/music/utils/J;->s(Landroid/content/Context;Ljava/util/Date;Lcom/apple/android/music/utils/J$a;Ljava/time/ZoneId;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    invoke-virtual {p0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    return-object p0

    .line 130
    :cond_4
    if-eqz v1, :cond_5

    .line 131
    .line 132
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 133
    .line 134
    .line 135
    move-result p0

    .line 136
    if-nez p0, :cond_5

    .line 137
    .line 138
    sget-object p0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 139
    .line 140
    const/4 p0, 0x0

    .line 141
    invoke-static {v1, p0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    invoke-virtual {p0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    return-object p0

    .line 154
    :cond_5
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    return-object p0
.end method

.method public static N(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 4

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/model/RadioStation;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/RadioStation$StreamingRadioSubType;->EPISODE:Lcom/apple/android/music/mediaapi/models/RadioStation$StreamingRadioSubType;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    move-object v2, p1

    .line 13
    check-cast v2, Lcom/apple/android/music/model/RadioStation;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/model/RadioStation;->getStreamingRadioSubType()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-virtual {v0, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/apple/android/music/model/RadioStation;->getRadioStationTypeId()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    sget-object v2, Lcom/apple/android/music/model/RadioStation$StationType;->Streaming:Lcom/apple/android/music/model/RadioStation$StationType;

    .line 30
    .line 31
    iget v2, v2, Lcom/apple/android/music/model/RadioStation$StationType;->typeId:I

    .line 32
    .line 33
    if-ne v0, v2, :cond_0

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v0, v1

    .line 38
    :goto_0
    invoke-static {p0, p1}, Lq8/H7;->M(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    if-eqz p0, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-nez p0, :cond_1

    .line 51
    .line 52
    return v1

    .line 53
    :cond_1
    const/16 p0, 0x8

    .line 54
    .line 55
    return p0
.end method

.method public static O(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/RadioShow;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public static P(Lcom/apple/android/music/model/CollectionItemView;Z)F
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    const/4 v1, 0x4

    .line 16
    const v2, 0x7f0701cd

    .line 17
    .line 18
    .line 19
    if-eq p0, v1, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x6

    .line 22
    if-eq p0, p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    return p0

    .line 29
    :cond_0
    const p0, 0x7f0701c9

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    return p0

    .line 37
    :cond_1
    if-eqz p1, :cond_2

    .line 38
    .line 39
    const p0, 0x7f0701ce

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    return p0

    .line 47
    :cond_2
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    return p0
.end method
