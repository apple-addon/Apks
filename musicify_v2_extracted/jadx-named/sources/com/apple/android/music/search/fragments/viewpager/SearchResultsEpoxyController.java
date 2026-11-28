package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import android.widget.CompoundButton;
import androidx.car.app.C8699m;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10392J;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.download.controller.C12357a;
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
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.storeapi.model.BagConfig;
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
import p119Fa.C1379g;
import p119Fa.C1386n;
import p140Ga.C1626a;
import p150H.C1787a;
import p160Ha.InterfaceC1910a;
import p160Ha.InterfaceC1911b;
import p160Ha.InterfaceC1912c;
import p282N8.C3931c;
import p282N8.C3932d;
import p881t8.C23301b;
import p881t8.EnumC23303d;
import p881t8.InterfaceC23302c;
import p993z9.EnumC25768f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u0093\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0002\u0094\u0001B3\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000b¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010!J\u0015\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\u0018J\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010!J\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010!J\u000f\u0010'\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b)\u0010(J#\u0010+\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b+\u0010,J9\u00104\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-2\n\u00100\u001a\u0006\u0012\u0002\b\u00030/2\u0006\u00102\u001a\u0002012\f\u00103\u001a\b\u0012\u0002\b\u0003\u0018\u00010/H\u0014¢\u0006\u0004\b4\u00105J#\u00107\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-2\n\u00106\u001a\u0006\u0012\u0002\b\u00030/H\u0014¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010:\u001a\u000209H\u0014¢\u0006\u0004\b;\u0010<J\u0015\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u0015\u0010C\u001a\u00020\u00132\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u0015\u0010F\u001a\u00020\u00132\u0006\u0010B\u001a\u00020E¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020\u00132\u0006\u0010B\u001a\u00020H¢\u0006\u0004\bI\u0010JJ\u0015\u0010L\u001a\u00020\u00132\u0006\u0010B\u001a\u00020K¢\u0006\u0004\bL\u0010MJ!\u0010O\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bO\u0010PJ!\u0010Q\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bQ\u0010PJ!\u0010R\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bR\u0010PJ!\u0010S\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bS\u0010PJ!\u0010T\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\bT\u0010PJ\u000f\u0010U\u001a\u000201H\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010W\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020=H\u0002¢\u0006\u0004\bW\u0010XJ\u001f\u0010]\u001a\u00020\\2\u0006\u0010Y\u001a\u00020\u00112\u0006\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b]\u0010^J!\u0010`\u001a\u00020\u00132\b\u0010N\u001a\u0004\u0018\u00010=2\u0006\u0010_\u001a\u000201H\u0002¢\u0006\u0004\b`\u0010PJ\u0017\u0010a\u001a\u00020\u00132\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\ba\u0010bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010cR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010dR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010eR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010gR\u0018\u0010h\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0018\u0010q\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010s\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010\"\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010fR\u0018\u0010u\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010rR\u0016\u0010\u0016\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010fR\u0016\u0010v\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010tR\u0016\u0010 \u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010fR$\u0010x\u001a\u0004\u0018\u00010w8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R%\u0010~\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010r\u001a\u0004\b\u007f\u0010(\"\u0005\b\u0080\u0001\u0010\u0015R8\u0010\u0082\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u000201\u0018\u00010\u0081\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R(\u0010\u0088\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0083\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001c\u0010\u008b\u0001\u001a\u00020\\8\u0006¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R5\u0010\u0091\u0001\u001a \u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\\0\u008f\u0001j\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\\`\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001¨\u0006\u0095\u0001"}, m26487d2 = {"Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "Lcom/apple/android/music/common/U0;", "LHa/a;", "LHa/b;", "mSearchItemClickListener", "LHa/c;", "mSearchPlaylistEditListener", "LGa/a;", "mViewCtrl", "", "mIsLibrarySearchResult", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "<init>", "(LHa/b;LHa/c;LGa/a;ZLandroidx/lifecycle/C;)V", "", "currentSearchingTerm", "", "setCurrentSearchingTerm", "(Ljava/lang/String;)V", "isAddMusicMode", "setAddMusicMode", "(Z)V", "Lcom/apple/android/music/player/a;", "state", "setPlaybackState", "(Lcom/apple/android/music/player/a;)V", "appSearchResultsResponse", "addSocialItems", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V", "isFirstLoad", "()Z", "isSocialItemsAdded", "firstLoad", "setFirstLoad", "hasResults", "hasMoreItems", "getNextPageUrl", "()Ljava/lang/String;", "getCurrentPageUrl", "viewState", "buildModels", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lcom/apple/android/music/common/U0;)V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "model", "onModelUnbound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "onPersistentIdUpdated", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;", "e", "onAddToLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "onRemoveFromLibrarySuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;", "onRemoveFromLibraryFailedMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onRemoveOfflineAvailableSuccessMLEvent", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", LookupType.ITEM, "onAddToLibraryItemActionSwiped", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "onDownloadItemActionSwiped", "onDeleteFromLibraryItemActionSwiped", "onPlayNextItemActionSwiped", "onAddToQueueItemActionSwiped", "itemsCount", "()I", "isItemTitleNull", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "trackId", "", "trackPid", "Lt8/c;", "getTrackDownloadProgressListener", "(Ljava/lang/String;J)Lt8/c;", "uiItemPosition", "onSwipeAction", "putBackSwipedItem", "(I)V", "LHa/b;", "LHa/c;", "LGa/a;", "Z", "Landroidx/lifecycle/C;", "mAppSearchResultsResponse", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "Lz9/f;", "mSearchSectionType", "Lz9/f;", "getMSearchSectionType", "()Lz9/f;", "setMSearchSectionType", "(Lz9/f;)V", "nextPageUrl", "Ljava/lang/String;", "socialItemsLimit", "I", "mCurrentlySearchingTerm", "socialItemOffset", "LN8/d;", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "mParentId", "getMParentId", "setMParentId", "", "idsToIndex", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "idsVisible", "playbackState", "Lcom/apple/android/music/player/a;", "containerDownloadProgressListener", "Lt8/c;", "getContainerDownloadProgressListener", "()Lt8/c;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "trackProgressListenerMap", "Ljava/util/HashMap;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SearchResultsEpoxyController extends Typed2EpoxyController<SearchResultsResponse.SearchSectionResultResponse, EnumC11592U0> implements InterfaceC1910a {
    public static final int $stable = 8;
    private static final int SEARCH_RESULTS_LIMIT = 38;
    private static final int SOCIAL_ITEMS_LIMIT = 100;
    private static final String TAG = "SearchResultsEpoxyController";
    private final InterfaceC23302c containerDownloadProgressListener;
    private Map<String, Integer> idsToIndex;
    private Map<String, Boolean> idsVisible;
    private C3932d impressionLogger;
    private boolean isAddMusicMode;
    private boolean isFirstLoad;
    private boolean isSocialItemsAdded;
    private SearchResultsResponse.SearchSectionResultResponse mAppSearchResultsResponse;
    private String mCurrentlySearchingTerm;
    private final boolean mIsLibrarySearchResult;
    private String mParentId;
    private final InterfaceC1911b mSearchItemClickListener;
    private final InterfaceC1912c mSearchPlaylistEditListener;
    public EnumC25768f mSearchSectionType;
    private final C1626a mViewCtrl;
    private String nextPageUrl;
    private C13641a playbackState;
    private int socialItemOffset;
    private int socialItemsLimit;
    private final HashMap<String, InterfaceC23302c> trackProgressListenerMap;
    private final InterfaceC9131C viewLifecycleOwner;

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14715b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50337a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f50338b;

        static {
            int[] iArr = new int[EnumC11592U0.values().length];
            try {
                iArr[EnumC11592U0.CACHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11592U0.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f50337a = iArr;
            int[] iArr2 = new int[EnumC25768f.values().length];
            try {
                iArr2[EnumC25768f.TOP_RESULTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            f50338b = iArr2;
        }
    }

    public SearchResultsEpoxyController(InterfaceC1911b interfaceC1911b, InterfaceC1912c interfaceC1912c, C1626a mViewCtrl, boolean z10, InterfaceC9131C viewLifecycleOwner) {
        C19981l.m26525g(mViewCtrl, "mViewCtrl");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mSearchItemClickListener = interfaceC1911b;
        this.mSearchPlaylistEditListener = interfaceC1912c;
        this.mViewCtrl = mViewCtrl;
        this.mIsLibrarySearchResult = z10;
        this.viewLifecycleOwner = viewLifecycleOwner;
        this.socialItemOffset = 5;
        this.isFirstLoad = true;
        this.idsToIndex = new LinkedHashMap();
        this.idsVisible = new LinkedHashMap();
        this.playbackState = C13641a.f47589g;
        this.containerDownloadProgressListener = new C14716c();
        this.trackProgressListenerMap = new HashMap<>(10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$17(final MediaEntity mediaEntity, final SearchResultsEpoxyController searchResultsEpoxyController, C1386n c1386n, C1375c c1375c, final int i10) {
        c1375c.m2361n().setOnClickListener(new ViewOnClickListenerC14678C());
        c1375c.m2351d().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.apple.android.music.search.fragments.viewpager.D
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                SearchResultsEpoxyController.buildModels$lambda$18$lambda$17$lambda$15(mediaEntity, searchResultsEpoxyController, i10, compoundButton, z10);
            }
        });
        c1375c.m2356i().setOnClickListener(new ViewOnClickListenerC14680E(searchResultsEpoxyController, mediaEntity, i10, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$17$lambda$15(MediaEntity mediaEntity, SearchResultsEpoxyController searchResultsEpoxyController, int i10, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        if (z10) {
            InterfaceC1912c interfaceC1912c = searchResultsEpoxyController.mSearchPlaylistEditListener;
            if (interfaceC1912c != null) {
                interfaceC1912c.mo3212C0(mediaEntity, i10);
                return;
            }
            return;
        }
        InterfaceC1912c interfaceC1912c2 = searchResultsEpoxyController.mSearchPlaylistEditListener;
        if (interfaceC1912c2 != null) {
            interfaceC1912c2.mo3213U0(mediaEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$17$lambda$16(SearchResultsEpoxyController searchResultsEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        C1626a c1626a = searchResultsEpoxyController.mViewCtrl;
        C19981l.m26522d(view);
        c1626a.mo2721q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$9(final MediaEntity mediaEntity, final SearchResultsEpoxyController searchResultsEpoxyController, C1379g c1379g, C1375c c1375c, final int i10) {
        c1375c.m2361n().setOnClickListener(new ViewOnClickListenerC14740w(0));
        c1375c.m2351d().setOnCheckedChangeListener(new C14741x(i10, mediaEntity, searchResultsEpoxyController));
        c1375c.m2356i().setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search.fragments.viewpager.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchResultsEpoxyController.buildModels$lambda$18$lambda$9$lambda$8(searchResultsEpoxyController, mediaEntity, i10, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$9$lambda$7(MediaEntity mediaEntity, SearchResultsEpoxyController searchResultsEpoxyController, int i10, CompoundButton compoundButton, boolean z10) {
        C19981l.m26525g(compoundButton, "<unused var>");
        mediaEntity.getTitle();
        mediaEntity.getId();
        mediaEntity.getPersistentId();
        if (z10) {
            InterfaceC1912c interfaceC1912c = searchResultsEpoxyController.mSearchPlaylistEditListener;
            if (interfaceC1912c != null) {
                interfaceC1912c.mo3212C0(mediaEntity, i10);
                return;
            }
            return;
        }
        InterfaceC1912c interfaceC1912c2 = searchResultsEpoxyController.mSearchPlaylistEditListener;
        if (interfaceC1912c2 != null) {
            interfaceC1912c2.mo3213U0(mediaEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$9$lambda$8(SearchResultsEpoxyController searchResultsEpoxyController, MediaEntity mediaEntity, int i10, View view) {
        C1626a c1626a = searchResultsEpoxyController.mViewCtrl;
        C19981l.m26522d(view);
        c1626a.mo2721q(mediaEntity, view, i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC23302c getTrackDownloadProgressListener(String trackId, long trackPid) {
        if (this.trackProgressListenerMap.containsKey(trackId)) {
            InterfaceC23302c interfaceC23302c = this.trackProgressListenerMap.get(trackId);
            C19981l.m26522d(interfaceC23302c);
            return interfaceC23302c;
        }
        C14717d c14717d = new C14717d(this, trackId, trackPid);
        this.trackProgressListenerMap.put(trackId, c14717d);
        return c14717d;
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
    public static final void onModelBound$lambda$19(AbstractC10469w abstractC10469w, SearchResultsEpoxyController searchResultsEpoxyController, int i10, View view) {
        if (abstractC10469w instanceof C1386n) {
            C1626a c1626a = searchResultsEpoxyController.mViewCtrl;
            MediaEntity mediaEntity = ((C1386n) abstractC10469w).f4218x;
            C19981l.m26522d(view);
            c1626a.mo2719j(mediaEntity, view, i10, null);
        }
        if (abstractC10469w instanceof C1379g) {
            MediaEntity mediaEntity2 = ((C1379g) abstractC10469w).f4188x;
            mediaEntity2.setFromLibrary(Boolean.valueOf(searchResultsEpoxyController.mIsLibrarySearchResult));
            InterfaceC1911b interfaceC1911b = searchResultsEpoxyController.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3211o(mediaEntity2);
            }
            C1626a c1626a2 = searchResultsEpoxyController.mViewCtrl;
            C19981l.m26522d(view);
            c1626a2.mo2719j(mediaEntity2, view, i10, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onModelBound$lambda$21(AbstractC10469w abstractC10469w, SearchResultsEpoxyController searchResultsEpoxyController, int i10, View view) {
        if (abstractC10469w instanceof C1386n) {
            C1626a c1626a = searchResultsEpoxyController.mViewCtrl;
            MediaEntity mediaEntity = ((C1386n) abstractC10469w).f4218x;
            C19981l.m26522d(view);
            c1626a.mo2721q(mediaEntity, view, i10, null);
        }
        if (!(abstractC10469w instanceof C1379g)) {
            return true;
        }
        MediaEntity mediaEntity2 = ((C1379g) abstractC10469w).f4188x;
        C1626a c1626a2 = searchResultsEpoxyController.mViewCtrl;
        C19981l.m26522d(view);
        c1626a2.mo2721q(mediaEntity2, view, i10, null);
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
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            InterfaceC1911b interfaceC1911b = this.mSearchItemClickListener;
            if (interfaceC1911b != null) {
                interfaceC1911b.mo3208c0();
                return;
            }
            return;
        }
        C1626a c1626a = this.mViewCtrl;
        c1626a.getClass();
        if ((mediaEntity == null || (libraryAttributes = mediaEntity.getLibraryAttributes()) == null) ? false : libraryAttributes.getInMyLibrary()) {
            EnumC13331b.m16908O(c1626a.m16067K(), mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
            BaseActivity baseActivityM16067K = c1626a.m16067K();
            C19981l.m26524f(baseActivityM16067K, "getContext(...)");
            CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null;
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.BaseContentItem");
            C12357a.m16308d(baseActivityM16067K, (BaseContentItem) collectionItemView, false, 28);
        } else {
            c1626a.m2733w0(mediaEntity != null ? mediaEntity.toCollectionItemView(null) : null);
        }
        if (item != null) {
            C14681F.a.m18895n(mediaEntity, item.getContentType());
        }
        setData(this.mAppSearchResultsResponse, EnumC11592U0.CACHED);
    }

    private final void putBackSwipedItem(int position) {
        int i10 = getAdapter().f38124l;
        isBuildingModels();
        hasPendingModelBuild();
        if (position < 0 || position >= getAdapter().f38124l || isBuildingModels() || hasPendingModelBuild()) {
            return;
        }
        notifyModelChanged(position);
    }

    public final void addSocialItems(SearchResultsResponse.SearchSectionResultResponse appSearchResultsResponse) {
        if (appSearchResultsResponse == null) {
            return;
        }
        this.isSocialItemsAdded = true;
        BagConfig bagConfigM3016b = C1787a.m3016b();
        int searchSocialResultLimit = 100;
        if (bagConfigM3016b != null && bagConfigM3016b.getSearchSocialResultLimit() > 0) {
            searchSocialResultLimit = bagConfigM3016b.getSearchSocialResultLimit();
        }
        this.socialItemsLimit = searchSocialResultLimit;
        setData(appSearchResultsResponse, EnumC11592U0.SUCCESS);
    }

    public final InterfaceC23302c getContainerDownloadProgressListener() {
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

    public final C3932d getImpressionLogger() {
        return this.impressionLogger;
    }

    public final String getMParentId() {
        return this.mParentId;
    }

    public final EnumC25768f getMSearchSectionType() {
        EnumC25768f enumC25768f = this.mSearchSectionType;
        if (enumC25768f != null) {
            return enumC25768f;
        }
        C19981l.m26531m("mSearchSectionType");
        throw null;
    }

    public final String getNextPageUrl() {
        return this.nextPageUrl;
    }

    public final boolean hasMoreItems() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        int searchResultsLimit = (bagConfigM3016b == null || bagConfigM3016b.getSearchResultsLimit() <= 0) ? 38 : bagConfigM3016b.getSearchResultsLimit();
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
        InterfaceC1911b interfaceC1911b;
        List<MediaEntity> data;
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3293a) : null;
        if (num != null) {
            int iIntValue = num.intValue();
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.mAppSearchResultsResponse;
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
            C1626a c1626a = this.mViewCtrl;
            boolean z10 = c1626a.f42884H;
            if (item != null) {
                c1626a.m16092v0(item.toCollectionItemView(null, false), z10);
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
    public void onModelBound(C10392J holder, AbstractC10469w<?> boundModel, int position, AbstractC10469w<?> previouslyBoundModel) {
        String strM6024a;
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
        C19981l.m26525g(holder, "holder");
        C19981l.m26525g(boundModel, "boundModel");
        int i10 = 0;
        ViewOnClickListenerC14743z viewOnClickListenerC14743z = new ViewOnClickListenerC14743z(position, i10, boundModel, this);
        View view = holder.f33718a;
        view.setOnClickListener(viewOnClickListenerC14743z);
        view.setOnLongClickListener(new ViewOnLongClickListenerC14676A(position, i10, boundModel, this));
        MediaEntity mediaEntity = boundModel instanceof C1386n ? ((C1386n) boundModel).f4218x : null;
        if (boundModel instanceof C1379g) {
            mediaEntity = ((C1379g) boundModel).f4188x;
        }
        if (mediaEntity != null && (id2 = mediaEntity.getId()) != null && (map = this.idsVisible) != null) {
            map.put(id2, Boolean.TRUE);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(1);
        String id3 = mediaEntity != null ? mediaEntity.getId() : null;
        if (this.mIsLibrarySearchResult) {
            strM6024a = "libraryItem";
            title = strM6024a;
            text = title;
        } else {
            Integer numValueOf = mediaEntity != null ? Integer.valueOf(mediaEntity.getContentType()) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                C3931c.Companion.getClass();
                strM6024a = C3931c.c.m6024a(iIntValue);
            } else {
                strM6024a = null;
            }
            title = mediaEntity != null ? mediaEntity.getTitle() : null;
            if (mediaEntity == null || (meta = mediaEntity.getMeta()) == null || (snippets = meta.getSnippets()) == null || (snippet = (Snippet) C10083v.m14448d0(snippets)) == null || (text = snippet.getText()) == null) {
                text = "";
            }
        }
        HashMap map2 = new HashMap();
        MediaEntity mediaEntity2 = mediaEntity;
        if (this.mIsLibrarySearchResult) {
            map2.put("lyricSnippet", "libraryItem");
            map2.put("name", "libraryItem");
            map2.put("artistName", "libraryItem");
            C3931c.Companion.getClass();
            if (C3931c.c.m6026c(mediaEntity2)) {
                map2.put("playType", "libraryItem");
            }
        } else {
            Snippet snippet2 = (mediaEntity2 == null || (meta2 = mediaEntity2.getMeta()) == null || (snippets2 = meta2.getSnippets()) == null) ? null : (Snippet) C10083v.m14449e0(0, snippets2);
            if (snippet2 == null || (text2 = snippet2.getText()) == null) {
                text2 = "";
            }
            map2.put("lyricSnippet", text2);
            if (mediaEntity2 == null || (title2 = mediaEntity2.getTitle()) == null) {
                title2 = "";
            }
            map2.put("name", title2);
            C3931c.Companion.getClass();
            String strM6025b = C3931c.c.m6025b(mediaEntity2);
            if (strM6025b == null) {
                strM6025b = "";
            }
            map2.put("artistName", strM6025b);
            if (C3931c.c.m6026c(mediaEntity2)) {
                map2.put("playType", "trackSelection");
            }
        }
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
        c3931c.f13395q = text;
        c3931c.f13396r = false;
        c3931c.f13397s = false;
        c3931c.f13390l = null;
        c3931c.f13391m = null;
        c3931c.f13386h = null;
        c3931c.f13398t = null;
        c3931c.f13399u = this.mIsLibrarySearchResult;
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6035h(c3931c, this.mParentId);
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onModelUnbound(C10392J holder, AbstractC10469w<?> model) {
        String id2;
        Map<String, Boolean> map;
        C19981l.m26525g(holder, "holder");
        C19981l.m26525g(model, "model");
        MediaEntity mediaEntity = model instanceof C1386n ? ((C1386n) model).f4218x : null;
        if (model instanceof C1379g) {
            mediaEntity = ((C1379g) model).f4188x;
        }
        if (mediaEntity != null && (id2 = mediaEntity.getId()) != null && (map = this.idsVisible) != null) {
            map.remove(id2);
        }
        holder.f33718a.setOnClickListener(null);
        super.onModelUnbound(holder, model);
    }

    public final void onPersistentIdUpdated(MediaEntity mediaEntity) {
        List<MediaEntity> data;
        C19981l.m26525g(mediaEntity, "mediaEntity");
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
            setData(this.mAppSearchResultsResponse, EnumC11592U0.CACHED);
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
        if (item != null) {
            item.getPersistentId();
        }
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

    public final void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        List<MediaEntity> data;
        C19981l.m26525g(e10, "e");
        Map<String, Integer> map = this.idsToIndex;
        MediaEntity mediaEntity = null;
        Integer num = map != null ? map.get(e10.f3293a) : null;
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
                long j10 = e10.f3294b;
                if (j10 != 0) {
                    mediaEntity.setPersistentId(j10);
                }
            }
            LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
            if (libraryAttributes3 != null) {
                libraryAttributes3.setActionButtonState(0);
            }
            setData(this.mAppSearchResultsResponse, EnumC11592U0.CACHED);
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
            setData(this.mAppSearchResultsResponse, EnumC11592U0.CACHED);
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
            setData(this.mAppSearchResultsResponse, EnumC11592U0.CACHED);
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

    public final void setImpressionLogger(C3932d c3932d) {
        this.impressionLogger = c3932d;
    }

    public final void setMParentId(String str) {
        this.mParentId = str;
    }

    public final void setMSearchSectionType(EnumC25768f enumC25768f) {
        C19981l.m26525g(enumC25768f, "<set-?>");
        this.mSearchSectionType = enumC25768f;
    }

    public final void setPlaybackState(C13641a state) {
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse;
        C19981l.m26525g(state, "state");
        C13641a c13641a = this.playbackState;
        this.playbackState = state;
        if (!state.m17281e(c13641a) || (searchSectionResultResponse = this.mAppSearchResultsResponse) == null) {
            return;
        }
        setData(searchSectionResultResponse, EnumC11592U0.CACHED);
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public void buildModels(SearchResultsResponse.SearchSectionResultResponse appSearchResultsResponse, EnumC11592U0 viewState) {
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
        int i10 = viewState == null ? -1 : C14715b.f50337a[viewState.ordinal()];
        if (i10 == 1) {
            this.mAppSearchResultsResponse = appSearchResultsResponse;
        } else {
            if (i10 != 2) {
                Objects.toString(viewState);
                return;
            }
            if (this.mAppSearchResultsResponse != null) {
                if (appSearchResultsResponse == null || (data2 = appSearchResultsResponse.getData()) == null) {
                    data2 = C10085x.f36819a;
                }
                if (!data2.isEmpty() && (searchSectionResultResponse = this.mAppSearchResultsResponse) != null) {
                    List<MediaEntity> data4 = searchSectionResultResponse.getData();
                    searchSectionResultResponse.setData(data4 != null ? C10083v.m14438U(C10083v.m14465u0(data2, data4)) : null);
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
        if (getMSearchSectionType() == EnumC25768f.TOP_RESULTS && this.isAddMusicMode) {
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
                    C10076o.m14396z();
                    throw null;
                }
                MediaEntity mediaEntity2 = (MediaEntity) obj2;
                if ((mediaEntity2 != null ? mediaEntity2.getAttributes() : null) != null && !isItemTitleNull(mediaEntity2)) {
                    String id2 = mediaEntity2.getId();
                    if (id2 != null && (map = this.idsToIndex) != null) {
                        map.put(id2, Integer.valueOf(i11));
                    }
                    if (C14715b.f50338b[getMSearchSectionType().ordinal()] == 1) {
                        C1379g c1379g = new C1379g(mediaEntity2);
                        c1379g.f37199l = this.viewLifecycleOwner;
                        InterfaceC1912c interfaceC1912c = this.mSearchPlaylistEditListener;
                        if (interfaceC1912c != null && (boolIsItemInSession2 = interfaceC1912c.isItemInSession(mediaEntity2)) != null) {
                            boolean zBooleanValue = boolIsItemInSession2.booleanValue();
                            c1379g.m14991t();
                            c1379g.f4182Q = zBooleanValue;
                        }
                        Meta meta = mediaEntity2.getMeta();
                        c1379g.f4186W = (meta == null || (snippets = meta.getSnippets()) == null || (snippet = (Snippet) C10083v.m14448d0(snippets)) == null) ? null : snippet.getText();
                        c1379g.f4185V = C10746b.c.m15436g(mediaEntity2);
                        c1379g.f4180L = this.isAddMusicMode;
                        boolean zM17279c = this.playbackState.m17279c(mediaEntity2);
                        c1379g.m14991t();
                        c1379g.f4187X = zM17279c;
                        if (mediaEntity2.isAvailable()) {
                            InterfaceC1912c interfaceC1912c2 = this.mSearchPlaylistEditListener;
                            c1379g.f4181M = !(interfaceC1912c2 != null ? interfaceC1912c2.mo3214Y0(mediaEntity2) : false);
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
                            if (attributes != null && (downloadProgress2 = attributes.getDownloadProgress()) != null) {
                                float fFloatValue = downloadProgress2.floatValue();
                                c1379g.m14991t();
                                c1379g.f4183T = fFloatValue;
                            }
                        } else {
                            Attributes attributes2 = mediaEntity2.getAttributes();
                            if (attributes2 != null) {
                                attributes2.setDownloadProgress(Float.valueOf(0.0f));
                            }
                        }
                        C8699m c8699m = new C8699m(mediaEntity2, this);
                        c1379g.m14991t();
                        c1379g.f4190Y = c8699m;
                        c1379g.m14988p(mediaEntity2.getId() + i11);
                        addInternal(c1379g);
                        c1379g.m14987e(this);
                    } else {
                        C1386n c1386n = new C1386n();
                        c1386n.f4218x = mediaEntity2;
                        c1386n.f4219y = mediaEntity2.getId();
                        c1386n.f37199l = this.viewLifecycleOwner;
                        c1386n.f4215T = C10746b.c.m15436g(mediaEntity2);
                        InterfaceC1912c interfaceC1912c3 = this.mSearchPlaylistEditListener;
                        if (interfaceC1912c3 != null && (boolIsItemInSession = interfaceC1912c3.isItemInSession(mediaEntity2)) != null) {
                            boolean zBooleanValue2 = boolIsItemInSession.booleanValue();
                            c1386n.m14991t();
                            c1386n.f4213M = zBooleanValue2;
                        }
                        c1386n.f4212L = this.isAddMusicMode;
                        boolean zM17279c2 = this.playbackState.m17279c(mediaEntity2);
                        c1386n.m14991t();
                        c1386n.f4217V = zM17279c2;
                        if (mediaEntity2.isAvailable()) {
                            InterfaceC1912c interfaceC1912c4 = this.mSearchPlaylistEditListener;
                            c1386n.f4216U = !(interfaceC1912c4 != null ? interfaceC1912c4.mo3214Y0(mediaEntity2) : false);
                            if (mediaEntity2.getLibraryAttributes() != null) {
                                C12357a.f44236a.getClass();
                                int iM16313i2 = C12357a.m16313i(mediaEntity2);
                                mediaEntity2.getTitle();
                                c1386n.m14991t();
                                c1386n.f4211H = iM16313i2;
                            } else {
                                c1386n.m14991t();
                                c1386n.f4211H = 0;
                            }
                        } else {
                            mediaEntity2.getTitle();
                            c1386n.m14991t();
                            c1386n.f4211H = 0;
                        }
                        LibraryAttributes libraryAttributes2 = mediaEntity2.getLibraryAttributes();
                        if (libraryAttributes2 == null || !libraryAttributes2.getIsDownloaded()) {
                            Attributes attributes3 = mediaEntity2.getAttributes();
                            if (attributes3 != null && (downloadProgress = attributes3.getDownloadProgress()) != null) {
                                float fFloatValue2 = downloadProgress.floatValue();
                                c1386n.m14991t();
                                c1386n.f4214Q = fFloatValue2;
                            }
                        } else {
                            Attributes attributes4 = mediaEntity2.getAttributes();
                            if (attributes4 != null) {
                                attributes4.setDownloadProgress(Float.valueOf(0.0f));
                            }
                        }
                        C14677B c14677b = new C14677B(mediaEntity2, this);
                        c1386n.m14991t();
                        c1386n.f4220W = c14677b;
                        c1386n.m14988p(mediaEntity2.getId() + i11);
                        addInternal(c1386n);
                        c1386n.m14987e(this);
                    }
                }
                i11 = i12;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14716c implements InterfaceC23302c {

        /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f50340a;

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
                f50340a = iArr;
            }
        }

        public C14716c() {
        }

        @Override // p881t8.InterfaceC23302c
        public final String getIdForDownloadProgress() {
            return null;
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadStateChanged(C23301b c23301b, EnumC23303d newState) {
            List<MediaEntity> data;
            C19981l.m26525g(newState, "newState");
            String unused = SearchResultsEpoxyController.TAG;
            if (c23301b != null) {
                c23301b.getId();
            }
            if (c23301b != null) {
                SearchResultsEpoxyController searchResultsEpoxyController = SearchResultsEpoxyController.this;
                Map<String, Integer> idsToIndex = searchResultsEpoxyController.getIdsToIndex();
                MediaEntity mediaEntity = null;
                Integer num = idsToIndex != null ? idsToIndex.get(c23301b.getId()) : null;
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
                    switch (a.f50340a[newState.ordinal()]) {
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
                                C12357a.m16321q(searchResultsEpoxyController.getTrackDownloadProgressListener(id2, persistentId2.longValue()));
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
                            InterfaceC23302c interfaceC23302c = (InterfaceC23302c) searchResultsEpoxyController.trackProgressListenerMap.remove(c23301b.getId());
                            if (interfaceC23302c != null) {
                                C12357a.m16325u(interfaceC23302c);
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
                            InterfaceC23302c interfaceC23302c2 = (InterfaceC23302c) searchResultsEpoxyController.trackProgressListenerMap.remove(c23301b.getId());
                            if (interfaceC23302c2 != null) {
                                C12357a.m16325u(interfaceC23302c2);
                            }
                            break;
                        default:
                            String unused3 = SearchResultsEpoxyController.TAG;
                            c23301b.getId();
                            newState.toString();
                            break;
                    }
                    searchResultsEpoxyController.setData(searchResultsEpoxyController.mAppSearchResultsResponse, EnumC11592U0.CACHED);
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
    public static final void buildModels$lambda$18$lambda$17$lambda$14(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$18$lambda$9$lambda$6(View view) {
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14717d implements InterfaceC23302c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f50341a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ SearchResultsEpoxyController f50342b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f50343c;

        public C14717d(SearchResultsEpoxyController searchResultsEpoxyController, String str, long j10) {
            this.f50341a = str;
            this.f50342b = searchResultsEpoxyController;
            this.f50343c = j10;
        }

        @Override // p881t8.InterfaceC23302c
        public final String getIdForDownloadProgress() {
            return String.valueOf(this.f50343c);
        }

        @Override // p881t8.InterfaceC23302c
        public final void onDownloadProgressChanged(float f10) {
            List<MediaEntity> data;
            String unused = SearchResultsEpoxyController.TAG;
            SearchResultsEpoxyController searchResultsEpoxyController = this.f50342b;
            Map<String, Integer> idsToIndex = searchResultsEpoxyController.getIdsToIndex();
            MediaEntity mediaEntity = null;
            Integer num = idsToIndex != null ? idsToIndex.get(this.f50341a) : null;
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
                searchResultsEpoxyController.setData(searchResultsEpoxyController.mAppSearchResultsResponse, EnumC11592U0.CACHED);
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
