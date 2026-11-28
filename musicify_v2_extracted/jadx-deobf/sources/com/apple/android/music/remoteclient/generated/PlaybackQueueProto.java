package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18017v;
import com.google.protobuf.C18021x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackQueueProto {
    private static C18007q.h descriptor = C18007q.h.m23973s(new String[]{"\n\u0013PlaybackQueue.proto\u0012\rPlaybackQueue\"ù\u0003\n\fDelegateInfo\u0012\u0016\n\u000edelegateInfoID\u0018\u0001 \u0001(\u0003\u0012\u0011\n\taccountID\u0018\u0002 \u0001(\u0004\u0012\f\n\u0004uuid\u0018\u0003 \u0001(\t\u0012\u0012\n\ndeviceGUID\u0018\u0004 \u0001(\t\u0012\u0012\n\ndeviceName\u0018\u0005 \u0001(\t\u0012H\n\u0011systemReleaseType\u0018\u0006 \u0001(\u000e2-.PlaybackQueue.DelegateInfo.SystemReleaseType\u0012\u0018\n\u0010requestUserAgent\u0018\u0007 \u0001(\t\u0012\u0014\n\ftimeZoneName\u0018\b \u0001(\t\u0012\u001f\n\u0017privateListeningEnabled\u0018\t \u0001(\b\u0012L\n\u0013accountCapabilities\u0018\n \u0003(\u000e2/.PlaybackQueue.DelegateInfo.AccountCapabilities\"X\n\u0011SystemReleaseType\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\f\n\bCUSTOMER\u0010\u0001\u0012\u000b\n\u0007CARRIER\u0010\u0002\u0012\r\n\tDEVELOPER\u0010\u0003\u0012\f\n\bINTERNAL\u0010\u0004\"E\n\u0013AccountCapabilities\u0012\b\n\u0004NONE\u0010\u0000\u0012\u0014\n\u0010CATALOG_PLAYBACK\u0010\u0001\u0012\u000e\n\nDELEGATION\u0010\u0002\"é\u0001\n\u0011ItemIdentifierSet\u0012\u0016\n\u000edelegateInfoID\u0018\u0001 \u0001(\u0003\u0012\u0015\n\rcontentItemID\u0018\u0002 \u0001(\t\u0012\u0013\n\u000bstoreAdamID\u0018\u0003 \u0001(\u0003\u0012\u001f\n\u0017storeSubscriptionAdamID\u0018\u0004 \u0001(\u0003\u0012\u000f\n\u0007cloudID\u0018\u0005 \u0001(\u0003\u0012\u0019\n\u0011purchaseHistoryID\u0018\u0006 \u0001(\u0003\u0012\u001f\n\u0017cloudUniversalLibraryID\u0018\u0007 \u0001(\t\u0012\"\n\u001aplaybackAuthorizationToken\u0018\b \u0001(\t\"\u0093\u0002\n\u0004Item\u00120\n\tmediaType\u0018\u0001 \u0001(\u000e2\u001d.PlaybackQueue.Item.MediaType\u00127\n\ridentifierSet\u0018\u0002 \u0001(\u000b2 .PlaybackQueue.ItemIdentifierSet\u0012\u001a\n\u0012excludeFromShuffle\u0018\u0003 \u0001(\b\"\u0083\u0001\n\tMediaType\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\b\n\u0004SONG\u0010\u0001\u0012\u000f\n\u000bMUSIC_VIDEO\u0010\u0002\u0012\u0011\n\rAUDIO_PODCAST\u0010\u0003\u0012\r\n\tAUDIOBOOK\u0010\u0004\u0012\t\n\u0005MOVIE\u0010\u0005\u0012\u000e\n\nTV_EPISODE\u0010\u0006\u0012\u0011\n\rVIDEO_PODCAST\u0010\u0007\"\u008f\u0002\n\u0016ContainerIdentifierSet\u0012\u0016\n\u000edelegateInfoID\u0018\u0001 \u0001(\u0003\u0012\u0013\n\u000bstoreAdamID\u0018\u0002 \u0001(\u0003\u0012\u001d\n\u0015storePlaylistGlobalID\u0018\u0003 \u0001(\t\u0012 \n\u0018storePlaylistVersionHash\u0018\u0004 \u0001(\t\u0012\u000f\n\u0007cloudID\u0018\u0005 \u0001(\u0003\u0012\u0019\n\u0011cloudCollectionID\u0018\u0006 \u0001(\t\u0012\u0016\n\u000eradioStationID\u0018\u0007 \u0001(\t\u0012\u001f\n\u0017cloudUniversalLibraryID\u0018\b \u0001(\t\u0012\"\n\u001aplaybackAuthorizationToken\u0018\t \u0001(\t\"÷\u0002\n\tContainer\u0012=\n\rcontainerType\u0018\u0001 \u0001(\u000e2&.PlaybackQueue.Container.ContainerType\u0012<\n\ridentifierSet\u0018\u0002 \u0001(\u000b2%.PlaybackQueue.ContainerIdentifierSet\u0012!\n\u0004item\u0018\u0003 \u0003(\u000b2\u0013.PlaybackQueue.Item\u0012\u001f\n\u0017playActivityFeatureName\u0018\u0004 \u0001(\t\u0012#\n\u001bplayActivityQueueGroupingID\u0018\u0005 \u0001(\t\"\u0083\u0001\n\rContainerType\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\t\n\u0005ALBUM\u0010\u0001\u0012\n\n\u0006ARTIST\u0010\u0002\u0012\t\n\u0005GENRE\u0010\u0003\u0012\f\n\bCOMPOSER\u0010\u0004\u0012\f\n\bPLAYLIST\u0010\u0005\u0012\b\n\u0004SHOW\u0010\u0006\u0012\n\n\u0006SEASON\u0010\u0007\u0012\u0011\n\rRADIO_STATION\u0010\b\"Ä\u0002\n\tTracklist\u00120\n\u000baccountInfo\u0018\u0001 \u0003(\u000b2\u001b.PlaybackQueue.DelegateInfo\u0012+\n\tcontainer\u0018\u0002 \u0003(\u000b2\u0018.PlaybackQueue.Container\u0012A\n\u0015startingItemIndexPath\u0018\u0003 \u0001(\u000b2\".PlaybackQueue.Tracklist.IndexPath\u00129\n\u000bshuffleMode\u0018\u0004 \u0001(\u000e2$.PlaybackQueue.Tracklist.ShuffleMode\u001a6\n\tIndexPath\u0012\u0016\n\u000econtainerIndex\u0018\u0001 \u0001(\u0003\u0012\u0011\n\titemIndex\u0018\u0002 \u0001(\u0003\"\"\n\u000bShuffleMode\u0012\b\n\u0004NONE\u0010\u0000\u0012\t\n\u0005SONGS\u0010\u0001\"Û\n\n\u0015RadioContentReference\u0012g\n\u001clibraryAlbumContentReference\u0018\u0001 \u0001(\u000b2A.PlaybackQueue.RadioContentReference.LibraryAlbumContentReference\u0012i\n\u001dlibraryArtistContentReference\u0018\u0002 \u0001(\u000b2B.PlaybackQueue.RadioContentReference.LibraryArtistContentReference\u0012e\n\u001blibraryItemContentReference\u0018\u0003 \u0001(\u000b2@.PlaybackQueue.RadioContentReference.LibraryItemContentReference\u0012Y\n\u0015storeContentReference\u0018\u0004 \u0001(\u000b2:.PlaybackQueue.RadioContentReference.StoreContentReference\u001a\u008d\u0001\n\u001cLibraryAlbumContentReference\u0012\u0011\n\talbumName\u0018\u0001 \u0001(\t\u0012!\n\u0019representativeItemCloudID\u0018\u0002 \u0001(\u0003\u0012\u0013\n\u000bstoreAdamID\u0018\u0003 \u0001(\u0003\u0012\"\n\u001aplaybackAuthorizationToken\u0018\u0004 \u0001(\t\u001a\u008f\u0001\n\u001dLibraryArtistContentReference\u0012\u0012\n\nartistName\u0018\u0001 \u0001(\t\u0012!\n\u0019representativeItemCloudID\u0018\u0002 \u0001(\u0003\u0012\u0013\n\u000bstoreAdamID\u0018\u0003 \u0001(\u0003\u0012\"\n\u001aplaybackAuthorizationToken\u0018\u0004 \u0001(\t\u001aÛ\u0004\n\u001bLibraryItemContentReference\u0012\u0017\n\u000falbumArtistName\u0018\u0001 \u0001(\t\u0012\u0011\n\talbumName\u0018\u0002 \u0001(\t\u0012\u0012\n\nartistName\u0018\u0003 \u0001(\t\u0012\u0014\n\fcomposerName\u0018\u0004 \u0001(\t\u0012a\n\u000bcontentType\u0018\u0005 \u0001(\u000e2L.PlaybackQueue.RadioContentReference.LibraryItemContentReference.ContentType\u0012\u0015\n\rcopyrightText\u0018\u0006 \u0001(\t\u0012\u0016\n\u000ealbumDiscCount\u0018\u0007 \u0001(\u0005\u0012\u0012\n\ndiscNumber\u0018\b \u0001(\u0005\u0012\u0010\n\bfileSize\u0018\t \u0001(\u0001\u0012\u0011\n\tgenreName\u0018\n \u0001(\t\u0012\u0015\n\risCompilation\u0018\u000b \u0001(\b\u0012\u0010\n\bduration\u0018\f \u0001(\u0001\u0012\r\n\u0005title\u0018\r \u0001(\t\u0012\u0013\n\u000bstoreAdamID\u0018\u000e \u0001(\u0003\u0012\u000f\n\u0007cloudID\u0018\u0010 \u0001(\u0003\u0012\u0017\n\u000falbumTrackCount\u0018\u0011 \u0001(\u0005\u0012\u0013\n\u000btrackNumber\u0018\u0012 \u0001(\u0005\u0012\f\n\u0004year\u0018\u0013 \u0001(\u0005\u0012\"\n\u001aplaybackAuthorizationToken\u0018\u0014 \u0001(\t\"]\n\u000bContentType\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\b\n\u0004SONG\u0010\u0001\u0012\u000f\n\u000bMUSIC_VIDEO\u0010\u0002\u0012\u0012\n\u000eUPLOADED_AUDIO\u0010\u0003\u0012\u0012\n\u000eUPLOADED_VIDEO\u0010\u0004\u001a,\n\u0015StoreContentReference\u0012\u0013\n\u000bstoreAdamID\u0018\u0001 \u0001(\u0003\"ú\u0002\n\u0017RadioCreationProperties\u0012\u0016\n\u000eradioStationID\u0018\u0001 \u0001(\t\u0012\u001d\n\u0015radioStationURLString\u0018\u0002 \u0001(\t\u0012B\n\u0014seedContentReference\u0018\u0003 \u0001(\u000b2$.PlaybackQueue.RadioContentReference\u0012H\n\u001anowPlayingContentReference\u0018\u0004 \u0001(\u000b2$.PlaybackQueue.RadioContentReference\u00120\n\u000baccountInfo\u0018\u0005 \u0001(\u000b2\u001b.PlaybackQueue.DelegateInfo\u0012\u001f\n\u0017playActivityFeatureName\u0018\u0006 \u0001(\t\u0012#\n\u001bplayActivityQueueGroupingID\u0018\u0007 \u0001(\t\u0012\"\n\u001aplaybackAuthorizationToken\u0018\b \u0001(\tBF\n.com.apple.android.music.remoteclient.generatedB\u0012PlaybackQueueProtoP\u0001"}, new C18007q.h[0]);
    static final C18007q.b internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_ContainerIdentifierSet_fieldAccessorTable */
    static final AbstractC17945I.f f49677x3d7033fc;
    static final C18007q.b internal_static_PlaybackQueue_Container_descriptor;
    static final AbstractC17945I.f internal_static_PlaybackQueue_Container_fieldAccessorTable;
    static final C18007q.b internal_static_PlaybackQueue_DelegateInfo_descriptor;
    static final AbstractC17945I.f internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable;
    static final C18007q.b internal_static_PlaybackQueue_ItemIdentifierSet_descriptor;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_ItemIdentifierSet_fieldAccessorTable */
    static final AbstractC17945I.f f49678x3047febe;
    static final C18007q.b internal_static_PlaybackQueue_Item_descriptor;
    static final AbstractC17945I.f internal_static_PlaybackQueue_Item_fieldAccessorTable;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_descriptor */
    static final C18007q.b f49679x919fdfde;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_RadioContentReference_LibraryAlbumContentReference_fieldAccessorTable */
    static final AbstractC17945I.f f49680xd618485c;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_descriptor */
    static final C18007q.b f49681x89a42884;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_RadioContentReference_LibraryArtistContentReference_fieldAccessorTable */
    static final AbstractC17945I.f f49682xedb48b02;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_descriptor */
    static final C18007q.b f49683x880d94f8;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_RadioContentReference_LibraryItemContentReference_fieldAccessorTable */
    static final AbstractC17945I.f f49684x80f44376;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_descriptor */
    static final C18007q.b f49685x8fa2a25;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_RadioContentReference_StoreContentReference_fieldAccessorTable */
    static final AbstractC17945I.f f49686x3a835ba3;
    static final C18007q.b internal_static_PlaybackQueue_RadioContentReference_descriptor;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_RadioContentReference_fieldAccessorTable */
    static final AbstractC17945I.f f49687x56e07917;
    static final C18007q.b internal_static_PlaybackQueue_RadioCreationProperties_descriptor;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_RadioCreationProperties_fieldAccessorTable */
    static final AbstractC17945I.f f49688x84f0d737;
    static final C18007q.b internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor;

    /* JADX INFO: renamed from: internal_static_PlaybackQueue_Tracklist_IndexPath_fieldAccessorTable */
    static final AbstractC17945I.f f49689x6165e7e3;
    static final C18007q.b internal_static_PlaybackQueue_Tracklist_descriptor;
    static final AbstractC17945I.f internal_static_PlaybackQueue_Tracklist_fieldAccessorTable;

    static {
        C18007q.b bVar = getDescriptor().m23975q().get(0);
        internal_static_PlaybackQueue_DelegateInfo_descriptor = bVar;
        internal_static_PlaybackQueue_DelegateInfo_fieldAccessorTable = new AbstractC17945I.f(bVar, new String[]{"DelegateInfoID", "AccountID", "Uuid", "DeviceGUID", "DeviceName", "SystemReleaseType", "RequestUserAgent", "TimeZoneName", "PrivateListeningEnabled", "AccountCapabilities"});
        C18007q.b bVar2 = getDescriptor().m23975q().get(1);
        internal_static_PlaybackQueue_ItemIdentifierSet_descriptor = bVar2;
        f49678x3047febe = new AbstractC17945I.f(bVar2, new String[]{"DelegateInfoID", "ContentItemID", "StoreAdamID", "StoreSubscriptionAdamID", "CloudID", "PurchaseHistoryID", "CloudUniversalLibraryID", "PlaybackAuthorizationToken"});
        C18007q.b bVar3 = getDescriptor().m23975q().get(2);
        internal_static_PlaybackQueue_Item_descriptor = bVar3;
        internal_static_PlaybackQueue_Item_fieldAccessorTable = new AbstractC17945I.f(bVar3, new String[]{"MediaType", "IdentifierSet", "ExcludeFromShuffle"});
        C18007q.b bVar4 = getDescriptor().m23975q().get(3);
        internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor = bVar4;
        f49677x3d7033fc = new AbstractC17945I.f(bVar4, new String[]{"DelegateInfoID", "StoreAdamID", "StorePlaylistGlobalID", "StorePlaylistVersionHash", "CloudID", "CloudCollectionID", "RadioStationID", "CloudUniversalLibraryID", "PlaybackAuthorizationToken"});
        C18007q.b bVar5 = getDescriptor().m23975q().get(4);
        internal_static_PlaybackQueue_Container_descriptor = bVar5;
        internal_static_PlaybackQueue_Container_fieldAccessorTable = new AbstractC17945I.f(bVar5, new String[]{"ContainerType", "IdentifierSet", "Item", "PlayActivityFeatureName", "PlayActivityQueueGroupingID"});
        C18007q.b bVar6 = getDescriptor().m23975q().get(5);
        internal_static_PlaybackQueue_Tracklist_descriptor = bVar6;
        internal_static_PlaybackQueue_Tracklist_fieldAccessorTable = new AbstractC17945I.f(bVar6, new String[]{"AccountInfo", "Container", "StartingItemIndexPath", "ShuffleMode"});
        C18007q.b bVar7 = bVar6.m23949t().get(0);
        internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor = bVar7;
        f49689x6165e7e3 = new AbstractC17945I.f(bVar7, new String[]{"ContainerIndex", "ItemIndex"});
        C18007q.b bVar8 = getDescriptor().m23975q().get(6);
        internal_static_PlaybackQueue_RadioContentReference_descriptor = bVar8;
        f49687x56e07917 = new AbstractC17945I.f(bVar8, new String[]{"LibraryAlbumContentReference", "LibraryArtistContentReference", "LibraryItemContentReference", "StoreContentReference"});
        C18007q.b bVar9 = bVar8.m23949t().get(0);
        f49679x919fdfde = bVar9;
        f49680xd618485c = new AbstractC17945I.f(bVar9, new String[]{"AlbumName", "RepresentativeItemCloudID", "StoreAdamID", "PlaybackAuthorizationToken"});
        C18007q.b bVar10 = bVar8.m23949t().get(1);
        f49681x89a42884 = bVar10;
        f49682xedb48b02 = new AbstractC17945I.f(bVar10, new String[]{"ArtistName", "RepresentativeItemCloudID", "StoreAdamID", "PlaybackAuthorizationToken"});
        C18007q.b bVar11 = bVar8.m23949t().get(2);
        f49683x880d94f8 = bVar11;
        f49684x80f44376 = new AbstractC17945I.f(bVar11, new String[]{"AlbumArtistName", "AlbumName", "ArtistName", "ComposerName", "ContentType", "CopyrightText", "AlbumDiscCount", "DiscNumber", "FileSize", "GenreName", "IsCompilation", "Duration", "Title", "StoreAdamID", "CloudID", "AlbumTrackCount", "TrackNumber", "Year", "PlaybackAuthorizationToken"});
        C18007q.b bVar12 = bVar8.m23949t().get(3);
        f49685x8fa2a25 = bVar12;
        f49686x3a835ba3 = new AbstractC17945I.f(bVar12, new String[]{"StoreAdamID"});
        C18007q.b bVar13 = getDescriptor().m23975q().get(7);
        internal_static_PlaybackQueue_RadioCreationProperties_descriptor = bVar13;
        f49688x84f0d737 = new AbstractC17945I.f(bVar13, new String[]{"RadioStationID", "RadioStationURLString", "SeedContentReference", "NowPlayingContentReference", "AccountInfo", "PlayActivityFeatureName", "PlayActivityQueueGroupingID", "PlaybackAuthorizationToken"});
    }

    private PlaybackQueueProto() {
    }

    public static C18007q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(C18021x c18021x) {
    }

    public static void registerAllExtensions(C18017v c18017v) {
        registerAllExtensions((C18021x) c18017v);
    }
}
