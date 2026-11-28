package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10076o;
import bi.C10083v;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10392J;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.listennow.ViewOnClickListenerC13204y;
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
import kotlin.jvm.internal.C19981l;
import p119Fa.C1375c;
import p119Fa.C1377e;
import p119Fa.C1379g;
import p140Ga.C1627b;
import p149Gj.C1708A;
import p160Ha.InterfaceC1910a;
import p160Ha.InterfaceC1911b;
import p160Ha.InterfaceC1912c;
import p282N8.C3931c;
import p282N8.C3932d;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 p2\u00020\u00012\u00020\u0002:\u0001qB+\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010%\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\n\u0010!\u001a\u0006\u0012\u0002\b\u00030 2\u0006\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0002\b\u0003\u0018\u00010 H\u0014¢\u0006\u0004\b%\u0010&J#\u0010(\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030 H\u0014¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u000f2\u0006\u0010/\u001a\u000202¢\u0006\u0004\b3\u00104J\u0015\u00106\u001a\u00020\u000f2\u0006\u0010/\u001a\u000205¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u000f2\u0006\u0010/\u001a\u000208¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020;H\u0014¢\u0006\u0004\b=\u0010>J!\u0010?\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b?\u0010@J!\u0010A\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bA\u0010@J!\u0010B\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bB\u0010@J!\u0010C\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bC\u0010@J!\u0010D\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bD\u0010@J\u0015\u0010E\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bE\u0010FJ\u001f\u0010K\u001a\u00020J2\u0006\u0010G\u001a\u00020\u00162\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bK\u0010LJ!\u0010N\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010M\u001a\u00020\"H\u0002¢\u0006\u0004\bN\u0010@R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010OR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010PR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010QR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010RR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010VR$\u0010X\u001a\u0004\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R0\u0010a\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\"\u0018\u00010`8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010g\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010bR\u0017\u0010h\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR0\u0010n\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020J0lj\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020J`m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010o¨\u0006r"}, m26487d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;", "Lcom/airbnb/epoxy/r;", "LHa/a;", "LHa/b;", "mSearchItemClickListener", "LHa/c;", "mSearchPlaylistEditListener", "LGa/b;", "mViewCtrl", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(LHa/b;LHa/c;LGa/b;Landroidx/lifecycle/C;)V", "", "isAddMusicMode", "", "setAddMusicMode", "(Z)V", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "resultsHintsResponse", "setData", "(Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;)V", "", "currentSearchingTerm", "setCurrentSearchingTerm", "(Ljava/lang/String;)V", "hasResults", "()Z", "buildModels", "()V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "model", "onModelUnbound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", LookupType.ITEM, "onPersistentIdUpdated", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "e", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "putBackSwipedItem", "(I)V", "trackId", "", "trackPid", "Lt8/c;", "getTrackDownloadProgressListener", "(Ljava/lang/String;J)Lt8/c;", "uiItemPosition", "onSwipeAction", "LHa/b;", "LHa/c;", "LGa/b;", "Landroidx/lifecycle/C;", "Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;", "mCurrentSearchingTerm", "Ljava/lang/String;", "Z", "LN8/d;", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "index", "J", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "idsVisible", "containerDownloadProgressListener", "Lt8/c;", "getContainerDownloadProgressListener", "()Lt8/c;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "trackProgressListenerMap", "Ljava/util/HashMap;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SearchHintsEpoxyController extends AbstractC10449r implements InterfaceC1910a {
    public static final int $stable = 8;
    private static final String TAG = "SearchHintsEpoxyController";
    private final InterfaceC23302c containerDownloadProgressListener;
    private Map<String, Integer> idsToIndex;
    private Map<String, Boolean> idsVisible;
    private C3932d impressionLogger;
    private long index;
    private boolean isAddMusicMode;
    private String mCurrentSearchingTerm;
    private final InterfaceC1911b mSearchItemClickListener;
    private final InterfaceC1912c mSearchPlaylistEditListener;
    private final C1627b mViewCtrl;
    private ResultsHintsResponse resultsHintsResponse;
    private final HashMap<String, InterfaceC23302c> trackProgressListenerMap;
    private final InterfaceC9131C viewLifecycleOwner;

    public SearchHintsEpoxyController(InterfaceC1911b interfaceC1911b, InterfaceC1912c interfaceC1912c, C1627b mViewCtrl, InterfaceC9131C viewLifecycleOwner) {
        C19981l.m26525g(mViewCtrl, "mViewCtrl");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mSearchItemClickListener = interfaceC1911b;
        this.mSearchPlaylistEditListener = interfaceC1912c;
        this.mViewCtrl = mViewCtrl;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.idsToIndex = new LinkedHashMap();
        this.idsVisible = new LinkedHashMap();
        this.containerDownloadProgressListener = new C14710b();
        this.trackProgressListenerMap = new HashMap<>(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$11$lambda$9(final MediaEntity mediaEntity, final SearchHintsEpoxyController searchHintsEpoxyController, Search2Hint search2Hint, C1379g c1379g, C1375c c1375c, final int i10) {
        c1375c.m2361n().setOnClickListener(new ViewOnClickListenerC14733p());
        c1375c.m2351d().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.search.fragments.viewpager.q
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                SearchHintsEpoxyController.buildModels$lambda$11$lambda$9$lambda$6(mediaEntity, searchHintsEpoxyController, i10, compoundButton, z10);
            }
        });
        c1375c.m2356i().setOnClickListener(new ViewOnClickListenerC13204y(i10, 1, search2Hint, searchHintsEpoxyController));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$11$lambda$9$lambda$6(MediaEntity mediaEntity, SearchHintsEpoxyController searchHintsEpoxyController, int i10, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        if (z10) {
            InterfaceC1912c interfaceC1912c = searchHintsEpoxyController.mSearchPlaylistEditListener;
            if (interfaceC1912c != null) {
                interfaceC1912c.mo3212C0(mediaEntity, i10);
                return;
            }
            return;
        }
        InterfaceC1912c interfaceC1912c2 = searchHintsEpoxyController.mSearchPlaylistEditListener;
        if (interfaceC1912c2 != null) {
            interfaceC1912c2.mo3213U0(mediaEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$11$lambda$9$lambda$8(Search2Hint search2Hint, SearchHintsEpoxyController searchHintsEpoxyController, int i10, View view) {
        MediaEntity content = search2Hint.getContent();
        if (content != null) {
            C1627b c1627b = searchHintsEpoxyController.mViewCtrl;
            C19981l.m26522d(view);
            c1627b.mo2721q(content, view, i10, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC23302c getTrackDownloadProgressListener(String trackId, long trackPid) {
        if (this.trackProgressListenerMap.containsKey(trackId)) {
            InterfaceC23302c interfaceC23302c = this.trackProgressListenerMap.get(trackId);
            C19981l.m26522d(interfaceC23302c);
            return interfaceC23302c;
        }
        C14711c c14711c = new C14711c(this, trackId, trackPid);
        this.trackProgressListenerMap.put(trackId, c14711c);
        return c14711c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$14(AbstractC10469w abstractC10469w, SearchHintsEpoxyController searchHintsEpoxyController, int i10, View view) {
        if (abstractC10469w instanceof C1377e) {
            Search2Hint search2Hint = ((C1377e) abstractC10469w).f4176k;
            InterfaceC1911b interfaceC1911b = searchHintsEpoxyController.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3210l0(search2Hint);
            }
            C1627b c1627b = searchHintsEpoxyController.mViewCtrl;
            C19981l.m26522d(view);
            c1627b.mo2719j(search2Hint, view, i10, null);
        }
        if (abstractC10469w instanceof C1379g) {
            C1379g c1379g = (C1379g) abstractC10469w;
            MediaEntity mediaEntity = c1379g.f4188x;
            C1627b c1627b2 = searchHintsEpoxyController.mViewCtrl;
            C19981l.m26522d(view);
            c1627b2.mo2719j(mediaEntity, view, i10, null);
            InterfaceC1911b interfaceC1911b2 = searchHintsEpoxyController.mSearchItemClickListener;
            if (interfaceC1911b2 != null) {
                interfaceC1911b2.mo3211o(c1379g.f4188x);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onModelBound$lambda$16(AbstractC10469w abstractC10469w, SearchHintsEpoxyController searchHintsEpoxyController, int i10, View view) {
        if (!(abstractC10469w instanceof C1379g)) {
            return true;
        }
        MediaEntity mediaEntity = ((C1379g) abstractC10469w).f4188x;
        C1627b c1627b = searchHintsEpoxyController.mViewCtrl;
        C19981l.m26522d(view);
        c1627b.mo2721q(mediaEntity, view, i10, null);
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
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3208c0();
            }
        } else {
            C1627b.m2723z0(this.mViewCtrl, item);
            if (item != null) {
                C14681F.a.m18895n(item, item.getContentType());
            }
        }
        putBackSwipedItem(uiItemPosition);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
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
                C10076o.m14396z();
                throw null;
            }
            Search2Hint search2Hint = (Search2Hint) obj;
            MediaEntity content = search2Hint.getContent();
            if (content != null) {
                content.setSearchPrefix(this.mCurrentSearchingTerm);
                C1379g c1379g = new C1379g(content);
                c1379g.f37199l = this.viewLifecycleOwner;
                String str = this.mCurrentSearchingTerm;
                if (str != null) {
                    c1379g.f4184U = str;
                }
                content.getTitle();
                content.getId();
                content.isFavorite();
                c1379g.f4185V = C10746b.c.m15436g(content);
                String id2 = content.getId();
                if (id2 != null && (map = this.idsToIndex) != null) {
                    map.put(id2, Integer.valueOf(i10));
                }
                InterfaceC1912c interfaceC1912c = this.mSearchPlaylistEditListener;
                if (interfaceC1912c != null && (boolIsItemInSession = interfaceC1912c.isItemInSession(content)) != null) {
                    boolean zBooleanValue = boolIsItemInSession.booleanValue();
                    c1379g.m14991t();
                    c1379g.f4182Q = zBooleanValue;
                }
                c1379g.f4180L = this.isAddMusicMode;
                MediaEntity content2 = search2Hint.getContent();
                if (content2 == null || !content2.isAvailable()) {
                    MediaEntity content3 = search2Hint.getContent();
                    if (content3 != null) {
                        content3.getTitle();
                    }
                    c1379g.m2373O(0);
                } else {
                    MediaEntity content4 = search2Hint.getContent();
                    if ((content4 != null ? content4.getLibraryAttributes() : null) != null) {
                        C12357a c12357a = C12357a.f44236a;
                        MediaEntity content5 = search2Hint.getContent();
                        c12357a.getClass();
                        int iM16313i = C12357a.m16313i(content5);
                        MediaEntity content6 = search2Hint.getContent();
                        if (content6 != null) {
                            content6.getTitle();
                        }
                        c1379g.m2373O(iM16313i);
                    } else {
                        c1379g.m2373O(100);
                    }
                }
                MediaEntity content7 = search2Hint.getContent();
                if (content7 == null || (libraryAttributes = content7.getLibraryAttributes()) == null || !libraryAttributes.getIsDownloaded()) {
                    MediaEntity content8 = search2Hint.getContent();
                    if (content8 != null && (attributes = content8.getAttributes()) != null && (downloadProgress = attributes.getDownloadProgress()) != null) {
                        float fFloatValue = downloadProgress.floatValue();
                        c1379g.m14991t();
                        c1379g.f4183T = fFloatValue;
                    }
                } else {
                    MediaEntity content9 = search2Hint.getContent();
                    if (content9 != null && (attributes2 = content9.getAttributes()) != null) {
                        attributes2.setDownloadProgress(Float.valueOf(0.0f));
                    }
                }
                C14735r c14735r = new C14735r(content, this, search2Hint);
                c1379g.m14991t();
                c1379g.f4190Y = c14735r;
                c1379g.m14988p(content.getId() + i10);
                addInternal(c1379g);
                c1379g.m14987e(this);
            } else {
                search2Hint.getDisplayTerm();
                search2Hint.getSource();
                String displayTerm = search2Hint.getDisplayTerm();
                if (displayTerm != null && !C1708A.m2860Q(displayTerm)) {
                    C1377e c1377e = new C1377e(search2Hint);
                    String str2 = this.mCurrentSearchingTerm;
                    if (str2 != null) {
                        c1377e.f4177l = str2;
                    }
                    long j10 = this.index;
                    this.index = 1 + j10;
                    c1377e.m2367M(j10);
                    addInternal(c1377e);
                    c1377e.m14987e(this);
                }
            }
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
        ResultsHintsResponse resultsHintsResponse = this.resultsHintsResponse;
        List<Search2Hint> suggestions = resultsHintsResponse != null ? resultsHintsResponse.getSuggestions() : null;
        return !(suggestions == null || suggestions.isEmpty());
    }

    @Override // p160Ha.InterfaceC1910a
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
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        Search2Hint search2Hint = null;
        Integer num = map != null ? map.get(e10.f3293a) : null;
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
        InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
        if (interfaceC1911b != null) {
            interfaceC1911b.mo3207Y(content);
        }
        requestModelBuild();
    }

    @Override // p160Ha.InterfaceC1910a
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
            this.mViewCtrl.m16074X(item);
        } else {
            InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3208c0();
            }
        }
        putBackSwipedItem(position);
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
        if (item != null) {
            item.getPersistentId();
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3208c0();
            }
        } else {
            C1627b c1627b = this.mViewCtrl;
            boolean z10 = c1627b.f42884H;
            if (item != null) {
                c1627b.m16092v0(item.toCollectionItemView(null, false), z10);
            }
        }
        putBackSwipedItem(position);
    }

    @Override // p160Ha.InterfaceC1910a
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

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onModelBound(C10392J holder, final AbstractC10469w<?> boundModel, final int position, AbstractC10469w<?> previouslyBoundModel) {
        Search2Hint search2Hint;
        String text;
        List<Snippet> snippets;
        String id2;
        Map<String, Boolean> map;
        C19981l.m26525g(holder, "holder");
        C19981l.m26525g(boundModel, "boundModel");
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.search.fragments.viewpager.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchHintsEpoxyController.onModelBound$lambda$14(boundModel, this, position, view);
            }
        };
        View view = holder.f33718a;
        view.setOnClickListener(onClickListener);
        view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.search.fragments.viewpager.o
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return SearchHintsEpoxyController.onModelBound$lambda$16(boundModel, this, position, view2);
            }
        });
        if (boundModel instanceof C1379g) {
            MediaEntity mediaEntity = ((C1379g) boundModel).f4188x;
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
                C3931c.c cVar = C3931c.Companion;
                int contentType = mediaEntity.getContentType();
                cVar.getClass();
                String strM6024a = C3931c.c.m6024a(contentType);
                String title = mediaEntity.getTitle();
                HashMap map2 = new HashMap();
                if (C3931c.c.m6026c(mediaEntity)) {
                    map2.put("playType", "trackSelection");
                }
                Meta meta = mediaEntity.getMeta();
                Snippet snippet = (meta == null || (snippets = meta.getSnippets()) == null) ? null : (Snippet) C10083v.m14449e0(0, snippets);
                if (snippet == null || (text = snippet.getText()) == null) {
                    text = "";
                }
                map2.put("lyricSnippet", text);
                String title2 = mediaEntity.getTitle();
                if (title2 == null) {
                    title2 = "";
                }
                map2.put("name", title2);
                String strM6025b = C3931c.c.m6025b(mediaEntity);
                if (strM6025b == null) {
                    strM6025b = "";
                }
                map2.put("artistName", strM6025b);
                C3931c c3931c = new C3931c();
                new ArrayList();
                c3931c.f13379a = id3;
                c3931c.f13380b = 0;
                c3931c.f13381c = "ContentListItem";
                c3931c.f13382d = null;
                c3931c.f13383e = position;
                c3931c.f13384f = arrayList;
                c3931c.f13385g = null;
                c3931c.f13387i = map2;
                c3931c.f13388j = null;
                c3931c.f13392n = title;
                c3931c.f13393o = strM6024a;
                c3931c.f13389k = arrayList2;
                c3931c.f13394p = null;
                c3931c.f13395q = null;
                c3931c.f13396r = false;
                c3931c.f13397s = false;
                c3931c.f13390l = null;
                c3931c.f13391m = null;
                c3931c.f13386h = null;
                c3931c.f13398t = null;
                C3932d c3932d = this.impressionLogger;
                if (c3932d != null) {
                    c3932d.m6035h(c3931c, mediaEntity.getRecommendationId());
                }
            }
        }
        if (!(boundModel instanceof C1377e) || (search2Hint = ((C1377e) boundModel).f4176k) == null) {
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
        C3931c c3931c2 = new C3931c();
        new ArrayList();
        c3931c2.f13379a = Search2Hint.SEARCH_HINT_LIST_ITEM_ID;
        c3931c2.f13380b = 0;
        c3931c2.f13381c = "HintListItem";
        c3931c2.f13382d = null;
        c3931c2.f13383e = position;
        c3931c2.f13384f = arrayList3;
        c3931c2.f13385g = null;
        c3931c2.f13387i = map3;
        c3931c2.f13388j = null;
        c3931c2.f13392n = displayTerm;
        c3931c2.f13393o = null;
        c3931c2.f13389k = arrayList4;
        c3931c2.f13394p = null;
        c3931c2.f13395q = null;
        c3931c2.f13396r = false;
        c3931c2.f13397s = false;
        c3931c2.f13390l = null;
        c3931c2.f13391m = source;
        c3931c2.f13386h = null;
        c3931c2.f13398t = null;
        C3932d c3932d2 = this.impressionLogger;
        if (c3932d2 != null) {
            c3932d2.m6035h(c3931c2, "0");
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onModelUnbound(C10392J holder, AbstractC10469w<?> model) {
        String id2;
        Map<String, Boolean> map;
        C19981l.m26525g(holder, "holder");
        C19981l.m26525g(model, "model");
        if (model instanceof C1379g) {
            MediaEntity mediaEntity = ((C1379g) model).f4188x;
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
        C19981l.m26525g(item, "item");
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

    @Override // p160Ha.InterfaceC1910a
    public void onPlayNextItemActionSwiped(MediaEntity item, int position) {
        if (item != null) {
            this.mViewCtrl.m16081d0(item);
        } else {
            InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3208c0();
            }
        }
        putBackSwipedItem(position);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        Search2Hint search2Hint;
        List<Search2Hint> suggestions;
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        Integer num = map != null ? map.get(e10.f3293a) : null;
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
                long j10 = e10.f3294b;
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
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        Integer num = map != null ? map.get(e10.f3293a) : null;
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
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        Integer num = map != null ? map.get(e10.f3293a) : null;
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
        int i10 = getAdapter().f38124l;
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
        C19981l.m26525g(resultsHintsResponse, "resultsHintsResponse");
        this.resultsHintsResponse = resultsHintsResponse;
        requestModelBuild();
    }

    public final void setIdsToIndex(Map<String, Integer> map) {
        this.idsToIndex = map;
    }

    public final void setImpressionLogger(C3932d c3932d) {
        this.impressionLogger = c3932d;
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14710b implements InterfaceC23302c {

        /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f50328a;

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
                f50328a = iArr;
            }
        }

        public C14710b() {
        }

        @Override // p881t8.InterfaceC23302c
        public final String getIdForDownloadProgress() {
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0040  */
        @Override // p881t8.InterfaceC23302c
        public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d newState) {
            Search2Hint search2Hint;
            List<Search2Hint> suggestions;
            C19981l.m26525g(newState, "newState");
            String unused = SearchHintsEpoxyController.TAG;
            if (c23301b != null) {
                c23301b.getId();
            }
            newState.toString();
            if (c23301b != null) {
                SearchHintsEpoxyController searchHintsEpoxyController = SearchHintsEpoxyController.this;
                Map<String, Integer> idsToIndex = searchHintsEpoxyController.getIdsToIndex();
                Integer num = idsToIndex != null ? idsToIndex.get(c23301b.getId()) : null;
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
                    switch (a.f50328a[newState.ordinal()]) {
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
                                C12357a.m16321q(searchHintsEpoxyController.getTrackDownloadProgressListener(id2, persistentId2.longValue()));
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
                            InterfaceC23302c interfaceC23302c = (InterfaceC23302c) searchHintsEpoxyController.trackProgressListenerMap.remove(c23301b.getId());
                            if (interfaceC23302c != null) {
                                C12357a.m16325u(interfaceC23302c);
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

        @Override // p881t8.InterfaceC23302c
        public final boolean shouldReceiveDownloadProgress() {
            return false;
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadProgressChanged(float f10) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$11$lambda$9$lambda$5(View view) {
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14711c implements InterfaceC23302c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f50329a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ SearchHintsEpoxyController f50330b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f50331c;

        public C14711c(SearchHintsEpoxyController searchHintsEpoxyController, String str, long j10) {
            this.f50329a = str;
            this.f50330b = searchHintsEpoxyController;
            this.f50331c = j10;
        }

        @Override // p881t8.InterfaceC23302c
        public final String getIdForDownloadProgress() {
            return String.valueOf(this.f50331c);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x002f  */
        @Override // p881t8.InterfaceC23302c
        public final void onDownloadProgressChanged(float f10) {
            Search2Hint search2Hint;
            List<Search2Hint> suggestions;
            String unused = SearchHintsEpoxyController.TAG;
            SearchHintsEpoxyController searchHintsEpoxyController = this.f50330b;
            Map<String, Integer> idsToIndex = searchHintsEpoxyController.getIdsToIndex();
            Integer num = idsToIndex != null ? idsToIndex.get(this.f50329a) : null;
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

        @Override // p881t8.InterfaceC23302c
        public final boolean shouldReceiveDownloadProgress() {
            return true;
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d) {
        }
    }
}
