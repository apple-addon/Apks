package nc;

import ai.C8541r;
import bi.C10056H;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.TopChartsEntity;
import com.apple.android.music.mediaapi.models.internals.TopChartsResult;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse;
import com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20633h;
import mc.C20618O;
import mc.C20629d;
import mc.C20640o;
import p035Bd.C0354c;
import p149Gj.C1708A;
import p195J3.C2535y;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p520Z2.AbstractC8116f0;
import p712ja.C19439h1;
import p929w9.C24445Q;

/* JADX INFO: renamed from: nc.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20794m extends AbstractC20633h {

    /* JADX INFO: renamed from: c */
    public static final C20794m f67503c = new C20794m();

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<String> f67504d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<String> f67505e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<String> f67506f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<String> f67507g;

    static {
        AbstractC4310e.a<String> aVarM6545d = C4313h.m6545d("charts-widget-playlist");
        f67504d = aVarM6545d;
        AbstractC4310e.a<String> aVarM6545d2 = C4313h.m6545d("charts-widget-playlist-id");
        f67505e = aVarM6545d2;
        f67506f = aVarM6545d;
        f67507g = aVarM6545d2;
    }

    /* JADX INFO: renamed from: j */
    public static void m27372j(String str, TopChartsEntity[] topChartsEntityArr) {
        MediaEntity[] mediaEntityArr;
        String upperCase;
        if (topChartsEntityArr != null) {
            for (TopChartsEntity topChartsEntity : topChartsEntityArr) {
                MediaEntity[] data = topChartsEntity.getData();
                if (data != null) {
                    ArrayList arrayList = new ArrayList();
                    for (MediaEntity mediaEntity : data) {
                        String title = mediaEntity.getTitle();
                        if (title != null) {
                            upperCase = title.toUpperCase(Locale.ROOT);
                            C19981l.m26524f(upperCase, "toUpperCase(...)");
                        } else {
                            upperCase = "";
                        }
                        String upperCase2 = str.toUpperCase(Locale.ROOT);
                        C19981l.m26524f(upperCase2, "toUpperCase(...)");
                        if (C1708A.m2849F(upperCase, upperCase2, false)) {
                            arrayList.add(mediaEntity);
                        }
                    }
                    mediaEntityArr = (MediaEntity[]) arrayList.toArray(new MediaEntity[0]);
                } else {
                    mediaEntityArr = null;
                }
                topChartsEntity.setData(mediaEntityArr);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX INFO: renamed from: l */
    public static ArrayList m27373l(MediaEntity mediaEntity) {
        String title;
        C20640o c20640o;
        MediaEntity mediaEntity2;
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        List listM14420G0 = (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : C10083v.m14420G0(C10075n.m14379m0(entities), 25);
        if (listM14420G0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listM14420G0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            MediaEntity mediaEntity3 = (MediaEntity) obj;
            String id2 = mediaEntity3.getId();
            if (id2 == null || (title = mediaEntity3.getTitle()) == null) {
                mediaEntity2 = mediaEntity;
                c20640o = null;
            } else {
                String str = !C1708A.m2860Q(title) ? title : null;
                if (str == null) {
                    mediaEntity2 = mediaEntity;
                    c20640o = null;
                } else {
                    mediaEntity2 = mediaEntity;
                    c20640o = new C20640o(id2, str, mediaEntity3.getImageUrl(), mediaEntity2, false, mediaEntity3.isExplicit(), mediaEntity3.getSubtitle(), Integer.valueOf(i10));
                }
            }
            if (c20640o != null) {
                arrayList.add(c20640o);
            }
            i10 = i11;
            mediaEntity = mediaEntity2;
        }
        return arrayList;
    }

    @Override // mc.AbstractC20633h
    /* JADX INFO: renamed from: c */
    public final AbstractC4310e.a<String> mo27192c() {
        return f67506f;
    }

    @Override // mc.AbstractC20633h
    /* JADX INFO: renamed from: d */
    public final AbstractC4310e.a<String> mo27193d() {
        return f67507g;
    }

    @Override // mc.AbstractC20633h
    /* JADX INFO: renamed from: e */
    public final AbstractC8116f0 mo27194e() {
        return C20785d.f67473c;
    }

    @Override // mc.AbstractC20633h
    /* JADX INFO: renamed from: f */
    public final Object mo27195f(String str, C20629d c20629d) {
        return m27375m(str, c20629d);
    }

    @Override // mc.AbstractC20633h
    /* JADX INFO: renamed from: h */
    public final String mo27196h(int i10) {
        String str = (String) C19439h1.m25787c().m25679d(C4313h.m6545d(C19439h1.f62409a.f14605a + i10), "");
        if (str.length() == 0) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0081 A[PHI: r8 r9
      0x0081: PHI (r8v1 'this' nc.m) = (r8v0 'this' nc.m A[IMMUTABLE_TYPE, THIS]), (r8v4 'this' nc.m) binds: [B:15:0x0069, B:20:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:15:0x0069, B:20:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public final Object m27374k(String str, AbstractC18775c abstractC18775c) {
        C20792k c20792k;
        TopChartsResult results;
        if (abstractC18775c instanceof C20792k) {
            c20792k = (C20792k) abstractC18775c;
            int i10 = c20792k.f67498e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20792k.f67498e = i10 - Integer.MIN_VALUE;
            } else {
                c20792k = new C20792k(this, abstractC18775c);
            }
        } else {
            c20792k = new C20792k(this, abstractC18775c);
        }
        Object objQueryTopCharts = c20792k.f67496c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20792k.f67498e;
        if (i11 == 0) {
            C8541r.m11034b(objQueryTopCharts);
            Map<String, String> mapM14324s = C10056H.m14324s(new Pair("types", "playlists"), new Pair("with", "cityCharts,dailyGlobalTopCharts"), new Pair("limit", String.valueOf(200)));
            C20618O.f66915a.getClass();
            WidgetRecommendationsRepository widgetRecommendationsMediaApiRepositoryHolder = WidgetRecommendationsMediaApiRepositoryHolder.INSTANCE.getInstance();
            if (widgetRecommendationsMediaApiRepositoryHolder != null) {
                c20792k.f67494a = this;
                c20792k.f67495b = str;
                c20792k.f67498e = 1;
                objQueryTopCharts = widgetRecommendationsMediaApiRepositoryHolder.queryTopCharts(mapM14324s, c20792k);
                if (objQueryTopCharts == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                results = null;
            }
            if (str != null || str.length() == 0) {
                return results;
            }
            this.getClass();
            System.currentTimeMillis();
            TopChartsResult topChartsResult = new TopChartsResult();
            topChartsResult.setSongs(results != null ? results.getSongs() : null);
            topChartsResult.setAlbums(results != null ? results.getAlbums() : null);
            topChartsResult.setMusicVideos(results != null ? results.getMusicVideos() : null);
            topChartsResult.setPlaylists(results != null ? results.getPlaylists() : null);
            topChartsResult.setCityCharts(results != null ? results.getCityCharts() : null);
            topChartsResult.setDailyGlobalTopCharts(results != null ? results.getDailyGlobalTopCharts() : null);
            m27372j(str, topChartsResult.getCityCharts());
            m27372j(str, topChartsResult.getDailyGlobalTopCharts());
            System.currentTimeMillis();
            return topChartsResult;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = c20792k.f67495b;
        this = c20792k.f67494a;
        C8541r.m11034b(objQueryTopCharts);
        MediaApiTopChartsResponse mediaApiTopChartsResponse = (MediaApiTopChartsResponse) objQueryTopCharts;
        if (mediaApiTopChartsResponse != null) {
            results = mediaApiTopChartsResponse.getResults();
        } else {
            results = null;
        }
        if (str != null) {
        }
        return results;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009d, code lost:
    
        if (r10 == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m27375m(String str, AbstractC18775c abstractC18775c) {
        C20793l c20793l;
        C19964F c19964fM4050a;
        C19964F c19964f;
        TopChartsEntity[] dailyGlobalTopCharts;
        TopChartsEntity topChartsEntity;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        MediaEntity[] data2;
        if (abstractC18775c instanceof C20793l) {
            c20793l = (C20793l) abstractC18775c;
            int i10 = c20793l.f67502d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20793l.f67502d = i10 - Integer.MIN_VALUE;
            } else {
                c20793l = new C20793l(this, abstractC18775c);
            }
        } else {
            c20793l = new C20793l(this, abstractC18775c);
        }
        Object objMo30573H = c20793l.f67500b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20793l.f67502d;
        if (i11 != 0) {
            if (i11 == 1) {
                c19964f = c20793l.f67499a;
                C8541r.m11034b(objMo30573H);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objMo30573H);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30573H;
            if (mediaApiResponse != null && (data2 = mediaApiResponse.getData()) != null) {
                return (MediaEntity) C10075n.m14363W(0, data2);
            }
            return null;
        }
        c19964fM4050a = C2535y.m4050a(objMo30573H);
        c19964fM4050a.f64587a = str;
        if (str != 0 && !C1708A.m2860Q(str)) {
            if (((String) c19964fM4050a.f64587a) != null) {
                C24445Q c24445q = new C24445Q(false);
                List listM568l = C0354c.m568l(c19964fM4050a.f64587a);
                c20793l.f67499a = null;
                c20793l.f67502d = 2;
                objMo30573H = c24445q.mo30573H("playlists", listM568l, C10086y.f36820a, c20793l);
            }
            return null;
        }
        c20793l.f67499a = c19964fM4050a;
        c20793l.f67502d = 1;
        Object objM27374k = m27374k(null, c20793l);
        if (objM27374k != enumC18475a) {
            objMo30573H = objM27374k;
            c19964f = c19964fM4050a;
        }
        return enumC18475a;
        TopChartsResult topChartsResult = (TopChartsResult) objMo30573H;
        c19964f.f64587a = (topChartsResult == null || (dailyGlobalTopCharts = topChartsResult.getDailyGlobalTopCharts()) == null || (topChartsEntity = (TopChartsEntity) C10075n.m14363W(0, dailyGlobalTopCharts)) == null || (data = topChartsEntity.getData()) == null || (mediaEntity = (MediaEntity) C10075n.m14363W(0, data)) == null) ? 0 : mediaEntity.getId();
        c19964fM4050a = c19964f;
        if (((String) c19964fM4050a.f64587a) != null) {
            C24445Q c24445q2 = new C24445Q(false);
            List listM568l2 = C0354c.m568l(c19964fM4050a.f64587a);
            c20793l.f67499a = null;
            c20793l.f67502d = 2;
            objMo30573H = c24445q2.mo30573H("playlists", listM568l2, C10086y.f36820a, c20793l);
        }
        return null;
    }
}
