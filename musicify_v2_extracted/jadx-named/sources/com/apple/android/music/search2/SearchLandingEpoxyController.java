package com.apple.android.music.search2;

import ai.C8535l;
import ai.InterfaceC8534k;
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
import androidx.databinding.C8878g;
import androidx.recyclerview.widget.RecyclerView;
import bb.ViewOnClickListenerC9913g;
import bi.C10076o;
import bi.C10083v;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10392J;
import com.airbnb.epoxy.C10395M;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10570I1;
import com.apple.android.music.C10604Y0;
import com.apple.android.music.C15655x0;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.EnumC11592U0;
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
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Link;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.search.fragments.viewpager.C14681F;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.EnumC15595x;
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
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p054Ca.ViewOnClickListenerC0611a;
import p108F.C1199a;
import p119Fa.AbstractC1373a;
import p119Fa.AbstractC1387o;
import p119Fa.C1374b;
import p119Fa.C1388p;
import p140Ga.C1628c;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p196J4.C2654X0;
import p212K.C2946C0;
import p282N8.C3931c;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p347Qb.C4777a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19390M0;
import p712ja.C19392N0;
import p829q8.AbstractC22485jc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001Y\b\u0007\u0018\u0000 a20\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u0001:\u0001bB!\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJC\u0010\u0012\u001a\u00020\u00112\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00042\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J9\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b(\u0010'J!\u0010*\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010)H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020\u00112\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00104\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00072\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b7\u00108J\u0019\u0010<\u001a\u00020;2\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b<\u0010=J\u001b\u0010>\u001a\u00020\u00112\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002¢\u0006\u0004\b>\u0010?R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010@R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010AR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR*\u0010E\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010G\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010D\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010!R!\u0010P\u001a\b\u0012\u0004\u0012\u00020$0K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR.\u0010S\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010Q8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0014\u0010Z\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010\\\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006c"}, m26487d2 = {"Lcom/apple/android/music/search2/SearchLandingEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lkotlin/collections/ArrayList;", "", "", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/search2/SearchLandingViewModel;", "viewModel", "LGa/c;", "mViewCtrl", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/search2/SearchLandingViewModel;LGa/c;)V", "searchLandingItems", "idsToRecommendationId", "", "buildModels", "(Ljava/util/ArrayList;Ljava/util/Map;)V", "Lcom/airbnb/epoxy/J;", "holder", "Lcom/airbnb/epoxy/w;", "boundModel", "", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "getItemCount", "()I", "searchUpsell", "logSearchUpsellImpressions", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "logDisplayDurationTimes", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "", "getSearchUpsellItem", "(Ljava/util/List;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/view/View;", "view", "clickField", "searchUpsellBuyOfferClick", "(Landroid/view/View;Ljava/lang/String;)V", "context", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "offer", "logClickEvent", "(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;)V", "mediaEntity", "logTitleImpression", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V", "Lcom/apple/android/music/model/CollectionItemView;", LookupType.ITEM, "", "isConcertHost", "(Lcom/apple/android/music/model/CollectionItemView;)Z", "logImpressions", "(Lcom/airbnb/epoxy/w;)V", "Landroid/content/Context;", "Lcom/apple/android/music/search2/SearchLandingViewModel;", "LGa/c;", "mRecommendation", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mLandingSearchItems", "Ljava/util/ArrayList;", "mSearchUpsell", "getMSearchUpsell", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setMSearchUpsell", "", "mImpressionRecyclerViews$delegate", "Lai/k;", "getMImpressionRecyclerViews", "()Ljava/util/Set;", "mImpressionRecyclerViews", "LN8/d;", "logger", "impressionLogger", "LN8/d;", "getImpressionLogger", "()LN8/d;", "setImpressionLogger", "(LN8/d;)V", "com/apple/android/music/search2/SearchLandingEpoxyController$b", "mRecyclerViewAttachStateChangeListener", "Lcom/apple/android/music/search2/SearchLandingEpoxyController$b;", "categoriesParentId", "Ljava/lang/String;", "Lcom/airbnb/epoxy/M;", "visibilityTracker", "Lcom/airbnb/epoxy/M;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SearchLandingEpoxyController extends Typed2EpoxyController<ArrayList<MediaEntity>, Map<String, String>> {
    public static final int $stable = 8;
    public static final String LOADER_FORCE_SHOW = "force_show_loader";
    public static final String LOADER_HIDE_NO_REFRESH_DATA = "hide_loader_dont_refresh_data";
    private static final String TAG = "SearchLandingEpoxyController";
    private String categoriesParentId;
    private C3932d impressionLogger;
    private final Context mCtx;

    /* JADX INFO: renamed from: mImpressionRecyclerViews$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mImpressionRecyclerViews;
    private ArrayList<MediaEntity> mLandingSearchItems;
    private MediaEntity mRecommendation;
    private final ViewOnAttachStateChangeListenerC14755b mRecyclerViewAttachStateChangeListener;
    private MediaEntity mSearchUpsell;
    private final C1628c mViewCtrl;
    private final SearchLandingViewModel viewModel;
    private final C10395M visibilityTracker;

    /* JADX INFO: renamed from: com.apple.android.music.search2.SearchLandingEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnAttachStateChangeListenerC14755b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC14755b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View v9) {
            C19981l.m26525g(v9, "v");
            if (v9 instanceof RecyclerView) {
                SearchLandingEpoxyController searchLandingEpoxyController = SearchLandingEpoxyController.this;
                C3932d impressionLogger = searchLandingEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6028a((RecyclerView) v9);
                } else {
                    searchLandingEpoxyController.getMImpressionRecyclerViews().add(v9);
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View v9) {
            C19981l.m26525g(v9, "v");
            if (v9 instanceof RecyclerView) {
                SearchLandingEpoxyController searchLandingEpoxyController = SearchLandingEpoxyController.this;
                C3932d impressionLogger = searchLandingEpoxyController.getImpressionLogger();
                if (impressionLogger != null) {
                    impressionLogger.m6040m((RecyclerView) v9);
                } else {
                    searchLandingEpoxyController.getMImpressionRecyclerViews().remove(v9);
                }
            }
        }
    }

    public SearchLandingEpoxyController(Context context, SearchLandingViewModel viewModel, C1628c mViewCtrl) {
        C19981l.m26525g(viewModel, "viewModel");
        C19981l.m26525g(mViewCtrl, "mViewCtrl");
        this.mCtx = context;
        this.viewModel = viewModel;
        this.mViewCtrl = mViewCtrl;
        this.mImpressionRecyclerViews = C8535l.m11031b(new C2946C0(3));
        this.mRecyclerViewAttachStateChangeListener = new ViewOnAttachStateChangeListenerC14755b();
        this.visibilityTracker = new C10395M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$12$lambda$11(List list, SearchLandingEpoxyController searchLandingEpoxyController, C10604Y0 c10604y0, AbstractC10432l.a aVar) {
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            MediaEntity mediaEntity = (MediaEntity) obj;
            C3932d c3932d = searchLandingEpoxyController.impressionLogger;
            if (c3932d != null) {
                c3932d.m6036i(mediaEntity, null);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$12$lambda$7$lambda$5(C19962D c19962d, int i10, int i11, int i12, SearchLandingEpoxyController searchLandingEpoxyController, MediaEntity mediaEntity, View view, View view2) {
        searchLandingEpoxyController.mViewCtrl.mo2719j(mediaEntity, view, (i10 * i11) + c19962d.f64585a + i12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$14$lambda$13$lambda$12$lambda$9(List list, C19962D c19962d, int i10, int i11, SearchLandingEpoxyController searchLandingEpoxyController, C10604Y0 c10604y0, AbstractC10432l.a aVar, int i12) {
        int i13 = 0;
        for (Object obj : list) {
            int i14 = i13 + 1;
            if (i13 < 0) {
                C10076o.m14396z();
                throw null;
            }
            searchLandingEpoxyController.logTitleImpression((MediaEntity) obj, (i10 * i11) + c19962d.f64585a + i13);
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
        C4777a.f15977a.getClass();
        if (C4777a.m7056j()) {
            return null;
        }
        for (MediaEntity mediaEntity : searchLandingItems) {
            if (mediaEntity.getType() != null && C1732w.m2980y(mediaEntity.getType(), Type.MARKETING_ITEMS.getType(), false)) {
                return mediaEntity;
            }
        }
        return null;
    }

    private final boolean isConcertHost(CollectionItemView item) {
        String url;
        String path;
        return item != null && item.getContentType() == 16 && (item instanceof Link) && (url = ((Link) item).getUrl()) != null && (path = Uri.parse(url).getPath()) != null && C1708A.m2849F(path, "concerts", false);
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
        if (context instanceof InterfaceC3945q) {
            InterfaceC3945q interfaceC3945q = (InterfaceC3945q) context;
            String targetId = null;
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.posterItem;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.SELECT;
            Metrics metrics6 = offer.getMetrics();
            if (metrics6 != null) {
                targetId = metrics6.getTargetId();
            }
            C13332c.m16937h(interfaceC3945q, clickTargetType, clickActionType, targetId, null, null, null, null, null, linkedHashMap, 496);
        }
    }

    private final void logImpressions(AbstractC10469w<?> boundModel) {
        if (boundModel instanceof C1374b) {
            logSearchUpsellImpressions(((C1374b) boundModel).f4155k);
        }
    }

    private final void logTitleImpression(MediaEntity mediaEntity, int position) {
        C3931c.b bVar = new C3931c.b();
        bVar.f13401a = mediaEntity.getId();
        if (isConcertHost(MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null))) {
            bVar.f13402b = "Category";
        } else {
            bVar.f13402b = "SearchLandingItem";
        }
        bVar.f13404d = position;
        bVar.f13408h = C14681F.a.m18883b(mediaEntity);
        bVar.f13414n = mediaEntity.getRecommendationId();
        C3931c.Companion.getClass();
        bVar.f13409i = mediaEntity instanceof AppleCurator ? "Genre" : null;
        bVar.m6023b(System.currentTimeMillis());
        C3931c c3931cM6022a = bVar.m6022a();
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            String str = this.categoriesParentId;
            if (str == null) {
                str = "0";
            }
            c3932d.m6035h(c3931cM6022a, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set mImpressionRecyclerViews_delegate$lambda$0() {
        return new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$15(SearchLandingEpoxyController searchLandingEpoxyController, AbstractC1387o.a aVar, int i10, View view) {
        C1628c c1628c = searchLandingEpoxyController.mViewCtrl;
        Curator curator = new Curator();
        SearchView searchView = aVar.f4223a;
        if (searchView != null) {
            c1628c.mo2719j(curator, searchView, i10, null);
        } else {
            C19981l.m26531m("searchView");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$16(SearchLandingEpoxyController searchLandingEpoxyController, View view) {
        C19981l.m26522d(view);
        searchLandingEpoxyController.searchUpsellBuyOfferClick(view, "artwork");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$17(SearchLandingEpoxyController searchLandingEpoxyController, AbstractC1373a.a aVar, View view) {
        MediaEntity mediaEntity = searchLandingEpoxyController.mSearchUpsell;
        if (mediaEntity == null) {
            return;
        }
        searchLandingEpoxyController.viewModel.setSearchNonSubscriberUpsellVisible(false);
        C1628c c1628c = searchLandingEpoxyController.mViewCtrl;
        ImageView imageView = aVar.f4161f;
        if (imageView == null) {
            C19981l.m26531m("closeButton");
            throw null;
        }
        c1628c.mo2718g(mediaEntity, imageView, 1);
        searchLandingEpoxyController.mSearchUpsell = null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (C19390M0.f62101a) {
            C19390M0.f62106f = Long.valueOf(jCurrentTimeMillis);
            Unit unit = Unit.f64582a;
        }
        C19390M0.m25705c().m25683h(C19390M0.f62103c, Long.valueOf(jCurrentTimeMillis));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$18(SearchLandingEpoxyController searchLandingEpoxyController, View view) {
        C19981l.m26522d(view);
        searchLandingEpoxyController.searchUpsellBuyOfferClick(view, "cta");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$20(SearchLandingEpoxyController searchLandingEpoxyController, AbstractC1373a.a aVar, View view) {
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
        searchLandingEpoxyController.mViewCtrl.m2726z0(mediaEntity, aVar.m2336b(), bundle);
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
            C19981l.m26524f(context, "getContext(...)");
            logClickEvent(context, offer);
            Bundle bundle = new Bundle();
            bundle.putString("offerType", OfferKt.LINK_OFFER);
            bundle.putSerializable("offer", offer);
            this.mViewCtrl.m2726z0(mediaEntity, view, bundle);
            return;
        }
        Attributes attributes4 = mediaEntity.getAttributes();
        if (attributes4 == null || (offers4 = attributes4.getOffers()) == null || (offer2 = offers4.get(OfferKt.BUY_OFFER)) == null) {
            return;
        }
        this.viewModel.getPageResponse().postValue(new C11590T0<>(EnumC11592U0.LOADING, null, new Throwable(LOADER_FORCE_SHOW)));
        this.viewModel.purchaseSubscription(offer2);
        Context context2 = view.getContext();
        C19981l.m26524f(context2, "getContext(...)");
        logClickEvent(context2, offer2);
        Bundle bundle2 = new Bundle();
        bundle2.putString("offerType", OfferKt.BUY_OFFER);
        bundle2.putSerializable("offer", offer2);
        bundle2.putString("clickField", clickField);
        this.mViewCtrl.m2726z0(mediaEntity, view, bundle2);
    }

    public final C3932d getImpressionLogger() {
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
        C3932d c3932d = this.impressionLogger;
        if (c3932d == null) {
            return;
        }
        Iterator it = ((C1199a.a) c3932d.f13421a.entrySet()).iterator();
        while (true) {
            C1199a.d dVar = (C1199a.d) it;
            if (!dVar.hasNext()) {
                return;
            }
            dVar.next();
            C3932d.m6027n((C3931c) dVar.getValue());
        }
    }

    public final void logSearchUpsellImpressions(MediaEntity searchUpsell) {
        Metrics metrics;
        Metrics metrics2;
        Title title;
        Metrics metrics3;
        if (searchUpsell != null) {
            C3931c.b bVar = new C3931c.b();
            Meta meta = searchUpsell.getMeta();
            String offerDecisionId = null;
            bVar.f13401a = (meta == null || (metrics3 = meta.getMetrics()) == null) ? null : metrics3.getMarketingItemId();
            bVar.f13402b = "platter";
            Attributes attributes = searchUpsell.getAttributes();
            bVar.f13408h = (attributes == null || (title = attributes.getTitle()) == null) ? null : title.getStringForDisplay();
            Attributes attributes2 = searchUpsell.getAttributes();
            bVar.f13411k = attributes2 != null ? attributes2.getSubtitle() : null;
            bVar.f13404d = 0;
            bVar.f13409i = "upsell";
            bVar.m6023b(System.currentTimeMillis());
            C3931c.d dVar = new C3931c.d();
            Meta meta2 = searchUpsell.getMeta();
            dVar.f13416a = (meta2 == null || (metrics2 = meta2.getMetrics()) == null) ? null : metrics2.getMarketingItemId();
            Meta meta3 = searchUpsell.getMeta();
            if (meta3 != null && (metrics = meta3.getMetrics()) != null) {
                offerDecisionId = metrics.getOfferDecisionId();
            }
            dVar.f13417b = offerDecisionId;
            bVar.f13406f = dVar;
            C3931c c3931cM6022a = bVar.m6022a();
            C3932d c3932d = this.impressionLogger;
            if (c3932d != null) {
                c3932d.m6035h(c3931cM6022a, "0");
            }
        }
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6028a(recyclerView);
        } else {
            getMImpressionRecyclerViews().add(recyclerView);
        }
        recyclerView.addOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        this.visibilityTracker.mo14696a(recyclerView);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        C3932d c3932d = this.impressionLogger;
        if (c3932d != null) {
            c3932d.m6040m(recyclerView);
        } else {
            getMImpressionRecyclerViews().remove(recyclerView);
        }
        recyclerView.removeOnAttachStateChangeListener(this.mRecyclerViewAttachStateChangeListener);
        this.visibilityTracker.mo14697c(recyclerView);
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void onModelBound(C10392J holder, AbstractC10469w<?> boundModel, final int position, AbstractC10469w<?> previouslyBoundModel) {
        C19981l.m26525g(holder, "holder");
        C19981l.m26525g(boundModel, "boundModel");
        holder.m14895s();
        if (holder.f37989w instanceof AbstractC1387o.a) {
            holder.m14895s();
            AbstractC10467u abstractC10467u = holder.f37989w;
            C19981l.m26523e(abstractC10467u, "null cannot be cast to non-null type com.apple.android.music.search.model.SingleSearchViewModel.SearchViewBaseHolder");
            final AbstractC1387o.a aVar = (AbstractC1387o.a) abstractC10467u;
            aVar.m2388b().setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search2.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchLandingEpoxyController.onModelBound$lambda$15(this.f50471a, aVar, position, view);
                }
            });
        }
        holder.m14895s();
        if (holder.f37989w instanceof AbstractC1373a.a) {
            holder.m14895s();
            AbstractC10467u abstractC10467u2 = holder.f37989w;
            C19981l.m26523e(abstractC10467u2, "null cannot be cast to non-null type com.apple.android.music.search.model.NonSubscribedSearchViewModel.NonSubscribedSearchViewBaseHolder");
            final AbstractC1373a.a aVar2 = (AbstractC1373a.a) abstractC10467u2;
            CustomImageView customImageView = aVar2.f4156a;
            if (customImageView == null) {
                C19981l.m26531m("artworkImageView");
                throw null;
            }
            customImageView.setOnClickListener(new ViewOnClickListenerC0611a(this, 1));
            ImageView imageView = aVar2.f4161f;
            if (imageView == null) {
                C19981l.m26531m("closeButton");
                throw null;
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search2.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchLandingEpoxyController.onModelBound$lambda$17(this.f50474a, aVar2, view);
                }
            });
            TextView textView = aVar2.f4159d;
            if (textView == null) {
                C19981l.m26531m("ctaButton");
                throw null;
            }
            textView.setOnClickListener(new ViewOnClickListenerC9913g(this, 1));
            aVar2.m2336b().setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search2.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SearchLandingEpoxyController.onModelBound$lambda$20(this.f50476a, aVar2, view);
                }
            });
        }
        logImpressions(boundModel);
    }

    public final void setImpressionLogger(C3932d c3932d) {
        this.impressionLogger = c3932d;
        Iterator<RecyclerView> it = getMImpressionRecyclerViews().iterator();
        while (it.hasNext()) {
            if (c3932d != null) {
                c3932d.m6028a(it.next());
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
        C19962D c19962d;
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
        this.mViewCtrl.f5276X = idsToRecommendationId;
        MediaEntity searchUpsellItem = getSearchUpsellItem(searchLandingItems);
        this.mSearchUpsell = searchUpsellItem;
        if (searchUpsellItem != null && searchLandingItems != null) {
            C19968J.m26503a(searchLandingItems).remove(searchUpsellItem);
        }
        this.mLandingSearchItems = searchLandingItems;
        Context context = this.mCtx;
        boolean z13 = (context == null || (resources7 = context.getResources()) == null || !resources7.getBoolean(R.bool.is_tablet)) ? false : true;
        final C19962D c19962d2 = new C19962D();
        float dimensionPixelSize = 0.0f;
        Throwable th2 = null;
        if (z13) {
            C10570I1 c10570i1 = new C10570I1();
            c10570i1.m14988p("blank-header");
            Context contextM15193a = this.mCtx;
            if (contextM15193a == null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                contextM15193a = AppleMusicApplication.C10541a.m15193a();
            }
            float fM19400d = C15557f1.m19400d(contextM15193a);
            c10570i1.m14991t();
            c10570i1.f38633k = fM19400d;
            add(c10570i1);
        } else {
            C15655x0 c15655x0 = new C15655x0();
            c15655x0.m14988p("header");
            Context context2 = this.mCtx;
            String string = context2 != null ? context2.getString(R.string.search) : null;
            c15655x0.m14991t();
            c15655x0.f53076y = string;
            Float fValueOf = Float.valueOf(0.0f);
            c15655x0.m14991t();
            c15655x0.f53072Q = fValueOf;
            c19962d2.f64585a++;
            add(c15655x0);
        }
        Album album = new Album();
        C1388p c1388p = new C1388p();
        c1388p.f4221k = album;
        c1388p.f4222l = true;
        c1388p.m14988p("search_view");
        c1388p.m14991t();
        c1388p.f4222l = false;
        c19962d2.f64585a++;
        add(c1388p);
        int integer = 2;
        if (C15564i.m19436s() != EnumC15595x.HAS_CIP_LINKED_INDICATOR) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = C19390M0.f62106f;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                synchronized (C19390M0.f62101a) {
                    Long l10 = C19390M0.f62106f;
                    if (l10 != null) {
                        jLongValue = l10.longValue();
                    } else {
                        C7858c c7858c = C4087Y.f13770a;
                        jLongValue = ((Number) C4101g.m6222d(ExecutorC7857b.f26834b, new C19392N0(2, null))).longValue();
                        C19390M0.f62106f = Long.valueOf(jLongValue);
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
            C1374b c1374b = new C1374b();
            c1374b.f4155k = mediaEntity;
            c1374b.m14988p("search_non_subscribed_view");
            addInternal(c1374b);
            c1374b.m14987e(this);
            c19962d2.f64585a++;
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
        final int i11 = integer;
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
        ArrayList arrayListM14434S = C10083v.m14434S(arrayList, i11);
        int size2 = !arrayListM14434S.isEmpty() ? arrayListM14434S.size() - 1 : 0;
        final int i12 = 0;
        for (Object obj : arrayListM14434S) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                Throwable th3 = th2;
                C10076o.m14396z();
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
            C10604Y0 c10604y0 = new C10604Y0();
            Throwable th4 = th2;
            c10604y0.m14988p("search-landing-row-" + ((Object) sb2));
            if (i12 == 0) {
                c10604y0.m14991t();
                c10604y0.f39418H = f11;
            }
            Iterator it2 = list2.iterator();
            ArrayList arrayList4 = arrayList3;
            final int i14 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C10076o.m14396z();
                    throw th4;
                }
                final MediaEntity mediaEntity2 = (MediaEntity) next;
                ArrayList arrayList5 = arrayList2;
                C19962D c19962d3 = c19962d2;
                int i16 = i12;
                AbstractC22485jc abstractC22485jc = (AbstractC22485jc) C8878g.m11715d(LayoutInflater.from(this.mCtx), R.layout.search_landing_tile, linearLayout, false, C8878g.f31039b);
                abstractC22485jc.setPosition(i14);
                abstractC22485jc.mo28954s0(i11 - 1);
                String strM18883b = C14681F.a.m18883b(mediaEntity2);
                abstractC22485jc.mo28952q0(strM18883b);
                abstractC22485jc.mo28951p0(strM18883b);
                Attributes attributes = mediaEntity2.getAttributes();
                abstractC22485jc.mo28953r0((attributes == null || (editorialArtwork2 = attributes.getEditorialArtwork()) == null || (artwork2 = editorialArtwork2.get(Artwork.EditorialFlavor.SUBSCRIPTION_HERO.getTitle())) == null) ? th4 : artwork2.getUrl());
                Attributes attributes2 = mediaEntity2.getAttributes();
                abstractC22485jc.mo28950o0((attributes2 == null || (editorialArtwork = attributes2.getEditorialArtwork()) == null || (artwork = editorialArtwork.get(Artwork.EditorialFlavor.SUBSCRIPTION_HERO.getTitle())) == null) ? th4 : artwork.getBgColor());
                final View view = abstractC22485jc.f31017d;
                C19981l.m26524f(view, "getRoot(...)");
                ArrayList arrayList6 = arrayList4;
                i12 = i16;
                Iterator it3 = it2;
                c19962d2 = c19962d3;
                view.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.search2.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        MediaEntity mediaEntity3 = mediaEntity2;
                        SearchLandingEpoxyController.buildModels$lambda$14$lambda$13$lambda$12$lambda$7$lambda$5(c19962d2, i12, i11, i14, this, mediaEntity3, view, view2);
                    }
                });
                String id2 = mediaEntity2.getId();
                if (id2 != null) {
                    arrayList6.add(id2);
                }
                arrayList5.add(view);
                arrayList4 = arrayList6;
                arrayList2 = arrayList5;
                i14 = i15;
                it2 = it3;
            }
            ArrayList arrayList7 = arrayList2;
            ArrayList arrayList8 = arrayList4;
            list.size();
            int i17 = i11 - 1;
            if (arrayListM14434S.isEmpty() || size2 != i12 || list.size() >= i11 || (size = i17 - list.size()) < 0) {
                c19962d = c19962d2;
                i10 = i12;
                f10 = f11;
                z11 = false;
            } else {
                int i18 = 0;
                while (true) {
                    c19962d = c19962d2;
                    i10 = i12;
                    f10 = f11;
                    z11 = false;
                    AbstractC22485jc abstractC22485jc2 = (AbstractC22485jc) C8878g.m11715d(LayoutInflater.from(this.mCtx), R.layout.search_landing_tile, linearLayout, false, C8878g.f31039b);
                    abstractC22485jc2.setPosition(i11 - i18);
                    abstractC22485jc2.mo28954s0(i17);
                    View view2 = abstractC22485jc2.f31017d;
                    C19981l.m26524f(view2, "getRoot(...)");
                    arrayList7.add(view2);
                    if (i18 != size) {
                        i18++;
                        f11 = f10;
                        i12 = i10;
                        c19962d2 = c19962d;
                    }
                }
            }
            c10604y0.m14991t();
            c10604y0.f39422y = arrayList8;
            c10604y0.m14991t();
            c10604y0.f39421x = arrayList7;
            int i19 = i11;
            C19962D c19962d4 = c19962d;
            C14767h c14767h = new C14767h(list, c19962d4, i10, i19, this);
            c19962d2 = c19962d4;
            i11 = i19;
            c10604y0.m14991t();
            c10604y0.f39419k = c14767h;
            C2654X0 c2654x0 = new C2654X0(list, 3, this);
            c10604y0.m14991t();
            c10604y0.f39420l = c2654x0;
            add(c10604y0);
            th2 = th4;
            i12 = i13;
            f11 = f10;
            z12 = z14;
        }
    }
}
