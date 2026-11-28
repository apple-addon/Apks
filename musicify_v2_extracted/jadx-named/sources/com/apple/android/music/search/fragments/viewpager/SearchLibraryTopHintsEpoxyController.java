package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10076o;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10392J;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.listennow.ViewOnClickListenerC13051D;
import com.apple.android.music.listennow.ViewOnLongClickListenerC13049B;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C13641a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p119Fa.C1375c;
import p119Fa.C1379g;
import p140Ga.C1627b;
import p160Ha.InterfaceC1910a;
import p160Ha.InterfaceC1911b;
import p160Ha.InterfaceC1912c;
import p196J4.C2657X3;
import p282N8.C3931c;
import p282N8.C3932d;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010%\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030 2\u0006\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010 H\u0014¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020/¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u000f2\u0006\u0010,\u001a\u000202¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\u000f2\u0006\u0010,\u001a\u000205¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u000f2\u0006\u00109\u001a\u000208H\u0014¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b<\u0010=J!\u0010>\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b>\u0010?J!\u0010@\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b@\u0010?J!\u0010A\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bA\u0010?J!\u0010B\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bB\u0010?J!\u0010C\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bC\u0010?J\u0015\u0010D\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bD\u0010EJ\u001f\u0010K\u001a\u00020J2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bK\u0010LJ!\u0010M\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bM\u0010?R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010NR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010OR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010PR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010QR\u0018\u0010R\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010TR$\u0010V\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R0\u0010]\u001a\u0010\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\"\u0018\u00010\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0017\u0010e\u001a\u00020J8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR0\u0010k\u001a\u001e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020J0ij\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020J`j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006m"}, m26487d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;", "Lcom/airbnb/epoxy/r;", "LHa/a;", "LHa/b;", "mSearchItemClickListener", "LHa/c;", "mSearchPlaylistEditListener", "LGa/b;", "mViewCtrl", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(LHa/b;LHa/c;LGa/b;Landroidx/lifecycle/C;)V", "", "isAddMusicMode", "", "setAddMusicMode", "(Z)V", "Lcom/apple/android/music/player/a;", "state", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "appSearchResultsResponse", "setData", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V", "hasResults", "()Z", "buildModels", "()V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", LookupType.ITEM, "onPersistentIdUpdated", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "e", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "isLibraryHintsEmpty", "()Ljava/lang/Boolean;", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "putBackSwipedItem", "(I)V", "", "trackId", "", "trackPid", "Lt8/c;", "getTrackDownloadProgressListener", "(Ljava/lang/String;J)Lt8/c;", "onSwipeAction", "LHa/b;", "LHa/c;", "LGa/b;", "Landroidx/lifecycle/C;", "libraryTopHintsResponseApp", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "Z", "LN8/d;", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "playbackState", "Lcom/apple/android/music/player/a;", "containerDownloadProgressListener", "Lt8/c;", "getContainerDownloadProgressListener", "()Lt8/c;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "trackProgressListenerMap", "Ljava/util/HashMap;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SearchLibraryTopHintsEpoxyController extends AbstractC10449r implements InterfaceC1910a {
    public static final int $stable = 8;
    private final InterfaceC23302c containerDownloadProgressListener;
    private Map<String, Integer> idsToIndex;
    private C3932d impressionLogger;
    private boolean isAddMusicMode;
    private SearchResultsResponse.SearchSectionResultResponse libraryTopHintsResponseApp;
    private final InterfaceC1911b mSearchItemClickListener;
    private final InterfaceC1912c mSearchPlaylistEditListener;
    private final C1627b mViewCtrl;
    private C13641a playbackState;
    private final HashMap<String, InterfaceC23302c> trackProgressListenerMap;
    private final InterfaceC9131C viewLifecycleOwner;

    public SearchLibraryTopHintsEpoxyController(InterfaceC1911b interfaceC1911b, InterfaceC1912c interfaceC1912c, C1627b mViewCtrl, InterfaceC9131C viewLifecycleOwner) {
        C19981l.m26525g(mViewCtrl, "mViewCtrl");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mSearchItemClickListener = interfaceC1911b;
        this.mSearchPlaylistEditListener = interfaceC1912c;
        this.mViewCtrl = mViewCtrl;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.idsToIndex = new LinkedHashMap();
        this.playbackState = C13641a.f47589g;
        this.containerDownloadProgressListener = new C14712a();
        this.trackProgressListenerMap = new HashMap<>(10);
    }

    private static final boolean buildModels$lambda$0(MediaEntity entity) {
        C19981l.m26525g(entity, "entity");
        return (entity.getContentType() == 6 || entity.getContentType() == 7 || entity.getContentType() == 26 || entity.getContentType() == 30 || entity.getContentType() == 27) ? false : true;
    }

    private static final boolean buildModels$lambda$1(MediaEntity entity) {
        C19981l.m26525g(entity, "entity");
        return (entity.getContentType() == 2 || entity.getContentType() == 14) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$12$lambda$11(final SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController, final MediaEntity mediaEntity, C1379g c1379g, C1375c c1375c, final int i10) {
        c1375c.m2361n().setOnClickListener(new ViewOnClickListenerC14737t());
        c1375c.m2351d().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.search.fragments.viewpager.u
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                SearchLibraryTopHintsEpoxyController.buildModels$lambda$12$lambda$11$lambda$9(this.f50400a, mediaEntity, i10, compoundButton, z10);
            }
        });
        c1375c.m2356i().setOnClickListener(new ViewOnClickListenerC13051D(searchLibraryTopHintsEpoxyController, mediaEntity, i10, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$12$lambda$11$lambda$10(SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        C1627b c1627b = searchLibraryTopHintsEpoxyController.mViewCtrl;
        C19981l.m26522d(view);
        c1627b.mo2721q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$12$lambda$11$lambda$9(SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController, MediaEntity mediaEntity, int i10, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        if (z10) {
            InterfaceC1912c interfaceC1912c = searchLibraryTopHintsEpoxyController.mSearchPlaylistEditListener;
            if (interfaceC1912c != null) {
                interfaceC1912c.mo3212C0(mediaEntity, i10);
                return;
            }
            return;
        }
        InterfaceC1912c interfaceC1912c2 = searchLibraryTopHintsEpoxyController.mSearchPlaylistEditListener;
        if (interfaceC1912c2 != null) {
            interfaceC1912c2.mo3213U0(mediaEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC23302c getTrackDownloadProgressListener(String trackId, long trackPid) {
        if (this.trackProgressListenerMap.containsKey(trackId)) {
            InterfaceC23302c interfaceC23302c = this.trackProgressListenerMap.get(trackId);
            C19981l.m26522d(interfaceC23302c);
            return interfaceC23302c;
        }
        C14713b c14713b = new C14713b(this, trackId, trackPid);
        this.trackProgressListenerMap.put(trackId, c14713b);
        return c14713b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$14(AbstractC10469w abstractC10469w, SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController, int i10, View view) {
        if (abstractC10469w instanceof C1379g) {
            C1379g c1379g = (C1379g) abstractC10469w;
            MediaEntity mediaEntity = c1379g.f4188x;
            C1627b c1627b = searchLibraryTopHintsEpoxyController.mViewCtrl;
            C19981l.m26522d(view);
            c1627b.mo2719j(mediaEntity, view, i10, null);
            MediaEntity mediaEntity2 = c1379g.f4188x;
            mediaEntity2.setFromLibrary(Boolean.TRUE);
            InterfaceC1911b interfaceC1911b = searchLibraryTopHintsEpoxyController.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3211o(mediaEntity2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onModelBound$lambda$16(AbstractC10469w abstractC10469w, SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController, int i10, View view) {
        if (!(abstractC10469w instanceof C1379g)) {
            return true;
        }
        MediaEntity mediaEntity = ((C1379g) abstractC10469w).f4188x;
        C1627b c1627b = searchLibraryTopHintsEpoxyController.mViewCtrl;
        C19981l.m26522d(view);
        c1627b.mo2721q(mediaEntity, view, i10, null);
        return true;
    }

    private final void onSwipeAction(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        putBackSwipedItem(position);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3208c0();
                return;
            }
            return;
        }
        C1627b.m2723z0(this.mViewCtrl, item);
        if (item != null) {
            C14681F.a.m18895n(item, item.getContentType());
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void buildModels() {
        List<MediaEntity> data;
        Float downloadProgress;
        Boolean boolIsItemInSession;
        Map<String, Integer> map;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.libraryTopHintsResponseApp;
        if (searchSectionResultResponse == null || (data = searchSectionResultResponse.getData()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            MediaEntity mediaEntity = (MediaEntity) obj;
            if (!this.isAddMusicMode || buildModels$lambda$0(mediaEntity)) {
                if (MediaPlaybackPreferences.getInstance().areMusicVideosAllowed() || buildModels$lambda$1(mediaEntity)) {
                    arrayList.add(obj);
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (hashSet.add(((MediaEntity) obj2).getId())) {
                arrayList2.add(obj2);
            }
        }
        int i10 = 0;
        for (Object obj3 : arrayList2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            MediaEntity mediaEntity2 = (MediaEntity) obj3;
            C1379g c1379g = new C1379g(mediaEntity2);
            c1379g.f37199l = this.viewLifecycleOwner;
            String id2 = mediaEntity2.getId();
            if (id2 != null && (map = this.idsToIndex) != null) {
                map.put(id2, Integer.valueOf(i10));
            }
            InterfaceC1912c interfaceC1912c = this.mSearchPlaylistEditListener;
            if (interfaceC1912c != null && (boolIsItemInSession = interfaceC1912c.isItemInSession(mediaEntity2)) != null) {
                boolean zBooleanValue = boolIsItemInSession.booleanValue();
                c1379g.m14991t();
                c1379g.f4182Q = zBooleanValue;
            }
            c1379g.f4180L = this.isAddMusicMode;
            c1379g.f4185V = C10746b.c.m15436g(mediaEntity2);
            boolean zM17279c = this.playbackState.m17279c(mediaEntity2);
            c1379g.m14991t();
            c1379g.f4187X = zM17279c;
            if (mediaEntity2.isAvailable()) {
                InterfaceC1912c interfaceC1912c2 = this.mSearchPlaylistEditListener;
                c1379g.f4181M = !(interfaceC1912c2 != null ? interfaceC1912c2.mo3214Y0(mediaEntity2) : true);
                if (mediaEntity2.getLibraryAttributes() != null) {
                    C12357a.f44236a.getClass();
                    int iM16313i = C12357a.m16313i(mediaEntity2);
                    mediaEntity2.getTitle();
                    c1379g.m2373O(iM16313i);
                } else {
                    c1379g.m2373O(0);
                }
            } else {
                mediaEntity2.getTitle();
                c1379g.m2373O(0);
            }
            LibraryAttributes libraryAttributes = mediaEntity2.getLibraryAttributes();
            if (libraryAttributes == null || !libraryAttributes.getIsDownloaded()) {
                Attributes attributes = mediaEntity2.getAttributes();
                if (attributes != null && (downloadProgress = attributes.getDownloadProgress()) != null) {
                    float fFloatValue = downloadProgress.floatValue();
                    c1379g.m14991t();
                    c1379g.f4183T = fFloatValue;
                }
            } else {
                Attributes attributes2 = mediaEntity2.getAttributes();
                if (attributes2 != null) {
                    attributes2.setDownloadProgress(Float.valueOf(0.0f));
                }
            }
            C2657X3 c2657x3 = new C2657X3(this, mediaEntity2);
            c1379g.m14991t();
            c1379g.f4190Y = c2657x3;
            c1379g.m14988p(mediaEntity2.getId() + i10);
            addInternal(c1379g);
            c1379g.m14987e(this);
            i10 = i11;
        }
    }

    public final InterfaceC23302c getContainerDownloadProgressListener() {
        return this.containerDownloadProgressListener;
    }

    public final Map<String, Integer> getIdsToIndex() {
        return this.idsToIndex;
    }

    public final C3932d getImpressionLogger() {
        return this.impressionLogger;
    }

    public final boolean hasResults() {
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.libraryTopHintsResponseApp;
        List<MediaEntity> data = searchSectionResultResponse != null ? searchSectionResultResponse.getData() : null;
        return !(data == null || data.isEmpty());
    }

    public final Boolean isLibraryHintsEmpty() {
        List<MediaEntity> data;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.libraryTopHintsResponseApp;
        if (searchSectionResultResponse == null || (data = searchSectionResultResponse.getData()) == null) {
            return null;
        }
        return Boolean.valueOf(data.isEmpty());
    }

    @Override // p160Ha.InterfaceC1910a
    public void onAddToLibraryItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        onSwipeAction(item, position);
    }

    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        InterfaceC1911b interfaceC1911b;
        List<MediaEntity> data;
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3293a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.libraryTopHintsResponseApp;
            if (searchSectionResultResponse != null && (data = searchSectionResultResponse.getData()) != null) {
                mediaEntity = data.get(iIntValue);
            }
        }
        if (mediaEntity == null || (interfaceC1911b = this.mSearchItemClickListener) == null) {
            return;
        }
        interfaceC1911b.mo3207Y(mediaEntity);
    }

    @Override // p160Ha.InterfaceC1910a
    public void onAddToQueueItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        putBackSwipedItem(position);
        if (item != null) {
            this.mViewCtrl.m16074X(item);
            return;
        }
        InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
        if (interfaceC1911b != null) {
            interfaceC1911b.mo3208c0();
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33596b0 = true;
        }
    }

    @Override // p160Ha.InterfaceC1910a
    public void onDeleteFromLibraryItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        putBackSwipedItem(position);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3208c0();
                return;
            }
            return;
        }
        C1627b c1627b = this.mViewCtrl;
        boolean z10 = c1627b.f42884H;
        if (item == null) {
            return;
        }
        c1627b.m16092v0(item.toCollectionItemView(null, false), z10);
    }

    @Override // p160Ha.InterfaceC1910a
    public void onDownloadItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        onSwipeAction(item, position);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onModelBound(C10392J holder, final AbstractC10469w<?> boundModel, final int position, AbstractC10469w<?> previouslyBoundModel) {
        C19981l.m26525g(holder, "holder");
        C19981l.m26525g(boundModel, "boundModel");
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.search.fragments.viewpager.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchLibraryTopHintsEpoxyController.onModelBound$lambda$14(boundModel, this, position, view);
            }
        };
        View view = holder.f33718a;
        view.setOnClickListener(onClickListener);
        view.setOnLongClickListener(new ViewOnLongClickListenerC13049B(position, 1, boundModel, this));
        if (boundModel instanceof C1379g) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(1);
            MediaEntity mediaEntity = ((C1379g) boundModel).f4188x;
            String id2 = mediaEntity.getId();
            HashMap map = new HashMap();
            map.put("lyricSnippet", "libraryItem");
            map.put("artistName", "libraryItem");
            C3931c.Companion.getClass();
            if (C3931c.c.m6026c(mediaEntity)) {
                map.put("playType", "trackSelection");
            }
            if (map.isEmpty()) {
                map = null;
            }
            C3931c c3931c = new C3931c();
            new ArrayList();
            c3931c.f13379a = id2;
            c3931c.f13380b = 0;
            c3931c.f13381c = "ContentListItem";
            c3931c.f13382d = null;
            c3931c.f13383e = position;
            c3931c.f13384f = arrayList;
            c3931c.f13385g = null;
            c3931c.f13387i = map;
            c3931c.f13388j = null;
            c3931c.f13392n = "libraryItem";
            c3931c.f13393o = "libraryItem";
            c3931c.f13389k = arrayList2;
            c3931c.f13394p = null;
            c3931c.f13395q = "libraryItem";
            c3931c.f13396r = false;
            c3931c.f13397s = false;
            c3931c.f13390l = null;
            c3931c.f13391m = null;
            c3931c.f13386h = null;
            c3931c.f13398t = null;
            c3931c.f13399u = true;
            C3932d c3932d = this.impressionLogger;
            if (c3932d != null) {
                c3932d.m6035h(c3931c, mediaEntity.getRecommendationId());
            }
        }
    }

    public final void onPersistentIdUpdated(MediaEntity item) {
        List<MediaEntity> data;
        C19981l.m26525g(item, "item");
        item.getId();
        item.getPersistentId();
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(item.getId()) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.libraryTopHintsResponseApp;
            if (searchSectionResultResponse != null && (data = searchSectionResultResponse.getData()) != null) {
                mediaEntity = data.get(iIntValue);
            }
        }
        if (mediaEntity != null) {
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes == null) {
                Long persistentId = item.getPersistentId();
                libraryAttributes = new ItemLibraryAttributes(persistentId != null ? persistentId.longValue() : 0L);
            }
            Long persistentId2 = mediaEntity.getPersistentId();
            if (persistentId2 != null) {
                libraryAttributes.setPersistentId(persistentId2.longValue());
            }
            libraryAttributes.setInMyLibrary(true);
            libraryAttributes.setActionButtonState(1);
            mediaEntity.setLibraryAttributes(libraryAttributes);
            requestModelBuild();
        }
    }

    @Override // p160Ha.InterfaceC1910a
    public void onPlayNextItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        putBackSwipedItem(position);
        if (item != null) {
            this.mViewCtrl.m16081d0(item);
            return;
        }
        InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
        if (interfaceC1911b != null) {
            interfaceC1911b.mo3208c0();
        }
    }

    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        List<MediaEntity> data;
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3293a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.libraryTopHintsResponseApp;
            if (searchSectionResultResponse != null && (data = searchSectionResultResponse.getData()) != null) {
                mediaEntity = data.get(iIntValue);
            }
        }
        if (mediaEntity != null) {
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes != null) {
                libraryAttributes.setInMyLibrary(true);
            }
            LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
            if (libraryAttributes2 != null) {
                libraryAttributes2.setDownloaded(true);
            }
            Long persistentId = mediaEntity.getPersistentId();
            if (persistentId != null && persistentId.longValue() == 0) {
                long j10 = e10.f3294b;
                if (j10 != 0) {
                    mediaEntity.setPersistentId(j10);
                }
            }
            LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
            if (libraryAttributes3 != null) {
                libraryAttributes3.setActionButtonState(0);
            }
            requestModelBuild();
        }
    }

    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        List<MediaEntity> data;
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3293a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.libraryTopHintsResponseApp;
            if (searchSectionResultResponse != null && (data = searchSectionResultResponse.getData()) != null) {
                mediaEntity = data.get(iIntValue);
            }
        }
        if (mediaEntity != null) {
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes != null) {
                libraryAttributes.setInMyLibrary(false);
            }
            LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
            if (libraryAttributes2 != null) {
                libraryAttributes2.setDownloaded(false);
            }
            mediaEntity.setPersistentId(0L);
            LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
            if (libraryAttributes3 != null) {
                libraryAttributes3.setActionButtonState(0);
            }
            requestModelBuild();
        }
    }

    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        List<MediaEntity> data;
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3293a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.libraryTopHintsResponseApp;
            if (searchSectionResultResponse != null && (data = searchSectionResultResponse.getData()) != null) {
                mediaEntity = data.get(iIntValue);
            }
        }
        if (mediaEntity != null) {
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes != null) {
                libraryAttributes.setDownloaded(false);
            }
            LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
            if (libraryAttributes2 != null) {
                libraryAttributes2.setActionButtonState(1);
            }
            requestModelBuild();
        }
    }

    public final void putBackSwipedItem(int position) {
        isBuildingModels();
        if (isBuildingModels()) {
            return;
        }
        notifyModelChanged(position);
    }

    public final void setAddMusicMode(boolean isAddMusicMode) {
        this.isAddMusicMode = isAddMusicMode;
    }

    public final void setData(SearchResultsResponse.SearchSectionResultResponse appSearchResultsResponse) {
        this.libraryTopHintsResponseApp = appSearchResultsResponse;
        requestModelBuild();
    }

    public final void setIdsToIndex(Map<String, Integer> map) {
        this.idsToIndex = map;
    }

    public final void setImpressionLogger(C3932d c3932d) {
        this.impressionLogger = c3932d;
    }

    public final void setPlaybackState(C13641a state) {
        C19981l.m26525g(state, "state");
        C13641a c13641a = this.playbackState;
        this.playbackState = state;
        if (state.m17281e(c13641a) && hasResults()) {
            requestModelBuild();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14712a implements InterfaceC23302c {

        /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f50333a;

            static {
                int[] iArr = new int[EnumC23303d.values().length];
                try {
                    iArr[EnumC23303d.IDLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC23303d.REQUEST_RECEIVED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC23303d.START.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC23303d.CANCEL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC23303d.ERROR.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC23303d.COMPLETE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f50333a = iArr;
            }
        }

        public C14712a() {
        }

        @Override // p881t8.InterfaceC23302c
        public final String getIdForDownloadProgress() {
            return null;
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d newState) {
            List<MediaEntity> data;
            C19981l.m26525g(newState, "newState");
            if (c23301b != null) {
                c23301b.getId();
            }
            if (c23301b != null) {
                SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = SearchLibraryTopHintsEpoxyController.this;
                Map<String, Integer> idsToIndex = searchLibraryTopHintsEpoxyController.getIdsToIndex();
                MediaEntity mediaEntity = null;
                Integer num = idsToIndex != null ? idsToIndex.get(c23301b.getId()) : null;
                if (num != null) {
                    int iIntValue = num.intValue();
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = searchLibraryTopHintsEpoxyController.libraryTopHintsResponseApp;
                    if (searchSectionResultResponse != null && (data = searchSectionResultResponse.getData()) != null) {
                        mediaEntity = data.get(iIntValue);
                    }
                }
                if (mediaEntity != null) {
                    mediaEntity.getId();
                }
                if (mediaEntity != null) {
                    mediaEntity.getPersistentId();
                }
                newState.toString();
                if (mediaEntity != null) {
                    LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                    if (libraryAttributes == null) {
                        Long persistentId = mediaEntity.getPersistentId();
                        libraryAttributes = new ItemLibraryAttributes(persistentId != null ? persistentId.longValue() : 0L);
                    }
                    mediaEntity.setLibraryAttributes(libraryAttributes);
                    switch (a.f50333a[newState.ordinal()]) {
                        case 1:
                        case 2:
                            LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes2 != null) {
                                libraryAttributes2.setActionButtonState(8);
                            }
                            break;
                        case 3:
                            LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes3 != null) {
                                libraryAttributes3.setActionButtonState(8);
                            }
                            String id2 = mediaEntity.getId();
                            Long persistentId2 = mediaEntity.getPersistentId();
                            if (id2 != null && persistentId2 != null) {
                                C12357a.m16321q(searchLibraryTopHintsEpoxyController.getTrackDownloadProgressListener(id2, persistentId2.longValue()));
                            }
                            break;
                        case 4:
                        case 5:
                            LibraryAttributes libraryAttributes4 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes4 != null) {
                                libraryAttributes4.setDownloaded(false);
                            }
                            LibraryAttributes libraryAttributes5 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes5 != null) {
                                libraryAttributes5.setActionButtonState(1);
                            }
                            break;
                        case 6:
                            LibraryAttributes libraryAttributes6 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes6 != null) {
                                libraryAttributes6.setDownloaded(true);
                            }
                            LibraryAttributes libraryAttributes7 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes7 != null) {
                                libraryAttributes7.setActionButtonState(3);
                            }
                            InterfaceC23302c interfaceC23302c = (InterfaceC23302c) searchLibraryTopHintsEpoxyController.trackProgressListenerMap.remove(c23301b.getId());
                            if (interfaceC23302c != null) {
                                C12357a.m16325u(interfaceC23302c);
                            }
                            break;
                    }
                    searchLibraryTopHintsEpoxyController.requestModelBuild();
                }
            }
        }

        @Override // p881t8.InterfaceC23302c
        public final boolean shouldReceiveDownloadProgress() {
            return false;
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadProgressChanged(float f10) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$12$lambda$11$lambda$8(View view) {
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14713b implements InterfaceC23302c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f50334a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ SearchLibraryTopHintsEpoxyController f50335b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f50336c;

        public C14713b(SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController, String str, long j10) {
            this.f50334a = str;
            this.f50335b = searchLibraryTopHintsEpoxyController;
            this.f50336c = j10;
        }

        @Override // p881t8.InterfaceC23302c
        public final String getIdForDownloadProgress() {
            return String.valueOf(this.f50336c);
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadProgressChanged(float f10) {
            List<MediaEntity> data;
            SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = this.f50335b;
            Map<String, Integer> idsToIndex = searchLibraryTopHintsEpoxyController.getIdsToIndex();
            MediaEntity mediaEntity = null;
            Integer num = idsToIndex != null ? idsToIndex.get(this.f50334a) : null;
            if (num != null) {
                int iIntValue = num.intValue();
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = searchLibraryTopHintsEpoxyController.libraryTopHintsResponseApp;
                if (searchSectionResultResponse != null && (data = searchSectionResultResponse.getData()) != null) {
                    mediaEntity = data.get(iIntValue);
                }
            }
            if (mediaEntity != null) {
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                if (libraryAttributes == null || !libraryAttributes.getIsDownloaded()) {
                    LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                    if (libraryAttributes2 != null) {
                        libraryAttributes2.setActionButtonState(2);
                    }
                    Attributes attributes = mediaEntity.getAttributes();
                    if (attributes != null) {
                        attributes.setDownloadProgress(Float.valueOf(f10));
                    }
                } else {
                    Attributes attributes2 = mediaEntity.getAttributes();
                    if (attributes2 != null) {
                        attributes2.setDownloadProgress(Float.valueOf(0.0f));
                    }
                }
                searchLibraryTopHintsEpoxyController.requestModelBuild();
            }
        }

        @Override // p881t8.InterfaceC23302c
        public final boolean shouldReceiveDownloadProgress() {
            return true;
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d) {
        }
    }
}
