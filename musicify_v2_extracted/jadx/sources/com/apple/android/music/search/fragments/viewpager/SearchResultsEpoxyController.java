package com.apple.android.music.search.fragments.viewpager;

import H.C1151a;
import android.view.View;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.J;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.mediaapi.models.internals.Snippet;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u0093\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0002\u0094\u0001B3\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000b¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010!J\u0015\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\u0018J\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010!J\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010!J\u000f\u0010'\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b)\u0010(J#\u0010+\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b+\u0010,J9\u00104\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-2\n\u00100\u001a\u0006\u0012\u0002\b\u00030/2\u0006\u00102\u001a\u0002012\f\u00103\u001a\b\u0012\u0002\b\u0003\u0018\u00010/H\u0014¢\u0006\u0004\b4\u00105J#\u00107\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-2\n\u00106\u001a\u0006\u0012\u0002\b\u00030/H\u0014¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u000209H\u0014¢\u0006\u0004\b;\u0010<J\u0015\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u0015\u0010C\u001a\u00020\u00132\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u0015\u0010F\u001a\u00020\u00132\u0006\u0010B\u001a\u00020E¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020\u00132\u0006\u0010B\u001a\u00020H¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u00020\u00132\u0006\u0010B\u001a\u00020K¢\u0006\u0004\bL\u0010MJ!\u0010O\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bO\u0010PJ!\u0010Q\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bQ\u0010PJ!\u0010R\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bR\u0010PJ!\u0010S\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bS\u0010PJ!\u0010T\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bT\u0010PJ\u000f\u0010U\u001a\u000201H\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020=H\u0002¢\u0006\u0004\bW\u0010XJ\u001f\u0010]\u001a\u00020\\2\u0006\u0010Y\u001a\u00020\u00112\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b]\u0010^J!\u0010`\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u0010_\u001a\u000201H\u0002¢\u0006\u0004\b`\u0010PJ\u0017\u0010a\u001a\u00020\u00132\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\ba\u0010bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010cR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010eR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010gR\u0018\u0010h\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0018\u0010q\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010s\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010\"\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010fR\u0018\u0010u\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010rR\u0016\u0010\u0016\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010fR\u0016\u0010v\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010tR\u0016\u0010 \u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010fR$\u0010x\u001a\u0004\u0018\u00010w8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R%\u0010~\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010r\u001a\u0004\b\u007f\u0010(\"\u0005\b\u0080\u0001\u0010\u0015R8\u0010\u0082\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u000201\u0018\u00010\u0081\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R(\u0010\u0088\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0083\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008b\u0001\u001a\u00020\\8\u0006¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R5\u0010\u0091\u0001\u001a \u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\\0\u008f\u0001j\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\\`\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001¨\u0006\u0095\u0001"}, d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "Lcom/apple/android/music/common/U0;", "LHa/a;", "LHa/b;", "mSearchItemClickListener", "LHa/c;", "mSearchPlaylistEditListener", "LGa/a;", "mViewCtrl", "", "mIsLibrarySearchResult", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(LHa/b;LHa/c;LGa/a;ZLandroidx/lifecycle/C;)V", "", "currentSearchingTerm", "", "setCurrentSearchingTerm", "(Ljava/lang/String;)V", "isAddMusicMode", "setAddMusicMode", "(Z)V", "Lcom/apple/android/music/player/a;", "state", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "appSearchResultsResponse", "addSocialItems", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V", "isFirstLoad", "()Z", "isSocialItemsAdded", "firstLoad", "setFirstLoad", "hasResults", "hasMoreItems", "getNextPageUrl", "()Ljava/lang/String;", "getCurrentPageUrl", "viewState", "buildModels", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/common/U0;)V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "model", "onModelUnbound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "onPersistentIdUpdated", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "e", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", LookupType.ITEM, "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "itemsCount", "()I", "isItemTitleNull", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "trackId", "", "trackPid", "Lt8/c;", "getTrackDownloadProgressListener", "(Ljava/lang/String;J)Lt8/c;", "uiItemPosition", "onSwipeAction", "putBackSwipedItem", "(I)V", "LHa/b;", "LHa/c;", "LGa/a;", "Z", "Landroidx/lifecycle/C;", "mAppSearchResultsResponse", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "Lz9/f;", "mSearchSectionType", "Lz9/f;", "getMSearchSectionType", "()Lz9/f;", "setMSearchSectionType", "(Lz9/f;)V", "nextPageUrl", "Ljava/lang/String;", "socialItemsLimit", "I", "mCurrentlySearchingTerm", "socialItemOffset", "LN8/d;", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "mParentId", "getMParentId", "setMParentId", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "idsVisible", "playbackState", "Lcom/apple/android/music/player/a;", "containerDownloadProgressListener", "Lt8/c;", "getContainerDownloadProgressListener", "()Lt8/c;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "trackProgressListenerMap", "Ljava/util/HashMap;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchResultsEpoxyController extends Typed2EpoxyController<SearchResultsResponse.SearchSectionResultResponse, U0> implements Ha.a {
    public static final int $stable = 8;
    private static final int SEARCH_RESULTS_LIMIT = 38;
    private static final int SOCIAL_ITEMS_LIMIT = 100;
    private static final String TAG = "SearchResultsEpoxyController";
    private final p398t8.c containerDownloadProgressListener;
    private Map<String, Integer> idsToIndex;
    private Map<String, Boolean> idsVisible;
    private N8.d impressionLogger;
    private boolean isAddMusicMode;
    private boolean isFirstLoad;
    private boolean isSocialItemsAdded;
    private SearchResultsResponse.SearchSectionResultResponse mAppSearchResultsResponse;
    private String mCurrentlySearchingTerm;
    private final boolean mIsLibrarySearchResult;
    private String mParentId;
    private final Ha.b mSearchItemClickListener;
    private final Ha.c mSearchPlaylistEditListener;
    public p515z9.f mSearchSectionType;
    private final Ga.a mViewCtrl;
    private String nextPageUrl;
    private C3882a playbackState;
    private int socialItemOffset;
    private int socialItemsLimit;
    private final HashMap<String, p398t8.c> trackProgressListenerMap;
    private final androidx.lifecycle.C viewLifecycleOwner;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f48971b;

        static {
            int[] iArr = new int[U0.values().length];
            try {
                iArr[U0.CACHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U0.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f48970a = iArr;
            int[] iArr2 = new int[p515z9.f.values().length];
            try {
                iArr2[p515z9.f.TOP_RESULTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            f48971b = iArr2;
        }
    }

    public SearchResultsEpoxyController(Ha.b bVar, Ha.c cVar, Ga.a mViewCtrl, boolean z10, androidx.lifecycle.C viewLifecycleOwner) {
        kotlin.jvm.internal.l.g(mViewCtrl, "mViewCtrl");
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mSearchItemClickListener = bVar;
        this.mSearchPlaylistEditListener = cVar;
        this.mViewCtrl = mViewCtrl;
        this.mIsLibrarySearchResult = z10;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.socialItemOffset = 5;
        this.isFirstLoad = true;
        this.idsToIndex = new LinkedHashMap();
        this.idsVisible = new LinkedHashMap();
        this.playbackState = C3882a.f46318g;
        this.containerDownloadProgressListener = new c();
        this.trackProgressListenerMap = new HashMap<>(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$17(final MediaEntity mediaEntity, final SearchResultsEpoxyController searchResultsEpoxyController, Fa.n nVar, Fa.c cVar, final int i10) {
        cVar.n().setOnClickListener(new C());
        cVar.d().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.search.fragments.viewpager.D
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                SearchResultsEpoxyController.buildModels$lambda$18$lambda$17$lambda$15(mediaEntity, searchResultsEpoxyController, i10, compoundButton, z10);
            }
        });
        cVar.i().setOnClickListener(new E(searchResultsEpoxyController, mediaEntity, i10, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$17$lambda$15(MediaEntity mediaEntity, SearchResultsEpoxyController searchResultsEpoxyController, int i10, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        if (z10) {
            Ha.c cVar = searchResultsEpoxyController.mSearchPlaylistEditListener;
            if (cVar != null) {
                cVar.C0(mediaEntity, i10);
                return;
            }
            return;
        }
        Ha.c cVar2 = searchResultsEpoxyController.mSearchPlaylistEditListener;
        if (cVar2 != null) {
            cVar2.U0(mediaEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$17$lambda$16(SearchResultsEpoxyController searchResultsEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        Ga.a aVar = searchResultsEpoxyController.mViewCtrl;
        kotlin.jvm.internal.l.d(view);
        aVar.q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$9(final MediaEntity mediaEntity, final SearchResultsEpoxyController searchResultsEpoxyController, Fa.g gVar, Fa.c cVar, final int i10) {
        cVar.n().setOnClickListener(new w(0));
        cVar.d().setOnCheckedChangeListener(new x(i10, mediaEntity, searchResultsEpoxyController));
        cVar.i().setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search.fragments.viewpager.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchResultsEpoxyController.buildModels$lambda$18$lambda$9$lambda$8(searchResultsEpoxyController, mediaEntity, i10, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$9$lambda$7(MediaEntity mediaEntity, SearchResultsEpoxyController searchResultsEpoxyController, int i10, CompoundButton compoundButton, boolean z10) {
        kotlin.jvm.internal.l.g(compoundButton, "<unused var>");
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        if (z10) {
            Ha.c cVar = searchResultsEpoxyController.mSearchPlaylistEditListener;
            if (cVar != null) {
                cVar.C0(mediaEntity, i10);
                return;
            }
            return;
        }
        Ha.c cVar2 = searchResultsEpoxyController.mSearchPlaylistEditListener;
        if (cVar2 != null) {
            cVar2.U0(mediaEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$9$lambda$8(SearchResultsEpoxyController searchResultsEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        Ga.a aVar = searchResultsEpoxyController.mViewCtrl;
        kotlin.jvm.internal.l.d(view);
        aVar.q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p398t8.c getTrackDownloadProgressListener(String trackId, long trackPid) {
        if (this.trackProgressListenerMap.containsKey(trackId)) {
            p398t8.c cVar = this.trackProgressListenerMap.get(trackId);
            kotlin.jvm.internal.l.d(cVar);
            return cVar;
        }
        d dVar = new d(this, trackId, trackPid);
        this.trackProgressListenerMap.put(trackId, dVar);
        return dVar;
    }

    private final boolean isItemTitleNull(MediaEntity item) {
        EditorialNotes editorialNotes;
        if (item.getContentType() != 15 && item.getTitle() == null) {
            return true;
        }
        if (item.getContentType() != 15) {
            return false;
        }
        Attributes attributes = item.getAttributes();
        return ((attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null) ? null : editorialNotes.getName()) == null;
    }

    private final int itemsCount() {
        List<MediaEntity> data;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.mAppSearchResultsResponse;
        if (searchSectionResultResponse == null || (data = searchSectionResultResponse.getData()) == null) {
            return 0;
        }
        return data.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$19(AbstractC3245w abstractC3245w, SearchResultsEpoxyController searchResultsEpoxyController, int i10, View view) {
        if (abstractC3245w instanceof Fa.n) {
            Ga.a aVar = searchResultsEpoxyController.mViewCtrl;
            MediaEntity mediaEntity = ((Fa.n) abstractC3245w).f4200x;
            kotlin.jvm.internal.l.d(view);
            aVar.j(mediaEntity, view, i10, null);
        }
        if (abstractC3245w instanceof Fa.g) {
            MediaEntity mediaEntity2 = ((Fa.g) abstractC3245w).f4171x;
            mediaEntity2.setFromLibrary(Boolean.valueOf(searchResultsEpoxyController.mIsLibrarySearchResult));
            Ha.b bVar = searchResultsEpoxyController.mSearchItemClickListener;
            if (bVar != null) {
                bVar.o(mediaEntity2);
            }
            Ga.a aVar2 = searchResultsEpoxyController.mViewCtrl;
            kotlin.jvm.internal.l.d(view);
            aVar2.j(mediaEntity2, view, i10, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onModelBound$lambda$21(AbstractC3245w abstractC3245w, SearchResultsEpoxyController searchResultsEpoxyController, int i10, View view) {
        if (abstractC3245w instanceof Fa.n) {
            Ga.a aVar = searchResultsEpoxyController.mViewCtrl;
            MediaEntity mediaEntity = ((Fa.n) abstractC3245w).f4200x;
            kotlin.jvm.internal.l.d(view);
            aVar.q(mediaEntity, view, i10, null);
        }
        if (!(abstractC3245w instanceof Fa.g)) {
            return true;
        }
        MediaEntity mediaEntity2 = ((Fa.g) abstractC3245w).f4171x;
        Ga.a aVar2 = searchResultsEpoxyController.mViewCtrl;
        kotlin.jvm.internal.l.d(view);
        aVar2.q(mediaEntity2, view, i10, null);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    private final void onSwipeAction(MediaEntity item, int uiItemPosition) {
        Integer num;
        MediaEntity mediaEntity;
        LibraryAttributes libraryAttributes;
        List<MediaEntity> data;
        if (item != null) {
            item.getTitle();
        }
        if (item != null) {
            item.getId();
        }
        Map<String, Integer> map = this.idsToIndex;
        if (map != null) {
            num = map.get(item != null ? item.getId() : null);
        } else {
            num = null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.mAppSearchResultsResponse;
            if (searchSectionResultResponse == null || (data = searchSectionResultResponse.getData()) == null) {
                mediaEntity = null;
            } else {
                mediaEntity = data.get(iIntValue);
            }
        } else {
            mediaEntity = null;
        }
        putBackSwipedItem(uiItemPosition);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            Ha.b bVar = this.mSearchItemClickListener;
            if (bVar != null) {
                bVar.c0();
                return;
            }
            return;
        }
        Ga.a aVar = this.mViewCtrl;
        aVar.getClass();
        if ((mediaEntity == null || (libraryAttributes = mediaEntity.getLibraryAttributes()) == null) ? false : libraryAttributes.getInMyLibrary()) {
            com.apple.android.music.metrics.b.O(aVar.K(), mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
            BaseActivity baseActivityK = aVar.K();
            kotlin.jvm.internal.l.f(baseActivityK, "getContext(...)");
            CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null;
            kotlin.jvm.internal.l.e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem");
            com.apple.android.music.download.controller.a.d(baseActivityK, (BaseContentItem) collectionItemView, false, 28);
        } else {
            aVar.w0(mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
        }
        if (item != null) {
            F.a.n(mediaEntity, item.getContentType());
        }
        setData(this.mAppSearchResultsResponse, U0.CACHED);
    }

    private final void putBackSwipedItem(int position) {
        int i10 = getAdapter().l;
        isBuildingModels();
        hasPendingModelBuild();
        if (position < 0 || position >= getAdapter().l || isBuildingModels() || hasPendingModelBuild()) {
            return;
        }
        notifyModelChanged(position);
    }

    public final void addSocialItems(SearchResultsResponse.SearchSectionResultResponse appSearchResultsResponse) {
        if (appSearchResultsResponse == null) {
            return;
        }
        this.isSocialItemsAdded = true;
        BagConfig bagConfigB = C1151a.b();
        int searchSocialResultLimit = 100;
        if (bagConfigB != null && bagConfigB.getSearchSocialResultLimit() > 0) {
            searchSocialResultLimit = bagConfigB.getSearchSocialResultLimit();
        }
        this.socialItemsLimit = searchSocialResultLimit;
        setData(appSearchResultsResponse, U0.SUCCESS);
    }

    public final p398t8.c getContainerDownloadProgressListener() {
        return this.containerDownloadProgressListener;
    }

    public final String getCurrentPageUrl() {
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.mAppSearchResultsResponse;
        if (searchSectionResultResponse != null) {
            return searchSectionResultResponse.getHref();
        }
        return null;
    }

    public final Map<String, Integer> getIdsToIndex() {
        return this.idsToIndex;
    }

    public final N8.d getImpressionLogger() {
        return this.impressionLogger;
    }

    public final String getMParentId() {
        return this.mParentId;
    }

    public final p515z9.f getMSearchSectionType() {
        p515z9.f fVar = this.mSearchSectionType;
        if (fVar != null) {
            return fVar;
        }
        kotlin.jvm.internal.l.m("mSearchSectionType");
        throw null;
    }

    public final String getNextPageUrl() {
        return this.nextPageUrl;
    }

    public final boolean hasMoreItems() {
        BagConfig bagConfigB = C1151a.b();
        int searchResultsLimit = (bagConfigB == null || bagConfigB.getSearchResultsLimit() <= 0) ? 38 : bagConfigB.getSearchResultsLimit();
        String str = this.nextPageUrl;
        return (str == null || str == null || str.length() == 0 || itemsCount() >= (searchResultsLimit + this.socialItemsLimit) + this.socialItemOffset) ? false : true;
    }

    public final boolean hasResults() {
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.mAppSearchResultsResponse;
        List<MediaEntity> data = searchSectionResultResponse != null ? searchSectionResultResponse.getData() : null;
        return !(data == null || data.isEmpty());
    }

    /* JADX INFO: renamed from: isFirstLoad, reason: from getter */
    public final boolean getIsFirstLoad() {
        return this.isFirstLoad;
    }

    /* JADX INFO: renamed from: isSocialItemsAdded, reason: from getter */
    public final boolean getIsSocialItemsAdded() {
        return this.isSocialItemsAdded;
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
        Ha.b bVar;
        List<MediaEntity> data;
        kotlin.jvm.internal.l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3287a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.mAppSearchResultsResponse;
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
            Ga.a aVar = this.mViewCtrl;
            boolean z10 = aVar.f41691H;
            if (item != null) {
                aVar.v0(item.toCollectionItemView(null, false), z10);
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
    public void onModelBound(J holder, AbstractC3245w<?> boundModel, int position, AbstractC3245w<?> previouslyBoundModel) {
        String strA;
        String title;
        String text;
        Meta meta;
        List<Snippet> snippets;
        Snippet snippet;
        String text2;
        String title2;
        Meta meta2;
        List<Snippet> snippets2;
        String id2;
        Map<String, Boolean> map;
        kotlin.jvm.internal.l.g(holder, "holder");
        kotlin.jvm.internal.l.g(boundModel, "boundModel");
        int i10 = 0;
        z zVar = new z(position, i10, boundModel, this);
        View view = holder.f33215a;
        view.setOnClickListener(zVar);
        view.setOnLongClickListener(new A(position, i10, boundModel, this));
        MediaEntity mediaEntity = boundModel instanceof Fa.n ? ((Fa.n) boundModel).f4200x : null;
        if (boundModel instanceof Fa.g) {
            mediaEntity = ((Fa.g) boundModel).f4171x;
        }
        if (mediaEntity != null && (id2 = mediaEntity.getId()) != null && (map = this.idsVisible) != null) {
            map.put(id2, Boolean.TRUE);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        String id3 = mediaEntity != null ? mediaEntity.getId() : null;
        if (this.mIsLibrarySearchResult) {
            strA = "libraryItem";
            title = strA;
            text = title;
        } else {
            Integer numValueOf = mediaEntity != null ? Integer.valueOf(mediaEntity.getContentType()) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                N8.c.Companion.getClass();
                strA = N8.c.C0128c.a(iIntValue);
            } else {
                strA = null;
            }
            title = mediaEntity != null ? mediaEntity.getTitle() : null;
            if (mediaEntity == null || (meta = mediaEntity.getMeta()) == null || (snippets = meta.getSnippets()) == null || (snippet = (Snippet) p042bi.v.d0(snippets)) == null || (text = snippet.getText()) == null) {
                text = "";
            }
        }
        HashMap map2 = new HashMap();
        MediaEntity mediaEntity2 = mediaEntity;
        if (this.mIsLibrarySearchResult) {
            map2.put("lyricSnippet", "libraryItem");
            map2.put("name", "libraryItem");
            map2.put("artistName", "libraryItem");
            N8.c.Companion.getClass();
            if (N8.c.C0128c.c(mediaEntity2)) {
                map2.put("playType", "libraryItem");
            }
        } else {
            Snippet snippet2 = (mediaEntity2 == null || (meta2 = mediaEntity2.getMeta()) == null || (snippets2 = meta2.getSnippets()) == null) ? null : (Snippet) p042bi.v.e0(0, snippets2);
            if (snippet2 == null || (text2 = snippet2.getText()) == null) {
                text2 = "";
            }
            map2.put("lyricSnippet", text2);
            if (mediaEntity2 == null || (title2 = mediaEntity2.getTitle()) == null) {
                title2 = "";
            }
            map2.put("name", title2);
            N8.c.Companion.getClass();
            String strB = N8.c.C0128c.b(mediaEntity2);
            if (strB == null) {
                strB = "";
            }
            map2.put("artistName", strB);
            if (N8.c.C0128c.c(mediaEntity2)) {
                map2.put("playType", "trackSelection");
            }
        }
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
        cVar.f13227q = text;
        cVar.f13228r = false;
        cVar.f13229s = false;
        cVar.l = null;
        cVar.f13223m = null;
        cVar.f13219h = null;
        cVar.f13230t = null;
        cVar.f13231u = this.mIsLibrarySearchResult;
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.h(cVar, this.mParentId);
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onModelUnbound(J holder, AbstractC3245w<?> model) {
        String id2;
        Map<String, Boolean> map;
        kotlin.jvm.internal.l.g(holder, "holder");
        kotlin.jvm.internal.l.g(model, "model");
        MediaEntity mediaEntity = model instanceof Fa.n ? ((Fa.n) model).f4200x : null;
        if (model instanceof Fa.g) {
            mediaEntity = ((Fa.g) model).f4171x;
        }
        if (mediaEntity != null && (id2 = mediaEntity.getId()) != null && (map = this.idsVisible) != null) {
            map.remove(id2);
        }
        holder.f33215a.setOnClickListener(null);
        super.onModelUnbound(holder, model);
    }

    public final void onPersistentIdUpdated(MediaEntity mediaEntity) {
        List<MediaEntity> data;
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity2 = null;
        Integer num = map != null ? map.get(mediaEntity.getId()) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.mAppSearchResultsResponse;
            if (searchSectionResultResponse != null && (data = searchSectionResultResponse.getData()) != null) {
                mediaEntity2 = data.get(iIntValue);
            }
        }
        if (mediaEntity2 != null) {
            LibraryAttributes libraryAttributes = mediaEntity2.getLibraryAttributes();
            if (libraryAttributes == null) {
                Long persistentId = mediaEntity2.getPersistentId();
                libraryAttributes = new ItemLibraryAttributes(persistentId != null ? persistentId.longValue() : 0L);
            }
            Long persistentId2 = mediaEntity2.getPersistentId();
            if (persistentId2 != null) {
                libraryAttributes.setPersistentId(persistentId2.longValue());
            }
            libraryAttributes.setInMyLibrary(true);
            libraryAttributes.setActionButtonState(1);
            mediaEntity2.setLibraryAttributes(libraryAttributes);
            setData(this.mAppSearchResultsResponse, U0.CACHED);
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
        if (item != null) {
            item.getPersistentId();
        }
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

    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        List<MediaEntity> data;
        kotlin.jvm.internal.l.g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3287a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.mAppSearchResultsResponse;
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
            setData(this.mAppSearchResultsResponse, U0.CACHED);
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
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.mAppSearchResultsResponse;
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
            setData(this.mAppSearchResultsResponse, U0.CACHED);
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
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.mAppSearchResultsResponse;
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
            setData(this.mAppSearchResultsResponse, U0.CACHED);
        }
    }

    public final void setAddMusicMode(boolean isAddMusicMode) {
        this.isAddMusicMode = isAddMusicMode;
    }

    public final void setCurrentSearchingTerm(String currentSearchingTerm) {
        this.mCurrentlySearchingTerm = currentSearchingTerm;
    }

    public final void setFirstLoad(boolean firstLoad) {
        this.isFirstLoad = firstLoad;
    }

    public final void setIdsToIndex(Map<String, Integer> map) {
        this.idsToIndex = map;
    }

    public final void setImpressionLogger(N8.d dVar) {
        this.impressionLogger = dVar;
    }

    public final void setMParentId(String str) {
        this.mParentId = str;
    }

    public final void setMSearchSectionType(p515z9.f fVar) {
        kotlin.jvm.internal.l.g(fVar, "<set-?>");
        this.mSearchSectionType = fVar;
    }

    public final void setPlaybackState(C3882a state) {
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse;
        kotlin.jvm.internal.l.g(state, "state");
        C3882a c3882a = this.playbackState;
        this.playbackState = state;
        if (!state.e(c3882a) || (searchSectionResultResponse = this.mAppSearchResultsResponse) == null) {
            return;
        }
        setData(searchSectionResultResponse, U0.CACHED);
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public void buildModels(SearchResultsResponse.SearchSectionResultResponse appSearchResultsResponse, U0 viewState) {
        Float downloadProgress;
        Boolean boolIsItemInSession;
        Float downloadProgress2;
        List<Snippet> snippets;
        Snippet snippet;
        Boolean boolIsItemInSession2;
        Map<String, Integer> map;
        List<MediaEntity> data;
        List<MediaEntity> data2;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse;
        List<MediaEntity> data3;
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse2 = this.mAppSearchResultsResponse;
        if (searchSectionResultResponse2 != null && (data3 = searchSectionResultResponse2.getData()) != null) {
            data3.size();
        }
        Objects.toString(getMSearchSectionType());
        Objects.toString(viewState);
        int i10 = viewState == null ? -1 : b.f48970a[viewState.ordinal()];
        if (i10 == 1) {
            this.mAppSearchResultsResponse = appSearchResultsResponse;
        } else {
            if (i10 != 2) {
                Objects.toString(viewState);
                return;
            }
            if (this.mAppSearchResultsResponse != null) {
                if (appSearchResultsResponse == null || (data2 = appSearchResultsResponse.getData()) == null) {
                    data2 = p042bi.x.f36258a;
                }
                if (!data2.isEmpty() && (searchSectionResultResponse = this.mAppSearchResultsResponse) != null) {
                    List<MediaEntity> data4 = searchSectionResultResponse.getData();
                    searchSectionResultResponse.setData(data4 != null ? p042bi.v.U(p042bi.v.u0(data2, data4)) : null);
                }
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse3 = this.mAppSearchResultsResponse;
                if (searchSectionResultResponse3 != null) {
                    searchSectionResultResponse3.setNext(appSearchResultsResponse != null ? appSearchResultsResponse.getNext() : null);
                }
            } else {
                this.mAppSearchResultsResponse = appSearchResultsResponse;
            }
            this.nextPageUrl = appSearchResultsResponse != null ? appSearchResultsResponse.getNext() : null;
        }
        getMSearchSectionType().getClass();
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse4 = this.mAppSearchResultsResponse;
        List<MediaEntity> data5 = searchSectionResultResponse4 != null ? searchSectionResultResponse4.getData() : null;
        if (getMSearchSectionType() == p515z9.f.TOP_RESULTS && this.isAddMusicMode) {
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse5 = this.mAppSearchResultsResponse;
            if (searchSectionResultResponse5 == null || (data = searchSectionResultResponse5.getData()) == null) {
                data5 = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : data) {
                    MediaEntity mediaEntity = (MediaEntity) obj;
                    if (mediaEntity.getContentType() == 4 || mediaEntity.getContentType() == 3 || mediaEntity.getContentType() == 1 || mediaEntity.getContentType() == 2) {
                        arrayList.add(obj);
                    }
                }
                data5 = arrayList;
            }
        }
        if (data5 != null) {
            int i11 = 0;
            for (Object obj2 : data5) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                MediaEntity mediaEntity2 = (MediaEntity) obj2;
                if ((mediaEntity2 != null ? mediaEntity2.getAttributes() : null) != null && !isItemTitleNull(mediaEntity2)) {
                    String id2 = mediaEntity2.getId();
                    if (id2 != null && (map = this.idsToIndex) != null) {
                        map.put(id2, Integer.valueOf(i11));
                    }
                    if (b.f48971b[getMSearchSectionType().ordinal()] == 1) {
                        Fa.g gVar = new Fa.g(mediaEntity2);
                        gVar.l = this.viewLifecycleOwner;
                        Ha.c cVar = this.mSearchPlaylistEditListener;
                        if (cVar != null && (boolIsItemInSession2 = cVar.isItemInSession(mediaEntity2)) != null) {
                            boolean zBooleanValue = boolIsItemInSession2.booleanValue();
                            gVar.t();
                            gVar.f4165Q = zBooleanValue;
                        }
                        Meta meta = mediaEntity2.getMeta();
                        gVar.f4169W = (meta == null || (snippets = meta.getSnippets()) == null || (snippet = (Snippet) p042bi.v.d0(snippets)) == null) ? null : snippet.getText();
                        gVar.f4168V = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity2);
                        gVar.f4163L = this.isAddMusicMode;
                        boolean zC = this.playbackState.c(mediaEntity2);
                        gVar.t();
                        gVar.f4170X = zC;
                        if (mediaEntity2.isAvailable()) {
                            Ha.c cVar2 = this.mSearchPlaylistEditListener;
                            gVar.f4164M = !(cVar2 != null ? cVar2.Y0(mediaEntity2) : false);
                            if (mediaEntity2.getLibraryAttributes() != null) {
                                com.apple.android.music.download.controller.a.f43025a.getClass();
                                int i13 = com.apple.android.music.download.controller.a.i(mediaEntity2);
                                mediaEntity2.getTitle();
                                gVar.O(i13);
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
                            if (attributes != null && (downloadProgress2 = attributes.getDownloadProgress()) != null) {
                                float fFloatValue = downloadProgress2.floatValue();
                                gVar.t();
                                gVar.f4166T = fFloatValue;
                            }
                        } else {
                            Attributes attributes2 = mediaEntity2.getAttributes();
                            if (attributes2 != null) {
                                attributes2.setDownloadProgress(Float.valueOf(0.0f));
                            }
                        }
                        androidx.car.app.m mVar = new androidx.car.app.m(mediaEntity2, this);
                        gVar.t();
                        gVar.f4173Y = mVar;
                        gVar.p(mediaEntity2.getId() + i11);
                        addInternal(gVar);
                        gVar.e(this);
                    } else {
                        Fa.n nVar = new Fa.n();
                        nVar.f4200x = mediaEntity2;
                        nVar.f4201y = mediaEntity2.getId();
                        nVar.l = this.viewLifecycleOwner;
                        nVar.f4197T = com.apple.android.music.collection.mediaapi.controller.b.c.g(mediaEntity2);
                        Ha.c cVar3 = this.mSearchPlaylistEditListener;
                        if (cVar3 != null && (boolIsItemInSession = cVar3.isItemInSession(mediaEntity2)) != null) {
                            boolean zBooleanValue2 = boolIsItemInSession.booleanValue();
                            nVar.t();
                            nVar.f4195M = zBooleanValue2;
                        }
                        nVar.f4194L = this.isAddMusicMode;
                        boolean zC2 = this.playbackState.c(mediaEntity2);
                        nVar.t();
                        nVar.f4199V = zC2;
                        if (mediaEntity2.isAvailable()) {
                            Ha.c cVar4 = this.mSearchPlaylistEditListener;
                            nVar.f4198U = !(cVar4 != null ? cVar4.Y0(mediaEntity2) : false);
                            if (mediaEntity2.getLibraryAttributes() != null) {
                                com.apple.android.music.download.controller.a.f43025a.getClass();
                                int i14 = com.apple.android.music.download.controller.a.i(mediaEntity2);
                                mediaEntity2.getTitle();
                                nVar.t();
                                nVar.f4193H = i14;
                            } else {
                                nVar.t();
                                nVar.f4193H = 0;
                            }
                        } else {
                            mediaEntity2.getTitle();
                            nVar.t();
                            nVar.f4193H = 0;
                        }
                        LibraryAttributes libraryAttributes2 = mediaEntity2.getLibraryAttributes();
                        if (libraryAttributes2 == null || !libraryAttributes2.getIsDownloaded()) {
                            Attributes attributes3 = mediaEntity2.getAttributes();
                            if (attributes3 != null && (downloadProgress = attributes3.getDownloadProgress()) != null) {
                                float fFloatValue2 = downloadProgress.floatValue();
                                nVar.t();
                                nVar.f4196Q = fFloatValue2;
                            }
                        } else {
                            Attributes attributes4 = mediaEntity2.getAttributes();
                            if (attributes4 != null) {
                                attributes4.setDownloadProgress(Float.valueOf(0.0f));
                            }
                        }
                        B b10 = new B(mediaEntity2, this);
                        nVar.t();
                        nVar.f4202W = b10;
                        nVar.p(mediaEntity2.getId() + i11);
                        addInternal(nVar);
                        nVar.e(this);
                    }
                }
                i11 = i12;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p398t8.c {

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f48973a;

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
                f48973a = iArr;
            }
        }

        public c() {
        }

        @Override // p398t8.c
        public final String getIdForDownloadProgress() {
            return null;
        }

        @Override // p398t8.c
        public final void onDownloadStateChanged(p398t8.b bVar, p398t8.d newState) {
            List<MediaEntity> data;
            kotlin.jvm.internal.l.g(newState, "newState");
            String unused = SearchResultsEpoxyController.TAG;
            if (bVar != null) {
                bVar.getId();
            }
            if (bVar != null) {
                SearchResultsEpoxyController searchResultsEpoxyController = SearchResultsEpoxyController.this;
                Map<String, Integer> idsToIndex = searchResultsEpoxyController.getIdsToIndex();
                MediaEntity mediaEntity = null;
                Integer num = idsToIndex != null ? idsToIndex.get(bVar.getId()) : null;
                if (num != null) {
                    int iIntValue = num.intValue();
                    SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = searchResultsEpoxyController.mAppSearchResultsResponse;
                    if (searchSectionResultResponse != null && (data = searchSectionResultResponse.getData()) != null) {
                        mediaEntity = data.get(iIntValue);
                    }
                }
                String unused2 = SearchResultsEpoxyController.TAG;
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
                    switch (a.f48973a[newState.ordinal()]) {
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
                                com.apple.android.music.download.controller.a.q(searchResultsEpoxyController.getTrackDownloadProgressListener(id2, persistentId2.longValue()));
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
                            p398t8.c cVar = (p398t8.c) searchResultsEpoxyController.trackProgressListenerMap.remove(bVar.getId());
                            if (cVar != null) {
                                com.apple.android.music.download.controller.a.u(cVar);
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
                            p398t8.c cVar2 = (p398t8.c) searchResultsEpoxyController.trackProgressListenerMap.remove(bVar.getId());
                            if (cVar2 != null) {
                                com.apple.android.music.download.controller.a.u(cVar2);
                            }
                            break;
                        default:
                            String unused3 = SearchResultsEpoxyController.TAG;
                            bVar.getId();
                            newState.toString();
                            break;
                    }
                    searchResultsEpoxyController.setData(searchResultsEpoxyController.mAppSearchResultsResponse, U0.CACHED);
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
    public static final void buildModels$lambda$18$lambda$17$lambda$14(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$9$lambda$6(View view) {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p398t8.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f48974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ SearchResultsEpoxyController f48975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f48976c;

        public d(SearchResultsEpoxyController searchResultsEpoxyController, String str, long j10) {
            this.f48974a = str;
            this.f48975b = searchResultsEpoxyController;
            this.f48976c = j10;
        }

        @Override // p398t8.c
        public final String getIdForDownloadProgress() {
            return String.valueOf(this.f48976c);
        }

        @Override // p398t8.c
        public final void onDownloadProgressChanged(float f10) {
            List<MediaEntity> data;
            String unused = SearchResultsEpoxyController.TAG;
            SearchResultsEpoxyController searchResultsEpoxyController = this.f48975b;
            Map<String, Integer> idsToIndex = searchResultsEpoxyController.getIdsToIndex();
            MediaEntity mediaEntity = null;
            Integer num = idsToIndex != null ? idsToIndex.get(this.f48974a) : null;
            if (num != null) {
                int iIntValue = num.intValue();
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = searchResultsEpoxyController.mAppSearchResultsResponse;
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
                searchResultsEpoxyController.setData(searchResultsEpoxyController.mAppSearchResultsResponse, U0.CACHED);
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
