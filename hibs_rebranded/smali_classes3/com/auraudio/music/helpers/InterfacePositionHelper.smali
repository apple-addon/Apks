.class public Lcom/auraudio/music/helpers/InterfacePositionHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final LEVEL_ONE_HIBYLINK_SETTINGS:Ljava/lang/String; = "HiByLink_Settings"

.field public static final LEVEL_ONE_LIST_FAV:Ljava/lang/String; = "List_Fav"

.field public static final LEVEL_ONE_LIST_RECENTLY:Ljava/lang/String; = "List_Recently"

.field public static final LEVEL_ONE_LIST_RECENTLY_FILE:Ljava/lang/String; = "List_AddFile"

.field public static final LEVEL_ONE_LIST_SONGLIST:Ljava/lang/String; = "List_SongList"

.field public static final LEVEL_ONE_LOCAL_ALBUM:Ljava/lang/String; = "Local_Album"

.field public static final LEVEL_ONE_LOCAL_ALBUMARTIST:Ljava/lang/String; = "Local_AlbumArtist"

.field public static final LEVEL_ONE_LOCAL_ALL:Ljava/lang/String; = "Local_All"

.field public static final LEVEL_ONE_LOCAL_ARTIST:Ljava/lang/String; = "Local_Artist"

.field public static final LEVEL_ONE_LOCAL_FILE:Ljava/lang/String; = "Local_File"

.field public static final LEVEL_ONE_LOCAL_STYLE:Ljava/lang/String; = "Local_Style"

.field public static final LEVEL_ONE_ONLINE_STORE:Ljava/lang/String; = "Online_Store"

.field public static final LEVEL_ONE_SEARCH_ALBUM:Ljava/lang/String; = "Search_Album"

.field public static final LEVEL_ONE_SEARCH_ALL:Ljava/lang/String; = "Search_All"

.field public static final LEVEL_ONE_SEARCH_ARTIST:Ljava/lang/String; = "Search_Artist"

.field public static final LEVEL_ONE_SEARCH_STYLE:Ljava/lang/String; = "Search_Style"

.field public static final LEVEL_ONE_WAIT_PLAYSONG_LIST:Ljava/lang/String; = "Wait_Play_Song_List"

.field public static final LEVEL_SECOND_STATE_ALBUM:Ljava/lang/String; = "State_Album"

.field public static final LEVEL_SECOND_STATE_AUDIO:Ljava/lang/String; = "State_Audio"

.field public static final Separate:Ljava/lang/String; = "~!@#$%"

.field static mInstance:Lcom/auraudio/music/helpers/InterfacePositionHelper;


# instance fields
.field private lastNameList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private lastTag:I

.field private mCurrentPosition:Ljava/lang/String;

.field private mLastPosition:Ljava/lang/String;

.field private nameList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private tag:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mCurrentPosition:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mLastPosition:Ljava/lang/String;

    .line 9
    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 16
    .line 17
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->lastNameList:Ljava/util/List;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/helpers/InterfacePositionHelper;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPathForMenuString(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkValid(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, -0x1

    .line 11
    sparse-switch v0, :sswitch_data_0

    .line 12
    .line 13
    .line 14
    goto/16 :goto_0

    .line 15
    .line 16
    :sswitch_0
    const-string v0, "Local_Artist"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    goto/16 :goto_0

    .line 25
    .line 26
    :cond_0
    const/16 v3, 0xa

    .line 27
    .line 28
    goto/16 :goto_0

    .line 29
    .line 30
    :sswitch_1
    const-string v0, "List_Recently"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p1, :cond_1

    .line 37
    .line 38
    goto/16 :goto_0

    .line 39
    .line 40
    :cond_1
    const/16 v3, 0x9

    .line 41
    .line 42
    goto/16 :goto_0

    .line 43
    .line 44
    :sswitch_2
    const-string v0, "Online_Store"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_2

    .line 51
    .line 52
    goto/16 :goto_0

    .line 53
    .line 54
    :cond_2
    const/16 v3, 0x8

    .line 55
    .line 56
    goto/16 :goto_0

    .line 57
    .line 58
    :sswitch_3
    const-string v0, "List_Fav"

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_3

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    const/4 v3, 0x7

    .line 68
    goto :goto_0

    .line 69
    :sswitch_4
    const-string v0, "Local_All"

    .line 70
    .line 71
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-nez p1, :cond_4

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_4
    const/4 v3, 0x6

    .line 79
    goto :goto_0

    .line 80
    :sswitch_5
    const-string v0, "List_AddFile"

    .line 81
    .line 82
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    if-nez p1, :cond_5

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_5
    const/4 v3, 0x5

    .line 90
    goto :goto_0

    .line 91
    :sswitch_6
    const-string v0, "List_SongList"

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-nez p1, :cond_6

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_6
    const/4 v3, 0x4

    .line 101
    goto :goto_0

    .line 102
    :sswitch_7
    const-string v0, "Local_Style"

    .line 103
    .line 104
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-nez p1, :cond_7

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_7
    const/4 v3, 0x3

    .line 112
    goto :goto_0

    .line 113
    :sswitch_8
    const-string v0, "Local_Album"

    .line 114
    .line 115
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-nez p1, :cond_8

    .line 120
    .line 121
    goto :goto_0

    .line 122
    :cond_8
    const/4 v3, 0x2

    .line 123
    goto :goto_0

    .line 124
    :sswitch_9
    const-string v0, "Local_File"

    .line 125
    .line 126
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-nez p1, :cond_9

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_9
    const/4 v3, 0x1

    .line 134
    goto :goto_0

    .line 135
    :sswitch_a
    const-string v0, "HiByLink_Settings"

    .line 136
    .line 137
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-nez p1, :cond_a

    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_a
    const/4 v3, 0x0

    .line 145
    :goto_0
    packed-switch v3, :pswitch_data_0

    .line 146
    .line 147
    .line 148
    const/4 v1, 0x0

    .line 149
    :pswitch_0
    return v1

    .line 150
    nop

    .line 151
    :sswitch_data_0
    .sparse-switch
        -0x7483b390 -> :sswitch_a
        -0x3b8df5f0 -> :sswitch_9
        -0x367603a5 -> :sswitch_8
        -0x35746463 -> :sswitch_7
        -0x107a922c -> :sswitch_6
        -0xe2990e4 -> :sswitch_5
        0x2fa0828d -> :sswitch_4
        0x5413d7fa -> :sswitch_3
        0x619f2bf5 -> :sswitch_2
        0x63d40fa9 -> :sswitch_1
        0x68121edb -> :sswitch_0
    .end sparse-switch

    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mInstance:Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mInstance:Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mInstance:Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 13
    .line 14
    return-object v0
.end method

.method private saveLastPosition()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mCurrentPosition:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mLastPosition:Ljava/lang/String;

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->lastTag:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->lastNameList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->lastNameList:Ljava/util/List;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private setPathForMenuString(Ljava/lang/String;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->saveLastPosition()V

    .line 2
    .line 3
    .line 4
    :try_start_0
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x2

    .line 10
    const/4 v3, 0x4

    .line 11
    const/4 v4, 0x5

    .line 12
    const/4 v5, 0x3

    .line 13
    const/4 v6, 0x1

    .line 14
    sparse-switch v0, :sswitch_data_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :sswitch_0
    const-string v0, "Folder"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    goto :goto_1

    .line 28
    :catch_0
    move-exception p1

    .line 29
    goto/16 :goto_2

    .line 30
    .line 31
    :sswitch_1
    const-string v0, "Artist"

    .line 32
    .line 33
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    const/4 p1, 0x3

    .line 40
    goto :goto_1

    .line 41
    :sswitch_2
    const-string v0, "Playlist"

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_0

    .line 48
    .line 49
    const/16 p1, 0x8

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :sswitch_3
    const-string v0, "RecentAddFile"

    .line 53
    .line 54
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_0

    .line 59
    .line 60
    const/4 p1, 0x7

    .line 61
    goto :goto_1

    .line 62
    :sswitch_4
    const-string v0, "FavoriteList"

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_0

    .line 69
    .line 70
    const/4 p1, 0x5

    .line 71
    goto :goto_1

    .line 72
    :sswitch_5
    const-string v0, "Genre"

    .line 73
    .line 74
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_0

    .line 79
    .line 80
    const/4 p1, 0x4

    .line 81
    goto :goto_1

    .line 82
    :sswitch_6
    const-string v0, "Album"

    .line 83
    .line 84
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_0

    .line 89
    .line 90
    const/4 p1, 0x2

    .line 91
    goto :goto_1

    .line 92
    :sswitch_7
    const-string v0, "All"

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_0

    .line 99
    .line 100
    const/4 p1, 0x0

    .line 101
    goto :goto_1

    .line 102
    :sswitch_8
    const-string v0, "RecentlyList"

    .line 103
    .line 104
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    if-eqz p1, :cond_0

    .line 109
    .line 110
    const/4 p1, 0x6

    .line 111
    goto :goto_1

    .line 112
    :cond_0
    :goto_0
    const/4 p1, -0x1

    .line 113
    :goto_1
    packed-switch p1, :pswitch_data_0

    .line 114
    .line 115
    .line 116
    goto :goto_3

    .line 117
    :pswitch_0
    iput v5, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 118
    .line 119
    const-string p1, "List_SongList"

    .line 120
    .line 121
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setOneLevelPosition(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :pswitch_1
    const/16 p1, 0x18

    .line 126
    .line 127
    iput p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 128
    .line 129
    const-string p1, "List_AddFile"

    .line 130
    .line 131
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setOneLevelPosition(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    goto :goto_3

    .line 135
    :pswitch_2
    const/16 p1, 0x11

    .line 136
    .line 137
    iput p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 138
    .line 139
    const-string p1, "List_Recently"

    .line 140
    .line 141
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setOneLevelPosition(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    goto :goto_3

    .line 145
    :pswitch_3
    const/16 p1, 0xf

    .line 146
    .line 147
    iput p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 148
    .line 149
    const-string p1, "List_Fav"

    .line 150
    .line 151
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setOneLevelPosition(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    goto :goto_3

    .line 155
    :pswitch_4
    iput v2, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 156
    .line 157
    const-string p1, "Local_Style"

    .line 158
    .line 159
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setOneLevelPosition(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    goto :goto_3

    .line 163
    :pswitch_5
    iput v1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 164
    .line 165
    const-string p1, "Local_Artist"

    .line 166
    .line 167
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setOneLevelPosition(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    goto :goto_3

    .line 171
    :pswitch_6
    iput v6, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 172
    .line 173
    const-string p1, "Local_Album"

    .line 174
    .line 175
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setOneLevelPosition(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    goto :goto_3

    .line 179
    :pswitch_7
    iput v4, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 180
    .line 181
    const-string p1, "Local_File"

    .line 182
    .line 183
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setOneLevelPosition(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    goto :goto_3

    .line 187
    :pswitch_8
    iput v3, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 188
    .line 189
    const-string p1, "Local_All"

    .line 190
    .line 191
    invoke-virtual {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setOneLevelPosition(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 192
    .line 193
    .line 194
    goto :goto_3

    .line 195
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 196
    .line 197
    .line 198
    :goto_3
    return-void

    .line 199
    :sswitch_data_0
    .sparse-switch
        -0x794b31fa -> :sswitch_8
        0x10181 -> :sswitch_7
        0x3c68e4f -> :sswitch_6
        0x4181963 -> :sswitch_5
        0x291b147a -> :sswitch_4
        0x4aa55ec2 -> :sswitch_3
        0x73e0e5f2 -> :sswitch_2
        0x7567cb67 -> :sswitch_1
        0x7dc2088e -> :sswitch_0
    .end sparse-switch

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    :pswitch_data_0
    .packed-switch 0x0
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

.method private setPosition(Ljava/lang/String;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mCurrentPosition:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->OnPauseAll()V

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p1, v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->OnResume(ILjava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public checkIsCurrentPosition(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mCurrentPosition:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public restoreLastPosition()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mLastPosition:Ljava/lang/String;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mCurrentPosition:Ljava/lang/String;

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->lastTag:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->lastNameList:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mCurrentPosition:Ljava/lang/String;

    .line 22
    .line 23
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public resumeCurrentPosition()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mCurrentPosition:Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setAlbumArtistAlbumThirdLevelPosition(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->saveLastPosition()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x15

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "Local_AlbumArtist~!@#$%"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "~!@#$%"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, "State_Album"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public setAlbumSecondLevelPosition(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->saveLastPosition()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "Local_Album~!@#$%"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public setArtistAlbumThirdLevelPosition(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->saveLastPosition()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x15

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "Local_Artist~!@#$%"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "~!@#$%"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, "State_Album"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public setArtistSecondLevelPosition(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->saveLastPosition()V

    .line 2
    .line 3
    .line 4
    const-string v0, "~!@#$%"

    .line 5
    .line 6
    const-string v1, "Local_Artist~!@#$%"

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    iput p2, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 12
    .line 13
    new-instance p2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, "State_Audio"

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/16 p2, 0x15

    .line 38
    .line 39
    iput p2, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 40
    .line 41
    new-instance p2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, "State_Album"

    .line 56
    .line 57
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 65
    .line 66
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    invoke-direct {p0, p2}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public setFilePosition(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->saveLastPosition()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    iput v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, "Local_File~!@#$%"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public setHibyLinkFragmentPosition()V
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 3
    .line 4
    const-string v0, "HiByLink_Settings"

    .line 5
    .line 6
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setListFragmentPosition(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/helpers/InterfacePositionHelper$2;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper$2;-><init>(Lcom/auraudio/music/helpers/InterfacePositionHelper;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MenuListTool;->getListMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setLocalFragmentPosition(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/helpers/InterfacePositionHelper$1;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper$1;-><init>(Lcom/auraudio/music/helpers/InterfacePositionHelper;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MenuListTool;->getLocalAudioMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setOneLevelPosition(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->checkValid(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->mCurrentPosition:Ljava/lang/String;

    .line 13
    .line 14
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/Exception;

    .line 19
    .line 20
    const-string v0, "Please ensure the path "

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public setSearchPosition(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->saveLastPosition()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xd

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    const-string v0, "Search_All"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 22
    .line 23
    const-string v0, "4"

    .line 24
    .line 25
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    new-instance p1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v0, "Search_All~!@#$%"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const-string v0, "Search_Ablum"

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 55
    .line 56
    const-string v0, "1"

    .line 57
    .line 58
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    new-instance p1, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v0, "Search_Album~!@#$%"

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    const-string v0, "Search_Artist"

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_2

    .line 86
    .line 87
    iget-object p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 88
    .line 89
    const-string v0, "0"

    .line 90
    .line 91
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    new-instance p1, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 97
    .line 98
    .line 99
    const-string v0, "Search_Artist~!@#$%"

    .line 100
    .line 101
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    goto :goto_0

    .line 112
    :cond_2
    const-string v0, "Search_Style"

    .line 113
    .line 114
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-eqz p1, :cond_3

    .line 119
    .line 120
    iget-object p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 121
    .line 122
    const-string v0, "2"

    .line 123
    .line 124
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    new-instance p1, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 130
    .line 131
    .line 132
    const-string v0, "Search_Style~!@#$%"

    .line 133
    .line 134
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    goto :goto_0

    .line 145
    :cond_3
    const-string p1, ""

    .line 146
    .line 147
    :goto_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    return-void
.end method

.method public setSonglistSecondLevelPosition(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->saveLastPosition()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    iput v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "List_SongList~!@#$%"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 27
    .line 28
    .line 29
    iget-object v1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public setStyleAlbumThirdLevelPosition(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->saveLastPosition()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x16

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "Local_Style~!@#$%"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v1, "~!@#$%"

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, "State_Album"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    invoke-direct {p0, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public setStyleSecondLevelPosition(Ljava/lang/String;Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->saveLastPosition()V

    .line 2
    .line 3
    .line 4
    const-string v0, "~!@#$%"

    .line 5
    .line 6
    const-string v1, "Local_Style~!@#$%"

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    const/4 p2, 0x2

    .line 11
    iput p2, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 12
    .line 13
    new-instance p2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, "State_Audio"

    .line 28
    .line 29
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/16 p2, 0x16

    .line 38
    .line 39
    iput p2, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 40
    .line 41
    new-instance p2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, "State_Album"

    .line 56
    .line 57
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 65
    .line 66
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 70
    .line 71
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    invoke-direct {p0, p2}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public setWaitPlaySongListPosition(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->saveLastPosition()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x17

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->tag:I

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/helpers/InterfacePositionHelper;->nameList:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    const-string p1, "Wait_Play_Song_List"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setPosition(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
