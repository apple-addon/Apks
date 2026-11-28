package com.apple.android.medialibrary.javanative.medialibrary.library;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.AddToLibraryCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.ApproveCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.ChangeCollaborationInviteTypeCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.CloudServiceNotificationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.ContextCheckCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.EndCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.InitializeLibraryErrorCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.JoinCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.LeaveCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.PublishPlaylistCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.RemoveCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.ResetCollaborationInviteUrlCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.StartCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.PlaylistsVisibleStateUpdates;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistUpdateResult;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVEntitiesQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSAccountJNIConnectorKotlin;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSBagJNIConnectorKotlin;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSLookupJNIConnectorKotlin;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSNetworkJNIConnectorKotlin;
import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVInitialLibraryRevisionStepsStatusNative;
import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVPersonNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.ArtworkTokenQueryResultsNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.mediaservices.javanative.common.StringVector;
import com.apple.android.mediaservices.javanative.content.ContentBundle;
import com.apple.android.mediaservices.javanative.utils.SVErrorReporter;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVMediaLibrary.h", "SVMediaLibraryImpl.hpp"}, link = {"androidappmusic"})
@Namespace("")
public class SVMediaLibrary {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVMediaLibrary"})
    public static class SVMediaLibraryNative extends Pointer {
        @ByVal
        @Name({"std::make_shared<SVMediaLibraryImpl>"})
        @Namespace("")
        public static native SVMediaLibraryPtr createLibrary(@ByRef @Const ContentBundle.ContentBundlePtr contentBundlePtr, @ByRef @Const RequestContextKotlin.RequestContextKotlinPtr requestContextKotlinPtr, @ByVal CloudServiceNotificationCallback cloudServiceNotificationCallback, @ByVal DownloaderServiceCallback downloaderServiceCallback, @ByVal LibraryEntityChangedCallback libraryEntityChangedCallback, @ByVal SSNetworkJNIConnectorKotlin sSNetworkJNIConnectorKotlin, @ByVal SSBagJNIConnectorKotlin sSBagJNIConnectorKotlin, @ByVal SSAccountJNIConnectorKotlin sSAccountJNIConnectorKotlin, @ByVal SSLookupJNIConnectorKotlin sSLookupJNIConnectorKotlin);

        @ByVal
        @Name({"std::make_shared<SVMediaLibraryImpl>"})
        @Namespace("")
        public static native SVMediaLibraryPtr createLibrary(@ByRef @Const ContentBundle.ContentBundlePtr contentBundlePtr, @ByRef @Const RequestContextKotlin.RequestContextKotlinPtr requestContextKotlinPtr, @StdString String str, boolean z10, @ByVal CloudServiceNotificationCallback cloudServiceNotificationCallback, @ByRef @Const SVErrorReporter.SVErrorReporterPtr sVErrorReporterPtr, @ByVal DownloaderServiceCallback downloaderServiceCallback, @ByVal LibraryEntityChangedCallback libraryEntityChangedCallback, @ByVal SSNetworkJNIConnectorKotlin sSNetworkJNIConnectorKotlin, @ByVal SSBagJNIConnectorKotlin sSBagJNIConnectorKotlin, @ByVal SSAccountJNIConnectorKotlin sSAccountJNIConnectorKotlin, @ByVal SSLookupJNIConnectorKotlin sSLookupJNIConnectorKotlin);

        @ByVal
        public native MediaErr.MediaError addArtworkRecipeToPlaylist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @StdString String str, boolean z10);

        @ByVal
        public native MediaErr.MediaError addArtworkURLToPlaylist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @StdString String str);

        @ByVal
        public native MediaErr.MediaError addCollaborators(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const SVPersonNative.SVPersonVector sVPersonVector);

        @ByVal
        public native MediaErr.MediaError addItemToHistoryPlaylist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr);

        @ByVal
        public native MediaErr.MediaError addItemToPlaylist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const LookupItem.LookupItemPtr lookupItemPtr, @StdString String str, boolean z10);

        public native void addItemsToLibrary(@ByRef @Const LookupItem.LookupItemPtrVector lookupItemPtrVector, boolean z10, @ByVal AddToLibraryCallback addToLibraryCallback);

        @ByVal
        public native MediaErr.MediaError addItemsToPlaylist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const LookupItem.LookupItemPtrVector lookupItemPtrVector, @StdString String str, boolean z10);

        @ByVal
        public native MediaErr.MediaError addStoreItemToLibrary(@ByRef @Const ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative, boolean z10);

        public native void approveCollaboration(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const StringVector.StringVectorNative stringVectorNative, @ByRef @Const Int64Vector.Int64VectorNative int64VectorNative, @ByVal ApproveCollaborationCallback approveCollaborationCallback);

        public native void changeCollaborationInviteType(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const boolean z10, @ByVal ChangeCollaborationInviteTypeCallback changeCollaborationInviteTypeCallback);

        @ByVal
        public native MediaErr.MediaError changePlaylistSortDescriptor(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const int i10, @ByRef @Const int i11);

        public native void checkContext(@Cast({"uint32_t"}) int i10, BytePointer bytePointer, int i11, @ByVal ContextCheckCallback contextCheckCallback);

        @ByVal
        public native MediaErr.MediaError checkLibraryIntegrity(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr);

        @ByVal
        public native MediaErr.MediaError clearDownloadedItems(@ByRef @Const ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative);

        @ByVal
        public native MediaErr.MediaError clearDownloadingItems();

        @ByVal
        public native MediaErr.MediaError clearHistoryPlaylist();

        @ByVal
        public native MediaErr.MediaError clearItemDownloadState(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Cast({"SVMediaLibrary::SVDownloadSource"}) @Const int i10);

        public native void crash();

        @ByVal
        public native MediaChangeRequestResult.ChangeRequestResult deleteFromLibrary(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, boolean z10);

        @ByVal
        public native MediaErr.MediaError deorphanLibraryItems(@StdString String str, @ByVal boolean z10, @ByVal UpdateLibraryOperationCallback updateLibraryOperationCallback);

        public native void endCollaboration(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByVal EndCollaborationCallback endCollaborationCallback);

        @ByVal
        public native MediaErr.MediaError flushPendingChanges();

        @ByVal
        @Cast({"mlcore::AddToFavoritesBehavior"})
        public native int getAddToFavoritesBehavior();

        @ByVal
        @Cast({"mlcore::AddToPlaylistBehavior"})
        public native int getAddToPlaylistBehavior();

        @ByVal
        public native MediaErr.MediaError incrementPlayCount(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr);

        @ByVal
        public native MediaErr.MediaError incrementSkipCount(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr);

        @ByVal
        public native MediaErr.MediaError initialize(@StdString String str, @ByVal UpdateLibraryOperationCallback updateLibraryOperationCallback, @ByVal UpdateProgressEventCallback updateProgressEventCallback, @ByVal InitializeLibraryErrorCallback initializeLibraryErrorCallback, @ByVal SVInitialLibraryRevisionStepsStatusNative sVInitialLibraryRevisionStepsStatusNative, @ByVal boolean z10, @ByVal boolean z11);

        public native boolean isEmpty(@ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        public native void joinCollaboration(@ByRef @Const String str, @ByRef @Const String str2, @ByVal JoinCollaborationCallback joinCollaborationCallback);

        public native void leaveCollaboration(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByVal LeaveCollaborationCallback leaveCollaborationCallback);

        @ByVal
        public native int libraryDownloadRevisionNumber();

        @ByVal
        public native int libraryRevisionNumber();

        @ByVal
        public native MediaErr.MediaError lookupAndRefreshCatalogItemsInLibrary();

        @ByVal
        public native boolean pinLimitReached();

        @ByVal
        public native boolean privateListening();

        public native void publishPlaylist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByVal PublishPlaylistCallback publishPlaylistCallback);

        @ByVal
        public native MediaErr.MediaError publishPlaylists(@ByRef @Const PlaylistsVisibleStateUpdates playlistsVisibleStateUpdates);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryAlbumsForComposer(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryAlbumsForGenre(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryAlbumsFromArtist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryAlbumsFromLibrary(@ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryArtistsFromLibrary(@ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native ArtworkTokenQueryResultsNative.ArtworkTokenQueryResultsPtr queryArtworkTokens(@ByRef @Const ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative, @ByRef @Cast({"mlcore::Artwork::Type"}) @Const int i10, boolean z10);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryCollaboratorsFromPlaylist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, boolean z10);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryComposersFromLibrary(@ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryEntitiesFromLibrary(@ByRef @Const SVEntitiesQueryParams sVEntitiesQueryParams);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryEntitiesMetadata(@ByRef @Const ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryEntitiesMetadata(@ByRef @Const ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryGenresFromLibrary(@ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromAlbum(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromArtist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromComposer(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromEntities(@ByRef @Const ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromHistoryPlaylist();

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromLibrary(@ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromPlaylist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryPinsFromLibrary();

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryPlaylistItemReactions(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryPlaylistsFromLibrary(@ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryReactionsFromPlaylist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryTVEpisodesFromSeason(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryTVSeasonsFromLibrary(@ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryTVSeasonsFromShow(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryTVShowsFromLibrary(@ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        public native long queryTotalDownloadedSpace(@ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native MediaErr.MediaError reactionToPlaylistItem(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr2, @StdString String str, @StdString String str2);

        @ByVal
        public native MediaErr.MediaError refreshPrereleaseAlbumItemsMetadata(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @Cast({"uint32_t"}) int i10);

        public native void removeCollaboration(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const String str, @ByVal RemoveCollaborationCallback removeCollaborationCallback);

        @ByVal
        public native MediaErr.MediaError removeItemFromPlaylist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const int i10);

        @ByVal
        public native MediaErr.MediaError reset();

        public native void resetCollaborationInviteUrl(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByVal ResetCollaborationInviteUrlCallback resetCollaborationInviteUrlCallback);

        @ByVal
        public native SVQueryResultsNativeVector searchForPattern(@StdString String str, @ByRef @Cast({"mlcore::EntityType"}) @Const int i10, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native SVQueryResultsNativeVector searchForPlaylistItemsWithPattern(@StdString String str, @ByRef @Const SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtr);

        @ByVal
        public native MediaChangeRequestResult.ChangeRequestResult setAddToFavoritesBehavior(@ByRef @Cast({"mlcore::AddToFavoritesBehavior"}) @Const int i10);

        @ByVal
        public native MediaChangeRequestResult.ChangeRequestResult setAddToPlaylistBehavior(@ByRef @Cast({"mlcore::AddToPlaylistBehavior"}) @Const int i10);

        @ByVal
        public native MediaErr.MediaError setCachedAssetItem(@ByVal @Const Int64Vector.Int64VectorNative int64VectorNative, @ByRef @Const int i10, boolean z10);

        @ByVal
        public native MediaErr.MediaError setCollectionPartiallyDownloaded(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Cast({"SVMediaLibrary::SVDownloadSource"}) @Const int i10);

        @ByVal
        public native MediaChangeRequestResult.ChangeRequestResult setEntitiesLikeState(@ByRef @Const ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative, @ByRef @Const LookupItem.LookupItemPtrVector lookupItemPtrVector, boolean z10);

        @ByVal
        public native MediaErr.MediaError setItemDownloadPath(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @StdString String str);

        @ByVal
        public native MediaErr.MediaError setItemDownloaded(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @StdString String str, @ByRef @Const long j10, @ByRef @Const long j11, @ByRef @Const int i10, @ByRef @Const boolean z10, @ByRef @Const long j12);

        @ByVal
        public native MediaChangeRequestResult.ChangeRequestResult setPinState(@ByRef @Const ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative, @ByRef @Const LookupItem.LookupItemPtrVector lookupItemPtrVector);

        @ByVal
        public native MediaErr.MediaError setPrivateListening(boolean z10);

        public native void startCollaboration(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr, @ByRef @Const boolean z10, @ByVal StartCollaborationCallback startCollaborationCallback);

        @ByVal
        public native MediaChangeRequestResult.ChangeRequestResult subscribeToPlaylist(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr);

        @ByVal
        public native MediaErr.MediaError syncPlaylistToCloud(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr);

        @ByVal
        public native MediaErr.MediaError updateAlbumItemsAvailability(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr);

        @ByVal
        public native MediaErr.MediaError updateEntitiesMetadata(@StdString String str);

        @ByVal
        public native MediaErr.MediaError updateLibrary(@Cast({"UpdateLibraryReason"}) int i10, @ByVal UpdateLibraryOperationCallback updateLibraryOperationCallback, @ByVal UpdateProgressEventCallback updateProgressEventCallback);

        @ByVal
        public native SVPlaylistUpdateResult updateSubscribedPlaylist(@ByRef @Const ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative, @Cast({"UpdateLibraryReason"}) int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVMediaLibrary>"})
    @Namespace("")
    public static class SVMediaLibraryPtr extends Pointer {
        public native SVMediaLibraryNative get();
    }

    static {
        Loader.load();
    }
}
