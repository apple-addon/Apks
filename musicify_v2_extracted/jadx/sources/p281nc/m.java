package p281nc;

import Gj.A;
import O2.e;
import O2.h;
import Z2.AbstractC2753f0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.TopChartsEntity;
import com.apple.android.music.mediaapi.models.internals.TopChartsResult;
import com.apple.android.music.mediaapi.repository.MediaApiTopChartsResponse;
import com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.H;
import p042bi.n;
import p042bi.o;
import p042bi.v;
import p129fi.a;
import p150gi.c;
import p202ja.h1;
import p263mc.AbstractC5489h;
import p263mc.C5485d;
import p263mc.C5496o;
import p263mc.O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends AbstractC5489h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f65847c = new m();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<String> f65848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<String> f65849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<String> f65850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e.a<String> f65851g;

    static {
        e.a<String> aVarD = h.d("charts-widget-playlist");
        f65848d = aVarD;
        e.a<String> aVarD2 = h.d("charts-widget-playlist-id");
        f65849e = aVarD2;
        f65850f = aVarD;
        f65851g = aVarD2;
    }

    public static void j(String str, TopChartsEntity[] topChartsEntityArr) {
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
                            l.f(upperCase, "toUpperCase(...)");
                        } else {
                            upperCase = "";
                        }
                        String upperCase2 = str.toUpperCase(Locale.ROOT);
                        l.f(upperCase2, "toUpperCase(...)");
                        if (A.F(upperCase, upperCase2, false)) {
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
    public static ArrayList l(MediaEntity mediaEntity) {
        String title;
        C5496o c5496o;
        MediaEntity mediaEntity2;
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, Relationship> relationships = mediaEntity.getRelationships();
        List listG0 = (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) ? null : v.G0(n.m0(entities), 25);
        if (listG0 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listG0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                o.z();
                throw null;
            }
            MediaEntity mediaEntity3 = (MediaEntity) obj;
            String id2 = mediaEntity3.getId();
            if (id2 == null || (title = mediaEntity3.getTitle()) == null) {
                mediaEntity2 = mediaEntity;
                c5496o = null;
            } else {
                String str = !A.Q(title) ? title : null;
                if (str == null) {
                    mediaEntity2 = mediaEntity;
                    c5496o = null;
                } else {
                    mediaEntity2 = mediaEntity;
                    c5496o = new C5496o(id2, str, mediaEntity3.getImageUrl(), mediaEntity2, false, mediaEntity3.isExplicit(), mediaEntity3.getSubtitle(), Integer.valueOf(i10));
                }
            }
            if (c5496o != null) {
                arrayList.add(c5496o);
            }
            i10 = i11;
            mediaEntity = mediaEntity2;
        }
        return arrayList;
    }

    @Override // p263mc.AbstractC5489h
    public final e.a<String> c() {
        return f65850f;
    }

    @Override // p263mc.AbstractC5489h
    public final e.a<String> d() {
        return f65851g;
    }

    @Override // p263mc.AbstractC5489h
    public final AbstractC2753f0 e() {
        return d.f65817c;
    }

    @Override // p263mc.AbstractC5489h
    public final Object f(String str, C5485d c5485d) {
        return m(str, c5485d);
    }

    @Override // p263mc.AbstractC5489h
    public final String h(int i10) {
        String str = (String) h1.c().d(h.d(h1.f60826a.f14422a + i10), "");
        if (str.length() == 0) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0081 A[PHI: r8 r9
      0x0081: PHI (r8v1 'this' nc.m) = (r8v0 'this' nc.m A[IMMUTABLE_TYPE, THIS]), (r8v4 'this' nc.m) binds: [B:15:0x0069, B:20:0x007a] A[DONT_GENERATE, DONT_INLINE]
      0x0081: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:15:0x0069, B:20:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, c cVar) {
        k kVar;
        TopChartsResult results;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i10 = kVar.f65842e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f65842e = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(this, cVar);
            }
        } else {
            kVar = new k(this, cVar);
        }
        Object objQueryTopCharts = kVar.f65840c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = kVar.f65842e;
        if (i11 == 0) {
            r.b(objQueryTopCharts);
            Map<String, String> mapS = H.s(new Pair("types", "playlists"), new Pair("with", "cityCharts,dailyGlobalTopCharts"), new Pair("limit", String.valueOf(200)));
            O.f65263a.getClass();
            WidgetRecommendationsRepository widgetRecommendationsMediaApiRepositoryHolder = WidgetRecommendationsMediaApiRepositoryHolder.INSTANCE.getInstance();
            if (widgetRecommendationsMediaApiRepositoryHolder != null) {
                kVar.f65838a = this;
                kVar.f65839b = str;
                kVar.f65842e = 1;
                objQueryTopCharts = widgetRecommendationsMediaApiRepositoryHolder.queryTopCharts(mapS, kVar);
                if (objQueryTopCharts == aVar) {
                    return aVar;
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
            j(str, topChartsResult.getCityCharts());
            j(str, topChartsResult.getDailyGlobalTopCharts());
            System.currentTimeMillis();
            return topChartsResult;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = kVar.f65839b;
        this = kVar.f65838a;
        r.b(objQueryTopCharts);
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable m(java.lang.String r9, p150gi.c r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof p281nc.l
            if (r0 == 0) goto L13
            r0 = r10
            nc.l r0 = (p281nc.l) r0
            int r1 = r0.f65846d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65846d = r1
            goto L18
        L13:
            nc.l r0 = new nc.l
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f65844b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f65846d
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3b
            if (r2 == r6) goto L35
            if (r2 != r5) goto L2d
            p020ai.r.b(r10)
            goto La0
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            kotlin.jvm.internal.F r8 = r0.f65843a
            p020ai.r.b(r10)
            goto L57
        L3b:
            kotlin.jvm.internal.F r10 = J3.C1367y.a(r10)
            r10.f62969a = r9
            if (r9 == 0) goto L49
            boolean r9 = Gj.A.Q(r9)
            if (r9 == 0) goto L80
        L49:
            r0.f65843a = r10
            r0.f65846d = r6
            java.lang.Object r8 = r8.k(r3, r0)
            if (r8 != r1) goto L54
            goto L9f
        L54:
            r7 = r10
            r10 = r8
            r8 = r7
        L57:
            com.apple.android.music.mediaapi.models.internals.TopChartsResult r10 = (com.apple.android.music.mediaapi.models.internals.TopChartsResult) r10
            if (r10 == 0) goto L7c
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity[] r9 = r10.getDailyGlobalTopCharts()
            if (r9 == 0) goto L7c
            java.lang.Object r9 = p042bi.n.W(r4, r9)
            com.apple.android.music.mediaapi.models.internals.TopChartsEntity r9 = (com.apple.android.music.mediaapi.models.internals.TopChartsEntity) r9
            if (r9 == 0) goto L7c
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getData()
            if (r9 == 0) goto L7c
            java.lang.Object r9 = p042bi.n.W(r4, r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto L7c
            java.lang.String r9 = r9.getId()
            goto L7d
        L7c:
            r9 = r3
        L7d:
            r8.f62969a = r9
            r10 = r8
        L80:
            T r8 = r10.f62969a
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto Lb1
            w9.Q r8 = new w9.Q
            r8.<init>(r4)
            T r9 = r10.f62969a
            java.util.List r9 = Bd.c.l(r9)
            r0.f65843a = r3
            r0.f65846d = r5
            bi.y r10 = p042bi.y.f36259a
            java.lang.String r2 = "playlists"
            java.lang.Object r10 = r8.H(r2, r9, r10, r0)
            if (r10 != r1) goto La0
        L9f:
            return r1
        La0:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
            if (r10 == 0) goto Lb1
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r10.getData()
            if (r8 == 0) goto Lb1
            java.lang.Object r8 = p042bi.n.W(r4, r8)
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            return r8
        Lb1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p281nc.m.m(java.lang.String, gi.c):java.io.Serializable");
    }
}
