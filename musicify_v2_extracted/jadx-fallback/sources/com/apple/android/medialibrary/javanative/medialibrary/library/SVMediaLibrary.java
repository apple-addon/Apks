package com.apple.android.medialibrary.javanative.medialibrary.library;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVMediaLibrary.h", "SVMediaLibraryImpl.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVMediaLibrary {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVMediaLibrary"})
    public static class SVMediaLibraryNative extends org.bytedeco.javacpp.Pointer {
        public SVMediaLibraryNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<SVMediaLibraryImpl>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr createLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.content.ContentBundle.ContentBundlePtr r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin.RequestContextKotlinPtr r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.CloudServiceNotificationCallback r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback r4, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSNetworkJNIConnectorKotlin r5, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSBagJNIConnectorKotlin r6, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSAccountJNIConnectorKotlin r7, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSLookupJNIConnectorKotlin r8);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<SVMediaLibraryImpl>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr createLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.content.ContentBundle.ContentBundlePtr r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin.RequestContextKotlinPtr r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, boolean r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.CloudServiceNotificationCallback r4, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.utils.SVErrorReporter.SVErrorReporterPtr r5, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.DownloaderServiceCallback r6, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.LibraryEntityChangedCallback r7, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSNetworkJNIConnectorKotlin r8, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSBagJNIConnectorKotlin r9, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSAccountJNIConnectorKotlin r10, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.SSLookupJNIConnectorKotlin r11);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError addArtworkRecipeToPlaylist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, boolean r3);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError addArtworkURLToPlaylist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError addCollaborators(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVPersonNative.SVPersonVector r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError addItemToHistoryPlaylist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError addItemToPlaylist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, boolean r4);

        public native void addItemsToLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtrVector r1, boolean r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.AddToLibraryCallback r3);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError addItemsToPlaylist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtrVector r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, boolean r4);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError addStoreItemToLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative r1, boolean r2);

        public native void approveCollaboration(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorNative r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.ApproveCollaborationCallback r4);

        public native void changeCollaborationInviteType(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.ChangeCollaborationInviteTypeCallback r3);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError changePlaylistSortDescriptor(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r3);

        public native void checkContext(@org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) int r1, org.bytedeco.javacpp.BytePointer r2, int r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.ContextCheckCallback r4);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError checkLibraryIntegrity(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError clearDownloadedItems(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError clearDownloadingItems();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError clearHistoryPlaylist();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError clearItemDownloadState(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVMediaLibrary::SVDownloadSource"}) @org.bytedeco.javacpp.annotation.Const int r2);

        public native void crash();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult.ChangeRequestResult deleteFromLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, boolean r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError deorphanLibraryItems(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal boolean r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback r3);

        public native void endCollaboration(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.EndCollaborationCallback r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError flushPendingChanges();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Cast({"mlcore::AddToFavoritesBehavior"})
        public native int getAddToFavoritesBehavior();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Cast({"mlcore::AddToPlaylistBehavior"})
        public native int getAddToPlaylistBehavior();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError incrementPlayCount(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError incrementSkipCount(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError initialize(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.InitializeLibraryErrorCallback r4, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVInitialLibraryRevisionStepsStatusNative r5, @org.bytedeco.javacpp.annotation.ByVal boolean r6, @org.bytedeco.javacpp.annotation.ByVal boolean r7);

        public native boolean isEmpty(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r1);

        public native void joinCollaboration(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const java.lang.String r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.JoinCollaborationCallback r3);

        public native void leaveCollaboration(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.LeaveCollaborationCallback r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native int libraryDownloadRevisionNumber();

        @org.bytedeco.javacpp.annotation.ByVal
        public native int libraryRevisionNumber();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError lookupAndRefreshCatalogItemsInLibrary();

        @org.bytedeco.javacpp.annotation.ByVal
        public native boolean pinLimitReached();

        @org.bytedeco.javacpp.annotation.ByVal
        public native boolean privateListening();

        public native void publishPlaylist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.PublishPlaylistCallback r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError publishPlaylists(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.editLibrary.PlaylistsVisibleStateUpdates r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryAlbumsForComposer(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryAlbumsForGenre(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryAlbumsFromArtist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryAlbumsFromLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryArtistsFromLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.ArtworkTokenQueryResultsNative.ArtworkTokenQueryResultsPtr queryArtworkTokens(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"mlcore::Artwork::Type"}) @org.bytedeco.javacpp.annotation.Const int r2, boolean r3);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryCollaboratorsFromPlaylist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, boolean r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryComposersFromLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryEntitiesFromLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVEntitiesQueryParams r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryEntitiesMetadata(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryEntitiesMetadata(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryGenresFromLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromAlbum(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromArtist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromComposer(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromEntities(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromHistoryPlaylist();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryItemsFromPlaylist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryPinsFromLibrary();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryPlaylistItemReactions(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryPlaylistsFromLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryReactionsFromPlaylist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryTVEpisodesFromSeason(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryTVSeasonsFromLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryTVSeasonsFromShow(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative.SVMediaLibraryQueryResultsPtr queryTVShowsFromLibrary(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r1);

        public native long queryTotalDownloadedSpace(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError reactionToPlaylistItem(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.StdString java.lang.String r4);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError refreshPrereleaseAlbumItemsMetadata(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) int r2);

        public native void removeCollaboration(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.RemoveCollaborationCallback r3);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError removeItemFromPlaylist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError reset();

        public native void resetCollaborationInviteUrl(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.ResetCollaborationInviteUrlCallback r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector searchForPattern(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"mlcore::EntityType"}) @org.bytedeco.javacpp.annotation.Const int r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r3);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector searchForPlaylistItemsWithPattern(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult.ChangeRequestResult setAddToFavoritesBehavior(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"mlcore::AddToFavoritesBehavior"}) @org.bytedeco.javacpp.annotation.Const int r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult.ChangeRequestResult setAddToPlaylistBehavior(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"mlcore::AddToPlaylistBehavior"}) @org.bytedeco.javacpp.annotation.Const int r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError setCachedAssetItem(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorNative r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r2, boolean r3);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError setCollectionPartiallyDownloaded(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVMediaLibrary::SVDownloadSource"}) @org.bytedeco.javacpp.annotation.Const int r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult.ChangeRequestResult setEntitiesLikeState(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtrVector r2, boolean r3);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError setItemDownloadPath(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError setItemDownloaded(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r3, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r5, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r7, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r8, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r9);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult.ChangeRequestResult setPinState(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtrVector r2);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError setPrivateListening(boolean r1);

        public native void startCollaboration(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.StartCollaborationCallback r3);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult.ChangeRequestResult subscribeToPlaylist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError syncPlaylistToCloud(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError updateAlbumItemsAvailability(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError updateEntitiesMetadata(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError updateLibrary(@org.bytedeco.javacpp.annotation.Cast({"UpdateLibraryReason"}) int r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback r3);

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistUpdateResult updateSubscribedPlaylist(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative r1, @org.bytedeco.javacpp.annotation.Cast({"UpdateLibraryReason"}) int r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVMediaLibrary>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVMediaLibraryPtr extends org.bytedeco.javacpp.Pointer {
        public SVMediaLibraryPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public SVMediaLibrary() {
            r0 = this;
            r0.<init>()
            return
    }
}
