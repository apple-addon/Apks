package p268mh;

import Gj.C1149a;
import M0.q;
import O0.i;
import O1.f;
import O1.m;
import S.o1;
import S.u1;
import Sa.C2136j;
import U0.d;
import V0.C2558y;
import V0.a0;
import Y0.e;
import Y0.g;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import android.view.WindowId;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.o;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p020ai.t;
import p042bi.G;
import p042bi.p;
import p042bi.s;
import p042bi.v;
import p042bi.x;
import p042bi.y;
import p133g1.c;
import p291o1.A;
import p291o1.AbstractC5558d0;
import p291o1.C5567i;
import p291o1.C5571k;
import p291o1.C5574l0;
import p291o1.C5583s;
import p291o1.H;
import p291o1.InterfaceC5565h;
import p291o1.InterfaceC5572k0;
import p291o1.InterfaceC5584t;
import p291o1.L0;
import p291o1.r;
import p308oi.l;
import p312p1.C5675o0;

/* JADX INFO: renamed from: mh.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5514k extends i.c implements InterfaceC5565h, InterfaceC5584t, A, InterfaceC5572k0, r, L0, InterfaceC5518o {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public C5525w f65564L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public l<? super InterfaceC5518o, Unit> f65565M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f65566Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public InterfaceC5519p f65567T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public x f65568U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public x f65569V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public long f65570W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public d f65571X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Object f65572Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f65573Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f65574a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f65575b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f65576c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f65577d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final long f65578e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public List<z> f65579f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final z f65580g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final float f65581h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public InterfaceC5520q.a f65582i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public WindowId f65583j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public List<C5510g> f65584k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final t f65585l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public InterfaceC5504a f65586m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public a0.a f65587n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final C5513j f65588o0;

    /* JADX INFO: renamed from: mh.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ((C5514k) this.receiver).y2();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: mh.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return o.g(Float.valueOf(((C5510g) t9).f65556c.a()), Float.valueOf(((C5510g) t10).f65556c.a()));
        }
    }

    public C5514k() {
        this(null, x.f65612f, null);
    }

    @Override // p268mh.InterfaceC5518o
    public final void G1() {
        if (f.e(339.19998f, this.f65576c0)) {
            return;
        }
        this.f65566Q |= 32;
        this.f65576c0 = 339.19998f;
    }

    @Override // p268mh.InterfaceC5518o
    public final void J0() {
        if (0.0f == this.f65577d0) {
            return;
        }
        this.f65566Q |= 64;
        this.f65577d0 = 0.0f;
    }

    @Override // p268mh.InterfaceC5518o
    public final void P1() {
        if (kotlin.jvm.internal.l.c(null, this.f65587n0)) {
            return;
        }
        this.f65566Q |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
        this.f65587n0 = null;
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004d A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0003, B:7:0x000a, B:9:0x0017, B:11:0x001d, B:13:0x0021, B:15:0x002b, B:18:0x0036, B:19:0x003a, B:21:0x0044, B:28:0x0062, B:30:0x007d, B:31:0x0080, B:27:0x004d, B:32:0x0086), top: B:37:0x0003 }] */
    @Override // p291o1.r
    public final void i(H h3) {
        X0.a aVar = h3.f66522a;
        try {
            if (this.f14366H) {
                if (aVar.c() == 9205357640488583168L || this.f65574a0 == 9205357640488583168L) {
                    c.h(h3);
                } else if (this.f65564L != null) {
                    if (!this.f65584k0.isEmpty()) {
                        C5517n.a(this, h3);
                        this.f65586m0.a(h3);
                    }
                    c.h(h3);
                } else {
                    e eVarA = r2().a();
                    if (eVarA == null) {
                        eVarA = C5571k.h(this).getGraphicsContext().c();
                        r2().f65559f.setValue(eVarA);
                    } else {
                        if (eVarA.f26559s) {
                            eVarA = null;
                        }
                        if (eVarA == null) {
                            eVarA = C5571k.h(this).getGraphicsContext().c();
                            r2().f65559f.setValue(eVarA);
                        }
                    }
                    h3.h1(m.b(aVar.c()), eVarA, new o1(h3, 9));
                    C5517n.a(this, h3);
                    if (this.f65586m0 instanceof V) {
                        g.a(h3, eVarA);
                    }
                    this.f65586m0.a(h3);
                }
            }
        } finally {
            this.f65566Q = 0;
        }
    }

    @Override // p291o1.A
    public final void j(p252m1.A coordinates) {
        kotlin.jvm.internal.l.g(coordinates, "coordinates");
        M0.g gVarA = M0.g.a.a();
        l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
        M0.g gVarB = M0.g.a.b(gVarA);
        try {
            if ((this.f65570W & 9223372034707292159L) == 9205357640488583168L) {
                s2(coordinates);
            }
            Unit unit = Unit.f62964a;
        } finally {
            M0.g.a.d(gVarA, gVarB, lVarE);
        }
    }

    @Override // p268mh.InterfaceC5518o
    public final void j1(InterfaceC5519p value) {
        kotlin.jvm.internal.l.g(value, "value");
        if (value.equals(this.f65567T)) {
            return;
        }
        this.f65567T = value;
        this.f65566Q |= 2;
    }

    @Override // O0.i.c
    public final void j2() {
        u0();
    }

    @Override // p268mh.InterfaceC5518o
    public final void l0(InterfaceC5520q.a aVar) {
        if (aVar.equals(this.f65582i0)) {
            return;
        }
        this.f65566Q |= 4096;
        this.f65582i0 = aVar;
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(AbstractC5558d0 abstractC5558d0) {
        s2(abstractC5558d0);
    }

    public final C5510g r2() {
        return (C5510g) this.f65585l0.getValue();
    }

    public final void s2(p252m1.A a10) {
        if (this.f14366H) {
            kotlin.jvm.internal.l.g(a10, "<this>");
            long jY = a10.y(0L);
            if (!U0.c.b(jY, this.f65570W)) {
                this.f65566Q |= 4;
                this.f65570W = jY;
            }
            long jC = m.c(a10.a());
            if (!U0.f.a(jC, this.f65573Z)) {
                this.f65566Q |= 16;
                this.f65573Z = jC;
            }
            this.f65583j0 = ((View) C5567i.a(this, AndroidCompositionLocals_androidKt.f29976f)).getWindowId();
            p252m1.A aM = C1149a.m(a10);
            d dVarE = L0.a.e(aM.y(0L), m.c(aM.a()));
            if (!dVarE.equals(this.f65571X)) {
                this.f65566Q |= 4;
                this.f65571X = dVarE;
            }
            y2();
        }
    }

    public final void t2(x xVar, x xVar2) {
        if (!kotlin.jvm.internal.l.c(xVar != null ? xVar.f65614b : null, xVar2 != null ? xVar2.f65614b : null)) {
            this.f65566Q |= 512;
        }
        if (!kotlin.jvm.internal.l.c(xVar != null ? xVar.f65617e : null, xVar2 != null ? xVar2.f65617e : null)) {
            this.f65566Q |= 512;
        }
        if (!kotlin.jvm.internal.l.c(xVar != null ? new C2558y(xVar.f65613a) : null, xVar2 != null ? new C2558y(xVar2.f65613a) : null)) {
            this.f65566Q |= 256;
        }
        Float fValueOf = xVar != null ? Float.valueOf(xVar.f65616d) : null;
        Float fValueOf2 = xVar2 != null ? Float.valueOf(xVar2.f65616d) : null;
        if (fValueOf != null ? fValueOf2 == null || fValueOf.floatValue() != fValueOf2.floatValue() : fValueOf2 != null) {
            this.f65566Q |= 64;
        }
        if (kotlin.jvm.internal.l.c(xVar != null ? new f(xVar.f65615c) : null, xVar2 != null ? new f(xVar2.f65615c) : null)) {
            return;
        }
        this.f65566Q |= 32;
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
        C5574l0.a(this, new a(0, this, C5514k.class, "updateEffect", "updateEffect()V", 0));
    }

    public final void u2(List<C5510g> list) {
        C5513j c5513j;
        if (list.equals(this.f65584k0)) {
            return;
        }
        this.f65566Q |= C.ROLE_FLAG_EASY_TO_READ;
        Iterator<C5510g> it = this.f65584k0.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c5513j = this.f65588o0;
            if (!zHasNext) {
                break;
            } else {
                it.next().f65558e.remove(c5513j);
            }
        }
        Iterator<C5510g> it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next().f65558e.add(c5513j);
        }
        this.f65584k0 = list;
    }

    public final void v2(InterfaceC5504a value) {
        kotlin.jvm.internal.l.g(value, "value");
        if (value.equals(this.f65586m0)) {
            return;
        }
        this.f65586m0.b();
        this.f65586m0 = value;
    }

    public final void w2(long j10) {
        if (U0.c.b(j10, this.f65575b0)) {
            return;
        }
        this.f65566Q |= 32768;
        this.f65575b0 = j10;
    }

    @Override // p291o1.L0
    public final Object x() {
        return A.Effect;
    }

    public final void x2(long j10) {
        if (U0.f.a(j10, this.f65574a0)) {
            return;
        }
        this.f65566Q |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        this.f65574a0 = j10;
    }

    @Override // p268mh.InterfaceC5518o
    public final void y(List<z> value) {
        kotlin.jvm.internal.l.g(value, "value");
        if (value.equals(this.f65579f0)) {
            return;
        }
        this.f65566Q |= 512;
        this.f65579f0 = value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y2() {
        List<C5510g> listL;
        Map linkedHashMap;
        long j10;
        long j11;
        Iterable iterable;
        p415u5.a.b("HazeEffectNode-updateEffect");
        try {
            if (this.f14366H) {
                x value = (x) C5567i.a(this, y.f65618a);
                kotlin.jvm.internal.l.g(value, "value");
                if (!kotlin.jvm.internal.l.c(this.f65568U, value)) {
                    t2(this.f65568U, value);
                    this.f65568U = value;
                }
                this.f65583j0 = ((View) C5567i.a(this, AndroidCompositionLocals_androidKt.f29976f)).getWindowId();
                l<? super InterfaceC5518o, Unit> lVar = this.f65565M;
                if (lVar != null) {
                    lVar.invoke(this);
                }
                boolean z10 = this.f65564L != null;
                if (z10) {
                    L0 l0H = R6.b.h(this, A.Source);
                    C5523u c5523u = l0H instanceof C5523u ? (C5523u) l0H : null;
                    if (c5523u == null || !kotlin.jvm.internal.l.c(c5523u.f65604Q, this.f65564L)) {
                        c5523u = null;
                    }
                    C5525w c5525w = this.f65564L;
                    if (c5525w != null) {
                        q<C5510g> qVar = c5525w.f65610a;
                        qVar.getClass();
                        iterable = M0.r.c(qVar).f11951c;
                    } else {
                        iterable = null;
                    }
                    if (iterable == null) {
                        iterable = x.f36258a;
                    }
                    Fj.e eVar = new Fj.e(v.Q(iterable), true, new u1(this, 4, c5523u));
                    ArrayList arrayList = new ArrayList();
                    Iterator it = eVar.iterator();
                    while (true) {
                        Fj.e.a aVar = (Fj.e.a) it;
                        if (!aVar.hasNext()) {
                            break;
                        } else {
                            arrayList.add(aVar.next());
                        }
                    }
                    int size = arrayList.size();
                    listL = arrayList;
                    if (size > 1) {
                        s.P(arrayList, new b());
                        listL = arrayList;
                    }
                } else {
                    C5510g c5510gR2 = r2();
                    long j12 = this.f65573Z;
                    c5510gR2.getClass();
                    c5510gR2.f65555b.setValue(new U0.f(j12));
                    C5510g c5510gR3 = r2();
                    long j13 = this.f65570W;
                    c5510gR3.getClass();
                    c5510gR3.f65554a.setValue(new U0.c(j13));
                    r2().f65557d = this.f65583j0;
                    listL = Bd.c.l(r2());
                }
                u2(listL);
                if (this.f65584k0.isEmpty()) {
                    linkedHashMap = y.f36259a;
                } else {
                    List<C5510g> list = this.f65584k0;
                    int iN = G.n(p.A(list, 10));
                    if (iN < 16) {
                        iN = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iN);
                    for (Object obj : list) {
                        linkedHashMap.put(obj, new U0.c(U0.c.e(this.f65570W, ((C5510g) obj).b())));
                    }
                }
                if (!linkedHashMap.equals(this.f65572Y)) {
                    this.f65566Q |= 8;
                    this.f65572Y = linkedHashMap;
                }
                O1.c cVar = (O1.c) C5567i.a(this, C5675o0.f67966h);
                float f10 = C5516m.f(this);
                if (Float.isNaN(f10)) {
                    f10 = 0;
                }
                float fA1 = cVar.A1(f10);
                long j14 = 9205357640488583168L;
                if (z10 && !this.f65584k0.isEmpty() && this.f65573Z != 9205357640488583168L && (this.f65570W & 9223372034707292159L) != 9205357640488583168L) {
                    O1.c cVar2 = C5571k.g(this).f66481b0;
                    float f11 = C5516m.f(this);
                    if (Float.isNaN(f11)) {
                        f11 = 0;
                    }
                    float fA2 = cVar2.A1(f11);
                    d dVarE = L0.a.e(this.f65570W, this.f65573Z);
                    d dVar = new d(dVarE.f21745a - fA2, dVarE.f21746b - fA2, dVarE.f21747c + fA2, dVarE.f21748d + fA2);
                    if (C2558y.d(C5516m.d(this)) <= 0.9f) {
                        float fMax = Float.NEGATIVE_INFINITY;
                        float fMin = Float.POSITIVE_INFINITY;
                        float fMin2 = Float.POSITIVE_INFINITY;
                        float fMax2 = Float.NEGATIVE_INFINITY;
                        for (C5510g c5510g : this.f65584k0) {
                            d dVarE2 = (((U0.f) c5510g.f65555b.getValue()).f21757a == j14 || (c5510g.b() & 9223372034707292159L) == j14) ? null : L0.a.e(c5510g.b(), ((U0.f) c5510g.f65555b.getValue()).f21757a);
                            if (dVarE2 != null) {
                                fMin = Math.min(fMin, dVarE2.f21745a);
                                fMin2 = Math.min(fMin2, dVarE2.f21746b);
                                fMax = Math.max(fMax, dVarE2.f21747c);
                                fMax2 = Math.max(fMax2, dVarE2.f21748d);
                            }
                            j14 = j14;
                        }
                        j10 = 32;
                        j11 = 4294967295L;
                        dVar = new d(Math.max(dVar.f21745a, fMin), Math.max(dVar.f21746b, fMin2), Math.min(dVar.f21747c, fMax), Math.min(dVar.f21748d, fMax2));
                    } else {
                        j10 = 32;
                        j11 = 4294967295L;
                    }
                    d dVarG = dVar.g(this.f65571X);
                    float f12 = dVarG.f21747c - dVarG.f21745a;
                    float f13 = 0.0f;
                    if (f12 < 0.0f) {
                        f12 = 0.0f;
                    }
                    float f14 = dVarG.f21748d - dVarG.f21746b;
                    if (f14 >= 0.0f) {
                        f13 = f14;
                    }
                    x2((((long) Float.floatToRawIntBits(f13)) & j11) | (((long) Float.floatToRawIntBits(f12)) << j10));
                    w2(U0.c.e(this.f65570W, dVarG.f()));
                } else if (z10 || this.f65573Z == 9205357640488583168L || C5516m.i(this)) {
                    x2(this.f65573Z);
                    w2(0L);
                } else {
                    float f15 = 2 * fA1;
                    x2((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f65573Z >> 32)) + f15)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f65573Z & 4294967295L)) + f15)) & 4294967295L));
                    w2((((long) Float.floatToRawIntBits(fA1)) << 32) | (((long) Float.floatToRawIntBits(fA1)) & 4294967295L));
                }
                if ((this.f65566Q & 524283) != 0) {
                    C5583s.a(this);
                }
            }
            Unit unit = Unit.f62964a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [mh.j] */
    public C5514k(C5525w c5525w, x style, l<? super InterfaceC5518o, Unit> lVar) {
        kotlin.jvm.internal.l.g(style, "style");
        this.f65564L = c5525w;
        this.f65565M = lVar;
        this.f65566Q = 0;
        C5516m.e(this);
        this.f65567T = InterfaceC5519p.c.f65595a;
        this.f65568U = x.f65612f;
        this.f65569V = style;
        this.f65570W = 9205357640488583168L;
        this.f65571X = d.f21744e;
        this.f65572Y = y.f36259a;
        this.f65573Z = 9205357640488583168L;
        this.f65574a0 = 9205357640488583168L;
        this.f65575b0 = 0L;
        this.f65576c0 = Float.NaN;
        this.f65577d0 = -1.0f;
        this.f65578e0 = C2558y.f23311i;
        x xVar = x.f36258a;
        this.f65579f0 = xVar;
        this.f65580g0 = z.f65619d;
        this.f65581h0 = 1.0f;
        this.f65584k0 = xVar;
        this.f65585l0 = p020ai.l.b(new C2136j(4));
        this.f65586m0 = new V(this);
        this.f65587n0 = C5512i.f65562b;
        this.f65588o0 = new B() { // from class: mh.j
            @Override // p268mh.B
            public final void invoke() {
                C5514k c5514k = this.f65563a;
                if (C5516m.e(c5514k)) {
                    if (Build.VERSION.SDK_INT >= 32) {
                        List<C5510g> list = c5514k.f65584k0;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            return;
                        }
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (!kotlin.jvm.internal.l.c(((C5510g) it.next()).f65557d, c5514k.f65583j0)) {
                            }
                        }
                        return;
                    }
                    C5583s.a(c5514k);
                }
            }
        };
    }
}
