package com.apple.android.music.listennow;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC9033t;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10567H1;
import com.apple.android.music.C15655x0;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MarketingItems;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.Log;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p041Bj.C0433a;
import p262M9.C3671p;
import p282N8.InterfaceC3945q;
import p298O4.C4390w;
import p712ja.C19418a1;
import p829q8.AbstractC21919Cf;
import p829q8.AbstractC22183S8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0018B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\u00102\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/listennow/ListenNowUnsubscribedEpoxyController;", "Lcom/airbnb/epoxy/Typed2EpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/MarketingItems;", "", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "mCtx", "<init>", "(Ljava/lang/ref/WeakReference;)V", "Landroid/view/View;", "view", "context", "Lcom/apple/android/music/mediaapi/models/internals/Offer;", "offer", "isCarrier", "", "callOfferLink", "(Landroid/view/View;Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/internals/Offer;Z)V", "data", "buildModels", "(Ljava/util/List;Z)V", "Ljava/lang/ref/WeakReference;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ListenNowUnsubscribedEpoxyController extends Typed2EpoxyController<List<? extends MarketingItems>, Boolean> {
    public static final int $stable = 8;
    private static final String TAG = "ListenNowUnsubscribedEpoxyController";
    private final WeakReference<Context> mCtx;

    public ListenNowUnsubscribedEpoxyController(WeakReference<Context> mCtx) {
        C19981l.m26525g(mCtx, "mCtx");
        this.mCtx = mCtx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$13$lambda$12$lambda$11(final Context context, final ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController, final Offer offer, final boolean z10, C10567H1 c10567h1, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC21919Cf abstractC21919Cf = viewDataBinding instanceof AbstractC21919Cf ? (AbstractC21919Cf) viewDataBinding : null;
        if (abstractC21919Cf != null) {
            Drawable drawableM810f = C0433a.m810f(context, R.drawable.ic_upsell_chevron);
            int dimension = (int) context.getResources().getDimension(R.dimen.smaller_margin_8);
            CustomTextView customTextView = abstractC21919Cf.f71444X;
            customTextView.setCompoundDrawablePadding(dimension);
            customTextView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableM810f, (Drawable) null);
            customTextView.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.Q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ListenNowUnsubscribedEpoxyController.buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8(listenNowUnsubscribedEpoxyController, context, offer, z10, view);
                }
            });
            abstractC21919Cf.f71449c0.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.listennow.S
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ListenNowUnsubscribedEpoxyController.buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(listenNowUnsubscribedEpoxyController, context, offer, z10, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$8(ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController, Context context, Offer offer, boolean z10, View view) {
        C19981l.m26522d(view);
        listenNowUnsubscribedEpoxyController.callOfferLink(view, context, offer, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(ListenNowUnsubscribedEpoxyController listenNowUnsubscribedEpoxyController, Context context, Offer offer, boolean z10, View view) {
        C19981l.m26522d(view);
        listenNowUnsubscribedEpoxyController.callOfferLink(view, context, offer, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$7$lambda$2(boolean z10, C15655x0 c15655x0, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22183S8 abstractC22183S8 = viewDataBinding instanceof AbstractC22183S8 ? (AbstractC22183S8) viewDataBinding : null;
        if (abstractC22183S8 == null || !z10) {
            return;
        }
        ConstraintLayout headerPageCListenNowContainer = abstractC22183S8.f72796X;
        headerPageCListenNowContainer.setTag(R.id.original_height, Integer.valueOf(headerPageCListenNowContainer.getHeight()));
        C19981l.m26524f(headerPageCListenNowContainer, "headerPageCListenNowContainer");
        ViewGroup.LayoutParams layoutParams = headerPageCListenNowContainer.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = C15557f1.m19400d(abstractC22183S8.f31017d.getContext());
        headerPageCListenNowContainer.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$7$lambda$6(boolean z10, C15655x0 c15655x0, AbstractC10432l.a aVar) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22183S8 abstractC22183S8 = viewDataBinding instanceof AbstractC22183S8 ? (AbstractC22183S8) viewDataBinding : null;
        if (abstractC22183S8 == null || !z10) {
            return;
        }
        ConstraintLayout headerPageCListenNowContainer = abstractC22183S8.f72796X;
        Object tag = headerPageCListenNowContainer.getTag(R.id.original_height);
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null) {
            int iIntValue = num.intValue();
            C19981l.m26524f(headerPageCListenNowContainer, "headerPageCListenNowContainer");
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
        Log.m20254i(str, "carrier? " + isCarrier + " offer url " + offer.getUrl() + " context " + context + " productCode = " + offer.getProductCode());
        if (offer.getUrl() == null || !(context instanceof ActivityC9033t)) {
            return;
        }
        C3671p.f12510a.getClass();
        C4390w c4390wM5689f = C3671p.m5689f(view, true);
        if (c4390wM5689f == null) {
            Log.m20256w(str, "callOfferLink: no NavController for view " + view + " — skipping offer navigation");
            return;
        }
        C19418a1.m25771l(offer.getProductCode());
        if (C15564i.m19439v(context) && !isCarrier && offer.getProductCode() == null) {
            Log.m20250d(str, "callOfferLink: loading PANAMA");
            C3671p.m5699p(c4390wM5689f, R.id.offers_dialog_fragment, null, null, null, 14);
        } else {
            Log.m20250d(str, "callOfferLink:  loading non panama");
            Bundle bundle = new Bundle();
            bundle.putString("url", offer.getUrl());
            bundle.putInt("fragment_requestcode", 1001);
            C3671p.m5699p(c4390wM5689f, R.id.store_page_fragment_dialog, bundle, null, null, 12);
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
        if (context instanceof InterfaceC3945q) {
            InterfaceC3945q interfaceC3945q = (InterfaceC3945q) context;
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.posterItem;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.SELECT;
            Metrics metrics6 = offer.getMetrics();
            C13332c.m16937h(interfaceC3945q, clickTargetType, clickActionType, metrics6 != null ? metrics6.getTargetId() : null, null, null, null, null, null, linkedHashMap, 496);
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
        Log.m20254i(TAG, "BUILD Models!!");
        Context contextM15193a = this.mCtx.get();
        if (contextM15193a == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            contextM15193a = AppleMusicApplication.C10541a.m15193a();
        }
        final boolean z10 = contextM15193a.getResources().getBoolean(R.bool.is_tablet);
        C15655x0 c15655x0 = new C15655x0();
        c15655x0.m14988p("header");
        String string = !z10 ? contextM15193a.getString(R.string.listen_now) : null;
        c15655x0.m14991t();
        c15655x0.f53076y = string;
        InterfaceC10411b0<C15655x0, AbstractC10432l.a> interfaceC10411b0 = new InterfaceC10411b0() { // from class: com.apple.android.music.listennow.T
            @Override // com.airbnb.epoxy.InterfaceC10411b0
            public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
                ListenNowUnsubscribedEpoxyController.buildModels$lambda$7$lambda$2(z10, (C15655x0) abstractC10469w, (AbstractC10432l.a) obj, i10);
            }
        };
        c15655x0.m14991t();
        c15655x0.f53073k = interfaceC10411b0;
        C13185f c13185f = new C13185f(z10, 1);
        c15655x0.m14991t();
        c15655x0.f53074l = c13185f;
        add(c15655x0);
        if (data != null) {
            for (MarketingItems marketingItems : data) {
                C10567H1 c10567h1 = new C10567H1();
                c10567h1.m14988p(marketingItems.getId());
                String str = C15557f1.m19406j(contextM15193a) ? "superHeroWide" : "superHeroTall";
                Attributes attributes = marketingItems.getAttributes();
                String url = (attributes == null || (marketingArtwork = attributes.getMarketingArtwork()) == null || (artwork = marketingArtwork.get(str)) == null) ? null : artwork.getUrl();
                c10567h1.m14991t();
                c10567h1.f38624l = url;
                String title = marketingItems.getTitle();
                c10567h1.m14991t();
                c10567h1.f38625x = title;
                String subtitle = marketingItems.getSubtitle();
                c10567h1.m14991t();
                c10567h1.f38626y = subtitle;
                String str2 = TAG;
                Attributes attributes2 = marketingItems.getAttributes();
                Log.m20254i(str2, "marketingItem.attributes?.campaignId? " + (attributes2 != null ? attributes2.getCampaignId() : null));
                Log.m20254i(str2, "campaign id contains carrier? " + isCarrier);
                Attributes attributes3 = marketingItems.getAttributes();
                Offer offer = (attributes3 == null || (offers = attributes3.getOffers()) == null) ? null : offers.get(OfferKt.LINK_OFFER);
                if (offer != null) {
                    String callToActionLabel = offer.getCallToActionLabel();
                    c10567h1.m14991t();
                    c10567h1.f38622H = callToActionLabel;
                    Log.m20254i(str2, "Offer cta " + offer.getCallToActionLabel());
                    C13176U c13176u = new C13176U(contextM15193a, this, offer, isCarrier);
                    c10567h1.m14991t();
                    c10567h1.f38623k = c13176u;
                }
                add(c10567h1);
            }
        }
    }
}
