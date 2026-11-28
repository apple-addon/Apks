package com.apple.android.music.listennow;

import O4.C1812w;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC2871t;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.airbnb.epoxy.b0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C4193x0;
import com.apple.android.music.H1;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MarketingItems;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.f1;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.Log;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p202ja.a1;
import p338q8.Cf;
import p338q8.S8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0018B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\u00102\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/MarketingItems;", "", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "mCtx", "<init>", "(Ljava/lang/ref/WeakReference;)V", "Landroid/view/View;", "view", "context", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "offer", "isCarrier", "", "callOfferLink", "(Landroid/view/View;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;Z)V", "data", "buildModels", "(Ljava/util/List;Z)V", "Ljava/lang/ref/WeakReference;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowUnsubscribedEpoxyController extends Typed2EpoxyController<List<? extends MarketingItems>, Boolean> {
    public static final int $stable = 8;
    private static final String TAG = "ListenNowUnsubscribedEpoxyController";
    private final WeakReference<Context> mCtx;

    public ListenNowUnsubscribedEpoxyController(WeakReference<Context> mCtx) {
        kotlin.jvm.internal.l.g(mCtx, "mCtx");
        this.mCtx = mCtx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$13$lambda$12$lambda$11(final Context context, final ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController, final Offer offer, final boolean z10, H1 h3, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        Cf cf2 = viewDataBinding instanceof Cf ? (Cf) viewDataBinding : null;
        if (cf2 != null) {
            Drawable drawableF = Bj.a.f(context, R.drawable.ic_upsell_chevron);
            int dimension = (int) context.getResources().getDimension(R.dimen.smaller_margin_8);
            CustomTextView customTextView = cf2.f69736X;
            customTextView.setCompoundDrawablePadding(dimension);
            customTextView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableF, (Drawable) null);
            customTextView.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.Q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ListenNowUnsubscribedEpoxyController.buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8(listenNowUnsubscribedEpoxyController, context, offer, z10, view);
                }
            });
            cf2.f69741c0.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.S
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ListenNowUnsubscribedEpoxyController.buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(listenNowUnsubscribedEpoxyController, context, offer, z10, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8(ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController, Context context, Offer offer, boolean z10, View view) {
        kotlin.jvm.internal.l.d(view);
        listenNowUnsubscribedEpoxyController.callOfferLink(view, context, offer, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController, Context context, Offer offer, boolean z10, View view) {
        kotlin.jvm.internal.l.d(view);
        listenNowUnsubscribedEpoxyController.callOfferLink(view, context, offer, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$7$lambda$2(boolean z10, C4193x0 c4193x0, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        S8 s10 = viewDataBinding instanceof S8 ? (S8) viewDataBinding : null;
        if (s10 == null || !z10) {
            return;
        }
        ConstraintLayout headerPageCListenNowContainer = s10.f71088X;
        headerPageCListenNowContainer.setTag(R.id.original_height, Integer.valueOf(headerPageCListenNowContainer.getHeight()));
        kotlin.jvm.internal.l.f(headerPageCListenNowContainer, "headerPageCListenNowContainer");
        ViewGroup.LayoutParams layoutParams = headerPageCListenNowContainer.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = f1.d(s10.f30564d.getContext());
        headerPageCListenNowContainer.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$7$lambda$6(boolean z10, C4193x0 c4193x0, AbstractC3235l.a aVar) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        S8 s10 = viewDataBinding instanceof S8 ? (S8) viewDataBinding : null;
        if (s10 == null || !z10) {
            return;
        }
        ConstraintLayout headerPageCListenNowContainer = s10.f71088X;
        Object tag = headerPageCListenNowContainer.getTag(R.id.original_height);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null) {
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.f(headerPageCListenNowContainer, "headerPageCListenNowContainer");
            ViewGroup.LayoutParams layoutParams = headerPageCListenNowContainer.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.height = iIntValue;
            headerPageCListenNowContainer.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void callOfferLink(View view, Context context, Offer offer, boolean isCarrier) {
        String messageId;
        String channelPartner;
        String placement;
        String placementType;
        String str = TAG;
        Log.i(str, "carrier? " + isCarrier + " offer url " + offer.getUrl() + " context " + context + " productCode = " + offer.getProductCode());
        if (offer.getUrl() == null || !(context instanceof ActivityC2871t)) {
            return;
        }
        M9.p.f12358a.getClass();
        C1812w c1812wF = M9.p.f(view, true);
        if (c1812wF == null) {
            Log.w(str, "callOfferLink: no NavController for view " + view + " — skipping offer navigation");
            return;
        }
        a1.l(offer.getProductCode());
        if (C4153i.v(context) && !isCarrier && offer.getProductCode() == null) {
            Log.d(str, "callOfferLink: loading PANAMA");
            M9.p.p(c1812wF, R.id.offers_dialog_fragment, null, null, null, 14);
        } else {
            Log.d(str, "callOfferLink:  loading non panama");
            Bundle bundle = new Bundle();
            bundle.putString("url", offer.getUrl());
            bundle.putInt("fragment_requestcode", 1001);
            M9.p.p(c1812wF, R.id.store_page_fragment_dialog, bundle, null, null, 12);
        }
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
        if (context instanceof N8.q) {
            N8.q qVar = (N8.q) context;
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.posterItem;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.SELECT;
            Metrics metrics6 = offer.getMetrics();
            com.apple.android.music.metrics.c.h(qVar, clickTargetType, clickActionType, metrics6 != null ? metrics6.getTargetId() : null, null, null, null, null, null, linkedHashMap, 496);
        }
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(List<? extends MarketingItems> list, Boolean bool) {
        buildModels((List<MarketingItems>) list, bool.booleanValue());
    }

    public void buildModels(List<MarketingItems> data, boolean isCarrier) {
        Map<String, Offer> offers;
        Map<String, Artwork> marketingArtwork;
        Artwork artwork;
        Log.i(TAG, "BUILD Models!!");
        Context contextA = this.mCtx.get();
        if (contextA == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            contextA = AppleMusicApplication.a.a();
        }
        final boolean z10 = contextA.getResources().getBoolean(R.bool.is_tablet);
        C4193x0 c4193x0 = new C4193x0();
        c4193x0.p("header");
        String string = !z10 ? contextA.getString(R.string.listen_now) : null;
        c4193x0.t();
        c4193x0.f51687y = string;
        b0<C4193x0, AbstractC3235l.a> b0Var = new b0() { // from class: com.apple.android.music.listennow.T
            @Override // com.airbnb.epoxy.b0
            public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
                ListenNowUnsubscribedEpoxyController.buildModels$lambda$7$lambda$2(z10, (C4193x0) abstractC3245w, (AbstractC3235l.a) obj, i10);
            }
        };
        c4193x0.t();
        c4193x0.f51685k = b0Var;
        C3756f c3756f = new C3756f(z10, 1);
        c4193x0.t();
        c4193x0.l = c3756f;
        add(c4193x0);
        if (data != null) {
            for (MarketingItems marketingItems : data) {
                H1 h3 = new H1();
                h3.p(marketingItems.getId());
                String str = f1.j(contextA) ? "superHeroWide" : "superHeroTall";
                Attributes attributes = marketingItems.getAttributes();
                String url = (attributes == null || (marketingArtwork = attributes.getMarketingArtwork()) == null || (artwork = marketingArtwork.get(str)) == null) ? null : artwork.getUrl();
                h3.t();
                h3.l = url;
                String title = marketingItems.getTitle();
                h3.t();
                h3.f38014x = title;
                String subtitle = marketingItems.getSubtitle();
                h3.t();
                h3.f38015y = subtitle;
                String str2 = TAG;
                Attributes attributes2 = marketingItems.getAttributes();
                Log.i(str2, "marketingItem.attributes?.campaignId? " + (attributes2 != null ? attributes2.getCampaignId() : null));
                Log.i(str2, "campaign id contains carrier? " + isCarrier);
                Attributes attributes3 = marketingItems.getAttributes();
                Offer offer = (attributes3 == null || (offers = attributes3.getOffers()) == null) ? null : offers.get(OfferKt.LINK_OFFER);
                if (offer != null) {
                    String callToActionLabel = offer.getCallToActionLabel();
                    h3.t();
                    h3.f38012H = callToActionLabel;
                    Log.i(str2, "Offer cta " + offer.getCallToActionLabel());
                    U u9 = new U(contextA, this, offer, isCarrier);
                    h3.t();
                    h3.f38013k = u9;
                }
                add(h3);
            }
        }
    }
}
