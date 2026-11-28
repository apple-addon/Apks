package com.apple.android.music.search2;

import android.content.res.Resources;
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
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.download.controller.C12357a;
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
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.search.fragments.viewpager.C14681F;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p119Fa.C1375c;
import p119Fa.C1382j;
import p119Fa.C1384l;
import p140Ga.C1629d;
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
@Metadata(m26486d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 j2\u00020\u00012\u00020\u0002:\u0001kB5\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00112\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ9\u0010\"\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\n\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001d2\u0006\u0010 \u001a\u00020\u001f2\f\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001dH\u0014¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0017¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u00112\u0006\u0010(\u001a\u00020+¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00112\u0006\u0010(\u001a\u00020.¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00112\u0006\u0010(\u001a\u000201¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u00112\u0006\u00105\u001a\u000204H\u0014¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b<\u0010;J!\u0010=\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b=\u0010;J!\u0010>\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b>\u0010;J!\u0010?\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b?\u0010;J5\u0010C\u001a\u001e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A0@j\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A`B2\b\u0010$\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010I\u001a\u00020H2\u0006\u0010E\u001a\u00020A2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\u00172\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\bK\u0010;J\u000f\u0010L\u001a\u00020\u000bH\u0002¢\u0006\u0004\bL\u0010MR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010NR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010OR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010PR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010QR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010RR\u001e\u0010S\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR$\u0010V\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\u001f\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\"\u0010X\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010R\u001a\u0004\bX\u0010M\"\u0004\bY\u0010ZR$\u0010\\\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0017\u0010d\u001a\u00020H8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR0\u0010h\u001a\u001e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020H0@j\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020H`B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006l"}, m26487d2 = {"Lcom/apple/android/music/search2/RecentlySearchedEpoxyController;", "Lcom/airbnb/epoxy/r;", "LHa/a;", "LGa/d;", "mViewCtrl", "LHa/b;", "mSearchItemClickListener", "LHa/c;", "mSearchPlaylistEditListener", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "", "isInPlaylistFlow", "<init>", "(LGa/d;LHa/b;LHa/c;Landroidx/lifecycle/C;Z)V", "Lcom/apple/android/music/player/a;", "state", "", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "buildModels", "()V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "recentlySearchedItems", "setData", "(Ljava/util/List;)V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", LookupType.ITEM, "onPersistentIdUpdated", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "e", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "putBackSwipedItem", "(I)V", "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getImpressionActionDetails", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/HashMap;", "trackId", "", "trackPid", "Lt8/c;", "getTrackDownloadProgressListener", "(Ljava/lang/String;J)Lt8/c;", "onSwipeAction", "isMediaLibraryReady", "()Z", "LGa/d;", "LHa/b;", "LHa/c;", "Landroidx/lifecycle/C;", "Z", "mRecentlySearchedList", "Ljava/util/List;", "", "idsToIndex", "Ljava/util/Map;", "isAddMusicMode", "setAddMusicMode", "(Z)V", "LN8/d;", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "playbackState", "Lcom/apple/android/music/player/a;", "containerDownloadProgressListener", "Lt8/c;", "getContainerDownloadProgressListener", "()Lt8/c;", "trackProgressListenerMap", "Ljava/util/HashMap;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RecentlySearchedEpoxyController extends AbstractC10449r implements InterfaceC1910a {
    public static final int $stable = 8;
    private static final String TAG = "RecentlySearchedEpoxyController";
    private final InterfaceC23302c containerDownloadProgressListener;
    private Map<String, Integer> idsToIndex;
    private C3932d impressionLogger;
    private boolean isAddMusicMode;
    private final boolean isInPlaylistFlow;
    private List<? extends MediaEntity> mRecentlySearchedList;
    private final InterfaceC1911b mSearchItemClickListener;
    private final InterfaceC1912c mSearchPlaylistEditListener;
    private final C1629d mViewCtrl;
    private C13641a playbackState;
    private final HashMap<String, InterfaceC23302c> trackProgressListenerMap;
    private final InterfaceC9131C viewLifecycleOwner;

    public RecentlySearchedEpoxyController(C1629d c1629d, InterfaceC1911b interfaceC1911b, InterfaceC1912c interfaceC1912c, InterfaceC9131C viewLifecycleOwner, boolean z10) {
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mViewCtrl = c1629d;
        this.mSearchItemClickListener = interfaceC1911b;
        this.mSearchPlaylistEditListener = interfaceC1912c;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.isInPlaylistFlow = z10;
        this.idsToIndex = new LinkedHashMap();
        this.playbackState = C13641a.f47589g;
        this.containerDownloadProgressListener = new C14745b();
        this.trackProgressListenerMap = new HashMap<>(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$8$lambda$7(final RecentlySearchedEpoxyController recentlySearchedEpoxyController, final MediaEntity mediaEntity, C1384l c1384l, C1375c c1375c, final int i10) {
        c1375c.m2361n().setOnClickListener(new ViewOnClickListenerC14761b());
        c1375c.m2356i().setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search2.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecentlySearchedEpoxyController.buildModels$lambda$8$lambda$7$lambda$5(this.f50447a, mediaEntity, i10, view);
            }
        });
        c1375c.m2351d().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.search2.d
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                RecentlySearchedEpoxyController.buildModels$lambda$8$lambda$7$lambda$6(this.f50450a, mediaEntity, i10, compoundButton, z10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$8$lambda$7$lambda$5(RecentlySearchedEpoxyController recentlySearchedEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        C1629d c1629d = recentlySearchedEpoxyController.mViewCtrl;
        if (c1629d != null) {
            C19981l.m26522d(view);
            c1629d.mo2721q(mediaEntity, view, i10, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$8$lambda$7$lambda$6(RecentlySearchedEpoxyController recentlySearchedEpoxyController, MediaEntity mediaEntity, int i10, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        if (z10) {
            InterfaceC1912c interfaceC1912c = recentlySearchedEpoxyController.mSearchPlaylistEditListener;
            if (interfaceC1912c != null) {
                interfaceC1912c.mo3212C0(mediaEntity, i10);
                return;
            }
            return;
        }
        InterfaceC1912c interfaceC1912c2 = recentlySearchedEpoxyController.mSearchPlaylistEditListener;
        if (interfaceC1912c2 != null) {
            interfaceC1912c2.mo3213U0(mediaEntity);
        }
    }

    private final HashMap<String, String> getImpressionActionDetails(MediaEntity item) {
        Attributes attributes;
        String artistName;
        String text;
        Meta meta;
        HashMap<String, String> map = new HashMap<>();
        if (item != null ? C19981l.m26521c(item.getIsFromLibrary(), Boolean.TRUE) : false) {
            C3931c.Companion.getClass();
            if (C3931c.c.m6026c(item)) {
                map.put("playType", "libraryItem");
            }
            map.put("lyricSnippet", "libraryItem");
            map.put("artistName", "libraryItem");
            return map;
        }
        C3931c.Companion.getClass();
        if (C3931c.c.m6026c(item)) {
            map.put("playType", "trackSelection");
        }
        List<Snippet> snippets = (item == null || (meta = item.getMeta()) == null) ? null : meta.getSnippets();
        List<Snippet> list = snippets;
        String str = "";
        if ((list == null || list.isEmpty()) || (text = snippets.get(0).getText()) == null || C1708A.m2860Q(text)) {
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
    public final InterfaceC23302c getTrackDownloadProgressListener(String trackId, long trackPid) {
        if (this.trackProgressListenerMap.containsKey(trackId)) {
            InterfaceC23302c interfaceC23302c = this.trackProgressListenerMap.get(trackId);
            C19981l.m26522d(interfaceC23302c);
            return interfaceC23302c;
        }
        C14746c c14746c = new C14746c(this, trackId, trackPid);
        this.trackProgressListenerMap.put(trackId, c14746c);
        return c14746c;
    }

    private final boolean isMediaLibraryReady() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        return mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$10(AbstractC10469w abstractC10469w, RecentlySearchedEpoxyController recentlySearchedEpoxyController, int i10, View view) {
        if (abstractC10469w instanceof C1384l) {
            InterfaceC1911b interfaceC1911b = recentlySearchedEpoxyController.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3211o(((C1384l) abstractC10469w).f4208x);
            }
            MediaEntity mediaEntity = ((C1384l) abstractC10469w).f4208x;
            C1629d c1629d = recentlySearchedEpoxyController.mViewCtrl;
            if (c1629d != null) {
                C19981l.m26522d(view);
                c1629d.mo2719j(mediaEntity, view, i10, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onModelBound$lambda$12(AbstractC10469w abstractC10469w, RecentlySearchedEpoxyController recentlySearchedEpoxyController, int i10, View view) {
        if (!(abstractC10469w instanceof C1384l)) {
            return true;
        }
        MediaEntity mediaEntity = ((C1384l) abstractC10469w).f4208x;
        C1629d c1629d = recentlySearchedEpoxyController.mViewCtrl;
        if (c1629d == null) {
            return true;
        }
        C19981l.m26522d(view);
        c1629d.mo2721q(mediaEntity, view, i10, null);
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
            InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3208c0();
                return;
            }
            return;
        }
        C1629d c1629d = this.mViewCtrl;
        if (c1629d != null) {
            if ((mediaEntity == null || (libraryAttributes = mediaEntity.getLibraryAttributes()) == null) ? false : libraryAttributes.getInMyLibrary()) {
                EnumC13331b.m16908O(c1629d.m16067K(), mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
                BaseActivity baseActivityM16067K = c1629d.m16067K();
                C19981l.m26524f(baseActivityM16067K, "getContext(...)");
                CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null;
                C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem");
                C12357a.m16308d(baseActivityM16067K, (BaseContentItem) collectionItemView, false, 28);
            } else {
                c1629d.m2733w0(mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
            }
        }
        if (item != null) {
            C14681F.a.m18895n(mediaEntity, item.getContentType());
            requestModelBuild();
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void buildModels() {
        Float downloadProgress;
        Boolean boolIsItemInSession;
        Map<String, Integer> map;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Resources resources = AppleMusicApplication.C10541a.m15193a().getResources();
        InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
        C1382j c1382j = new C1382j();
        c1382j.f4192k = interfaceC1911b;
        c1382j.f4193l = true;
        c1382j.f4194x = R.string.searchrecently_recently_searched_header;
        c1382j.m14988p("recently_searched_header");
        c1382j.f4195y = this.isInPlaylistFlow ? Integer.valueOf(resources.getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal)) : null;
        List<? extends MediaEntity> list = this.mRecentlySearchedList;
        if (list == null || list.isEmpty()) {
            AbstractC10449r abstractC10449r = c1382j.f38184d;
            if (abstractC10449r != null) {
                abstractC10449r.clearModelFromStaging(c1382j);
                c1382j.f38184d = null;
            }
        } else {
            addInternal(c1382j);
            c1382j.m14987e(this);
        }
        List<? extends MediaEntity> list2 = this.mRecentlySearchedList;
        if (list2 != null) {
            int i10 = 0;
            for (Object obj : list2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                MediaEntity mediaEntity = (MediaEntity) obj;
                C19981l.m26525g(mediaEntity, "mediaEntity");
                C1384l c1384l = new C1384l();
                c1384l.f4208x = mediaEntity;
                c1384l.f4209y = mediaEntity.getId();
                c1384l.f37199l = this.viewLifecycleOwner;
                String id2 = mediaEntity.getId();
                if (id2 != null && (map = this.idsToIndex) != null) {
                    map.put(id2, Integer.valueOf(i10));
                }
                mediaEntity.getTitle();
                mediaEntity.getId();
                mediaEntity.getPersistentId();
                mediaEntity.isFavorite();
                c1384l.f4205U = C10746b.c.m15436g(mediaEntity);
                c1384l.f4200H = this.isAddMusicMode;
                boolean zM17279c = this.playbackState.m17279c(mediaEntity);
                c1384l.m14991t();
                c1384l.f4207W = zM17279c;
                InterfaceC1912c interfaceC1912c = this.mSearchPlaylistEditListener;
                if (interfaceC1912c != null && (boolIsItemInSession = interfaceC1912c.isItemInSession(mediaEntity)) != null) {
                    boolean zBooleanValue = boolIsItemInSession.booleanValue();
                    c1384l.m14991t();
                    c1384l.f4202M = zBooleanValue;
                }
                if (mediaEntity.isAvailable()) {
                    mediaEntity.getTitle();
                    Objects.toString(mediaEntity.getLibraryAttributes());
                    InterfaceC1912c interfaceC1912c2 = this.mSearchPlaylistEditListener;
                    c1384l.f4201L = !(interfaceC1912c2 != null ? interfaceC1912c2.mo3214Y0(mediaEntity) : true);
                    if (mediaEntity.getLibraryAttributes() == null || !(mediaEntity.getLibraryAttributes() instanceof ItemLibraryAttributes)) {
                        c1384l.m14991t();
                        c1384l.f4203Q = 100;
                    } else {
                        C12357a.f44236a.getClass();
                        int iM16313i = C12357a.m16313i(mediaEntity);
                        mediaEntity.getTitle();
                        c1384l.m14991t();
                        c1384l.f4203Q = iM16313i;
                    }
                } else {
                    mediaEntity.getTitle();
                    c1384l.m14991t();
                    c1384l.f4203Q = 0;
                }
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                if (libraryAttributes == null || !libraryAttributes.getIsDownloaded()) {
                    Attributes attributes = mediaEntity.getAttributes();
                    if (attributes != null && (downloadProgress = attributes.getDownloadProgress()) != null) {
                        float fFloatValue = downloadProgress.floatValue();
                        c1384l.m14991t();
                        c1384l.f4204T = fFloatValue;
                    }
                } else {
                    Attributes attributes2 = mediaEntity.getAttributes();
                    if (attributes2 != null) {
                        attributes2.setDownloadProgress(Float.valueOf(0.0f));
                    }
                }
                C14760a c14760a = new C14760a(this, mediaEntity);
                c1384l.m14991t();
                c1384l.f4210X = c14760a;
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.favorite_icon_width_16);
                c1384l.f4206V = this.isInPlaylistFlow ? Integer.valueOf(resources.getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal) - dimensionPixelSize) : Integer.valueOf(resources.getDimensionPixelSize(R.dimen.endMargin) - dimensionPixelSize);
                c1384l.m14988p(mediaEntity.getId() + i10);
                addInternal(c1384l);
                c1384l.m14987e(this);
                i10 = i11;
            }
        }
    }

    public final InterfaceC23302c getContainerDownloadProgressListener() {
        return this.containerDownloadProgressListener;
    }

    public final C3932d getImpressionLogger() {
        return this.impressionLogger;
    }

    /* JADX INFO: renamed from: isAddMusicMode, reason: from getter */
    public final boolean getIsAddMusicMode() {
        return this.isAddMusicMode;
    }

    @Override // p160Ha.InterfaceC1910a
    public void onAddToLibraryItemActionSwiped(MediaEntity item, int position) {
        onSwipeAction(item, position);
    }

    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        InterfaceC1911b interfaceC1911b;
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3293a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            List<? extends MediaEntity> list = this.mRecentlySearchedList;
            if (list != null) {
                mediaEntity = list.get(iIntValue);
            }
        }
        if (mediaEntity == null || (interfaceC1911b = this.mSearchItemClickListener) == null) {
            return;
        }
        interfaceC1911b.mo3207Y(mediaEntity);
    }

    @Override // p160Ha.InterfaceC1910a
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
            C1629d c1629d = this.mViewCtrl;
            if (c1629d != null) {
                c1629d.m16074X(item);
                return;
            }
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
        putBackSwipedItem(position);
        if (!isMediaLibraryReady()) {
            InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3208c0();
                return;
            }
            return;
        }
        C1629d c1629d = this.mViewCtrl;
        if (c1629d != null) {
            boolean z10 = c1629d.f42884H;
            if (item == null) {
                return;
            }
            c1629d.m16092v0(item.toCollectionItemView(null, false), z10);
        }
    }

    @Override // p160Ha.InterfaceC1910a
    public void onDownloadItemActionSwiped(MediaEntity item, int position) {
        onSwipeAction(item, position);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onModelBound(C10392J holder, final AbstractC10469w<?> boundModel, final int position, AbstractC10469w<?> previouslyBoundModel) {
        String title;
        String strM6024a;
        String str;
        C19981l.m26525g(holder, "holder");
        C19981l.m26525g(boundModel, "boundModel");
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.apple.android.music.search2.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecentlySearchedEpoxyController.onModelBound$lambda$10(boundModel, this, position, view);
            }
        };
        View view = holder.f33718a;
        view.setOnClickListener(onClickListener);
        view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.apple.android.music.search2.f
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return RecentlySearchedEpoxyController.onModelBound$lambda$12(boundModel, this, position, view2);
            }
        });
        if (boundModel instanceof C1384l) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(1);
            MediaEntity mediaEntity = ((C1384l) boundModel).f4208x;
            String id2 = mediaEntity.getId();
            if (C19981l.m26521c(mediaEntity.getIsFromLibrary(), Boolean.TRUE)) {
                title = "libraryItem";
                strM6024a = "libraryItem";
                str = strM6024a;
            } else {
                title = mediaEntity.getTitle();
                C3931c.c cVar = C3931c.Companion;
                int contentType = mediaEntity.getContentType();
                cVar.getClass();
                strM6024a = C3931c.c.m6024a(contentType);
                str = null;
            }
            HashMap<String, String> impressionActionDetails = getImpressionActionDetails(mediaEntity);
            if (impressionActionDetails.isEmpty()) {
                impressionActionDetails = null;
            }
            C3931c c3931c = new C3931c();
            new ArrayList();
            c3931c.f13379a = id2;
            c3931c.f13380b = 0;
            c3931c.f13381c = "contentListItem";
            c3931c.f13382d = null;
            c3931c.f13383e = position;
            c3931c.f13384f = arrayList;
            c3931c.f13385g = null;
            c3931c.f13387i = impressionActionDetails;
            c3931c.f13388j = null;
            c3931c.f13392n = title;
            c3931c.f13393o = strM6024a;
            c3931c.f13389k = arrayList2;
            c3931c.f13394p = null;
            c3931c.f13395q = str;
            c3931c.f13396r = false;
            c3931c.f13397s = false;
            c3931c.f13390l = null;
            c3931c.f13391m = null;
            c3931c.f13386h = null;
            c3931c.f13398t = null;
            Boolean isFromLibrary = mediaEntity.getIsFromLibrary();
            c3931c.f13399u = isFromLibrary != null ? isFromLibrary.booleanValue() : false;
            C3932d c3932d = this.impressionLogger;
            if (c3932d != null) {
                c3932d.m6035h(c3931c, "0");
            }
        }
    }

    public final void onPersistentIdUpdated(MediaEntity item) {
        C19981l.m26525g(item, "item");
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

    @Override // p160Ha.InterfaceC1910a
    public void onPlayNextItemActionSwiped(MediaEntity item, int position) {
        Map<String, Integer> map = this.idsToIndex;
        if (map != null) {
            map.get(item != null ? item.getId() : null);
        }
        putBackSwipedItem(position);
        if (item != null) {
            C1629d c1629d = this.mViewCtrl;
            if (c1629d != null) {
                c1629d.m16081d0(item);
                return;
            }
            return;
        }
        InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
        if (interfaceC1911b != null) {
            interfaceC1911b.mo3208c0();
        }
    }

    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3293a) : null;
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
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3293a) : null;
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
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3293a) : null;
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
        int i10 = getAdapter().f38124l;
        isBuildingModels();
        if (position < 0 || position >= getAdapter().f38124l || isBuildingModels()) {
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

    public final void setImpressionLogger(C3932d c3932d) {
        this.impressionLogger = c3932d;
    }

    public final void setPlaybackState(C13641a state) {
        List<? extends MediaEntity> list;
        C19981l.m26525g(state, "state");
        C13641a c13641a = this.playbackState;
        this.playbackState = state;
        if (!state.m17281e(c13641a) || (list = this.mRecentlySearchedList) == null || list.isEmpty()) {
            return;
        }
        requestModelBuild();
    }

    /* JADX INFO: renamed from: com.apple.android.music.search2.RecentlySearchedEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14745b implements InterfaceC23302c {

        /* JADX INFO: renamed from: com.apple.android.music.search2.RecentlySearchedEpoxyController$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f50416a;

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
                f50416a = iArr;
            }
        }

        public C14745b() {
        }

        @Override // p881t8.InterfaceC23302c
        public final String getIdForDownloadProgress() {
            return null;
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d newState) {
            C19981l.m26525g(newState, "newState");
            String unused = RecentlySearchedEpoxyController.TAG;
            if (c23301b != null) {
                c23301b.getId();
            }
            newState.toString();
            if (c23301b != null) {
                RecentlySearchedEpoxyController recentlySearchedEpoxyController = RecentlySearchedEpoxyController.this;
                Map map = recentlySearchedEpoxyController.idsToIndex;
                MediaEntity mediaEntity = null;
                Integer num = map != null ? (Integer) map.get(c23301b.getId()) : null;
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
                    switch (a.f50416a[newState.ordinal()]) {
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
                            C19981l.m26522d(id2);
                            Long persistentId2 = mediaEntity.getPersistentId();
                            C19981l.m26522d(persistentId2);
                            C12357a.m16321q(recentlySearchedEpoxyController.getTrackDownloadProgressListener(id2, persistentId2.longValue()));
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
                            C19981l.m26522d(id3);
                            Long persistentId3 = mediaEntity.getPersistentId();
                            C19981l.m26522d(persistentId3);
                            C12357a.m16325u(recentlySearchedEpoxyController.getTrackDownloadProgressListener(id3, persistentId3.longValue()));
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
                            C19981l.m26522d(id4);
                            Long persistentId4 = mediaEntity.getPersistentId();
                            C19981l.m26522d(persistentId4);
                            C12357a.m16325u(recentlySearchedEpoxyController.getTrackDownloadProgressListener(id4, persistentId4.longValue()));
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
                            C19981l.m26522d(id5);
                            Long persistentId5 = mediaEntity.getPersistentId();
                            C19981l.m26522d(persistentId5);
                            C12357a.m16325u(recentlySearchedEpoxyController.getTrackDownloadProgressListener(id5, persistentId5.longValue()));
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

        @Override // p881t8.InterfaceC23302c
        public final boolean shouldReceiveDownloadProgress() {
            return false;
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadProgressChanged(float f10) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$8$lambda$7$lambda$4(View view) {
    }

    /* JADX INFO: renamed from: com.apple.android.music.search2.RecentlySearchedEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14746c implements InterfaceC23302c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f50417a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RecentlySearchedEpoxyController f50418b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f50419c;

        public C14746c(RecentlySearchedEpoxyController recentlySearchedEpoxyController, String str, long j10) {
            this.f50417a = str;
            this.f50418b = recentlySearchedEpoxyController;
            this.f50419c = j10;
        }

        @Override // p881t8.InterfaceC23302c
        public final String getIdForDownloadProgress() {
            return String.valueOf(this.f50419c);
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadProgressChanged(float f10) {
            String unused = RecentlySearchedEpoxyController.TAG;
            RecentlySearchedEpoxyController recentlySearchedEpoxyController = this.f50418b;
            Map map = recentlySearchedEpoxyController.idsToIndex;
            MediaEntity mediaEntity = null;
            Integer num = map != null ? (Integer) map.get(this.f50417a) : null;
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

        @Override // p881t8.InterfaceC23302c
        public final boolean shouldReceiveDownloadProgress() {
            return true;
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d) {
        }
    }
}
