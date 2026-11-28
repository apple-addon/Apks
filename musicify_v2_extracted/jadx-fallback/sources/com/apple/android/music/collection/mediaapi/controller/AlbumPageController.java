package com.apple.android.music.collection.mediaapi.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0002¨\u0001\b\u0007\u0018\u0000 Å\u00012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u00020\u0005:\u0002Æ\u0001B=\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016J)\u0010\u001a\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0014¢\u0006\u0004\b(\u0010\u0016J#\u0010+\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b+\u0010,J/\u00105\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J%\u00109\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u0002072\u0006\u00100\u001a\u00020/2\u0006\u00108\u001a\u00020\u0004¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\u00042\u0006\u0010;\u001a\u00020)¢\u0006\u0004\b<\u0010=J!\u0010?\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\b?\u0010@J!\u0010A\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\bA\u0010@J!\u0010B\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\bB\u0010@J!\u0010C\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\bC\u0010@J!\u0010D\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0016¢\u0006\u0004\bD\u0010@J\u0015\u0010F\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u0002¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u0014¢\u0006\u0004\bH\u0010\u0016J\u0019\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010I\u001a\u00020\u0002H\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\u00142\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PJ\u0019\u0010R\u001a\u00020\u00142\b\u0010N\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u00142\u0006\u0010I\u001a\u00020)H\u0002¢\u0006\u0004\bT\u0010UJ+\u0010Z\u001a\u00020\u00142\u0006\u0010W\u001a\u00020V2\b\u0010X\u001a\u0004\u0018\u00010\u00042\b\u0010Y\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bZ\u0010[J'\u0010\\\u001a\u00020\u0014*\u00020V2\b\u0010X\u001a\u0004\u0018\u00010\u00042\b\u0010Y\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\\\u0010[J3\u0010b\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u00022\u0006\u0010^\u001a\u00020]2\u0012\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040`0_H\u0002¢\u0006\u0004\bb\u0010cJ-\u0010g\u001a\u0004\u0018\u00010\u00042\u0006\u0010^\u001a\u00020]2\b\u0010d\u001a\u0004\u0018\u00010\u00042\b\u0010f\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u00142\u0006\u0010I\u001a\u00020\u0002H\u0002¢\u0006\u0004\bi\u0010GJ'\u0010k\u001a\u00020!2\u0006\u0010I\u001a\u00020\u00022\u000e\u0010j\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010`H\u0002¢\u0006\u0004\bk\u0010lJ\u0017\u0010n\u001a\u00020m2\u0006\u0010I\u001a\u00020\u0002H\u0002¢\u0006\u0004\bn\u0010oJ\u0019\u0010p\u001a\u0004\u0018\u00010\u00042\u0006\u0010;\u001a\u00020)H\u0002¢\u0006\u0004\bp\u0010=J\u0019\u0010q\u001a\u0004\u0018\u00010\u00042\u0006\u0010;\u001a\u00020)H\u0002¢\u0006\u0004\bq\u0010=J\u0019\u0010s\u001a\u00020\u00142\b\u0010r\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bs\u0010SJ\u0019\u0010t\u001a\u00020\u00142\b\u0010r\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bt\u0010SJ\u0017\u0010v\u001a\u00020!2\u0006\u0010u\u001a\u00020)H\u0002¢\u0006\u0004\bv\u0010wJ'\u0010}\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u00042\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{H\u0002¢\u0006\u0004\b}\u0010~J!\u0010\u007f\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020!H\u0002¢\u0006\u0004\b\u007f\u0010@J\u0012\u0010\u0080\u0001\u001a\u000203H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001a\u0010\u0082\u0001\u001a\u0002032\u0006\u0010x\u001a\u00020\u0004H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0019\u0010\u0084\u0001\u001a\u00020\u00142\u0006\u0010>\u001a\u00020!H\u0002¢\u0006\u0005\b\u0084\u0001\u0010$J\u0011\u0010\u0085\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u0016JB\u0010\u008a\u0001\u001a\u00020!2\u0007\u0010\u0086\u0001\u001a\u00020)2\u001c\u0010\u0088\u0001\u001a\u0017\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u0003\u0018\u00010\u0087\u00012\u0007\u0010\u0089\u0001\u001a\u00020!H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u008c\u0001R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\t\u0010\u008d\u0001R\u001a\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u000f\n\u0005\b\u000b\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0091\u0001R\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0092\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001e\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u000e\n\u0005\b\"\u0010\u0095\u0001\u0012\u0005\b\u0096\u0001\u0010\u0016R\u0017\u0010\u0097\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0095\u0001R\u0017\u0010\u0098\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0095\u0001R\u0018\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R$\u0010\u0088\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020!0\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u009d\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¢\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R&\u0010¤\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020!0\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010\u009d\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R!\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040`0_8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\ba\u0010§\u0001R\u001a\u0010©\u0001\u001a\u00030¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R,\u0010¬\u0001\u001a\u0005\u0018\u00010«\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R(\u0010I\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bI\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0005\bµ\u0001\u0010GR\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0017\u0010¸\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010\u0095\u0001R\u0017\u0010¹\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010\u0095\u0001R\u0017\u0010º\u0001\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010\u0095\u0001R\u0018\u0010¾\u0001\u001a\u00030»\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¼\u0001\u0010½\u0001R\u0017\u0010¿\u0001\u001a\u0002038BX\u0082\u0004¢\u0006\b\u001a\u0006\b¿\u0001\u0010\u0081\u0001R\u0017\u0010Â\u0001\u001a\u00020!8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Ä\u0001\u001a\u00030»\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010½\u0001¨\u0006É\u0001²\u0006\u000e\u0010È\u0001\u001a\u00030Ç\u00018\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/mediaapi/models/Album;", "", "", "LHa/a;", "Le/i;", "context", "Lo7/A;", "callbacks", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "albumPresenter", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "floatingElementsViewModel", "Landroid/os/Bundle;", "arguments", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;Landroidx/lifecycle/C;)V", "", "pauseMotion", "()V", "restartMotion", "data", "data2", "buildModels", "(Lcom/apple/android/music/mediaapi/models/Album;Ljava/util/Set;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "", "launchMode", "setLaunchMode", "(I)V", "bannerTitle", "setUpsellBannerTitle", "(Ljava/lang/String;)V", "clearCachedHeader", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "albumCollection", "onActionButtonClicked", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/Integer;)V", "Landroidx/fragment/app/t;", "activity", "Lcom/apple/android/music/model/CollectionItemView;", "item", "LF9/a;", "filter", "", "libraryMode", "showActionSheet", "(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;LF9/a;Z)V", "Landroid/content/Context;", "shareTitle", "shareItem", "(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;)V", "track", "constructTrackItemId", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "position", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "autoPlayAlbum", "automaticPlay", "(Lcom/apple/android/music/mediaapi/models/Album;)V", "clear", "album", "Lcom/airbnb/epoxy/l;", "buildHeaderModelInternal", "(Lcom/apple/android/music/mediaapi/models/Album;)Lcom/airbnb/epoxy/l;", "Lq8/n1;", "buttonGroup", "setupPlaybackButtonListeners", "(Lq8/n1;)V", "Landroid/view/ViewGroup;", "clearPlaybackButtonListeners", "(Landroid/view/ViewGroup;)V", "handleAlbumActionButtonClick", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroid/view/TextureView;", "motionView", "videoAssetUrl", "albumName", "startCatalogHeaderMotionIfNeeded", "(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V", "createAndAssignMotionManager", "Lcom/apple/android/music/model/ArtworkVariantType;", "artworkTokenFlavor", "Landroidx/lifecycle/MutableLiveData;", "", "liveImageUrls", "populateNonUberArtwork", "(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/model/ArtworkVariantType;Landroidx/lifecycle/MutableLiveData;)V", "libraryArtworkToken", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "editorialVideo", "getMotionAssetUrl", "(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)Ljava/lang/String;", "buildModelsInternal", "albumTracks", "getTrackCount", "(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "getDurationInMillis", "(Lcom/apple/android/music/mediaapi/models/Album;)J", "getItemTitle", "getTrackSubTitle", "container", "setAudioBadgingListeners", "clearAudioBadgingListeners", "entity", "getInstanceCount", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "key", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "view", "Lm7/j;", "style", "addExtraSection", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lm7/j;)V", "onSwipeItem", "isMediaLibraryReady", "()Z", "isDirectlyRelatedContentSection", "(Ljava/lang/String;)Z", "putBackSwipedItem", "postError", "mediaEntity", "", "idsToIndex", "defaultIndex", "getMediaEntityIndex", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;I)I", "Le/i;", "Lo7/A;", "Lcom/apple/android/music/collection/mediaapi/controller/b;", "getAlbumPresenter", "()Lcom/apple/android/music/collection/mediaapi/controller/b;", "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;", "Landroid/os/Bundle;", "staticUpsellBannerTitle", "Ljava/lang/String;", "I", "getLaunchMode$annotations", "STANDARD_SWOOSH_ITEMS_COLUMN_COUNT", "PROFILE_SWOOSH_ITEMS_COLUMN_COUNT", "Lo7/E;", "albumPageViewController", "Lo7/E;", "", "Ljava/util/Map;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "mDuplicateIds", "currentlyPreviewingSuggestedItem", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroidx/lifecycle/MutableLiveData;", "com/apple/android/music/collection/mediaapi/controller/AlbumPageController$n", "mModelBuildLstnr", "Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$n;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "pageData", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getPageData", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "setPageData", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)V", "Lcom/apple/android/music/mediaapi/models/Album;", "getAlbum", "()Lcom/apple/android/music/mediaapi/models/Album;", "setAlbum", "cachedHeader", "Lcom/airbnb/epoxy/l;", "endSpacing", "itemSpacing", "peek", "Lm7/f;", "getColorScheme", "()Lm7/f;", "colorScheme", "isDarkArtwork", "getArtworkBGColor", "()I", "artworkBGColor", "getArtworkColorScheme", "artworkColorScheme", "Companion", "b", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlbumPageController extends com.airbnb.epoxy.Typed2EpoxyController<com.apple.android.music.mediaapi.models.Album, java.util.Set<? extends java.lang.String>> implements Ha.a {
    public static final int $stable = 8;
    public static final com.apple.android.music.collection.mediaapi.controller.AlbumPageController.b Companion = null;
    public static final java.lang.String HEADER_KEY = "Header";
    private static final java.lang.String TAG = "AlbumPageController";
    private final int PROFILE_SWOOSH_ITEMS_COLUMN_COUNT;
    private final int STANDARD_SWOOSH_ITEMS_COLUMN_COUNT;
    private com.apple.android.music.mediaapi.models.Album album;
    private final p297o7.E albumPageViewController;
    private final com.apple.android.music.collection.mediaapi.controller.b albumPresenter;
    private final android.os.Bundle arguments;
    private com.airbnb.epoxy.AbstractC3235l cachedHeader;
    private p297o7.A callbacks;
    private final p089e.i context;
    private com.apple.android.music.mediaapi.models.MediaEntity currentlyPreviewingSuggestedItem;
    private final int endSpacing;
    private final com.apple.android.music.viewmodel.FloatingElementsViewModel floatingElementsViewModel;
    private final java.util.Map<java.lang.String, java.lang.Integer> idsToIndex;
    private final int itemSpacing;
    private int launchMode;
    private final androidx.lifecycle.MutableLiveData<java.lang.String[]> liveImageUrls;
    private final java.util.Map<java.lang.String, java.lang.Integer> mDuplicateIds;
    private com.apple.android.music.collection.mediaapi.controller.AlbumPageController.n mModelBuildLstnr;
    private final Y7.b mMotionMgrRegistry;
    private final com.airbnb.epoxy.M mVisibilityTracker;
    private com.apple.android.music.mediaapi.repository.MediaApiResponse pageData;
    private final int peek;
    private java.lang.String staticUpsellBannerTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C f38438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.AlbumPageController f38439b;

        public a(androidx.lifecycle.C r1, com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2) {
                r0 = this;
                r0.<init>()
                r0.f38438a = r1
                r0.f38439b = r2
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_STOP)
        public final void pauseAllMotion() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = r0.f38439b
                r0.pauseMotion()
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_DESTROY)
        public final void removeSelf() {
                r1 = this;
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getTAG$cp()
                androidx.lifecycle.C r0 = r1.f38438a
                androidx.lifecycle.u r0 = r0.getLifecycle()
                r0.d(r1)
                return
        }

        @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = r0.f38439b
                r0.restartMotion()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.apple.android.music.K {

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.AlbumPageController f38440e0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Album f38441f0;

        public c(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.Album r2) {
                r0 = this;
                r0.f38440e0 = r1
                r0.f38441f0 = r2
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void E(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void F(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }

        public final void N(com.airbnb.epoxy.AbstractC3235l.a r3) {
                r2 = this;
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r3, r0)
                androidx.databinding.ViewDataBinding r3 = r3.f37500a
                boolean r0 = r3 instanceof p338q8.J3
                if (r0 == 0) goto Le
                q8.J3 r3 = (p338q8.J3) r3
                goto Lf
            Le:
                r3 = 0
            Lf:
                if (r3 == 0) goto L27
                java.lang.String r0 = r3.f70242s0
                if (r0 == 0) goto L27
                java.lang.String r1 = "videoTexture"
                android.view.TextureView r3 = r3.f70239p0
                kotlin.jvm.internal.l.f(r3, r1)
                com.apple.android.music.mediaapi.models.Album r1 = r2.f38441f0
                java.lang.String r1 = r1.getTitle()
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2 = r2.f38440e0
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$createAndAssignMotionManager(r2, r3, r0, r1)
            L27:
                return
        }

        public final void O(com.airbnb.epoxy.AbstractC3235l.a r3) {
                r2 = this;
                java.lang.String r2 = "vh"
                kotlin.jvm.internal.l.g(r3, r2)
                androidx.databinding.ViewDataBinding r2 = r3.f37500a
                boolean r3 = r2 instanceof p338q8.J3
                r0 = 0
                if (r3 == 0) goto Lf
                q8.J3 r2 = (p338q8.J3) r2
                goto L10
            Lf:
                r2 = r0
            L10:
                if (r2 == 0) goto L28
                android.view.TextureView r2 = r2.f70239p0
                android.view.TextureView$SurfaceTextureListener r3 = r2.getSurfaceTextureListener()
                boolean r1 = r3 instanceof Y7.d
                if (r1 == 0) goto L1f
                Y7.d r3 = (Y7.d) r3
                goto L20
            L1f:
                r3 = r0
            L20:
                if (r3 == 0) goto L28
                r3.e()
                r2.setSurfaceTextureListener(r0)
            L28:
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void u(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void v(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.apple.android.music.L {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.AlbumPageController f38442h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Album f38443i0;

        public d(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.Album r2) {
                r0 = this;
                r0.f38442h0 = r1
                r0.f38443i0 = r2
                r0.<init>()
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void E(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D
        public final /* bridge */ /* synthetic */ void F(com.airbnb.epoxy.AbstractC3243u r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }

        public final void N(com.airbnb.epoxy.AbstractC3235l.a r3) {
                r2 = this;
                java.lang.String r0 = "vh"
                kotlin.jvm.internal.l.g(r3, r0)
                androidx.databinding.ViewDataBinding r3 = r3.f37500a
                boolean r0 = r3 instanceof p338q8.M3
                if (r0 == 0) goto Le
                q8.M3 r3 = (p338q8.M3) r3
                goto Lf
            Le:
                r3 = 0
            Lf:
                if (r3 == 0) goto L27
                java.lang.String r0 = r3.f70503s0
                if (r0 == 0) goto L27
                java.lang.String r1 = "motionView"
                android.view.TextureView r3 = r3.f70497m0
                kotlin.jvm.internal.l.f(r3, r1)
                com.apple.android.music.mediaapi.models.Album r1 = r2.f38443i0
                java.lang.String r1 = r1.getTitle()
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2 = r2.f38442h0
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$createAndAssignMotionManager(r2, r3, r0, r1)
            L27:
                return
        }

        public final void O(com.airbnb.epoxy.AbstractC3235l.a r3) {
                r2 = this;
                java.lang.String r2 = "vh"
                kotlin.jvm.internal.l.g(r3, r2)
                androidx.databinding.ViewDataBinding r2 = r3.f37500a
                boolean r3 = r2 instanceof p338q8.M3
                r0 = 0
                if (r3 == 0) goto Lf
                q8.M3 r2 = (p338q8.M3) r2
                goto L10
            Lf:
                r2 = r0
            L10:
                if (r2 == 0) goto L28
                android.view.TextureView r2 = r2.f70497m0
                android.view.TextureView$SurfaceTextureListener r3 = r2.getSurfaceTextureListener()
                boolean r1 = r3 instanceof Y7.d
                if (r1 == 0) goto L1f
                Y7.d r3 = (Y7.d) r3
                goto L20
            L1f:
                r3 = r0
            L20:
                if (r3 == 0) goto L28
                r3.e()
                r2.setSurfaceTextureListener(r0)
            L28:
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void u(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.N(r1)
                return
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final /* bridge */ /* synthetic */ void v(java.lang.Object r1) {
                r0 = this;
                com.airbnb.epoxy.l$a r1 = (com.airbnb.epoxy.AbstractC3235l.a) r1
                r0.O(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements com.airbnb.epoxy.h0<com.apple.android.music.L, com.airbnb.epoxy.AbstractC3235l.a> {
        @Override // com.airbnb.epoxy.h0
        public final void a(com.airbnb.epoxy.AbstractC3235l r1, com.airbnb.epoxy.AbstractC3235l.a r2, float r3, float r4, int r5, int r6) {
                r0 = this;
                com.apple.android.music.L r1 = (com.apple.android.music.L) r1
                r0 = 0
                if (r2 == 0) goto L8
                androidx.databinding.ViewDataBinding r1 = r2.f37500a
                goto L9
            L8:
                r1 = r0
            L9:
                boolean r2 = r1 instanceof p338q8.M3
                if (r2 == 0) goto L10
                r0 = r1
                q8.M3 r0 = (p338q8.M3) r0
            L10:
                if (r0 == 0) goto L5a
                android.view.TextureView r1 = r0.f70497m0
                android.view.TextureView$SurfaceTextureListener r1 = r1.getSurfaceTextureListener()
                java.lang.String r0 = r0.f70503s0
                if (r0 == 0) goto L5a
                boolean r0 = r1 instanceof Y7.d
                if (r0 == 0) goto L5a
                r0 = 1120403456(0x42c80000, float:100.0)
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                r2 = 0
                if (r0 >= 0) goto L2b
                int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r0 != 0) goto L34
            L2b:
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getTAG$cp()
                r0 = r1
                Y7.d r0 = (Y7.d) r0
                r0.c()
            L34:
                int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                if (r0 <= 0) goto L48
                r0 = r1
                Y7.d r0 = (Y7.d) r0
                boolean r4 = r0.c()
                if (r4 != 0) goto L48
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getTAG$cp()
                r0.b()
                return
            L48:
                int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                if (r0 > 0) goto L5a
                Y7.d r1 = (Y7.d) r1
                boolean r0 = r1.c()
                if (r0 == 0) goto L5a
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getTAG$cp()
                r1.a()
            L5a:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements com.airbnb.epoxy.h0<com.apple.android.music.K, com.airbnb.epoxy.AbstractC3235l.a> {
        @Override // com.airbnb.epoxy.h0
        public final void a(com.airbnb.epoxy.AbstractC3235l r1, com.airbnb.epoxy.AbstractC3235l.a r2, float r3, float r4, int r5, int r6) {
                r0 = this;
                com.apple.android.music.K r1 = (com.apple.android.music.K) r1
                r0 = 0
                if (r2 == 0) goto L8
                androidx.databinding.ViewDataBinding r1 = r2.f37500a
                goto L9
            L8:
                r1 = r0
            L9:
                boolean r2 = r1 instanceof p338q8.J3
                if (r2 == 0) goto L10
                r0 = r1
                q8.J3 r0 = (p338q8.J3) r0
            L10:
                if (r0 == 0) goto L5a
                android.view.TextureView r1 = r0.f70239p0
                android.view.TextureView$SurfaceTextureListener r1 = r1.getSurfaceTextureListener()
                java.lang.String r0 = r0.f70242s0
                if (r0 == 0) goto L5a
                boolean r0 = r1 instanceof Y7.d
                if (r0 == 0) goto L5a
                r0 = 1120403456(0x42c80000, float:100.0)
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                r2 = 0
                if (r0 >= 0) goto L2b
                int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                if (r0 != 0) goto L34
            L2b:
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getTAG$cp()
                r0 = r1
                Y7.d r0 = (Y7.d) r0
                r0.c()
            L34:
                int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                if (r0 <= 0) goto L48
                r0 = r1
                Y7.d r0 = (Y7.d) r0
                boolean r4 = r0.c()
                if (r4 != 0) goto L48
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getTAG$cp()
                r0.b()
                return
            L48:
                int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
                if (r0 > 0) goto L5a
                Y7.d r1 = (Y7.d) r1
                boolean r0 = r1.c()
                if (r0 == 0) goto L5a
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getTAG$cp()
                r1.a()
            L5a:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38444a;

        public g(p089e.i r1) {
                r0 = this;
                r0.f38444a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                e.i r0 = r0.f38444a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38445a;

        public h(p089e.i r1) {
                r0 = this;
                r0.f38445a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                e.i r0 = r0.f38445a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f38446a;

        public i(p089e.i r1) {
                r0 = this;
                r0.f38446a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                e.i r0 = r0.f38446a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p338q8.M3 f38447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.AlbumPageController f38448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.Integer f38449c;

        public j(com.google.android.flexbox.FlexboxLayout r1, p338q8.M3 r2, com.apple.android.music.collection.mediaapi.controller.AlbumPageController r3, java.lang.Integer r4) {
                r0 = this;
                r0.<init>()
                r0.f38447a = r2
                r0.f38448b = r3
                r0.f38449c = r4
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r6 = this;
                q8.M3 r0 = r6.f38447a
                com.google.android.flexbox.FlexboxLayout r1 = r0.f70484Z
                java.util.List r1 = r1.getFlexLines()
                int r1 = r1.size()
                com.apple.android.music.common.views.CustomTextView r2 = r0.f70483Y
                com.apple.android.music.common.views.CustomTextView r3 = r0.f70485a0
                r4 = 1
                r5 = 8
                if (r1 != r4) goto L3d
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1 = r6.f38448b
                e.i r1 = com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getContext$p(r1)
                java.lang.Integer r6 = r6.f38449c
                boolean r6 = com.apple.android.music.collection.mediaapi.controller.b.c.h(r1, r6)
                if (r6 == 0) goto L3d
                java.lang.String r6 = r0.f70507w0
                if (r6 == 0) goto L36
                boolean r6 = Gj.A.Q(r6)
                if (r6 == 0) goto L2e
                goto L36
            L2e:
                r6 = 0
                r3.setVisibility(r6)
                r2.setVisibility(r5)
                return
            L36:
                r3.setVisibility(r5)
                r2.setVisibility(r5)
                return
            L3d:
                r3.setVisibility(r5)
                r2.setVisibility(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p338q8.J3 f38450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.AlbumPageController f38451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.Integer f38452c;

        public k(com.google.android.flexbox.FlexboxLayout r1, p338q8.J3 r2, com.apple.android.music.collection.mediaapi.controller.AlbumPageController r3, java.lang.Integer r4) {
                r0 = this;
                r0.<init>()
                r0.f38450a = r2
                r0.f38451b = r3
                r0.f38452c = r4
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r5 = this;
                q8.J3 r0 = r5.f38450a
                com.google.android.flexbox.FlexboxLayout r1 = r0.f70225b0
                java.util.List r1 = r1.getFlexLines()
                int r1 = r1.size()
                r2 = 1
                com.apple.android.music.common.views.CustomTextView r3 = r0.f70224a0
                com.apple.android.music.common.views.CustomTextView r4 = r0.f70226c0
                if (r1 != r2) goto L41
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1 = r5.f38451b
                e.i r1 = com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getContext$p(r1)
                java.lang.Integer r5 = r5.f38452c
                boolean r5 = com.apple.android.music.collection.mediaapi.controller.b.c.h(r1, r5)
                if (r5 == 0) goto L41
                java.lang.String r5 = r0.f70246w0
                r0 = 8
                if (r5 == 0) goto L38
                boolean r5 = Gj.A.Q(r5)
                if (r5 == 0) goto L2e
                goto L38
            L2e:
                r5 = 0
                r4.setVisibility(r5)
                if (r3 == 0) goto L4a
                r3.setVisibility(r0)
                return
            L38:
                r4.setVisibility(r0)
                if (r3 == 0) goto L4a
                r3.setVisibility(r0)
                return
            L41:
                r5 = 4
                r4.setVisibility(r5)
                if (r3 == 0) goto L4a
                r3.setVisibility(r5)
            L4a:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements com.airbnb.epoxy.b0<com.apple.android.music.C3608i1, com.airbnb.epoxy.AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.AlbumPageController f38453a;

        public l(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1) {
                r0 = this;
                r0.<init>()
                r0.f38453a = r1
                return
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
                r1 = this;
                com.apple.android.music.i1 r2 = (com.apple.android.music.C3608i1) r2
                com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
                r2 = 0
                if (r3 == 0) goto La
                androidx.databinding.ViewDataBinding r3 = r3.f37500a
                goto Lb
            La:
                r3 = r2
            Lb:
                boolean r4 = r3 instanceof p338q8.O3
                if (r4 == 0) goto L12
                q8.O3 r3 = (p338q8.O3) r3
                goto L13
            L12:
                r3 = r2
            L13:
                if (r3 == 0) goto L57
                com.apple.android.music.collection.mediaapi.controller.a r4 = new com.apple.android.music.collection.mediaapi.controller.a
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1 = r1.f38453a
                r4.<init>(r1)
                o7.A r0 = com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getCallbacks$p(r1)
                if (r0 == 0) goto L26
                androidx.lifecycle.C r2 = r0.getViewLifecycleOwner()
            L26:
                r3.g0(r2)
                r3.o0(r4)
                o7.E r2 = com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getAlbumPageViewController$p(r1)
                r3.p0(r2)
                com.apple.android.music.settings2.fragment.E r2 = new com.apple.android.music.settings2.fragment.E
                r4 = 1
                r2.<init>(r1, r4)
                com.apple.android.music.common.views.CustomTextView r3 = r3.f70708Z
                r3.setOnClickListener(r2)
                o7.A r1 = com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getCallbacks$p(r1)
                if (r1 == 0) goto L57
                com.apple.android.music.collection.mediaapi.viewmodel.g r1 = r1.j()
                if (r1 == 0) goto L57
                com.apple.android.music.figarometrics.events.PageRenderEvent r1 = r1.metricsPageRenderEvent()
                if (r1 == 0) goto L57
                long r2 = java.lang.System.currentTimeMillis()
                r1.setPageEndTime(r2)
            L57:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.TextureView f38454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y7.d f38455b;

        public m(android.view.TextureView r1, Y7.d r2) {
                r0 = this;
                r0.<init>()
                r0.f38454a = r1
                r0.f38455b = r2
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                android.view.TextureView r2 = r0.f38454a
                android.view.TextureView$SurfaceTextureListener r3 = r2.getSurfaceTextureListener()
                Y7.d r0 = r0.f38455b
                if (r3 != r0) goto L21
                int r3 = r1.getWidth()
                int r1 = r1.getHeight()
                r0.f(r3, r1)
                android.graphics.SurfaceTexture r1 = r2.getSurfaceTexture()
                if (r1 == 0) goto L21
                r0.d(r1)
            L21:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements com.airbnb.epoxy.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.AlbumPageController f38456a;

        public n(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1) {
                r0 = this;
                r0.<init>()
                r0.f38456a = r1
                return
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(com.airbnb.epoxy.C3238o r2) {
                r1 = this;
                java.lang.String r0 = "result"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1 = r1.f38456a
                java.util.Map r1 = com.apple.android.music.collection.mediaapi.controller.AlbumPageController.access$getMDuplicateIds$p(r1)
                r1.clear()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.AlbumPageController f38457a;

        public o(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1) {
                r0 = this;
                r0.<init>()
                r0.f38457a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = r0.f38457a
                r0.restartMotion()
                return
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$b r0 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$b
            r0.<init>()
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.Companion = r0
            return
    }

    public AlbumPageController(p089e.i r3, p297o7.A r4, com.apple.android.music.collection.mediaapi.controller.b r5, com.apple.android.music.viewmodel.FloatingElementsViewModel r6, android.os.Bundle r7, androidx.lifecycle.C r8) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "albumPresenter"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "floatingElementsViewModel"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r8, r0)
            android.os.Handler r0 = com.airbnb.epoxy.r.defaultModelBuildingHandler
            android.os.Handler r1 = com.airbnb.epoxy.C3240q.a()
            r2.<init>(r0, r1)
            r2.context = r3
            r2.callbacks = r4
            r2.albumPresenter = r5
            r2.floatingElementsViewModel = r6
            r2.arguments = r7
            android.content.res.Resources r4 = r3.getResources()
            r5 = 2131427359(0x7f0b001f, float:1.8476332E38)
            int r4 = r4.getInteger(r5)
            r2.STANDARD_SWOOSH_ITEMS_COLUMN_COUNT = r4
            android.content.res.Resources r4 = r3.getResources()
            r5 = 2131427361(0x7f0b0021, float:1.8476336E38)
            int r4 = r4.getInteger(r5)
            r2.PROFILE_SWOOSH_ITEMS_COLUMN_COUNT = r4
            o7.E r4 = new o7.E
            r4.<init>(r3)
            o7.A r5 = r2.callbacks
            boolean r6 = r5 instanceof p297o7.B
            r7 = 0
            if (r6 == 0) goto L50
            o7.B r5 = (p297o7.B) r5
            goto L51
        L50:
            r5 = r7
        L51:
            if (r5 == 0) goto L55
            J9.a r7 = r5.f66872d
        L55:
            if (r7 == 0) goto L59
            r4.f41695b = r7
        L59:
            r2.albumPageViewController = r4
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            r2.idsToIndex = r4
            com.airbnb.epoxy.M r4 = new com.airbnb.epoxy.M
            r4.<init>()
            r2.mVisibilityTracker = r4
            Y7.b r4 = new Y7.b
            r4.<init>()
            r2.mMotionMgrRegistry = r4
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            r2.mDuplicateIds = r4
            androidx.lifecycle.MutableLiveData r4 = new androidx.lifecycle.MutableLiveData
            r4.<init>()
            r2.liveImageUrls = r4
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$n r4 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$n
            r4.<init>(r2)
            r2.mModelBuildLstnr = r4
            android.content.res.Resources r4 = r3.getResources()
            r5 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r4 = r4.getDimensionPixelSize(r5)
            r2.endSpacing = r4
            android.content.res.Resources r4 = r3.getResources()
            r5 = 2131165485(0x7f07012d, float:1.7945188E38)
            int r4 = r4.getDimensionPixelSize(r5)
            r2.itemSpacing = r4
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131165486(0x7f07012e, float:1.794519E38)
            int r3 = r3.getDimensionPixelSize(r4)
            r2.peek = r3
            r3 = 1
            r2.setDebugLoggingEnabled(r3)
            androidx.lifecycle.u r3 = r8.getLifecycle()
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$a r4 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$a
            r4.<init>(r8, r2)
            r3.a(r4)
            return
    }

    public /* synthetic */ AlbumPageController(p089e.i r8, p297o7.A r9, com.apple.android.music.collection.mediaapi.controller.b r10, com.apple.android.music.viewmodel.FloatingElementsViewModel r11, android.os.Bundle r12, androidx.lifecycle.C r13, int r14, kotlin.jvm.internal.C5263g r15) {
            r7 = this;
            r14 = r14 & 16
            if (r14 == 0) goto L5
            r12 = 0
        L5:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ void A(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, int r1, android.view.View r2) {
            setAudioBadgingListeners$lambda$105$lambda$104$lambda$103$lambda$102(r0, r1, r2)
            return
    }

    public static /* synthetic */ void B(java.lang.String r0, com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.v1 r2, com.airbnb.epoxy.AbstractC3235l.a r3) {
            addExtraSection$lambda$124$lambda$123$lambda$122$lambda$121(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void C(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2) {
            buildModelsInternal$lambda$91$lambda$90$lambda$89(r0, r1, r2)
            return
    }

    public static /* synthetic */ boolean D(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            boolean r0 = addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$115(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void E(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.C1 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void F(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, android.widget.CompoundButton r2, boolean r3) {
            buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$36(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ boolean G(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, p337q7.c r4, p337q7.a r5, android.view.View r6, int r7) {
            boolean r0 = buildModelsInternal$lambda$87$lambda$86$lambda$80(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ void H(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, android.view.View r2) {
            buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$13(r0, r1, r2)
            return
    }

    public static /* synthetic */ void I(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, java.util.Map r2, int r3, com.apple.android.music.mediaapi.models.Album r4, p337q7.c r5, p337q7.a r6, android.view.View r7, int r8) {
            buildModelsInternal$lambda$87$lambda$86$lambda$79(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static /* synthetic */ void J(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, android.view.View r2) {
            buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$37(r0, r1, r2)
            return
    }

    public static /* synthetic */ void K(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, java.lang.Integer r2, com.apple.android.music.K r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            buildHeaderModelInternal$lambda$44$lambda$41(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void L(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, android.view.View r1) {
            setupPlaybackButtonListeners$lambda$53(r0, r1)
            return
    }

    public static /* synthetic */ void M(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$83(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, android.view.View r1) {
            buildHeaderModelInternal$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(r0, r1)
            return
    }

    public static final /* synthetic */ void access$createAndAssignMotionManager(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, android.view.TextureView r1, java.lang.String r2, java.lang.String r3) {
            r0.createAndAssignMotionManager(r1, r2, r3)
            return
    }

    public static final /* synthetic */ p297o7.E access$getAlbumPageViewController$p(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0) {
            o7.E r0 = r0.albumPageViewController
            return r0
    }

    public static final /* synthetic */ android.os.Bundle access$getArguments$p(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0) {
            android.os.Bundle r0 = r0.arguments
            return r0
    }

    public static final /* synthetic */ p297o7.A access$getCallbacks$p(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0) {
            o7.A r0 = r0.callbacks
            return r0
    }

    public static final /* synthetic */ p089e.i access$getContext$p(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0) {
            e.i r0 = r0.context
            return r0
    }

    public static final /* synthetic */ java.util.Map access$getMDuplicateIds$p(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0) {
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r0.mDuplicateIds
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.controller.AlbumPageController.TAG
            return r0
    }

    private final void addExtraSection(java.lang.String r19, com.apple.android.music.mediaapi.models.internals.Relationship r20, p258m7.j r21) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r21
            r3 = 6
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r20.getEntities()
            r6 = 0
            if (r5 == 0) goto L15
            java.lang.Object r5 = p042bi.n.S(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            goto L16
        L15:
            r5 = r6
        L16:
            com.apple.android.music.collection.mediaapi.controller.b r7 = r0.albumPresenter
            boolean r7 = r7.f38571b
            r20.getTitle()
            if (r5 == 0) goto L22
            r5.getContentType()
        L22:
            java.lang.String r7 = r20.getNext()
            r8 = 0
            if (r7 == 0) goto L32
            boolean r7 = Gj.A.Q(r7)
            if (r7 == 0) goto L30
            goto L32
        L30:
            r7 = r8
            goto L33
        L32:
            r7 = 1
        L33:
            com.apple.android.music.F0 r9 = new com.apple.android.music.F0
            r9.<init>()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "extra:header:"
            r10.<init>(r11)
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            r9.p(r10)
            if (r7 != 0) goto L58
            ai.t r10 = p223ka.d.f62653a
            e.i r10 = r0.context
            java.lang.String r11 = r20.getTitle()
            android.text.SpannableString r10 = ka.d.a.j(r10, r11)
            goto L61
        L58:
            android.text.SpannableString r10 = new android.text.SpannableString
            java.lang.String r11 = r20.getTitle()
            r10.<init>(r11)
        L61:
            r9.O(r10)
            r9.N(r8)
            float r10 = r2.f65159a
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            r9.t()
            r9.f37977Q = r10
            int r10 = r2.f65161c
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            r9.t()
            r9.f37980V = r11
            r9.t()
            java.lang.Integer r2 = r2.f65162d
            r9.f37979U = r2
            boolean r11 = r0.isDarkArtwork()
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            r9.t()
            r9.f37978T = r11
            if (r7 != 0) goto L9b
            o7.z r7 = new o7.z
            r11 = r20
            r7.<init>(r0, r11, r1)
            goto L9e
        L9b:
            r11 = r20
            r7 = r6
        L9e:
            r9.t()
            if (r7 != 0) goto La6
            r9.f37981W = r6
            goto Lad
        La6:
            com.airbnb.epoxy.q0 r12 = new com.airbnb.epoxy.q0
            r12.<init>(r7)
            r9.f37981W = r12
        Lad:
            r0.add(r9)
            c8.a r7 = new c8.a
            r7.<init>()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r12 = "extra:carousel:"
            r9.<init>(r12)
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            r7.p(r9)
            if (r5 == 0) goto Le4
            int r9 = r5.getContentType()
            if (r9 == r3) goto Lde
            int r5 = r5.getContentType()
            r9 = 37
            if (r5 != r9) goto Ld7
            goto Lde
        Ld7:
            int r5 = r0.STANDARD_SWOOSH_ITEMS_COLUMN_COUNT
            float r5 = (float) r5
            r7.G(r5)
            goto Le4
        Lde:
            int r5 = r0.PROFILE_SWOOSH_ITEMS_COLUMN_COUNT
            float r5 = (float) r5
            r7.G(r5)
        Le4:
            int r5 = r0.peek
            r7.L(r5)
            com.airbnb.epoxy.Carousel$b r12 = new com.airbnb.epoxy.Carousel$b
            int r13 = r0.endSpacing
            e.i r5 = r0.context
            android.content.res.Resources r5 = r5.getResources()
            r9 = 2131166668(0x7f0705cc, float:1.7947588E38)
            int r14 = r5.getDimensionPixelSize(r9)
            int r15 = r0.endSpacing
            e.i r5 = r0.context
            android.content.res.Resources r5 = r5.getResources()
            r9 = 2131165488(0x7f070130, float:1.7945195E38)
            int r16 = r5.getDimensionPixelSize(r9)
            int r5 = r0.itemSpacing
            r17 = r5
            r12.<init>(r13, r14, r15, r16, r17)
            r7.K(r12)
            r7.t()
            r7.f36609L = r10
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r11.getEntities()
            if (r5 == 0) goto L279
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r11.getEntities()
            if (r5 != 0) goto L126
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = new com.apple.android.music.mediaapi.models.MediaEntity[r8]
        L126:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r10 = r5.length
            r11 = r8
        L12d:
            if (r11 >= r10) goto L276
            r12 = r5[r11]
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r12.getAttributes()
            if (r13 == 0) goto L26a
            boolean r13 = r12 instanceof com.apple.android.music.mediaapi.models.SocialProfile
            if (r13 == 0) goto L1ae
            com.apple.android.music.C1 r13 = new com.apple.android.music.C1
            r13.<init>()
            java.lang.String r14 = r12.getId()
            r13.p(r14)
            java.lang.String r14 = r12.getArtworkBGColor()
            r13.t()
            r13.f37932x = r14
            r14 = r12
            com.apple.android.music.mediaapi.models.SocialProfile r14 = (com.apple.android.music.mediaapi.models.SocialProfile) r14
            int r15 = r14.getContentType()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r13.t()
            r13.f37927Q = r15
            java.lang.String r15 = r12.getImageUrl()
            r13.t()
            r13.l = r15
            float r15 = r12.getImageAspectRatio()
            r13.t()
            r13.f37928T = r15
            com.apple.android.music.i0 r15 = com.apple.android.music.EnumC3607i0.a(r12)
            r13.t()
            r13.f37924H = r15
            java.lang.String r15 = r14.getTitle()
            r13.t()
            r13.f37925L = r15
            java.lang.String r14 = r14.getSubtitle()
            r13.t()
            r13.f37926M = r14
            boolean r14 = r0.isDarkArtwork()
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            r13.t()
            r13.f37929U = r14
            r13.t()
            r13.f37930V = r2
            Ea.l r14 = new Ea.l
            r15 = 2
            r14.<init>(r0, r15, r12)
            r13.t()
            r13.f37931k = r14
            r16 = 1
            goto L26d
        L1ae:
            java.lang.String r13 = "other-versions"
            boolean r13 = kotlin.jvm.internal.l.c(r1, r13)
            if (r13 == 0) goto L1e0
            com.apple.android.music.mediaapi.models.internals.Attributes r13 = r12.getAttributes()
            if (r13 == 0) goto L1c7
            java.lang.Integer r13 = r13.getTrackCount()
            if (r13 == 0) goto L1c7
            int r13 = r13.intValue()
            goto L1c8
        L1c7:
            r13 = r8
        L1c8:
            e.i r14 = r0.context
            android.content.res.Resources r14 = r14.getResources()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r15 = new java.lang.Object[]{r15}
            r16 = 1
            r4 = 2131886128(0x7f120030, float:1.9406826E38)
            java.lang.String r4 = r14.getQuantityString(r4, r13, r15)
            goto L1e6
        L1e0:
            r16 = 1
            java.lang.String r4 = r12.getSubtitle()
        L1e6:
            com.apple.android.music.v1 r13 = new com.apple.android.music.v1
            r13.<init>()
            java.lang.String r14 = r12.getId()
            r13.p(r14)
            java.lang.String r14 = r12.getArtworkBGColor()
            r13.t()
            r13.f51508H = r14
            int r14 = r12.getContentType()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r13.t()
            r13.f51514V = r14
            java.lang.String r14 = r12.getImageUrl()
            r13.t()
            r13.f51525y = r14
            float r14 = r12.getImageAspectRatio()
            r13.t()
            r13.f51515W = r14
            com.apple.android.music.i0 r14 = com.apple.android.music.EnumC3607i0.a(r12)
            r13.t()
            r13.f51510M = r14
            java.lang.String r14 = r12.getTitle()
            r13.t()
            r13.f51511Q = r14
            boolean r14 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r12)
            r13.t()
            r13.f51518Z = r14
            boolean r14 = r12.isExplicit()
            r13.t()
            r13.f51517Y = r14
            r13.t()
            r13.f51512T = r4
            boolean r14 = r0.isDarkArtwork()
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            r13.t()
            r13.f51521c0 = r14
            r13.t()
            r13.f51522d0 = r2
            o7.g r14 = new o7.g
            r14.<init>(r0, r12)
            r13.t()
            r13.f51523k = r14
            H6.b r12 = new H6.b
            r12.<init>(r4, r3, r0)
            r13.t()
            r13.l = r12
            goto L26d
        L26a:
            r16 = 1
            r13 = r6
        L26d:
            if (r13 == 0) goto L272
            r9.add(r13)
        L272:
            int r11 = r11 + 1
            goto L12d
        L276:
            r7.F(r9)
        L279:
            r0.add(r7)
            return
    }

    private static final void addExtraSection$lambda$109$lambda$108(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.internals.Relationship r1, java.lang.String r2, com.apple.android.music.F0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, android.view.View r5, int r6) {
            o7.E r0 = r0.albumPageViewController
            kotlin.jvm.internal.l.d(r5)
            r3 = 0
            r0.B0(r1, r5, r2, r3)
            return
    }

    private static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.C1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 0
            if (r4 == 0) goto L6
            androidx.databinding.ViewDataBinding r4 = r4.f37500a
            goto L7
        L6:
            r4 = r3
        L7:
            boolean r0 = r4 instanceof p338q8.AbstractC5848cf
            if (r0 == 0) goto Le
            r3 = r4
            q8.cf r3 = (p338q8.AbstractC5848cf) r3
        Le:
            if (r3 == 0) goto L23
            X8.D r4 = new X8.D
            r0 = 1
            r4.<init>(r1, r2, r5, r0)
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.f72067b0
            r3.setOnClickListener(r4)
            com.apple.android.music.radio2.o r4 = new com.apple.android.music.radio2.o
            r4.<init>(r1, r2, r5, r0)
            r3.setOnLongClickListener(r4)
        L23:
            return
    }

    private static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$110(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            o7.E r1 = r1.albumPageViewController
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r1.j(r2, r4, r3, r0)
            return
    }

    private static final boolean addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$111(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            o7.E r1 = r1.albumPageViewController
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            boolean r1 = r1.q(r2, r4, r3, r0)
            return r1
    }

    private static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.v1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            r3 = 0
            if (r4 == 0) goto L6
            androidx.databinding.ViewDataBinding r4 = r4.f37500a
            goto L7
        L6:
            r4 = r3
        L7:
            boolean r0 = r4 instanceof p338q8.Me
            if (r0 == 0) goto Le
            r3 = r4
            q8.Me r3 = (p338q8.Me) r3
        Le:
            if (r3 == 0) goto L3e
            o7.h r4 = new o7.h
            r4.<init>(r1, r2, r5)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r3.f70586c0
            r0.setOnClickListener(r4)
            o7.i r4 = new o7.i
            r4.<init>(r1, r2, r5)
            r0.setOnLongClickListener(r4)
            com.apple.android.music.common.views.CustomTextView r2 = r3.f70587d0
            r3 = 2
            r2.setMaxLines(r3)
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            e.i r1 = r1.context
            android.content.res.Resources r1 = r1.getResources()
            r3 = 2131427342(0x7f0b000e, float:1.8476298E38)
            int r1 = r1.getInteger(r3)
            r2.height = r1
            r0.setLayoutParams(r2)
        L3e:
            return
    }

    private static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$114(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            o7.E r1 = r1.albumPageViewController
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r1.j(r2, r4, r3, r0)
            return
    }

    private static final boolean addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$115(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            o7.E r1 = r1.albumPageViewController
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            boolean r1 = r1.q(r2, r4, r3, r0)
            return r1
    }

    private static final void addExtraSection$lambda$124$lambda$123$lambda$122$lambda$121(java.lang.String r0, com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.v1 r2, com.airbnb.epoxy.AbstractC3235l.a r3) {
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            boolean r3 = r2 instanceof p338q8.Me
            if (r3 == 0) goto L9
            q8.Me r2 = (p338q8.Me) r2
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L32
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L14
            r0 = 2
            goto L15
        L14:
            r0 = 1
        L15:
            com.apple.android.music.common.views.CustomTextView r3 = r2.f70587d0
            r3.setMaxLines(r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r2.f70586c0
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            e.i r1 = r1.context
            android.content.res.Resources r1 = r1.getResources()
            r3 = 2131427343(0x7f0b000f, float:1.84763E38)
            int r1 = r1.getInteger(r3)
            r2.height = r1
            r0.setLayoutParams(r2)
        L32:
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.C3608i1 r0, com.airbnb.epoxy.AbstractC3235l.a r1) {
            buildModelsInternal$lambda$95$lambda$94$lambda$93(r0, r1)
            return
    }

    private final com.airbnb.epoxy.AbstractC3235l buildHeaderModelInternal(com.apple.android.music.mediaapi.models.Album r18) {
            r17 = this;
            r0 = r17
            r2 = r18
            r1 = 0
            r3 = 1
            com.apple.android.music.collection.mediaapi.controller.b r4 = r0.albumPresenter
            boolean r4 = r4.f38571b
            java.lang.String r8 = "Header"
            r9 = 0
            if (r4 == 0) goto Lb7
            r2.getTitle()
            r2.getId()
            java.util.Map r4 = r2.getAllArtworkTokens()
            java.util.Objects.toString(r4)
            com.apple.android.music.p r4 = new com.apple.android.music.p
            r4.<init>()
            r4.p(r8)
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r2.getAttributes()
            if (r5 == 0) goto L2f
            java.lang.String r5 = r5.getName()
            goto L30
        L2f:
            r5 = r9
        L30:
            r4.t()
            r4.f45691H = r5
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r2.getAttributes()
            if (r5 == 0) goto L40
            java.lang.String r5 = r5.getArtistName()
            goto L41
        L40:
            r5 = r9
        L41:
            r4.t()
            r4.f45692L = r5
            com.apple.android.music.collection.mediaapi.controller.b r5 = r0.albumPresenter
            com.apple.android.music.model.ArtworkVariantType r6 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            java.lang.String r3 = r5.e(r2, r6, r9, r3)
            if (r3 == 0) goto L59
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r5 = r0.liveImageUrls
            java.lang.String[] r6 = new java.lang.String[]{r3}
            r5.postValue(r6)
        L59:
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r5 = r0.liveImageUrls
            r4.t()
            r4.f45697x = r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r4.t()
            r4.f45698y = r5
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r2.getTrackEntities()
            int r5 = r0.getTrackCount(r2, r5)
            e.i r6 = r0.context
            android.content.res.Resources r6 = r6.getResources()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r8 = 2131886128(0x7f120030, float:1.9406826E38)
            java.lang.String r5 = r6.getQuantityString(r8, r5, r7)
            r4.t()
            r4.f45694Q = r5
            o7.A r5 = r0.callbacks
            if (r5 == 0) goto L99
            java.lang.Boolean r5 = r5.d(r2)
            if (r5 == 0) goto L99
            boolean r1 = r5.booleanValue()
        L99:
            r4.t()
            r4.f45693M = r1
            o7.n r1 = new o7.n
            r1.<init>(r3, r0, r2)
            r4.t()
            r4.f45696k = r1
            G4.f r1 = new G4.f
            r2 = 6
            r1.<init>(r2)
            r4.t()
            r4.l = r1
            r0.add(r4)
            return r9
        Lb7:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r2.getAttributes()
            if (r4 == 0) goto Lc3
            java.lang.Integer r4 = r4.getAudioTraits()
            r10 = r4
            goto Lc4
        Lc3:
            r10 = r9
        Lc4:
            com.apple.android.music.collection.mediaapi.controller.b r4 = r0.albumPresenter
            boolean r4 = r4.o(r2)
            r2.getTitle()
            r2.getId()
            java.lang.String r11 = ""
            if (r4 == 0) goto L28b
            com.apple.android.music.collection.mediaapi.controller.b r3 = r0.albumPresenter
            r3.getClass()
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r3 = com.apple.android.music.collection.mediaapi.controller.b.g(r2, r1)
            com.apple.android.music.collection.mediaapi.controller.b r4 = r0.albumPresenter
            com.apple.android.music.model.ArtworkVariantType r4 = r4.d(r2)
            com.apple.android.music.collection.mediaapi.controller.b r5 = r0.albumPresenter
            java.lang.String r5 = r5.f(r2)
            com.apple.android.music.collection.mediaapi.controller.b r6 = r0.albumPresenter
            com.apple.android.music.model.ArtworkVariantType r7 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            java.lang.String r1 = r6.e(r2, r7, r3, r1)
            r2.toString()
            boolean r6 = p202ja.C5143u0.c()
            if (r6 == 0) goto L10c
            if (r3 == 0) goto L102
            com.apple.android.music.mediaapi.models.internals.Artwork r6 = r3.getPreviewFrame()
            if (r6 != 0) goto L115
        L102:
            com.apple.android.music.collection.mediaapi.controller.b r6 = r0.albumPresenter
            r6.getClass()
            com.apple.android.music.mediaapi.models.internals.Artwork r6 = com.apple.android.music.collection.mediaapi.controller.b.i(r2)
            goto L115
        L10c:
            com.apple.android.music.collection.mediaapi.controller.b r6 = r0.albumPresenter
            r6.getClass()
            com.apple.android.music.mediaapi.models.internals.Artwork r6 = com.apple.android.music.collection.mediaapi.controller.b.i(r2)
        L115:
            m7.f r7 = r0.getArtworkColorScheme()
            int r7 = r7.b()
            byte[] r12 = kk.b.f62957a
            java.lang.String r12 = java.lang.Integer.toHexString(r7)
            java.lang.String r7 = "toHexString(this)"
            kotlin.jvm.internal.l.f(r12, r7)
            if (r6 == 0) goto L13c
            java.lang.String[] r7 = r6.getImageTraits()
            if (r7 == 0) goto L13c
            java.lang.String r13 = "hasTitle"
            boolean r7 = p042bi.n.N(r7, r13)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r13 = r7
            goto L13d
        L13c:
            r13 = r9
        L13d:
            java.lang.String r4 = r0.getMotionAssetUrl(r4, r5, r3)
            r5 = r1
            com.apple.android.music.collection.mediaapi.controller.b r1 = r0.albumPresenter
            m7.f r7 = r0.getArtworkColorScheme()
            boolean r7 = r7.d()
            r16 = r6
            r6 = r4
            r4 = r16
            int r1 = r1.l(r2, r3, r4, r5, r6, r7)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$d r3 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$d
            r3.<init>(r0, r2)
            r3.p(r8)
            e.i r4 = r0.context
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$g r7 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$g
            r7.<init>(r4)
            androidx.lifecycle.d0 r8 = new androidx.lifecycle.d0
            kotlin.jvm.internal.H r14 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r15 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r14 = r14.b(r15)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$h r15 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$h
            r15.<init>(r4)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$i r9 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$i
            r9.<init>(r4)
            r8.<init>(r14, r15, r7, r9)
            com.apple.android.music.common.MainActivityViewModel r4 = buildHeaderModelInternal$lambda$21$lambda$9(r8)
            androidx.lifecycle.MutableLiveData r4 = r4.getLiveStatusBarHeight()
            r3.t()
            r3.f38056L = r4
            java.lang.String r4 = r2.getTitle()
            r3.t()
            r3.f38059T = r4
            boolean r4 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r2)
            r3.t()
            r3.f38070e0 = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r2.getAttributes()
            if (r4 == 0) goto L1a5
            java.lang.String r4 = r4.getArtistName()
            goto L1a6
        L1a5:
            r4 = 0
        L1a6:
            r3.t()
            r3.f38060U = r4
            com.apple.android.music.collection.mediaapi.controller.b r4 = r0.albumPresenter
            java.lang.String r4 = r4.b(r2)
            if (r4 != 0) goto L1b4
            goto L1b5
        L1b4:
            r11 = r4
        L1b5:
            r3.t()
            r3.f38061V = r11
            com.apple.android.music.collection.mediaapi.controller.b r4 = r0.albumPresenter
            boolean r4 = r4.f38571b
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r3.t()
            r3.f38064Y = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r2.getAttributes()
            if (r4 == 0) goto L1de
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r4 = r4.getEditorialNotes()
            if (r4 == 0) goto L1de
            java.lang.String r4 = r4.getStandard()
            if (r4 == 0) goto L1de
            r3.t()
            r3.f38062W = r4
        L1de:
            m7.f r4 = r0.getArtworkColorScheme()
            int r4 = r4.b()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.t()
            r3.f38068c0 = r4
            m7.f r4 = r0.getArtworkColorScheme()
            boolean r4 = r4.d()
            r3.t()
            r3.f38066a0 = r4
            int r4 = com.apple.android.music.utils.F.o(r12)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.t()
            r3.f38069d0 = r4
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r4 = r0.liveImageUrls
            r3.t()
            r3.f38055H = r4
            if (r5 == 0) goto L21b
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r4 = r0.liveImageUrls
            java.lang.String[] r5 = new java.lang.String[]{r5}
            r4.postValue(r5)
        L21b:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.t()
            r3.f38071f0 = r1
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r13, r1)
            r3.t()
            r3.f38067b0 = r1
            int r1 = r2.getContentType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r3.t()
            r3.f38058Q = r1
            r3.t()
            r3.f38057M = r6
            r3.t()
            r3.f38063X = r10
            o7.A r1 = r0.callbacks
            if (r1 == 0) goto L255
            com.apple.android.music.collection.mediaapi.viewmodel.g r1 = r1.j()
            if (r1 == 0) goto L255
            com.apple.android.music.collection.mediaapi.viewmodel.b r9 = r1.getActionButtonState(r2)
            goto L256
        L255:
            r9 = 0
        L256:
            r3.t()
            r3.f38072g0 = r9
            com.apple.android.music.profiles.e r1 = new com.apple.android.music.profiles.e
            r1.<init>(r0, r2, r10)
            r3.t()
            r3.f38073k = r1
            C2.b r1 = new C2.b
            r2 = 8
            r1.<init>(r0, r2)
            r3.t()
            r3.l = r1
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$e r1 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$e
            r1.<init>()
            r3.t()
            r3.f38075y = r1
            C2.c r1 = new C2.c
            r2 = 9
            r1.<init>(r0, r2)
            r3.t()
            r3.f38074x = r1
            r0.add(r3)
            return r3
        L28b:
            com.airbnb.epoxy.l r4 = r0.cachedHeader
            boolean r5 = r4 instanceof com.apple.android.music.L
            if (r5 == 0) goto L299
            com.airbnb.epoxy.w[] r2 = new com.airbnb.epoxy.AbstractC3245w[r3]
            r2[r1] = r4
            r0.add(r2)
            return r4
        L299:
            com.apple.android.music.collection.mediaapi.controller.b r1 = r0.albumPresenter
            r1.getClass()
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r1 = com.apple.android.music.collection.mediaapi.controller.b.g(r2, r3)
            java.lang.String r4 = r0.staticUpsellBannerTitle
            if (r4 == 0) goto L2cf
            com.apple.android.music.o1 r5 = new com.apple.android.music.o1
            r5.<init>()
            java.lang.String r6 = "upsell-banner"
            r5.p(r6)
            r5.t()
            r5.f45681x = r4
            boolean r4 = r0.isDarkArtwork()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r5.t()
            r5.f45682y = r4
            C2.d r4 = new C2.d
            r4.<init>(r0)
            r5.t()
            r5.f45680k = r4
            r0.add(r5)
        L2cf:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$c r4 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$c
            r4.<init>(r0, r2)
            r4.p(r8)
            java.lang.String r5 = r2.getTitle()
            r4.t()
            r4.f38032Q = r5
            boolean r5 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r2)
            r4.t()
            r4.f38040a0 = r5
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r2.getAttributes()
            if (r5 == 0) goto L2f4
            java.lang.String r5 = r5.getArtistName()
            goto L2f5
        L2f4:
            r5 = 0
        L2f5:
            r4.t()
            r4.f38033T = r5
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r5 = r5.getResources()
            r6 = 2131034134(0x7f050016, float:1.7678777E38)
            r5.getBoolean(r6)
            com.apple.android.music.collection.mediaapi.controller.b r5 = r0.albumPresenter
            java.lang.String r5 = r5.b(r2)
            if (r5 != 0) goto L313
            goto L314
        L313:
            r11 = r5
        L314:
            r4.t()
            r4.f38034U = r11
            com.apple.android.music.collection.mediaapi.controller.b r5 = r0.albumPresenter
            boolean r5 = r5.f38571b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r4.t()
            r4.f38036W = r5
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r2.getAttributes()
            if (r5 == 0) goto L33d
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r5 = r5.getEditorialNotes()
            if (r5 == 0) goto L33d
            java.lang.String r5 = r5.getStandard()
            if (r5 == 0) goto L33d
            r4.t()
            r4.f38035V = r5
        L33d:
            com.apple.android.music.collection.mediaapi.controller.b r5 = r0.albumPresenter
            com.apple.android.music.model.ArtworkVariantType r5 = r5.h(r2)
            com.apple.android.music.collection.mediaapi.controller.b r6 = r0.albumPresenter
            java.lang.String r6 = r6.f(r2)
            java.lang.String r6 = r0.getMotionAssetUrl(r5, r6, r1)
            r2.toString()
            java.util.Objects.toString(r5)
            com.apple.android.music.collection.mediaapi.controller.b r5 = r0.albumPresenter
            com.apple.android.music.model.ArtworkVariantType r7 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            java.lang.String r1 = r5.e(r2, r7, r1, r3)
            if (r1 == 0) goto L366
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r3 = r0.liveImageUrls
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r3.postValue(r1)
        L366:
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r1 = r0.liveImageUrls
            r4.t()
            r4.f38046y = r1
            int r1 = r0.getArtworkBGColor()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r4.t()
            r4.f38029H = r1
            boolean r1 = r0.isDarkArtwork()
            r4.t()
            r4.f38041b0 = r1
            m7.f r1 = r0.getColorScheme()
            int r1 = r1.f65150j
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r4.t()
            r4.f38043d0 = r1
            r4.t()
            r4.f38030L = r6
            r4.t()
            r4.f38038Y = r10
            r1 = 2131232650(0x7f08078a, float:1.8081415E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r4.t()
            r4.f38031M = r1
            o7.A r1 = r0.callbacks
            if (r1 == 0) goto L3b7
            com.apple.android.music.collection.mediaapi.viewmodel.g r1 = r1.j()
            if (r1 == 0) goto L3b7
            com.apple.android.music.collection.mediaapi.viewmodel.b r9 = r1.getActionButtonState(r2)
            goto L3b8
        L3b7:
            r9 = 0
        L3b8:
            r4.t()
            r4.f38042c0 = r9
            o7.y r1 = new o7.y
            r1.<init>(r0, r2, r10)
            r4.t()
            r4.f38044k = r1
            C2.f r1 = new C2.f
            r1.<init>(r0)
            r4.t()
            r4.l = r1
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$f r1 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$f
            r1.<init>()
            r4.t()
            r4.f38045x = r1
            r0.add(r4)
            return r4
    }

    private static final void buildHeaderModelInternal$lambda$21$lambda$17(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2, com.apple.android.music.mediaapi.models.Album r3, java.lang.Integer r4, com.apple.android.music.L r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            r5 = 0
            if (r6 == 0) goto L6
            androidx.databinding.ViewDataBinding r6 = r6.f37500a
            goto L7
        L6:
            r6 = r5
        L7:
            boolean r7 = r6 instanceof p338q8.M3
            if (r7 == 0) goto Le
            q8.M3 r6 = (p338q8.M3) r6
            goto Lf
        Le:
            r6 = r5
        Lf:
            if (r6 == 0) goto L95
            com.apple.android.music.collection.mediaapi.controller.b r7 = r2.albumPresenter
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r1 = r2.liveImageUrls
            r7.getClass()
            com.apple.android.music.collection.mediaapi.controller.b.r(r3, r0, r1)
            android.view.TextureView r7 = r6.f70497m0
            java.lang.String r0 = "motionView"
            kotlin.jvm.internal.l.f(r7, r0)
            java.lang.String r0 = r6.f70503s0
            java.lang.String r1 = r3.getTitle()
            r2.startCatalogHeaderMotionIfNeeded(r7, r0, r1)
            com.apple.android.music.collection.mediaapi.controller.b r7 = r2.albumPresenter
            boolean r7 = r7.f38571b
            com.apple.android.music.common.views.CustomCheckBox r0 = r6.f70500p0
            if (r7 == 0) goto L48
            o7.A r7 = r2.callbacks
            if (r7 == 0) goto L44
            java.lang.Boolean r7 = r7.d(r3)
            if (r7 == 0) goto L44
            boolean r7 = r7.booleanValue()
            goto L45
        L44:
            r7 = 0
        L45:
            r0.setChecked(r7)
        L48:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = r2.pageData
            if (r7 == 0) goto L54
            o7.k r7 = new o7.k
            r7.<init>(r2, r3)
            r0.setOnCheckedChangeListener(r7)
        L54:
            o7.l r7 = new o7.l
            r0 = 0
            r7.<init>(r2, r0, r3)
            com.apple.android.music.common.views.CustomTextView r0 = r6.f70486b0
            r0.setOnClickListener(r7)
            q8.n1 r7 = r6.f70498n0
            java.lang.String r0 = "playbackButtonsUber"
            kotlin.jvm.internal.l.f(r7, r0)
            r2.setupPlaybackButtonListeners(r7)
            o7.m r7 = new o7.m
            r0 = 0
            r7.<init>(r2, r0, r3)
            com.apple.android.music.common.views.EditorsTextParagraph r3 = r6.f70488d0
            r3.setOnClickListener(r7)
            o7.A r3 = r2.callbacks
            if (r3 == 0) goto L7c
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
        L7c:
            r6.g0(r5)
            q8.Db r3 = r6.f70482X
            android.widget.LinearLayout r3 = r3.f69777X
            r2.setAudioBadgingListeners(r3)
            com.google.android.flexbox.FlexboxLayout r3 = r6.f70484Z
            java.lang.String r5 = "captionAndAudioBadgesFlexbox"
            kotlin.jvm.internal.l.f(r3, r5)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$j r5 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$j
            r5.<init>(r3, r6, r2, r4)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r3, r5)
        L95:
            return
    }

    private static final void buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$12(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.Album r2, android.widget.CompoundButton r3, boolean r4) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r4 == 0) goto L14
            o7.A r3 = r1.callbacks
            if (r3 == 0) goto L20
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.pageData
            kotlin.jvm.internal.l.d(r1)
            r3.g(r1, r2)
            return
        L14:
            o7.A r3 = r1.callbacks
            if (r3 == 0) goto L20
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.pageData
            kotlin.jvm.internal.l.d(r1)
            r3.n(r1, r2)
        L20:
            return
    }

    private static final void buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$13(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, android.view.View r2) {
            o7.E r0 = r0.albumPageViewController
            kotlin.jvm.internal.l.d(r2)
            r0.A(r1, r2)
            return
    }

    private static final void buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$14(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.Album r2, android.view.View r3) {
            o7.E r1 = r1.albumPageViewController
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            r0 = 0
            if (r3 == 0) goto Le
            java.lang.String r3 = r3.getName()
            goto Lf
        Le:
            r3 = r0
        Lf:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L1f
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r2 = r2.getEditorialNotes()
            if (r2 == 0) goto L1f
            java.lang.String r0 = r2.getStandard()
        L1f:
            r1.N0(r3, r0)
            return
    }

    private static final void buildHeaderModelInternal$lambda$21$lambda$19(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2, com.apple.android.music.L r3, com.airbnb.epoxy.AbstractC3235l.a r4) {
            r3 = 0
            if (r4 == 0) goto L6
            androidx.databinding.ViewDataBinding r4 = r4.f37500a
            goto L7
        L6:
            r4 = r3
        L7:
            boolean r0 = r4 instanceof p338q8.M3
            if (r0 == 0) goto Le
            q8.M3 r4 = (p338q8.M3) r4
            goto Lf
        Le:
            r4 = r3
        Lf:
            if (r4 == 0) goto L42
            com.apple.android.music.common.views.CustomTextView r0 = r4.f70485a0
            r1 = 0
            r0.setVisibility(r1)
            com.apple.android.music.common.views.CustomTextView r0 = r4.f70483Y
            r1 = 8
            r0.setVisibility(r1)
            q8.Db r0 = r4.f70482X
            android.widget.LinearLayout r0 = r0.f69777X
            r2.clearAudioBadgingListeners(r0)
            com.apple.android.music.common.views.CustomCheckBox r0 = r4.f70500p0
            r0.setOnCheckedChangeListener(r3)
            com.apple.android.music.common.views.CustomTextView r0 = r4.f70486b0
            r0.setOnClickListener(r3)
            com.apple.android.music.common.views.EditorsTextParagraph r0 = r4.f70488d0
            r0.setOnClickListener(r3)
            q8.n1 r0 = r4.f70498n0
            android.widget.LinearLayout r0 = r0.f73021Y
            if (r0 == 0) goto L3b
            goto L3c
        L3b:
            r0 = r3
        L3c:
            r2.clearPlaybackButtonListeners(r0)
            r4.g0(r3)
        L42:
            return
    }

    private static final void buildHeaderModelInternal$lambda$21$lambda$20(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.L r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            if (r3 == 0) goto Lc
            r1 = 1
            if (r3 == r1) goto L6
            return
        L6:
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r0.floatingElementsViewModel
            r0.setTopGradientVisible(r1)
            return
        Lc:
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = r0.floatingElementsViewModel
            r1 = 0
            r0.setTopGradientVisible(r1)
            return
    }

    private static final com.apple.android.music.common.MainActivityViewModel buildHeaderModelInternal$lambda$21$lambda$9(p020ai.k<com.apple.android.music.common.MainActivityViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.MainActivityViewModel r0 = (com.apple.android.music.common.MainActivityViewModel) r0
            return r0
    }

    private static final void buildHeaderModelInternal$lambda$33$lambda$32$lambda$31(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.o1 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            boolean r2 = r1 instanceof p338q8.AbstractC6016me
            if (r2 == 0) goto L9
            q8.me r1 = (p338q8.AbstractC6016me) r1
            goto La
        L9:
            r1 = 0
        La:
            if (r1 == 0) goto L17
            com.apple.android.music.profiles.V r2 = new com.apple.android.music.profiles.V
            r3 = 1
            r2.<init>(r0, r3)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f72983a0
            r0.setOnClickListener(r2)
        L17:
            return
    }

    private static final void buildHeaderModelInternal$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, android.view.View r1) {
            o7.E r0 = r0.albumPageViewController
            r0.h(r1)
            return
    }

    private static final void buildHeaderModelInternal$lambda$44$lambda$41(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.Album r2, java.lang.Integer r3, com.apple.android.music.K r4, com.airbnb.epoxy.AbstractC3235l.a r5, int r6) {
            r4 = 0
            if (r5 == 0) goto L6
            androidx.databinding.ViewDataBinding r5 = r5.f37500a
            goto L7
        L6:
            r5 = r4
        L7:
            boolean r6 = r5 instanceof p338q8.J3
            if (r6 == 0) goto Le
            q8.J3 r5 = (p338q8.J3) r5
            goto Lf
        Le:
            r5 = r4
        Lf:
            if (r5 == 0) goto L8f
            com.apple.android.music.collection.mediaapi.controller.b r6 = r1.albumPresenter
            boolean r6 = r6.f38571b
            com.apple.android.music.common.views.CustomCheckBox r0 = r5.f70237n0
            if (r6 == 0) goto L2c
            o7.A r6 = r1.callbacks
            if (r6 == 0) goto L28
            java.lang.Boolean r6 = r6.d(r2)
            if (r6 == 0) goto L28
            boolean r6 = r6.booleanValue()
            goto L29
        L28:
            r6 = 0
        L29:
            r0.setChecked(r6)
        L2c:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = r1.pageData
            if (r6 == 0) goto L38
            o7.w r6 = new o7.w
            r6.<init>(r1, r2)
            r0.setOnCheckedChangeListener(r6)
        L38:
            o7.x r6 = new o7.x
            r6.<init>(r1, r2)
            com.apple.android.music.common.views.CustomTextView r0 = r5.f70227d0
            r0.setOnClickListener(r6)
            q8.n1 r6 = r5.f70235l0
            java.lang.String r0 = "playbackButtons"
            kotlin.jvm.internal.l.f(r6, r0)
            r1.setupPlaybackButtonListeners(r6)
            o7.A r6 = r1.callbacks
            if (r6 == 0) goto L54
            androidx.lifecycle.C r4 = r6.getViewLifecycleOwner()
        L54:
            r5.g0(r4)
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r6 = r1.liveImageUrls
            r1.populateNonUberArtwork(r2, r4, r6)
            fb.a r4 = new fb.a
            r6 = 1
            r4.<init>(r1, r2, r6)
            com.apple.android.music.common.views.EditorsTextParagraph r6 = r5.f70229f0
            r6.setOnClickListener(r4)
            q8.Db r4 = r5.f70223Z
            android.widget.LinearLayout r4 = r4.f69777X
            r1.setAudioBadgingListeners(r4)
            android.view.TextureView r4 = r5.f70239p0
            java.lang.String r6 = "videoTexture"
            kotlin.jvm.internal.l.f(r4, r6)
            java.lang.String r6 = r5.f70242s0
            java.lang.String r2 = r2.getTitle()
            r1.startCatalogHeaderMotionIfNeeded(r4, r6, r2)
            com.google.android.flexbox.FlexboxLayout r2 = r5.f70225b0
            java.lang.String r4 = "captionAndAudioBadgesFlexbox"
            kotlin.jvm.internal.l.f(r2, r4)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$k r4 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$k
            r4.<init>(r2, r5, r1, r3)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r2, r4)
        L8f:
            return
    }

    private static final void buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$36(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.Album r2, android.widget.CompoundButton r3, boolean r4) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r4 == 0) goto L14
            o7.A r3 = r1.callbacks
            if (r3 == 0) goto L20
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.pageData
            kotlin.jvm.internal.l.d(r1)
            r3.g(r1, r2)
            return
        L14:
            o7.A r3 = r1.callbacks
            if (r3 == 0) goto L20
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.pageData
            kotlin.jvm.internal.l.d(r1)
            r3.n(r1, r2)
        L20:
            return
    }

    private static final void buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$37(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, android.view.View r2) {
            o7.E r0 = r0.albumPageViewController
            kotlin.jvm.internal.l.d(r2)
            r0.A(r1, r2)
            return
    }

    private static final void buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$38(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.Album r2, android.view.View r3) {
            o7.E r1 = r1.albumPageViewController
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r2.getAttributes()
            r0 = 0
            if (r3 == 0) goto Le
            java.lang.String r3 = r3.getName()
            goto Lf
        Le:
            r3 = r0
        Lf:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L1f
            com.apple.android.music.mediaapi.models.internals.EditorialNotes r2 = r2.getEditorialNotes()
            if (r2 == 0) goto L1f
            java.lang.String r0 = r2.getStandard()
        L1f:
            r1.N0(r3, r0)
            return
    }

    private static final void buildHeaderModelInternal$lambda$44$lambda$43(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2, com.apple.android.music.K r3, com.airbnb.epoxy.AbstractC3235l.a r4) {
            r3 = 0
            if (r4 == 0) goto L6
            androidx.databinding.ViewDataBinding r4 = r4.f37500a
            goto L7
        L6:
            r4 = r3
        L7:
            boolean r0 = r4 instanceof p338q8.J3
            if (r0 == 0) goto Le
            q8.J3 r4 = (p338q8.J3) r4
            goto Lf
        Le:
            r4 = r3
        Lf:
            if (r4 == 0) goto L44
            com.apple.android.music.common.views.CustomTextView r0 = r4.f70226c0
            r1 = 0
            r0.setVisibility(r1)
            com.apple.android.music.common.views.CustomTextView r0 = r4.f70224a0
            if (r0 == 0) goto L20
            r1 = 8
            r0.setVisibility(r1)
        L20:
            q8.Db r0 = r4.f70223Z
            android.widget.LinearLayout r0 = r0.f69777X
            r2.clearAudioBadgingListeners(r0)
            com.apple.android.music.common.views.CustomCheckBox r0 = r4.f70237n0
            r0.setOnCheckedChangeListener(r3)
            com.apple.android.music.common.views.CustomTextView r0 = r4.f70227d0
            r0.setOnClickListener(r3)
            com.apple.android.music.common.views.EditorsTextParagraph r0 = r4.f70229f0
            r0.setOnClickListener(r3)
            q8.n1 r0 = r4.f70235l0
            android.widget.LinearLayout r0 = r0.f73021Y
            if (r0 == 0) goto L3d
            goto L3e
        L3d:
            r0 = r3
        L3e:
            r2.clearPlaybackButtonListeners(r0)
            r4.g0(r3)
        L44:
            return
    }

    private static final void buildHeaderModelInternal$lambda$8$lambda$5(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, java.lang.String r2, com.apple.android.music.mediaapi.models.Album r3, com.apple.android.music.C3843p r4, com.airbnb.epoxy.AbstractC3235l.a r5, int r6) {
            r4 = 0
            if (r5 == 0) goto L6
            androidx.databinding.ViewDataBinding r5 = r5.f37500a
            goto L7
        L6:
            r5 = r4
        L7:
            boolean r6 = r5 instanceof p338q8.AbstractC6019n0
            if (r6 == 0) goto Le
            q8.n0 r5 = (p338q8.AbstractC6019n0) r5
            goto Lf
        Le:
            r5 = r4
        Lf:
            if (r5 == 0) goto L2f
            o7.j r6 = new o7.j
            r6.<init>(r1, r3)
            com.apple.android.music.common.views.CustomCheckBox r0 = r5.f73010c0
            r0.setOnCheckedChangeListener(r6)
            o7.A r6 = r1.callbacks
            if (r6 == 0) goto L23
            androidx.lifecycle.C r4 = r6.getViewLifecycleOwner()
        L23:
            r5.g0(r4)
            if (r2 != 0) goto L2f
            com.apple.android.music.model.ArtworkVariantType r2 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            androidx.lifecycle.MutableLiveData<java.lang.String[]> r4 = r1.liveImageUrls
            r1.populateNonUberArtwork(r3, r2, r4)
        L2f:
            return
    }

    private static final void buildHeaderModelInternal$lambda$8$lambda$5$lambda$4$lambda$3(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.Album r2, android.widget.CompoundButton r3, boolean r4) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r3, r0)
            if (r4 == 0) goto L14
            o7.A r3 = r1.callbacks
            if (r3 == 0) goto L20
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.pageData
            kotlin.jvm.internal.l.d(r1)
            r3.g(r1, r2)
            return
        L14:
            o7.A r3 = r1.callbacks
            if (r3 == 0) goto L20
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r1.pageData
            kotlin.jvm.internal.l.d(r1)
            r3.n(r1, r2)
        L20:
            return
    }

    private static final void buildHeaderModelInternal$lambda$8$lambda$7(com.apple.android.music.C3843p r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = 0
            if (r2 == 0) goto L6
            androidx.databinding.ViewDataBinding r2 = r2.f37500a
            goto L7
        L6:
            r2 = r1
        L7:
            boolean r0 = r2 instanceof p338q8.AbstractC6019n0
            if (r0 == 0) goto Le
            q8.n0 r2 = (p338q8.AbstractC6019n0) r2
            goto Lf
        Le:
            r2 = r1
        Lf:
            if (r2 == 0) goto L19
            com.apple.android.music.common.views.CustomCheckBox r0 = r2.f73010c0
            r0.setOnCheckedChangeListener(r1)
            r2.g0(r1)
        L19:
            return
    }

    private final void buildModelsInternal(com.apple.android.music.mediaapi.models.Album r20) {
            r19 = this;
            r1 = r19
            r6 = 1
            android.os.Bundle r0 = r1.arguments
            if (r0 == 0) goto L12
            java.lang.String r2 = "KEY_COLLECTION_ID"
            java.lang.String r3 = r20.catalogId()
            r0.putString(r2, r3)
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L12:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r20.getAttributes()
            r7 = 0
            if (r0 == 0) goto L25
            java.lang.Boolean r0 = r0.isMasteredForItunes()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            r8 = r0
            goto L26
        L25:
            r8 = r7
        L26:
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r20.getTrackEntities()
            java.util.Map r0 = r20.getRelationships()
            if (r0 == 0) goto L40
            java.lang.String r2 = "tracks"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L40
            java.util.Map r0 = r0.getIdsToIndex()
            r3 = r0
            goto L41
        L40:
            r3 = 0
        L41:
            if (r5 == 0) goto L406
            int r10 = r5.length
            r4 = r7
            r11 = r4
        L46:
            if (r11 >= r10) goto L400
            r2 = r5[r11]
            int r12 = r4 + 1
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 != 0) goto L5b
            r2.getId()
            r4 = r3
            r9 = r5
        L57:
            r3 = r20
            goto L3fa
        L5b:
            int r0 = r2.getContentType()
            r13 = 35
            if (r0 != r13) goto L1bc
            com.apple.android.music.J r13 = new com.apple.android.music.J
            r13.<init>()
            int r0 = r1.getInstanceCount(r2)
            java.lang.String r14 = r2.getId()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r9 = "albumWorkItem:"
            r15.<init>(r9)
            r15.append(r14)
            java.lang.String r9 = "-"
            r15.append(r9)
            r15.append(r0)
            java.lang.String r0 = ":listItem"
            r15.append(r0)
            java.lang.String r0 = r15.toString()
            r13.p(r0)
            java.lang.String r0 = r2.getTitle()
            if (r0 == 0) goto L99
            r13.t()
            r13.f38024x = r0
        L99:
            java.lang.Object r0 = p042bi.n.W(r12, r5)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            if (r0 == 0) goto Lac
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto Lac
            java.lang.String r0 = r0.getArtistName()
            goto Lad
        Lac:
            r0 = 0
        Lad:
            java.lang.Object r9 = p042bi.n.W(r12, r5)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto Lc0
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
            if (r9 == 0) goto Lc0
            java.lang.String r9 = r9.getComposerName()
            goto Lc1
        Lc0:
            r9 = 0
        Lc1:
            com.apple.android.music.mediaapi.models.internals.Attributes r14 = r2.getAttributes()
            if (r14 == 0) goto Lcc
            java.lang.String r14 = r14.getArtistName()
            goto Lcd
        Lcc:
            r14 = 0
        Lcd:
            if (r14 != 0) goto Lda
            com.apple.android.music.mediaapi.models.internals.Attributes r14 = r2.getAttributes()
            if (r14 == 0) goto Lda
            r14.setArtistName(r0)
            kotlin.Unit r14 = kotlin.Unit.f62964a
        Lda:
            com.apple.android.music.mediaapi.models.internals.Attributes r14 = r20.getAttributes()
            if (r14 == 0) goto Le5
            java.lang.String r14 = r14.getArtistName()
            goto Le6
        Le5:
            r14 = 0
        Le6:
            boolean r14 = kotlin.jvm.internal.l.c(r14, r0)
            r15 = 2132017803(0x7f14028b, float:1.9673895E38)
            if (r14 != 0) goto L13a
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r2.getAttributes()
            if (r9 == 0) goto Lfa
            java.lang.String r9 = r9.getComposerName()
            goto Lfb
        Lfa:
            r9 = 0
        Lfb:
            if (r9 == 0) goto L122
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r2.getAttributes()
            if (r9 == 0) goto L16d
            e.i r14 = r1.context
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r2.getAttributes()
            if (r15 == 0) goto L110
            java.lang.String r15 = r15.getComposerName()
            goto L111
        L110:
            r15 = 0
        L111:
            java.lang.Object[] r0 = new java.lang.Object[]{r15, r0}
            r15 = 2132017918(0x7f1402fe, float:1.9674128E38)
            java.lang.String r0 = r14.getString(r15, r0)
            r9.setSubtitle(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L16d
        L122:
            if (r0 == 0) goto L16d
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r2.getAttributes()
            if (r9 == 0) goto L16d
            e.i r14 = r1.context
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r0 = r14.getString(r15, r0)
            r9.setSubtitle(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L16d
        L13a:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L146
            java.lang.String r0 = r0.getComposerName()
            if (r0 != 0) goto L147
        L146:
            r0 = r9
        L147:
            if (r0 == 0) goto L16d
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L16d
            e.i r14 = r1.context
            com.apple.android.music.mediaapi.models.internals.Attributes r17 = r2.getAttributes()
            if (r17 == 0) goto L160
            java.lang.String r17 = r17.getComposerName()
            if (r17 != 0) goto L15e
            goto L160
        L15e:
            r9 = r17
        L160:
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r9 = r14.getString(r15, r9)
            r0.setSubtitle(r9)
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L16d:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L178
            java.lang.String r0 = r0.getSubtitle()
            goto L179
        L178:
            r0 = 0
        L179:
            if (r0 == 0) goto L18c
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L186
            java.lang.String r0 = r0.getSubtitle()
            goto L187
        L186:
            r0 = 0
        L187:
            r13.t()
            r13.f38025y = r0
        L18c:
            boolean r0 = r1.isDarkArtwork()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r13.t()
            r13.f38022H = r0
            o7.r r0 = new o7.r
            r2 = r1
            r1 = r4
            r4 = r3
            r3 = r20
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r2
            r3 = r4
            r9 = r5
            r13.t()
            r13.f38023k = r0
            A6.f r0 = new A6.f
            r2 = 3
            r0.<init>(r2)
            r13.t()
            r13.l = r0
            r1.add(r13)
            r4 = r3
            goto L57
        L1bc:
            r9 = r5
            r2.getTitle()
            r2.getId()
            r2.isFavorite()
            q7.c r13 = new q7.c
            r13.<init>(r2)
            java.lang.String r0 = r1.constructTrackItemId(r2)
            r13.p(r0)
            java.lang.String r0 = r2.getId()
            if (r0 == 0) goto L1e3
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.util.Map<java.lang.String, java.lang.Integer> r14 = r1.idsToIndex
            r14.put(r0, r5)
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L1e3:
            java.lang.String r0 = r1.getItemTitle(r2)
            if (r0 == 0) goto L1ee
            r13.t()
            r13.l = r0
        L1ee:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L1f9
            java.lang.Integer r0 = r0.getTrackNumber()
            goto L1fa
        L1f9:
            r0 = 0
        L1fa:
            if (r0 == 0) goto L211
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L207
            java.lang.Integer r0 = r0.getTrackNumber()
            goto L208
        L207:
            r0 = 0
        L208:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r13.t()
            r13.f69415L = r0
        L211:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L226
            java.lang.Boolean r0 = r0.isPlaying()
            if (r0 == 0) goto L226
            boolean r0 = r0.booleanValue()
            r13.t()
            r13.f69414H = r0
        L226:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L231
            java.lang.String r0 = r0.getContentRating()
            goto L232
        L231:
            r0 = 0
        L232:
            if (r0 == 0) goto L23d
            int r0 = r0.length()
            if (r0 != 0) goto L23b
            goto L23d
        L23b:
            r0 = r7
            goto L23e
        L23d:
            r0 = r6
        L23e:
            r0 = r0 ^ r6
            r13.t()
            r13.f69418T = r0
            boolean r0 = r2.isAvailable()
            r13.t()
            r13.f69421W = r0
            com.apple.android.music.collection.mediaapi.controller.b r0 = r1.albumPresenter
            boolean r0 = r0.f38571b
            r13.t()
            r13.f69419U = r0
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L26b
            java.lang.Boolean r0 = r0.isPreviewPlaying()
            if (r0 == 0) goto L26b
            boolean r0 = r0.booleanValue()
            r13.t()
            r13.f69426b0 = r0
        L26b:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L280
            java.lang.Float r0 = r0.getPreviewProgress()
            if (r0 == 0) goto L280
            float r0 = r0.floatValue()
            r13.t()
            r13.f69427c0 = r0
        L280:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L299
            java.lang.Long r0 = r0.getDurationInMillis()
            if (r0 == 0) goto L299
            long r14 = r0.longValue()
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.controller.b.c.d(r14)
            r13.t()
            r13.f69416M = r0
        L299:
            o7.A r0 = r1.callbacks
            if (r0 == 0) goto L2a8
            com.apple.android.music.collection.mediaapi.viewmodel.g r0 = r0.j()
            if (r0 == 0) goto L2a8
            java.lang.String r0 = r0.getHighlightedTrackId()
            goto L2a9
        L2a8:
            r0 = 0
        L2a9:
            r13.t()
            r13.f69417Q = r0
            com.apple.android.music.collection.mediaapi.controller.b r0 = r1.albumPresenter
            boolean r0 = r0.f38571b
            if (r0 == 0) goto L2c7
            o7.A r0 = r1.callbacks
            if (r0 == 0) goto L2c7
            java.lang.Boolean r0 = r0.isItemInSession(r2)
            if (r0 == 0) goto L2c7
            boolean r0 = r0.booleanValue()
            r13.t()
            r13.f69420V = r0
        L2c7:
            java.lang.String r0 = r1.getTrackSubTitle(r2)
            if (r0 == 0) goto L2d2
            r13.t()
            r13.f69437x = r0
        L2d2:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L2dd
            java.lang.String r0 = r0.getArtistName()
            goto L2de
        L2dd:
            r0 = 0
        L2de:
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r20.getAttributes()
            if (r5 == 0) goto L2e9
            java.lang.String r5 = r5.getArtistName()
            goto L2ea
        L2e9:
            r5 = 0
        L2ea:
            boolean r0 = Gj.w.y(r0, r5, r7)
            if (r0 != 0) goto L30a
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.Song
            if (r0 == 0) goto L2f8
            r0 = r2
            com.apple.android.music.mediaapi.models.Song r0 = (com.apple.android.music.mediaapi.models.Song) r0
            goto L2f9
        L2f8:
            r0 = 0
        L2f9:
            if (r0 == 0) goto L300
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getParentEntity()
            goto L301
        L300:
            r0 = 0
        L301:
            boolean r0 = r0 instanceof com.apple.android.music.mediaapi.models.Work
            if (r0 != 0) goto L30a
            r13.t()
            r13.f69422X = r6
        L30a:
            java.lang.String r0 = r2.getType()
            com.apple.android.music.mediaapi.models.Type r5 = com.apple.android.music.mediaapi.models.Type.MUSIC_VIDEOS
            java.lang.String r5 = r5.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r5)
            if (r0 == 0) goto L31f
            r13.t()
            r13.f69423Y = r6
        L31f:
            boolean r0 = r2.isAvailable()
            if (r0 == 0) goto L344
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r2.getLibraryAttributes()
            if (r0 == 0) goto L341
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.Song
            if (r0 != 0) goto L333
            boolean r0 = r2 instanceof com.apple.android.music.mediaapi.models.MusicVideo
            if (r0 == 0) goto L341
        L333:
            com.apple.android.music.download.controller.a r0 = com.apple.android.music.download.controller.a.f43025a
            r0.getClass()
            int r0 = com.apple.android.music.download.controller.a.i(r2)
            r13.t()
            r13.f69424Z = r0
        L341:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L34b
        L344:
            r13.t()
            r0 = 100
            r13.f69424Z = r0
        L34b:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r2.getLibraryAttributes()
            if (r0 == 0) goto L368
            boolean r0 = r0.isDownloaded()
            if (r0 != r6) goto L368
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L37d
            r5 = 0
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r0.setDownloadProgress(r5)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L37d
        L368:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r2.getAttributes()
            if (r0 == 0) goto L37d
            java.lang.Float r0 = r0.getDownloadProgress()
            if (r0 == 0) goto L37d
            float r0 = r0.floatValue()
            r13.t()
            r13.f69425a0 = r0
        L37d:
            o7.A r0 = r1.callbacks
            if (r0 == 0) goto L386
            com.apple.android.music.collection.mediaapi.viewmodel.g r0 = r0.j()
            goto L387
        L386:
            r0 = 0
        L387:
            boolean r5 = r0 instanceof com.apple.android.music.common.BaseViewModel
            if (r5 == 0) goto L38e
            com.apple.android.music.common.BaseViewModel r0 = (com.apple.android.music.common.BaseViewModel) r0
            goto L38f
        L38e:
            r0 = 0
        L38f:
            if (r0 == 0) goto L399
            boolean r0 = r0.getHasNetworkConnection()
            if (r0 != 0) goto L399
            r0 = r6
            goto L39a
        L399:
            r0 = r7
        L39a:
            r13.t()
            r13.f69428d0 = r0
            boolean r0 = r2.isPopular()
            r13.t()
            r13.f69438y = r0
            boolean r0 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r2)
            r13.t()
            r13.f69429e0 = r0
            m7.f r0 = r1.getColorScheme()
            r13.t()
            r13.f69430f0 = r0
            o7.s r0 = new o7.s
            r5 = r20
            r0.<init>(r1, r2, r3, r4, r5)
            r18 = r5
            r5 = r0
            r0 = r4
            r4 = r3
            r3 = r18
            r13.t()
            com.airbnb.epoxy.q0 r14 = new com.airbnb.epoxy.q0
            r14.<init>(r5)
            r13.f69431g0 = r14
            o7.t r5 = new o7.t
            r5.<init>(r1, r3, r2, r0)
            r13.t()
            com.airbnb.epoxy.q0 r0 = new com.airbnb.epoxy.q0
            r0.<init>(r5)
            r13.f69432h0 = r0
            com.apple.android.music.common.actionsheet.a0 r0 = new com.apple.android.music.common.actionsheet.a0
            r0.<init>(r6, r3, r1, r2)
            r13.t()
            r13.f69439l0 = r0
            G4.A r0 = new G4.A
            r2 = 8
            r0.<init>(r2)
            r13.t()
            r13.f69440m0 = r0
            r1.add(r13)
        L3fa:
            int r11 = r11 + r6
            r3 = r4
            r5 = r9
            r4 = r12
            goto L46
        L400:
            r3 = r20
            r9 = r5
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L409
        L406:
            r3 = r20
            r9 = r5
        L409:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r3.getAttributes()
            if (r0 == 0) goto L41a
            java.lang.Integer r0 = r0.getTrackCount()
            if (r0 == 0) goto L41a
            int r0 = r0.intValue()
            goto L41b
        L41a:
            r0 = r7
        L41b:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r3.getLibraryAttributes()
            boolean r4 = r2 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r4 == 0) goto L426
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r2
            goto L427
        L426:
            r2 = 0
        L427:
            if (r2 == 0) goto L432
            int r2 = r2.getLibraryItemCount()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L433
        L432:
            r2 = 0
        L433:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r3.getLibraryAttributes()
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r5 == 0) goto L43e
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
            goto L43f
        L43e:
            r4 = 0
        L43f:
            if (r4 == 0) goto L446
            int r4 = r4.getDownloadedItemCount()
            goto L447
        L446:
            r4 = r7
        L447:
            if (r2 == 0) goto L44e
            int r2 = r2.intValue()
            goto L44f
        L44e:
            r2 = r0
        L44f:
            com.apple.android.music.q r5 = new com.apple.android.music.q
            r5.<init>()
            java.lang.String r10 = "footer"
            r5.p(r10)
            r5.t()
            r5.f47972k = r8
            boolean r8 = r1.isDarkArtwork()
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            r5.t()
            r5.l = r8
            int r8 = r1.getArtworkBGColor()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r5.t()
            r5.f47973x = r8
            int r8 = r1.getTrackCount(r3, r9)
            long r9 = r19.getDurationInMillis(r20)
            com.apple.android.music.collection.mediaapi.controller.b r11 = r1.albumPresenter
            java.lang.String r8 = r11.c(r8, r9)
            r5.t()
            r5.f47974y = r8
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r3.getAttributes()
            if (r8 == 0) goto L4a8
            java.util.Date r8 = r8.getReleaseDate()
            if (r8 == 0) goto L4a8
            com.apple.android.music.collection.mediaapi.controller.b r9 = r1.albumPresenter
            r9.getClass()
            java.text.DateFormat r9 = r9.f38574e
            java.lang.String r8 = r9.format(r8)
            java.lang.String r9 = "format(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            goto L4a9
        L4a8:
            r8 = 0
        L4a9:
            r5.t()
            r5.f47968H = r8
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r3.getAttributes()
            if (r8 == 0) goto L4b9
            java.lang.String r8 = r8.getCopyright()
            goto L4ba
        L4b9:
            r8 = 0
        L4ba:
            r5.t()
            r5.f47969L = r8
            com.apple.android.music.collection.mediaapi.controller.b r8 = r1.albumPresenter
            boolean r8 = r8.f38571b
            if (r8 != 0) goto L4cc
            int r8 = r1.launchMode
            if (r8 == 0) goto L4d0
            if (r8 != r6) goto L4cc
            goto L4d0
        L4cc:
            r17 = r6
            goto L583
        L4d0:
            java.util.Map r8 = r3.getRelationships()
            if (r8 == 0) goto L4df
            java.lang.String r9 = "record-labels"
            java.lang.Object r8 = r8.get(r9)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            goto L4e0
        L4df:
            r8 = 0
        L4e0:
            if (r8 == 0) goto L4ea
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r8.getEntities()
            if (r9 == 0) goto L4ea
            int r9 = r9.length
            goto L4eb
        L4ea:
            r9 = r7
        L4eb:
            if (r9 <= 0) goto L578
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            if (r8 == 0) goto L500
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r8.getEntities()
            if (r10 == 0) goto L500
            int r10 = r10.length
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            goto L501
        L500:
            r10 = 0
        L501:
            r5.t()
            r5.f47970M = r10
            if (r8 == 0) goto L570
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getEntities()
            if (r8 == 0) goto L570
            int r10 = r8.length
            r11 = r7
        L510:
            if (r11 >= r10) goto L56b
            r12 = r8[r11]
            e.i r13 = r1.context
            android.view.LayoutInflater r13 = android.view.LayoutInflater.from(r13)
            q8.W2 r14 = androidx.databinding.g.f30585b
            r15 = 2131558483(0x7f0d0053, float:1.8742283E38)
            r17 = r6
            r6 = 0
            androidx.databinding.ViewDataBinding r13 = androidx.databinding.g.d(r13, r15, r6, r7, r14)
            q8.t0 r13 = (p338q8.AbstractC6120t0) r13
            android.text.SpannableStringBuilder r6 = new android.text.SpannableStringBuilder
            com.apple.android.music.mediaapi.models.internals.Attributes r14 = r12.getAttributes()
            if (r14 == 0) goto L536
            java.lang.String r14 = r14.getName()
            if (r14 != 0) goto L538
        L536:
            java.lang.String r14 = ""
        L538:
            r6.<init>(r14)
            r13.q0(r6)
            boolean r6 = r1.isDarkArtwork()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r13.p0(r6)
            int r6 = r1.getArtworkBGColor()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r13.o0(r6)
            android.view.View r6 = r13.f30564d
            java.lang.String r13 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r6, r13)
            o7.u r13 = new o7.u
            r13.<init>(r1, r12)
            r6.setOnClickListener(r13)
            r9.add(r6)
            int r11 = r11 + 1
            r6 = r17
            goto L510
        L56b:
            r17 = r6
            kotlin.Unit r6 = kotlin.Unit.f62964a
            goto L572
        L570:
            r17 = r6
        L572:
            r5.t()
            r5.f47971Q = r9
            goto L583
        L578:
            r17 = r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            r5.t()
            r5.f47970M = r6
        L583:
            r1.add(r5)
            o7.A r5 = r1.callbacks
            java.util.Objects.toString(r5)
            if (r0 <= r4) goto L5a5
            o7.A r4 = r1.callbacks
            if (r4 == 0) goto L59f
            boolean r4 = r4.isShowOfflineContentOnly()
            r5 = r17
            if (r4 != r5) goto L59c
            r17 = r5
            goto L5a2
        L59c:
            r17 = r7
            goto L5a2
        L59f:
            r5 = r17
            goto L59c
        L5a2:
            if (r17 != 0) goto L5b3
            goto L5a7
        L5a5:
            r5 = r17
        L5a7:
            if (r0 <= r2) goto L5e6
            int r0 = r1.launchMode
            if (r0 != r5) goto L5e6
            com.apple.android.music.collection.mediaapi.controller.b r0 = r1.albumPresenter
            boolean r0 = r0.f38571b
            if (r0 != 0) goto L5e6
        L5b3:
            com.apple.android.music.i1 r0 = new com.apple.android.music.i1
            r0.<init>()
            java.lang.String r2 = "showCompleteAlbum"
            r0.p(r2)
            com.apple.android.music.model.BaseCollectionItemView r2 = new com.apple.android.music.model.BaseCollectionItemView
            r2.<init>()
            boolean r2 = r1.isDarkArtwork()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.t()
            r0.f43283x = r2
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$l r2 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$l
            r2.<init>(r1)
            r0.t()
            r0.f43282k = r2
            A6.m r2 = new A6.m
            r2.<init>()
            r0.t()
            r0.l = r2
            r1.add(r0)
        L5e6:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.util.Map r0 = r3.getViews()
            if (r0 == 0) goto L5f7
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5f5
            goto L5f7
        L5f5:
            r0 = r7
            goto L5f8
        L5f7:
            r0 = 1
        L5f8:
            if (r0 != 0) goto L733
            com.apple.android.music.mediaapi.models.internals.Meta r0 = r3.getMeta()
            if (r0 == 0) goto L66d
            com.apple.android.music.mediaapi.models.internals.Views r0 = r0.getViews()
            if (r0 == 0) goto L66d
            java.lang.String[] r0 = r0.getOrder()
            if (r0 == 0) goto L66d
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r4 = r0.length
            r5 = r7
        L613:
            if (r5 >= r4) goto L66f
            r6 = r0[r5]
            java.util.Map r8 = r3.getViews()
            if (r8 == 0) goto L63a
            java.lang.Object r8 = r8.get(r6)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            if (r8 != 0) goto L626
            goto L63a
        L626:
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r8.getEntities()
            if (r9 == 0) goto L637
            int r9 = r9.length
            if (r9 != 0) goto L631
            r9 = 1
            goto L632
        L631:
            r9 = r7
        L632:
            if (r9 == 0) goto L635
            goto L637
        L635:
            r9 = r7
            goto L638
        L637:
            r9 = 1
        L638:
            if (r9 == 0) goto L63c
        L63a:
            r6 = 0
            goto L663
        L63c:
            com.apple.android.music.collection.mediaapi.controller.b r9 = r1.albumPresenter
            boolean r9 = r9.f38571b
            if (r9 == 0) goto L65d
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r8.getEntities()
            if (r9 == 0) goto L659
            java.lang.Object r9 = p042bi.n.S(r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto L659
            int r9 = r9.getContentType()
            r10 = 6
            if (r9 != r10) goto L659
            r9 = 1
            goto L65a
        L659:
            r9 = r7
        L65a:
            if (r9 == 0) goto L65d
            goto L63a
        L65d:
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r6, r8)
            r6 = r9
        L663:
            if (r6 == 0) goto L668
            r2.add(r6)
        L668:
            r17 = 1
            int r5 = r5 + 1
            goto L613
        L66d:
            bi.x r2 = p042bi.x.f36258a
        L66f:
            r0 = r2
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            r3 = r7
        L677:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L733
            java.lang.Object r4 = r0.next()
            r17 = 1
            int r6 = r3 + 1
            if (r3 < 0) goto L72d
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r5 = r4.component1()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r4.component2()
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            e.i r8 = r1.context
            com.apple.android.music.collection.mediaapi.controller.b r9 = r1.albumPresenter
            boolean r9 = r9.f38571b
            int r10 = r1.getArtworkBGColor()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            if (r9 == 0) goto L6a7
        L6a5:
            r12 = r7
            goto L6ab
        L6a7:
            if (r3 != 0) goto L6a5
            r12 = r17
        L6ab:
            if (r9 == 0) goto L6af
            r9 = 0
            goto L6b1
        L6af:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
        L6b1:
            if (r12 == 0) goto L6bf
            android.content.res.Resources r8 = r8.getResources()
            r13 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r8 = r8.getDimension(r13)
            goto L6ca
        L6bf:
            android.content.res.Resources r8 = r8.getResources()
            r13 = 2131166627(0x7f0705a3, float:1.7947505E38)
            float r8 = r8.getDimension(r13)
        L6ca:
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            boolean r14 = kotlin.jvm.internal.l.c(r9, r13)
            if (r14 == 0) goto L6dc
            r14 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r15 = 1025758986(0x3d23d70a, float:0.04)
            int r10 = com.apple.android.music.utils.F.l(r15, r10, r14)
            goto L6dd
        L6dc:
            r10 = r7
        L6dd:
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            boolean r14 = kotlin.jvm.internal.l.c(r9, r14)
            if (r14 != 0) goto L6f6
            boolean r13 = kotlin.jvm.internal.l.c(r9, r13)
            if (r13 == 0) goto L6ec
            goto L6f6
        L6ec:
            if (r9 != 0) goto L6f0
            r11 = 0
            goto L6f6
        L6f0:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L6f6:
            m7.j r9 = new m7.j
            r9.<init>(r8, r12, r10, r11)
            if (r12 == 0) goto L71c
            com.apple.android.music.I1 r8 = new com.apple.android.music.I1
            r8.<init>()
            java.lang.String r11 = "relatedContentSpacer"
            r8.p(r11)
            e.i r11 = r1.context
            android.content.res.Resources r11 = r11.getResources()
            r12 = 2131166148(0x7f0703c4, float:1.7946533E38)
            float r11 = r11.getDimension(r12)
            r8.t()
            r8.f38021k = r11
            r1.add(r8)
        L71c:
            r1.addExtraSection(r5, r4, r9)
            int r4 = p042bi.o.s(r2)
            if (r3 != r4) goto L72a
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r1.floatingElementsViewModel
            r3.setContainerBottomGradientOverlayColor(r10)
        L72a:
            r3 = r6
            goto L677
        L72d:
            p042bi.o.z()
            r16 = 0
            throw r16
        L733:
            return
    }

    private static final void buildModelsInternal$lambda$87$lambda$69$lambda$66(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r6, com.apple.android.music.mediaapi.models.MediaEntity[] r7, int r8, java.util.Map r9, com.apple.android.music.mediaapi.models.Album r10, com.apple.android.music.J r11, com.airbnb.epoxy.AbstractC3235l.a r12, int r13) {
            androidx.databinding.ViewDataBinding r11 = r12.f37500a
            boolean r12 = r11 instanceof p338q8.M1
            r13 = 0
            if (r12 == 0) goto La
            q8.M1 r11 = (p338q8.M1) r11
            goto Lb
        La:
            r11 = r13
        Lb:
            if (r11 == 0) goto L27
            o7.A r12 = r6.callbacks
            if (r12 == 0) goto L15
            androidx.lifecycle.C r13 = r12.getViewLifecycleOwner()
        L15:
            r11.g0(r13)
            o7.v r0 = new o7.v
            r2 = r6
            r5 = r7
            r1 = r8
            r4 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            android.view.View r6 = r11.f30564d
            r6.setOnClickListener(r0)
        L27:
            return
    }

    private static final void buildModelsInternal$lambda$87$lambda$69$lambda$66$lambda$65$lambda$64(com.apple.android.music.mediaapi.models.MediaEntity[] r6, int r7, com.apple.android.music.collection.mediaapi.controller.AlbumPageController r8, java.util.Map r9, com.apple.android.music.mediaapi.models.Album r10, android.view.View r11) {
            int r0 = r7 + 1
            java.lang.Object r6 = p042bi.n.W(r0, r6)
            r2 = r6
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            if (r2 != 0) goto Lc
            return
        Lc:
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r2.getAttributes()
            if (r6 != 0) goto L13
            return
        L13:
            int r4 = r8.getMediaEntityIndex(r2, r9, r7)
            com.apple.android.music.mediaapi.models.internals.Attributes r6 = r2.getAttributes()
            if (r6 == 0) goto L20
            r6.getName()
        L20:
            o7.E r0 = r8.albumPageViewController
            kotlin.jvm.internal.l.d(r11)
            android.os.Bundle r5 = r8.arguments
            r1 = r10
            r3 = r11
            r0.L0(r1, r2, r3, r4, r5)
            return
    }

    private static final void buildModelsInternal$lambda$87$lambda$69$lambda$68(com.apple.android.music.J r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            boolean r2 = r1 instanceof p338q8.M1
            r0 = 0
            if (r2 == 0) goto La
            q8.M1 r1 = (p338q8.M1) r1
            goto Lb
        La:
            r1 = r0
        Lb:
            if (r1 == 0) goto L15
            r1.g0(r0)
            android.view.View r1 = r1.f30564d
            r1.setOnClickListener(r0)
        L15:
            return
    }

    private static final void buildModelsInternal$lambda$87$lambda$86$lambda$79(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r6, com.apple.android.music.mediaapi.models.MediaEntity r7, java.util.Map r8, int r9, com.apple.android.music.mediaapi.models.Album r10, p337q7.c r11, p337q7.a r12, android.view.View r13, int r14) {
            com.apple.android.music.collection.mediaapi.controller.b r11 = r6.albumPresenter
            boolean r11 = r11.f38571b
            if (r11 != 0) goto L24
            int r4 = r6.getMediaEntityIndex(r7, r8, r9)
            r7.getId()
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r7.getAttributes()
            if (r8 == 0) goto L16
            r8.getName()
        L16:
            o7.E r0 = r6.albumPageViewController
            kotlin.jvm.internal.l.d(r13)
            android.os.Bundle r5 = r6.arguments
            r2 = r7
            r1 = r10
            r3 = r13
            r0.L0(r1, r2, r3, r4, r5)
            return
        L24:
            r2 = r7
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r6.currentlyPreviewingSuggestedItem
            boolean r7 = kotlin.jvm.internal.l.c(r7, r2)
            if (r7 != 0) goto L54
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r6.currentlyPreviewingSuggestedItem
            if (r7 == 0) goto L42
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
            if (r7 == 0) goto L42
            java.lang.Boolean r7 = r7.isPreviewPlaying()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            goto L43
        L42:
            r7 = 0
        L43:
            if (r7 == 0) goto L54
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r6.currentlyPreviewingSuggestedItem
            if (r7 == 0) goto L54
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r7.getAttributes()
            if (r7 == 0) goto L54
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r7.setPreviewPlaying(r8)
        L54:
            o7.A r7 = r6.callbacks
            if (r7 == 0) goto L5b
            r7.k(r2)
        L5b:
            r6.currentlyPreviewingSuggestedItem = r2
            return
    }

    private static final boolean buildModelsInternal$lambda$87$lambda$86$lambda$80(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, p337q7.c r4, p337q7.a r5, android.view.View r6, int r7) {
            r4 = r0
            o7.E r0 = r4.albumPageViewController
            kotlin.jvm.internal.l.d(r6)
            android.os.Bundle r5 = r4.arguments
            r4 = r3
            r3 = r6
            boolean r0 = r0.M0(r1, r2, r3, r4, r5)
            return r0
    }

    private static final void buildModelsInternal$lambda$87$lambda$86$lambda$84(com.apple.android.music.mediaapi.models.Album r1, com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2, com.apple.android.music.mediaapi.models.MediaEntity r3, p337q7.c r4, p337q7.a r5, int r6) {
            android.widget.ImageView r4 = r5.h()
            o7.o r0 = new o7.o
            r0.<init>()
            r4.setOnClickListener(r0)
            com.apple.android.music.common.views.CustomCheckBox r4 = r5.c()
            o7.p r0 = new o7.p
            r0.<init>(r2, r3, r1)
            r4.setOnCheckedChangeListener(r0)
            android.widget.ImageView r4 = r5.d()
            o7.q r0 = new o7.q
            r0.<init>(r2, r3, r6)
            r4.setOnClickListener(r0)
            android.view.View r2 = r5.f69412m
            if (r2 == 0) goto L63
            android.view.ViewParent r2 = r2.getParent()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout"
            kotlin.jvm.internal.l.e(r2, r3)
            androidx.constraintlayout.widget.ConstraintLayout r2 = (androidx.constraintlayout.widget.ConstraintLayout) r2
            androidx.constraintlayout.widget.c r3 = new androidx.constraintlayout.widget.c
            r3.<init>()
            r3.e(r2)
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r1.getAttributes()
            if (r1 == 0) goto L47
            java.lang.Integer r1 = r1.getTrackCount()
            if (r1 != 0) goto L4c
        L47:
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L4c:
            int r1 = r1.intValue()
            if (r6 != r1) goto L59
            r1 = 2131364373(0x7f0a0a15, float:1.8348581E38)
            r3.f(r1)
            goto L5f
        L59:
            r1 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
            r3.f(r1)
        L5f:
            r3.b(r2)
            return
        L63:
            java.lang.String r1 = "divider"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    private static final void buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$81(android.view.View r0) {
            return
    }

    private static final void buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$82(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.Album r3, android.widget.CompoundButton r4, boolean r5) {
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r4, r0)
            r4 = -1
            if (r5 == 0) goto L10
            o7.A r1 = r1.callbacks
            if (r1 == 0) goto L17
            r1.o(r2, r3, r4)
            return
        L10:
            o7.A r1 = r1.callbacks
            if (r1 == 0) goto L17
            r1.a(r2, r3, r4)
        L17:
            return
    }

    private static final void buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$83(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            o7.E r1 = r1.albumPageViewController
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r1.q(r2, r4, r3, r0)
            return
    }

    private static final void buildModelsInternal$lambda$87$lambda$86$lambda$85(p337q7.c r1, p337q7.a r2) {
            android.widget.ImageView r1 = r2.h()
            r0 = 0
            r1.setOnClickListener(r0)
            com.apple.android.music.common.views.CustomCheckBox r1 = r2.c()
            r1.setOnCheckedChangeListener(r0)
            android.widget.ImageView r1 = r2.d()
            r1.setOnClickListener(r0)
            android.view.View r1 = r2.i()
            r1.setOnLongClickListener(r0)
            android.view.View r1 = r2.i()
            r1.setOnClickListener(r0)
            return
    }

    private static final void buildModelsInternal$lambda$91$lambda$90$lambda$89(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r12, com.apple.android.music.mediaapi.models.MediaEntity r13, android.view.View r14) {
            o7.E r12 = r12.albumPageViewController
            kotlin.jvm.internal.l.d(r14)
            r12.getClass()
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r13, r0)
            int r0 = r13.getContentType()
            r1 = 45
            if (r0 != r1) goto L48
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r0 = "adamId"
            java.lang.String r2 = r13.getId()
            r4.putString(r0, r2)
            java.lang.String r0 = "intent_key_content_type"
            r4.putInt(r0, r1)
            com.apple.android.music.common.activity.BaseActivity r5 = r12.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r8 = r13.getId()
            r9 = 0
            r10 = 0
            r11 = 0
            com.apple.android.music.metrics.b.t(r5, r6, r7, r8, r9, r10, r11)
            O4.w r2 = O4.Q.a(r14)
            r3 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r7 = 12
            r5 = 0
            r6 = 0
            M9.p.p(r2, r3, r4, r5, r6, r7)
        L48:
            return
    }

    private static final void buildModelsInternal$lambda$95$lambda$94$lambda$93(com.apple.android.music.C3608i1 r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            r1 = 0
            if (r2 == 0) goto L6
            androidx.databinding.ViewDataBinding r2 = r2.f37500a
            goto L7
        L6:
            r2 = r1
        L7:
            boolean r0 = r2 instanceof p338q8.O3
            if (r0 == 0) goto Le
            q8.O3 r2 = (p338q8.O3) r2
            goto Lf
        Le:
            r2 = r1
        Lf:
            if (r2 == 0) goto L19
            r2.g0(r1)
            com.apple.android.music.common.views.CustomTextView r2 = r2.f70708Z
            r2.setOnClickListener(r1)
        L19:
            return
    }

    public static /* synthetic */ void c(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, java.lang.Integer r2, com.apple.android.music.L r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            buildHeaderModelInternal$lambda$21$lambda$17(r0, r1, r2, r3, r4, r5)
            return
    }

    private final void clearAudioBadgingListeners(android.view.ViewGroup r4) {
            r3 = this;
            if (r4 == 0) goto L14
            int r3 = r4.getChildCount()
            r0 = 0
        L7:
            if (r0 >= r3) goto L14
            android.view.View r1 = r4.getChildAt(r0)
            r2 = 0
            r1.setOnClickListener(r2)
            int r0 = r0 + 1
            goto L7
        L14:
            return
    }

    private final void clearPlaybackButtonListeners(android.view.ViewGroup r4) {
            r3 = this;
            java.util.Objects.toString(r4)
            if (r4 == 0) goto L17
            int r3 = r4.getChildCount()
            r0 = 0
        La:
            if (r0 >= r3) goto L17
            android.view.View r1 = r4.getChildAt(r0)
            r2 = 0
            r1.setOnClickListener(r2)
            int r0 = r0 + 1
            goto La
        L17:
            return
    }

    private final void createAndAssignMotionManager(android.view.TextureView r8, java.lang.String r9, java.lang.String r10) {
            r7 = this;
            android.view.TextureView$SurfaceTextureListener r0 = r8.getSurfaceTextureListener()
            boolean r1 = r0 instanceof Y7.d
            if (r1 == 0) goto Lb
            Y7.d r0 = (Y7.d) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto L11
            r0.e()
        L11:
            Y7.d r1 = new Y7.d
            Y7.b r3 = r7.mMotionMgrRegistry
            r6 = 52
            r4 = 0
            r2 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            int r7 = r8.getWidth()
            if (r7 <= 0) goto L3e
            int r7 = r8.getHeight()
            if (r7 <= 0) goto L3e
            int r7 = r8.getWidth()
            int r9 = r8.getHeight()
            r1.f(r7, r9)
            android.graphics.SurfaceTexture r7 = r8.getSurfaceTexture()
            if (r7 == 0) goto L6d
            r1.d(r7)
            goto L6d
        L3e:
            boolean r7 = r8.isLaidOut()
            if (r7 == 0) goto L65
            boolean r7 = r8.isLayoutRequested()
            if (r7 != 0) goto L65
            android.view.TextureView$SurfaceTextureListener r7 = r8.getSurfaceTextureListener()
            if (r7 != r1) goto L6d
            int r7 = r8.getWidth()
            int r9 = r8.getHeight()
            r1.f(r7, r9)
            android.graphics.SurfaceTexture r7 = r8.getSurfaceTexture()
            if (r7 == 0) goto L6d
            r1.d(r7)
            goto L6d
        L65:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$m r7 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$m
            r7.<init>(r8, r1)
            r8.addOnLayoutChangeListener(r7)
        L6d:
            r8.setSurfaceTextureListener(r1)
            return
    }

    public static /* synthetic */ void d(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118$lambda$117$lambda$114(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void e(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, java.lang.String r1, com.apple.android.music.mediaapi.models.Album r2, com.apple.android.music.C3843p r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            buildHeaderModelInternal$lambda$8$lambda$5(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void f(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.K r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            buildHeaderModelInternal$lambda$44$lambda$43(r0, r1, r2)
            return
    }

    public static /* synthetic */ void g(com.apple.android.music.J r0, com.airbnb.epoxy.AbstractC3235l.a r1) {
            buildModelsInternal$lambda$87$lambda$69$lambda$68(r0, r1)
            return
    }

    private final int getArtworkBGColor() {
            r0 = this;
            m7.f r0 = r0.getColorScheme()
            int r0 = r0.b()
            return r0
    }

    private final p258m7.f getArtworkColorScheme() {
            r0 = this;
            o7.A r0 = r0.callbacks
            if (r0 == 0) goto L12
            com.apple.android.music.collection.mediaapi.viewmodel.g r0 = r0.j()
            if (r0 == 0) goto L12
            m7.f r0 = r0.getArtworkColorScheme()
            if (r0 != 0) goto L11
            goto L12
        L11:
            return r0
        L12:
            int r0 = p258m7.f.f65148k
            m7.f r0 = m7.f.a.d()
            return r0
    }

    private final p258m7.f getColorScheme() {
            r0 = this;
            o7.A r0 = r0.callbacks
            if (r0 == 0) goto L12
            com.apple.android.music.collection.mediaapi.viewmodel.g r0 = r0.j()
            if (r0 == 0) goto L12
            m7.f r0 = r0.getColorScheme()
            if (r0 != 0) goto L11
            goto L12
        L11:
            return r0
        L12:
            int r0 = p258m7.f.f65148k
            m7.f r0 = m7.f.a.d()
            return r0
    }

    private final long getDurationInMillis(com.apple.android.music.mediaapi.models.Album r5) {
            r4 = this;
            int r0 = r4.launchMode
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L25
            boolean r0 = r5 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r0 == 0) goto L25
            com.apple.android.music.collection.mediaapi.controller.b r4 = r4.albumPresenter
            boolean r4 = r4.f38571b
            if (r4 != 0) goto L25
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r5.getLibraryAttributes()
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r5 == 0) goto L1c
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r4
            goto L1d
        L1c:
            r4 = 0
        L1d:
            if (r4 == 0) goto L24
            long r4 = r4.getLibraryDurationInMillis()
            return r4
        L24:
            return r2
        L25:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r5.getAttributes()
            if (r4 == 0) goto L36
            java.lang.Long r4 = r4.getDurationInMillis()
            if (r4 == 0) goto L36
            long r4 = r4.longValue()
            return r4
        L36:
            return r2
    }

    private final int getInstanceCount(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r3 = this;
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r3.mDuplicateIds
            java.lang.String r1 = r4.getId()
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L11
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L11:
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 + 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.util.Map<java.lang.String, java.lang.Integer> r3 = r3.mDuplicateIds
            java.lang.String r2 = r4.getId()
            r3.put(r2, r1)
            r4.getTitle()
            return r0
    }

    private final java.lang.String getItemTitle(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r3 = this;
            boolean r3 = r4 instanceof com.apple.android.music.mediaapi.models.Song
            r0 = 0
            if (r3 == 0) goto L9
            r3 = r4
            com.apple.android.music.mediaapi.models.Song r3 = (com.apple.android.music.mediaapi.models.Song) r3
            goto La
        L9:
            r3 = r0
        La:
            if (r3 == 0) goto L58
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.getParentEntity()
            if (r3 == 0) goto L58
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r3.getAttributes()
            if (r1 == 0) goto L1d
            java.lang.String r1 = r1.getName()
            goto L1e
        L1d:
            r1 = r0
        L1e:
            java.util.Map r3 = r3.getRelationships()
            if (r3 == 0) goto L3a
            java.lang.String r2 = "tracks"
            java.lang.Object r3 = r3.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto L3a
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
            if (r3 == 0) goto L3a
            int r3 = r3.length
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L3b
        L3a:
            r3 = r0
        L3b:
            if (r3 == 0) goto L58
            if (r1 == 0) goto L58
            int r3 = r3.intValue()
            r2 = 1
            if (r3 <= r2) goto L58
            java.lang.String r3 = r4.getTitle()
            if (r3 == 0) goto L57
            java.lang.String r4 = ": "
            java.lang.String r4 = r1.concat(r4)
            java.lang.String r3 = Gj.A.e0(r3, r4)
            return r3
        L57:
            return r0
        L58:
            java.lang.String r3 = r4.getTitle()
            return r3
    }

    private static /* synthetic */ void getLaunchMode$annotations() {
            return
    }

    private final int getMediaEntityIndex(com.apple.android.music.mediaapi.models.MediaEntity r8, java.util.Map<java.lang.String, ? extends java.util.Set<java.lang.Integer>> r9, int r10) {
            r7 = this;
            r7 = 1
            r0 = -1
            if (r9 == 0) goto L1d
            java.lang.String r1 = r8.getId()
            java.lang.Object r1 = r9.get(r1)
            java.util.Set r1 = (java.util.Set) r1
            if (r1 == 0) goto L1d
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.Object r1 = p042bi.v.a0(r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            goto L1e
        L1d:
            r1 = r0
        L1e:
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r8.getMeta()
            if (r2 == 0) goto L29
            java.lang.String[] r2 = r2.getFormerIds()
            goto L2a
        L29:
            r2 = 0
        L2a:
            r3 = 0
            if (r2 == 0) goto L33
            int r2 = r2.length
            if (r2 != 0) goto L31
            goto L33
        L31:
            r2 = r3
            goto L34
        L33:
            r2 = r7
        L34:
            if (r1 != r0) goto L7c
            if (r2 != 0) goto L7c
            com.apple.android.music.mediaapi.models.internals.Meta r8 = r8.getMeta()
            if (r8 == 0) goto L7c
            java.lang.String[] r8 = r8.getFormerIds()
            if (r8 == 0) goto L7c
            int r2 = r8.length
            r4 = r3
        L46:
            if (r4 >= r2) goto L74
            r5 = r8[r4]
            if (r9 == 0) goto L51
            boolean r6 = r9.containsKey(r5)
            goto L52
        L51:
            r6 = r3
        L52:
            if (r6 == 0) goto L72
            if (r5 == 0) goto L7c
            if (r9 == 0) goto L6e
            java.lang.Object r7 = r9.get(r5)
            java.util.Set r7 = (java.util.Set) r7
            if (r7 == 0) goto L6e
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.lang.Object r7 = p042bi.v.a0(r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r1 = r7
            goto L6f
        L6e:
            r1 = r0
        L6f:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            goto L7c
        L72:
            int r4 = r4 + r7
            goto L46
        L74:
            java.util.NoSuchElementException r7 = new java.util.NoSuchElementException
            java.lang.String r8 = "Array contains no element matching the predicate."
            r7.<init>(r8)
            throw r7
        L7c:
            if (r1 != r0) goto L7f
            return r10
        L7f:
            return r1
    }

    private final java.lang.String getMotionAssetUrl(com.apple.android.music.model.ArtworkVariantType r5, java.lang.String r6, com.apple.android.music.mediaapi.models.internals.EditorialVideo r7) {
            r4 = this;
            boolean r0 = p202ja.C5143u0.c()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            com.apple.android.music.mediaapi.models.Album r4 = r4.album
            boolean r0 = r4 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r0 == 0) goto L32
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            if (r5 == r0) goto L16
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.MOTION
            if (r5 != r0) goto L32
        L16:
            if (r4 == 0) goto L23
            java.lang.Long r4 = r4.getPersistentId()
            if (r4 == 0) goto L23
            long r2 = r4.longValue()
            goto L25
        L23:
            r2 = 0
        L25:
            java.lang.String r4 = com.apple.android.music.common.N.q(r2, r6, r5)
            if (r4 == 0) goto L31
            i7.j r5 = p179i7.j.INSTANCE
            java.lang.String r1 = r5.q(r4)
        L31:
            return r1
        L32:
            boolean r4 = r4 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r4 == 0) goto L3a
            java.util.Objects.toString(r5)
            return r1
        L3a:
            if (r7 == 0) goto L40
            java.lang.String r1 = r7.getHlsVideoUrl()
        L40:
            return r1
    }

    private final int getTrackCount(com.apple.android.music.mediaapi.models.Album r6, com.apple.android.music.mediaapi.models.MediaEntity[] r7) {
            r5 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r6.getAttributes()
            r1 = 0
            if (r0 == 0) goto L12
            java.lang.Integer r0 = r0.getTrackCount()
            if (r0 == 0) goto L12
            int r0 = r0.intValue()
            goto L13
        L12:
            r0 = r1
        L13:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r6.getLibraryAttributes()
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            r4 = 0
            if (r3 == 0) goto L1f
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r2
            goto L20
        L1f:
            r2 = r4
        L20:
            if (r2 == 0) goto L2a
            int r2 = r2.getLibraryItemCount()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
        L2a:
            int r2 = r5.launchMode
            r3 = 1
            if (r2 != r3) goto L4f
            boolean r6 = r6 instanceof com.apple.android.music.mediaapi.models.LibraryAlbum
            if (r6 == 0) goto L4f
            com.apple.android.music.collection.mediaapi.controller.b r5 = r5.albumPresenter
            boolean r5 = r5.f38571b
            if (r5 != 0) goto L4f
            if (r4 != 0) goto L3c
            goto L47
        L3c:
            int r5 = r4.intValue()
            if (r5 != 0) goto L47
            if (r7 == 0) goto L46
            int r5 = r7.length
            return r5
        L46:
            return r1
        L47:
            if (r4 == 0) goto L4e
            int r5 = r4.intValue()
            return r5
        L4e:
            return r1
        L4f:
            return r0
    }

    private final java.lang.String getTrackSubTitle(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            boolean r0 = r5 instanceof com.apple.android.music.mediaapi.models.Song
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r5
            com.apple.android.music.mediaapi.models.Song r0 = (com.apple.android.music.mediaapi.models.Song) r0
            goto La
        L9:
            r0 = r1
        La:
            r2 = 0
            if (r0 == 0) goto L51
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getParentEntity()
            if (r0 == 0) goto L51
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r0.getAttributes()
            if (r3 == 0) goto L1c
            r3.getArtistName()
        L1c:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r5.getAttributes()
            if (r3 == 0) goto L25
            r3.getArtistName()
        L25:
            com.apple.android.music.mediaapi.models.Album r3 = r4.album
            if (r3 == 0) goto L32
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L32
            r3.getArtistName()
        L32:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L3d
            java.lang.String r0 = r0.getArtistName()
            goto L3e
        L3d:
            r0 = r1
        L3e:
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r5.getAttributes()
            if (r3 == 0) goto L49
            java.lang.String r3 = r3.getArtistName()
            goto L4a
        L49:
            r3 = r1
        L4a:
            boolean r0 = Gj.w.y(r0, r3, r2)
            if (r0 == 0) goto L51
            goto L97
        L51:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r5.getAttributes()
            if (r0 == 0) goto L5c
            java.lang.String r0 = r0.getArtistName()
            goto L5d
        L5c:
            r0 = r1
        L5d:
            com.apple.android.music.mediaapi.models.Album r4 = r4.album
            if (r4 == 0) goto L6c
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L6c
            java.lang.String r4 = r4.getArtistName()
            goto L6d
        L6c:
            r4 = r1
        L6d:
            boolean r4 = Gj.w.y(r0, r4, r2)
            if (r4 != 0) goto L8c
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r5.getAttributes()
            if (r4 == 0) goto L7e
            java.lang.String r4 = r4.getArtistName()
            goto L7f
        L7e:
            r4 = r1
        L7f:
            if (r4 == 0) goto L8c
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r5.getAttributes()
            if (r4 == 0) goto L97
            java.lang.String r4 = r4.getArtistName()
            return r4
        L8c:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r5.getAttributes()
            if (r4 == 0) goto L97
            java.lang.String r4 = r4.getArtistName()
            return r4
        L97:
            return r1
    }

    public static /* synthetic */ void h(com.apple.android.music.mediaapi.models.Album r0, com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, p337q7.c r3, p337q7.a r4, int r5) {
            buildModelsInternal$lambda$87$lambda$86$lambda$84(r0, r1, r2, r3, r4, r5)
            return
    }

    private final void handleAlbumActionButtonClick(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            r3.getTitle()
            r3.getId()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r3.getLibraryAttributes()
            if (r0 == 0) goto L1b
            int r0 = r0.getActionButtonState()
            r1 = 2
            if (r0 != r1) goto L1b
            o7.A r2 = r2.callbacks
            if (r2 == 0) goto L39
            r2.m()
            return
        L1b:
            o7.A r0 = r2.callbacks
            if (r0 == 0) goto L2e
            com.apple.android.music.collection.mediaapi.viewmodel.g r0 = r0.j()
            if (r0 == 0) goto L2e
            int r0 = r0.getLaunchMode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L2f
        L2e:
            r0 = 0
        L2f:
            r2.onActionButtonClicked(r3, r0)
            o7.A r2 = r2.callbacks
            if (r2 == 0) goto L39
            r2.e(r3)
        L39:
            return
    }

    public static /* synthetic */ boolean i(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            boolean r0 = addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$111(r0, r1, r2, r3)
            return r0
    }

    private final boolean isDarkArtwork() {
            r0 = this;
            m7.f r0 = r0.getColorScheme()
            boolean r0 = r0.d()
            return r0
    }

    private final boolean isDirectlyRelatedContentSection(java.lang.String r1) {
            r0 = this;
            o7.A r0 = r0.callbacks
            if (r0 == 0) goto L15
            com.apple.android.music.collection.mediaapi.viewmodel.g r0 = r0.j()
            if (r0 == 0) goto L15
            java.lang.Boolean r0 = r0.isDirectlyRelatedContent(r1)
            if (r0 == 0) goto L15
            boolean r0 = r0.booleanValue()
            return r0
        L15:
            r0 = 0
            return r0
    }

    private final boolean isMediaLibraryReady() {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L10
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 == 0) goto L10
            r0 = 1
            return r0
        L10:
            r0 = 0
            return r0
    }

    public static /* synthetic */ void j(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, android.widget.CompoundButton r2, boolean r3) {
            buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$12(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void k(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.L r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildHeaderModelInternal$lambda$21$lambda$20(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void l(com.apple.android.music.mediaapi.models.MediaEntity[] r0, int r1, com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2, java.util.Map r3, com.apple.android.music.mediaapi.models.Album r4, android.view.View r5) {
            buildModelsInternal$lambda$87$lambda$69$lambda$66$lambda$65$lambda$64(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void m(com.apple.android.music.C3843p r0, com.airbnb.epoxy.AbstractC3235l.a r1) {
            buildHeaderModelInternal$lambda$8$lambda$7(r0, r1)
            return
    }

    public static /* synthetic */ void n(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.L r1, com.airbnb.epoxy.AbstractC3235l.a r2) {
            buildHeaderModelInternal$lambda$21$lambda$19(r0, r1, r2)
            return
    }

    public static /* synthetic */ void o(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            addExtraSection$lambda$124$lambda$123$lambda$122$lambda$113$lambda$112$lambda$110(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void onActionButtonClicked$default(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, java.lang.Integer r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.onActionButtonClicked(r1, r2)
            return
    }

    private final void onSwipeItem(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            if (r1 == 0) goto Lf
            r1.getPersistentId()
        Lf:
            r0.putBackSwipedItem(r2)
            boolean r2 = r0.isMediaLibraryReady()
            if (r2 == 0) goto L22
            if (r1 == 0) goto L22
            o7.E r2 = r0.albumPageViewController
            android.os.Bundle r0 = r0.arguments
            r2.K0(r1, r0)
            return
        L22:
            r0.postError()
            return
    }

    public static /* synthetic */ void p(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.MediaEntity[] r1, int r2, java.util.Map r3, com.apple.android.music.mediaapi.models.Album r4, com.apple.android.music.J r5, com.airbnb.epoxy.AbstractC3235l.a r6, int r7) {
            buildModelsInternal$lambda$87$lambda$69$lambda$66(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    private final void populateNonUberArtwork(com.apple.android.music.mediaapi.models.Album r7, com.apple.android.music.model.ArtworkVariantType r8, androidx.lifecycle.MutableLiveData<java.lang.String[]> r9) {
            r6 = this;
            java.lang.Long r6 = r7.getPersistentId()
            if (r6 != 0) goto La
            r7.getTitle()
            return
        La:
            r6 = 0
            com.apple.android.music.model.CollectionItemView r1 = r7.toCollectionItemView(r6)
            if (r1 != 0) goto L15
            r7.getTitle()
            return
        L15:
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r0 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r5 = 0
            r3 = 0
            r4 = 4
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r7.getTitle()
            java.util.Objects.toString(r8)
            com.apple.android.music.common.N r6 = com.apple.android.music.common.N.INSTANCE
            r6.x(r0, r8)
            return
    }

    private final void postError() {
            r2 = this;
            boolean r0 = A.b.g()
            if (r0 == 0) goto L26
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L26
            o7.A r2 = r2.callbacks
            if (r2 == 0) goto L3a
            com.apple.android.music.collection.mediaapi.viewmodel.g r2 = r2.j()
            if (r2 == 0) goto L3a
            com.apple.android.music.collection.mediaapi.viewmodel.i r0 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_ML_NOT_READY
            r0.<init>(r1)
            r2.postError(r0)
            return
        L26:
            o7.A r2 = r2.callbacks
            if (r2 == 0) goto L3a
            com.apple.android.music.collection.mediaapi.viewmodel.g r2 = r2.j()
            if (r2 == 0) goto L3a
            com.apple.android.music.collection.mediaapi.viewmodel.i r0 = new com.apple.android.music.collection.mediaapi.viewmodel.i
            com.apple.android.music.collection.mediaapi.viewmodel.h r1 = com.apple.android.music.collection.mediaapi.viewmodel.h.TRACKACTION_SHOW_UPSELL
            r0.<init>(r1)
            r2.postError(r0)
        L3a:
            return
    }

    private final void putBackSwipedItem(int r2) {
            r1 = this;
            com.airbnb.epoxy.s r0 = r1.getAdapter()
            int r0 = r0.l
            if (r2 < 0) goto L1f
            com.airbnb.epoxy.s r0 = r1.getAdapter()
            int r0 = r0.l
            if (r2 >= r0) goto L1f
            boolean r0 = r1.isBuildingModels()
            if (r0 != 0) goto L1f
            boolean r0 = r1.hasPendingModelBuild()
            if (r0 != 0) goto L1f
            r1.notifyModelChanged(r2)
        L1f:
            return
    }

    public static /* synthetic */ void q(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.internals.Relationship r1, java.lang.String r2, com.apple.android.music.F0 r3, com.airbnb.epoxy.AbstractC3235l.a r4, android.view.View r5, int r6) {
            addExtraSection$lambda$109$lambda$108(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ void r(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, android.view.View r2) {
            buildHeaderModelInternal$lambda$44$lambda$41$lambda$40$lambda$38(r0, r1, r2)
            return
    }

    public static /* synthetic */ void s(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, android.widget.CompoundButton r2, boolean r3) {
            buildHeaderModelInternal$lambda$8$lambda$5$lambda$4$lambda$3(r0, r1, r2, r3)
            return
    }

    private final void setAudioBadgingListeners(android.view.ViewGroup r6) {
            r5 = this;
            if (r6 == 0) goto L43
            r0 = 0
            int r1 = r6.getChildCount()
            ui.f r0 = p425ui.j.n(r0, r1)
            java.util.Iterator r0 = r0.iterator()
        Lf:
            r1 = r0
            ui.e r1 = (p425ui.e) r1
            boolean r1 = r1.f76981c
            if (r1 == 0) goto L43
            r1 = r0
            bi.D r1 = (p042bi.D) r1
            int r1 = r1.a()
            android.view.View r1 = r6.getChildAt(r1)
            int r2 = r1.getId()
            r3 = -1
            switch(r2) {
                case 2131362560: goto L31;
                case 2131362578: goto L2f;
                case 2131363424: goto L2d;
                case 2131363628: goto L2b;
                default: goto L29;
            }
        L29:
            r2 = r3
            goto L32
        L2b:
            r2 = 2
            goto L32
        L2d:
            r2 = 3
            goto L32
        L2f:
            r2 = 4
            goto L32
        L31:
            r2 = 1
        L32:
            boolean r4 = r1.isEnabled()
            if (r4 == 0) goto Lf
            if (r2 == r3) goto Lf
            o7.f r3 = new o7.f
            r3.<init>(r5, r2)
            r1.setOnClickListener(r3)
            goto Lf
        L43:
            return
    }

    private static final void setAudioBadgingListeners$lambda$105$lambda$104$lambda$103$lambda$102(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r5, int r6, android.view.View r7) {
            o7.E r5 = r5.albumPageViewController
            com.apple.android.music.common.activity.BaseActivity r7 = r5.K()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            q8.W2 r0 = androidx.databinding.g.f30585b
            r1 = 2131558911(0x7f0d01ff, float:1.8743151E38)
            r2 = 0
            r3 = 0
            androidx.databinding.ViewDataBinding r7 = androidx.databinding.g.d(r7, r1, r2, r3, r0)
            q8.X2 r7 = (p338q8.X2) r7
            com.apple.android.music.common.s r0 = new com.apple.android.music.common.s
            r0.<init>(r5)
            r1 = 1
            r3 = 2132018637(0x7f1405cd, float:1.9675586E38)
            if (r6 == r1) goto L82
            r1 = 2
            r4 = 2131231999(0x7f0804ff, float:1.8080095E38)
            if (r6 == r1) goto L6a
            r1 = 3
            if (r6 == r1) goto L52
            r1 = 4
            if (r6 == r1) goto L2f
            goto La1
        L2f:
            r6 = 2131231998(0x7f0804fe, float:1.8080093E38)
            r7.o0(r6)
            r6 = 2132019242(0x7f14082a, float:1.9676813E38)
            r7.r0(r6)
            com.apple.android.music.common.activity.BaseActivity r6 = r5.K()
            r0 = 2132019241(0x7f140829, float:1.9676811E38)
            java.lang.String r6 = r6.getString(r0)
            r7.q0(r6)
            com.apple.android.music.common.t r0 = new com.apple.android.music.common.t
            r0.<init>(r5)
            r3 = 2132019512(0x7f140938, float:1.967736E38)
            goto La1
        L52:
            r7.o0(r4)
            r6 = 2132019176(0x7f1407e8, float:1.967668E38)
            r7.r0(r6)
            com.apple.android.music.common.activity.BaseActivity r6 = r5.K()
            r1 = 2132019245(0x7f14082d, float:1.967682E38)
            java.lang.String r6 = r6.getString(r1)
            r7.q0(r6)
            goto La1
        L6a:
            r7.o0(r4)
            r6 = 2132019177(0x7f1407e9, float:1.9676682E38)
            r7.r0(r6)
            com.apple.android.music.common.activity.BaseActivity r6 = r5.K()
            r1 = 2132019247(0x7f14082f, float:1.9676824E38)
            java.lang.String r6 = r6.getString(r1)
            r7.q0(r6)
            goto La1
        L82:
            r6 = 2131231997(0x7f0804fd, float:1.808009E38)
            r7.o0(r6)
            r6 = 2132018270(0x7f14045e, float:1.9674842E38)
            r7.r0(r6)
            com.apple.android.music.common.activity.BaseActivity r6 = r5.K()
            r0 = 2132019240(0x7f140828, float:1.967681E38)
            java.lang.String r6 = r6.getString(r0)
            r7.q0(r6)
            com.apple.android.music.common.u r0 = new com.apple.android.music.common.u
            r0.<init>(r5)
        La1:
            androidx.appcompat.app.d$a r6 = new androidx.appcompat.app.d$a
            com.apple.android.music.common.activity.BaseActivity r1 = r5.K()
            r6.<init>(r1)
            android.view.View r7 = r7.f30564d
            androidx.appcompat.app.d$a r6 = r6.setView(r7)
            r7 = 2132017390(0x7f1400ee, float:1.9673057E38)
            androidx.appcompat.app.d$a r6 = r6.setPositiveButton(r7, r2)
            com.apple.android.music.common.activity.BaseActivity r5 = r5.K()
            java.lang.String r5 = r5.getString(r3)
            java.lang.String r5 = r5.toUpperCase()
            r6.b(r5, r0)
            androidx.appcompat.app.d r5 = r6.create()
            r5.show()
            return
    }

    private final void setupPlaybackButtonListeners(p338q8.AbstractC6020n1 r6) {
            r5 = this;
            java.util.Objects.toString(r6)
            q8.h1 r0 = r6.f73022Z
            android.view.View r0 = r0.f30564d
            q8.j1 r1 = r6.f73023a0
            android.view.View r1 = r1.f30564d
            android.view.View[] r0 = new android.view.View[]{r0, r1}
            r1 = 0
        L10:
            r2 = 2
            if (r1 >= r2) goto L21
            r2 = r0[r1]
            bb.c r3 = new bb.c
            r4 = 2
            r3.<init>(r5, r4)
            r2.setOnClickListener(r3)
            int r1 = r1 + 1
            goto L10
        L21:
            q8.j1 r6 = r6.f73020X
            android.view.View r6 = r6.f30564d
            bb.d r0 = new bb.d
            r1 = 3
            r0.<init>(r5, r1)
            r6.setOnClickListener(r0)
            return
    }

    private static final void setupPlaybackButtonListeners$lambda$52$lambda$51(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r2, android.view.View r3) {
            com.apple.android.music.mediaapi.models.Album r0 = r2.album
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L11
            o7.E r1 = r2.albumPageViewController
            kotlin.jvm.internal.l.d(r3)
            android.os.Bundle r2 = r2.arguments
            r1.J0(r0, r3, r2)
        L11:
            return
    }

    private static final void setupPlaybackButtonListeners$lambda$53(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, android.view.View r1) {
            com.apple.android.music.mediaapi.models.Album r1 = r0.album
            java.util.Objects.toString(r1)
            if (r1 != 0) goto L8
            return
        L8:
            r0.handleAlbumActionButtonClick(r1)
            return
    }

    private final void startCatalogHeaderMotionIfNeeded(android.view.TextureView r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            android.view.TextureView$SurfaceTextureListener r0 = r3.getSurfaceTextureListener()
            boolean r1 = r0 instanceof Y7.d
            if (r1 == 0) goto Lb
            Y7.d r0 = (Y7.d) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            r1 = 1
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.f26792a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r4)
            r1 = r1 ^ r0
        L16:
            if (r4 == 0) goto L35
            if (r1 == 0) goto L35
            r2.createAndAssignMotionManager(r3, r4, r5)
            boolean r4 = r3.isLaidOut()
            if (r4 == 0) goto L2d
            boolean r4 = r3.isLayoutRequested()
            if (r4 != 0) goto L2d
            r2.restartMotion()
            return
        L2d:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$o r4 = new com.apple.android.music.collection.mediaapi.controller.AlbumPageController$o
            r4.<init>(r2)
            r3.addOnLayoutChangeListener(r4)
        L35:
            return
    }

    public static /* synthetic */ void t(android.view.View r0) {
            buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$81(r0)
            return
    }

    public static /* synthetic */ void u(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.Album r2, android.widget.CompoundButton r3, boolean r4) {
            buildModelsInternal$lambda$87$lambda$86$lambda$84$lambda$82(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void v(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.Album r1, android.view.View r2) {
            buildHeaderModelInternal$lambda$21$lambda$17$lambda$16$lambda$14(r0, r1, r2)
            return
    }

    public static /* synthetic */ void w(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.o1 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildHeaderModelInternal$lambda$33$lambda$32$lambda$31(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void x(p337q7.c r0, p337q7.a r1) {
            buildModelsInternal$lambda$87$lambda$86$lambda$85(r0, r1)
            return
    }

    public static /* synthetic */ void y(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, android.view.View r1) {
            setupPlaybackButtonListeners$lambda$52$lambda$51(r0, r1)
            return
    }

    public static /* synthetic */ void z(com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.v1 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            addExtraSection$lambda$124$lambda$123$lambda$122$lambda$118(r0, r1, r2, r3, r4)
            return
    }

    public final void automaticPlay(com.apple.android.music.mediaapi.models.Album r4) {
            r3 = this;
            java.lang.String r0 = "autoPlayAlbum"
            kotlin.jvm.internal.l.g(r4, r0)
            o7.E r0 = r3.albumPageViewController
            android.os.Bundle r3 = r3.arguments
            r0.getClass()
            com.apple.android.music.model.CollectionItemView r4 = r4.toCollectionItemView(r3)
            F9.a r3 = p297o7.E.G0(r3)
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 0
            r2 = 0
            com.apple.android.music.player.L0.N(r4, r3, r0, r2, r1)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(com.apple.android.music.mediaapi.models.Album r1, java.util.Set<java.lang.String> r2) {
            r0 = this;
            if (r1 == 0) goto Ld
            r0.album = r1
            com.airbnb.epoxy.l r2 = r0.buildHeaderModelInternal(r1)
            r0.cachedHeader = r2
            r0.buildModelsInternal(r1)
        Ld:
            return
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.mediaapi.models.Album r1, java.util.Set<? extends java.lang.String> r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            java.util.Set r2 = (java.util.Set) r2
            r0.buildModels2(r1, r2)
            return
    }

    public final void clear() {
            r1 = this;
            r0 = 0
            r1.callbacks = r0
            return
    }

    public final void clearCachedHeader() {
            r1 = this;
            r0 = 0
            r1.cachedHeader = r0
            return
    }

    public final java.lang.String constructTrackItemId(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            java.lang.String r0 = "track"
            kotlin.jvm.internal.l.g(r3, r0)
            int r2 = r2.getInstanceCount(r3)
            java.lang.String r3 = r3.getId()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "albumItem:"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = "-"
            r0.append(r3)
            r0.append(r2)
            java.lang.String r2 = ":listItem"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final com.apple.android.music.mediaapi.models.Album getAlbum() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Album r0 = r0.album
            return r0
    }

    public final com.apple.android.music.collection.mediaapi.controller.b getAlbumPresenter() {
            r0 = this;
            com.apple.android.music.collection.mediaapi.controller.b r0 = r0.albumPresenter
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiResponse getPageData() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = r0.pageData
            return r0
    }

    public final void onActionButtonClicked(com.apple.android.music.mediaapi.models.MediaEntity r3, java.lang.Integer r4) {
            r2 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto Lb
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            r0.isReady()
        Lb:
            java.util.Objects.toString(r3)
            if (r3 != 0) goto L11
            return
        L11:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L3a
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L3a
            o7.E r2 = r2.albumPageViewController
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            if (r4 == 0) goto L2e
            int r4 = r4.intValue()
            goto L2f
        L2e:
            r4 = 0
        L2f:
            java.lang.String r1 = "launch_mode"
            r0.putInt(r1, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r2.I0(r3, r0)
            return
        L3a:
            r2.postError()
            return
    }

    @Override // Ha.a
    public void onAddToLibraryItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            if (r1 == 0) goto Lf
            r1.getPersistentId()
        Lf:
            r0.onSwipeItem(r1, r2)
            return
    }

    @Override // Ha.a
    public void onAddToQueueItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            if (r1 == 0) goto Lf
            r1.getPersistentId()
        Lf:
            r0.putBackSwipedItem(r2)
            if (r1 == 0) goto L1a
            o7.E r0 = r0.albumPageViewController
            r0.X(r1)
            return
        L1a:
            r0.postError()
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.M r0 = r1.mVisibilityTracker
            r0.a(r2)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$n r0 = r1.mModelBuildLstnr
            r1.removeModelBuildListener(r0)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$n r0 = r1.mModelBuildLstnr
            r1.addModelBuildListener(r0)
            androidx.recyclerview.widget.RecyclerView$n r1 = r2.getLayoutManager()
            boolean r2 = r1 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r2 == 0) goto L1f
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            goto L20
        L1f:
            r1 = 0
        L20:
            if (r1 == 0) goto L25
            r2 = 1
            r1.f33095b0 = r2
        L25:
            return
    }

    @Override // Ha.a
    public void onDeleteFromLibraryItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r5, int r6) {
            r4 = this;
            if (r5 == 0) goto L5
            r5.getTitle()
        L5:
            if (r5 == 0) goto La
            r5.getId()
        La:
            if (r5 == 0) goto Lf
            r5.getPersistentId()
        Lf:
            r4.putBackSwipedItem(r6)
            boolean r6 = r4.isMediaLibraryReady()
            if (r6 == 0) goto L3b
            if (r5 != 0) goto L1b
            goto L3b
        L1b:
            e.i r6 = r4.context
            boolean r0 = r6 instanceof com.apple.android.music.common.activity.BaseActivity
            r1 = 0
            if (r0 == 0) goto L25
            com.apple.android.music.common.activity.BaseActivity r6 = (com.apple.android.music.common.activity.BaseActivity) r6
            goto L26
        L25:
            r6 = r1
        L26:
            int r0 = r4.launchMode
            r2 = 0
            r3 = 1
            if (r0 != r3) goto L2e
            r0 = r3
            goto L2f
        L2e:
            r0 = r2
        L2f:
            boolean r6 = com.apple.android.music.common.actionsheet.C3427s.g(r6, r5, r0, r3)
            if (r6 != 0) goto L3a
            o7.E r4 = r4.albumPageViewController
            r4.Y(r5, r1, r2)
        L3a:
            return
        L3b:
            r4.postError()
            return
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            com.airbnb.epoxy.M r0 = r1.mVisibilityTracker
            r0.c(r2)
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController$n r2 = r1.mModelBuildLstnr
            r1.removeModelBuildListener(r2)
            return
    }

    @Override // Ha.a
    public void onDownloadItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            if (r1 == 0) goto Lf
            r1.getPersistentId()
        Lf:
            r0.onSwipeItem(r1, r2)
            return
    }

    @Override // Ha.a
    public void onPlayNextItemActionSwiped(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getTitle()
        L5:
            if (r1 == 0) goto La
            r1.getId()
        La:
            if (r1 == 0) goto Lf
            r1.getPersistentId()
        Lf:
            r0.putBackSwipedItem(r2)
            if (r1 == 0) goto L1c
            o7.E r2 = r0.albumPageViewController
            com.apple.android.music.mediaapi.models.Album r0 = r0.album
            r2.e0(r1, r0)
            return
        L1c:
            r0.postError()
            return
    }

    public final void pauseMotion() {
            r0 = this;
            Y7.b r0 = r0.mMotionMgrRegistry
            r0.c()
            return
    }

    public final void restartMotion() {
            r1 = this;
            com.airbnb.epoxy.M r0 = r1.mVisibilityTracker
            r0.b()
            com.airbnb.epoxy.M r1 = r1.mVisibilityTracker
            r0 = 1
            r1.d(r0)
            return
    }

    public final void setAlbum(com.apple.android.music.mediaapi.models.Album r1) {
            r0 = this;
            r0.album = r1
            return
    }

    public final void setLaunchMode(int r2) {
            r1 = this;
            r1.launchMode = r2
            android.os.Bundle r1 = r1.arguments
            if (r1 == 0) goto Lb
            java.lang.String r0 = "launchMode"
            r1.putInt(r0, r2)
        Lb:
            return
    }

    public final void setPageData(com.apple.android.music.mediaapi.repository.MediaApiResponse r1) {
            r0 = this;
            r0.pageData = r1
            return
    }

    public final void setUpsellBannerTitle(java.lang.String r1) {
            r0 = this;
            r0.staticUpsellBannerTitle = r1
            return
    }

    public final void shareItem(android.content.Context r2, com.apple.android.music.model.CollectionItemView r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "shareTitle"
            kotlin.jvm.internal.l.g(r4, r0)
            o7.E r1 = r1.albumPageViewController
            r0 = 0
            r1.j0(r2, r3, r4, r0)
            return
    }

    public final void showActionSheet(androidx.fragment.app.ActivityC2871t r3, com.apple.android.music.model.CollectionItemView r4, F9.a r5, boolean r6) {
            r2 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "filter"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$a r0 = new com.apple.android.music.common.actionsheet.ActionSheetDialogFragment$a
            r0.<init>(r4)
            r1 = 0
            r0.f40750b = r1
            r0.f40751c = r5
            r0.f40755g = r6
            r0.f40753e = r4
            r4 = 1
            r0.f40757i = r4
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r4 = com.apple.android.music.common.actionsheet.ActionSheetDialogFragment.d1(r0)
            o7.E r2 = r2.albumPageViewController
            r4.f40740c = r2
            androidx.fragment.app.H r2 = r3.M()
            java.lang.String r3 = "actionsheet"
            r4.show(r2, r3)
            return
    }
}
