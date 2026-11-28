package com.apple.android.music.search2;

import Gj.A;
import android.content.res.Resources;
import android.view.View;
import android.widget.CompoundButton;
import androidx.lifecycle.C;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.J;
import com.airbnb.epoxy.r;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Snippet;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.search.fragments.viewpager.F;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p042bi.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 j2\u00020\u00012\u00020\u0002:\u0001kB5\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00112\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010\"\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001d2\u0006\u0010 \u001a\u00020\u001f2\f\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0017¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u00112\u0006\u0010(\u001a\u00020+¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00112\u0006\u0010(\u001a\u00020.¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00112\u0006\u0010(\u001a\u000201¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00112\u0006\u00105\u001a\u000204H\u0014¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b<\u0010;J!\u0010=\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b=\u0010;J!\u0010>\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b>\u0010;J!\u0010?\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b?\u0010;J5\u0010C\u001a\u001e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A0@j\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A`B2\b\u0010$\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010I\u001a\u00020H2\u0006\u0010E\u001a\u00020A2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\bK\u0010;J\u000f\u0010L\u001a\u00020\u000bH\u0002¢\u0006\u0004\bL\u0010MR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010NR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010OR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010PR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010QR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010RR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR$\u0010V\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u001f\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\"\u0010X\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010R\u001a\u0004\bX\u0010M\"\u0004\bY\u0010ZR$\u0010\\\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0017\u0010d\u001a\u00020H8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR0\u0010h\u001a\u001e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020H0@j\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020H`B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006l"}, d2 = {"Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;", "Lcom/airbnb/epoxy/r;", "LHa/a;", "LGa/d;", "mViewCtrl", "LHa/b;", "mSearchItemClickListener", "LHa/c;", "mSearchPlaylistEditListener", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "", "isInPlaylistFlow", "<init>", "(LGa/d;LHa/b;LHa/c;Landroidx/lifecycle/C;Z)V", "Lcom/apple/android/music/player/a;", "state", "", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "buildModels", "()V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "recentlySearchedItems", "setData", "(Ljava/util/List;)V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", LookupType.ITEM, "onPersistentIdUpdated", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "e", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "putBackSwipedItem", "(I)V", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getImpressionActionDetails", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/HashMap;", "trackId", "", "trackPid", "Lt8/c;", "getTrackDownloadProgressListener", "(Ljava/lang/String;J)Lt8/c;", "onSwipeAction", "isMediaLibraryReady", "()Z", "LGa/d;", "LHa/b;", "LHa/c;", "Landroidx/lifecycle/C;", "Z", "mRecentlySearchedList", "Ljava/util/List;", "", "idsToIndex", "Ljava/util/Map;", "isAddMusicMode", "setAddMusicMode", "(Z)V", "LN8/d;", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "playbackState", "Lcom/apple/android/music/player/a;", "containerDownloadProgressListener", "Lt8/c;", "getContainerDownloadProgressListener", "()Lt8/c;", "trackProgressListenerMap", "Ljava/util/HashMap;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentlySearchedEpoxyController extends r implements Ha.a {
    public static final int $stable = 8;
    private static final String TAG = "RecentlySearchedEpoxyController";
    private final p398t8.c containerDownloadProgressListener;
    private Map<String, Integer> idsToIndex;
    private N8.d impressionLogger;
    private boolean isAddMusicMode;
    private final boolean isInPlaylistFlow;
    private List<? extends MediaEntity> mRecentlySearchedList;
    private final Ha.b mSearchItemClickListener;
    private final Ha.c mSearchPlaylistEditListener;
    private final Ga.d mViewCtrl;
    private C3882a playbackState;
    private final HashMap<String, p398t8.c> trackProgressListenerMap;
    private final C viewLifecycleOwner;

    public RecentlySearchedEpoxyController(Ga.d dVar, Ha.b bVar, Ha.c cVar, C viewLifecycleOwner, boolean z10) {
        l.g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mViewCtrl = dVar;
        this.mSearchItemClickListener = bVar;
        this.mSearchPlaylistEditListener = cVar;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.isInPlaylistFlow = z10;
        this.idsToIndex = new LinkedHashMap();
        this.playbackState = C3882a.f46318g;
        this.containerDownloadProgressListener = new b();
        this.trackProgressListenerMap = new HashMap<>(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$8$lambda$7(final RecentlySearchedEpoxyController recentlySearchedEpoxyController, final MediaEntity mediaEntity, Fa.l lVar, Fa.c cVar, final int i10) {
        cVar.n().setOnClickListener(new com.apple.android.music.search2.b());
        cVar.i().setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search2.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecentlySearchedEpoxyController.buildModels$lambda$8$lambda$7$lambda$5(this.f49080a, mediaEntity, i10, view);
            }
        });
        cVar.d().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.search2.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                RecentlySearchedEpoxyController.buildModels$lambda$8$lambda$7$lambda$6(this.f49083a, mediaEntity, i10, compoundButton, z10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$8$lambda$7$lambda$5(RecentlySearchedEpoxyController recentlySearchedEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        Ga.d dVar = recentlySearchedEpoxyController.mViewCtrl;
        if (dVar != null) {
            l.d(view);
            dVar.q(mediaEntity, view, i10, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$8$lambda$7$lambda$6(RecentlySearchedEpoxyController recentlySearchedEpoxyController, MediaEntity mediaEntity, int i10, CompoundButton compoundButton, boolean z10) {
        l.g(compoundButton, "<unused var>");
        if (z10) {
            Ha.c cVar = recentlySearchedEpoxyController.mSearchPlaylistEditListener;
            if (cVar != null) {
                cVar.C0(mediaEntity, i10);
                return;
            }
            return;
        }
        Ha.c cVar2 = recentlySearchedEpoxyController.mSearchPlaylistEditListener;
        if (cVar2 != null) {
            cVar2.U0(mediaEntity);
        }
    }

    private final HashMap<String, String> getImpressionActionDetails(MediaEntity item) {
        Attributes attributes;
        String artistName;
        String text;
        Meta meta;
        HashMap<String, String> map = new HashMap<>();
        if (item != null ? l.c(item.getIsFromLibrary(), Boolean.TRUE) : false) {
            N8.c.Companion.getClass();
            if (N8.c.C0128c.c(item)) {
                map.put("playType", "libraryItem");
            }
            map.put("lyricSnippet", "libraryItem");
            map.put("artistName", "libraryItem");
            return map;
        }
        N8.c.Companion.getClass();
        if (N8.c.C0128c.c(item)) {
            map.put("playType", "trackSelection");
        }
        List<Snippet> snippets = (item == null || (meta = item.getMeta()) == null) ? null : meta.getSnippets();
        List<Snippet> list = snippets;
        String str = "";
        if ((list == null || list.isEmpty()) || (text = snippets.get(0).getText()) == null || A.Q(text)) {
            map.put("lyricSnippet", "");
        } else {
            String text2 = snippets.get(0).getText();
            if (text2 == null) {
                text2 = "";
            }
            map.put("lyricSnippet", text2);
        }
        if (item != null && (attributes = item.getAttributes()) != null && (artistName = attributes.getArtistName()) != null) {
            str = artistName;
        }
        map.put("artistName", str);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p398t8.c getTrackDownloadProgressListener(String trackId, long trackPid) {
        if (this.trackProgressListenerMap.containsKey(trackId)) {
            p398t8.c cVar = this.trackProgressListenerMap.get(trackId);
            l.d(cVar);
            return cVar;
        }
        c cVar2 = new c(this, trackId, trackPid);
        this.trackProgressListenerMap.put(trackId, cVar2);
        return cVar2;
    }

    private final boolean isMediaLibraryReady() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        return mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$10(AbstractC3245w abstractC3245w, RecentlySearchedEpoxyController recentlySearchedEpoxyController, int i10, View view) {
        if (abstractC3245w instanceof Fa.l) {
            Ha.b bVar = recentlySearchedEpoxyController.mSearchItemClickListener;
            if (bVar != null) {
                bVar.o(((Fa.l) abstractC3245w).f4190x);
            }
            MediaEntity mediaEntity = ((Fa.l) abstractC3245w).f4190x;
            Ga.d dVar = recentlySearchedEpoxyController.mViewCtrl;
            if (dVar != null) {
                l.d(view);
                dVar.j(mediaEntity, view, i10, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onModelBound$lambda$12(AbstractC3245w abstractC3245w, RecentlySearchedEpoxyController recentlySearchedEpoxyController, int i10, View view) {
        if (!(abstractC3245w instanceof Fa.l)) {
            return true;
        }
        MediaEntity mediaEntity = ((Fa.l) abstractC3245w).f4190x;
        Ga.d dVar = recentlySearchedEpoxyController.mViewCtrl;
        if (dVar == null) {
            return true;
        }
        l.d(view);
        dVar.q(mediaEntity, view, i10, null);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    private final void onSwipeAction(MediaEntity item, int position) {
        Integer num;
        MediaEntity mediaEntity;
        LibraryAttributes libraryAttributes;
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        putBackSwipedItem(position);
        Map<String, Integer> map = this.idsToIndex;
        if (map != null) {
            num = map.get(item != null ? item.getId() : null);
        } else {
            num = null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            List<? extends MediaEntity> list = this.mRecentlySearchedList;
            if (list != null) {
                mediaEntity = list.get(iIntValue);
            } else {
                mediaEntity = null;
            }
        } else {
            mediaEntity = null;
        }
        if (!isMediaLibraryReady()) {
            Ha.b bVar = this.mSearchItemClickListener;
            if (bVar != null) {
                bVar.c0();
                return;
            }
            return;
        }
        Ga.d dVar = this.mViewCtrl;
        if (dVar != null) {
            if ((mediaEntity == null || (libraryAttributes = mediaEntity.getLibraryAttributes()) == null) ? false : libraryAttributes.getInMyLibrary()) {
                com.apple.android.music.metrics.b.O(dVar.K(), mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
                BaseActivity baseActivityK = dVar.K();
                l.f(baseActivityK, "getContext(...)");
                CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null;
                l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem");
                com.apple.android.music.download.controller.a.d(baseActivityK, (BaseContentItem) collectionItemView, false, 28);
            } else {
                dVar.w0(mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
            }
        }
        if (item != null) {
            F.a.n(mediaEntity, item.getContentType());
            requestModelBuild();
        }
    }

    @Override // com.airbnb.epoxy.r
    public void buildModels() {
        Float downloadProgress;
        Boolean boolIsItemInSession;
        Map<String, Integer> map;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Resources resources = AppleMusicApplication.a.a().getResources();
        Ha.b bVar = this.mSearchItemClickListener;
        Fa.j jVar = new Fa.j();
        jVar.f4175k = bVar;
        jVar.l = true;
        jVar.f4176x = R.string.searchrecently_recently_searched_header;
        jVar.p("recently_searched_header");
        jVar.f4177y = this.isInPlaylistFlow ? Integer.valueOf(resources.getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal)) : null;
        List<? extends MediaEntity> list = this.mRecentlySearchedList;
        if (list == null || list.isEmpty()) {
            r rVar = jVar.f37595d;
            if (rVar != null) {
                rVar.clearModelFromStaging(jVar);
                jVar.f37595d = null;
            }
        } else {
            addInternal(jVar);
            jVar.e(this);
        }
        List<? extends MediaEntity> list2 = this.mRecentlySearchedList;
        if (list2 != null) {
            int i10 = 0;
            for (Object obj : list2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    o.z();
                    throw null;
                }
                MediaEntity mediaEntity = (MediaEntity) obj;
                l.g(mediaEntity, "mediaEntity");
                Fa.l lVar = new Fa.l();
                lVar.f4190x = mediaEntity;
                lVar.f4191y = mediaEntity.getId();
                lVar.l = this.viewLifecycleOwner;
                String id2 = mediaEntity.getId();
                if (id2 != null && (map = this.idsToIndex) != null) {
                    map.put(id2, Integer.valueOf(i10));
                }
                mediaEntity.getTitle();
                mediaEntity.getId();
                mediaEntity.getPersistentId();
                mediaEntity.isFavorite();
                lVar.f4187U = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity);
                lVar.f4182H = this.isAddMusicMode;
                boolean zC = this.playbackState.c(mediaEntity);
                lVar.t();
                lVar.f4189W = zC;
                Ha.c cVar = this.mSearchPlaylistEditListener;
                if (cVar != null && (boolIsItemInSession = cVar.isItemInSession(mediaEntity)) != null) {
                    boolean zBooleanValue = boolIsItemInSession.booleanValue();
                    lVar.t();
                    lVar.f4184M = zBooleanValue;
                }
                if (mediaEntity.isAvailable()) {
                    mediaEntity.getTitle();
                    Objects.toString(mediaEntity.getLibraryAttributes());
                    Ha.c cVar2 = this.mSearchPlaylistEditListener;
                    lVar.f4183L = !(cVar2 != null ? cVar2.Y0(mediaEntity) : true);
                    if (mediaEntity.getLibraryAttributes() == null || !(mediaEntity.getLibraryAttributes() instanceof ItemLibraryAttributes)) {
                        lVar.t();
                        lVar.f4185Q = 100;
                    } else {
                        com.apple.android.music.download.controller.a.f43025a.getClass();
                        int i12 = com.apple.android.music.download.controller.a.i(mediaEntity);
                        mediaEntity.getTitle();
                        lVar.t();
                        lVar.f4185Q = i12;
                    }
                } else {
                    mediaEntity.getTitle();
                    lVar.t();
                    lVar.f4185Q = 0;
                }
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                if (libraryAttributes == null || !libraryAttributes.getIsDownloaded()) {
                    Attributes attributes = mediaEntity.getAttributes();
                    if (attributes != null && (downloadProgress = attributes.getDownloadProgress()) != null) {
                        float fFloatValue = downloadProgress.floatValue();
                        lVar.t();
                        lVar.f4186T = fFloatValue;
                    }
                } else {
                    Attributes attributes2 = mediaEntity.getAttributes();
                    if (attributes2 != null) {
                        attributes2.setDownloadProgress(Float.valueOf(0.0f));
                    }
                }
                a aVar = new a(this, mediaEntity);
                lVar.t();
                lVar.f4192X = aVar;
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.favorite_icon_width_16);
                lVar.f4188V = this.isInPlaylistFlow ? Integer.valueOf(resources.getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal) - dimensionPixelSize) : Integer.valueOf(resources.getDimensionPixelSize(R.dimen.endMargin) - dimensionPixelSize);
                lVar.p(mediaEntity.getId() + i10);
                addInternal(lVar);
                lVar.e(this);
                i10 = i11;
            }
        }
    }

    public final p398t8.c getContainerDownloadProgressListener() {
        return this.containerDownloadProgressListener;
    }

    public final N8.d getImpressionLogger() {
        return this.impressionLogger;
    }

    /* JADX INFO: renamed from: isAddMusicMode, reason: from getter */
    public final boolean getIsAddMusicMode() {
        return this.isAddMusicMode;
    }

    @Override // Ha.a
    public void onAddToLibraryItemActionSwiped(MediaEntity item, int position) {
        onSwipeAction(item, position);
    }

    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        Ha.b bVar;
        l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3287a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            List<? extends MediaEntity> list = this.mRecentlySearchedList;
            if (list != null) {
                mediaEntity = list.get(iIntValue);
            }
        }
        if (mediaEntity == null || (bVar = this.mSearchItemClickListener) == null) {
            return;
        }
        bVar.Y(mediaEntity);
    }

    @Override // Ha.a
    public void onAddToQueueItemActionSwiped(MediaEntity item, int position) {
        Map<String, Integer> map = this.idsToIndex;
        if (map != null) {
            map.get(item != null ? item.getId() : null);
        }
        if (item != null) {
            item.getTitle();
        }
        putBackSwipedItem(position);
        if (item != null) {
            Ga.d dVar = this.mViewCtrl;
            if (dVar != null) {
                dVar.X(item);
                return;
            }
            return;
        }
        Ha.b bVar = this.mSearchItemClickListener;
        if (bVar != null) {
            bVar.c0();
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        l.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.f33095b0 = true;
        }
    }

    @Override // Ha.a
    public void onDeleteFromLibraryItemActionSwiped(MediaEntity item, int position) {
        putBackSwipedItem(position);
        if (!isMediaLibraryReady()) {
            Ha.b bVar = this.mSearchItemClickListener;
            if (bVar != null) {
                bVar.c0();
                return;
            }
            return;
        }
        Ga.d dVar = this.mViewCtrl;
        if (dVar != null) {
            boolean z10 = dVar.f41691H;
            if (item == null) {
                return;
            }
            dVar.v0(item.toCollectionItemView(null, false), z10);
        }
    }

    @Override // Ha.a
    public void onDownloadItemActionSwiped(MediaEntity item, int position) {
        onSwipeAction(item, position);
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(J holder, final AbstractC3245w<?> boundModel, final int position, AbstractC3245w<?> previouslyBoundModel) {
        String title;
        String strA;
        String str;
        l.g(holder, "holder");
        l.g(boundModel, "boundModel");
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.search2.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecentlySearchedEpoxyController.onModelBound$lambda$10(boundModel, this, position, view);
            }
        };
        View view = holder.f33215a;
        view.setOnClickListener(onClickListener);
        view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.search2.f
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return RecentlySearchedEpoxyController.onModelBound$lambda$12(boundModel, this, position, view2);
            }
        });
        if (boundModel instanceof Fa.l) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(1);
            MediaEntity mediaEntity = ((Fa.l) boundModel).f4190x;
            String id2 = mediaEntity.getId();
            if (l.c(mediaEntity.getIsFromLibrary(), Boolean.TRUE)) {
                title = "libraryItem";
                strA = "libraryItem";
                str = strA;
            } else {
                title = mediaEntity.getTitle();
                N8.c.C0128c c0128c = N8.c.Companion;
                int contentType = mediaEntity.getContentType();
                c0128c.getClass();
                strA = N8.c.C0128c.a(contentType);
                str = null;
            }
            HashMap<String, String> impressionActionDetails = getImpressionActionDetails(mediaEntity);
            if (impressionActionDetails.isEmpty()) {
                impressionActionDetails = null;
            }
            N8.c cVar = new N8.c();
            new ArrayList();
            cVar.f13212a = id2;
            cVar.f13213b = 0;
            cVar.f13214c = "contentListItem";
            cVar.f13215d = null;
            cVar.f13216e = position;
            cVar.f13217f = arrayList;
            cVar.f13218g = null;
            cVar.f13220i = impressionActionDetails;
            cVar.f13221j = null;
            cVar.f13224n = title;
            cVar.f13225o = strA;
            cVar.f13222k = arrayList2;
            cVar.f13226p = null;
            cVar.f13227q = str;
            cVar.f13228r = false;
            cVar.f13229s = false;
            cVar.l = null;
            cVar.f13223m = null;
            cVar.f13219h = null;
            cVar.f13230t = null;
            Boolean isFromLibrary = mediaEntity.getIsFromLibrary();
            cVar.f13231u = isFromLibrary != null ? isFromLibrary.booleanValue() : false;
            N8.d dVar = this.impressionLogger;
            if (dVar != null) {
                dVar.h(cVar, "0");
            }
        }
    }

    public final void onPersistentIdUpdated(MediaEntity item) {
        l.g(item, "item");
        item.getId();
        item.getPersistentId();
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(item.getId()) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            List<? extends MediaEntity> list = this.mRecentlySearchedList;
            if (list != null) {
                mediaEntity = list.get(iIntValue);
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
        Map<String, Integer> map = this.idsToIndex;
        if (map != null) {
            map.get(item != null ? item.getId() : null);
        }
        putBackSwipedItem(position);
        if (item != null) {
            Ga.d dVar = this.mViewCtrl;
            if (dVar != null) {
                dVar.d0(item);
                return;
            }
            return;
        }
        Ha.b bVar = this.mSearchItemClickListener;
        if (bVar != null) {
            bVar.c0();
        }
    }

    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3287a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            List<? extends MediaEntity> list = this.mRecentlySearchedList;
            if (list != null) {
                mediaEntity = list.get(iIntValue);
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
        l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3287a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            List<? extends MediaEntity> list = this.mRecentlySearchedList;
            if (list != null) {
                mediaEntity = list.get(iIntValue);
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
        l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3287a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            List<? extends MediaEntity> list = this.mRecentlySearchedList;
            if (list != null) {
                mediaEntity = list.get(iIntValue);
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
        int i10 = getAdapter().l;
        isBuildingModels();
        if (position < 0 || position >= getAdapter().l || isBuildingModels()) {
            return;
        }
        notifyModelChanged(position);
    }

    public final void setAddMusicMode(boolean z10) {
        this.isAddMusicMode = z10;
    }

    public final void setData(List<? extends MediaEntity> recentlySearchedItems) {
        this.mRecentlySearchedList = recentlySearchedItems;
        requestModelBuild();
    }

    public final void setImpressionLogger(N8.d dVar) {
        this.impressionLogger = dVar;
    }

    public final void setPlaybackState(C3882a state) {
        List<? extends MediaEntity> list;
        l.g(state, "state");
        C3882a c3882a = this.playbackState;
        this.playbackState = state;
        if (!state.e(c3882a) || (list = this.mRecentlySearchedList) == null || list.isEmpty()) {
            return;
        }
        requestModelBuild();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p398t8.c {

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f49049a;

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
                f49049a = iArr;
            }
        }

        public b() {
        }

        @Override // p398t8.c
        public final String getIdForDownloadProgress() {
            return null;
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d newState) {
            l.g(newState, "newState");
            String unused = RecentlySearchedEpoxyController.TAG;
            if (bVar != null) {
                bVar.getId();
            }
            newState.toString();
            if (bVar != null) {
                RecentlySearchedEpoxyController recentlySearchedEpoxyController = RecentlySearchedEpoxyController.this;
                Map map = recentlySearchedEpoxyController.idsToIndex;
                MediaEntity mediaEntity = null;
                Integer num = map != null ? (Integer) map.get(bVar.getId()) : null;
                if (num != null) {
                    int iIntValue = num.intValue();
                    List list = recentlySearchedEpoxyController.mRecentlySearchedList;
                    if (list != null) {
                        mediaEntity = (MediaEntity) list.get(iIntValue);
                    }
                }
                String unused2 = RecentlySearchedEpoxyController.TAG;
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
                    switch (a.f49049a[newState.ordinal()]) {
                        case 1:
                            LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes2 != null) {
                                libraryAttributes2.setActionButtonState(8);
                            }
                            break;
                        case 2:
                            LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes3 != null) {
                                libraryAttributes3.setActionButtonState(8);
                            }
                            break;
                        case 3:
                            LibraryAttributes libraryAttributes4 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes4 != null) {
                                libraryAttributes4.setActionButtonState(8);
                            }
                            String id2 = mediaEntity.getId();
                            l.d(id2);
                            Long persistentId2 = mediaEntity.getPersistentId();
                            l.d(persistentId2);
                            com.apple.android.music.download.controller.a.q(recentlySearchedEpoxyController.getTrackDownloadProgressListener(id2, persistentId2.longValue()));
                            break;
                        case 4:
                            LibraryAttributes libraryAttributes5 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes5 != null) {
                                libraryAttributes5.setDownloaded(false);
                            }
                            LibraryAttributes libraryAttributes6 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes6 != null) {
                                libraryAttributes6.setActionButtonState(1);
                            }
                            String id3 = mediaEntity.getId();
                            l.d(id3);
                            Long persistentId3 = mediaEntity.getPersistentId();
                            l.d(persistentId3);
                            com.apple.android.music.download.controller.a.u(recentlySearchedEpoxyController.getTrackDownloadProgressListener(id3, persistentId3.longValue()));
                            break;
                        case 5:
                            LibraryAttributes libraryAttributes7 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes7 != null) {
                                libraryAttributes7.setDownloaded(false);
                            }
                            LibraryAttributes libraryAttributes8 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes8 != null) {
                                libraryAttributes8.setActionButtonState(1);
                            }
                            String id4 = mediaEntity.getId();
                            l.d(id4);
                            Long persistentId4 = mediaEntity.getPersistentId();
                            l.d(persistentId4);
                            com.apple.android.music.download.controller.a.u(recentlySearchedEpoxyController.getTrackDownloadProgressListener(id4, persistentId4.longValue()));
                            break;
                        case 6:
                            LibraryAttributes libraryAttributes9 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes9 != null) {
                                libraryAttributes9.setDownloaded(true);
                            }
                            LibraryAttributes libraryAttributes10 = mediaEntity.getLibraryAttributes();
                            if (libraryAttributes10 != null) {
                                libraryAttributes10.setActionButtonState(3);
                            }
                            Attributes attributes = mediaEntity.getAttributes();
                            if (attributes != null) {
                                attributes.setDownloadProgress(Float.valueOf(0.0f));
                            }
                            String id5 = mediaEntity.getId();
                            l.d(id5);
                            Long persistentId5 = mediaEntity.getPersistentId();
                            l.d(persistentId5);
                            com.apple.android.music.download.controller.a.u(recentlySearchedEpoxyController.getTrackDownloadProgressListener(id5, persistentId5.longValue()));
                            break;
                        default:
                            String unused3 = RecentlySearchedEpoxyController.TAG;
                            newState.toString();
                            break;
                    }
                    recentlySearchedEpoxyController.requestModelBuild();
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
    public static final void buildModels$lambda$8$lambda$7$lambda$4(View view) {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f49050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RecentlySearchedEpoxyController f49051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f49052c;

        public c(RecentlySearchedEpoxyController recentlySearchedEpoxyController, String str, long j10) {
            this.f49050a = str;
            this.f49051b = recentlySearchedEpoxyController;
            this.f49052c = j10;
        }

        @Override // p398t8.c
        public final String getIdForDownloadProgress() {
            return String.valueOf(this.f49052c);
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float f10) {
            String unused = RecentlySearchedEpoxyController.TAG;
            RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f49051b;
            Map map = recentlySearchedEpoxyController.idsToIndex;
            MediaEntity mediaEntity = null;
            Integer num = map != null ? (Integer) map.get(this.f49050a) : null;
            if (num != null) {
                int iIntValue = num.intValue();
                List list = recentlySearchedEpoxyController.mRecentlySearchedList;
                if (list != null) {
                    mediaEntity = (MediaEntity) list.get(iIntValue);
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
                recentlySearchedEpoxyController.requestModelBuild();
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
