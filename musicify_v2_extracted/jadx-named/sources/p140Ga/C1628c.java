package p140Ga;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.InterfaceC11585S0;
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
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.search.SearchViewModel;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.utils.C15564i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p262M9.C3671p;
import p282N8.C3931c;
import p298O4.C4360Q;
import p712ja.C19418a1;

/* JADX INFO: renamed from: Ga.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1628c extends C1630e implements InterfaceC11585S0 {

    /* JADX INFO: renamed from: W */
    public final BaseActivityFragment f5275W;

    /* JADX INFO: renamed from: X */
    public Map<String, String> f5276X;

    public C1628c(BaseActivityFragment baseActivityFragment) {
        super(baseActivityFragment, false);
        this.f5275W = baseActivityFragment;
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: A */
    public final void mo2716A(MediaEntity item, View view) {
        C19981l.m26525g(item, "item");
        item.toCollectionItemView(null);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m2724A0(boolean z10) {
        BaseActivityFragment baseActivityFragment = this.f5275W;
        if (baseActivityFragment instanceof SearchLandingFragment) {
            ((SearchViewModel) ((SearchLandingFragment) baseActivityFragment).f50204b.getValue()).setShowSearchKeyboardAutomatically(Boolean.valueOf(z10));
        }
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: L */
    public final ArrayList mo2725L(int i10, CollectionItemView collectionItemView) {
        return m16069N(collectionItemView, i10, null, null, null, null);
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: g */
    public final void mo2718g(MediaEntity item, View view, int i10) {
        Title title;
        Title title2;
        C19981l.m26525g(item, "item");
        if (C19981l.m26521c(item.getType(), Type.MARKETING_ITEMS.getType())) {
            HashMap map = new HashMap();
            Attributes attributes = item.getAttributes();
            String stringForDisplay = null;
            map.put("title", (attributes == null || (title2 = attributes.getTitle()) == null) ? null : title2.getStringForDisplay());
            ArrayList arrayList = new ArrayList();
            HashMap mapM3848b = C2446B.m3848b("id", "DismissX");
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.platter;
            mapM3848b.put("locationType", clickTargetType);
            Attributes attributes2 = item.getAttributes();
            if (attributes2 != null && (title = attributes2.getTitle()) != null) {
                stringForDisplay = title.getStringForDisplay();
            }
            mapM3848b.put("name", stringForDisplay);
            arrayList.add(mapM3848b);
            EnumC13331b.m16924w(this.f5275W, clickTargetType, ClickEvent.ClickActionType.DISMISS, "DismissX", arrayList, map, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: j */
    public final void mo2719j(MediaEntity item, View view, int i10, Bundle bundle) {
        SearchEvent.ActionType actionType;
        SearchEvent.ActionType actionType2;
        boolean z10;
        String name;
        EditorialNotes editorialNotes;
        Metrics metrics;
        C19981l.m26525g(item, "item");
        C19981l.m26525g(view, "view");
        int contentType = item.getContentType();
        if (contentType == 26 || contentType == 27 || contentType == 30 || contentType == 33 || contentType == 37) {
            m2724A0(false);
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
                        m2724A0(false);
                        actionType = SearchEvent.ActionType.navigate;
                        actionType2 = actionType;
                        break;
                    default:
                        switch (contentType) {
                            case 8:
                            case 10:
                            case 11:
                            case 12:
                                m2724A0(false);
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
                                        m2724A0(false);
                                        actionType = SearchEvent.ActionType.navigate;
                                        actionType2 = actionType;
                                        break;
                                    case 16:
                                        mo2737z(i10, view, MediaEntity.toCollectionItemView$default(item, null, 1, null));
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
            C3931c.c cVar = C3931c.Companion;
            int contentType2 = item.getContentType();
            cVar.getClass();
            z10 = false;
            map.put("kind", C3931c.c.m6024a(contentType2));
            arrayList.add(map);
            HashMap map2 = new HashMap();
            Map<String, String> map3 = this.f5276X;
            map2.put("id", map3 != null ? map3.get(item.getId()) : null);
            map2.put("locationType", "shelf");
            map2.put("locationPosition", 0);
            map2.put("name", "Browse Categories");
            Meta meta = item.getMeta();
            map2.put(Event.PAGE_DATA_SET_ID, (meta == null || (metrics = meta.getMetrics()) == null) ? null : metrics.getRecoId());
            arrayList.add(map2);
            EnumC13331b.m16902I(this.f5275W, actionType2, targetType, id2, "Category", arrayList, null, item.getId());
        }
        if (view instanceof SearchView) {
            m2724A0(true);
            C3671p.m5699p(C4360Q.m6690a(view), R.id.recently_search_fragment, null, null, null, 14);
        } else if (!(item instanceof EditorialItem)) {
            mo2737z(i10, view, item.toCollectionItemView(null));
        } else {
            m2724A0(z10);
            m2735x0(item);
        }
    }

    @Override // com.apple.android.music.common.C11931r
    /* JADX INFO: renamed from: p0 */
    public final boolean mo2720p0() {
        return true;
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: q */
    public final boolean mo2721q(MediaEntity item, View view, int i10, Bundle bundle) {
        C19981l.m26525g(item, "item");
        C19981l.m26525g(view, "view");
        return mo15846s(i10, view, item.toCollectionItemView(null));
    }

    /* JADX INFO: renamed from: z0 */
    public final void m2726z0(MediaEntity item, View view, Bundle bundle) {
        String str;
        String stringForDisplay;
        Title title;
        C19981l.m26525g(item, "item");
        if (C19981l.m26521c(item.getType(), Type.MARKETING_ITEMS.getType())) {
            Object obj = bundle.get("offer");
            C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.Offer");
            Offer offer = (Offer) obj;
            Object obj2 = bundle.get("offerType");
            C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj2;
            if (bundle.containsKey("clickField")) {
                Object obj3 = bundle.get("clickField");
                C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.String");
                str = (String) obj3;
            } else {
                str = null;
            }
            if (this.f5275W == null || !bundle.containsKey("offer")) {
                return;
            }
            if (!str2.equals(OfferKt.BUY_OFFER)) {
                if (str2.equals(OfferKt.LINK_OFFER)) {
                    offer.getUrl();
                    offer.getProductCode();
                    if (offer.getUrl() == null || m16067K() == null) {
                        return;
                    }
                    C19418a1.m25771l(offer.getProductCode());
                    BaseActivity baseActivityM16067K = m16067K();
                    C19981l.m26524f(baseActivityM16067K, "getContext(...)");
                    if (C15564i.m19439v(baseActivityM16067K) && offer.getProductCode() == null) {
                        C3671p.m5699p(C4360Q.m6690a(view), R.id.offers_dialog_fragment, null, null, null, 14);
                    } else {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("url", offer.getUrl());
                        bundle2.putInt("fragment_requestcode", 1001);
                        C3671p.m5699p(C4360Q.m6690a(view), R.id.store_page_fragment_dialog, bundle2, null, null, 12);
                    }
                    ArrayList arrayList = new ArrayList();
                    HashMap mapM3848b = C2446B.m3848b("id", "SeeAllPlans");
                    ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                    mapM3848b.put("locationType", clickTargetType);
                    mapM3848b.put("name", offer.getCallToActionLabel());
                    arrayList.add(mapM3848b);
                    EnumC13331b.m16923v(m16067K(), clickTargetType, ClickEvent.ClickActionType.NAVIGATE, "SeeAllPlans", arrayList);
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
            EnumC13331b.m16924w(this.f5275W, clickTargetType2, clickActionType, metrics6 != null ? metrics6.getTargetId() : null, arrayList2, map, map2);
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: a */
    public final void mo2717a(String str) {
    }

    @Override // com.apple.android.music.common.InterfaceC11585S0
    /* JADX INFO: renamed from: u */
    public final void mo2722u(MediaEntity mediaEntity, View view, int i10) {
    }
}
