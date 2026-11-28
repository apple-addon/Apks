package p897uc;

import ai.C8540q;
import ai.C8541r;
import android.content.Context;
import bi.C10056H;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.events.RecentlyPlayedUpdateEvent;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.RecommendationType;
import com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.widget.RecentlyPlayedWidgetProvider;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20638m;
import mc.C20611H;
import mc.C20618O;
import mc.C20634i;
import p149Gj.C1708A;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p347Qb.C4777a;
import p520Z2.AbstractC8116f0;
import p753lh.C20390b;

/* JADX INFO: renamed from: uc.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23453J extends AbstractC20638m {

    /* JADX INFO: renamed from: c */
    public static final C23453J f78323c = new C23453J();

    /* JADX INFO: renamed from: d */
    public static final String f78324d = C23453J.class.getSimpleName();

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<String> f78325e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<String> f78326f;

    /* JADX INFO: renamed from: g */
    public static final Class<?> f78327g;

    /* JADX INFO: renamed from: h */
    public static final a f78328h;

    /* JADX INFO: renamed from: uc.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final void onEventMainThread(RecentlyPlayedUpdateEvent event) {
            C19981l.m26525g(event, "event");
            C23453J c23453j = C23453J.f78323c;
            c23453j.getClass();
            AbstractC20638m.m27198g(c23453j, null, null, 3);
        }
    }

    static {
        Object objM11033a;
        AbstractC4310e.a<String> aVarM6545d = C4313h.m6545d("recently-played-widget-cache");
        f78325e = aVarM6545d;
        f78326f = aVarM6545d;
        f78327g = RecentlyPlayedWidgetProvider.class;
        f78328h = new a();
        try {
            m29745i();
            objM11033a = Unit.f64582a;
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        if (C8540q.m11032a(objM11033a) != null) {
            f78323c.getClass();
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m29745i() {
        C20618O c20618o = C20618O.f66915a;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        c20618o.getClass();
        int[] iArrM27175d = C20618O.m27175d(contextM15193a, f78327g);
        if (iArrM27175d == null || iArrM27175d.length == 0) {
            return;
        }
        C20390b c20390bM26863b = C20390b.m26863b();
        a aVar = f78328h;
        if (c20390bM26863b.m26866e(aVar)) {
            return;
        }
        c20390bM26863b.m26871j(0, aVar, false);
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: a */
    public final AbstractC4310e.a<String> mo27199a() {
        return f78326f;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: b */
    public final Class<?> mo27200b() {
        return f78327g;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: d */
    public final String mo27202d() {
        return f78324d;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: e */
    public final AbstractC8116f0 mo27203e() {
        return C23458e.f78347c;
    }

    @Override // mc.AbstractC20638m
    /* JADX INFO: renamed from: f */
    public final Object mo27204f(boolean z10, C20634i c20634i) {
        return m29747k(z10, c20634i);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    /* JADX INFO: renamed from: j */
    public final ArrayList m29746j(List list) {
        String title;
        C20611H c20611h;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaEntity mediaEntity = (MediaEntity) it.next();
            String id2 = mediaEntity.getId();
            if (id2 == null || (title = mediaEntity.getTitle()) == null) {
                c20611h = null;
            } else {
                String str = !C1708A.m2860Q(title) ? title : null;
                if (str == null) {
                    c20611h = null;
                } else {
                    c20611h = new C20611H(id2, str, mediaEntity.getImageUrl(), mediaEntity, mediaEntity.isExplicit(), mediaEntity.getSubtitle());
                }
            }
            if (c20611h != null) {
                arrayList.add(c20611h);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if (r7 == r9) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008f, code lost:
    
        if (r7 == r9) goto L29;
     */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m29747k(boolean z10, AbstractC18775c abstractC18775c) {
        C23452I c23452i;
        MediaApiResponse mediaApiResponse;
        MediaEntity[] data;
        String title;
        if (abstractC18775c instanceof C23452I) {
            c23452i = (C23452I) abstractC18775c;
            int i10 = c23452i.f78322c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c23452i.f78322c = i10 - Integer.MIN_VALUE;
            } else {
                c23452i = new C23452I(this, abstractC18775c);
            }
        } else {
            c23452i = new C23452I(this, abstractC18775c);
        }
        Object objQueryRecommendationsByType = c23452i.f78320a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c23452i.f78322c;
        if (i11 == 0) {
            C8541r.m11034b(objQueryRecommendationsByType);
            C20618O.f66915a.getClass();
            C4777a.f15977a.getClass();
            if (!C4777a.m7054h()) {
                return null;
            }
            Map<String, String> mapM14324s = C10056H.m14324s(new Pair("types", "albums,playlists,stations"), new Pair("displayFilter[kind]", "MusicSuperHeroShelf,MusicNotesHeroShelf,MusicCoverShelf,MusicUpsellShelf"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "canonicalKind"));
            WidgetRecommendationsRepository widgetRecommendationsMediaApiRepositoryHolder = WidgetRecommendationsMediaApiRepositoryHolder.INSTANCE.getInstance();
            if (widgetRecommendationsMediaApiRepositoryHolder == null) {
                return null;
            }
            if (z10) {
                RecommendationType recommendationType = RecommendationType.RECENTLY_PLAYED;
                c23452i.f78322c = 1;
                objQueryRecommendationsByType = widgetRecommendationsMediaApiRepositoryHolder.refreshRecommendationsByType(recommendationType, mapM14324s, c23452i);
            } else {
                RecommendationType recommendationType2 = RecommendationType.RECENTLY_PLAYED;
                c23452i.f78322c = 2;
                objQueryRecommendationsByType = widgetRecommendationsMediaApiRepositoryHolder.queryRecommendationsByType(recommendationType2, mapM14324s, c23452i);
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            C8541r.m11034b(objQueryRecommendationsByType);
            mediaApiResponse = (MediaApiResponse) objQueryRecommendationsByType;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objQueryRecommendationsByType);
            mediaApiResponse = (MediaApiResponse) objQueryRecommendationsByType;
        }
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : data) {
            if (((mediaEntity instanceof RadioStation) || (mediaEntity instanceof Playlist) || (mediaEntity instanceof Album)) && (title = mediaEntity.getTitle()) != null && !C1708A.m2860Q(title)) {
                arrayList.add(mediaEntity);
            }
        }
        return arrayList;
    }
}
