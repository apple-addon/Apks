package p202ja;

import K2.C1580h;
import K2.InterfaceC1577e;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import O2.h;
import O2.j;
import Qj.C1824b0;
import Qj.C1830e0;
import Qj.InterfaceC1832g;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONException;
import p042bi.D;
import p042bi.o;
import p042bi.v;
import p042bi.x;
import p150gi.i;
import p200j8.B;
import p200j8.J;
import p200j8.K;
import p308oi.p;
import p308oi.s;
import p425ui.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f60901a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60902b = h.a("key_concerts_is_selected_location_nearby");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O2.e.a<String> f60903c = h.d("key_concerts_nearby_location_display_name");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O2.e.a<Double> f60904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<Double> f60905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<String> f60906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<String> f60907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O2.e.a<String> f60908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O2.e.a<String> f60909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final O2.e.a<Double> f60910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final O2.e.a<Double> f60911k;
    public static final O2.e.a<String> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f60912m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final O2.e.a<Boolean> f60913n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile Boolean f60914o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile String f60915p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile Boolean f60916q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final List<O2.e.a<Double>> f60917r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final c f60918s;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$cachedConcertSelectedLocationDisplayName$2$initial$1", f = "ConcertsPreferencesManager.kt", l = {BR.hideEndMargin}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f60919a;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super String> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f60919a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            r.f60901a.getClass();
            C1824b0 c1824b0 = new C1824b0(r.f().c(r.f60909i, ""), new C5144v(2, null));
            this.f60919a = 1;
            Object objV = Q0.v(c1824b0, this);
            return objV == aVar ? aVar : objV;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$concertSelectedLocationFlow$1", f = "ConcertsPreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class b extends i implements s<Double, Double, Boolean, String, Continuation<? super B>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ double f60920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ double f60921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f60922c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ String f60923d;

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            double d10 = this.f60920a;
            double d11 = this.f60921b;
            boolean z10 = this.f60922c;
            String str = this.f60923d;
            if (d10 == Double.MAX_VALUE || d11 == Double.MAX_VALUE) {
                return null;
            }
            J.f60277a.getClass();
            return new B(d10, d11, z10, J.i(str));
        }

        @Override // p308oi.s
        public final Object k(Double d10, Double d11, Boolean bool, String str, Continuation<? super B> continuation) {
            double dDoubleValue = d10.doubleValue();
            double dDoubleValue2 = d11.doubleValue();
            boolean zBooleanValue = bool.booleanValue();
            b bVar = new b(5, continuation);
            bVar.f60920a = dDoubleValue;
            bVar.f60921b = dDoubleValue2;
            bVar.f60922c = zBooleanValue;
            bVar.f60923d = str;
            return bVar.invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC1577e<O2.e> {
        @Override // K2.InterfaceC1577e
        public final Unit e() {
            return Unit.f62964a;
        }

        @Override // K2.InterfaceC1577e
        public final Object f(O2.e eVar, Continuation continuation) {
            Map<O2.e.a<?>, Object> mapA = eVar.a();
            List<O2.e.a<Double>> list = r.f60917r;
            boolean z10 = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (mapA.get(h.c(((O2.e.a) it.next()).f14422a)) instanceof Long) {
                        z10 = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z10);
        }

        @Override // K2.InterfaceC1577e
        public final Object g(Object obj, C1580h c1580h) {
            O2.e eVar = (O2.e) obj;
            O2.a aVarD = eVar.d();
            Map<O2.e.a<?>, Object> mapA = eVar.a();
            Iterator<T> it = r.f60917r.iterator();
            while (it.hasNext()) {
                O2.e.a<?> aVar = (O2.e.a) it.next();
                Object obj2 = mapA.get(h.c(aVar.f14422a));
                Long l = obj2 instanceof Long ? (Long) obj2 : null;
                if (l != null) {
                    aVarD.i(aVar, new Double(Double.longBitsToDouble(l.longValue())));
                }
            }
            return aVarD.e();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$setConcertNearbyLocation$1", f = "ConcertsPreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class d extends i implements p<O2.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f60924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ double f60925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ double f60926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f60927d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(double d10, double d11, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f60925b = d10;
            this.f60926c = d11;
            this.f60927d = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f60925b, this.f60926c, this.f60927d, continuation);
            dVar.f60924a = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
            return ((d) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            O2.a aVar2 = (O2.a) this.f60924a;
            aVar2.h(r.f60904d, new Double(this.f60925b));
            aVar2.h(r.f60905e, new Double(this.f60926c));
            String str = this.f60927d;
            if (str != null) {
                aVar2.h(r.f60903c, str);
            } else {
                aVar2.g(r.f60903c);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager$setConcertSelectedLocation$1", f = "ConcertsPreferencesManager.kt", l = {}, m = "invokeSuspend")
    public static final class e extends i implements p<O2.a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f60928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ double f60929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ double f60930c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f60931d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f60932e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f60933f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(double d10, double d11, boolean z10, String str, String str2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f60929b = d10;
            this.f60930c = d11;
            this.f60931d = z10;
            this.f60932e = str;
            this.f60933f = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f60929b, this.f60930c, this.f60931d, this.f60932e, this.f60933f, continuation);
            eVar.f60928a = obj;
            return eVar;
        }

        @Override // p308oi.p
        public final Object invoke(O2.a aVar, Continuation<? super Unit> continuation) {
            return ((e) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            O2.a aVar2 = (O2.a) this.f60928a;
            aVar2.h(r.f60910j, new Double(this.f60929b));
            aVar2.h(r.f60911k, new Double(this.f60930c));
            aVar2.h(r.f60902b, Boolean.valueOf(this.f60931d));
            aVar2.h(r.l, this.f60932e);
            String str = this.f60933f;
            if (str != null) {
                aVar2.h(r.f60909i, str);
            } else {
                aVar2.g(r.f60909i);
            }
            return Unit.f62964a;
        }
    }

    static {
        O2.e.a<Double> aVar = new O2.e.a<>("key_concerts_nearby_location_latitude");
        f60904d = aVar;
        O2.e.a<Double> aVar2 = new O2.e.a<>("key_concerts_nearby_location_longitude");
        f60905e = aVar2;
        f60906f = h.d("key_concerts_recent_locations_latitudes");
        f60907g = h.d("key_concerts_recent_locations_longitudes");
        f60908h = h.d("key_concerts_recent_locations_types");
        f60909i = h.d("key_concerts_selected_location_city");
        O2.e.a<Double> aVar3 = new O2.e.a<>("key_concerts_selected_location_latitude");
        f60910j = aVar3;
        O2.e.a<Double> aVar4 = new O2.e.a<>("key_concerts_selected_location_longitude");
        f60911k = aVar4;
        l = h.d("key_concerts_selected_location_type");
        f60912m = "LOCALITY";
        f60913n = h.a("key_concerts_tooltip_dismissed");
        f60917r = o.t(aVar, aVar2, aVar3, aVar4);
        f60918s = new c();
    }

    public static final Object a(p150gi.c cVar) {
        f60901a.getClass();
        return Q0.v(b(), cVar);
    }

    public static InterfaceC1832g b() {
        E0 e0F = f();
        Double dValueOf = Double.valueOf(Double.MAX_VALUE);
        return Q0.o(new C1830e0(new InterfaceC1832g[]{e0F.c(f60910j, dValueOf), f().c(f60911k, dValueOf), f().c(f60902b, Boolean.FALSE), f().c(l, f60912m)}, new b(5, null)));
    }

    public static final String c() {
        String str = f60915p;
        if (str != null) {
            return str;
        }
        synchronized (f60901a) {
            String str2 = f60915p;
            if (str2 != null) {
                return str2;
            }
            Xj.c cVar = Y.f13596a;
            String str3 = (String) C1699g.d(Xj.b.f26480b, new a(2, null));
            f60915p = str3;
            return str3;
        }
    }

    public static E0 f() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }

    public static List g(String str) {
        x xVar = x.f36258a;
        if (str != null && str.length() != 0) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i10 = 0; i10 < length; i10++) {
                    arrayList.add(Double.valueOf(jSONArray.getDouble(i10)));
                }
                return arrayList;
            } catch (JSONException unused) {
            }
        }
        return xVar;
    }

    public static final void h(B b10, String str) {
        double d10 = b10 != null ? b10.f60240a : Double.MAX_VALUE;
        double d11 = b10 != null ? b10.f60241b : Double.MAX_VALUE;
        f60901a.getClass();
        f().b(new d(d10, d11, str, null));
    }

    public static Object i(List list, i iVar) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            B b10 = (B) it.next();
            jSONArray.put(b10.f60240a);
            jSONArray2.put(b10.f60241b);
            jSONArray3.put(b10.f60243d.name());
        }
        Object objF = j.f(f().f60418a, new A(jSONArray, jSONArray2, jSONArray3, null), iVar);
        return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
    }

    public static final void j(B b10, String str) {
        K k10;
        double d10 = b10 != null ? b10.f60240a : Double.MAX_VALUE;
        double d11 = b10 != null ? b10.f60241b : Double.MAX_VALUE;
        boolean z10 = b10 != null ? b10.f60242c : false;
        if (b10 == null || (k10 = b10.f60243d) == null) {
            k10 = K.LOCALITY;
        }
        String strName = k10.name();
        if (b10 == null) {
            str = null;
        }
        String str2 = str;
        f60914o = Boolean.valueOf(z10);
        f60915p = str2 == null ? "" : str2;
        f60901a.getClass();
        f().b(new e(d10, d11, z10, strName, str2, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(p150gi.c cVar) {
        C5146w c5146w;
        if (cVar instanceof C5146w) {
            c5146w = (C5146w) cVar;
            int i10 = c5146w.f60996c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5146w.f60996c = i10 - Integer.MIN_VALUE;
            } else {
                c5146w = new C5146w(this, cVar);
            }
        } else {
            c5146w = new C5146w(this, cVar);
        }
        Object objV = c5146w.f60994a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c5146w.f60996c;
        if (i11 == 0) {
            p020ai.r.b(objV);
            InterfaceC1832g<O2.e> data = f().f60418a.getData();
            c5146w.f60996c = 1;
            objV = Q0.v(data, c5146w);
            if (objV == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objV);
        }
        O2.e eVar = (O2.e) objV;
        Double d10 = (Double) eVar.c(f60904d);
        double dDoubleValue = d10 != null ? d10.doubleValue() : Double.MAX_VALUE;
        Double d11 = (Double) eVar.c(f60905e);
        double dDoubleValue2 = d11 != null ? d11.doubleValue() : Double.MAX_VALUE;
        if (dDoubleValue == Double.MAX_VALUE || dDoubleValue2 == Double.MAX_VALUE) {
            return null;
        }
        return new B(dDoubleValue, dDoubleValue2, true, K.LOCALITY);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable e(p150gi.c cVar) {
        C5148x c5148x;
        K kI;
        if (cVar instanceof C5148x) {
            c5148x = (C5148x) cVar;
            int i10 = c5148x.f61001d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5148x.f61001d = i10 - Integer.MIN_VALUE;
            } else {
                c5148x = new C5148x(this, cVar);
            }
        } else {
            c5148x = new C5148x(this, cVar);
        }
        Object objV = c5148x.f60999b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c5148x.f61001d;
        if (i11 == 0) {
            p020ai.r.b(objV);
            InterfaceC1832g<O2.e> data = f().f60418a.getData();
            c5148x.f60998a = this;
            c5148x.f61001d = 1;
            objV = Q0.v(data, c5148x);
            if (objV == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c5148x.f60998a;
            p020ai.r.b(objV);
        }
        O2.e eVar = (O2.e) objV;
        String str = (String) eVar.c(f60906f);
        this.getClass();
        List listG = g(str);
        List listG2 = g((String) eVar.c(f60907g));
        String str2 = (String) eVar.c(f60908h);
        List list = x.f36258a;
        if (str2 != null && str2.length() != 0) {
            try {
                JSONArray jSONArray = new JSONArray(str2);
                int length = jSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i12 = 0; i12 < length; i12++) {
                    arrayList.add(jSONArray.getString(i12));
                }
                list = arrayList;
            } catch (JSONException unused) {
            }
        }
        f fVarN = p425ui.j.n(0, Math.min(listG.size(), listG2.size()));
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(fVarN, 10));
        Iterator<Integer> it = fVarN.iterator();
        while (((p425ui.e) it).f76981c) {
            int iA = ((D) it).a();
            String str3 = (String) v.e0(iA, list);
            if (str3 != null) {
                J.f60277a.getClass();
                kI = J.i(str3);
                if (kI == null) {
                    kI = K.LOCALITY;
                }
            } else {
                kI = K.LOCALITY;
            }
            arrayList2.add(new B(((Number) listG.get(iA)).doubleValue(), ((Number) listG2.get(iA)).doubleValue(), false, kI));
        }
        return arrayList2;
    }
}
