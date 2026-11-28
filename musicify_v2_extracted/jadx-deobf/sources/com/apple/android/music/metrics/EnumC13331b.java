package com.apple.android.music.metrics;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.figarometrics.events.BuyConfirmedEvent;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.figarometrics.events.ImpressionEvent;
import com.apple.android.music.figarometrics.events.SearchEvent;
import com.apple.android.music.library.fragments.LibraryActivityFragment;
import com.apple.android.music.library.fragments.LibraryDetailsFragment;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.fragments.LibraryFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.search.fragments.viewpager.C14719b;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import com.apple.android.music.utils.C15506L0;
import com.apple.mediaservices.amskit.AMSException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p076Da.AbstractC0841a;
import p195J3.C2446B;
import p242L9.C3483a;
import p282N8.C3930b;
import p282N8.C3931c;
import p282N8.C3932d;
import p282N8.C3938j;
import p282N8.InterfaceC3945q;
import p282N8.InterfaceC3946r;
import p600d9.C18071f;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.metrics.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC13331b {
    private static final /* synthetic */ EnumC13331b[] $VALUES;
    public static final String ACTION_CONTEXT_BUTTON = "button";
    public static final String ACTION_CONTEXT_CONTEXTUAL_ACTION = "contextualAction";
    public static final EnumC13331b INSTANCE;
    private static final String TAG;
    private String currentPageContext;

    /* JADX INFO: renamed from: com.apple.android.music.metrics.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C3932d {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f46661d;

        public a(String str) {
            this.f46661d = str;
        }

        @Override // p282N8.C3932d
        /* JADX INFO: renamed from: f */
        public final ArrayList mo6033f() {
            ArrayList arrayListMo6033f = super.mo6033f();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(1);
            String targetName = ClickEvent.ClickTargetType.shelfItem.getTargetName();
            C3931c c3931c = new C3931c();
            new ArrayList();
            c3931c.f13379a = this.f46661d;
            c3931c.f13380b = 0;
            c3931c.f13381c = targetName;
            c3931c.f13382d = null;
            c3931c.f13383e = 0;
            c3931c.f13384f = arrayList;
            c3931c.f13385g = null;
            c3931c.f13387i = null;
            c3931c.f13388j = null;
            c3931c.f13392n = null;
            c3931c.f13393o = null;
            c3931c.f13389k = arrayList2;
            c3931c.f13394p = null;
            c3931c.f13395q = null;
            c3931c.f13396r = false;
            c3931c.f13397s = false;
            c3931c.f13390l = null;
            c3931c.f13391m = null;
            c3931c.f13386h = null;
            c3931c.f13398t = null;
            arrayListMo6033f.add(0, c3931c);
            return arrayListMo6033f;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.metrics.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f46662a;

        static {
            int[] iArr = new int[SearchEvent.ActionType.values().length];
            f46662a = iArr;
            try {
                iArr[SearchEvent.ActionType.hint.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46662a[SearchEvent.ActionType.trending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46662a[SearchEvent.ActionType.recent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46662a[SearchEvent.ActionType.submit.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46662a[SearchEvent.ActionType.input.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        EnumC13331b enumC13331b = new EnumC13331b("INSTANCE", 0);
        INSTANCE = enumC13331b;
        $VALUES = new EnumC13331b[]{enumC13331b};
        TAG = EnumC13331b.class.getSimpleName();
    }

    public EnumC13331b() {
        throw null;
    }

    /* JADX INFO: renamed from: A */
    public static void m16894A(Context context, MediaEntity mediaEntity, String str) {
        if (mediaEntity == null) {
            return;
        }
        HashMap map = new HashMap();
        int contentType = mediaEntity.getContentType();
        C3931c.Companion.getClass();
        map.put("kind", C3931c.c.m6024a(contentType));
        m16922u(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.FAVORITE, mediaEntity.getId(), null, null, map, null, str);
    }

    /* JADX INFO: renamed from: B */
    public static void m16895B(Context context, C3932d c3932d) {
        if (c3932d != null) {
            ArrayList arrayListMo6033f = c3932d.mo6033f();
            if (arrayListMo6033f.isEmpty()) {
                return;
            }
            C3938j.m6044c().m6046d(new ImpressionEvent(m16917p(context), arrayListMo6033f));
        }
    }

    /* JADX INFO: renamed from: C */
    public static void m16896C(Context context, CollectionItemView collectionItemView) {
        m16921t(context, ClickEvent.ClickTargetType.listItem, ClickEvent.ClickActionType.NAVIGATE, collectionItemView.getId(), null, null, null);
    }

    /* JADX INFO: renamed from: D */
    public static void m16897D(BaseActivity baseActivity, CollectionItemView collectionItemView, List list, String str, ClickEvent.ClickTargetType clickTargetType, Map map) {
        String roomUrl = collectionItemView.getRoomUrl();
        if (roomUrl == null) {
            roomUrl = collectionItemView.getUrl();
        }
        String str2 = roomUrl;
        HashMap map2 = new HashMap();
        map2.put("navigateTo", collectionItemView.getTitle());
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put((String) entry.getKey(), entry.getValue());
            }
        }
        if (baseActivity != null) {
            String strM19367b = C15506L0.m19367b(baseActivity, collectionItemView.getContentType());
            if (!TextUtils.isEmpty(strM19367b)) {
                map2.put("kind", strM19367b);
            }
        }
        if (clickTargetType == null) {
            clickTargetType = ClickEvent.ClickTargetType.shelfItem;
        }
        m16921t(baseActivity, clickTargetType, ClickEvent.ClickActionType.NAVIGATE, str, str2, list, map2);
    }

    /* JADX INFO: renamed from: E */
    public static void m16898E(Context context, CollectionItemView collectionItemView, ClickEvent.ClickTargetType clickTargetType, List<Map<String, Object>> list, Pair<String, Object>... pairArr) {
        HashMap map;
        Collection<CollectionItemView> socialProfiles = collectionItemView.getSocialProfiles();
        if (socialProfiles == null || socialProfiles.size() <= 0) {
            map = null;
        } else {
            int size = socialProfiles.size();
            map = new HashMap();
            map.put("badgeCount", Integer.valueOf(size));
        }
        if (pairArr != null && pairArr.length > 0) {
            if (map == null) {
                map = new HashMap();
            }
            for (Pair<String, Object> pair : pairArr) {
                if (pair != null) {
                    map.put((String) pair.first, pair.second);
                }
            }
        }
        m16921t(context, clickTargetType, ClickEvent.ClickActionType.PLAY, collectionItemView.getId(), collectionItemView.getUrl(), list, map);
    }

    /* JADX INFO: renamed from: F */
    public static void m16899F(Context context, CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        ClickEvent.ClickTargetType clickTargetType;
        HashMap map = new HashMap();
        int contentType = collectionItemView.getContentType();
        C3931c.Companion.getClass();
        map.put("kind", C3931c.c.m6024a(contentType));
        if (collectionItemView2 == null) {
            clickTargetType = ClickEvent.ClickTargetType.button;
        } else {
            int contentType2 = collectionItemView2.getContentType();
            if (contentType2 != 3) {
                clickTargetType = contentType2 != 4 ? ClickEvent.ClickTargetType.button : ClickEvent.ClickTargetType.playlistDetail;
            } else {
                clickTargetType = ClickEvent.ClickTargetType.albumDetail;
            }
        }
        m16922u(context, clickTargetType, ClickEvent.ClickActionType.PLAY, collectionItemView.getId(), null, null, map, null, "track");
    }

    /* JADX INFO: renamed from: G */
    public static void m16900G(Context context, CollectionItemView collectionItemView, String str, ClickEvent.ClickTargetType clickTargetType, String str2) {
        HashMap mapM3848b = C2446B.m3848b("sectionName", str2);
        mapM3848b.put("contentId", collectionItemView.getId());
        mapM3848b.put("kind", Relationship.PLAYLIST_RELATIONSHIP_KEY);
        C13332c.m16936g(m16917p(context), clickTargetType, ClickEvent.ClickActionType.SELECT, str, null, null, mapM3848b, null, null, SelectPlaylistFragment.f40174x);
    }

    /* JADX INFO: renamed from: H */
    public static void m16901H(Context context, CollectionItemView collectionItemView) {
        HashMap map = new HashMap();
        int contentType = collectionItemView.getContentType();
        C3931c.Companion.getClass();
        map.put("kind", C3931c.c.m6024a(contentType));
        m16922u(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.REMOVE_DOWNLOAD_OR_FROM_LIBRARY, collectionItemView.getId(), null, null, map, null, ACTION_CONTEXT_BUTTON);
    }

    /* JADX INFO: renamed from: I */
    public static void m16902I(BaseActivityFragment baseActivityFragment, SearchEvent.ActionType actionType, SearchEvent.TargetType targetType, String str, String str2, ArrayList arrayList, HashMap map, String str3) {
        String str4;
        HashMap map2 = map == null ? new HashMap() : map;
        map2.put("searchSection", "results");
        SearchEvent searchEvent = new SearchEvent(m16917p(baseActivityFragment), actionType, targetType, str, null, null, arrayList, map2, Event.EventType.click);
        HashMap<String, Object> eventData = searchEvent.getEventData();
        if (str2 != null) {
            eventData.put("actionContext", str2);
        }
        eventData.put(Event.EVENT_VERSION, "5");
        Object obj = eventData.get("impressions");
        if (obj != null) {
            for (C3931c c3931c : (List) obj) {
                if (c3931c != null && (str4 = c3931c.f13379a) != null) {
                    if (str4.equals(str3)) {
                        Map<String, String> map3 = c3931c.f13387i;
                        if (map3 == null) {
                            c3931c.f13387i = map2;
                        } else {
                            map3.putAll(map2);
                        }
                    }
                }
            }
        }
        C3938j.m6044c().m6046d(searchEvent);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX INFO: renamed from: J */
    public static void m16903J(Object obj, String str, String str2, SearchEvent.ActionType actionType, int i10, HashMap map, String str3) {
        SearchEvent.TargetType targetType;
        SearchEvent.LocationType locationType;
        SearchEvent.TargetType targetType2;
        SearchEvent.LocationType locationType2;
        InterfaceC3945q interfaceC3945qM16917p;
        SearchEvent searchEvent;
        HashMap<String, Object> eventData;
        SearchEvent.TargetType targetType3;
        int i11 = b.f46662a[actionType.ordinal()];
        if (i11 == 1) {
            targetType = SearchEvent.TargetType.HintListItem;
            locationType = SearchEvent.LocationType.HintList;
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 4) {
                        targetType3 = SearchEvent.TargetType.button;
                    } else if (i11 != 5) {
                        targetType2 = null;
                        locationType2 = null;
                    } else {
                        targetType3 = SearchEvent.TargetType.key;
                    }
                    targetType2 = targetType3;
                    locationType2 = null;
                } else {
                    targetType = SearchEvent.TargetType.SearchRecentsItem;
                    locationType = SearchEvent.LocationType.SearchRecentsSection;
                }
                interfaceC3945qM16917p = m16917p(obj);
                if (interfaceC3945qM16917p == null) {
                    return;
                }
                searchEvent = new SearchEvent(interfaceC3945qM16917p, actionType, targetType2, locationType2, i10, str2, Event.EventType.search);
                eventData = searchEvent.getEventData();
                if (str != null) {
                    eventData.put("targetId", str);
                }
                if (str2 != null) {
                    eventData.put("term", str2);
                }
                if (str3 != null) {
                    eventData.put("actionContext", str3);
                }
                if (map != null) {
                    eventData.put("actionDetails", map);
                }
                if (searchEvent.getEventData() != null) {
                    searchEvent.getEventData().put(SearchEvent.SEARCH_URL, "");
                    searchEvent.getEventData().put(Event.PAGE_URL, null);
                }
                C3938j.m6044c().m6046d(searchEvent);
            }
            targetType = SearchEvent.TargetType.SearchTrendingItem;
            locationType = SearchEvent.LocationType.SearchTrendingSection;
        }
        targetType2 = targetType;
        locationType2 = locationType;
        interfaceC3945qM16917p = m16917p(obj);
        if (interfaceC3945qM16917p == null) {
            return;
        }
        searchEvent = new SearchEvent(interfaceC3945qM16917p, actionType, targetType2, locationType2, i10, str2, Event.EventType.search);
        eventData = searchEvent.getEventData();
        if (str != null) {
            eventData.put("targetId", str);
        }
        if (str2 != null) {
            eventData.put("term", str2);
        }
        if (str3 != null) {
            eventData.put("actionContext", str3);
        }
        if (map != null) {
            eventData.put("actionDetails", map);
        }
        if (searchEvent.getEventData() != null) {
            searchEvent.getEventData().put(SearchEvent.SEARCH_URL, "");
            searchEvent.getEventData().put(Event.PAGE_URL, null);
        }
        C3938j.m6044c().m6046d(searchEvent);
    }

    /* JADX INFO: renamed from: K */
    public static void m16904K(Context context, CollectionItemView collectionItemView, String str, ArrayList arrayList) {
        String roomUrl;
        if (collectionItemView != null) {
            roomUrl = collectionItemView.getRoomUrl();
            if (roomUrl == null) {
                roomUrl = collectionItemView.getUrl();
            }
        } else {
            roomUrl = null;
        }
        m16921t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, str, roomUrl, arrayList, null);
    }

    /* JADX INFO: renamed from: L */
    public static void m16905L(Context context, String str) {
        m16921t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHARE, str, null, null, ClickEvent.ClickActionDetail.SHARE.getActionDetail());
    }

    /* JADX INFO: renamed from: M */
    public static void m16906M(BaseActivity baseActivity) {
        m16921t(baseActivity, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHARE, "share", null, null, ClickEvent.ClickActionDetail.SHARE.getActionDetail());
    }

    /* JADX INFO: renamed from: N */
    public static void m16907N(Context context, CollectionItemView collectionItemView) {
        HashMap mapM3848b = C2446B.m3848b("deleteFrom", "LibraryItem");
        if (collectionItemView != null) {
            mapM3848b.put("kind", Integer.valueOf(collectionItemView.getKind()));
        }
        m16922u(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "LibraryItem", null, null, mapM3848b, null, "swipeMenu");
    }

    /* JADX INFO: renamed from: O */
    public static void m16908O(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        String id2 = collectionItemView.getId();
        if (collectionItemView.isInLibrary()) {
            id2 = "LibraryItem";
        }
        m16922u(baseActivity, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DOWNLOAD, id2, null, null, null, null, "swipeMenu");
    }

    /* JADX INFO: renamed from: P */
    public static void m16909P(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        HashMap mapM3848b = C2446B.m3848b("addTo", "EndOfQueue");
        if (collectionItemView != null) {
            mapM3848b.put("kind", Integer.valueOf(collectionItemView.getKind()));
        }
        String id2 = collectionItemView.getId();
        if (collectionItemView.isInLibrary()) {
            id2 = "LibraryItem";
        }
        m16922u(baseActivity, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, id2, null, null, mapM3848b, null, "swipeMenu");
    }

    /* JADX INFO: renamed from: Q */
    public static void m16910Q(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        HashMap mapM3848b = C2446B.m3848b("addTo", "StartOfQueue");
        if (collectionItemView != null) {
            mapM3848b.put("kind", Integer.valueOf(collectionItemView.getKind()));
        }
        String id2 = collectionItemView.getId();
        if (collectionItemView.isInLibrary()) {
            id2 = "LibraryItem";
        }
        m16922u(baseActivity, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, id2, null, null, mapM3848b, null, "swipeMenu");
    }

    /* JADX INFO: renamed from: R */
    public static void m16911R(Context context, CollectionItemView collectionItemView, String str, ClickEvent.ClickActionType clickActionType, String str2) {
        HashMap map;
        String strValueOf = String.valueOf(collectionItemView.getReportingAdamId());
        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
        if (clickActionType.equals(ClickEvent.ClickActionType.ADD)) {
            HashMap map2 = new HashMap();
            map2.put("kind", Relationship.SONG_RELATIONSHIP_KEY);
            map2.put("addTo", Relationship.PLAYLIST_RELATIONSHIP_KEY);
            map2.put("sectionName", str);
            map2.put("contentId", str2);
            map = map2;
        } else {
            map = null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(m16914e(strValueOf, 0, clickTargetType.getTargetName(), null));
        arrayList.add(m16914e(strValueOf, 1, "Shelf", str));
        m16921t(context, clickTargetType, clickActionType, strValueOf, null, arrayList, map);
        m16895B(context, new a(strValueOf));
    }

    /* JADX INFO: renamed from: S */
    public static void m16912S(Context context, MediaEntity mediaEntity, String str) {
        if (mediaEntity == null) {
            return;
        }
        HashMap map = new HashMap();
        int contentType = mediaEntity.getContentType();
        C3931c.Companion.getClass();
        map.put("kind", C3931c.c.m6024a(contentType));
        m16922u(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.UNFAVORITE, mediaEntity.getId(), null, null, map, null, str);
    }

    /* JADX INFO: renamed from: a */
    public static HashMap m16913a(CollectionItemView collectionItemView, int i10, String str, String str2, String str3, String str4) {
        if (collectionItemView == null) {
            return null;
        }
        HashMap map = new HashMap();
        if (str != null) {
            map.put("locationType", str);
        }
        if (str4 != null) {
            map.put(Event.PAGE_DATA_SET_ID, str4);
        }
        if (str2 != null) {
            map.put("heading", str2);
        }
        if (str3 != null) {
            map.put(AMSException.ErrorDescription, str3);
        }
        map.put("locationPosition", Integer.valueOf(i10));
        map.put("id", collectionItemView.getId());
        if (collectionItemView.getKind() != 0) {
            map.put("fcKind", Integer.valueOf(collectionItemView.getKind()));
        }
        map.put("name", collectionItemView.getTitle());
        return map;
    }

    /* JADX INFO: renamed from: e */
    public static HashMap m16914e(String str, int i10, String str2, String str3) {
        HashMap mapM3848b = C2446B.m3848b("locationType", str2);
        mapM3848b.put("locationPosition", Integer.valueOf(i10));
        mapM3848b.put("id", str);
        if (str3 != null) {
            mapM3848b.put("name", str3);
        }
        return mapM3848b;
    }

    /* JADX INFO: renamed from: g */
    public static HashMap m16915g(String str, int i10, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        if (str != null) {
            map.put("id", str);
        }
        map.put("locationType", str2);
        map.put("locationPosition", Integer.valueOf(i10));
        if (str3 != null) {
            map.put("name", str3);
        }
        if (str4 != null) {
            map.put("kind", str4);
        }
        return map;
    }

    /* JADX INFO: renamed from: o */
    public static HashMap m16916o(MediaEntity mediaEntity) {
        HashMap mapM3848b = C2446B.m3848b("id", BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
        mapM3848b.put("locationPosition", 0);
        mapM3848b.put("locationType", "ContainerDetail");
        int contentType = mediaEntity.getContentType();
        C3931c.Companion.getClass();
        mapM3848b.put("kind", C3931c.c.m6024a(contentType));
        mapM3848b.put("name", mediaEntity.getTitle());
        return mapM3848b;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    /* JADX INFO: renamed from: p */
    public static InterfaceC3945q m16917p(Object obj) {
        LibraryFragment libraryFragment;
        AbstractC8989G childFragmentManager;
        Search2ResultsPageFragment search2ResultsPageFragmentM18904J1;
        Search2LibraryFragment search2LibraryFragmentM18908s1;
        C14719b c14719bM18909t1;
        if (!(obj instanceof Activity) && (obj instanceof ComponentCallbacksC9028o) && (obj instanceof ContextThemeWrapper)) {
            obj = ((ContextThemeWrapper) obj).getBaseContext();
        }
        libraryDetailsPageFragment = null;
        LibraryDetailsPageFragment libraryDetailsPageFragment = null;
        if (obj instanceof TopNavigationActivity) {
            BaseActivityFragment baseActivityFragmentMo15792Y0 = ((TopNavigationActivity) obj).mo15792Y0();
            if (baseActivityFragmentMo15792Y0 instanceof SearchActivityBaseFragment) {
                SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) baseActivityFragmentMo15792Y0;
                ViewPager2 viewPager2M18911v1 = searchActivityBaseFragment.m18911v1();
                if (viewPager2M18911v1 != null && viewPager2M18911v1.getCurrentItem() == 0 && (c14719bM18909t1 = searchActivityBaseFragment.m18909t1()) != null) {
                    return c14719bM18909t1;
                }
                if (viewPager2M18911v1 != null && viewPager2M18911v1.getCurrentItem() == 1 && (search2LibraryFragmentM18908s1 = searchActivityBaseFragment.m18908s1()) != null) {
                    return search2LibraryFragmentM18908s1;
                }
                AbstractC0841a abstractC0841a = (AbstractC0841a) (searchActivityBaseFragment.isAdded() ? searchActivityBaseFragment.getChildFragmentManager().m12158E("SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG") : null);
                if (abstractC0841a != null) {
                    return abstractC0841a;
                }
            }
            if ((baseActivityFragmentMo15792Y0 instanceof Search2ResultsPagerFragment) && (search2ResultsPageFragmentM18904J1 = ((Search2ResultsPagerFragment) baseActivityFragmentMo15792Y0).m18904J1()) != null) {
                return search2ResultsPageFragmentM18904J1;
            }
            if (baseActivityFragmentMo15792Y0 != null) {
                return baseActivityFragmentMo15792Y0;
            }
        } else if (obj instanceof LibraryDetailsFragment) {
            AbstractC8989G childFragmentManager2 = ((LibraryDetailsFragment) obj).getChildFragmentManager();
            if (childFragmentManager2 != null) {
                ComponentCallbacksC9028o componentCallbacksC9028oM12158E = childFragmentManager2.m12158E("StaticLibraryDetailsFragment");
                if (componentCallbacksC9028oM12158E instanceof LibraryDetailsPageFragment) {
                    libraryDetailsPageFragment = (LibraryDetailsPageFragment) componentCallbacksC9028oM12158E;
                }
            }
            if (libraryDetailsPageFragment != null) {
                return libraryDetailsPageFragment;
            }
        } else if (obj instanceof LibraryActivityFragment) {
            LibraryActivityFragment libraryActivityFragment = (LibraryActivityFragment) obj;
            if (libraryActivityFragment.getActivity() == null || libraryActivityFragment.getActivity().isFinishing() || (childFragmentManager = libraryActivityFragment.getChildFragmentManager()) == null) {
                libraryFragment = null;
            } else {
                ArrayList arrayList = LibraryFragment.f45072m0;
                ComponentCallbacksC9028o componentCallbacksC9028oM12158E2 = childFragmentManager.m12158E("LibraryFragment");
                if (componentCallbacksC9028oM12158E2 instanceof LibraryFragment) {
                    libraryFragment = (LibraryFragment) componentCallbacksC9028oM12158E2;
                } else {
                    libraryFragment = null;
                }
            }
            if (libraryFragment != null) {
                C18071f c18071f = libraryFragment.f45080a0;
                Object obj2 = c18071f != null ? c18071f.f58185j : null;
                if (obj2 instanceof InterfaceC3945q) {
                    return (InterfaceC3945q) obj2;
                }
            }
            if (obj != null) {
                return (InterfaceC3945q) obj;
            }
        } else {
            if (obj instanceof InterfaceC3946r) {
                return (InterfaceC3946r) obj;
            }
            if (obj instanceof InterfaceC3945q) {
                return (InterfaceC3945q) obj;
            }
        }
        return new C3930b();
    }

    /* JADX INFO: renamed from: q */
    public static String m16918q(CollectionItemView collectionItemView) {
        int contentType = collectionItemView.getContentType();
        if (contentType == 1 || contentType == 36) {
            return Relationship.SONG_RELATIONSHIP_KEY;
        }
        if (contentType == 3) {
            return Relationship.ALBUM_RELATIONSHIP_KEY;
        }
        if (contentType == 4) {
            return Relationship.PLAYLIST_RELATIONSHIP_KEY;
        }
        collectionItemView.getContentType();
        return "";
    }

    /* JADX INFO: renamed from: r */
    public static void m16919r(Context context, CollectionItemView collectionItemView) {
        HashMap map = new HashMap();
        int contentType = collectionItemView.getContentType();
        C3931c.Companion.getClass();
        map.put("kind", C3931c.c.m6024a(contentType));
        map.put("addTo", "Library");
        m16922u(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, collectionItemView.getId(), null, null, map, null, ACTION_CONTEXT_BUTTON);
    }

    /* JADX INFO: renamed from: s */
    public static void m16920s(BuyConfirmedEvent buyConfirmedEvent) {
        buyConfirmedEvent.collectData();
        C3938j.m6044c().m6046d(buyConfirmedEvent);
    }

    /* JADX INFO: renamed from: t */
    public static void m16921t(Context context, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, String str2, List<Map<String, Object>> list, Map<String, Object> map) {
        m16922u(context, clickTargetType, clickActionType, str, str2, list, map, null, null);
    }

    /* JADX INFO: renamed from: u */
    public static void m16922u(Context context, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, String str2, List<Map<String, Object>> list, Map<String, Object> map, String str3, String str4) {
        C13332c.m16935f(m16917p(context), clickTargetType, clickActionType, str, str2, list, map, str3, str4);
    }

    /* JADX INFO: renamed from: v */
    public static void m16923v(Context context, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, ArrayList arrayList) {
        m16921t(context, clickTargetType, clickActionType, str, null, arrayList, null);
    }

    public static EnumC13331b valueOf(String str) {
        return (EnumC13331b) Enum.valueOf(EnumC13331b.class, str);
    }

    public static EnumC13331b[] values() {
        return (EnumC13331b[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: w */
    public static void m16924w(InterfaceC3945q interfaceC3945q, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, ArrayList arrayList, HashMap map, HashMap map2) {
        if (interfaceC3945q.getF50353g0()) {
            ClickEvent clickEvent = new ClickEvent(interfaceC3945q, clickActionType, clickTargetType, str, null, arrayList, map, null);
            if (map2 != null) {
                for (String str2 : map2.keySet()) {
                    if (map2.get(str2) != null) {
                        clickEvent.getEventData().put(str2, map2.get(str2));
                    }
                }
            }
            C3938j.m6044c().m6046d(clickEvent);
        }
    }

    /* JADX INFO: renamed from: x */
    public static void m16925x(Context context, List<Map<String, Object>> list) {
        m16921t(context, ClickEvent.ClickTargetType.bubbleTip, ClickEvent.ClickActionType.DISMISS, "close", null, list, null);
    }

    /* JADX INFO: renamed from: y */
    public static void m16926y(Context context, String str, String str2, String str3, String str4, String[] strArr, String str5, String str6, String str7, HashMap map) {
        C3938j.m6044c().m6046d(new C3483a(m16917p(context), str, str2, str3, str4, strArr, str5, str6, str7, map));
    }

    /* JADX INFO: renamed from: z */
    public static void m16927z(Context context, CollectionItemView collectionItemView, String str) {
        HashMap map = new HashMap();
        int contentType = collectionItemView.getContentType();
        C3931c.Companion.getClass();
        map.put("kind", C3931c.c.m6024a(contentType));
        C13332c.m16935f(m16917p(context), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DOWNLOAD, collectionItemView.getId(), null, null, map, null, str);
    }

    /* JADX INFO: renamed from: T */
    public final void m16928T(BaseActivity baseActivity) {
        String metricPageContext = baseActivity.getMetricPageContext();
        if (metricPageContext != null) {
            this.currentPageContext = metricPageContext;
        }
    }

    /* JADX INFO: renamed from: n */
    public final String m16929n() {
        return this.currentPageContext;
    }
}
