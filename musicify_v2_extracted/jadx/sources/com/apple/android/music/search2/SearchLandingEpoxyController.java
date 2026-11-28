package com.apple.android.music.search2;

import F.C1093a;
import Fa.p;
import Gj.A;
import Gj.w;
import J4.X0;
import K.C0;
import N8.q;
import Nj.C1699g;
import Nj.Y;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.J;
import com.airbnb.epoxy.M;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C4193x0;
import com.apple.android.music.I1;
import com.apple.android.music.R;
import com.apple.android.music.Y0;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.AppleCurator;
import com.apple.android.music.mediaapi.models.Curator;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Link;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.search.fragments.viewpager.F;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.EnumC4182x;
import com.apple.android.music.utils.f1;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;
import p042bi.o;
import p042bi.v;
import p202ja.M0;
import p202ja.N0;
import p338q8.AbstractC5963jc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001Y\b\u0007\u0018\u0000 a20\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u0001:\u0001bB!\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJC\u0010\u0012\u001a\u00020\u00112\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b(\u0010'J!\u0010*\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010)H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00104\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00072\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b7\u00108J\u0019\u0010<\u001a\u00020;2\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b<\u0010=J\u001b\u0010>\u001a\u00020\u00112\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\b>\u0010?R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010@R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010AR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR*\u0010E\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010G\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010D\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010!R!\u0010P\u001a\b\u0012\u0004\u0012\u00020$0K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR.\u0010S\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010Q8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0014\u0010Z\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006c"}, d2 = {"Lcom/apple/android/music/search2/SearchLandingEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lkotlin/collections/ArrayList;", "", "", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/search2/SearchLandingViewModel;", "viewModel", "LGa/c;", "mViewCtrl", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/search2/SearchLandingViewModel;LGa/c;)V", "searchLandingItems", "idsToRecommendationId", "", "buildModels", "(Ljava/util/ArrayList;Ljava/util/Map;)V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "getItemCount", "()I", "searchUpsell", "logSearchUpsellImpressions", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "logDisplayDurationTimes", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "", "getSearchUpsellItem", "(Ljava/util/List;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/view/View;", "view", "clickField", "searchUpsellBuyOfferClick", "(Landroid/view/View;Ljava/lang/String;)V", "context", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "offer", "logClickEvent", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V", "mediaEntity", "logTitleImpression", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "Lcom/apple/android/music/model/CollectionItemView;", LookupType.ITEM, "", "isConcertHost", "(Lcom/apple/android/music/model/CollectionItemView;)Z", "logImpressions", "(Lcom/airbnb/epoxy/w;)V", "Landroid/content/Context;", "Lcom/apple/android/music/search2/SearchLandingViewModel;", "LGa/c;", "mRecommendation", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mLandingSearchItems", "Ljava/util/ArrayList;", "mSearchUpsell", "getMSearchUpsell", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setMSearchUpsell", "", "mImpressionRecyclerViews$delegate", "Lai/k;", "getMImpressionRecyclerViews", "()Ljava/util/Set;", "mImpressionRecyclerViews", "LN8/d;", "logger", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "com/apple/android/music/search2/SearchLandingEpoxyController$b", "mRecyclerViewAttachStateChangeListener", "Lcom/apple/android/music/search2/SearchLandingEpoxyController$b;", "categoriesParentId", "Ljava/lang/String;", "Lcom/airbnb/epoxy/M;", "visibilityTracker", "Lcom/airbnb/epoxy/M;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SearchLandingEpoxyController extends Typed2EpoxyController<ArrayList<MediaEntity>, Map<String, String>> {
    public static final int $stable = 8;
    public static final String LOADER_FORCE_SHOW = "force_show_loader";
    public static final String LOADER_HIDE_NO_REFRESH_DATA = "hide_loader_dont_refresh_data";
    private static final String TAG = "SearchLandingEpoxyController";
    private String categoriesParentId;
    private N8.d impressionLogger;
    private final Context mCtx;

    /* JADX INFO: renamed from: mImpressionRecyclerViews$delegate, reason: from kotlin metadata */
    private final p020ai.k mImpressionRecyclerViews;
    private ArrayList<MediaEntity> mLandingSearchItems;
    private MediaEntity mRecommendation;
    private final b mRecyclerViewAttachStateChangeListener;
    private MediaEntity mSearchUpsell;
    private final Ga.c mViewCtrl;
    private final SearchLandingViewModel viewModel;
    private final M visibilityTracker;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v9) {
            l.g(v9, "v");
            if (v9 instanceof RecyclerView) {
                SearchLandingEpoxyController searchLandingEpoxyController = SearchLandingEpoxyController.this;
                N8.d impressionLogger = searchLandingEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.a((RecyclerView) v9);
                } else {
                    searchLandingEpoxyController.getMImpressionRecyclerViews().add(v9);
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v9) {
            l.g(v9, "v");
            if (v9 instanceof RecyclerView) {
                SearchLandingEpoxyController searchLandingEpoxyController = SearchLandingEpoxyController.this;
                N8.d impressionLogger = searchLandingEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m((RecyclerView) v9);
                } else {
                    searchLandingEpoxyController.getMImpressionRecyclerViews().remove(v9);
                }
            }
        }
    }

    public SearchLandingEpoxyController(Context context, SearchLandingViewModel viewModel, Ga.c mViewCtrl) {
        l.g(viewModel, "viewModel");
        l.g(mViewCtrl, "mViewCtrl");
        this.mCtx = context;
        this.viewModel = viewModel;
        this.mViewCtrl = mViewCtrl;
        this.mImpressionRecyclerViews = p020ai.l.b(new C0(3));
        this.mRecyclerViewAttachStateChangeListener = new b();
        this.visibilityTracker = new M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$12$lambda$11(List list, SearchLandingEpoxyController searchLandingEpoxyController, Y0 y10, AbstractC3235l.a aVar) {
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                o.z();
                throw null;
            }
            MediaEntity mediaEntity = (MediaEntity) obj;
            N8.d dVar = searchLandingEpoxyController.impressionLogger;
            if (dVar != null) {
                dVar.i(mediaEntity, null);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$12$lambda$7$lambda$5(D d10, int i10, int i11, int i12, SearchLandingEpoxyController searchLandingEpoxyController, MediaEntity mediaEntity, View view, View view2) {
        searchLandingEpoxyController.mViewCtrl.j(mediaEntity, view, (i10 * i11) + d10.f62967a + i12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$12$lambda$9(List list, D d10, int i10, int i11, SearchLandingEpoxyController searchLandingEpoxyController, Y0 y10, AbstractC3235l.a aVar, int i12) {
        int i13 = 0;
        for (Object obj : list) {
            int i14 = i13 + 1;
            if (i13 < 0) {
                o.z();
                throw null;
            }
            searchLandingEpoxyController.logTitleImpression((MediaEntity) obj, (i10 * i11) + d10.f62967a + i13);
            i13 = i14;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<RecyclerView> getMImpressionRecyclerViews() {
        return (Set) this.mImpressionRecyclerViews.getValue();
    }

    private final MediaEntity getSearchUpsellItem(List<? extends MediaEntity> searchLandingItems) {
        if (searchLandingItems == null) {
            return null;
        }
        Qb.a.f15781a.getClass();
        if (Qb.a.j()) {
            return null;
        }
        for (MediaEntity mediaEntity : searchLandingItems) {
            if (mediaEntity.getType() != null && w.y(mediaEntity.getType(), Type.MARKETING_ITEMS.getType(), false)) {
                return mediaEntity;
            }
        }
        return null;
    }

    private final boolean isConcertHost(CollectionItemView item) {
        String url;
        String path;
        return item != null && item.getContentType() == 16 && (item instanceof Link) && (url = ((Link) item).getUrl()) != null && (path = Uri.parse(url).getPath()) != null && A.F(path, "concerts", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void logClickEvent(Context context, Offer offer) {
        String messageId;
        String channelPartner;
        String placement;
        String placementType;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Metrics metrics = offer.getMetrics();
        if (metrics != null && (placementType = metrics.getPlacementType()) != null) {
            linkedHashMap.put("placementType", placementType);
        }
        Metrics metrics2 = offer.getMetrics();
        if (metrics2 != null && (placement = metrics2.getPlacement()) != null) {
            linkedHashMap.put("placement", placement);
        }
        Metrics metrics3 = offer.getMetrics();
        if (metrics3 != null && (channelPartner = metrics3.getChannelPartner()) != null) {
            linkedHashMap.put("channelPartner", channelPartner);
        }
        linkedHashMap.put("upsellType", "generic");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Metrics metrics4 = offer.getMetrics();
        linkedHashMap2.put("marketingItemId", metrics4 != null ? metrics4.getMarketingItemId() : null);
        Metrics metrics5 = offer.getMetrics();
        if (metrics5 != null && (messageId = metrics5.getMessageId()) != null) {
            linkedHashMap2.put("messageId", messageId);
        }
        linkedHashMap.put("marketing", linkedHashMap2);
        if (context instanceof q) {
            q qVar = (q) context;
            String targetId = null;
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.posterItem;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.SELECT;
            Metrics metrics6 = offer.getMetrics();
            if (metrics6 != null) {
                targetId = metrics6.getTargetId();
            }
            com.apple.android.music.metrics.c.h(qVar, clickTargetType, clickActionType, targetId, null, null, null, null, null, linkedHashMap, 496);
        }
    }

    private final void logImpressions(AbstractC3245w<?> boundModel) {
        if (boundModel instanceof Fa.b) {
            logSearchUpsellImpressions(((Fa.b) boundModel).f4140k);
        }
    }

    private final void logTitleImpression(MediaEntity mediaEntity, int position) {
        N8.c.b bVar = new N8.c.b();
        bVar.f13233a = mediaEntity.getId();
        if (isConcertHost(MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null))) {
            bVar.f13234b = "Category";
        } else {
            bVar.f13234b = "SearchLandingItem";
        }
        bVar.f13236d = position;
        bVar.f13240h = F.a.b(mediaEntity);
        bVar.f13245n = mediaEntity.getRecommendationId();
        N8.c.Companion.getClass();
        bVar.f13241i = mediaEntity instanceof AppleCurator ? "Genre" : null;
        bVar.b(System.currentTimeMillis());
        N8.c cVarA = bVar.a();
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            String str = this.categoriesParentId;
            if (str == null) {
                str = "0";
            }
            dVar.h(cVarA, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set mImpressionRecyclerViews_delegate$lambda$0() {
        return new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$15(SearchLandingEpoxyController searchLandingEpoxyController, Fa.o.a aVar, int i10, View view) {
        Ga.c cVar = searchLandingEpoxyController.mViewCtrl;
        Curator curator = new Curator();
        SearchView searchView = aVar.f4204a;
        if (searchView != null) {
            cVar.j(curator, searchView, i10, null);
        } else {
            l.m("searchView");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$16(SearchLandingEpoxyController searchLandingEpoxyController, View view) {
        l.d(view);
        searchLandingEpoxyController.searchUpsellBuyOfferClick(view, "artwork");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$17(SearchLandingEpoxyController searchLandingEpoxyController, Fa.a.C0048a c0048a, View view) {
        MediaEntity mediaEntity = searchLandingEpoxyController.mSearchUpsell;
        if (mediaEntity == null) {
            return;
        }
        searchLandingEpoxyController.viewModel.setSearchNonSubscriberUpsellVisible(false);
        Ga.c cVar = searchLandingEpoxyController.mViewCtrl;
        ImageView imageView = c0048a.f4146f;
        if (imageView == null) {
            l.m("closeButton");
            throw null;
        }
        cVar.g(mediaEntity, imageView, 1);
        searchLandingEpoxyController.mSearchUpsell = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (M0.f60526a) {
            M0.f60531f = Long.valueOf(jCurrentTimeMillis);
            Unit unit = Unit.f62964a;
        }
        M0.c().h(M0.f60528c, Long.valueOf(jCurrentTimeMillis));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$18(SearchLandingEpoxyController searchLandingEpoxyController, View view) {
        l.d(view);
        searchLandingEpoxyController.searchUpsellBuyOfferClick(view, "cta");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$20(SearchLandingEpoxyController searchLandingEpoxyController, Fa.a.C0048a c0048a, View view) {
        Attributes attributes;
        Map<String, Offer> offers;
        Offer offer;
        MediaEntity mediaEntity = searchLandingEpoxyController.mSearchUpsell;
        if (mediaEntity == null || (attributes = mediaEntity.getAttributes()) == null || (offers = attributes.getOffers()) == null || (offer = offers.get(OfferKt.LINK_OFFER)) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("offerType", OfferKt.LINK_OFFER);
        bundle.putSerializable("offer", offer);
        searchLandingEpoxyController.mViewCtrl.z0(mediaEntity, c0048a.b(), bundle);
    }

    private final void searchUpsellBuyOfferClick(View view, String clickField) {
        Map<String, Offer> offers;
        Attributes attributes;
        Map<String, Offer> offers2;
        Offer offer;
        Map<String, Offer> offers3;
        Map<String, Offer> offers4;
        Offer offer2;
        MediaEntity mediaEntity = this.mSearchUpsell;
        if (mediaEntity == null) {
            return;
        }
        Attributes attributes2 = mediaEntity.getAttributes();
        if (attributes2 == null || (offers3 = attributes2.getOffers()) == null || offers3.size() != 2) {
            Attributes attributes3 = mediaEntity.getAttributes();
            if (attributes3 == null || (offers = attributes3.getOffers()) == null || offers.size() != 1 || (attributes = mediaEntity.getAttributes()) == null || (offers2 = attributes.getOffers()) == null || (offer = offers2.get(OfferKt.LINK_OFFER)) == null) {
                return;
            }
            Context context = view.getContext();
            l.f(context, "getContext(...)");
            logClickEvent(context, offer);
            Bundle bundle = new Bundle();
            bundle.putString("offerType", OfferKt.LINK_OFFER);
            bundle.putSerializable("offer", offer);
            this.mViewCtrl.z0(mediaEntity, view, bundle);
            return;
        }
        Attributes attributes4 = mediaEntity.getAttributes();
        if (attributes4 == null || (offers4 = attributes4.getOffers()) == null || (offer2 = offers4.get(OfferKt.BUY_OFFER)) == null) {
            return;
        }
        this.viewModel.getPageResponse().postValue(new T0<>(U0.LOADING, null, new Throwable(LOADER_FORCE_SHOW)));
        this.viewModel.purchaseSubscription(offer2);
        Context context2 = view.getContext();
        l.f(context2, "getContext(...)");
        logClickEvent(context2, offer2);
        Bundle bundle2 = new Bundle();
        bundle2.putString("offerType", OfferKt.BUY_OFFER);
        bundle2.putSerializable("offer", offer2);
        bundle2.putString("clickField", clickField);
        this.mViewCtrl.z0(mediaEntity, view, bundle2);
    }

    public final N8.d getImpressionLogger() {
        return this.impressionLogger;
    }

    public final int getItemCount() {
        ArrayList<MediaEntity> arrayList = this.mLandingSearchItems;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final MediaEntity getMSearchUpsell() {
        return this.mSearchUpsell;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void logDisplayDurationTimes() {
        N8.d dVar = this.impressionLogger;
        if (dVar == null) {
            return;
        }
        Iterator it = ((C1093a.C0045a) dVar.f13252a.entrySet()).iterator();
        while (true) {
            C1093a.d dVar2 = (C1093a.d) it;
            if (!dVar2.hasNext()) {
                return;
            }
            dVar2.next();
            N8.d.n((N8.c) dVar2.getValue());
        }
    }

    public final void logSearchUpsellImpressions(MediaEntity searchUpsell) {
        Metrics metrics;
        Metrics metrics2;
        Title title;
        Metrics metrics3;
        if (searchUpsell != null) {
            N8.c.b bVar = new N8.c.b();
            Meta meta = searchUpsell.getMeta();
            String offerDecisionId = null;
            bVar.f13233a = (meta == null || (metrics3 = meta.getMetrics()) == null) ? null : metrics3.getMarketingItemId();
            bVar.f13234b = "platter";
            Attributes attributes = searchUpsell.getAttributes();
            bVar.f13240h = (attributes == null || (title = attributes.getTitle()) == null) ? null : title.getStringForDisplay();
            Attributes attributes2 = searchUpsell.getAttributes();
            bVar.f13243k = attributes2 != null ? attributes2.getSubtitle() : null;
            bVar.f13236d = 0;
            bVar.f13241i = "upsell";
            bVar.b(System.currentTimeMillis());
            N8.c.d dVar = new N8.c.d();
            Meta meta2 = searchUpsell.getMeta();
            dVar.f13247a = (meta2 == null || (metrics2 = meta2.getMetrics()) == null) ? null : metrics2.getMarketingItemId();
            Meta meta3 = searchUpsell.getMeta();
            if (meta3 != null && (metrics = meta3.getMetrics()) != null) {
                offerDecisionId = metrics.getOfferDecisionId();
            }
            dVar.f13248b = offerDecisionId;
            bVar.f13238f = dVar;
            N8.c cVarA = bVar.a();
            N8.d dVar2 = this.impressionLogger;
            if (dVar2 != null) {
                dVar2.h(cVarA, "0");
            }
        }
    }

    @Override // com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        l.g(recyclerView, "recyclerView");
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.a(recyclerView);
        } else {
            getMImpressionRecyclerViews().add(recyclerView);
        }
        recyclerView.addOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        this.visibilityTracker.a(recyclerView);
    }

    @Override // com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        l.g(recyclerView, "recyclerView");
        N8.d dVar = this.impressionLogger;
        if (dVar != null) {
            dVar.m(recyclerView);
        } else {
            getMImpressionRecyclerViews().remove(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        this.visibilityTracker.c(recyclerView);
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(J holder, AbstractC3245w<?> boundModel, final int position, AbstractC3245w<?> previouslyBoundModel) {
        l.g(holder, "holder");
        l.g(boundModel, "boundModel");
        holder.s();
        if (holder.w instanceof Fa.o.a) {
            holder.s();
            AbstractC3243u abstractC3243u = holder.w;
            l.e(abstractC3243u, "null cannot be cast to non-null type com.apple.android.music.search.model.SingleSearchViewModel.SearchViewBaseHolder");
            final Fa.o.a aVar = (Fa.o.a) abstractC3243u;
            aVar.b().setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search2.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchLandingEpoxyController.onModelBound$lambda$15(this.f49104a, aVar, position, view);
                }
            });
        }
        holder.s();
        if (holder.w instanceof Fa.a.C0048a) {
            holder.s();
            AbstractC3243u abstractC3243u2 = holder.w;
            l.e(abstractC3243u2, "null cannot be cast to non-null type com.apple.android.music.search.model.NonSubscribedSearchViewModel.NonSubscribedSearchViewBaseHolder");
            final Fa.a.C0048a c0048a = (Fa.a.C0048a) abstractC3243u2;
            CustomImageView customImageView = c0048a.f4141a;
            if (customImageView == null) {
                l.m("artworkImageView");
                throw null;
            }
            customImageView.setOnClickListener(new Ca.a(this, 1));
            ImageView imageView = c0048a.f4146f;
            if (imageView == null) {
                l.m("closeButton");
                throw null;
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search2.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchLandingEpoxyController.onModelBound$lambda$17(this.f49107a, c0048a, view);
                }
            });
            TextView textView = c0048a.f4144d;
            if (textView == null) {
                l.m("ctaButton");
                throw null;
            }
            textView.setOnClickListener(new p035bb.g(this, 1));
            c0048a.b().setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search2.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchLandingEpoxyController.onModelBound$lambda$20(this.f49109a, c0048a, view);
                }
            });
        }
        logImpressions(boundModel);
    }

    public final void setImpressionLogger(N8.d dVar) {
        this.impressionLogger = dVar;
        Iterator<RecyclerView> it = getMImpressionRecyclerViews().iterator();
        while (it.hasNext()) {
            if (dVar != null) {
                dVar.a(it.next());
            }
            it.remove();
        }
    }

    public final void setMSearchUpsell(MediaEntity mediaEntity) {
        this.mSearchUpsell = mediaEntity;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0105  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public void buildModels(ArrayList<MediaEntity> searchLandingItems, Map<String, String> idsToRecommendationId) throws Throwable {
        boolean z10;
        D d10;
        int i10;
        float f10;
        boolean z11;
        int size;
        Map<String, Artwork> editorialArtwork;
        Artwork artwork;
        Map<String, Artwork> editorialArtwork2;
        Artwork artwork2;
        Resources resources;
        Resources resources2;
        Resources resources3;
        Resources resources4;
        Resources resources5;
        Resources resources6;
        long jLongValue;
        Resources resources7;
        boolean z12 = true;
        if (searchLandingItems != null) {
            searchLandingItems.size();
        }
        this.mViewCtrl.getClass();
        this.mViewCtrl.f5238X = idsToRecommendationId;
        MediaEntity searchUpsellItem = getSearchUpsellItem(searchLandingItems);
        this.mSearchUpsell = searchUpsellItem;
        if (searchUpsellItem != null && searchLandingItems != null) {
            kotlin.jvm.internal.J.a(searchLandingItems).remove(searchUpsellItem);
        }
        this.mLandingSearchItems = searchLandingItems;
        Context context = this.mCtx;
        boolean z13 = (context == null || (resources7 = context.getResources()) == null || !resources7.getBoolean(R.bool.is_tablet)) ? false : true;
        final D d11 = new D();
        float dimensionPixelSize = 0.0f;
        Throwable th2 = null;
        if (z13) {
            I1 i11 = new I1();
            i11.p("blank-header");
            Context contextA = this.mCtx;
            if (contextA == null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                contextA = AppleMusicApplication.a.a();
            }
            float fD = f1.d(contextA);
            i11.t();
            i11.f38021k = fD;
            add(i11);
        } else {
            C4193x0 c4193x0 = new C4193x0();
            c4193x0.p("header");
            Context context2 = this.mCtx;
            String string = context2 != null ? context2.getString(R.string.search) : null;
            c4193x0.t();
            c4193x0.f51687y = string;
            Float fValueOf = Float.valueOf(0.0f);
            c4193x0.t();
            c4193x0.f51684Q = fValueOf;
            d11.f62967a++;
            add(c4193x0);
        }
        Album album = new Album();
        p pVar = new p();
        pVar.f4203k = album;
        pVar.l = true;
        pVar.p("search_view");
        pVar.t();
        pVar.l = false;
        d11.f62967a++;
        add(pVar);
        int integer = 2;
        if (C4153i.s() != EnumC4182x.HAS_CIP_LINKED_INDICATOR) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = M0.f60531f;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                synchronized (M0.f60526a) {
                    Long l10 = M0.f60531f;
                    if (l10 != null) {
                        jLongValue = l10.longValue();
                    } else {
                        Xj.c cVar = Y.f13596a;
                        jLongValue = ((Number) C1699g.d(Xj.b.f26480b, new N0(2, null))).longValue();
                        M0.f60531f = Long.valueOf(jLongValue);
                    }
                }
            }
            if (jCurrentTimeMillis - jLongValue >= 6.048E8d) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        MediaEntity mediaEntity = this.mSearchUpsell;
        if (mediaEntity != null && z10) {
            Fa.b bVar = new Fa.b();
            bVar.f4140k = mediaEntity;
            bVar.p("search_non_subscribed_view");
            addInternal(bVar);
            bVar.e(this);
            d11.f62967a++;
            Context context3 = this.mCtx;
            if (context3 != null && (resources6 = context3.getResources()) != null) {
                dimensionPixelSize = resources6.getDimensionPixelSize(R.dimen.margin_18);
            }
        }
        float f11 = dimensionPixelSize;
        Context context4 = this.mCtx;
        if (context4 != null && (resources5 = context4.getResources()) != null) {
            resources5.getConfiguration();
        }
        Context context5 = this.mCtx;
        if (context5 != null && (resources4 = context5.getResources()) != null) {
            resources4.getConfiguration();
        }
        Context context6 = this.mCtx;
        if (context6 != null && (resources3 = context6.getResources()) != null) {
            integer = resources3.getInteger(R.integer.landing_search_column_count);
        }
        final int i12 = integer;
        Context context7 = this.mCtx;
        if (context7 != null && (resources2 = context7.getResources()) != null) {
            resources2.getDimensionPixelSize(R.dimen.dynamic_grid_item_spacing_gutter);
        }
        Context context8 = this.mCtx;
        if (context8 != null && (resources = context8.getResources()) != null) {
            resources.getDisplayMetrics();
        }
        ArrayList<MediaEntity> arrayList = this.mLandingSearchItems;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(this.mCtx);
        ArrayList arrayListS = v.S(arrayList, i12);
        int size2 = !arrayListS.isEmpty() ? arrayListS.size() - 1 : 0;
        final int i13 = 0;
        for (Object obj : arrayListS) {
            int i14 = i13 + 1;
            if (i13 < 0) {
                Throwable th3 = th2;
                o.z();
                throw th3;
            }
            List list = (List) obj;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            List list2 = list;
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                sb2.append(((MediaEntity) it.next()).getId());
                z12 = z12;
            }
            boolean z14 = z12;
            Y0 y10 = new Y0();
            Throwable th4 = th2;
            y10.p("search-landing-row-" + ((Object) sb2));
            if (i13 == 0) {
                y10.t();
                y10.f38258H = f11;
            }
            Iterator it2 = list2.iterator();
            ArrayList arrayList4 = arrayList3;
            final int i15 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i16 = i15 + 1;
                if (i15 < 0) {
                    o.z();
                    throw th4;
                }
                final MediaEntity mediaEntity2 = (MediaEntity) next;
                ArrayList arrayList5 = arrayList2;
                D d12 = d11;
                int i17 = i13;
                AbstractC5963jc abstractC5963jc = (AbstractC5963jc) androidx.databinding.g.d(LayoutInflater.from(this.mCtx), R.layout.search_landing_tile, linearLayout, false, androidx.databinding.g.f30585b);
                abstractC5963jc.setPosition(i15);
                abstractC5963jc.s0(i12 - 1);
                String strB = F.a.b(mediaEntity2);
                abstractC5963jc.q0(strB);
                abstractC5963jc.p0(strB);
                Attributes attributes = mediaEntity2.getAttributes();
                abstractC5963jc.r0((attributes == null || (editorialArtwork2 = attributes.getEditorialArtwork()) == null || (artwork2 = editorialArtwork2.get(Artwork.EditorialFlavor.SUBSCRIPTION_HERO.getTitle())) == null) ? th4 : artwork2.getUrl());
                Attributes attributes2 = mediaEntity2.getAttributes();
                abstractC5963jc.o0((attributes2 == null || (editorialArtwork = attributes2.getEditorialArtwork()) == null || (artwork = editorialArtwork.get(Artwork.EditorialFlavor.SUBSCRIPTION_HERO.getTitle())) == null) ? th4 : artwork.getBgColor());
                final View view = abstractC5963jc.f30564d;
                l.f(view, "getRoot(...)");
                ArrayList arrayList6 = arrayList4;
                i13 = i17;
                Iterator it3 = it2;
                d11 = d12;
                view.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search2.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        MediaEntity mediaEntity3 = mediaEntity2;
                        SearchLandingEpoxyController.buildModels$lambda$14$lambda$13$lambda$12$lambda$7$lambda$5(d11, i13, i12, i15, this, mediaEntity3, view, view2);
                    }
                });
                String id2 = mediaEntity2.getId();
                if (id2 != null) {
                    arrayList6.add(id2);
                }
                arrayList5.add(view);
                arrayList4 = arrayList6;
                arrayList2 = arrayList5;
                i15 = i16;
                it2 = it3;
            }
            ArrayList arrayList7 = arrayList2;
            ArrayList arrayList8 = arrayList4;
            list.size();
            int i18 = i12 - 1;
            if (arrayListS.isEmpty() || size2 != i13 || list.size() >= i12 || (size = i18 - list.size()) < 0) {
                d10 = d11;
                i10 = i13;
                f10 = f11;
                z11 = false;
            } else {
                int i19 = 0;
                while (true) {
                    d10 = d11;
                    i10 = i13;
                    f10 = f11;
                    z11 = false;
                    AbstractC5963jc abstractC5963jc2 = (AbstractC5963jc) androidx.databinding.g.d(LayoutInflater.from(this.mCtx), R.layout.search_landing_tile, linearLayout, false, androidx.databinding.g.f30585b);
                    abstractC5963jc2.setPosition(i12 - i19);
                    abstractC5963jc2.s0(i18);
                    View view2 = abstractC5963jc2.f30564d;
                    l.f(view2, "getRoot(...)");
                    arrayList7.add(view2);
                    if (i19 != size) {
                        i19++;
                        f11 = f10;
                        i13 = i10;
                        d11 = d10;
                    }
                }
            }
            y10.t();
            y10.f38261y = arrayList8;
            y10.t();
            y10.f38260x = arrayList7;
            int i20 = i12;
            D d13 = d10;
            h hVar = new h(list, d13, i10, i20, this);
            d11 = d13;
            i12 = i20;
            y10.t();
            y10.f38259k = hVar;
            X0 x10 = new X0(list, 3, this);
            y10.t();
            y10.l = x10;
            add(y10);
            th2 = th4;
            i13 = i14;
            f11 = f10;
            z12 = z14;
        }
    }
}
