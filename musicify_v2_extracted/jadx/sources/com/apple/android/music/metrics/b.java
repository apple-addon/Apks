package com.apple.android.music.metrics;

import J3.B;
import N8.j;
import N8.q;
import N8.r;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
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
import com.apple.android.music.search.fragments.viewpager.C4063b;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import com.apple.android.music.utils.L0;
import com.apple.mediaservices.amskit.AMSException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private static final /* synthetic */ b[] $VALUES;
    public static final String ACTION_CONTEXT_BUTTON = "button";
    public static final String ACTION_CONTEXT_CONTEXTUAL_ACTION = "contextualAction";
    public static final b INSTANCE;
    private static final String TAG;
    private String currentPageContext;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends N8.d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f45419d;

        public a(String str) {
            this.f45419d = str;
        }

        @Override // N8.d
        public final ArrayList f() {
            ArrayList arrayListF = super.f();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(1);
            String targetName = ClickEvent.ClickTargetType.shelfItem.getTargetName();
            N8.c cVar = new N8.c();
            new ArrayList();
            cVar.f13212a = this.f45419d;
            cVar.f13213b = 0;
            cVar.f13214c = targetName;
            cVar.f13215d = null;
            cVar.f13216e = 0;
            cVar.f13217f = arrayList;
            cVar.f13218g = null;
            cVar.f13220i = null;
            cVar.f13221j = null;
            cVar.f13224n = null;
            cVar.f13225o = null;
            cVar.f13222k = arrayList2;
            cVar.f13226p = null;
            cVar.f13227q = null;
            cVar.f13228r = false;
            cVar.f13229s = false;
            cVar.l = null;
            cVar.f13223m = null;
            cVar.f13219h = null;
            cVar.f13230t = null;
            arrayListF.add(0, cVar);
            return arrayListF;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.metrics.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0545b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45420a;

        static {
            int[] iArr = new int[SearchEvent.ActionType.values().length];
            f45420a = iArr;
            try {
                iArr[SearchEvent.ActionType.hint.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45420a[SearchEvent.ActionType.trending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45420a[SearchEvent.ActionType.recent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45420a[SearchEvent.ActionType.submit.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45420a[SearchEvent.ActionType.input.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        b bVar = new b("INSTANCE", 0);
        INSTANCE = bVar;
        $VALUES = new b[]{bVar};
        TAG = b.class.getSimpleName();
    }

    public b() {
        throw null;
    }

    public static void A(Context context, MediaEntity mediaEntity, String str) {
        if (mediaEntity == null) {
            return;
        }
        HashMap map = new HashMap();
        int contentType = mediaEntity.getContentType();
        N8.c.Companion.getClass();
        map.put("kind", N8.c.C0128c.a(contentType));
        u(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.FAVORITE, mediaEntity.getId(), null, null, map, null, str);
    }

    public static void B(Context context, N8.d dVar) {
        if (dVar != null) {
            ArrayList arrayListF = dVar.f();
            if (arrayListF.isEmpty()) {
                return;
            }
            j.c().d(new ImpressionEvent(p(context), arrayListF));
        }
    }

    public static void C(Context context, CollectionItemView collectionItemView) {
        t(context, ClickEvent.ClickTargetType.listItem, ClickEvent.ClickActionType.NAVIGATE, collectionItemView.getId(), null, null, null);
    }

    public static void D(BaseActivity baseActivity, CollectionItemView collectionItemView, List list, String str, ClickEvent.ClickTargetType clickTargetType, Map map) {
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
            String strB = L0.b(baseActivity, collectionItemView.getContentType());
            if (!TextUtils.isEmpty(strB)) {
                map2.put("kind", strB);
            }
        }
        if (clickTargetType == null) {
            clickTargetType = ClickEvent.ClickTargetType.shelfItem;
        }
        t(baseActivity, clickTargetType, ClickEvent.ClickActionType.NAVIGATE, str, str2, list, map2);
    }

    public static void E(Context context, CollectionItemView collectionItemView, ClickEvent.ClickTargetType clickTargetType, List<Map<String, Object>> list, Pair<String, Object>... pairArr) {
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
        t(context, clickTargetType, ClickEvent.ClickActionType.PLAY, collectionItemView.getId(), collectionItemView.getUrl(), list, map);
    }

    public static void F(Context context, CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        ClickEvent.ClickTargetType clickTargetType;
        HashMap map = new HashMap();
        int contentType = collectionItemView.getContentType();
        N8.c.Companion.getClass();
        map.put("kind", N8.c.C0128c.a(contentType));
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
        u(context, clickTargetType, ClickEvent.ClickActionType.PLAY, collectionItemView.getId(), null, null, map, null, "track");
    }

    public static void G(Context context, CollectionItemView collectionItemView, String str, ClickEvent.ClickTargetType clickTargetType, String str2) {
        HashMap mapB = B.b("sectionName", str2);
        mapB.put("contentId", collectionItemView.getId());
        mapB.put("kind", Relationship.PLAYLIST_RELATIONSHIP_KEY);
        c.g(p(context), clickTargetType, ClickEvent.ClickActionType.SELECT, str, null, null, mapB, null, null, SelectPlaylistFragment.f38999x);
    }

    public static void H(Context context, CollectionItemView collectionItemView) {
        HashMap map = new HashMap();
        int contentType = collectionItemView.getContentType();
        N8.c.Companion.getClass();
        map.put("kind", N8.c.C0128c.a(contentType));
        u(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.REMOVE_DOWNLOAD_OR_FROM_LIBRARY, collectionItemView.getId(), null, null, map, null, ACTION_CONTEXT_BUTTON);
    }

    public static void I(BaseActivityFragment baseActivityFragment, SearchEvent.ActionType actionType, SearchEvent.TargetType targetType, String str, String str2, ArrayList arrayList, HashMap map, String str3) {
        String str4;
        HashMap map2 = map == null ? new HashMap() : map;
        map2.put("searchSection", "results");
        SearchEvent searchEvent = new SearchEvent(p(baseActivityFragment), actionType, targetType, str, null, null, arrayList, map2, Event.EventType.click);
        HashMap<String, Object> eventData = searchEvent.getEventData();
        if (str2 != null) {
            eventData.put("actionContext", str2);
        }
        eventData.put(Event.EVENT_VERSION, "5");
        Object obj = eventData.get("impressions");
        if (obj != null) {
            for (N8.c cVar : (List) obj) {
                if (cVar != null && (str4 = cVar.f13212a) != null) {
                    if (str4.equals(str3)) {
                        Map<String, String> map3 = cVar.f13220i;
                        if (map3 == null) {
                            cVar.f13220i = map2;
                        } else {
                            map3.putAll(map2);
                        }
                    }
                }
            }
        }
        j.c().d(searchEvent);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    public static void J(Object obj, String str, String str2, SearchEvent.ActionType actionType, int i10, HashMap map, String str3) {
        SearchEvent.TargetType targetType;
        SearchEvent.LocationType locationType;
        SearchEvent.TargetType targetType2;
        SearchEvent.LocationType locationType2;
        q qVarP;
        SearchEvent searchEvent;
        HashMap<String, Object> eventData;
        SearchEvent.TargetType targetType3;
        int i11 = C0545b.f45420a[actionType.ordinal()];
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
                qVarP = p(obj);
                if (qVarP == null) {
                    return;
                }
                searchEvent = new SearchEvent(qVarP, actionType, targetType2, locationType2, i10, str2, Event.EventType.search);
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
                j.c().d(searchEvent);
            }
            targetType = SearchEvent.TargetType.SearchTrendingItem;
            locationType = SearchEvent.LocationType.SearchTrendingSection;
        }
        targetType2 = targetType;
        locationType2 = locationType;
        qVarP = p(obj);
        if (qVarP == null) {
            return;
        }
        searchEvent = new SearchEvent(qVarP, actionType, targetType2, locationType2, i10, str2, Event.EventType.search);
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
        j.c().d(searchEvent);
    }

    public static void K(Context context, CollectionItemView collectionItemView, String str, ArrayList arrayList) {
        String roomUrl;
        if (collectionItemView != null) {
            roomUrl = collectionItemView.getRoomUrl();
            if (roomUrl == null) {
                roomUrl = collectionItemView.getUrl();
            }
        } else {
            roomUrl = null;
        }
        t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, str, roomUrl, arrayList, null);
    }

    public static void L(Context context, String str) {
        t(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHARE, str, null, null, ClickEvent.ClickActionDetail.SHARE.getActionDetail());
    }

    public static void M(BaseActivity baseActivity) {
        t(baseActivity, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SHARE, "share", null, null, ClickEvent.ClickActionDetail.SHARE.getActionDetail());
    }

    public static void N(Context context, CollectionItemView collectionItemView) {
        HashMap mapB = B.b("deleteFrom", "LibraryItem");
        if (collectionItemView != null) {
            mapB.put("kind", Integer.valueOf(collectionItemView.getKind()));
        }
        u(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "LibraryItem", null, null, mapB, null, "swipeMenu");
    }

    public static void O(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        String id2 = collectionItemView.getId();
        if (collectionItemView.isInLibrary()) {
            id2 = "LibraryItem";
        }
        u(baseActivity, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DOWNLOAD, id2, null, null, null, null, "swipeMenu");
    }

    public static void P(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        HashMap mapB = B.b("addTo", "EndOfQueue");
        if (collectionItemView != null) {
            mapB.put("kind", Integer.valueOf(collectionItemView.getKind()));
        }
        String id2 = collectionItemView.getId();
        if (collectionItemView.isInLibrary()) {
            id2 = "LibraryItem";
        }
        u(baseActivity, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, id2, null, null, mapB, null, "swipeMenu");
    }

    public static void Q(BaseActivity baseActivity, CollectionItemView collectionItemView) {
        HashMap mapB = B.b("addTo", "StartOfQueue");
        if (collectionItemView != null) {
            mapB.put("kind", Integer.valueOf(collectionItemView.getKind()));
        }
        String id2 = collectionItemView.getId();
        if (collectionItemView.isInLibrary()) {
            id2 = "LibraryItem";
        }
        u(baseActivity, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, id2, null, null, mapB, null, "swipeMenu");
    }

    public static void R(Context context, CollectionItemView collectionItemView, String str, ClickEvent.ClickActionType clickActionType, String str2) {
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
        arrayList.add(e(strValueOf, 0, clickTargetType.getTargetName(), null));
        arrayList.add(e(strValueOf, 1, "Shelf", str));
        t(context, clickTargetType, clickActionType, strValueOf, null, arrayList, map);
        B(context, new a(strValueOf));
    }

    public static void S(Context context, MediaEntity mediaEntity, String str) {
        if (mediaEntity == null) {
            return;
        }
        HashMap map = new HashMap();
        int contentType = mediaEntity.getContentType();
        N8.c.Companion.getClass();
        map.put("kind", N8.c.C0128c.a(contentType));
        u(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.UNFAVORITE, mediaEntity.getId(), null, null, map, null, str);
    }

    public static HashMap a(CollectionItemView collectionItemView, int i10, String str, String str2, String str3, String str4) {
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

    public static HashMap e(String str, int i10, String str2, String str3) {
        HashMap mapB = B.b("locationType", str2);
        mapB.put("locationPosition", Integer.valueOf(i10));
        mapB.put("id", str);
        if (str3 != null) {
            mapB.put("name", str3);
        }
        return mapB;
    }

    public static HashMap g(String str, int i10, String str2, String str3, String str4) {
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

    public static HashMap o(MediaEntity mediaEntity) {
        HashMap mapB = B.b("id", BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
        mapB.put("locationPosition", 0);
        mapB.put("locationType", "ContainerDetail");
        int contentType = mediaEntity.getContentType();
        N8.c.Companion.getClass();
        mapB.put("kind", N8.c.C0128c.a(contentType));
        mapB.put("name", mediaEntity.getTitle());
        return mapB;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00b5  */
    public static q p(Object obj) {
        LibraryFragment libraryFragment;
        G childFragmentManager;
        Search2ResultsPageFragment search2ResultsPageFragmentJ1;
        Search2LibraryFragment search2LibraryFragmentS1;
        C4063b c4063bT1;
        if (!(obj instanceof Activity) && (obj instanceof ComponentCallbacksC2867o) && (obj instanceof ContextThemeWrapper)) {
            obj = ((ContextThemeWrapper) obj).getBaseContext();
        }
        libraryDetailsPageFragment = null;
        LibraryDetailsPageFragment libraryDetailsPageFragment = null;
        if (obj instanceof TopNavigationActivity) {
            BaseActivityFragment baseActivityFragmentY0 = ((TopNavigationActivity) obj).Y0();
            if (baseActivityFragmentY0 instanceof SearchActivityBaseFragment) {
                SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) baseActivityFragmentY0;
                ViewPager2 viewPager2V1 = searchActivityBaseFragment.v1();
                if (viewPager2V1 != null && viewPager2V1.getCurrentItem() == 0 && (c4063bT1 = searchActivityBaseFragment.t1()) != null) {
                    return c4063bT1;
                }
                if (viewPager2V1 != null && viewPager2V1.getCurrentItem() == 1 && (search2LibraryFragmentS1 = searchActivityBaseFragment.s1()) != null) {
                    return search2LibraryFragmentS1;
                }
                Da.a aVar = (Da.a) (searchActivityBaseFragment.isAdded() ? searchActivityBaseFragment.getChildFragmentManager().E("SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG") : null);
                if (aVar != null) {
                    return aVar;
                }
            }
            if ((baseActivityFragmentY0 instanceof Search2ResultsPagerFragment) && (search2ResultsPageFragmentJ1 = ((Search2ResultsPagerFragment) baseActivityFragmentY0).J1()) != null) {
                return search2ResultsPageFragmentJ1;
            }
            if (baseActivityFragmentY0 != null) {
                return baseActivityFragmentY0;
            }
        } else if (obj instanceof LibraryDetailsFragment) {
            G childFragmentManager2 = ((LibraryDetailsFragment) obj).getChildFragmentManager();
            if (childFragmentManager2 != null) {
                ComponentCallbacksC2867o componentCallbacksC2867oE = childFragmentManager2.E("StaticLibraryDetailsFragment");
                if (componentCallbacksC2867oE instanceof LibraryDetailsPageFragment) {
                    libraryDetailsPageFragment = (LibraryDetailsPageFragment) componentCallbacksC2867oE;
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
                ArrayList arrayList = LibraryFragment.f43846m0;
                ComponentCallbacksC2867o componentCallbacksC2867oE2 = childFragmentManager.E("LibraryFragment");
                if (componentCallbacksC2867oE2 instanceof LibraryFragment) {
                    libraryFragment = (LibraryFragment) componentCallbacksC2867oE2;
                } else {
                    libraryFragment = null;
                }
            }
            if (libraryFragment != null) {
                p077d9.f fVar = libraryFragment.f43854a0;
                Object obj2 = fVar != null ? fVar.f56680j : null;
                if (obj2 instanceof q) {
                    return (q) obj2;
                }
            }
            if (obj != null) {
                return (q) obj;
            }
        } else {
            if (obj instanceof r) {
                return (r) obj;
            }
            if (obj instanceof q) {
                return (q) obj;
            }
        }
        return new N8.b();
    }

    public static String q(CollectionItemView collectionItemView) {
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

    public static void r(Context context, CollectionItemView collectionItemView) {
        HashMap map = new HashMap();
        int contentType = collectionItemView.getContentType();
        N8.c.Companion.getClass();
        map.put("kind", N8.c.C0128c.a(contentType));
        map.put("addTo", "Library");
        u(context, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.ADD, collectionItemView.getId(), null, null, map, null, ACTION_CONTEXT_BUTTON);
    }

    public static void s(BuyConfirmedEvent buyConfirmedEvent) {
        buyConfirmedEvent.collectData();
        j.c().d(buyConfirmedEvent);
    }

    public static void t(Context context, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, String str2, List<Map<String, Object>> list, Map<String, Object> map) {
        u(context, clickTargetType, clickActionType, str, str2, list, map, null, null);
    }

    public static void u(Context context, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, String str2, List<Map<String, Object>> list, Map<String, Object> map, String str3, String str4) {
        c.f(p(context), clickTargetType, clickActionType, str, str2, list, map, str3, str4);
    }

    public static void v(Context context, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, ArrayList arrayList) {
        t(context, clickTargetType, clickActionType, str, null, arrayList, null);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public static void w(q qVar, ClickEvent.ClickTargetType clickTargetType, ClickEvent.ClickActionType clickActionType, String str, ArrayList arrayList, HashMap map, HashMap map2) {
        if (qVar.getF48986g0()) {
            ClickEvent clickEvent = new ClickEvent(qVar, clickActionType, clickTargetType, str, null, arrayList, map, null);
            if (map2 != null) {
                for (String str2 : map2.keySet()) {
                    if (map2.get(str2) != null) {
                        clickEvent.getEventData().put(str2, map2.get(str2));
                    }
                }
            }
            j.c().d(clickEvent);
        }
    }

    public static void x(Context context, List<Map<String, Object>> list) {
        t(context, ClickEvent.ClickTargetType.bubbleTip, ClickEvent.ClickActionType.DISMISS, "close", null, list, null);
    }

    public static void y(Context context, String str, String str2, String str3, String str4, String[] strArr, String str5, String str6, String str7, HashMap map) {
        j.c().d(new L9.a(p(context), str, str2, str3, str4, strArr, str5, str6, str7, map));
    }

    public static void z(Context context, CollectionItemView collectionItemView, String str) {
        HashMap map = new HashMap();
        int contentType = collectionItemView.getContentType();
        N8.c.Companion.getClass();
        map.put("kind", N8.c.C0128c.a(contentType));
        c.f(p(context), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DOWNLOAD, collectionItemView.getId(), null, null, map, null, str);
    }

    public final void T(BaseActivity baseActivity) {
        String metricPageContext = baseActivity.getMetricPageContext();
        if (metricPageContext != null) {
            this.currentPageContext = metricPageContext;
        }
    }

    public final String n() {
        return this.currentPageContext;
    }
}
