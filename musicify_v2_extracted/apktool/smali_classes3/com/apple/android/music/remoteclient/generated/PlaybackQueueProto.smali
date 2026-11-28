.class public final Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static descriptor:Lcom/google/protobuf/q$h;

.field static final internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_ContainerIdentifierSet_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueue_Container_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_Container_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueue_DelegateInfo_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueue_ItemIdentifierSet_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_ItemIdentifierSet_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueue_Item_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_Item_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueue_RadioContentReference_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_RadioContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueue_RadioCreationProperties_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_RadioCreationProperties_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_Tracklist_IndexPath_fieldAccessorTable:Lcom/google/protobuf/I$f;

.field static final internal_static_PlaybackQueue_Tracklist_descriptor:Lcom/google/protobuf/q$b;

.field static final internal_static_PlaybackQueue_Tracklist_fieldAccessorTable:Lcom/google/protobuf/I$f;


# direct methods
.method static constructor <clinit>()V
    .locals 28

    .line 1
    const-string v0, "\n\u0013PlaybackQueue.proto\u0012\rPlaybackQueue\"\u00f9\u0003\n\u000cDelegateInfo\u0012\u0016\n\u000edelegateInfoID\u0018\u0001 \u0001(\u0003\u0012\u0011\n\taccountID\u0018\u0002 \u0001(\u0004\u0012\u000c\n\u0004uuid\u0018\u0003 \u0001(\t\u0012\u0012\n\ndeviceGUID\u0018\u0004 \u0001(\t\u0012\u0012\n\ndeviceName\u0018\u0005 \u0001(\t\u0012H\n\u0011systemReleaseType\u0018\u0006 \u0001(\u000e2-.PlaybackQueue.DelegateInfo.SystemReleaseType\u0012\u0018\n\u0010requestUserAgent\u0018\u0007 \u0001(\t\u0012\u0014\n\u000ctimeZoneName\u0018\u0008 \u0001(\t\u0012\u001f\n\u0017privateListeningEnabled\u0018\t \u0001(\u0008\u0012L\n\u0013accountCapabilities\u0018\n \u0003(\u000e2/.PlaybackQueue.DelegateInfo.AccountCapabilities\"X\n\u0011SystemReleaseType\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\u000c\n\u0008CUSTOMER\u0010\u0001\u0012\u000b\n\u0007CARRIER\u0010\u0002\u0012\r\n\tDEVELOPER\u0010\u0003\u0012\u000c\n\u0008INTERNAL\u0010\u0004\"E\n\u0013AccountCapabilities\u0012\u0008\n\u0004NONE\u0010\u0000\u0012\u0014\n\u0010CATALOG_PLAYBACK\u0010\u0001\u0012\u000e\n\nDELEGATION\u0010\u0002\"\u00e9\u0001\n\u0011ItemIdentifierSet\u0012\u0016\n\u000edelegateInfoID\u0018\u0001 \u0001(\u0003\u0012\u0015\n\rcontentItemID\u0018\u0002 \u0001(\t\u0012\u0013\n\u000bstoreAdamID\u0018\u0003 \u0001(\u0003\u0012\u001f\n\u0017storeSubscriptionAdamID\u0018\u0004 \u0001(\u0003\u0012\u000f\n\u0007cloudID\u0018\u0005 \u0001(\u0003\u0012\u0019\n\u0011purchaseHistoryID\u0018\u0006 \u0001(\u0003\u0012\u001f\n\u0017cloudUniversalLibraryID\u0018\u0007 \u0001(\t\u0012\"\n\u001aplaybackAuthorizationToken\u0018\u0008 \u0001(\t\"\u0093\u0002\n\u0004Item\u00120\n\tmediaType\u0018\u0001 \u0001(\u000e2\u001d.PlaybackQueue.Item.MediaType\u00127\n\ridentifierSet\u0018\u0002 \u0001(\u000b2 .PlaybackQueue.ItemIdentifierSet\u0012\u001a\n\u0012excludeFromShuffle\u0018\u0003 \u0001(\u0008\"\u0083\u0001\n\tMediaType\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\u0008\n\u0004SONG\u0010\u0001\u0012\u000f\n\u000bMUSIC_VIDEO\u0010\u0002\u0012\u0011\n\rAUDIO_PODCAST\u0010\u0003\u0012\r\n\tAUDIOBOOK\u0010\u0004\u0012\t\n\u0005MOVIE\u0010\u0005\u0012\u000e\n\nTV_EPISODE\u0010\u0006\u0012\u0011\n\rVIDEO_PODCAST\u0010\u0007\"\u008f\u0002\n\u0016ContainerIdentifierSet\u0012\u0016\n\u000edelegateInfoID\u0018\u0001 \u0001(\u0003\u0012\u0013\n\u000bstoreAdamID\u0018\u0002 \u0001(\u0003\u0012\u001d\n\u0015storePlaylistGlobalID\u0018\u0003 \u0001(\t\u0012 \n\u0018storePlaylistVersionHash\u0018\u0004 \u0001(\t\u0012\u000f\n\u0007cloudID\u0018\u0005 \u0001(\u0003\u0012\u0019\n\u0011cloudCollectionID\u0018\u0006 \u0001(\t\u0012\u0016\n\u000eradioStationID\u0018\u0007 \u0001(\t\u0012\u001f\n\u0017cloudUniversalLibraryID\u0018\u0008 \u0001(\t\u0012\"\n\u001aplaybackAuthorizationToken\u0018\t \u0001(\t\"\u00f7\u0002\n\tContainer\u0012=\n\rcontainerType\u0018\u0001 \u0001(\u000e2&.PlaybackQueue.Container.ContainerType\u0012<\n\ridentifierSet\u0018\u0002 \u0001(\u000b2%.PlaybackQueue.ContainerIdentifierSet\u0012!\n\u0004item\u0018\u0003 \u0003(\u000b2\u0013.PlaybackQueue.Item\u0012\u001f\n\u0017playActivityFeatureName\u0018\u0004 \u0001(\t\u0012#\n\u001bplayActivityQueueGroupingID\u0018\u0005 \u0001(\t\"\u0083\u0001\n\rContainerType\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\t\n\u0005ALBUM\u0010\u0001\u0012\n\n\u0006ARTIST\u0010\u0002\u0012\t\n\u0005GENRE\u0010\u0003\u0012\u000c\n\u0008COMPOSER\u0010\u0004\u0012\u000c\n\u0008PLAYLIST\u0010\u0005\u0012\u0008\n\u0004SHOW\u0010\u0006\u0012\n\n\u0006SEASON\u0010\u0007\u0012\u0011\n\rRADIO_STATION\u0010\u0008\"\u00c4\u0002\n\tTracklist\u00120\n\u000baccountInfo\u0018\u0001 \u0003(\u000b2\u001b.PlaybackQueue.DelegateInfo\u0012+\n\tcontainer\u0018\u0002 \u0003(\u000b2\u0018.PlaybackQueue.Container\u0012A\n\u0015startingItemIndexPath\u0018\u0003 \u0001(\u000b2\".PlaybackQueue.Tracklist.IndexPath\u00129\n\u000bshuffleMode\u0018\u0004 \u0001(\u000e2$.PlaybackQueue.Tracklist.ShuffleMode\u001a6\n\tIndexPath\u0012\u0016\n\u000econtainerIndex\u0018\u0001 \u0001(\u0003\u0012\u0011\n\titemIndex\u0018\u0002 \u0001(\u0003\"\"\n\u000bShuffleMode\u0012\u0008\n\u0004NONE\u0010\u0000\u0012\t\n\u0005SONGS\u0010\u0001\"\u00db\n\n\u0015RadioContentReference\u0012g\n\u001clibraryAlbumContentReference\u0018\u0001 \u0001(\u000b2A.PlaybackQueue.RadioContentReference.LibraryAlbumContentReference\u0012i\n\u001dlibraryArtistContentReference\u0018\u0002 \u0001(\u000b2B.PlaybackQueue.RadioContentReference.LibraryArtistContentReference\u0012e\n\u001blibraryItemContentReference\u0018\u0003 \u0001(\u000b2@.PlaybackQueue.RadioContentReference.LibraryItemContentReference\u0012Y\n\u0015storeContentReference\u0018\u0004 \u0001(\u000b2:.PlaybackQueue.RadioContentReference.StoreContentReference\u001a\u008d\u0001\n\u001cLibraryAlbumContentReference\u0012\u0011\n\talbumName\u0018\u0001 \u0001(\t\u0012!\n\u0019representativeItemCloudID\u0018\u0002 \u0001(\u0003\u0012\u0013\n\u000bstoreAdamID\u0018\u0003 \u0001(\u0003\u0012\"\n\u001aplaybackAuthorizationToken\u0018\u0004 \u0001(\t\u001a\u008f\u0001\n\u001dLibraryArtistContentReference\u0012\u0012\n\nartistName\u0018\u0001 \u0001(\t\u0012!\n\u0019representativeItemCloudID\u0018\u0002 \u0001(\u0003\u0012\u0013\n\u000bstoreAdamID\u0018\u0003 \u0001(\u0003\u0012\"\n\u001aplaybackAuthorizationToken\u0018\u0004 \u0001(\t\u001a\u00db\u0004\n\u001bLibraryItemContentReference\u0012\u0017\n\u000falbumArtistName\u0018\u0001 \u0001(\t\u0012\u0011\n\talbumName\u0018\u0002 \u0001(\t\u0012\u0012\n\nartistName\u0018\u0003 \u0001(\t\u0012\u0014\n\u000ccomposerName\u0018\u0004 \u0001(\t\u0012a\n\u000bcontentType\u0018\u0005 \u0001(\u000e2L.PlaybackQueue.RadioContentReference.LibraryItemContentReference.ContentType\u0012\u0015\n\rcopyrightText\u0018\u0006 \u0001(\t\u0012\u0016\n\u000ealbumDiscCount\u0018\u0007 \u0001(\u0005\u0012\u0012\n\ndiscNumber\u0018\u0008 \u0001(\u0005\u0012\u0010\n\u0008fileSize\u0018\t \u0001(\u0001\u0012\u0011\n\tgenreName\u0018\n \u0001(\t\u0012\u0015\n\risCompilation\u0018\u000b \u0001(\u0008\u0012\u0010\n\u0008duration\u0018\u000c \u0001(\u0001\u0012\r\n\u0005title\u0018\r \u0001(\t\u0012\u0013\n\u000bstoreAdamID\u0018\u000e \u0001(\u0003\u0012\u000f\n\u0007cloudID\u0018\u0010 \u0001(\u0003\u0012\u0017\n\u000falbumTrackCount\u0018\u0011 \u0001(\u0005\u0012\u0013\n\u000btrackNumber\u0018\u0012 \u0001(\u0005\u0012\u000c\n\u0004year\u0018\u0013 \u0001(\u0005\u0012\"\n\u001aplaybackAuthorizationToken\u0018\u0014 \u0001(\t\"]\n\u000bContentType\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\u0008\n\u0004SONG\u0010\u0001\u0012\u000f\n\u000bMUSIC_VIDEO\u0010\u0002\u0012\u0012\n\u000eUPLOADED_AUDIO\u0010\u0003\u0012\u0012\n\u000eUPLOADED_VIDEO\u0010\u0004\u001a,\n\u0015StoreContentReference\u0012\u0013\n\u000bstoreAdamID\u0018\u0001 \u0001(\u0003\"\u00fa\u0002\n\u0017RadioCreationProperties\u0012\u0016\n\u000eradioStationID\u0018\u0001 \u0001(\t\u0012\u001d\n\u0015radioStationURLString\u0018\u0002 \u0001(\t\u0012B\n\u0014seedContentReference\u0018\u0003 \u0001(\u000b2$.PlaybackQueue.RadioContentReference\u0012H\n\u001anowPlayingContentReference\u0018\u0004 \u0001(\u000b2$.PlaybackQueue.RadioContentReference\u00120\n\u000baccountInfo\u0018\u0005 \u0001(\u000b2\u001b.PlaybackQueue.DelegateInfo\u0012\u001f\n\u0017playActivityFeatureName\u0018\u0006 \u0001(\t\u0012#\n\u001bplayActivityQueueGroupingID\u0018\u0007 \u0001(\t\u0012\"\n\u001aplaybackAuthorizationToken\u0018\u0008 \u0001(\tBF\n.com.apple.android.music.remoteclient.generatedB\u0012PlaybackQueueProtoP\u0001"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    new-array v2, v1, [Lcom/google/protobuf/q$h;

    .line 9
    .line 10
    invoke-static {v0, v2}, Lcom/google/protobuf/q$h;->s([Ljava/lang/String;[Lcom/google/protobuf/q$h;)Lcom/google/protobuf/q$h;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 29
    .line 30
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_DelegateInfo_descriptor:Lcom/google/protobuf/q$b;

    .line 31
    .line 32
    new-instance v2, Lcom/google/protobuf/I$f;

    .line 33
    .line 34
    const-string v11, "PrivateListeningEnabled"

    .line 35
    .line 36
    const-string v12, "AccountCapabilities"

    .line 37
    .line 38
    const-string v3, "DelegateInfoID"

    .line 39
    .line 40
    const-string v4, "AccountID"

    .line 41
    .line 42
    const-string v5, "Uuid"

    .line 43
    .line 44
    const-string v6, "DeviceGUID"

    .line 45
    .line 46
    const-string v7, "DeviceName"

    .line 47
    .line 48
    const-string v8, "SystemReleaseType"

    .line 49
    .line 50
    const-string v9, "RequestUserAgent"

    .line 51
    .line 52
    const-string v10, "TimeZoneName"

    .line 53
    .line 54
    filled-new-array/range {v3 .. v12}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-direct {v2, v0, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sput-object v2, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 62
    .line 63
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const/4 v2, 0x1

    .line 72
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 77
    .line 78
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_ItemIdentifierSet_descriptor:Lcom/google/protobuf/q$b;

    .line 79
    .line 80
    new-instance v3, Lcom/google/protobuf/I$f;

    .line 81
    .line 82
    const-string v10, "CloudUniversalLibraryID"

    .line 83
    .line 84
    const-string v11, "PlaybackAuthorizationToken"

    .line 85
    .line 86
    const-string v4, "DelegateInfoID"

    .line 87
    .line 88
    const-string v5, "ContentItemID"

    .line 89
    .line 90
    const-string v6, "StoreAdamID"

    .line 91
    .line 92
    const-string v7, "StoreSubscriptionAdamID"

    .line 93
    .line 94
    const-string v8, "CloudID"

    .line 95
    .line 96
    const-string v9, "PurchaseHistoryID"

    .line 97
    .line 98
    filled-new-array/range {v4 .. v11}, [Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-direct {v3, v0, v4}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    sput-object v3, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_ItemIdentifierSet_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 106
    .line 107
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    const/4 v3, 0x2

    .line 116
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 121
    .line 122
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_Item_descriptor:Lcom/google/protobuf/q$b;

    .line 123
    .line 124
    new-instance v4, Lcom/google/protobuf/I$f;

    .line 125
    .line 126
    const-string v5, "ExcludeFromShuffle"

    .line 127
    .line 128
    const-string v6, "MediaType"

    .line 129
    .line 130
    const-string v7, "IdentifierSet"

    .line 131
    .line 132
    filled-new-array {v6, v7, v5}, [Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-direct {v4, v0, v5}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    sput-object v4, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_Item_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 140
    .line 141
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    const/4 v4, 0x3

    .line 150
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 155
    .line 156
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor:Lcom/google/protobuf/q$b;

    .line 157
    .line 158
    new-instance v5, Lcom/google/protobuf/I$f;

    .line 159
    .line 160
    const-string v15, "CloudUniversalLibraryID"

    .line 161
    .line 162
    const-string v16, "PlaybackAuthorizationToken"

    .line 163
    .line 164
    const-string v8, "DelegateInfoID"

    .line 165
    .line 166
    const-string v9, "StoreAdamID"

    .line 167
    .line 168
    const-string v10, "StorePlaylistGlobalID"

    .line 169
    .line 170
    const-string v11, "StorePlaylistVersionHash"

    .line 171
    .line 172
    const-string v12, "CloudID"

    .line 173
    .line 174
    const-string v13, "CloudCollectionID"

    .line 175
    .line 176
    const-string v14, "RadioStationID"

    .line 177
    .line 178
    filled-new-array/range {v8 .. v16}, [Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v6

    .line 182
    invoke-direct {v5, v0, v6}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    sput-object v5, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_ContainerIdentifierSet_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 186
    .line 187
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    const/4 v5, 0x4

    .line 196
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 201
    .line 202
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_Container_descriptor:Lcom/google/protobuf/q$b;

    .line 203
    .line 204
    new-instance v5, Lcom/google/protobuf/I$f;

    .line 205
    .line 206
    const-string v6, "PlayActivityFeatureName"

    .line 207
    .line 208
    const-string v8, "PlayActivityQueueGroupingID"

    .line 209
    .line 210
    const-string v9, "ContainerType"

    .line 211
    .line 212
    const-string v10, "Item"

    .line 213
    .line 214
    filled-new-array {v9, v7, v10, v6, v8}, [Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v6

    .line 218
    invoke-direct {v5, v0, v6}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    sput-object v5, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_Container_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 222
    .line 223
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    const/4 v5, 0x5

    .line 232
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 237
    .line 238
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_Tracklist_descriptor:Lcom/google/protobuf/q$b;

    .line 239
    .line 240
    new-instance v5, Lcom/google/protobuf/I$f;

    .line 241
    .line 242
    const-string v6, "StartingItemIndexPath"

    .line 243
    .line 244
    const-string v7, "ShuffleMode"

    .line 245
    .line 246
    const-string v8, "AccountInfo"

    .line 247
    .line 248
    const-string v9, "Container"

    .line 249
    .line 250
    filled-new-array {v8, v9, v6, v7}, [Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v6

    .line 254
    invoke-direct {v5, v0, v6}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    sput-object v5, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_Tracklist_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 258
    .line 259
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->t()Ljava/util/List;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 268
    .line 269
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor:Lcom/google/protobuf/q$b;

    .line 270
    .line 271
    new-instance v5, Lcom/google/protobuf/I$f;

    .line 272
    .line 273
    const-string v6, "ContainerIndex"

    .line 274
    .line 275
    const-string v7, "ItemIndex"

    .line 276
    .line 277
    filled-new-array {v6, v7}, [Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v6

    .line 281
    invoke-direct {v5, v0, v6}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    sput-object v5, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_Tracklist_IndexPath_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 285
    .line 286
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    const/4 v5, 0x6

    .line 295
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 300
    .line 301
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_descriptor:Lcom/google/protobuf/q$b;

    .line 302
    .line 303
    new-instance v5, Lcom/google/protobuf/I$f;

    .line 304
    .line 305
    const-string v6, "LibraryItemContentReference"

    .line 306
    .line 307
    const-string v7, "StoreContentReference"

    .line 308
    .line 309
    const-string v8, "LibraryAlbumContentReference"

    .line 310
    .line 311
    const-string v9, "LibraryArtistContentReference"

    .line 312
    .line 313
    filled-new-array {v8, v9, v6, v7}, [Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v6

    .line 317
    invoke-direct {v5, v0, v6}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    sput-object v5, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 321
    .line 322
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->t()Ljava/util/List;

    .line 323
    .line 324
    .line 325
    move-result-object v5

    .line 326
    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object v1

    .line 330
    check-cast v1, Lcom/google/protobuf/q$b;

    .line 331
    .line 332
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor:Lcom/google/protobuf/q$b;

    .line 333
    .line 334
    new-instance v5, Lcom/google/protobuf/I$f;

    .line 335
    .line 336
    const-string v6, "AlbumName"

    .line 337
    .line 338
    const-string v7, "RepresentativeItemCloudID"

    .line 339
    .line 340
    const-string v8, "StoreAdamID"

    .line 341
    .line 342
    const-string v9, "PlaybackAuthorizationToken"

    .line 343
    .line 344
    filled-new-array {v6, v7, v8, v9}, [Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v6

    .line 348
    invoke-direct {v5, v1, v6}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 349
    .line 350
    .line 351
    sput-object v5, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 352
    .line 353
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->t()Ljava/util/List;

    .line 354
    .line 355
    .line 356
    move-result-object v1

    .line 357
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 358
    .line 359
    .line 360
    move-result-object v1

    .line 361
    check-cast v1, Lcom/google/protobuf/q$b;

    .line 362
    .line 363
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_descriptor:Lcom/google/protobuf/q$b;

    .line 364
    .line 365
    new-instance v2, Lcom/google/protobuf/I$f;

    .line 366
    .line 367
    const-string v5, "ArtistName"

    .line 368
    .line 369
    filled-new-array {v5, v7, v8, v9}, [Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v5

    .line 373
    invoke-direct {v2, v1, v5}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    sput-object v2, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 377
    .line 378
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->t()Ljava/util/List;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    check-cast v1, Lcom/google/protobuf/q$b;

    .line 387
    .line 388
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor:Lcom/google/protobuf/q$b;

    .line 389
    .line 390
    new-instance v2, Lcom/google/protobuf/I$f;

    .line 391
    .line 392
    const-string v26, "Year"

    .line 393
    .line 394
    const-string v27, "PlaybackAuthorizationToken"

    .line 395
    .line 396
    const-string v9, "AlbumArtistName"

    .line 397
    .line 398
    const-string v10, "AlbumName"

    .line 399
    .line 400
    const-string v11, "ArtistName"

    .line 401
    .line 402
    const-string v12, "ComposerName"

    .line 403
    .line 404
    const-string v13, "ContentType"

    .line 405
    .line 406
    const-string v14, "CopyrightText"

    .line 407
    .line 408
    const-string v15, "AlbumDiscCount"

    .line 409
    .line 410
    const-string v16, "DiscNumber"

    .line 411
    .line 412
    const-string v17, "FileSize"

    .line 413
    .line 414
    const-string v18, "GenreName"

    .line 415
    .line 416
    const-string v19, "IsCompilation"

    .line 417
    .line 418
    const-string v20, "Duration"

    .line 419
    .line 420
    const-string v21, "Title"

    .line 421
    .line 422
    const-string v22, "StoreAdamID"

    .line 423
    .line 424
    const-string v23, "CloudID"

    .line 425
    .line 426
    const-string v24, "AlbumTrackCount"

    .line 427
    .line 428
    const-string v25, "TrackNumber"

    .line 429
    .line 430
    filled-new-array/range {v9 .. v27}, [Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v3

    .line 434
    invoke-direct {v2, v1, v3}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    sput-object v2, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 438
    .line 439
    invoke-virtual {v0}, Lcom/google/protobuf/q$b;->t()Ljava/util/List;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 448
    .line 449
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_descriptor:Lcom/google/protobuf/q$b;

    .line 450
    .line 451
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 452
    .line 453
    filled-new-array {v8}, [Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v2

    .line 457
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 461
    .line 462
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->getDescriptor()Lcom/google/protobuf/q$h;

    .line 463
    .line 464
    .line 465
    move-result-object v0

    .line 466
    invoke-virtual {v0}, Lcom/google/protobuf/q$h;->q()Ljava/util/List;

    .line 467
    .line 468
    .line 469
    move-result-object v0

    .line 470
    const/4 v1, 0x7

    .line 471
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    check-cast v0, Lcom/google/protobuf/q$b;

    .line 476
    .line 477
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioCreationProperties_descriptor:Lcom/google/protobuf/q$b;

    .line 478
    .line 479
    new-instance v1, Lcom/google/protobuf/I$f;

    .line 480
    .line 481
    const-string v8, "PlayActivityQueueGroupingID"

    .line 482
    .line 483
    const-string v9, "PlaybackAuthorizationToken"

    .line 484
    .line 485
    const-string v2, "RadioStationID"

    .line 486
    .line 487
    const-string v3, "RadioStationURLString"

    .line 488
    .line 489
    const-string v4, "SeedContentReference"

    .line 490
    .line 491
    const-string v5, "NowPlayingContentReference"

    .line 492
    .line 493
    const-string v6, "AccountInfo"

    .line 494
    .line 495
    const-string v7, "PlayActivityFeatureName"

    .line 496
    .line 497
    filled-new-array/range {v2 .. v9}, [Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v2

    .line 501
    invoke-direct {v1, v0, v2}, Lcom/google/protobuf/I$f;-><init>(Lcom/google/protobuf/q$b;[Ljava/lang/String;)V

    .line 502
    .line 503
    .line 504
    sput-object v1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->internal_static_PlaybackQueue_RadioCreationProperties_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 505
    .line 506
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getDescriptor()Lcom/google/protobuf/q$h;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->descriptor:Lcom/google/protobuf/q$h;

    .line 2
    .line 3
    return-object v0
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/v;)V
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProto;->registerAllExtensions(Lcom/google/protobuf/x;)V

    return-void
.end method

.method public static registerAllExtensions(Lcom/google/protobuf/x;)V
    .locals 0

    .line 1
    return-void
.end method
