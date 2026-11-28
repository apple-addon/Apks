package com.apple.android.music.collection.mediaapi.controller;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import bi.C10083v;
import bi.C10087z;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10447q;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.airbnb.epoxy.Typed4EpoxyController;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.C10560F0;
import com.apple.android.music.C10606Z0;
import com.apple.android.music.C13438o0;
import com.apple.android.music.InterfaceC13380n0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel;
import com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p053C9.C0589e;
import p286Nd.C3980j;
import p792o7.C21122t0;
import p829q8.AbstractC22337b8;
import p829q8.AbstractC22640sc;
import p829q8.C22245W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *24\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0001:\u0002+,B'\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJI\u0010!\u001a\u00020\u00142\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0014¢\u0006\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010%R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;", "Lcom/airbnb/epoxy/Typed4EpoxyController;", "", "Lcom/apple/android/music/model/CollectionItemView;", "Lcom/apple/android/medialibrary/results/l;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;", "mViewModel", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;", "viewCallback", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;)V", "", "sectionTitle", "", "buildSectionHeader", "(Ljava/lang/String;)V", Relationship.PLAYLIST_RELATIONSHIP_KEY, "sectionName", "", "playlistAlreadyContainsItem", "buildPlaylist", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V", "suggestedPlaylists", "allUserPlaylists", "searchResults", "redundantPlaylistPids", "buildModels", "(Ljava/util/List;Lcom/apple/android/medialibrary/results/l;Ljava/util/List;Ljava/util/Set;)V", "Landroid/content/Context;", "Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;", "Landroidx/lifecycle/C;", "Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;", "Lq8/W2;", "bindingComp", "Lq8/W2;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SelectPlaylistPageController extends Typed4EpoxyController<List<? extends CollectionItemView>, AbstractC10525l, List<? extends MediaEntity>, Set<? extends Long>> {
    public static final int $stable = 8;
    private static final String ALL_PLAYLISTS_SECTION_NAME = "All Playlists";
    private static final String NEW_PLAYLIST_MODEL_ID = "new playlist";
    private static final String NEW_PLAYLIST_TARGET_ID = "newPlaylist";
    private static final String RECENTS_SECTION_NAME = "Recents";
    private static final String SEARCH_SECTION_NAME = "Search";
    private static final String TAG = "PlaylistPageController";
    private final C22245W2 bindingComp;
    private final Context mCtx;
    private final SelectPlaylistViewModel mViewModel;
    private final InterfaceC10743b viewCallback;
    private final InterfaceC9131C viewLifecycleOwner;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC10743b {
        /* JADX INFO: renamed from: s */
        void mo15408s(MediaEntity mediaEntity);

        /* JADX INFO: renamed from: v */
        void mo15409v();
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C10744c implements InterfaceC10419e0<C10606Z0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f39735b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f39736c;

        public C10744c(MediaEntity mediaEntity, String str) {
            this.f39735b = mediaEntity;
            this.f39736c = str;
        }

        @Override // com.airbnb.epoxy.InterfaceC10419e0
        /* JADX INFO: renamed from: i */
        public final void mo222i(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, View view, int i10) {
            SelectPlaylistPageController selectPlaylistPageController = SelectPlaylistPageController.this;
            InterfaceC10743b interfaceC10743b = selectPlaylistPageController.viewCallback;
            MediaEntity mediaEntity = this.f39735b;
            interfaceC10743b.mo15408s(mediaEntity);
            CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
            if (collectionItemView != null) {
                EnumC13331b.m16900G(selectPlaylistPageController.mCtx, collectionItemView, mediaEntity.getId(), ClickEvent.ClickTargetType.playlist, this.f39736c);
            } else {
                String unused = SelectPlaylistPageController.TAG;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectPlaylistPageController(Context mCtx, SelectPlaylistViewModel mViewModel, InterfaceC9131C viewLifecycleOwner, InterfaceC10743b viewCallback) {
        super(AbstractC10449r.defaultModelBuildingHandler, C10447q.m14964a());
        C19981l.m26525g(mCtx, "mCtx");
        C19981l.m26525g(mViewModel, "mViewModel");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        C19981l.m26525g(viewCallback, "viewCallback");
        this.mCtx = mCtx;
        this.mViewModel = mViewModel;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.viewCallback = viewCallback;
        this.bindingComp = new C22245W2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4(final SelectPlaylistPageController selectPlaylistPageController, final InterfaceC13380n0 interfaceC13380n0, C13438o0 c13438o0, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22337b8 abstractC22337b8 = viewDataBinding instanceof AbstractC22337b8 ? (AbstractC22337b8) viewDataBinding : null;
        if (abstractC22337b8 != null) {
            abstractC22337b8.f73636Y.setClipToOutline(true);
            abstractC22337b8.f73635X.setOnClickListener(new View.OnClickListener() { // from class: o7.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SelectPlaylistPageController.buildModels$lambda$5$lambda$4$lambda$3$lambda$2(this.f68706a, interfaceC13380n0, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$2(SelectPlaylistPageController selectPlaylistPageController, InterfaceC13380n0 interfaceC13380n0, View view) {
        selectPlaylistPageController.viewCallback.mo15409v();
        CollectionItemView itemToAddToPlaylist = selectPlaylistPageController.mViewModel.getItemToAddToPlaylist();
        if (itemToAddToPlaylist != null) {
            EnumC13331b.m16900G(selectPlaylistPageController.mCtx, itemToAddToPlaylist, NEW_PLAYLIST_TARGET_ID, ClickEvent.ClickTargetType.button, null);
        }
    }

    private final void buildPlaylist(MediaEntity playlist, String sectionName, boolean playlistAlreadyContainsItem) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        String imageUrl = playlist.getImageUrl();
        if (imageUrl != null) {
            mutableLiveData.setValue(new String[]{imageUrl});
        }
        C10606Z0 c10606z0 = new C10606Z0();
        c10606z0.m14988p(sectionName + ":" + playlist.getPersistentId());
        String artworkBGColor = playlist.getArtworkBGColor();
        c10606z0.m14991t();
        c10606z0.f39437x = artworkBGColor;
        Integer numValueOf = Integer.valueOf(playlist.getContentType());
        c10606z0.m14991t();
        c10606z0.f39429M = numValueOf;
        c10606z0.m14991t();
        c10606z0.f39436l = mutableLiveData;
        boolean z10 = false;
        Integer numValueOf2 = Integer.valueOf(this.bindingComp.mo16509b(playlist.toCollectionItemView(null, false)));
        c10606z0.m14991t();
        c10606z0.f39438y = numValueOf2;
        String strM15592a = UtilsKt.m15592a(playlist);
        c10606z0.m14991t();
        c10606z0.f39427H = strM15592a;
        boolean z11 = playlist.getUniversalCloudLibraryId() != null;
        c10606z0.m14991t();
        c10606z0.f39428L = z11;
        String title = playlist.getTitle();
        c10606z0.m14991t();
        c10606z0.f39430Q = title;
        boolean zM15436g = C10746b.c.m15436g(playlist);
        c10606z0.m14991t();
        c10606z0.f39434W = zM15436g;
        String string = playlistAlreadyContainsItem ? this.mCtx.getString(R.string.select_playlist_page_item_already_added) : null;
        c10606z0.m14991t();
        c10606z0.f39431T = string;
        if (C15564i.m19437t()) {
            LibraryAttributes libraryAttributes = playlist.getLibraryAttributes();
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
            if (playlistLibraryAttributes != null && playlistLibraryAttributes.getIsCollaborative()) {
                z10 = true;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z10);
        c10606z0.m14991t();
        c10606z0.f39433V = boolValueOf;
        C10744c c10744c = new C10744c(playlist, sectionName);
        c10606z0.m14991t();
        c10606z0.f39432U = new ViewOnClickListenerC10448q0(c10744c);
        C21122t0 c21122t0 = new C21122t0(playlist, this, mutableLiveData);
        c10606z0.m14991t();
        c10606z0.f39435k = c21122t0;
        add(c10606z0);
    }

    public static /* synthetic */ void buildPlaylist$default(SelectPlaylistPageController selectPlaylistPageController, MediaEntity mediaEntity, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        selectPlaylistPageController.buildPlaylist(mediaEntity, str, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildPlaylist$lambda$14$lambda$13(MediaEntity mediaEntity, SelectPlaylistPageController selectPlaylistPageController, MutableLiveData mutableLiveData, C10606Z0 c10606z0, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22640sc abstractC22640sc = viewDataBinding instanceof AbstractC22640sc ? (AbstractC22640sc) viewDataBinding : null;
        if (abstractC22640sc == null || mediaEntity.getPersistentId() == null) {
            return;
        }
        abstractC22640sc.mo11685g0(selectPlaylistPageController.viewLifecycleOwner);
        CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null, false);
        if (collectionItemView != null) {
            EnumC11551N.INSTANCE.m15830w(new DelegatingCollectionItemView(collectionItemView, mutableLiveData, false, 4, null));
        }
    }

    private final void buildSectionHeader(String sectionTitle) {
        C10560F0 c10560f0 = new C10560F0();
        c10560f0.m14988p("extra:header:" + sectionTitle);
        c10560f0.m15212O(new SpannableString(sectionTitle));
        c10560f0.m15211N(true);
        Float fValueOf = Float.valueOf(this.mCtx.getResources().getDimension(R.dimen.playlist_item_margin_horizontal));
        c10560f0.m14991t();
        c10560f0.f38581M = fValueOf;
        add(c10560f0);
    }

    @Override // com.airbnb.epoxy.Typed4EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(List<? extends CollectionItemView> list, AbstractC10525l abstractC10525l, List<? extends MediaEntity> list2, Set<? extends Long> set) {
        buildModels2(list, abstractC10525l, list2, (Set<Long>) set);
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(List<? extends CollectionItemView> suggestedPlaylists, AbstractC10525l allUserPlaylists, List<? extends MediaEntity> searchResults, Set<Long> redundantPlaylistPids) {
        CollectionItemView itemAtIndex;
        if (redundantPlaylistPids == null) {
            redundantPlaylistPids = C10087z.f36821a;
        }
        C13438o0 c13438o0 = new C13438o0();
        c13438o0.m14988p(NEW_PLAYLIST_MODEL_ID);
        C3980j c3980j = new C3980j(this, c13438o0);
        c13438o0.m14991t();
        c13438o0.f46928k = c3980j;
        add(c13438o0);
        List<? extends CollectionItemView> list = suggestedPlaylists;
        if (list != null && !list.isEmpty()) {
            String string = this.mCtx.getString(R.string.recently_edited_playlist);
            C19981l.m26524f(string, "getString(...)");
            buildSectionHeader(string);
        }
        if (suggestedPlaylists != null) {
            for (CollectionItemView collectionItemView : suggestedPlaylists) {
                buildPlaylist(C0589e.m1173i(collectionItemView), RECENTS_SECTION_NAME, redundantPlaylistPids.contains(Long.valueOf(collectionItemView.getPersistentId())));
            }
        }
        int itemCount = allUserPlaylists != null ? allUserPlaylists.getItemCount() : 0;
        if (itemCount > 0) {
            String string2 = this.mCtx.getString(R.string.all_playlists);
            C19981l.m26524f(string2, "getString(...)");
            buildSectionHeader(string2);
        }
        for (int i10 = 0; i10 < itemCount; i10++) {
            if (allUserPlaylists != null && (itemAtIndex = allUserPlaylists.getItemAtIndex(i10)) != null && itemAtIndex.isEditable()) {
                buildPlaylist(C0589e.m1173i(itemAtIndex), ALL_PLAYLISTS_SECTION_NAME, redundantPlaylistPids.contains(Long.valueOf(itemAtIndex.getPersistentId())));
            }
        }
        if (searchResults != null) {
            for (MediaEntity mediaEntity : searchResults) {
                buildPlaylist(mediaEntity, SEARCH_SECTION_NAME, C10083v.m14436T(redundantPlaylistPids, mediaEntity.getPersistentId()));
            }
        }
    }
}
