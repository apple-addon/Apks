package p712ja;

import ai.C8541r;
import bi.AbstractC10052D;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import p215K2.C3123h;
import p215K2.InterfaceC3117e;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p296O2.C4313h;
import p296O2.C4315j;
import p355Qj.C4855b0;
import p355Qj.C4861e0;
import p355Qj.InterfaceC4864g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p710j8.C19328B;
import p710j8.C19336J;
import p710j8.EnumC19337K;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21240s;
import p902ui.C23534e;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: renamed from: ja.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19458r {

    /* JADX INFO: renamed from: a */
    public static final C19458r f62485a = new C19458r();

    /* JADX INFO: renamed from: b */
    public static final AbstractC4310e.a<Boolean> f62486b = C4313h.m6542a("key_concerts_is_selected_location_nearby");

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<String> f62487c = C4313h.m6545d("key_concerts_nearby_location_display_name");

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<Double> f62488d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Double> f62489e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<String> f62490f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<String> f62491g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC4310e.a<String> f62492h;

    /* JADX INFO: renamed from: i */
    public static final AbstractC4310e.a<String> f62493i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC4310e.a<Double> f62494j;

    /* JADX INFO: renamed from: k */
    public static final AbstractC4310e.a<Double> f62495k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC4310e.a<String> f62496l;

    /* JADX INFO: renamed from: m */
    public static final String f62497m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC4310e.a<Boolean> f62498n;

    /* JADX INFO: renamed from: o */
    public static volatile Boolean f62499o;

    /* JADX INFO: renamed from: p */
    public static volatile String f62500p;

    /* JADX INFO: renamed from: q */
    public static volatile Boolean f62501q;

    /* JADX INFO: renamed from: r */
    public static final List<AbstractC4310e.a<Double>> f62502r;

    /* JADX INFO: renamed from: s */
    public static final c f62503s;

    /* JADX INFO: renamed from: ja.r$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ConcertsPreferencesManager$cachedConcertSelectedLocationDisplayName$2$initial$1", m24904f = "ConcertsPreferencesManager.kt", m24905l = {C13449BR.hideEndMargin}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62504a;

        public a() {
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62504a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            C19458r.f62485a.getClass();
            C4855b0 c4855b0 = new C4855b0(C19458r.m25810f().m25678c(C19458r.f62493i, ""), new C19466v(2, null));
            this.f62504a = 1;
            Object objM16692v = C12947Q0.m16692v(c4855b0, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    /* JADX INFO: renamed from: ja.r$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ConcertsPreferencesManager$concertSelectedLocationFlow$1", m24904f = "ConcertsPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21240s<Double, Double, Boolean, String, Continuation<? super C19328B>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ double f62505a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ double f62506b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ boolean f62507c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ String f62508d;

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            double d10 = this.f62505a;
            double d11 = this.f62506b;
            boolean z10 = this.f62507c;
            String str = this.f62508d;
            if (d10 == Double.MAX_VALUE || d11 == Double.MAX_VALUE) {
                return null;
            }
            C19336J.f61848a.getClass();
            return new C19328B(d10, d11, z10, C19336J.m25652i(str));
        }

        @Override // p803oi.InterfaceC21240s
        /* JADX INFO: renamed from: k */
        public final Object mo3070k(Double d10, Double d11, Boolean bool, String str, Continuation<? super C19328B> continuation) {
            double dDoubleValue = d10.doubleValue();
            double dDoubleValue2 = d11.doubleValue();
            boolean zBooleanValue = bool.booleanValue();
            b bVar = new b(5, continuation);
            bVar.f62505a = dDoubleValue;
            bVar.f62506b = dDoubleValue2;
            bVar.f62507c = zBooleanValue;
            bVar.f62508d = str;
            return bVar.invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: ja.r$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC3117e<AbstractC4310e> {
        @Override // p215K2.InterfaceC3117e
        /* JADX INFO: renamed from: e */
        public final Unit mo4917e() {
            return Unit.f64582a;
        }

        @Override // p215K2.InterfaceC3117e
        /* JADX INFO: renamed from: f */
        public final Object mo4918f(AbstractC4310e abstractC4310e, Continuation continuation) {
            Map<AbstractC4310e.a<?>, Object> mapMo6532a = abstractC4310e.mo6532a();
            List<AbstractC4310e.a<Double>> list = C19458r.f62502r;
            boolean z10 = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (mapMo6532a.get(C4313h.m6544c(((AbstractC4310e.a) it.next()).f14605a)) instanceof Long) {
                        z10 = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z10);
        }

        @Override // p215K2.InterfaceC3117e
        /* JADX INFO: renamed from: g */
        public final Object mo4919g(Object obj, C3123h c3123h) {
            AbstractC4310e abstractC4310e = (AbstractC4310e) obj;
            C4306a c4306aM6539d = abstractC4310e.m6539d();
            Map<AbstractC4310e.a<?>, Object> mapMo6532a = abstractC4310e.mo6532a();
            Iterator<T> it = C19458r.f62502r.iterator();
            while (it.hasNext()) {
                AbstractC4310e.a<?> aVar = (AbstractC4310e.a) it.next();
                Object obj2 = mapMo6532a.get(C4313h.m6544c(aVar.f14605a));
                Long l = obj2 instanceof Long ? (Long) obj2 : null;
                if (l != null) {
                    c4306aM6539d.m6538i(aVar, new Double(Double.longBitsToDouble(l.longValue())));
                }
            }
            return c4306aM6539d.m6540e();
        }
    }

    /* JADX INFO: renamed from: ja.r$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ConcertsPreferencesManager$setConcertNearbyLocation$1", m24904f = "ConcertsPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class d extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f62509a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ double f62510b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ double f62511c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f62512d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(double d10, double d11, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f62510b = d10;
            this.f62511c = d11;
            this.f62512d = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f62510b, this.f62511c, this.f62512d, continuation);
            dVar.f62509a = obj;
            return dVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
            return ((d) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C4306a c4306a = (C4306a) this.f62509a;
            c4306a.m6537h(C19458r.f62488d, new Double(this.f62510b));
            c4306a.m6537h(C19458r.f62489e, new Double(this.f62511c));
            String str = this.f62512d;
            if (str != null) {
                c4306a.m6537h(C19458r.f62487c, str);
            } else {
                c4306a.m6536g(C19458r.f62487c);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: ja.r$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ConcertsPreferencesManager$setConcertSelectedLocation$1", m24904f = "ConcertsPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class e extends AbstractC18781i implements InterfaceC21237p<C4306a, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f62513a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ double f62514b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ double f62515c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f62516d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f62517e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f62518f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(double d10, double d11, boolean z10, String str, String str2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f62514b = d10;
            this.f62515c = d11;
            this.f62516d = z10;
            this.f62517e = str;
            this.f62518f = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f62514b, this.f62515c, this.f62516d, this.f62517e, this.f62518f, continuation);
            eVar.f62513a = obj;
            return eVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(C4306a c4306a, Continuation<? super Unit> continuation) {
            return ((e) create(c4306a, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C4306a c4306a = (C4306a) this.f62513a;
            c4306a.m6537h(C19458r.f62494j, new Double(this.f62514b));
            c4306a.m6537h(C19458r.f62495k, new Double(this.f62515c));
            c4306a.m6537h(C19458r.f62486b, Boolean.valueOf(this.f62516d));
            c4306a.m6537h(C19458r.f62496l, this.f62517e);
            String str = this.f62518f;
            if (str != null) {
                c4306a.m6537h(C19458r.f62493i, str);
            } else {
                c4306a.m6536g(C19458r.f62493i);
            }
            return Unit.f64582a;
        }
    }

    static {
        AbstractC4310e.a<Double> aVar = new AbstractC4310e.a<>("key_concerts_nearby_location_latitude");
        f62488d = aVar;
        AbstractC4310e.a<Double> aVar2 = new AbstractC4310e.a<>("key_concerts_nearby_location_longitude");
        f62489e = aVar2;
        f62490f = C4313h.m6545d("key_concerts_recent_locations_latitudes");
        f62491g = C4313h.m6545d("key_concerts_recent_locations_longitudes");
        f62492h = C4313h.m6545d("key_concerts_recent_locations_types");
        f62493i = C4313h.m6545d("key_concerts_selected_location_city");
        AbstractC4310e.a<Double> aVar3 = new AbstractC4310e.a<>("key_concerts_selected_location_latitude");
        f62494j = aVar3;
        AbstractC4310e.a<Double> aVar4 = new AbstractC4310e.a<>("key_concerts_selected_location_longitude");
        f62495k = aVar4;
        f62496l = C4313h.m6545d("key_concerts_selected_location_type");
        f62497m = "LOCALITY";
        f62498n = C4313h.m6542a("key_concerts_tooltip_dismissed");
        f62502r = C10076o.m14390t(aVar, aVar2, aVar3, aVar4);
        f62503s = new c();
    }

    /* JADX INFO: renamed from: a */
    public static final Object m25807a(AbstractC18775c abstractC18775c) {
        f62485a.getClass();
        return C12947Q0.m16692v(m25808b(), abstractC18775c);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC4864g m25808b() {
        C19374E0 c19374e0M25810f = m25810f();
        Double dValueOf = Double.valueOf(Double.MAX_VALUE);
        return C12947Q0.m16685o(new C4861e0(new InterfaceC4864g[]{c19374e0M25810f.m25678c(f62494j, dValueOf), m25810f().m25678c(f62495k, dValueOf), m25810f().m25678c(f62486b, Boolean.FALSE), m25810f().m25678c(f62496l, f62497m)}, new b(5, null)));
    }

    /* JADX INFO: renamed from: c */
    public static final String m25809c() {
        String str = f62500p;
        if (str != null) {
            return str;
        }
        synchronized (f62485a) {
            String str2 = f62500p;
            if (str2 != null) {
                return str2;
            }
            C7858c c7858c = C4087Y.f13770a;
            String str3 = (String) C4101g.m6222d(ExecutorC7857b.f26834b, new a(2, null));
            f62500p = str3;
            return str3;
        }
    }

    /* JADX INFO: renamed from: f */
    public static C19374E0 m25810f() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }

    /* JADX INFO: renamed from: g */
    public static List m25811g(String str) {
        C10085x c10085x = C10085x.f36819a;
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
        return c10085x;
    }

    /* JADX INFO: renamed from: h */
    public static final void m25812h(C19328B c19328b, String str) {
        double d10 = c19328b != null ? c19328b.f61811a : Double.MAX_VALUE;
        double d11 = c19328b != null ? c19328b.f61812b : Double.MAX_VALUE;
        f62485a.getClass();
        m25810f().m25677b(new d(d10, d11, str, null));
    }

    /* JADX INFO: renamed from: i */
    public static Object m25813i(List list, AbstractC18781i abstractC18781i) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C19328B c19328b = (C19328B) it.next();
            jSONArray.put(c19328b.f61811a);
            jSONArray2.put(c19328b.f61812b);
            jSONArray3.put(c19328b.f61814d.name());
        }
        Object objM6551f = C4315j.m6551f(m25810f().f61991a, new C19365A(jSONArray, jSONArray2, jSONArray3, null), abstractC18781i);
        return objM6551f == EnumC18475a.COROUTINE_SUSPENDED ? objM6551f : Unit.f64582a;
    }

    /* JADX INFO: renamed from: j */
    public static final void m25814j(C19328B c19328b, String str) {
        EnumC19337K enumC19337K;
        double d10 = c19328b != null ? c19328b.f61811a : Double.MAX_VALUE;
        double d11 = c19328b != null ? c19328b.f61812b : Double.MAX_VALUE;
        boolean z10 = c19328b != null ? c19328b.f61813c : false;
        if (c19328b == null || (enumC19337K = c19328b.f61814d) == null) {
            enumC19337K = EnumC19337K.LOCALITY;
        }
        String strName = enumC19337K.name();
        if (c19328b == null) {
            str = null;
        }
        String str2 = str;
        f62499o = Boolean.valueOf(z10);
        f62500p = str2 == null ? "" : str2;
        f62485a.getClass();
        m25810f().m25677b(new e(d10, d11, z10, strName, str2, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m25815d(AbstractC18775c abstractC18775c) {
        C19468w c19468w;
        if (abstractC18775c instanceof C19468w) {
            c19468w = (C19468w) abstractC18775c;
            int i10 = c19468w.f62584c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19468w.f62584c = i10 - Integer.MIN_VALUE;
            } else {
                c19468w = new C19468w(this, abstractC18775c);
            }
        } else {
            c19468w = new C19468w(this, abstractC18775c);
        }
        Object objM16692v = c19468w.f62582a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19468w.f62584c;
        if (i11 == 0) {
            C8541r.m11034b(objM16692v);
            InterfaceC4864g<AbstractC4310e> data = m25810f().f61991a.getData();
            c19468w.f62584c = 1;
            objM16692v = C12947Q0.m16692v(data, c19468w);
            if (objM16692v == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM16692v);
        }
        AbstractC4310e abstractC4310e = (AbstractC4310e) objM16692v;
        Double d10 = (Double) abstractC4310e.mo6534c(f62488d);
        double dDoubleValue = d10 != null ? d10.doubleValue() : Double.MAX_VALUE;
        Double d11 = (Double) abstractC4310e.mo6534c(f62489e);
        double dDoubleValue2 = d11 != null ? d11.doubleValue() : Double.MAX_VALUE;
        if (dDoubleValue == Double.MAX_VALUE || dDoubleValue2 == Double.MAX_VALUE) {
            return null;
        }
        return new C19328B(dDoubleValue, dDoubleValue2, true, EnumC19337K.LOCALITY);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Serializable m25816e(AbstractC18775c abstractC18775c) {
        C19470x c19470x;
        EnumC19337K enumC19337KM25652i;
        if (abstractC18775c instanceof C19470x) {
            c19470x = (C19470x) abstractC18775c;
            int i10 = c19470x.f62589d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19470x.f62589d = i10 - Integer.MIN_VALUE;
            } else {
                c19470x = new C19470x(this, abstractC18775c);
            }
        } else {
            c19470x = new C19470x(this, abstractC18775c);
        }
        Object objM16692v = c19470x.f62587b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19470x.f62589d;
        if (i11 == 0) {
            C8541r.m11034b(objM16692v);
            InterfaceC4864g<AbstractC4310e> data = m25810f().f61991a.getData();
            c19470x.f62586a = this;
            c19470x.f62589d = 1;
            objM16692v = C12947Q0.m16692v(data, c19470x);
            if (objM16692v == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c19470x.f62586a;
            C8541r.m11034b(objM16692v);
        }
        AbstractC4310e abstractC4310e = (AbstractC4310e) objM16692v;
        String str = (String) abstractC4310e.mo6534c(f62490f);
        this.getClass();
        List listM25811g = m25811g(str);
        List listM25811g2 = m25811g((String) abstractC4310e.mo6534c(f62491g));
        String str2 = (String) abstractC4310e.mo6534c(f62492h);
        List list = C10085x.f36819a;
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
        C23535f c23535fM29866n = C23539j.m29866n(0, Math.min(listM25811g.size(), listM25811g2.size()));
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(c23535fM29866n, 10));
        Iterator<Integer> it = c23535fM29866n.iterator();
        while (((C23534e) it).f78737c) {
            int iMo2110a = ((AbstractC10052D) it).mo2110a();
            String str3 = (String) C10083v.m14449e0(iMo2110a, list);
            if (str3 != null) {
                C19336J.f61848a.getClass();
                enumC19337KM25652i = C19336J.m25652i(str3);
                if (enumC19337KM25652i == null) {
                    enumC19337KM25652i = EnumC19337K.LOCALITY;
                }
            } else {
                enumC19337KM25652i = EnumC19337K.LOCALITY;
            }
            arrayList2.add(new C19328B(((Number) listM25811g.get(iMo2110a)).doubleValue(), ((Number) listM25811g2.get(iMo2110a)).doubleValue(), false, enumC19337KM25652i));
        }
        return arrayList2;
    }
}
