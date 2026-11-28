package com.apple.android.music.search.fragments.viewpager;

import J4.X3;
import android.view.View;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.J;
import com.apple.android.medialibrary.library.MediaLibrary;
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
import com.apple.android.music.player.C3882a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010%\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030 2\u0006\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010 H\u0014¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020/¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u000f2\u0006\u0010,\u001a\u000202¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\u000f2\u0006\u0010,\u001a\u000205¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u000f2\u0006\u00109\u001a\u000208H\u0014¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b<\u0010=J!\u0010>\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b>\u0010?J!\u0010@\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b@\u0010?J!\u0010A\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bA\u0010?J!\u0010B\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bB\u0010?J!\u0010C\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bC\u0010?J\u0015\u0010D\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bD\u0010EJ\u001f\u0010K\u001a\u00020J2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bK\u0010LJ!\u0010M\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bM\u0010?R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010NR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010OR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010PR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010QR\u0018\u0010R\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010TR$\u0010V\u001a\u0004\u0018\u00010U8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R0\u0010]\u001a\u0010\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\"\u0018\u00010\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0017\u0010e\u001a\u00020J8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR0\u0010k\u001a\u001e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020J0ij\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020J`j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006m"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchLibraryTopHintsEpoxyController;", "Lcom/airbnb/epoxy/r;", "LHa/a;", "LHa/b;", "mSearchItemClickListener", "LHa/c;", "mSearchPlaylistEditListener", "LGa/b;", "mViewCtrl", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(LHa/b;LHa/c;LGa/b;Landroidx/lifecycle/C;)V", "", "isAddMusicMode", "", "setAddMusicMode", "(Z)V", "Lcom/apple/android/music/player/a;", "state", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "appSearchResultsResponse", "setData", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V", "hasResults", "()Z", "buildModels", "()V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", LookupType.ITEM, "onPersistentIdUpdated", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "e", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "isLibraryHintsEmpty", "()Ljava/lang/Boolean;", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "putBackSwipedItem", "(I)V", "", "trackId", "", "trackPid", "Lt8/c;", "getTrackDownloadProgressListener", "(Ljava/lang/String;J)Lt8/c;", "onSwipeAction", "LHa/b;", "LHa/c;", "LGa/b;", "Landroidx/lifecycle/C;", "libraryTopHintsResponseApp", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "Z", "LN8/d;", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "playbackState", "Lcom/apple/android/music/player/a;", "containerDownloadProgressListener", "Lt8/c;", "getContainerDownloadProgressListener", "()Lt8/c;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "trackProgressListenerMap", "Ljava/util/HashMap;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchLibraryTopHintsEpoxyController extends com.airbnb.epoxy.r implements Ha.a {
    public static final int $stable = 8;
    private final p398t8.c containerDownloadProgressListener;
    private Map<String, Integer> idsToIndex;
    private N8.d impressionLogger;
    private boolean isAddMusicMode;
    private SearchResultsResponse.SearchSectionResultResponse libraryTopHintsResponseApp;
    private final Ha.b mSearchItemClickListener;
    private final Ha.c mSearchPlaylistEditListener;
    private final Ga.b mViewCtrl;
    private C3882a playbackState;
    private final HashMap<String, p398t8.c> trackProgressListenerMap;
    private final androidx.lifecycle.C viewLifecycleOwner;

    public SearchLibraryTopHintsEpoxyController(Ha.b bVar, Ha.c cVar, Ga.b mViewCtrl, androidx.lifecycle.C viewLifecycleOwner) {
        kotlin.jvm.internal.l.g(mViewCtrl, "mViewCtrl");
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mSearchItemClickListener = bVar;
        this.mSearchPlaylistEditListener = cVar;
        this.mViewCtrl = mViewCtrl;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.idsToIndex = new LinkedHashMap();
        this.playbackState = C3882a.f46318g;
        this.containerDownloadProgressListener = new a();
        this.trackProgressListenerMap = new HashMap<>(10);
    }

    private static final boolean buildModels$lambda$0(MediaEntity entity) {
        kotlin.jvm.internal.l.g(entity, "entity");
        return (entity.getContentType() == 6 || entity.getContentType() == 7 || entity.getContentType() == 26 || entity.getContentType() == 30 || entity.getContentType() == 27) ? false : true;
    }

    private static final boolean buildModels$lambda$1(MediaEntity entity) {
        kotlin.jvm.internal.l.g(entity, "entity");
        return (entity.getContentType() == 2 || entity.getContentType() == 14) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$12$lambda$11(final SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController, final MediaEntity mediaEntity, Fa.g gVar, Fa.c cVar, final int i10) {
        cVar.n().setOnClickListener(new t());
        cVar.d().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.search.fragments.viewpager.u
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                SearchLibraryTopHintsEpoxyController.buildModels$lambda$12$lambda$11$lambda$9(this.f49033a, mediaEntity, i10, compoundButton, z10);
            }
        });
        cVar.i().setOnClickListener(new com.apple.android.music.listennow.D(searchLibraryTopHintsEpoxyController, mediaEntity, i10, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$12$lambda$11$lambda$10(SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        Ga.b bVar = searchLibraryTopHintsEpoxyController.mViewCtrl;
        kotlin.jvm.internal.l.d(view);
        bVar.q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$12$lambda$11$lambda$9(SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController, MediaEntity mediaEntity, int i10, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        if (z10) {
            Ha.c cVar = searchLibraryTopHintsEpoxyController.mSearchPlaylistEditListener;
            if (cVar != null) {
                cVar.C0(mediaEntity, i10);
                return;
            }
            return;
        }
        Ha.c cVar2 = searchLibraryTopHintsEpoxyController.mSearchPlaylistEditListener;
        if (cVar2 != null) {
            cVar2.U0(mediaEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p398t8.c getTrackDownloadProgressListener(String trackId, long trackPid) {
        if (this.trackProgressListenerMap.containsKey(trackId)) {
            p398t8.c cVar = this.trackProgressListenerMap.get(trackId);
            kotlin.jvm.internal.l.d(cVar);
            return cVar;
        }
        b bVar = new b(this, trackId, trackPid);
        this.trackProgressListenerMap.put(trackId, bVar);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$14(AbstractC3245w abstractC3245w, SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController, int i10, View view) {
        if (abstractC3245w instanceof Fa.g) {
            Fa.g gVar = (Fa.g) abstractC3245w;
            MediaEntity mediaEntity = gVar.f4171x;
            Ga.b bVar = searchLibraryTopHintsEpoxyController.mViewCtrl;
            kotlin.jvm.internal.l.d(view);
            bVar.j(mediaEntity, view, i10, null);
            MediaEntity mediaEntity2 = gVar.f4171x;
            mediaEntity2.setFromLibrary(Boolean.TRUE);
            Ha.b bVar2 = searchLibraryTopHintsEpoxyController.mSearchItemClickListener;
            if (bVar2 != null) {
                bVar2.o(mediaEntity2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onModelBound$lambda$16(AbstractC3245w abstractC3245w, SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController, int i10, View view) {
        if (!(abstractC3245w instanceof Fa.g)) {
            return true;
        }
        MediaEntity mediaEntity = ((Fa.g) abstractC3245w).f4171x;
        Ga.b bVar = searchLibraryTopHintsEpoxyController.mViewCtrl;
        kotlin.jvm.internal.l.d(view);
        bVar.q(mediaEntity, view, i10, null);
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
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            Ha.b bVar = this.mSearchItemClickListener;
            if (bVar != null) {
                bVar.c0();
                return;
            }
            return;
        }
        Ga.b.z0(this.mViewCtrl, item);
        if (item != null) {
            F.a.n(item, item.getContentType());
        }
    }

    @Override // com.airbnb.epoxy.r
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
                p042bi.o.z();
                throw null;
            }
            MediaEntity mediaEntity2 = (MediaEntity) obj3;
            Fa.g gVar = new Fa.g(mediaEntity2);
            gVar.l = this.viewLifecycleOwner;
            String id2 = mediaEntity2.getId();
            if (id2 != null && (map = this.idsToIndex) != null) {
                map.put(id2, Integer.valueOf(i10));
            }
            Ha.c cVar = this.mSearchPlaylistEditListener;
            if (cVar != null && (boolIsItemInSession = cVar.isItemInSession(mediaEntity2)) != null) {
                boolean zBooleanValue = boolIsItemInSession.booleanValue();
                gVar.t();
                gVar.f4165Q = zBooleanValue;
            }
            gVar.f4163L = this.isAddMusicMode;
            gVar.f4168V = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity2);
            boolean zC = this.playbackState.c(mediaEntity2);
            gVar.t();
            gVar.f4170X = zC;
            if (mediaEntity2.isAvailable()) {
                Ha.c cVar2 = this.mSearchPlaylistEditListener;
                gVar.f4164M = !(cVar2 != null ? cVar2.Y0(mediaEntity2) : true);
                if (mediaEntity2.getLibraryAttributes() != null) {
                    com.apple.android.music.download.controller.a.f43025a.getClass();
                    int i12 = com.apple.android.music.download.controller.a.i(mediaEntity2);
                    mediaEntity2.getTitle();
                    gVar.O(i12);
                } else {
                    gVar.O(0);
                }
            } else {
                mediaEntity2.getTitle();
                gVar.O(0);
            }
            LibraryAttributes libraryAttributes = mediaEntity2.getLibraryAttributes();
            if (libraryAttributes == null || !libraryAttributes.getIsDownloaded()) {
                Attributes attributes = mediaEntity2.getAttributes();
                if (attributes != null && (downloadProgress = attributes.getDownloadProgress()) != null) {
                    float fFloatValue = downloadProgress.floatValue();
                    gVar.t();
                    gVar.f4166T = fFloatValue;
                }
            } else {
                Attributes attributes2 = mediaEntity2.getAttributes();
                if (attributes2 != null) {
                    attributes2.setDownloadProgress(Float.valueOf(0.0f));
                }
            }
            X3 x10 = new X3(this, mediaEntity2);
            gVar.t();
            gVar.f4173Y = x10;
            gVar.p(mediaEntity2.getId() + i10);
            addInternal(gVar);
            gVar.e(this);
            i10 = i11;
        }
    }

    public final p398t8.c getContainerDownloadProgressListener() {
        return this.containerDownloadProgressListener;
    }

    public final Map<String, Integer> getIdsToIndex() {
        return this.idsToIndex;
    }

    public final N8.d getImpressionLogger() {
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

    @Override // Ha.a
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
        Ha.b bVar;
        List<MediaEntity> data;
        kotlin.jvm.internal.l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3287a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.libraryTopHintsResponseApp;
            if (searchSectionResultResponse != null && (data = searchSectionResultResponse.getData()) != null) {
                mediaEntity = data.get(iIntValue);
            }
        }
        if (mediaEntity == null || (bVar = this.mSearchItemClickListener) == null) {
            return;
        }
        bVar.Y(mediaEntity);
    }

    @Override // Ha.a
    public void onAddToQueueItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        putBackSwipedItem(position);
        if (item != null) {
            this.mViewCtrl.X(item);
            return;
        }
        Ha.b bVar = this.mSearchItemClickListener;
        if (bVar != null) {
            bVar.c0();
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33095b0 = true;
        }
    }

    @Override // Ha.a
    public void onDeleteFromLibraryItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        putBackSwipedItem(position);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            Ha.b bVar = this.mSearchItemClickListener;
            if (bVar != null) {
                bVar.c0();
                return;
            }
            return;
        }
        Ga.b bVar2 = this.mViewCtrl;
        boolean z10 = bVar2.f41691H;
        if (item == null) {
            return;
        }
        bVar2.v0(item.toCollectionItemView(null, false), z10);
    }

    @Override // Ha.a
    public void onDownloadItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        onSwipeAction(item, position);
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(J holder, final AbstractC3245w<?> boundModel, final int position, AbstractC3245w<?> previouslyBoundModel) {
        kotlin.jvm.internal.l.g(holder, "holder");
        kotlin.jvm.internal.l.g(boundModel, "boundModel");
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.search.fragments.viewpager.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchLibraryTopHintsEpoxyController.onModelBound$lambda$14(boundModel, this, position, view);
            }
        };
        View view = holder.f33215a;
        view.setOnClickListener(onClickListener);
        view.setOnLongClickListener(new com.apple.android.music.listennow.B(position, 1, boundModel, this));
        if (boundModel instanceof Fa.g) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(1);
            MediaEntity mediaEntity = ((Fa.g) boundModel).f4171x;
            String id2 = mediaEntity.getId();
            HashMap map = new HashMap();
            map.put("lyricSnippet", "libraryItem");
            map.put("artistName", "libraryItem");
            N8.c.Companion.getClass();
            if (N8.c.C0128c.c(mediaEntity)) {
                map.put("playType", "trackSelection");
            }
            if (map.isEmpty()) {
                map = null;
            }
            N8.c cVar = new N8.c();
            new ArrayList();
            cVar.f13212a = id2;
            cVar.f13213b = 0;
            cVar.f13214c = "ContentListItem";
            cVar.f13215d = null;
            cVar.f13216e = position;
            cVar.f13217f = arrayList;
            cVar.f13218g = null;
            cVar.f13220i = map;
            cVar.f13221j = null;
            cVar.f13224n = "libraryItem";
            cVar.f13225o = "libraryItem";
            cVar.f13222k = arrayList2;
            cVar.f13226p = null;
            cVar.f13227q = "libraryItem";
            cVar.f13228r = false;
            cVar.f13229s = false;
            cVar.l = null;
            cVar.f13223m = null;
            cVar.f13219h = null;
            cVar.f13230t = null;
            cVar.f13231u = true;
            N8.d dVar = this.impressionLogger;
            if (dVar != null) {
                dVar.h(cVar, mediaEntity.getRecommendationId());
            }
        }
    }

    public final void onPersistentIdUpdated(MediaEntity item) {
        List<MediaEntity> data;
        kotlin.jvm.internal.l.g(item, "item");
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

    @Override // Ha.a
    public void onPlayNextItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        putBackSwipedItem(position);
        if (item != null) {
            this.mViewCtrl.d0(item);
            return;
        }
        Ha.b bVar = this.mSearchItemClickListener;
        if (bVar != null) {
            bVar.c0();
        }
    }

    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        List<MediaEntity> data;
        kotlin.jvm.internal.l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3287a) : null;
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
                long j10 = e10.f3288b;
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
        kotlin.jvm.internal.l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3287a) : null;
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
        kotlin.jvm.internal.l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3287a) : null;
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

    public final void setImpressionLogger(N8.d dVar) {
        this.impressionLogger = dVar;
    }

    public final void setPlaybackState(C3882a state) {
        kotlin.jvm.internal.l.g(state, "state");
        C3882a c3882a = this.playbackState;
        this.playbackState = state;
        if (state.e(c3882a) && hasResults()) {
            requestModelBuild();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p398t8.c {

        /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0571a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f48966a;

            static {
                int[] iArr = new int[p398t8.d.values().length];
                try {
                    iArr[p398t8.d.IDLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p398t8.d.REQUEST_RECEIVED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p398t8.d.START.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[p398t8.d.CANCEL.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[p398t8.d.ERROR.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[p398t8.d.COMPLETE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f48966a = iArr;
            }
        }

        public a() {
        }

        @Override // p398t8.c
        public final String getIdForDownloadProgress() {
            return null;
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d newState) {
            List<MediaEntity> data;
            kotlin.jvm.internal.l.g(newState, "newState");
            if (bVar != null) {
                bVar.getId();
            }
            if (bVar != null) {
                SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = SearchLibraryTopHintsEpoxyController.this;
                Map<String, Integer> idsToIndex = searchLibraryTopHintsEpoxyController.getIdsToIndex();
                MediaEntity mediaEntity = null;
                Integer num = idsToIndex != null ? idsToIndex.get(bVar.getId()) : null;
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
                    switch (C0571a.f48966a[newState.ordinal()]) {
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
                                com.apple.android.music.download.controller.a.q(searchLibraryTopHintsEpoxyController.getTrackDownloadProgressListener(id2, persistentId2.longValue()));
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
                            p398t8.c cVar = (p398t8.c) searchLibraryTopHintsEpoxyController.trackProgressListenerMap.remove(bVar.getId());
                            if (cVar != null) {
                                com.apple.android.music.download.controller.a.u(cVar);
                            }
                            break;
                    }
                    searchLibraryTopHintsEpoxyController.requestModelBuild();
                }
            }
        }

        @Override // p398t8.c
        public final boolean shouldReceiveDownloadProgress() {
            return false;
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float f10) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$12$lambda$11$lambda$8(View view) {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f48967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SearchLibraryTopHintsEpoxyController f48968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f48969c;

        public b(SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController, String str, long j10) {
            this.f48967a = str;
            this.f48968b = searchLibraryTopHintsEpoxyController;
            this.f48969c = j10;
        }

        @Override // p398t8.c
        public final String getIdForDownloadProgress() {
            return String.valueOf(this.f48969c);
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float f10) {
            List<MediaEntity> data;
            SearchLibraryTopHintsEpoxyController searchLibraryTopHintsEpoxyController = this.f48968b;
            Map<String, Integer> idsToIndex = searchLibraryTopHintsEpoxyController.getIdsToIndex();
            MediaEntity mediaEntity = null;
            Integer num = idsToIndex != null ? idsToIndex.get(this.f48967a) : null;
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

        @Override // p398t8.c
        public final boolean shouldReceiveDownloadProgress() {
            return true;
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d dVar) {
        }
    }
}
