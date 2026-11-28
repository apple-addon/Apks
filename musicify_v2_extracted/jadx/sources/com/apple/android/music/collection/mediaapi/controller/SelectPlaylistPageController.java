package com.apple.android.music.collection.mediaapi.controller;

import C9.C1012e;
import Nd.j;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.C;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.C3240q;
import com.airbnb.epoxy.Typed4EpoxyController;
import com.airbnb.epoxy.e0;
import com.airbnb.epoxy.q0;
import com.airbnb.epoxy.r;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.C3842o0;
import com.apple.android.music.F0;
import com.apple.android.music.InterfaceC3831n0;
import com.apple.android.music.R;
import com.apple.android.music.Z0;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.N;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.utils.C4153i;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import p042bi.v;
import p042bi.z;
import p297o7.t0;
import p338q8.AbstractC5824b8;
import p338q8.AbstractC6115sc;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *24\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0001:\u0002+,B'\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJI\u0010!\u001a\u00020\u00142\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0014¢\u0006\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010%R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;", "Lcom/airbnb/epoxy/Typed4EpoxyController;", "", "Lcom/apple/android/music/model/CollectionItemView;", "Lcom/apple/android/medialibrary/results/l;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;", "mViewModel", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;", "viewCallback", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;)V", "", "sectionTitle", "", "buildSectionHeader", "(Ljava/lang/String;)V", Relationship.PLAYLIST_RELATIONSHIP_KEY, "sectionName", "", "playlistAlreadyContainsItem", "buildPlaylist", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V", "suggestedPlaylists", "allUserPlaylists", "searchResults", "redundantPlaylistPids", "buildModels", "(Ljava/util/List;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Ljava/util/Set;)V", "Landroid/content/Context;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;", "Landroidx/lifecycle/C;", "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;", "Lq8/W2;", "bindingComp", "Lq8/W2;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelectPlaylistPageController extends Typed4EpoxyController<List<? extends CollectionItemView>, l, List<? extends MediaEntity>, Set<? extends Long>> {
    public static final int $stable = 8;
    private static final String ALL_PLAYLISTS_SECTION_NAME = "All Playlists";
    private static final String NEW_PLAYLIST_MODEL_ID = "new playlist";
    private static final String NEW_PLAYLIST_TARGET_ID = "newPlaylist";
    private static final String RECENTS_SECTION_NAME = "Recents";
    private static final String SEARCH_SECTION_NAME = "Search";
    private static final String TAG = "PlaylistPageController";
    private final W2 bindingComp;
    private final Context mCtx;
    private final SelectPlaylistViewModel mViewModel;
    private final b viewCallback;
    private final C viewLifecycleOwner;

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void s(MediaEntity mediaEntity);

        void v();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements e0<Z0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f38566b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f38567c;

        public c(MediaEntity mediaEntity, String str) {
            this.f38566b = mediaEntity;
            this.f38567c = str;
        }

        @Override // com.airbnb.epoxy.e0
        public final void i(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, View view, int i10) {
            SelectPlaylistPageController selectPlaylistPageController = SelectPlaylistPageController.this;
            b bVar = selectPlaylistPageController.viewCallback;
            MediaEntity mediaEntity = this.f38566b;
            bVar.s(mediaEntity);
            CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
            if (collectionItemView != null) {
                com.apple.android.music.metrics.b.G(selectPlaylistPageController.mCtx, collectionItemView, mediaEntity.getId(), ClickEvent.ClickTargetType.playlist, this.f38567c);
            } else {
                String unused = SelectPlaylistPageController.TAG;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectPlaylistPageController(Context mCtx, SelectPlaylistViewModel mViewModel, C viewLifecycleOwner, b viewCallback) {
        super(r.defaultModelBuildingHandler, C3240q.a());
        kotlin.jvm.internal.l.g(mCtx, "mCtx");
        kotlin.jvm.internal.l.g(mViewModel, "mViewModel");
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        kotlin.jvm.internal.l.g(viewCallback, "viewCallback");
        this.mCtx = mCtx;
        this.mViewModel = mViewModel;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.viewCallback = viewCallback;
        this.bindingComp = new W2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4(final SelectPlaylistPageController selectPlaylistPageController, final InterfaceC3831n0 interfaceC3831n0, C3842o0 c3842o0, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC5824b8 abstractC5824b8 = viewDataBinding instanceof AbstractC5824b8 ? (AbstractC5824b8) viewDataBinding : null;
        if (abstractC5824b8 != null) {
            abstractC5824b8.f71928Y.setClipToOutline(true);
            abstractC5824b8.f71927X.setOnClickListener(new View.OnClickListener() { // from class: o7.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SelectPlaylistPageController.buildModels$lambda$5$lambda$4$lambda$3$lambda$2(this.f67032a, interfaceC3831n0, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$2(SelectPlaylistPageController selectPlaylistPageController, InterfaceC3831n0 interfaceC3831n0, View view) {
        selectPlaylistPageController.viewCallback.v();
        CollectionItemView itemToAddToPlaylist = selectPlaylistPageController.mViewModel.getItemToAddToPlaylist();
        if (itemToAddToPlaylist != null) {
            com.apple.android.music.metrics.b.G(selectPlaylistPageController.mCtx, itemToAddToPlaylist, NEW_PLAYLIST_TARGET_ID, ClickEvent.ClickTargetType.button, null);
        }
    }

    private final void buildPlaylist(MediaEntity playlist, String sectionName, boolean playlistAlreadyContainsItem) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        String imageUrl = playlist.getImageUrl();
        if (imageUrl != null) {
            mutableLiveData.setValue(new String[]{imageUrl});
        }
        Z0 z10 = new Z0();
        z10.p(sectionName + ":" + playlist.getPersistentId());
        String artworkBGColor = playlist.getArtworkBGColor();
        z10.t();
        z10.f38274x = artworkBGColor;
        Integer numValueOf = Integer.valueOf(playlist.getContentType());
        z10.t();
        z10.f38267M = numValueOf;
        z10.t();
        z10.l = mutableLiveData;
        boolean z11 = false;
        Integer numValueOf2 = Integer.valueOf(this.bindingComp.b(playlist.toCollectionItemView(null, false)));
        z10.t();
        z10.f38275y = numValueOf2;
        String strA = UtilsKt.a(playlist);
        z10.t();
        z10.f38265H = strA;
        boolean z12 = playlist.getUniversalCloudLibraryId() != null;
        z10.t();
        z10.f38266L = z12;
        String title = playlist.getTitle();
        z10.t();
        z10.f38268Q = title;
        boolean zG = com.apple.android.music.collection.mediaapi.controller.b.c.g(playlist);
        z10.t();
        z10.f38272W = zG;
        String string = playlistAlreadyContainsItem ? this.mCtx.getString(R.string.select_playlist_page_item_already_added) : null;
        z10.t();
        z10.f38269T = string;
        if (C4153i.t()) {
            LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
            if (playlistLibraryAttributes != null && playlistLibraryAttributes.getIsCollaborative()) {
                z11 = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z11);
        z10.t();
        z10.f38271V = boolValueOf;
        c cVar = new c(playlist, sectionName);
        z10.t();
        z10.f38270U = new q0(cVar);
        t0 t0Var = new t0(playlist, this, mutableLiveData);
        z10.t();
        z10.f38273k = t0Var;
        add(z10);
    }

    public static /* synthetic */ void buildPlaylist$default(SelectPlaylistPageController selectPlaylistPageController, MediaEntity mediaEntity, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        selectPlaylistPageController.buildPlaylist(mediaEntity, str, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildPlaylist$lambda$14$lambda$13(MediaEntity mediaEntity, SelectPlaylistPageController selectPlaylistPageController, MutableLiveData mutableLiveData, Z0 z10, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC6115sc abstractC6115sc = viewDataBinding instanceof AbstractC6115sc ? (AbstractC6115sc) viewDataBinding : null;
        if (abstractC6115sc == null || mediaEntity.getPersistentId() == null) {
            return;
        }
        abstractC6115sc.g0(selectPlaylistPageController.viewLifecycleOwner);
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
        if (collectionItemView != null) {
            N.INSTANCE.w(new DelegatingCollectionItemView(collectionItemView, mutableLiveData, false, 4, null));
        }
    }

    private final void buildSectionHeader(String sectionTitle) {
        F0 f10 = new F0();
        f10.p("extra:header:" + sectionTitle);
        f10.O(new SpannableString(sectionTitle));
        f10.N(true);
        Float fValueOf = Float.valueOf(this.mCtx.getResources().getDimension(R.dimen.playlist_item_margin_horizontal));
        f10.t();
        f10.f37976M = fValueOf;
        add(f10);
    }

    @Override // com.airbnb.epoxy.Typed4EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(List<? extends CollectionItemView> list, l lVar, List<? extends MediaEntity> list2, Set<? extends Long> set) {
        buildModels2(list, lVar, list2, (Set<Long>) set);
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(List<? extends CollectionItemView> suggestedPlaylists, l allUserPlaylists, List<? extends MediaEntity> searchResults, Set<Long> redundantPlaylistPids) {
        CollectionItemView itemAtIndex;
        if (redundantPlaylistPids == null) {
            redundantPlaylistPids = z.f36260a;
        }
        C3842o0 c3842o0 = new C3842o0();
        c3842o0.p(NEW_PLAYLIST_MODEL_ID);
        j jVar = new j(this, c3842o0);
        c3842o0.t();
        c3842o0.f45679k = jVar;
        add(c3842o0);
        List<? extends CollectionItemView> list = suggestedPlaylists;
        if (list != null && !list.isEmpty()) {
            String string = this.mCtx.getString(R.string.recently_edited_playlist);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            buildSectionHeader(string);
        }
        if (suggestedPlaylists != null) {
            for (CollectionItemView collectionItemView : suggestedPlaylists) {
                buildPlaylist(C1012e.i(collectionItemView), RECENTS_SECTION_NAME, redundantPlaylistPids.contains(Long.valueOf(collectionItemView.getPersistentId())));
            }
        }
        int itemCount = allUserPlaylists != null ? allUserPlaylists.getItemCount() : 0;
        if (itemCount > 0) {
            String string2 = this.mCtx.getString(R.string.all_playlists);
            kotlin.jvm.internal.l.f(string2, "getString(...)");
            buildSectionHeader(string2);
        }
        for (int i10 = 0; i10 < itemCount; i10++) {
            if (allUserPlaylists != null && (itemAtIndex = allUserPlaylists.getItemAtIndex(i10)) != null && itemAtIndex.isEditable()) {
                buildPlaylist(C1012e.i(itemAtIndex), ALL_PLAYLISTS_SECTION_NAME, redundantPlaylistPids.contains(Long.valueOf(itemAtIndex.getPersistentId())));
            }
        }
        if (searchResults != null) {
            for (MediaEntity mediaEntity : searchResults) {
                buildPlaylist(mediaEntity, SEARCH_SECTION_NAME, v.T(redundantPlaylistPids, mediaEntity.getPersistentId()));
            }
        }
    }
}
