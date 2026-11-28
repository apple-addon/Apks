.class public Lcom/auraudio/music/smartplayer/utils/RecorderL;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;
    }
.end annotation


# static fields
.field public static final BROADCAST_ACTION_GET_SAMPLERATE:Ljava/lang/String; = "com.auraudio.music.intent.action.UPDATE_SAMPLE_RATE"

.field public static final BROADCAST_EXTRA_KEY_ACTION_GET_SAMPLERATE:Ljava/lang/String; = "samplerate"

.field public static final CloudAudio_Prefix:Ljava/lang/String; = "[common]"

.field public static final DAC_OUT_SEND_MUTEDATA_CONFIG:Ljava/lang/String; = "dac_out_send_mutedata_config"

.field public static final DLNA_ADDITIONALINFO_ORG_PN:Ljava/lang/String; = "DLNA.ORG_PN"

.field public static final FIND_PLAY_MUSIC_MODE:Ljava/lang/String; = "find_play_music_mode"

.field public static final HIBY_EXTENSION:Ljava/lang/String; = "HIBY_EXTENSION"

.field public static final ImageLoader_Prefix:Ljava/lang/String; = "audio-meta-file://"

.field public static final JUMP_MODE:I = 0x2

.field public static final Menu_Album:Ljava/lang/String; = "Album"

.field public static final Menu_AlbumArtist:Ljava/lang/String; = "AlbumArtist"

.field public static final Menu_AlbumArtist_NoSong:Ljava/lang/String; = "AlbumArtist_NoSong"

.field public static final Menu_Album_NoSong:Ljava/lang/String; = "Alblum_NoSong"

.field public static final Menu_All:Ljava/lang/String; = "All"

.field public static final Menu_All_NoSong:Ljava/lang/String; = "ALl_NoSong"

.field public static final Menu_AppleMusic:Ljava/lang/String; = "AppleMusic"

.field public static final Menu_Artist:Ljava/lang/String; = "Artist"

.field public static final Menu_Artist_NoSong:Ljava/lang/String; = "Artist_NoSong"

.field public static final Menu_Baidu:Ljava/lang/String; = "Baidu"

.field public static final Menu_DLNA:Ljava/lang/String; = "DLNA"

.field public static final Menu_DingFan:Ljava/lang/String; = "DingFan"

.field public static final Menu_Dropbox:Ljava/lang/String; = "Dropbox"

.field public static final Menu_Fav:Ljava/lang/String; = "FavoriteList"

.field public static final Menu_Folder:Ljava/lang/String; = "Folder"

.field public static final Menu_Genre:Ljava/lang/String; = "Genre"

.field public static final Menu_Genre_NoSong:Ljava/lang/String; = "Genre_NoSong"

.field public static final Menu_Lan:Ljava/lang/String; = "Lan"

.field public static final Menu_PrivateCloud:Ljava/lang/String; = "PrivateCloud"

.field public static final Menu_Qobuz:Ljava/lang/String; = "Qobuz"

.field public static final Menu_Recently:Ljava/lang/String; = "RecentlyList"

.field public static final Menu_RecentlyAddFile:Ljava/lang/String; = "RecentAddFile"

.field public static final Menu_Search_Album:Ljava/lang/String; = "Search_Ablum"

.field public static final Menu_Search_All:Ljava/lang/String; = "Search_All"

.field public static final Menu_Search_Artist:Ljava/lang/String; = "Search_Artist"

.field public static final Menu_Search_Style:Ljava/lang/String; = "Search_Style"

.field public static final Menu_Songlist:Ljava/lang/String; = "Playlist"

.field public static final Menu_Sony:Ljava/lang/String; = "Sony"

.field public static final Menu_SonyMall:Ljava/lang/String; = "SonyMall"

.field public static final Menu_Tidal:Ljava/lang/String; = "Tidal"

.field public static final Menu_Tidal_Search_Albums:Ljava/lang/String; = "Tidal_Search_Albums"

.field public static final Menu_Tidal_Search_Artists:Ljava/lang/String; = "Tidal_Search_Artists"

.field public static final Menu_Tidal_Search_Playlists:Ljava/lang/String; = "Tidal_Search_Playlists"

.field public static final Menu_Tidal_Search_Tracks:Ljava/lang/String; = "Tidal_Search_Tracks"

.field public static final Menu_statistics:Ljava/lang/String; = "Statistics"

.field public static final Plugin_Add:Ljava/lang/String; = "plugin_add"

.field public static final Plugin_Audio_Cover:Ljava/lang/String; = "plugin_audio_cover"

.field public static final Plugin_Audio_Info:Ljava/lang/String; = "plugin_audio_info"

.field public static final Plugin_Lyric:Ljava/lang/String; = "plugin_lyric"

.field public static final Plugin_Manager:Ljava/lang/String; = "plugin_manager"

.field public static final SMOOTH_MODE:I = 0x1

.field public static final SORT_SETTING_AUDIO_FORMAT:Ljava/lang/String; = "sort_setting_audio_format"

.field public static final SORT_SETTING_AUDIO_LENGTH_ASC:Ljava/lang/String; = "sort_setting_audio_length_ASC"

.field public static final SORT_SETTING_AUDIO_LENGTH_DESC:Ljava/lang/String; = "sort_setting_audio_length_DESC"

.field public static final SORT_SETTING_FILE_SIZE_ASC:Ljava/lang/String; = "sort_setting_file_size_ASC"

.field public static final SORT_SETTING_FILE_SIZE_DESC:Ljava/lang/String; = "sort_setting_file_size_DESC"

.field public static final SORT_SETTING_FIRST_LETTER:Ljava/lang/String; = "sort_setting_first_letter"

.field public static final SORT_SETTING_LAST_MODIFY_ASC:Ljava/lang/String; = "sort_setting_last_modify_ASC"

.field public static final SORT_SETTING_LAST_MODIFY_DESC:Ljava/lang/String; = "sort_setting_last_modify_DESC"

.field public static final SP_KEY_ARTIST_SORT_STATE:Ljava/lang/String; = "sp_key_artist_sort_state"

.field public static final SP_KEY_SMB_PLUGIN_TYPE:Ljava/lang/String; = "sp_key_smb_plugin_type"

.field public static final SP_KEY_SORT_POLICY_LANGUAGE:Ljava/lang/String; = "sp_key_sort_policy_language"

.field public static final SP_KEY_SORT_POLICY_SETTING:Ljava/lang/String; = "sp_key_sort_policy_setting"

.field public static final SP_KEY_STYLE_SORT_STATE:Ljava/lang/String; = "sp_key_style_sort_state"

.field public static final SP_Key_Plugin_List:Ljava/lang/String; = "sp_key_plugin_list"

.field public static final SP_SEARCH_HISTORY_KEY:Ljava/lang/String; = "sp_search_history_key"

.field public static final Setting_Album_Cover:Ljava/lang/String; = "ALBUM_COVER_SET"

.field public static final Setting_Album_Skip_Switch:Ljava/lang/String; = "ALBUM_SKIP"

.field public static final Setting_DSD_Compensate:Ljava/lang/String; = "DSD_COMPENSATE"

.field public static final Setting_DSD_Volume_Lock_Switch:Ljava/lang/String; = "DSD_AUDIO_VOLUME_LOCK"

.field public static final Setting_Drive_Mode_Switch:Ljava/lang/String; = "DRIVE_MODE"

.field public static final Setting_Folder_Skip_Switch:Ljava/lang/String; = "FILE_SKIP"

.field public static final Setting_HL_Server_Start:Ljava/lang/String; = "HL_SERVER_START"

.field public static final Setting_LHDC_setting_Switch:Ljava/lang/String; = "LHDC_SEETTING"

.field public static final Setting_Land_Screen:Ljava/lang/String; = "land_space_screen"

.field public static final Setting_Last_Song_Memory_Switch:Ljava/lang/String; = "s_isPlayLastSong"

.field public static final Setting_Out_Headset_Stop_Switch:Ljava/lang/String; = "isUsbConnected"

.field public static final Setting_Seamless_Play_Switch:Ljava/lang/String; = "SEAMLESSPLAY"

.field public static final Setting_Show_HiByScreen_Switch:Ljava/lang/String; = "ShowHiByScreenSwitch"

.field public static final Setting_Show_Lyric:Ljava/lang/String; = "ShowLyricSetting"

.field public static final Setting_Show_SystemScreen_Switch:Ljava/lang/String; = "ShowSystemScreenSwitch"

.field public static final Setting_UAC_Work_Mode_Switch:Ljava/lang/String; = "usb_audio_work_mode"

.field public static final Setting_UAT_setting_LowLatency:Ljava/lang/String; = "UAT_LOW_LATENCY"

.field public static final Setting_UAT_setting_Switch:Ljava/lang/String; = "UAT_SWITCH"

.field public static final Setting_USB_Reset_Alt:Ljava/lang/String; = "USB_RESET_ALT"

.field public static final Setting_USB_Sample_Bit:Ljava/lang/String; = "USB_SAMPLE_BIT"

.field public static final Setting_USB_Speed:Ljava/lang/String; = "USB_SPEED"

.field public static final Setting_Up_Load_Infomation_Switch:Ljava/lang/String; = "IS_UPLOAD_INFORMATION"

.field public static final Setting_Update_APP_Switch:Ljava/lang/String; = "UPDATE_APP"

.field public static final Setting_Use_GPRS_Connected:Ljava/lang/String; = "UseGPRSConnectedSetting"

.field public static final Setting_float_out_android:Ljava/lang/String; = "android_float_output"

.field public static final TYPE_SMB_PLUGIN_JCIFS:Ljava/lang/String; = "type_smb_plugin_jcifs"

.field public static final TYPE_SMB_PLUGIN_JCIFS_NG:Ljava/lang/String; = "type_smb_plugin_jcifs_ng"

.field public static final TYPE_SMB_PLUGIN_SMBJ_RPC:Ljava/lang/String; = "type_smb_plugin_smbj_rpc"

.field public static final Volume_State:Ljava/lang/String; = "VolumeState"

.field public static final mimeTypeArray_AudioFile:[Ljava/lang/String;

.field public static final mimeTypeArray_File:[Ljava/lang/String;

.field public static sign:Ljava/lang/String; = "~!@#$%"

.field public static signSplit:Ljava/lang/String; = "~!@#[$]%"

.field public static final supportTypeArray_AudioFile:[Ljava/lang/String;

.field public static final supportTypeArray_AudioFile_Common:[Ljava/lang/String;

.field public static final supportTypeArray_File:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 24

    .line 1
    const-string v21, "hsc"

    .line 2
    .line 3
    const-string v22, "m4b"

    .line 4
    .line 5
    const-string v0, "mp3"

    .line 6
    .line 7
    const-string v1, "wav"

    .line 8
    .line 9
    const-string v2, "ogg"

    .line 10
    .line 11
    const-string v3, "ape"

    .line 12
    .line 13
    const-string v4, "wma"

    .line 14
    .line 15
    const-string v5, "aif"

    .line 16
    .line 17
    const-string v6, "aiff"

    .line 18
    .line 19
    const-string v7, "dsf"

    .line 20
    .line 21
    const-string v8, "dff"

    .line 22
    .line 23
    const-string v9, "flac"

    .line 24
    .line 25
    const-string v10, "m4a"

    .line 26
    .line 27
    const-string v11, "aac"

    .line 28
    .line 29
    const-string v12, "mp1"

    .line 30
    .line 31
    const-string v13, "mp2"

    .line 32
    .line 33
    const-string v14, "oga"

    .line 34
    .line 35
    const-string v15, "iso"

    .line 36
    .line 37
    const-string v16, "cue"

    .line 38
    .line 39
    const-string v17, "m3u"

    .line 40
    .line 41
    const-string v18, "m3u8"

    .line 42
    .line 43
    const-string v19, "opus"

    .line 44
    .line 45
    const-string v20, "dts"

    .line 46
    .line 47
    filled-new-array/range {v0 .. v22}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 52
    .line 53
    const-string v22, "audio/sony"

    .line 54
    .line 55
    const-string v23, "audio/mp4a-latm"

    .line 56
    .line 57
    const-string v1, "audio/x-mpeg"

    .line 58
    .line 59
    const-string v2, "audio/x-wav"

    .line 60
    .line 61
    const-string v3, "audio/ogg"

    .line 62
    .line 63
    const-string v4, "audio/ape"

    .line 64
    .line 65
    const-string v5, "audio/x-ms-wma"

    .line 66
    .line 67
    const-string v6, "audio/x-aiff"

    .line 68
    .line 69
    const-string v7, "audio/x-aiff"

    .line 70
    .line 71
    const-string v8, "audio/dsf"

    .line 72
    .line 73
    const-string v9, "audio/dff"

    .line 74
    .line 75
    const-string v10, "audio/flac"

    .line 76
    .line 77
    const-string v11, "audio/mp4a-latm"

    .line 78
    .line 79
    const-string v12, "audio/aac"

    .line 80
    .line 81
    const-string v13, "audio/x-mpeg"

    .line 82
    .line 83
    const-string v14, "audio/x-mpeg"

    .line 84
    .line 85
    const-string v15, "audio/oga"

    .line 86
    .line 87
    const-string v16, "audio/iso"

    .line 88
    .line 89
    const-string v17, "text/cue"

    .line 90
    .line 91
    const-string v18, "text/m3u"

    .line 92
    .line 93
    const-string v19, "text/m3u8"

    .line 94
    .line 95
    const-string v20, "audio/opus"

    .line 96
    .line 97
    const-string v21, "audio/dsd"

    .line 98
    .line 99
    filled-new-array/range {v1 .. v23}, [Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/RecorderL;->mimeTypeArray_File:[Ljava/lang/String;

    .line 104
    .line 105
    const-string v20, "hsc"

    .line 106
    .line 107
    const-string v21, "m4b"

    .line 108
    .line 109
    const-string v1, "mp3"

    .line 110
    .line 111
    const-string v2, "wav"

    .line 112
    .line 113
    const-string v3, "ogg"

    .line 114
    .line 115
    const-string v4, "ape"

    .line 116
    .line 117
    const-string v5, "wma"

    .line 118
    .line 119
    const-string v6, "aif"

    .line 120
    .line 121
    const-string v7, "aiff"

    .line 122
    .line 123
    const-string v8, "dsf"

    .line 124
    .line 125
    const-string v9, "dff"

    .line 126
    .line 127
    const-string v10, "flac"

    .line 128
    .line 129
    const-string v11, "m4a"

    .line 130
    .line 131
    const-string v12, "aac"

    .line 132
    .line 133
    const-string v13, "mp1"

    .line 134
    .line 135
    const-string v14, "mp2"

    .line 136
    .line 137
    const-string v15, "oga"

    .line 138
    .line 139
    const-string v16, "iso"

    .line 140
    .line 141
    const-string v17, "cue"

    .line 142
    .line 143
    const-string v18, "opus"

    .line 144
    .line 145
    const-string v19, "dts"

    .line 146
    .line 147
    filled-new-array/range {v1 .. v21}, [Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_AudioFile:[Ljava/lang/String;

    .line 152
    .line 153
    const-string v21, "audio/sony"

    .line 154
    .line 155
    const-string v22, "audio/mp4a-latm"

    .line 156
    .line 157
    const-string v1, "audio/x-mpeg"

    .line 158
    .line 159
    const-string v2, "audio/x-wav"

    .line 160
    .line 161
    const-string v3, "audio/ogg"

    .line 162
    .line 163
    const-string v4, "audio/ape"

    .line 164
    .line 165
    const-string v5, "audio/x-ms-wma"

    .line 166
    .line 167
    const-string v6, "audio/x-aiff"

    .line 168
    .line 169
    const-string v7, "audio/x-aiff"

    .line 170
    .line 171
    const-string v8, "audio/dsf"

    .line 172
    .line 173
    const-string v9, "audio/dff"

    .line 174
    .line 175
    const-string v10, "audio/flac"

    .line 176
    .line 177
    const-string v11, "audio/mp4a-latm"

    .line 178
    .line 179
    const-string v12, "audio/aac"

    .line 180
    .line 181
    const-string v13, "audio/x-mpeg"

    .line 182
    .line 183
    const-string v14, "audio/x-mpeg"

    .line 184
    .line 185
    const-string v15, "audio/oga"

    .line 186
    .line 187
    const-string v16, "audio/iso"

    .line 188
    .line 189
    const-string v17, "text/cue"

    .line 190
    .line 191
    const-string v18, "audio/opus"

    .line 192
    .line 193
    const-string v19, "audio/wav"

    .line 194
    .line 195
    const-string v20, "audio/dsd"

    .line 196
    .line 197
    filled-new-array/range {v1 .. v22}, [Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/RecorderL;->mimeTypeArray_AudioFile:[Ljava/lang/String;

    .line 202
    .line 203
    const-string v18, "hsc"

    .line 204
    .line 205
    const-string v19, "m4b"

    .line 206
    .line 207
    const-string v1, "mp3"

    .line 208
    .line 209
    const-string v2, "wav"

    .line 210
    .line 211
    const-string v3, "ogg"

    .line 212
    .line 213
    const-string v4, "ape"

    .line 214
    .line 215
    const-string v5, "wma"

    .line 216
    .line 217
    const-string v6, "aif"

    .line 218
    .line 219
    const-string v7, "aiff"

    .line 220
    .line 221
    const-string v8, "dsf"

    .line 222
    .line 223
    const-string v9, "dff"

    .line 224
    .line 225
    const-string v10, "flac"

    .line 226
    .line 227
    const-string v11, "m4a"

    .line 228
    .line 229
    const-string v12, "aac"

    .line 230
    .line 231
    const-string v13, "mp1"

    .line 232
    .line 233
    const-string v14, "mp2"

    .line 234
    .line 235
    const-string v15, "oga"

    .line 236
    .line 237
    const-string v16, "opus"

    .line 238
    .line 239
    const-string v17, "dts"

    .line 240
    .line 241
    filled-new-array/range {v1 .. v19}, [Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_AudioFile_Common:[Ljava/lang/String;

    .line 246
    .line 247
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getDlnaOrgPnInfo(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, ""

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v1

    .line 10
    :cond_0
    const-string v0, ";"

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const/4 v0, 0x0

    .line 17
    :goto_0
    array-length v2, p0

    .line 18
    if-ge v0, v2, :cond_2

    .line 19
    .line 20
    aget-object v2, p0, v0

    .line 21
    .line 22
    const-string v3, "DLNA.ORG_PN"

    .line 23
    .line 24
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    aget-object v2, p0, v0

    .line 31
    .line 32
    const-string v3, "="

    .line 33
    .line 34
    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    array-length v3, v2

    .line 39
    const/4 v4, 0x2

    .line 40
    if-ne v3, v4, :cond_1

    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    aget-object v1, v2, v1

    .line 44
    .line 45
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    return-object v1
.end method

.method public static getExtensionForMineType(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/4 v1, -0x1

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_0

    :sswitch_0
    const-string v0, "audio/sony"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto/16 :goto_0

    :cond_0
    const/16 v1, 0xf

    goto/16 :goto_0

    :sswitch_1
    const-string v0, "audio/opus"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_1

    goto/16 :goto_0

    :cond_1
    const/16 v1, 0xe

    goto/16 :goto_0

    :sswitch_2
    const-string v0, "audio/flac"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    goto/16 :goto_0

    :cond_2
    const/16 v1, 0xd

    goto/16 :goto_0

    :sswitch_3
    const-string v0, "audio/wav"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_3

    goto/16 :goto_0

    :cond_3
    const/16 v1, 0xc

    goto/16 :goto_0

    :sswitch_4
    const-string v0, "audio/ogg"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    goto/16 :goto_0

    :cond_4
    const/16 v1, 0xb

    goto/16 :goto_0

    :sswitch_5
    const-string v0, "audio/oga"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_5

    goto/16 :goto_0

    :cond_5
    const/16 v1, 0xa

    goto/16 :goto_0

    :sswitch_6
    const-string v0, "audio/iso"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_6

    goto/16 :goto_0

    :cond_6
    const/16 v1, 0x9

    goto/16 :goto_0

    :sswitch_7
    const-string v0, "audio/dsf"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_7

    goto/16 :goto_0

    :cond_7
    const/16 v1, 0x8

    goto/16 :goto_0

    :sswitch_8
    const-string v0, "audio/dff"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_8

    goto :goto_0

    :cond_8
    const/4 v1, 0x7

    goto :goto_0

    :sswitch_9
    const-string v0, "audio/ape"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_9

    goto :goto_0

    :cond_9
    const/4 v1, 0x6

    goto :goto_0

    :sswitch_a
    const-string v0, "audio/aac"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_a

    goto :goto_0

    :cond_a
    const/4 v1, 0x5

    goto :goto_0

    :sswitch_b
    const-string v0, "audio/mp4a-latm"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_b

    goto :goto_0

    :cond_b
    const/4 v1, 0x4

    goto :goto_0

    :sswitch_c
    const-string v0, "audio/x-wav"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_c

    goto :goto_0

    :cond_c
    const/4 v1, 0x3

    goto :goto_0

    :sswitch_d
    const-string v0, "audio/x-mpeg"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_d

    goto :goto_0

    :cond_d
    const/4 v1, 0x2

    goto :goto_0

    :sswitch_e
    const-string v0, "audio/x-aiff"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_e

    goto :goto_0

    :cond_e
    const/4 v1, 0x1

    goto :goto_0

    :sswitch_f
    const-string v0, "audio/x-ms-wma"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_f

    goto :goto_0

    :cond_f
    const/4 v1, 0x0

    :goto_0
    const-string p0, "wav"

    packed-switch v1, :pswitch_data_0

    const-string p0, "unknown"

    goto :goto_1

    .line 11
    :pswitch_0
    const-string p0, "hsc"

    goto :goto_1

    .line 12
    :pswitch_1
    const-string p0, "opus"

    goto :goto_1

    .line 13
    :pswitch_2
    const-string p0, "flac"

    goto :goto_1

    .line 14
    :pswitch_3
    const-string p0, "ogg"

    goto :goto_1

    .line 15
    :pswitch_4
    const-string p0, "oga"

    goto :goto_1

    .line 16
    :pswitch_5
    const-string p0, "iso"

    goto :goto_1

    .line 17
    :pswitch_6
    const-string p0, "dsf"

    goto :goto_1

    .line 18
    :pswitch_7
    const-string p0, "dff"

    goto :goto_1

    .line 19
    :pswitch_8
    const-string p0, "ape"

    goto :goto_1

    .line 20
    :pswitch_9
    const-string p0, "aac"

    goto :goto_1

    .line 21
    :pswitch_a
    const-string p0, "m4a"

    goto :goto_1

    .line 22
    :pswitch_b
    const-string p0, "mp2"

    goto :goto_1

    .line 23
    :pswitch_c
    const-string p0, "aiff"

    goto :goto_1

    .line 24
    :pswitch_d
    const-string p0, "wma"

    :goto_1
    :pswitch_e
    return-object p0

    :sswitch_data_0
    .sparse-switch
        -0x7309cb4e -> :sswitch_f
        -0x3c143c8a -> :sswitch_e
        -0x3c0eaded -> :sswitch_d
        -0x22f81362 -> :sswitch_c
        -0x3313c2e -> :sswitch_b
        0xb26968a -> :sswitch_a
        0xb26985d -> :sswitch_9
        0xb26a26b -> :sswitch_8
        0xb26a3fe -> :sswitch_7
        0xb26b6cc -> :sswitch_6
        0xb26cbd0 -> :sswitch_5
        0xb26cbd6 -> :sswitch_4
        0xb26e933 -> :sswitch_3
        0x59aeaa01 -> :sswitch_2
        0x59b2d2d8 -> :sswitch_1
        0x59b49fc0 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_e
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_e
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static getExtensionForMineType(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    const-string v0, "audio/dsd"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "unknown"

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/RecorderL;->getDlnaOrgPnInfo(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    .line 4
    :cond_1
    const-string v0, "DSF"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 5
    const-string p1, "dsf"

    goto :goto_1

    .line 6
    :cond_2
    const-string v0, "DFF"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 7
    const-string p1, "dff"

    goto :goto_1

    :cond_3
    :goto_0
    move-object p1, v1

    .line 8
    :goto_1
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 9
    invoke-static {p0}, Lcom/auraudio/music/smartplayer/utils/RecorderL;->getExtensionForMineType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :cond_4
    return-object p1
.end method

.method public static isSupportExtension(Ljava/lang/String;)Z
    .locals 5

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_AudioFile:[Ljava/lang/String;

    .line 10
    .line 11
    array-length v2, v0

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, v2, :cond_2

    .line 14
    .line 15
    aget-object v4, v0, v3

    .line 16
    .line 17
    invoke-virtual {v4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    return v1
.end method
