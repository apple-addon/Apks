package p296O2;

import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.p586ui.modal.EnumC15469u0;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.C17117a5;
import com.google.android.gms.internal.measurement.InterfaceC17141d5;
import com.google.android.gms.internal.play_billing.C17466m3;
import dk.AbstractC18181i;
import dk.InterfaceC18177e;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ke.C19921b;
import ke.C19929j;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p048C4.C0558f;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1146i;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p170I.C2075R0;
import p170I.C2126l0;
import p170I.InterfaceC2125l;
import p195J3.C2491c;
import p215K2.InterfaceC3125i;
import p234L0.C3411d;
import p234L0.C3428u;
import p292Nj.InterfaceC4052G;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p371Re.InterfaceC5193Q;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.InterfaceC5555R0;
import p419U0.C6543c;
import p419U0.C6544d;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;
import p660gk.InterfaceC18816k;
import p660gk.InterfaceC18821p;
import p738kj.C19955d;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p807p0.C21320Y;
import p808p1.C21471o0;
import p903uj.AbstractC23607z;
import p903uj.C23555P;
import p903uj.C23586k0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p920w0.C23864A;
import p958xh.C25151Q;
import p958xh.C25152S;
import p958xh.C25154U;
import p958xh.C25155V;
import p958xh.C25163c;
import p958xh.C25169i;
import p958xh.C25170j;
import p958xh.C25175o;
import p958xh.C25177q;
import p958xh.C25178r;
import p984z0.C25529I;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.C25579e1;
import p984z0.C25641z0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: O2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4315j implements InterfaceC5193Q {
    /* JADX INFO: renamed from: b */
    public static final InterfaceC18816k m6547b(InterfaceC18340c interfaceC18340c) {
        C19981l.m26525g(interfaceC18340c, "<this>");
        InterfaceC18816k interfaceC18816k = interfaceC18340c instanceof InterfaceC18816k ? (InterfaceC18816k) interfaceC18340c : null;
        if (interfaceC18816k != null) {
            return interfaceC18816k;
        }
        throw new IllegalStateException(C2491c.m3974c(C19965G.f64588a, interfaceC18340c.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ")));
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC18821p m6548c(InterfaceC18341d interfaceC18341d) {
        C19981l.m26525g(interfaceC18341d, "<this>");
        InterfaceC18821p interfaceC18821p = interfaceC18341d instanceof InterfaceC18821p ? (InterfaceC18821p) interfaceC18341d : null;
        if (interfaceC18821p != null) {
            return interfaceC18821p;
        }
        throw new IllegalStateException(C2491c.m3974c(C19965G.f64588a, interfaceC18341d.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ")));
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC23607z m6549d(ArrayList arrayList, List list, AbstractC0422m abstractC0422m) {
        AbstractC23607z abstractC23607zM29941j = C23586k0.m29936e(new C23555P(arrayList)).m29941j((AbstractC23607z) C10083v.m14446b0(list), EnumC23596p0.OUT_VARIANCE);
        return abstractC23607zM29941j == null ? abstractC0422m.m782n() : abstractC23607zM29941j;
    }

    /* JADX INFO: renamed from: e */
    public static final float m6550e(long j10, C6544d c6544d) {
        if (C21320Y.m28071a(j10, c6544d)) {
            return 0.0f;
        }
        float fM8814d = C6543c.m8814d(C6543c.m8815e(c6544d.m8824f(), j10));
        if (fM8814d >= Float.MAX_VALUE) {
            fM8814d = Float.MAX_VALUE;
        }
        float f10 = c6544d.f22023c;
        float fM8814d2 = C6543c.m8814d(C6543c.m8815e((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(c6544d.f22022b)) & 4294967295L), j10));
        if (fM8814d2 < fM8814d) {
            fM8814d = fM8814d2;
        }
        long jFloatToRawIntBits = Float.floatToRawIntBits(c6544d.f22021a);
        float f11 = c6544d.f22024d;
        float fM8814d3 = C6543c.m8814d(C6543c.m8815e((jFloatToRawIntBits << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), j10));
        if (fM8814d3 < fM8814d) {
            fM8814d = fM8814d3;
        }
        float fM8814d4 = C6543c.m8814d(C6543c.m8815e((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), j10));
        return fM8814d4 < fM8814d ? fM8814d4 : fM8814d;
    }

    /* JADX INFO: renamed from: f */
    public static final Object m6551f(InterfaceC3125i interfaceC3125i, InterfaceC21237p interfaceC21237p, AbstractC18775c abstractC18775c) {
        return interfaceC3125i.mo4920a(new C4314i(interfaceC21237p, null), abstractC18775c);
    }

    /* JADX INFO: renamed from: g */
    public static C19921b m6552g(Status status) {
        return status.f54263c != null ? new C19929j(status) : new C19921b(status);
    }

    /* JADX INFO: renamed from: h */
    public static final int m6553h(InterfaceC18177e interfaceC18177e, InterfaceC18177e[] typeParams) {
        C19981l.m26525g(interfaceC18177e, "<this>");
        C19981l.m26525g(typeParams, "typeParams");
        int iHashCode = (interfaceC18177e.mo24201h().hashCode() * 31) + Arrays.hashCode(typeParams);
        int iMo24197d = interfaceC18177e.mo24197d();
        int i10 = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iMo24197d > 0)) {
                break;
            }
            int i11 = iMo24197d - 1;
            int i12 = i10 * 31;
            String strMo24201h = interfaceC18177e.mo24200g(interfaceC18177e.mo24197d() - iMo24197d).mo24201h();
            if (strMo24201h != null) {
                iHashCode2 = strMo24201h.hashCode();
            }
            i10 = i12 + iHashCode2;
            iMo24197d = i11;
        }
        int iMo24197d2 = interfaceC18177e.mo24197d();
        int iHashCode3 = 1;
        while (true) {
            if (!(iMo24197d2 > 0)) {
                return (((iHashCode * 31) + i10) * 31) + iHashCode3;
            }
            int i13 = iMo24197d2 - 1;
            int i14 = iHashCode3 * 31;
            AbstractC18181i kind = interfaceC18177e.mo24200g(interfaceC18177e.mo24197d() - iMo24197d2).getKind();
            iHashCode3 = i14 + (kind != null ? kind.hashCode() : 0);
            iMo24197d2 = i13;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0011, code lost:
    
        if ((!(r1.length == 0)) == true) goto L31;
     */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m6554i(MediaApiResponse mediaApiResponse) {
        Integer httpStatusCode;
        Integer httpStatusCode2;
        if (mediaApiResponse != null) {
            Error[] errors = mediaApiResponse.getErrors();
            if (errors != null) {
            }
            Integer httpStatusCode3 = mediaApiResponse.getHttpStatusCode();
            return (httpStatusCode3 != null && httpStatusCode3.intValue() == 202) || ((httpStatusCode = mediaApiResponse.getHttpStatusCode()) != null && httpStatusCode.intValue() == 200) || ((httpStatusCode2 = mediaApiResponse.getHttpStatusCode()) != null && httpStatusCode2.intValue() == 204);
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static final C5559T0 m6555j(C5559T0 c5559t0, InterfaceC5555R0 interfaceC5555R0, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(230370042);
        EnumC4300n enumC4300n = EnumC4300n.Ltr;
        C5559T0 c5559t1 = new C5559T0(C5550O0.m8146d(interfaceC5555R0, enumC4300n) + C5550O0.m8146d(c5559t0, enumC4300n), interfaceC5555R0.mo8156d() + c5559t0.f18912c, C5550O0.m8145c(interfaceC5555R0, enumC4300n) + C5550O0.m8145c(c5559t0, enumC4300n), interfaceC5555R0.mo8153a() + c5559t0.f18914e);
        interfaceC25604n.mo31804J();
        return c5559t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, xh.o] */
    /* JADX WARN: Type inference failed for: r5v6, types: [T, xh.Q] */
    /* JADX INFO: renamed from: k */
    public static final C25151Q m6556k(EnumC15469u0 initialValue, InterfaceC21233l defineValues, C2075R0 c2075r0, InterfaceC21237p interfaceC21237p, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(initialValue, "initialValue");
        C19981l.m26525g(defineValues, "defineValues");
        interfaceC25604n.mo31836z(322889818);
        C23864A c23864a = C23864A.f79700a;
        InterfaceC2125l c2126l0 = (i10 & 16) != 0 ? new C2126l0(null, 7) : c2075r0;
        InterfaceC21237p interfaceC21237p2 = (i10 & 32) != 0 ? C25152S.f85832a : interfaceC21237p;
        C19964F c19964f = new C19964F();
        C19964F c19964f2 = new C19964F();
        interfaceC25604n.mo31836z(773894976);
        interfaceC25604n.mo31836z(-492369756);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            C25549S c25549s = C25555V.f87862a;
            objMo31795A = new C25529I(new C25579e1(interfaceC25604n.mo31826p()));
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31808N();
        InterfaceC4052G interfaceC4052G = ((C25529I) objMo31795A).f87793a;
        interfaceC25604n.mo31808N();
        interfaceC25604n.mo31836z(-492369756);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj) {
            objMo31795A2 = C0558f.m1093h(null);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31808N();
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
        interfaceC25604n.mo31836z(-492369756);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (objMo31795A3 == obj) {
            objMo31795A3 = new C25641z0(Float.NaN);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31808N();
        InterfaceC25614q0 interfaceC25614q0 = (InterfaceC25614q0) objMo31795A3;
        C25154U c25154u = new C25154U(c19964f2, interfaceC4052G, interfaceC21237p2, c19964f, interfaceC25614q0, interfaceC25623t0);
        interfaceC25604n.mo31836z(-532443080);
        C25177q positionalThreshold = C25177q.f85948a;
        C19981l.m26525g(positionalThreshold, "positionalThreshold");
        C25178r velocityThreshold = C25178r.f85949a;
        C19981l.m26525g(velocityThreshold, "velocityThreshold");
        ?? r10 = (C25175o) C3411d.m5322c(new Object[0], new C3428u(C25169i.f85894a, new C25170j(positionalThreshold, velocityThreshold, c2126l0, c25154u)), new C25163c(initialValue, positionalThreshold, velocityThreshold, c2126l0, c25154u), interfaceC25604n, 72, 4);
        interfaceC25604n.mo31808N();
        c19964f2.f64587a = r10;
        if (r10 == 0) {
            C19981l.m26531m("draggableState");
            throw null;
        }
        C25555V.m31754g(r10.m31301e(), new C25155V(c19964f2, interfaceC25614q0, null), interfaceC25604n);
        T t9 = c19964f2.f64587a;
        if (t9 == 0) {
            C19981l.m26531m("draggableState");
            throw null;
        }
        C25175o c25175o = (C25175o) t9;
        interfaceC25604n.mo31836z(1931186180);
        InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        interfaceC25604n.mo31836z(1157296644);
        boolean zMo31809O = interfaceC25604n.mo31809O(c25175o);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A4 == obj) {
            objMo31795A4 = new C25151Q(c25175o, defineValues, interfaceC4289c);
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        interfaceC25604n.mo31808N();
        ?? r11 = (C25151Q) objMo31795A4;
        interfaceC25604n.mo31808N();
        c19964f.f64587a = r11;
        if (r11 != 0) {
            interfaceC25604n.mo31808N();
            return r11;
        }
        C19981l.m26531m("state");
        throw null;
    }

    /* JADX INFO: renamed from: l */
    public static final AbstractC23607z m6557l(InterfaceC1143g0 interfaceC1143g0) {
        C19981l.m26525g(interfaceC1143g0, "<this>");
        InterfaceC1150k interfaceC1150kMo1223d = interfaceC1143g0.mo1223d();
        C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
        if (interfaceC1150kMo1223d instanceof InterfaceC1146i) {
            List<InterfaceC1143g0> parameters = ((InterfaceC1146i) interfaceC1150kMo1223d).mo1227i().getParameters();
            C19981l.m26524f(parameters, "getParameters(...)");
            List<InterfaceC1143g0> list = parameters;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                InterfaceC23563Y interfaceC23563YMo1227i = ((InterfaceC1143g0) it.next()).mo1227i();
                C19981l.m26524f(interfaceC23563YMo1227i, "getTypeConstructor(...)");
                arrayList.add(interfaceC23563YMo1227i);
            }
            List<AbstractC23607z> upperBounds = interfaceC1143g0.getUpperBounds();
            C19981l.m26524f(upperBounds, "getUpperBounds(...)");
            return m6549d(arrayList, upperBounds, C19955d.m26451e(interfaceC1143g0));
        }
        if (!(interfaceC1150kMo1223d instanceof InterfaceC1168v)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List<InterfaceC1143g0> typeParameters = ((InterfaceC1168v) interfaceC1150kMo1223d).getTypeParameters();
        C19981l.m26524f(typeParameters, "getTypeParameters(...)");
        List<InterfaceC1143g0> list2 = typeParameters;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            InterfaceC23563Y interfaceC23563YMo1227i2 = ((InterfaceC1143g0) it2.next()).mo1227i();
            C19981l.m26524f(interfaceC23563YMo1227i2, "getTypeConstructor(...)");
            arrayList2.add(interfaceC23563YMo1227i2);
        }
        List<AbstractC23607z> upperBounds2 = interfaceC1143g0.getUpperBounds();
        C19981l.m26524f(upperBounds2, "getUpperBounds(...)");
        return m6549d(arrayList2, upperBounds2, C19955d.m26451e(interfaceC1143g0));
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ boolean m6558m(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C17466m3 c17466m3, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c17466m3, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(c17466m3) != obj && atomicReferenceFieldUpdater.get(c17466m3) != obj) {
                return false;
            }
        }
        return true;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Boolean.valueOf(((InterfaceC17141d5) C17117a5.f55128b.get()).mo21403a());
    }
}
