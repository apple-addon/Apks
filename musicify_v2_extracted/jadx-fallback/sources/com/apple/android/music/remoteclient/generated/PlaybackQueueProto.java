package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackQueueProto {
    private static com.google.protobuf.C4908q.h descriptor;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_ContainerIdentifierSet_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_Container_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_Container_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_DelegateInfo_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_ItemIdentifierSet_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_ItemIdentifierSet_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_Item_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_Item_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_RadioContentReference_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_RadioContentReference_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_RadioCreationProperties_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_RadioCreationProperties_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_Tracklist_IndexPath_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_PlaybackQueue_Tracklist_descriptor = null;
    static final com.google.protobuf.I.f internal_static_PlaybackQueue_Tracklist_fieldAccessorTable = null;

    static {
            java.lang.String r0 = "\n\u0013PlaybackQueue.proto\u0012\rPlaybackQueue\"ù\u0003\n\fDelegateInfo\u0012\u0016\n\u000edelegateInfoID\u0018\u0001 \u0001(\u0003\u0012\u0011\n\taccountID\u0018\u0002 \u0001(\u0004\u0012\f\n\u0004uuid\u0018\u0003 \u0001(\t\u0012\u0012\n\ndeviceGUID\u0018\u0004 \u0001(\t\u0012\u0012\n\ndeviceName\u0018\u0005 \u0001(\t\u0012H\n\u0011systemReleaseType\u0018\u0006 \u0001(\u000e2-.PlaybackQueue.DelegateInfo.SystemReleaseType\u0012\u0018\n\u0010requestUserAgent\u0018\u0007 \u0001(\t\u0012\u0014\n\ftimeZoneName\u0018\b \u0001(\t\u0012\u001f\n\u0017privateListeningEnabled\u0018\t \u0001(\b\u0012L\n\u0013accountCapabilities\u0018\n \u0003(\u000e2/.PlaybackQueue.DelegateInfo.AccountCapabilities\"X\n\u0011SystemReleaseType\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\f\n\bCUSTOMER\u0010\u0001\u0012\u000b\n\u0007CARRIER\u0010\u0002\u0012\r\n\tDEVELOPER\u0010\u0003\u0012\f\n\bINTERNAL\u0010\u0004\"E\n\u0013AccountCapabilities\u0012\b\n\u0004NONE\u0010\u0000\u0012\u0014\n\u0010CATALOG_PLAYBACK\u0010\u0001\u0012\u000e\n\nDELEGATION\u0010\u0002\"é\u0001\n\u0011ItemIdentifierSet\u0012\u0016\n\u000edelegateInfoID\u0018\u0001 \u0001(\u0003\u0012\u0015\n\rcontentItemID\u0018\u0002 \u0001(\t\u0012\u0013\n\u000bstoreAdamID\u0018\u0003 \u0001(\u0003\u0012\u001f\n\u0017storeSubscriptionAdamID\u0018\u0004 \u0001(\u0003\u0012\u000f\n\u0007cloudID\u0018\u0005 \u0001(\u0003\u0012\u0019\n\u0011purchaseHistoryID\u0018\u0006 \u0001(\u0003\u0012\u001f\n\u0017cloudUniversalLibraryID\u0018\u0007 \u0001(\t\u0012\"\n\u001aplaybackAuthorizationToken\u0018\b \u0001(\t\"\u0093\u0002\n\u0004Item\u00120\n\tmediaType\u0018\u0001 \u0001(\u000e2\u001d.PlaybackQueue.Item.MediaType\u00127\n\ridentifierSet\u0018\u0002 \u0001(\u000b2 .PlaybackQueue.ItemIdentifierSet\u0012\u001a\n\u0012excludeFromShuffle\u0018\u0003 \u0001(\b\"\u0083\u0001\n\tMediaType\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\b\n\u0004SONG\u0010\u0001\u0012\u000f\n\u000bMUSIC_VIDEO\u0010\u0002\u0012\u0011\n\rAUDIO_PODCAST\u0010\u0003\u0012\r\n\tAUDIOBOOK\u0010\u0004\u0012\t\n\u0005MOVIE\u0010\u0005\u0012\u000e\n\nTV_EPISODE\u0010\u0006\u0012\u0011\n\rVIDEO_PODCAST\u0010\u0007\"\u008f\u0002\n\u0016ContainerIdentifierSet\u0012\u0016\n\u000edelegateInfoID\u0018\u0001 \u0001(\u0003\u0012\u0013\n\u000bstoreAdamID\u0018\u0002 \u0001(\u0003\u0012\u001d\n\u0015storePlaylistGlobalID\u0018\u0003 \u0001(\t\u0012 \n\u0018storePlaylistVersionHash\u0018\u0004 \u0001(\t\u0012\u000f\n\u0007cloudID\u0018\u0005 \u0001(\u0003\u0012\u0019\n\u0011cloudCollectionID\u0018\u0006 \u0001(\t\u0012\u0016\n\u000eradioStationID\u0018\u0007 \u0001(\t\u0012\u001f\n\u0017cloudUniversalLibraryID\u0018\b \u0001(\t\u0012\"\n\u001aplaybackAuthorizationToken\u0018\t \u0001(\t\"÷\u0002\n\tContainer\u0012=\n\rcontainerType\u0018\u0001 \u0001(\u000e2&.PlaybackQueue.Container.ContainerType\u0012<\n\ridentifierSet\u0018\u0002 \u0001(\u000b2%.PlaybackQueue.ContainerIdentifierSet\u0012!\n\u0004item\u0018\u0003 \u0003(\u000b2\u0013.PlaybackQueue.Item\u0012\u001f\n\u0017playActivityFeatureName\u0018\u0004 \u0001(\t\u0012#\n\u001bplayActivityQueueGroupingID\u0018\u0005 \u0001(\t\"\u0083\u0001\n\rContainerType\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\t\n\u0005ALBUM\u0010\u0001\u0012\n\n\u0006ARTIST\u0010\u0002\u0012\t\n\u0005GENRE\u0010\u0003\u0012\f\n\bCOMPOSER\u0010\u0004\u0012\f\n\bPLAYLIST\u0010\u0005\u0012\b\n\u0004SHOW\u0010\u0006\u0012\n\n\u0006SEASON\u0010\u0007\u0012\u0011\n\rRADIO_STATION\u0010\b\"Ä\u0002\n\tTracklist\u00120\n\u000baccountInfo\u0018\u0001 \u0003(\u000b2\u001b.PlaybackQueue.DelegateInfo\u0012+\n\tcontainer\u0018\u0002 \u0003(\u000b2\u0018.PlaybackQueue.Container\u0012A\n\u0015startingItemIndexPath\u0018\u0003 \u0001(\u000b2\".PlaybackQueue.Tracklist.IndexPath\u00129\n\u000bshuffleMode\u0018\u0004 \u0001(\u000e2$.PlaybackQueue.Tracklist.ShuffleMode\u001a6\n\tIndexPath\u0012\u0016\n\u000econtainerIndex\u0018\u0001 \u0001(\u0003\u0012\u0011\n\titemIndex\u0018\u0002 \u0001(\u0003\"\"\n\u000bShuffleMode\u0012\b\n\u0004NONE\u0010\u0000\u0012\t\n\u0005SONGS\u0010\u0001\"Û\n\n\u0015RadioContentReference\u0012g\n\u001clibraryAlbumContentReference\u0018\u0001 \u0001(\u000b2A.PlaybackQueue.RadioContentReference.LibraryAlbumContentReference\u0012i\n\u001dlibraryArtistContentReference\u0018\u0002 \u0001(\u000b2B.PlaybackQueue.RadioContentReference.LibraryArtistContentReference\u0012e\n\u001blibraryItemContentReference\u0018\u0003 \u0001(\u000b2@.PlaybackQueue.RadioContentReference.LibraryItemContentReference\u0012Y\n\u0015storeContentReference\u0018\u0004 \u0001(\u000b2:.PlaybackQueue.RadioContentReference.StoreContentReference\u001a\u008d\u0001\n\u001cLibraryAlbumContentReference\u0012\u0011\n\talbumName\u0018\u0001 \u0001(\t\u0012!\n\u0019representativeItemCloudID\u0018\u0002 \u0001(\u0003\u0012\u0013\n\u000bstoreAdamID\u0018\u0003 \u0001(\u0003\u0012\"\n\u001aplaybackAuthorizationToken\u0018\u0004 \u0001(\t\u001a\u008f\u0001\n\u001dLibraryArtistContentReference\u0012\u0012\n\nartistName\u0018\u0001 \u0001(\t\u0012!\n\u0019representativeItemCloudID\u0018\u0002 \u0001(\u0003\u0012\u0013\n\u000bstoreAdamID\u0018\u0003 \u0001(\u0003\u0012\"\n\u001aplaybackAuthorizationToken\u0018\u0004 \u0001(\t\u001aÛ\u0004\n\u001bLibraryItemContentReference\u0012\u0017\n\u000falbumArtistName\u0018\u0001 \u0001(\t\u0012\u0011\n\talbumName\u0018\u0002 \u0001(\t\u0012\u0012\n\nartistName\u0018\u0003 \u0001(\t\u0012\u0014\n\fcomposerName\u0018\u0004 \u0001(\t\u0012a\n\u000bcontentType\u0018\u0005 \u0001(\u000e2L.PlaybackQueue.RadioContentReference.LibraryItemContentReference.ContentType\u0012\u0015\n\rcopyrightText\u0018\u0006 \u0001(\t\u0012\u0016\n\u000ealbumDiscCount\u0018\u0007 \u0001(\u0005\u0012\u0012\n\ndiscNumber\u0018\b \u0001(\u0005\u0012\u0010\n\bfileSize\u0018\t \u0001(\u0001\u0012\u0011\n\tgenreName\u0018\n \u0001(\t\u0012\u0015\n\risCompilation\u0018\u000b \u0001(\b\u0012\u0010\n\bduration\u0018\f \u0001(\u0001\u0012\r\n\u0005title\u0018\r \u0001(\t\u0012\u0013\n\u000bstoreAdamID\u0018\u000e \u0001(\u0003\u0012\u000f\n\u0007cloudID\u0018\u0010 \u0001(\u0003\u0012\u0017\n\u000falbumTrackCount\u0018\u0011 \u0001(\u0005\u0012\u0013\n\u000btrackNumber\u0018\u0012 \u0001(\u0005\u0012\f\n\u0004year\u0018\u0013 \u0001(\u0005\u0012\"\n\u001aplaybackAuthorizationToken\u0018\u0014 \u0001(\t\"]\n\u000bContentType\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\b\n\u0004SONG\u0010\u0001\u0012\u000f\n\u000bMUSIC_VIDEO\u0010\u0002\u0012\u0012\n\u000eUPLOADED_AUDIO\u0010\u0003\u0012\u0012\n\u000eUPLOADED_VIDEO\u0010\u0004\u001a,\n\u0015StoreContentReference\u0012\u0013\n\u000bstoreAdamID\u0018\u0001 \u0001(\u0003\"ú\u0002\n\u0017RadioCreationProperties\u0012\u0016\n\u000eradioStationID\u0018\u0001 \u0001(\t\u0012\u001d\n\u0015radioStationURLString\u0018\u0002 \u0001(\t\u0012B\n\u0014seedContentReference\u0018\u0003 \u0001(\u000b2$.PlaybackQueue.RadioContentReference\u0012H\n\u001anowPlayingContentReference\u0018\u0004 \u0001(\u000b2$.PlaybackQueue.RadioContentReference\u00120\n\u000baccountInfo\u0018\u0005 \u0001(\u000b2\u001b.PlaybackQueue.DelegateInfo\u0012\u001f\n\u0017playActivityFeatureName\u0018\u0006 \u0001(\t\u0012#\n\u001bplayActivityQueueGroupingID\u0018\u0007 \u0001(\t\u0012\"\n\u001aplaybackAuthorizationToken\u0018\b \u0001(\tBF\n.com.apple.android.music.remoteclient.generatedB\u0012PlaybackQueueProtoP\u0001"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 0
            com.google.protobuf.q$h[] r2 = new com.google.protobuf.C4908q.h[r1]
            com.google.protobuf.q$h r0 = com.google.protobuf.C4908q.h.s(r0, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.descriptor = r0
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_descriptor = r0
            com.google.protobuf.I$f r2 = new com.google.protobuf.I$f
            java.lang.String r11 = "PrivateListeningEnabled"
            java.lang.String r12 = "AccountCapabilities"
            java.lang.String r3 = "DelegateInfoID"
            java.lang.String r4 = "AccountID"
            java.lang.String r5 = "Uuid"
            java.lang.String r6 = "DeviceGUID"
            java.lang.String r7 = "DeviceName"
            java.lang.String r8 = "SystemReleaseType"
            java.lang.String r9 = "RequestUserAgent"
            java.lang.String r10 = "TimeZoneName"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
            r2.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable = r2
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r2 = 1
            java.lang.Object r0 = r0.get(r2)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_ItemIdentifierSet_descriptor = r0
            com.google.protobuf.I$f r3 = new com.google.protobuf.I$f
            java.lang.String r10 = "CloudUniversalLibraryID"
            java.lang.String r11 = "PlaybackAuthorizationToken"
            java.lang.String r4 = "DelegateInfoID"
            java.lang.String r5 = "ContentItemID"
            java.lang.String r6 = "StoreAdamID"
            java.lang.String r7 = "StoreSubscriptionAdamID"
            java.lang.String r8 = "CloudID"
            java.lang.String r9 = "PurchaseHistoryID"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11}
            r3.<init>(r0, r4)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_ItemIdentifierSet_fieldAccessorTable = r3
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r3 = 2
            java.lang.Object r0 = r0.get(r3)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Item_descriptor = r0
            com.google.protobuf.I$f r4 = new com.google.protobuf.I$f
            java.lang.String r5 = "ExcludeFromShuffle"
            java.lang.String r6 = "MediaType"
            java.lang.String r7 = "IdentifierSet"
            java.lang.String[] r5 = new java.lang.String[]{r6, r7, r5}
            r4.<init>(r0, r5)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Item_fieldAccessorTable = r4
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r4 = 3
            java.lang.Object r0 = r0.get(r4)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor = r0
            com.google.protobuf.I$f r5 = new com.google.protobuf.I$f
            java.lang.String r15 = "CloudUniversalLibraryID"
            java.lang.String r16 = "PlaybackAuthorizationToken"
            java.lang.String r8 = "DelegateInfoID"
            java.lang.String r9 = "StoreAdamID"
            java.lang.String r10 = "StorePlaylistGlobalID"
            java.lang.String r11 = "StorePlaylistVersionHash"
            java.lang.String r12 = "CloudID"
            java.lang.String r13 = "CloudCollectionID"
            java.lang.String r14 = "RadioStationID"
            java.lang.String[] r6 = new java.lang.String[]{r8, r9, r10, r11, r12, r13, r14, r15, r16}
            r5.<init>(r0, r6)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_fieldAccessorTable = r5
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r5 = 4
            java.lang.Object r0 = r0.get(r5)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Container_descriptor = r0
            com.google.protobuf.I$f r5 = new com.google.protobuf.I$f
            java.lang.String r6 = "PlayActivityFeatureName"
            java.lang.String r8 = "PlayActivityQueueGroupingID"
            java.lang.String r9 = "ContainerType"
            java.lang.String r10 = "Item"
            java.lang.String[] r6 = new java.lang.String[]{r9, r7, r10, r6, r8}
            r5.<init>(r0, r6)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Container_fieldAccessorTable = r5
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r5 = 5
            java.lang.Object r0 = r0.get(r5)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_descriptor = r0
            com.google.protobuf.I$f r5 = new com.google.protobuf.I$f
            java.lang.String r6 = "StartingItemIndexPath"
            java.lang.String r7 = "ShuffleMode"
            java.lang.String r8 = "AccountInfo"
            java.lang.String r9 = "Container"
            java.lang.String[] r6 = new java.lang.String[]{r8, r9, r6, r7}
            r5.<init>(r0, r6)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_fieldAccessorTable = r5
            java.util.List r0 = r0.t()
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor = r0
            com.google.protobuf.I$f r5 = new com.google.protobuf.I$f
            java.lang.String r6 = "ContainerIndex"
            java.lang.String r7 = "ItemIndex"
            java.lang.String[] r6 = new java.lang.String[]{r6, r7}
            r5.<init>(r0, r6)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_fieldAccessorTable = r5
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r5 = 6
            java.lang.Object r0 = r0.get(r5)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_descriptor = r0
            com.google.protobuf.I$f r5 = new com.google.protobuf.I$f
            java.lang.String r6 = "LibraryItemContentReference"
            java.lang.String r7 = "StoreContentReference"
            java.lang.String r8 = "LibraryAlbumContentReference"
            java.lang.String r9 = "LibraryArtistContentReference"
            java.lang.String[] r6 = new java.lang.String[]{r8, r9, r6, r7}
            r5.<init>(r0, r6)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_fieldAccessorTable = r5
            java.util.List r5 = r0.t()
            java.lang.Object r1 = r5.get(r1)
            com.google.protobuf.q$b r1 = (com.google.protobuf.C4908q.b) r1
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor = r1
            com.google.protobuf.I$f r5 = new com.google.protobuf.I$f
            java.lang.String r6 = "AlbumName"
            java.lang.String r7 = "RepresentativeItemCloudID"
            java.lang.String r8 = "StoreAdamID"
            java.lang.String r9 = "PlaybackAuthorizationToken"
            java.lang.String[] r6 = new java.lang.String[]{r6, r7, r8, r9}
            r5.<init>(r1, r6)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_fieldAccessorTable = r5
            java.util.List r1 = r0.t()
            java.lang.Object r1 = r1.get(r2)
            com.google.protobuf.q$b r1 = (com.google.protobuf.C4908q.b) r1
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_descriptor = r1
            com.google.protobuf.I$f r2 = new com.google.protobuf.I$f
            java.lang.String r5 = "ArtistName"
            java.lang.String[] r5 = new java.lang.String[]{r5, r7, r8, r9}
            r2.<init>(r1, r5)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_fieldAccessorTable = r2
            java.util.List r1 = r0.t()
            java.lang.Object r1 = r1.get(r3)
            com.google.protobuf.q$b r1 = (com.google.protobuf.C4908q.b) r1
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor = r1
            com.google.protobuf.I$f r2 = new com.google.protobuf.I$f
            java.lang.String r26 = "Year"
            java.lang.String r27 = "PlaybackAuthorizationToken"
            java.lang.String r9 = "AlbumArtistName"
            java.lang.String r10 = "AlbumName"
            java.lang.String r11 = "ArtistName"
            java.lang.String r12 = "ComposerName"
            java.lang.String r13 = "ContentType"
            java.lang.String r14 = "CopyrightText"
            java.lang.String r15 = "AlbumDiscCount"
            java.lang.String r16 = "DiscNumber"
            java.lang.String r17 = "FileSize"
            java.lang.String r18 = "GenreName"
            java.lang.String r19 = "IsCompilation"
            java.lang.String r20 = "Duration"
            java.lang.String r21 = "Title"
            java.lang.String r22 = "StoreAdamID"
            java.lang.String r23 = "CloudID"
            java.lang.String r24 = "AlbumTrackCount"
            java.lang.String r25 = "TrackNumber"
            java.lang.String[] r3 = new java.lang.String[]{r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27}
            r2.<init>(r1, r3)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_fieldAccessorTable = r2
            java.util.List r0 = r0.t()
            java.lang.Object r0 = r0.get(r4)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String[] r2 = new java.lang.String[]{r8}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 7
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r8 = "PlayActivityQueueGroupingID"
            java.lang.String r9 = "PlaybackAuthorizationToken"
            java.lang.String r2 = "RadioStationID"
            java.lang.String r3 = "RadioStationURLString"
            java.lang.String r4 = "SeedContentReference"
            java.lang.String r5 = "NowPlayingContentReference"
            java.lang.String r6 = "AccountInfo"
            java.lang.String r7 = "PlayActivityFeatureName"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProto.internal_static_PlaybackQueue_RadioCreationProperties_fieldAccessorTable = r1
            return
    }

    private PlaybackQueueProto() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.protobuf.C4908q.h getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProto.descriptor
            return r0
    }

    public static void registerAllExtensions(com.google.protobuf.C4917v r0) {
            registerAllExtensions(r0)
            return
    }

    public static void registerAllExtensions(com.google.protobuf.C4919x r0) {
            return
    }
}
