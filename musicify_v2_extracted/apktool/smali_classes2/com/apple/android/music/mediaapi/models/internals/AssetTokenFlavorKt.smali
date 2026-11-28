.class public final Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavorKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavorKt$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u000e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0001\u00a8\u0006\u0008"
    }
    d2 = {
        "flavorToString",
        "",
        "flavor",
        "Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;",
        "flavorToNameString",
        "stringToFlavor",
        "nameStringToFlavor",
        "name",
        "SV_MediaApi_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final flavorToNameString(Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavorKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    aget p0, v0, p0

    .line 13
    .line 14
    packed-switch p0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    new-instance p0, Lai/n;

    .line 18
    .line 19
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :pswitch_0
    const-string p0, "UNKNOWN"

    .line 24
    .line 25
    return-object p0

    .line 26
    :pswitch_1
    const-string p0, "HLS"

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_2
    const-string p0, "LWHQ"

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_3
    const-string p0, "SLW"

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_4
    const-string p0, "LW"

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_5
    const-string p0, "HQ"

    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_6
    const-string p0, "HD1080P_VIDEO"

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_7
    const-string p0, "SD_VIDEO_WITH_PLUS_AUDIO"

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_8
    const-string p0, "SD_VIDEO"

    .line 48
    .line 49
    return-object p0

    .line 50
    :pswitch_9
    const-string p0, "HD720P_VIDEO"

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_a
    const-string p0, "SD480P_VIDEO"

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_b
    const-string p0, "PROVISIONAL_UPLOAD_VIDEO"

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final flavorToString(Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavorKt$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    aget p0, v0, p0

    .line 13
    .line 14
    packed-switch p0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    new-instance p0, Lai/n;

    .line 18
    .line 19
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :pswitch_0
    const-string p0, "unknown"

    .line 24
    .line 25
    return-object p0

    .line 26
    :pswitch_1
    const-string p0, "enhancedHls"

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_2
    const-string p0, "lightweightPlus"

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_3
    const-string p0, "superLightweight"

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_4
    const-string p0, "lightweight"

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_5
    const-string p0, "plus"

    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_6
    const-string p0, "1080pHdVideo"

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_7
    const-string p0, "sdVideoWithPlusAudio"

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_8
    const-string p0, "sdVideo"

    .line 48
    .line 49
    return-object p0

    .line 50
    :pswitch_9
    const-string p0, "720pHdVideo"

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_a
    const-string p0, "sd480pVideo"

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_b
    const-string p0, "provisionalUploadVideo"

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final nameStringToFlavor(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;
    .locals 1

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sparse-switch v0, :sswitch_data_0

    .line 11
    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :sswitch_0
    const-string v0, "PROVISIONAL_UPLOAD_VIDEO"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_0

    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :cond_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->PROVISIONAL_UPLOAD_VIDEO:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 26
    .line 27
    return-object p0

    .line 28
    :sswitch_1
    const-string v0, "SD_VIDEO"

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-nez p0, :cond_1

    .line 35
    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :cond_1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->SD_VIDEO:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 39
    .line 40
    return-object p0

    .line 41
    :sswitch_2
    const-string v0, "SD_VIDEO_WITH_PLUS_AUDIO"

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-nez p0, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->SD_VIDEO_WITH_PLUS_AUDIO:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 51
    .line 52
    return-object p0

    .line 53
    :sswitch_3
    const-string v0, "LWHQ"

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-nez p0, :cond_3

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->LWHQ:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 63
    .line 64
    return-object p0

    .line 65
    :sswitch_4
    const-string v0, "SLW"

    .line 66
    .line 67
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-nez p0, :cond_4

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->SLW:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 75
    .line 76
    return-object p0

    .line 77
    :sswitch_5
    const-string v0, "HLS"

    .line 78
    .line 79
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-nez p0, :cond_5

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_5
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->HLS:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 87
    .line 88
    return-object p0

    .line 89
    :sswitch_6
    const-string v0, "LW"

    .line 90
    .line 91
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    if-nez p0, :cond_6

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_6
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->LW:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 99
    .line 100
    return-object p0

    .line 101
    :sswitch_7
    const-string v0, "HQ"

    .line 102
    .line 103
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    if-nez p0, :cond_7

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_7
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->HQ:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 111
    .line 112
    return-object p0

    .line 113
    :sswitch_8
    const-string v0, "HD720P_VIDEO"

    .line 114
    .line 115
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-nez p0, :cond_8

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_8
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->HD720P_VIDEO:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 123
    .line 124
    return-object p0

    .line 125
    :sswitch_9
    const-string v0, "SD480P_VIDEO"

    .line 126
    .line 127
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    if-nez p0, :cond_9

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_9
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->SD480P_VIDEO:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 135
    .line 136
    return-object p0

    .line 137
    :sswitch_a
    const-string v0, "HD1080P_VIDEO"

    .line 138
    .line 139
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result p0

    .line 143
    if-nez p0, :cond_a

    .line 144
    .line 145
    :goto_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->UNKNOWN:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 146
    .line 147
    return-object p0

    .line 148
    :cond_a
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->HD1080P_VIDEO:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 149
    .line 150
    return-object p0

    .line 151
    :sswitch_data_0
    .sparse-switch
        -0x7a4d1c07 -> :sswitch_a
        -0x3d9f36ef -> :sswitch_9
        -0x2eff98ad -> :sswitch_8
        0x909 -> :sswitch_7
        0x98b -> :sswitch_6
        0x117cf -> :sswitch_5
        0x1411e -> :sswitch_4
        0x23dbd4 -> :sswitch_3
        0x191faa98 -> :sswitch_2
        0x6223c8ed -> :sswitch_1
        0x7cbcb2dc -> :sswitch_0
    .end sparse-switch
.end method

.method public static final stringToFlavor(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;
    .locals 1

    .line 1
    const-string v0, "flavor"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    sparse-switch v0, :sswitch_data_0

    .line 11
    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :sswitch_0
    const-string v0, "sdVideo"

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_0

    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :cond_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->SD_VIDEO:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 26
    .line 27
    return-object p0

    .line 28
    :sswitch_1
    const-string v0, "provisionalUploadVideo"

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-nez p0, :cond_1

    .line 35
    .line 36
    goto/16 :goto_0

    .line 37
    .line 38
    :cond_1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->PROVISIONAL_UPLOAD_VIDEO:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 39
    .line 40
    return-object p0

    .line 41
    :sswitch_2
    const-string v0, "sdVideoWithPlusAudio"

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-nez p0, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->SD_VIDEO_WITH_PLUS_AUDIO:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 51
    .line 52
    return-object p0

    .line 53
    :sswitch_3
    const-string v0, "plus"

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-nez p0, :cond_3

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->HQ:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 63
    .line 64
    return-object p0

    .line 65
    :sswitch_4
    const-string v0, "sd480pVideo"

    .line 66
    .line 67
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-nez p0, :cond_4

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_4
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->SD480P_VIDEO:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 75
    .line 76
    return-object p0

    .line 77
    :sswitch_5
    const-string v0, "superLightweight"

    .line 78
    .line 79
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-nez p0, :cond_5

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_5
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->SLW:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 87
    .line 88
    return-object p0

    .line 89
    :sswitch_6
    const-string v0, "lightweightPlus"

    .line 90
    .line 91
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    if-nez p0, :cond_6

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_6
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->LWHQ:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 99
    .line 100
    return-object p0

    .line 101
    :sswitch_7
    const-string v0, "enhancedHls"

    .line 102
    .line 103
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    if-nez p0, :cond_7

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_7
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->HLS:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 111
    .line 112
    return-object p0

    .line 113
    :sswitch_8
    const-string v0, "lightweight"

    .line 114
    .line 115
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-nez p0, :cond_8

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_8
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->LW:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 123
    .line 124
    return-object p0

    .line 125
    :sswitch_9
    const-string v0, "1080pHdVideo"

    .line 126
    .line 127
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    if-nez p0, :cond_9

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_9
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->HD1080P_VIDEO:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 135
    .line 136
    return-object p0

    .line 137
    :sswitch_a
    const-string v0, "720pHdVideo"

    .line 138
    .line 139
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result p0

    .line 143
    if-nez p0, :cond_a

    .line 144
    .line 145
    :goto_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->UNKNOWN:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 146
    .line 147
    return-object p0

    .line 148
    :cond_a
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;->HD720P_VIDEO:Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;

    .line 149
    .line 150
    return-object p0

    .line 151
    :sswitch_data_0
    .sparse-switch
        -0x7cdaa1fc -> :sswitch_a
        -0x5c62375a -> :sswitch_9
        -0x593e30f2 -> :sswitch_8
        -0x487cb367 -> :sswitch_7
        -0x3bd26638 -> :sswitch_6
        -0x3830e36d -> :sswitch_5
        -0x2a34201a -> :sswitch_4
        0x348d9a -> :sswitch_3
        0xc232fac -> :sswitch_2
        0x57b3bb1a -> :sswitch_1
        0x72fe60aa -> :sswitch_0
    .end sparse-switch
.end method
