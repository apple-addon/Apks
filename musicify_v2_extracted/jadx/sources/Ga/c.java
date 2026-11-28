package Ga;

import J3.B;
import M9.p;
import O4.Q;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.S0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.mediaapi.models.EditorialItem;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.utils.C4153i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import p202ja.a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends e implements S0 {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final BaseActivityFragment f5237W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Map<String, String> f5238X;

    public c(BaseActivityFragment baseActivityFragment) {
        super(baseActivityFragment, false);
        this.f5237W = baseActivityFragment;
    }

    @Override // com.apple.android.music.common.S0
    public final void A(MediaEntity item, View view) {
        l.g(item, "item");
        item.toCollectionItemView(null);
    }

    public final void A0(boolean z10) {
        BaseActivityFragment baseActivityFragment = this.f5237W;
        if (baseActivityFragment instanceof SearchLandingFragment) {
            ((SearchViewModel) ((SearchLandingFragment) baseActivityFragment).f48839b.getValue()).setShowSearchKeyboardAutomatically(Boolean.valueOf(z10));
        }
    }

    @Override // com.apple.android.music.common.r
    public final ArrayList L(int i10, CollectionItemView collectionItemView) {
        return N(collectionItemView, i10, null, null, null, null);
    }

    @Override // com.apple.android.music.common.S0
    public final void g(MediaEntity item, View view, int i10) {
        Title title;
        Title title2;
        l.g(item, "item");
        if (l.c(item.getType(), Type.MARKETING_ITEMS.getType())) {
            HashMap map = new HashMap();
            Attributes attributes = item.getAttributes();
            String stringForDisplay = null;
            map.put("title", (attributes == null || (title2 = attributes.getTitle()) == null) ? null : title2.getStringForDisplay());
            ArrayList arrayList = new ArrayList();
            HashMap mapB = B.b("id", "DismissX");
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.platter;
            mapB.put("locationType", clickTargetType);
            Attributes attributes2 = item.getAttributes();
            if (attributes2 != null && (title = attributes2.getTitle()) != null) {
                stringForDisplay = title.getStringForDisplay();
            }
            mapB.put("name", stringForDisplay);
            arrayList.add(mapB);
            com.apple.android.music.metrics.b.w(this.f5237W, clickTargetType, ClickEvent.ClickActionType.DISMISS, "DismissX", arrayList, map, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    @Override // com.apple.android.music.common.S0
    public final void j(MediaEntity item, View view, int i10, Bundle bundle) {
        SearchEvent.ActionType actionType;
        SearchEvent.ActionType actionType2;
        boolean z10;
        String name;
        EditorialNotes editorialNotes;
        Metrics metrics;
        l.g(item, "item");
        l.g(view, "view");
        int contentType = item.getContentType();
        if (contentType == 26 || contentType == 27 || contentType == 30 || contentType == 33 || contentType == 37) {
            A0(false);
            actionType = SearchEvent.ActionType.navigate;
            actionType2 = actionType;
        } else {
            if (contentType != 42) {
                switch (contentType) {
                    case 1:
                    case 2:
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        A0(false);
                        actionType = SearchEvent.ActionType.navigate;
                        actionType2 = actionType;
                        break;
                    default:
                        switch (contentType) {
                            case 8:
                            case 10:
                            case 11:
                            case 12:
                                A0(false);
                                actionType = SearchEvent.ActionType.navigate;
                                actionType2 = actionType;
                                break;
                            case 9:
                                break;
                            default:
                                switch (contentType) {
                                    case 14:
                                        break;
                                    case 15:
                                        A0(false);
                                        actionType = SearchEvent.ActionType.navigate;
                                        actionType2 = actionType;
                                        break;
                                    case 16:
                                        z(i10, view, MediaEntity.toCollectionItemView$default(item, null, 1, null));
                                        break;
                                    default:
                                        item.getContentType();
                                        actionType2 = null;
                                        break;
                                }
                                break;
                        }
                        break;
                }
                return;
            }
            actionType = SearchEvent.ActionType.play;
            actionType2 = actionType;
        }
        if (actionType2 == null || (view instanceof SearchView)) {
            z10 = false;
        } else {
            SearchEvent.TargetType targetType = SearchEvent.TargetType.Category;
            String id2 = item.getId();
            ArrayList arrayList = new ArrayList();
            HashMap map = new HashMap();
            map.put("id", item.getId());
            map.put("locationType", "category");
            map.put("locationPosition", Integer.valueOf(i10));
            String shortName = item.getShortName();
            if (shortName == null || shortName.length() == 0) {
                Attributes attributes = item.getAttributes();
                name = (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null) ? null : editorialNotes.getName();
            } else {
                name = item.getShortName();
            }
            map.put("name", name);
            N8.c.C0128c c0128c = N8.c.Companion;
            int contentType2 = item.getContentType();
            c0128c.getClass();
            z10 = false;
            map.put("kind", N8.c.C0128c.a(contentType2));
            arrayList.add(map);
            HashMap map2 = new HashMap();
            Map<String, String> map3 = this.f5238X;
            map2.put("id", map3 != null ? map3.get(item.getId()) : null);
            map2.put("locationType", "shelf");
            map2.put("locationPosition", 0);
            map2.put("name", "Browse Categories");
            Meta meta = item.getMeta();
            map2.put(Event.PAGE_DATA_SET_ID, (meta == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            arrayList.add(map2);
            com.apple.android.music.metrics.b.I(this.f5237W, actionType2, targetType, id2, "Category", arrayList, null, item.getId());
        }
        if (view instanceof SearchView) {
            A0(true);
            p.p(Q.a(view), R.id.recently_search_fragment, null, null, null, 14);
        } else if (!(item instanceof EditorialItem)) {
            z(i10, view, item.toCollectionItemView(null));
        } else {
            A0(z10);
            x0(item);
        }
    }

    @Override // com.apple.android.music.common.r
    public final boolean p0() {
        return true;
    }

    @Override // com.apple.android.music.common.S0
    public final boolean q(MediaEntity item, View view, int i10, Bundle bundle) {
        l.g(item, "item");
        l.g(view, "view");
        return s(i10, view, item.toCollectionItemView(null));
    }

    public final void z0(MediaEntity item, View view, Bundle bundle) {
        String str;
        String stringForDisplay;
        Title title;
        l.g(item, "item");
        if (l.c(item.getType(), Type.MARKETING_ITEMS.getType())) {
            Object obj = bundle.get("offer");
            l.e(obj, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.Offer");
            Offer offer = (Offer) obj;
            Object obj2 = bundle.get("offerType");
            l.e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj2;
            if (bundle.containsKey("clickField")) {
                Object obj3 = bundle.get("clickField");
                l.e(obj3, "null cannot be cast to non-null type kotlin.String");
                str = (String) obj3;
            } else {
                str = null;
            }
            if (this.f5237W == null || !bundle.containsKey("offer")) {
                return;
            }
            if (!str2.equals(OfferKt.BUY_OFFER)) {
                if (str2.equals(OfferKt.LINK_OFFER)) {
                    offer.getUrl();
                    offer.getProductCode();
                    if (offer.getUrl() == null || K() == null) {
                        return;
                    }
                    a1.l(offer.getProductCode());
                    BaseActivity baseActivityK = K();
                    l.f(baseActivityK, "getContext(...)");
                    if (C4153i.v(baseActivityK) && offer.getProductCode() == null) {
                        p.p(Q.a(view), R.id.offers_dialog_fragment, null, null, null, 14);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("url", offer.getUrl());
                        bundle2.putInt("fragment_requestcode", 1001);
                        p.p(Q.a(view), R.id.store_page_fragment_dialog, bundle2, null, null, 12);
                    }
                    ArrayList arrayList = new ArrayList();
                    HashMap mapB = B.b("id", "SeeAllPlans");
                    ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                    mapB.put("locationType", clickTargetType);
                    mapB.put("name", offer.getCallToActionLabel());
                    arrayList.add(mapB);
                    com.apple.android.music.metrics.b.v(K(), clickTargetType, ClickEvent.ClickActionType.NAVIGATE, "SeeAllPlans", arrayList);
                    return;
                }
                return;
            }
            HashMap map = new HashMap();
            map.put("buyParams", offer.getBuyParams());
            HashMap map2 = new HashMap();
            Metrics metrics = offer.getMetrics();
            map2.put("marketing.marketingItemId", metrics != null ? metrics.getMarketingItemId() : null);
            Metrics metrics2 = offer.getMetrics();
            map2.put("marketing.offerDecisionId", metrics2 != null ? metrics2.getOfferDecisionId() : null);
            Metrics metrics3 = offer.getMetrics();
            map2.put("marketing.notificationId", metrics3 != null ? metrics3.getNotificationId() : null);
            Metrics metrics4 = offer.getMetrics();
            map2.put("marketing.itemId", metrics4 != null ? metrics4.getItemId() : null);
            ArrayList arrayList2 = new ArrayList();
            HashMap map3 = new HashMap();
            Metrics metrics5 = offer.getMetrics();
            map3.put("id", metrics5 != null ? metrics5.getTargetId() : null);
            ClickEvent.ClickTargetType clickTargetType2 = ClickEvent.ClickTargetType.platter;
            map3.put("locationType", clickTargetType2);
            map3.put("kind", "upsell");
            if ("cta".equals(str)) {
                stringForDisplay = offer.getCallToActionLabel();
            } else {
                Attributes attributes = item.getAttributes();
                stringForDisplay = (attributes == null || (title = attributes.getTitle()) == null) ? null : title.getStringForDisplay();
            }
            map3.put("name", stringForDisplay);
            arrayList2.add(map3);
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.BUY;
            Metrics metrics6 = offer.getMetrics();
            com.apple.android.music.metrics.b.w(this.f5237W, clickTargetType2, clickActionType, metrics6 != null ? metrics6.getTargetId() : null, arrayList2, map, map2);
        }
    }

    @Override // com.apple.android.music.common.S0
    public final void a(String str) {
    }

    @Override // com.apple.android.music.common.S0
    public final void u(MediaEntity mediaEntity, View view, int i10) {
    }
}
