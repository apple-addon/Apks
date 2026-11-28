package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.J;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Search2Hint;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.ResultsHintsResponse;
import com.apple.android.music.mediaapi.models.internals.Snippet;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 p2\u00020\u00012\u00020\u0002:\u0001qB+\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010%\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030 2\u0006\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010 H\u0014¢\u0006\u0004\b%\u0010&J#\u0010(\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030 H\u0014¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u000f2\u0006\u0010/\u001a\u000202¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\u000f2\u0006\u0010/\u001a\u000205¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u000f2\u0006\u0010/\u001a\u000208¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020;H\u0014¢\u0006\u0004\b=\u0010>J!\u0010?\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b?\u0010@J!\u0010A\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bA\u0010@J!\u0010B\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bB\u0010@J!\u0010C\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bC\u0010@J!\u0010D\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bD\u0010@J\u0015\u0010E\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bE\u0010FJ\u001f\u0010K\u001a\u00020J2\u0006\u0010G\u001a\u00020\u00162\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bK\u0010LJ!\u0010N\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010M\u001a\u00020\"H\u0002¢\u0006\u0004\bN\u0010@R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010OR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010PR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010QR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010RR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010VR$\u0010X\u001a\u0004\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R0\u0010a\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\"\u0018\u00010`8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010g\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010bR\u0017\u0010h\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR0\u0010n\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020J0lj\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020J`m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010o¨\u0006r"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;", "Lcom/airbnb/epoxy/r;", "LHa/a;", "LHa/b;", "mSearchItemClickListener", "LHa/c;", "mSearchPlaylistEditListener", "LGa/b;", "mViewCtrl", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(LHa/b;LHa/c;LGa/b;Landroidx/lifecycle/C;)V", "", "isAddMusicMode", "", "setAddMusicMode", "(Z)V", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "resultsHintsResponse", "setData", "(Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;)V", "", "currentSearchingTerm", "setCurrentSearchingTerm", "(Ljava/lang/String;)V", "hasResults", "()Z", "buildModels", "()V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "model", "onModelUnbound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", LookupType.ITEM, "onPersistentIdUpdated", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "e", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "putBackSwipedItem", "(I)V", "trackId", "", "trackPid", "Lt8/c;", "getTrackDownloadProgressListener", "(Ljava/lang/String;J)Lt8/c;", "uiItemPosition", "onSwipeAction", "LHa/b;", "LHa/c;", "LGa/b;", "Landroidx/lifecycle/C;", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "mCurrentSearchingTerm", "Ljava/lang/String;", "Z", "LN8/d;", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "index", "J", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "idsVisible", "containerDownloadProgressListener", "Lt8/c;", "getContainerDownloadProgressListener", "()Lt8/c;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "trackProgressListenerMap", "Ljava/util/HashMap;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchHintsEpoxyController extends com.airbnb.epoxy.r implements Ha.a {
    public static final int $stable = 8;
    private static final String TAG = "SearchHintsEpoxyController";
    private final p398t8.c containerDownloadProgressListener;
    private Map<String, Integer> idsToIndex;
    private Map<String, Boolean> idsVisible;
    private N8.d impressionLogger;
    private long index;
    private boolean isAddMusicMode;
    private String mCurrentSearchingTerm;
    private final Ha.b mSearchItemClickListener;
    private final Ha.c mSearchPlaylistEditListener;
    private final Ga.b mViewCtrl;
    private ResultsHintsResponse resultsHintsResponse;
    private final HashMap<String, p398t8.c> trackProgressListenerMap;
    private final androidx.lifecycle.C viewLifecycleOwner;

    public SearchHintsEpoxyController(Ha.b bVar, Ha.c cVar, Ga.b mViewCtrl, androidx.lifecycle.C viewLifecycleOwner) {
        kotlin.jvm.internal.l.g(mViewCtrl, "mViewCtrl");
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mSearchItemClickListener = bVar;
        this.mSearchPlaylistEditListener = cVar;
        this.mViewCtrl = mViewCtrl;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.idsToIndex = new LinkedHashMap();
        this.idsVisible = new LinkedHashMap();
        this.containerDownloadProgressListener = new b();
        this.trackProgressListenerMap = new HashMap<>(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$11$lambda$9(final MediaEntity mediaEntity, final SearchHintsEpoxyController searchHintsEpoxyController, Search2Hint search2Hint, Fa.g gVar, Fa.c cVar, final int i10) {
        cVar.n().setOnClickListener(new p());
        cVar.d().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.search.fragments.viewpager.q
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                SearchHintsEpoxyController.buildModels$lambda$11$lambda$9$lambda$6(mediaEntity, searchHintsEpoxyController, i10, compoundButton, z10);
            }
        });
        cVar.i().setOnClickListener(new com.apple.android.music.listennow.y(i10, 1, search2Hint, searchHintsEpoxyController));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$11$lambda$9$lambda$6(MediaEntity mediaEntity, SearchHintsEpoxyController searchHintsEpoxyController, int i10, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        if (z10) {
            Ha.c cVar = searchHintsEpoxyController.mSearchPlaylistEditListener;
            if (cVar != null) {
                cVar.C0(mediaEntity, i10);
                return;
            }
            return;
        }
        Ha.c cVar2 = searchHintsEpoxyController.mSearchPlaylistEditListener;
        if (cVar2 != null) {
            cVar2.U0(mediaEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$11$lambda$9$lambda$8(Search2Hint search2Hint, SearchHintsEpoxyController searchHintsEpoxyController, int i10, View view) {
        MediaEntity content = search2Hint.getContent();
        if (content != null) {
            Ga.b bVar = searchHintsEpoxyController.mViewCtrl;
            kotlin.jvm.internal.l.d(view);
            bVar.q(content, view, i10, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p398t8.c getTrackDownloadProgressListener(String trackId, long trackPid) {
        if (this.trackProgressListenerMap.containsKey(trackId)) {
            p398t8.c cVar = this.trackProgressListenerMap.get(trackId);
            kotlin.jvm.internal.l.d(cVar);
            return cVar;
        }
        c cVar2 = new c(this, trackId, trackPid);
        this.trackProgressListenerMap.put(trackId, cVar2);
        return cVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$14(AbstractC3245w abstractC3245w, SearchHintsEpoxyController searchHintsEpoxyController, int i10, View view) {
        if (abstractC3245w instanceof Fa.e) {
            Search2Hint search2Hint = ((Fa.e) abstractC3245w).f4160k;
            Ha.b bVar = searchHintsEpoxyController.mSearchItemClickListener;
            if (bVar != null) {
                bVar.l0(search2Hint);
            }
            Ga.b bVar2 = searchHintsEpoxyController.mViewCtrl;
            kotlin.jvm.internal.l.d(view);
            bVar2.j(search2Hint, view, i10, null);
        }
        if (abstractC3245w instanceof Fa.g) {
            Fa.g gVar = (Fa.g) abstractC3245w;
            MediaEntity mediaEntity = gVar.f4171x;
            Ga.b bVar3 = searchHintsEpoxyController.mViewCtrl;
            kotlin.jvm.internal.l.d(view);
            bVar3.j(mediaEntity, view, i10, null);
            Ha.b bVar4 = searchHintsEpoxyController.mSearchItemClickListener;
            if (bVar4 != null) {
                bVar4.o(gVar.f4171x);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onModelBound$lambda$16(AbstractC3245w abstractC3245w, SearchHintsEpoxyController searchHintsEpoxyController, int i10, View view) {
        if (!(abstractC3245w instanceof Fa.g)) {
            return true;
        }
        MediaEntity mediaEntity = ((Fa.g) abstractC3245w).f4171x;
        Ga.b bVar = searchHintsEpoxyController.mViewCtrl;
        kotlin.jvm.internal.l.d(view);
        bVar.q(mediaEntity, view, i10, null);
        return true;
    }

    private final void onSwipeAction(MediaEntity item, int uiItemPosition) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            Ha.b bVar = this.mSearchItemClickListener;
            if (bVar != null) {
                bVar.c0();
            }
        } else {
            Ga.b.z0(this.mViewCtrl, item);
            if (item != null) {
                F.a.n(item, item.getContentType());
            }
        }
        putBackSwipedItem(uiItemPosition);
    }

    @Override // com.airbnb.epoxy.r
    public void buildModels() {
        List<Search2Hint> suggestions;
        Attributes attributes;
        Float downloadProgress;
        LibraryAttributes libraryAttributes;
        Attributes attributes2;
        Boolean boolIsItemInSession;
        Map<String, Integer> map;
        this.index = 0L;
        ResultsHintsResponse resultsHintsResponse = this.resultsHintsResponse;
        if (resultsHintsResponse == null || (suggestions = resultsHintsResponse.getSuggestions()) == null) {
            return;
        }
        int i10 = 0;
        for (Object obj : suggestions) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p042bi.o.z();
                throw null;
            }
            Search2Hint search2Hint = (Search2Hint) obj;
            MediaEntity content = search2Hint.getContent();
            if (content != null) {
                content.setSearchPrefix(this.mCurrentSearchingTerm);
                Fa.g gVar = new Fa.g(content);
                gVar.l = this.viewLifecycleOwner;
                String str = this.mCurrentSearchingTerm;
                if (str != null) {
                    gVar.f4167U = str;
                }
                content.getTitle();
                content.getId();
                content.isFavorite();
                gVar.f4168V = com.apple.android.music.collection.mediaapi.controller.b.c.g(content);
                String id2 = content.getId();
                if (id2 != null && (map = this.idsToIndex) != null) {
                    map.put(id2, Integer.valueOf(i10));
                }
                Ha.c cVar = this.mSearchPlaylistEditListener;
                if (cVar != null && (boolIsItemInSession = cVar.isItemInSession(content)) != null) {
                    boolean zBooleanValue = boolIsItemInSession.booleanValue();
                    gVar.t();
                    gVar.f4165Q = zBooleanValue;
                }
                gVar.f4163L = this.isAddMusicMode;
                MediaEntity content2 = search2Hint.getContent();
                if (content2 == null || !content2.isAvailable()) {
                    MediaEntity content3 = search2Hint.getContent();
                    if (content3 != null) {
                        content3.getTitle();
                    }
                    gVar.O(0);
                } else {
                    MediaEntity content4 = search2Hint.getContent();
                    if ((content4 != null ? content4.getLibraryAttributes() : null) != null) {
                        com.apple.android.music.download.controller.a aVar = com.apple.android.music.download.controller.a.f43025a;
                        MediaEntity content5 = search2Hint.getContent();
                        aVar.getClass();
                        int i12 = com.apple.android.music.download.controller.a.i(content5);
                        MediaEntity content6 = search2Hint.getContent();
                        if (content6 != null) {
                            content6.getTitle();
                        }
                        gVar.O(i12);
                    } else {
                        gVar.O(100);
                    }
                }
                MediaEntity content7 = search2Hint.getContent();
                if (content7 == null || (libraryAttributes = content7.getLibraryAttributes()) == null || !libraryAttributes.getIsDownloaded()) {
                    MediaEntity content8 = search2Hint.getContent();
                    if (content8 != null && (attributes = content8.getAttributes()) != null && (downloadProgress = attributes.getDownloadProgress()) != null) {
                        float fFloatValue = downloadProgress.floatValue();
                        gVar.t();
                        gVar.f4166T = fFloatValue;
                    }
                } else {
                    MediaEntity content9 = search2Hint.getContent();
                    if (content9 != null && (attributes2 = content9.getAttributes()) != null) {
                        attributes2.setDownloadProgress(Float.valueOf(0.0f));
                    }
                }
                r rVar = new r(content, this, search2Hint);
                gVar.t();
                gVar.f4173Y = rVar;
                gVar.p(content.getId() + i10);
                addInternal(gVar);
                gVar.e(this);
            } else {
                search2Hint.getDisplayTerm();
                search2Hint.getSource();
                String displayTerm = search2Hint.getDisplayTerm();
                if (displayTerm != null && !Gj.A.Q(displayTerm)) {
                    Fa.e eVar = new Fa.e(search2Hint);
                    String str2 = this.mCurrentSearchingTerm;
                    if (str2 != null) {
                        eVar.l = str2;
                    }
                    long j10 = this.index;
                    this.index = 1 + j10;
                    eVar.M(j10);
                    addInternal(eVar);
                    eVar.e(this);
                }
            }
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
        ResultsHintsResponse resultsHintsResponse = this.resultsHintsResponse;
        List<Search2Hint> suggestions = resultsHintsResponse != null ? resultsHintsResponse.getSuggestions() : null;
        return !(suggestions == null || suggestions.isEmpty());
    }

    @Override // Ha.a
    public void onAddToLibraryItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        onSwipeAction(item, position);
    }

    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        MediaEntity content;
        List<Search2Hint> suggestions;
        kotlin.jvm.internal.l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        Search2Hint search2Hint = null;
        Integer num = map != null ? map.get(e10.f3287a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            ResultsHintsResponse resultsHintsResponse = this.resultsHintsResponse;
            if (resultsHintsResponse != null && (suggestions = resultsHintsResponse.getSuggestions()) != null) {
                search2Hint = suggestions.get(iIntValue);
            }
        }
        if (search2Hint == null || (content = search2Hint.getContent()) == null) {
            return;
        }
        LibraryAttributes libraryAttributes = content.getLibraryAttributes();
        if (libraryAttributes != null) {
            libraryAttributes.setInMyLibrary(true);
        }
        LibraryAttributes libraryAttributes2 = content.getLibraryAttributes();
        if (libraryAttributes2 != null) {
            libraryAttributes2.setActionButtonState(0);
        }
        Ha.b bVar = this.mSearchItemClickListener;
        if (bVar != null) {
            bVar.Y(content);
        }
        requestModelBuild();
    }

    @Override // Ha.a
    public void onAddToQueueItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        Map<String, Integer> map = this.idsToIndex;
        if (map != null) {
            map.get(item != null ? item.getId() : null);
        }
        if (item != null) {
            this.mViewCtrl.X(item);
        } else {
            Ha.b bVar = this.mSearchItemClickListener;
            if (bVar != null) {
                bVar.c0();
            }
        }
        putBackSwipedItem(position);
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
        if (item != null) {
            item.getPersistentId();
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            Ha.b bVar = this.mSearchItemClickListener;
            if (bVar != null) {
                bVar.c0();
            }
        } else {
            Ga.b bVar2 = this.mViewCtrl;
            boolean z10 = bVar2.f41691H;
            if (item != null) {
                bVar2.v0(item.toCollectionItemView(null, false), z10);
            }
        }
        putBackSwipedItem(position);
    }

    @Override // Ha.a
    public void onDownloadItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        if (item != null) {
            item.getPersistentId();
        }
        onSwipeAction(item, position);
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(J holder, final AbstractC3245w<?> boundModel, final int position, AbstractC3245w<?> previouslyBoundModel) {
        Search2Hint search2Hint;
        String text;
        List<Snippet> snippets;
        String id2;
        Map<String, Boolean> map;
        kotlin.jvm.internal.l.g(holder, "holder");
        kotlin.jvm.internal.l.g(boundModel, "boundModel");
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.search.fragments.viewpager.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchHintsEpoxyController.onModelBound$lambda$14(boundModel, this, position, view);
            }
        };
        View view = holder.f33215a;
        view.setOnClickListener(onClickListener);
        view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.search.fragments.viewpager.o
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return SearchHintsEpoxyController.onModelBound$lambda$16(boundModel, this, position, view2);
            }
        });
        if (boundModel instanceof Fa.g) {
            MediaEntity mediaEntity = ((Fa.g) boundModel).f4171x;
            if (mediaEntity != null) {
                mediaEntity.getTitle();
            }
            if (mediaEntity != null) {
                mediaEntity.getId();
            }
            if (mediaEntity != null) {
                mediaEntity.getPersistentId();
            }
            if (mediaEntity != null && (id2 = mediaEntity.getId()) != null && (map = this.idsVisible) != null) {
                map.put(id2, Boolean.TRUE);
            }
            if (mediaEntity != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList(1);
                String id3 = mediaEntity.getId();
                N8.c.C0128c c0128c = N8.c.Companion;
                int contentType = mediaEntity.getContentType();
                c0128c.getClass();
                String strA = N8.c.C0128c.a(contentType);
                String title = mediaEntity.getTitle();
                HashMap map2 = new HashMap();
                if (N8.c.C0128c.c(mediaEntity)) {
                    map2.put("playType", "trackSelection");
                }
                Meta meta = mediaEntity.getMeta();
                Snippet snippet = (meta == null || (snippets = meta.getSnippets()) == null) ? null : (Snippet) p042bi.v.e0(0, snippets);
                if (snippet == null || (text = snippet.getText()) == null) {
                    text = "";
                }
                map2.put("lyricSnippet", text);
                String title2 = mediaEntity.getTitle();
                if (title2 == null) {
                    title2 = "";
                }
                map2.put("name", title2);
                String strB = N8.c.C0128c.b(mediaEntity);
                if (strB == null) {
                    strB = "";
                }
                map2.put("artistName", strB);
                N8.c cVar = new N8.c();
                new ArrayList();
                cVar.f13212a = id3;
                cVar.f13213b = 0;
                cVar.f13214c = "ContentListItem";
                cVar.f13215d = null;
                cVar.f13216e = position;
                cVar.f13217f = arrayList;
                cVar.f13218g = null;
                cVar.f13220i = map2;
                cVar.f13221j = null;
                cVar.f13224n = title;
                cVar.f13225o = strA;
                cVar.f13222k = arrayList2;
                cVar.f13226p = null;
                cVar.f13227q = null;
                cVar.f13228r = false;
                cVar.f13229s = false;
                cVar.l = null;
                cVar.f13223m = null;
                cVar.f13219h = null;
                cVar.f13230t = null;
                N8.d dVar = this.impressionLogger;
                if (dVar != null) {
                    dVar.h(cVar, mediaEntity.getRecommendationId());
                }
            }
        }
        if (!(boundModel instanceof Fa.e) || (search2Hint = ((Fa.e) boundModel).f4160k) == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList(1);
        String source = search2Hint.getSource();
        String displayTerm = search2Hint.getDisplayTerm();
        HashMap map3 = new HashMap();
        map3.put("lyricSnippet", "");
        map3.put("artistName", "");
        map3.put("name", search2Hint.getDisplayTerm());
        N8.c cVar2 = new N8.c();
        new ArrayList();
        cVar2.f13212a = Search2Hint.SEARCH_HINT_LIST_ITEM_ID;
        cVar2.f13213b = 0;
        cVar2.f13214c = "HintListItem";
        cVar2.f13215d = null;
        cVar2.f13216e = position;
        cVar2.f13217f = arrayList3;
        cVar2.f13218g = null;
        cVar2.f13220i = map3;
        cVar2.f13221j = null;
        cVar2.f13224n = displayTerm;
        cVar2.f13225o = null;
        cVar2.f13222k = arrayList4;
        cVar2.f13226p = null;
        cVar2.f13227q = null;
        cVar2.f13228r = false;
        cVar2.f13229s = false;
        cVar2.l = null;
        cVar2.f13223m = source;
        cVar2.f13219h = null;
        cVar2.f13230t = null;
        N8.d dVar2 = this.impressionLogger;
        if (dVar2 != null) {
            dVar2.h(cVar2, "0");
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onModelUnbound(J holder, AbstractC3245w<?> model) {
        String id2;
        Map<String, Boolean> map;
        kotlin.jvm.internal.l.g(holder, "holder");
        kotlin.jvm.internal.l.g(model, "model");
        if (model instanceof Fa.g) {
            MediaEntity mediaEntity = ((Fa.g) model).f4171x;
            if (mediaEntity != null) {
                mediaEntity.getTitle();
            }
            if (mediaEntity != null) {
                mediaEntity.getId();
            }
            if (mediaEntity != null) {
                mediaEntity.getPersistentId();
            }
            if (mediaEntity != null && (id2 = mediaEntity.getId()) != null && (map = this.idsVisible) != null) {
                map.remove(id2);
            }
        }
        super.onModelUnbound(holder, model);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    public final void onPersistentIdUpdated(MediaEntity item) {
        Search2Hint search2Hint;
        List<Search2Hint> suggestions;
        kotlin.jvm.internal.l.g(item, "item");
        item.getId();
        item.getPersistentId();
        Map<String, Integer> map = this.idsToIndex;
        Integer num = map != null ? map.get(item.getId()) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            ResultsHintsResponse resultsHintsResponse = this.resultsHintsResponse;
            if (resultsHintsResponse == null || (suggestions = resultsHintsResponse.getSuggestions()) == null) {
                search2Hint = null;
            } else {
                search2Hint = suggestions.get(iIntValue);
            }
        } else {
            search2Hint = null;
        }
        MediaEntity content = search2Hint != null ? search2Hint.getContent() : null;
        if (content != null) {
            LibraryAttributes libraryAttributes = content.getLibraryAttributes();
            if (libraryAttributes == null) {
                Long persistentId = item.getPersistentId();
                libraryAttributes = new ItemLibraryAttributes(persistentId != null ? persistentId.longValue() : 0L);
            }
            Long persistentId2 = content.getPersistentId();
            if (persistentId2 != null) {
                libraryAttributes.setPersistentId(persistentId2.longValue());
            }
            libraryAttributes.setInMyLibrary(true);
            libraryAttributes.setActionButtonState(1);
            content.setLibraryAttributes(libraryAttributes);
            requestModelBuild();
        }
    }

    @Override // Ha.a
    public void onPlayNextItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            this.mViewCtrl.d0(item);
        } else {
            Ha.b bVar = this.mSearchItemClickListener;
            if (bVar != null) {
                bVar.c0();
            }
        }
        putBackSwipedItem(position);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        Search2Hint search2Hint;
        List<Search2Hint> suggestions;
        kotlin.jvm.internal.l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        Integer num = map != null ? map.get(e10.f3287a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            ResultsHintsResponse resultsHintsResponse = this.resultsHintsResponse;
            if (resultsHintsResponse == null || (suggestions = resultsHintsResponse.getSuggestions()) == null) {
                search2Hint = null;
            } else {
                search2Hint = suggestions.get(iIntValue);
            }
        } else {
            search2Hint = null;
        }
        MediaEntity content = search2Hint != null ? search2Hint.getContent() : null;
        if (content != null) {
            LibraryAttributes libraryAttributes = content.getLibraryAttributes();
            if (libraryAttributes != null) {
                libraryAttributes.setInMyLibrary(true);
            }
            LibraryAttributes libraryAttributes2 = content.getLibraryAttributes();
            if (libraryAttributes2 != null) {
                libraryAttributes2.setDownloaded(true);
            }
            Long persistentId = content.getPersistentId();
            if (persistentId != null && persistentId.longValue() == 0) {
                long j10 = e10.f3288b;
                if (j10 != 0) {
                    content.setPersistentId(j10);
                }
            }
            LibraryAttributes libraryAttributes3 = content.getLibraryAttributes();
            if (libraryAttributes3 != null) {
                libraryAttributes3.setActionButtonState(0);
            }
            requestModelBuild();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        Search2Hint search2Hint;
        List<Search2Hint> suggestions;
        kotlin.jvm.internal.l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        Integer num = map != null ? map.get(e10.f3287a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            ResultsHintsResponse resultsHintsResponse = this.resultsHintsResponse;
            if (resultsHintsResponse == null || (suggestions = resultsHintsResponse.getSuggestions()) == null) {
                search2Hint = null;
            } else {
                search2Hint = suggestions.get(iIntValue);
            }
        } else {
            search2Hint = null;
        }
        MediaEntity content = search2Hint != null ? search2Hint.getContent() : null;
        if (content != null) {
            LibraryAttributes libraryAttributes = content.getLibraryAttributes();
            if (libraryAttributes != null) {
                libraryAttributes.setInMyLibrary(false);
            }
            LibraryAttributes libraryAttributes2 = content.getLibraryAttributes();
            if (libraryAttributes2 != null) {
                libraryAttributes2.setDownloaded(false);
            }
            content.setPersistentId(0L);
            LibraryAttributes libraryAttributes3 = content.getLibraryAttributes();
            if (libraryAttributes3 != null) {
                libraryAttributes3.setActionButtonState(0);
            }
            requestModelBuild();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        Search2Hint search2Hint;
        List<Search2Hint> suggestions;
        kotlin.jvm.internal.l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        Integer num = map != null ? map.get(e10.f3287a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            ResultsHintsResponse resultsHintsResponse = this.resultsHintsResponse;
            if (resultsHintsResponse == null || (suggestions = resultsHintsResponse.getSuggestions()) == null) {
                search2Hint = null;
            } else {
                search2Hint = suggestions.get(iIntValue);
            }
        } else {
            search2Hint = null;
        }
        MediaEntity content = search2Hint != null ? search2Hint.getContent() : null;
        if (content != null) {
            LibraryAttributes libraryAttributes = content.getLibraryAttributes();
            if (libraryAttributes != null) {
                libraryAttributes.setDownloaded(false);
            }
            LibraryAttributes libraryAttributes2 = content.getLibraryAttributes();
            if (libraryAttributes2 != null) {
                libraryAttributes2.setActionButtonState(1);
            }
            requestModelBuild();
        }
    }

    public final void putBackSwipedItem(int position) {
        int i10 = getAdapter().l;
        if (isBuildingModels()) {
            return;
        }
        notifyModelChanged(position);
    }

    public final void setAddMusicMode(boolean isAddMusicMode) {
        this.isAddMusicMode = isAddMusicMode;
    }

    public final void setCurrentSearchingTerm(String currentSearchingTerm) {
        this.mCurrentSearchingTerm = currentSearchingTerm;
    }

    public final void setData(ResultsHintsResponse resultsHintsResponse) {
        kotlin.jvm.internal.l.g(resultsHintsResponse, "resultsHintsResponse");
        this.resultsHintsResponse = resultsHintsResponse;
        requestModelBuild();
    }

    public final void setIdsToIndex(Map<String, Integer> map) {
        this.idsToIndex = map;
    }

    public final void setImpressionLogger(N8.d dVar) {
        this.impressionLogger = dVar;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p398t8.c {

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f48961a;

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
                f48961a = iArr;
            }
        }

        public b() {
        }

        @Override // p398t8.c
        public final String getIdForDownloadProgress() {
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0040  */
        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d newState) {
            Search2Hint search2Hint;
            List<Search2Hint> suggestions;
            kotlin.jvm.internal.l.g(newState, "newState");
            String unused = SearchHintsEpoxyController.TAG;
            if (bVar != null) {
                bVar.getId();
            }
            newState.toString();
            if (bVar != null) {
                SearchHintsEpoxyController searchHintsEpoxyController = SearchHintsEpoxyController.this;
                Map<String, Integer> idsToIndex = searchHintsEpoxyController.getIdsToIndex();
                Integer num = idsToIndex != null ? idsToIndex.get(bVar.getId()) : null;
                if (num != null) {
                    int iIntValue = num.intValue();
                    ResultsHintsResponse resultsHintsResponse = searchHintsEpoxyController.resultsHintsResponse;
                    if (resultsHintsResponse == null || (suggestions = resultsHintsResponse.getSuggestions()) == null) {
                        search2Hint = null;
                    } else {
                        search2Hint = suggestions.get(iIntValue);
                    }
                } else {
                    search2Hint = null;
                }
                MediaEntity content = search2Hint != null ? search2Hint.getContent() : null;
                String unused2 = SearchHintsEpoxyController.TAG;
                if (content != null) {
                    content.getId();
                }
                if (content != null) {
                    content.getPersistentId();
                }
                newState.toString();
                if (content != null) {
                    LibraryAttributes libraryAttributes = content.getLibraryAttributes();
                    if (libraryAttributes == null) {
                        Long persistentId = content.getPersistentId();
                        libraryAttributes = new ItemLibraryAttributes(persistentId != null ? persistentId.longValue() : 0L);
                    }
                    content.setLibraryAttributes(libraryAttributes);
                    switch (a.f48961a[newState.ordinal()]) {
                        case 1:
                        case 2:
                            LibraryAttributes libraryAttributes2 = content.getLibraryAttributes();
                            if (libraryAttributes2 != null) {
                                libraryAttributes2.setActionButtonState(8);
                            }
                            break;
                        case 3:
                            LibraryAttributes libraryAttributes3 = content.getLibraryAttributes();
                            if (libraryAttributes3 != null) {
                                libraryAttributes3.setActionButtonState(8);
                            }
                            String id2 = content.getId();
                            Long persistentId2 = content.getPersistentId();
                            if (id2 != null && persistentId2 != null) {
                                com.apple.android.music.download.controller.a.q(searchHintsEpoxyController.getTrackDownloadProgressListener(id2, persistentId2.longValue()));
                            }
                            break;
                        case 4:
                        case 5:
                            LibraryAttributes libraryAttributes4 = content.getLibraryAttributes();
                            if (libraryAttributes4 != null) {
                                libraryAttributes4.setDownloaded(false);
                            }
                            LibraryAttributes libraryAttributes5 = content.getLibraryAttributes();
                            if (libraryAttributes5 != null) {
                                libraryAttributes5.setActionButtonState(1);
                            }
                            break;
                        case 6:
                            LibraryAttributes libraryAttributes6 = content.getLibraryAttributes();
                            if (libraryAttributes6 != null) {
                                libraryAttributes6.setDownloaded(true);
                            }
                            LibraryAttributes libraryAttributes7 = content.getLibraryAttributes();
                            if (libraryAttributes7 != null) {
                                libraryAttributes7.setActionButtonState(3);
                            }
                            Attributes attributes = content.getAttributes();
                            if (attributes != null) {
                                attributes.setDownloadProgress(Float.valueOf(0.0f));
                            }
                            p398t8.c cVar = (p398t8.c) searchHintsEpoxyController.trackProgressListenerMap.remove(bVar.getId());
                            if (cVar != null) {
                                com.apple.android.music.download.controller.a.u(cVar);
                            }
                            break;
                        default:
                            String unused3 = SearchHintsEpoxyController.TAG;
                            break;
                    }
                    searchHintsEpoxyController.requestModelBuild();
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
    public static final void buildModels$lambda$11$lambda$9$lambda$5(View view) {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f48962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SearchHintsEpoxyController f48963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f48964c;

        public c(SearchHintsEpoxyController searchHintsEpoxyController, String str, long j10) {
            this.f48962a = str;
            this.f48963b = searchHintsEpoxyController;
            this.f48964c = j10;
        }

        @Override // p398t8.c
        public final String getIdForDownloadProgress() {
            return String.valueOf(this.f48964c);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x002f  */
        @Override // p398t8.c
        public final void onDownloadProgressChanged(float f10) {
            Search2Hint search2Hint;
            List<Search2Hint> suggestions;
            String unused = SearchHintsEpoxyController.TAG;
            SearchHintsEpoxyController searchHintsEpoxyController = this.f48963b;
            Map<String, Integer> idsToIndex = searchHintsEpoxyController.getIdsToIndex();
            Integer num = idsToIndex != null ? idsToIndex.get(this.f48962a) : null;
            if (num != null) {
                int iIntValue = num.intValue();
                ResultsHintsResponse resultsHintsResponse = searchHintsEpoxyController.resultsHintsResponse;
                if (resultsHintsResponse == null || (suggestions = resultsHintsResponse.getSuggestions()) == null) {
                    search2Hint = null;
                } else {
                    search2Hint = suggestions.get(iIntValue);
                }
            } else {
                search2Hint = null;
            }
            MediaEntity content = search2Hint != null ? search2Hint.getContent() : null;
            if (content != null) {
                LibraryAttributes libraryAttributes = content.getLibraryAttributes();
                if (libraryAttributes == null || !libraryAttributes.getIsDownloaded()) {
                    LibraryAttributes libraryAttributes2 = content.getLibraryAttributes();
                    if (libraryAttributes2 != null) {
                        libraryAttributes2.setActionButtonState(2);
                    }
                    Attributes attributes = content.getAttributes();
                    if (attributes != null) {
                        attributes.setDownloadProgress(Float.valueOf(f10));
                    }
                } else {
                    Attributes attributes2 = content.getAttributes();
                    if (attributes2 != null) {
                        attributes2.setDownloadProgress(Float.valueOf(0.0f));
                    }
                }
                searchHintsEpoxyController.requestModelBuild();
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
