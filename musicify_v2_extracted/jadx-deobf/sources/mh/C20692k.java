package mh;

import ai.C8535l;
import ai.C8543t;
import android.os.Build;
import android.os.Trace;
import android.view.View;
import android.view.WindowId;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10055G;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p128Fj.C1456e;
import p149Gj.C1710a;
import p234L0.C3408a;
import p253M0.AbstractC3574g;
import p253M0.C3584q;
import p253M0.C3585r;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4299m;
import p295O1.InterfaceC4289c;
import p363R6.C5033b;
import p377S.C5616o1;
import p377S.C5634u1;
import p388Sa.C5805j;
import p419U0.C6543c;
import p419U0.C6544d;
import p419U0.C6546f;
import p438V0.C6981a0;
import p438V0.C7017y;
import p478X0.C7564a;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p649g1.C18623c;
import p757m1.InterfaceC20458A;
import p786o1.AbstractC20995d0;
import p786o1.C20962H;
import p786o1.C21004i;
import p786o1.C21008k;
import p786o1.C21011l0;
import p786o1.C21024s;
import p786o1.InterfaceC20948A;
import p786o1.InterfaceC20971L0;
import p786o1.InterfaceC21002h;
import p786o1.InterfaceC21009k0;
import p786o1.InterfaceC21022r;
import p786o1.InterfaceC21026t;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p808p1.C21471o0;
import p892u5.C23421a;

/* JADX INFO: renamed from: mh.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20692k extends InterfaceC4280i.c implements InterfaceC21002h, InterfaceC21026t, InterfaceC20948A, InterfaceC21009k0, InterfaceC21022r, InterfaceC20971L0, InterfaceC20696o {

    /* JADX INFO: renamed from: L */
    public C20704w f67220L;

    /* JADX INFO: renamed from: M */
    public InterfaceC21233l<? super InterfaceC20696o, Unit> f67221M;

    /* JADX INFO: renamed from: Q */
    public int f67222Q;

    /* JADX INFO: renamed from: T */
    public InterfaceC20697p f67223T;

    /* JADX INFO: renamed from: U */
    public C20705x f67224U;

    /* JADX INFO: renamed from: V */
    public C20705x f67225V;

    /* JADX INFO: renamed from: W */
    public long f67226W;

    /* JADX INFO: renamed from: X */
    public C6544d f67227X;

    /* JADX INFO: renamed from: Y */
    public Object f67228Y;

    /* JADX INFO: renamed from: Z */
    public long f67229Z;

    /* JADX INFO: renamed from: a0 */
    public long f67230a0;

    /* JADX INFO: renamed from: b0 */
    public long f67231b0;

    /* JADX INFO: renamed from: c0 */
    public float f67232c0;

    /* JADX INFO: renamed from: d0 */
    public float f67233d0;

    /* JADX INFO: renamed from: e0 */
    public final long f67234e0;

    /* JADX INFO: renamed from: f0 */
    public List<C20707z> f67235f0;

    /* JADX INFO: renamed from: g0 */
    public final C20707z f67236g0;

    /* JADX INFO: renamed from: h0 */
    public final float f67237h0;

    /* JADX INFO: renamed from: i0 */
    public InterfaceC20698q.a f67238i0;

    /* JADX INFO: renamed from: j0 */
    public WindowId f67239j0;

    /* JADX INFO: renamed from: k0 */
    public List<C20688g> f67240k0;

    /* JADX INFO: renamed from: l0 */
    public final C8543t f67241l0;

    /* JADX INFO: renamed from: m0 */
    public InterfaceC20682a f67242m0;

    /* JADX INFO: renamed from: n0 */
    public C6981a0.a f67243n0;

    /* JADX INFO: renamed from: o0 */
    public final C20691j f67244o0;

    /* JADX INFO: renamed from: mh.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ((C20692k) this.receiver).m27254y2();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: mh.k$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return C13017o.m16732g(Float.valueOf(((C20688g) t9).f67212c.mo31756a()), Float.valueOf(((C20688g) t10).f67212c.mo31756a()));
        }
    }

    public C20692k() {
        this(null, C20705x.f67268f, null);
    }

    @Override // mh.InterfaceC20696o
    /* JADX INFO: renamed from: G1 */
    public final void mo27241G1() {
        if (C4292f.m6472e(339.19998f, this.f67232c0)) {
            return;
        }
        this.f67222Q |= 32;
        this.f67232c0 = 339.19998f;
    }

    @Override // mh.InterfaceC20696o
    /* JADX INFO: renamed from: J0 */
    public final void mo27242J0() {
        if (0.0f == this.f67233d0) {
            return;
        }
        this.f67222Q |= 64;
        this.f67233d0 = 0.0f;
    }

    @Override // mh.InterfaceC20696o
    /* JADX INFO: renamed from: P1 */
    public final void mo27243P1() {
        if (C19981l.m26521c(null, this.f67243n0)) {
            return;
        }
        this.f67222Q |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        this.f67243n0 = null;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004d A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0003, B:7:0x000a, B:9:0x0017, B:11:0x001d, B:13:0x0021, B:15:0x002b, B:18:0x0036, B:19:0x003a, B:21:0x0044, B:28:0x0062, B:30:0x007d, B:31:0x0080, B:27:0x004d, B:32:0x0086), top: B:37:0x0003 }] */
    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        C7564a c7564a = c20962h.f68192a;
        try {
            if (this.f14548H) {
                if (c7564a.mo10050c() == 9205357640488583168L || this.f67230a0 == 9205357640488583168L) {
                    C18623c.m24753h(c20962h);
                } else if (this.f67220L != null) {
                    if (!this.f67240k0.isEmpty()) {
                        C20695n.m27264a(this, c20962h);
                        this.f67242m0.mo27223a(c20962h);
                    }
                    C18623c.m24753h(c20962h);
                } else {
                    C7880e c7880eM27237a = m27246r2().m27237a();
                    if (c7880eM27237a == null) {
                        c7880eM27237a = C21008k.m27771h(this).getGraphicsContext().mo8266c();
                        m27246r2().f67215f.setValue(c7880eM27237a);
                    } else {
                        if (c7880eM27237a.f26914s) {
                            c7880eM27237a = null;
                        }
                        if (c7880eM27237a == null) {
                            c7880eM27237a = C21008k.m27771h(this).getGraphicsContext().mo8266c();
                            m27246r2().f67215f.setValue(c7880eM27237a);
                        }
                    }
                    c20962h.mo10051h1(C4299m.m6494b(c7564a.mo10050c()), c7880eM27237a, new C5616o1(c20962h, 9));
                    C20695n.m27264a(this, c20962h);
                    if (this.f67242m0 instanceof C20680V) {
                        C7882g.m10332a(c20962h, c7880eM27237a);
                    }
                    this.f67242m0.mo27223a(c20962h);
                }
            }
        } finally {
            this.f67222Q = 0;
        }
    }

    @Override // p786o1.InterfaceC20948A
    /* JADX INFO: renamed from: j */
    public final void mo8509j(InterfaceC20458A coordinates) {
        C19981l.m26525g(coordinates, "coordinates");
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            if ((this.f67226W & 9223372034707292159L) == 9205357640488583168L) {
                m27247s2(coordinates);
            }
            Unit unit = Unit.f64582a;
        } finally {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
        }
    }

    @Override // mh.InterfaceC20696o
    /* JADX INFO: renamed from: j1 */
    public final void mo27244j1(InterfaceC20697p value) {
        C19981l.m26525g(value, "value");
        if (value.equals(this.f67223T)) {
            return;
        }
        this.f67223T = value;
        this.f67222Q |= 2;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        mo4796u0();
    }

    @Override // mh.InterfaceC20696o
    /* JADX INFO: renamed from: l0 */
    public final void mo27245l0(InterfaceC20698q.a aVar) {
        if (aVar.equals(this.f67238i0)) {
            return;
        }
        this.f67222Q |= 4096;
        this.f67238i0 = aVar;
    }

    @Override // p786o1.InterfaceC21026t
    /* JADX INFO: renamed from: m */
    public final void mo4792m(AbstractC20995d0 abstractC20995d0) {
        m27247s2(abstractC20995d0);
    }

    /* JADX INFO: renamed from: r2 */
    public final C20688g m27246r2() {
        return (C20688g) this.f67241l0.getValue();
    }

    /* JADX INFO: renamed from: s2 */
    public final void m27247s2(InterfaceC20458A interfaceC20458A) {
        if (this.f14548H) {
            C19981l.m26525g(interfaceC20458A, "<this>");
            long jMo27004y = interfaceC20458A.mo27004y(0L);
            if (!C6543c.m8812b(jMo27004y, this.f67226W)) {
                this.f67222Q |= 4;
                this.f67226W = jMo27004y;
            }
            long jM6495c = C4299m.m6495c(interfaceC20458A.mo26997a());
            if (!C6546f.m8832a(jM6495c, this.f67229Z)) {
                this.f67222Q |= 16;
                this.f67229Z = jM6495c;
            }
            this.f67239j0 = ((View) C21004i.m27763a(this, AndroidCompositionLocals_androidKt.f30413f)).getWindowId();
            InterfaceC20458A interfaceC20458AM2899m = C1710a.m2899m(interfaceC20458A);
            C6544d c6544dM5300e = C3408a.m5300e(interfaceC20458AM2899m.mo27004y(0L), C4299m.m6495c(interfaceC20458AM2899m.mo26997a()));
            if (!c6544dM5300e.equals(this.f67227X)) {
                this.f67222Q |= 4;
                this.f67227X = c6544dM5300e;
            }
            m27254y2();
        }
    }

    /* JADX INFO: renamed from: t2 */
    public final void m27248t2(C20705x c20705x, C20705x c20705x2) {
        if (!C19981l.m26521c(c20705x != null ? c20705x.f67270b : null, c20705x2 != null ? c20705x2.f67270b : null)) {
            this.f67222Q |= 512;
        }
        if (!C19981l.m26521c(c20705x != null ? c20705x.f67273e : null, c20705x2 != null ? c20705x2.f67273e : null)) {
            this.f67222Q |= 512;
        }
        if (!C19981l.m26521c(c20705x != null ? new C7017y(c20705x.f67269a) : null, c20705x2 != null ? new C7017y(c20705x2.f67269a) : null)) {
            this.f67222Q |= 256;
        }
        Float fValueOf = c20705x != null ? Float.valueOf(c20705x.f67272d) : null;
        Float fValueOf2 = c20705x2 != null ? Float.valueOf(c20705x2.f67272d) : null;
        if (fValueOf != null ? fValueOf2 == null || fValueOf.floatValue() != fValueOf2.floatValue() : fValueOf2 != null) {
            this.f67222Q |= 64;
        }
        if (C19981l.m26521c(c20705x != null ? new C4292f(c20705x.f67271c) : null, c20705x2 != null ? new C4292f(c20705x2.f67271c) : null)) {
            return;
        }
        this.f67222Q |= 32;
    }

    @Override // p786o1.InterfaceC21009k0
    /* JADX INFO: renamed from: u0 */
    public final void mo4796u0() {
        C21011l0.m27773a(this, new a(0, this, C20692k.class, "updateEffect", "updateEffect()V", 0));
    }

    /* JADX INFO: renamed from: u2 */
    public final void m27249u2(List<C20688g> list) {
        C20691j c20691j;
        if (list.equals(this.f67240k0)) {
            return;
        }
        this.f67222Q |= C16311C.ROLE_FLAG_EASY_TO_READ;
        Iterator<C20688g> it = this.f67240k0.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c20691j = this.f67244o0;
            if (!zHasNext) {
                break;
            } else {
                it.next().f67214e.remove(c20691j);
            }
        }
        Iterator<C20688g> it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next().f67214e.add(c20691j);
        }
        this.f67240k0 = list;
    }

    /* JADX INFO: renamed from: v2 */
    public final void m27250v2(InterfaceC20682a value) {
        C19981l.m26525g(value, "value");
        if (value.equals(this.f67242m0)) {
            return;
        }
        this.f67242m0.mo27224b();
        this.f67242m0 = value;
    }

    /* JADX INFO: renamed from: w2 */
    public final void m27251w2(long j10) {
        if (C6543c.m8812b(j10, this.f67231b0)) {
            return;
        }
        this.f67222Q |= 32768;
        this.f67231b0 = j10;
    }

    @Override // p786o1.InterfaceC20971L0
    /* JADX INFO: renamed from: x */
    public final Object mo4831x() {
        return EnumC20660A.Effect;
    }

    /* JADX INFO: renamed from: x2 */
    public final void m27252x2(long j10) {
        if (C6546f.m8832a(j10, this.f67230a0)) {
            return;
        }
        this.f67222Q |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        this.f67230a0 = j10;
    }

    @Override // mh.InterfaceC20696o
    /* JADX INFO: renamed from: y */
    public final void mo27253y(List<C20707z> value) {
        C19981l.m26525g(value, "value");
        if (value.equals(this.f67235f0)) {
            return;
        }
        this.f67222Q |= 512;
        this.f67235f0 = value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y2 */
    public final void m27254y2() {
        List<C20688g> listM568l;
        Map linkedHashMap;
        long j10;
        long j11;
        Iterable iterable;
        C23421a.m29714b("HazeEffectNode-updateEffect");
        try {
            if (this.f14548H) {
                C20705x value = (C20705x) C21004i.m27763a(this, C20706y.f67274a);
                C19981l.m26525g(value, "value");
                if (!C19981l.m26521c(this.f67224U, value)) {
                    m27248t2(this.f67224U, value);
                    this.f67224U = value;
                }
                this.f67239j0 = ((View) C21004i.m27763a(this, AndroidCompositionLocals_androidKt.f30413f)).getWindowId();
                InterfaceC21233l<? super InterfaceC20696o, Unit> interfaceC21233l = this.f67221M;
                if (interfaceC21233l != null) {
                    interfaceC21233l.invoke(this);
                }
                boolean z10 = this.f67220L != null;
                if (z10) {
                    InterfaceC20971L0 interfaceC20971L0M7332h = C5033b.m7332h(this, EnumC20660A.Source);
                    C20702u c20702u = interfaceC20971L0M7332h instanceof C20702u ? (C20702u) interfaceC20971L0M7332h : null;
                    if (c20702u == null || !C19981l.m26521c(c20702u.f67260Q, this.f67220L)) {
                        c20702u = null;
                    }
                    C20704w c20704w = this.f67220L;
                    if (c20704w != null) {
                        C3584q<C20688g> c3584q = c20704w.f67266a;
                        c3584q.getClass();
                        iterable = C3585r.m5558c(c3584q).f12092c;
                    } else {
                        iterable = null;
                    }
                    if (iterable == null) {
                        iterable = C10085x.f36819a;
                    }
                    C1456e c1456e = new C1456e(C10083v.m14430Q(iterable), true, new C5634u1(this, 4, c20702u));
                    ArrayList arrayList = new ArrayList();
                    Iterator it = c1456e.iterator();
                    while (true) {
                        C1456e.a aVar = (C1456e.a) it;
                        if (!aVar.hasNext()) {
                            break;
                        } else {
                            arrayList.add(aVar.next());
                        }
                    }
                    int size = arrayList.size();
                    listM568l = arrayList;
                    if (size > 1) {
                        C10080s.m14412P(arrayList, new b());
                        listM568l = arrayList;
                    }
                } else {
                    C20688g c20688gM27246r2 = m27246r2();
                    long j12 = this.f67229Z;
                    c20688gM27246r2.getClass();
                    c20688gM27246r2.f67211b.setValue(new C6546f(j12));
                    C20688g c20688gM27246r3 = m27246r2();
                    long j13 = this.f67226W;
                    c20688gM27246r3.getClass();
                    c20688gM27246r3.f67210a.setValue(new C6543c(j13));
                    m27246r2().f67213d = this.f67239j0;
                    listM568l = C0354c.m568l(m27246r2());
                }
                m27249u2(listM568l);
                if (this.f67240k0.isEmpty()) {
                    linkedHashMap = C10086y.f36820a;
                } else {
                    List<C20688g> list = this.f67240k0;
                    int iM14317n = C10055G.m14317n(C10077p.m14397A(list, 10));
                    if (iM14317n < 16) {
                        iM14317n = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iM14317n);
                    for (Object obj : list) {
                        linkedHashMap.put(obj, new C6543c(C6543c.m8815e(this.f67226W, ((C20688g) obj).m27238b())));
                    }
                }
                if (!linkedHashMap.equals(this.f67228Y)) {
                    this.f67222Q |= 8;
                    this.f67228Y = linkedHashMap;
                }
                InterfaceC4289c interfaceC4289c = (InterfaceC4289c) C21004i.m27763a(this, C21471o0.f69651h);
                float fM27260f = C20694m.m27260f(this);
                if (Float.isNaN(fM27260f)) {
                    fM27260f = 0;
                }
                float fMo6312A1 = interfaceC4289c.mo6312A1(fM27260f);
                long j14 = 9205357640488583168L;
                if (z10 && !this.f67240k0.isEmpty() && this.f67229Z != 9205357640488583168L && (this.f67226W & 9223372034707292159L) != 9205357640488583168L) {
                    InterfaceC4289c interfaceC4289c2 = C21008k.m27770g(this).f68150b0;
                    float fM27260f2 = C20694m.m27260f(this);
                    if (Float.isNaN(fM27260f2)) {
                        fM27260f2 = 0;
                    }
                    float fMo6312A2 = interfaceC4289c2.mo6312A1(fM27260f2);
                    C6544d c6544dM5300e = C3408a.m5300e(this.f67226W, this.f67229Z);
                    C6544d c6544d = new C6544d(c6544dM5300e.f22021a - fMo6312A2, c6544dM5300e.f22022b - fMo6312A2, c6544dM5300e.f22023c + fMo6312A2, c6544dM5300e.f22024d + fMo6312A2);
                    if (C7017y.m9471d(C20694m.m27258d(this)) <= 0.9f) {
                        float fMax = Float.NEGATIVE_INFINITY;
                        float fMin = Float.POSITIVE_INFINITY;
                        float fMin2 = Float.POSITIVE_INFINITY;
                        float fMax2 = Float.NEGATIVE_INFINITY;
                        for (C20688g c20688g : this.f67240k0) {
                            C6544d c6544dM5300e2 = (((C6546f) c20688g.f67211b.getValue()).f22033a == j14 || (c20688g.m27238b() & 9223372034707292159L) == j14) ? null : C3408a.m5300e(c20688g.m27238b(), ((C6546f) c20688g.f67211b.getValue()).f22033a);
                            if (c6544dM5300e2 != null) {
                                fMin = Math.min(fMin, c6544dM5300e2.f22021a);
                                fMin2 = Math.min(fMin2, c6544dM5300e2.f22022b);
                                fMax = Math.max(fMax, c6544dM5300e2.f22023c);
                                fMax2 = Math.max(fMax2, c6544dM5300e2.f22024d);
                            }
                            j14 = j14;
                        }
                        j10 = 32;
                        j11 = 4294967295L;
                        c6544d = new C6544d(Math.max(c6544d.f22021a, fMin), Math.max(c6544d.f22022b, fMin2), Math.min(c6544d.f22023c, fMax), Math.min(c6544d.f22024d, fMax2));
                    } else {
                        j10 = 32;
                        j11 = 4294967295L;
                    }
                    C6544d c6544dM8825g = c6544d.m8825g(this.f67227X);
                    float f10 = c6544dM8825g.f22023c - c6544dM8825g.f22021a;
                    float f11 = 0.0f;
                    if (f10 < 0.0f) {
                        f10 = 0.0f;
                    }
                    float f12 = c6544dM8825g.f22024d - c6544dM8825g.f22022b;
                    if (f12 >= 0.0f) {
                        f11 = f12;
                    }
                    m27252x2((((long) Float.floatToRawIntBits(f11)) & j11) | (((long) Float.floatToRawIntBits(f10)) << j10));
                    m27251w2(C6543c.m8815e(this.f67226W, c6544dM8825g.m8824f()));
                } else if (z10 || this.f67229Z == 9205357640488583168L || C20694m.m27263i(this)) {
                    m27252x2(this.f67229Z);
                    m27251w2(0L);
                } else {
                    float f13 = 2 * fMo6312A1;
                    m27252x2((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f67229Z >> 32)) + f13)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.f67229Z & 4294967295L)) + f13)) & 4294967295L));
                    m27251w2((((long) Float.floatToRawIntBits(fMo6312A1)) << 32) | (((long) Float.floatToRawIntBits(fMo6312A1)) & 4294967295L));
                }
                if ((this.f67222Q & 524283) != 0) {
                    C21024s.m27795a(this);
                }
            }
            Unit unit = Unit.f64582a;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Type inference failed for: r2v14, types: [mh.j] */
    public C20692k(C20704w c20704w, C20705x style, InterfaceC21233l<? super InterfaceC20696o, Unit> interfaceC21233l) {
        C19981l.m26525g(style, "style");
        this.f67220L = c20704w;
        this.f67221M = interfaceC21233l;
        this.f67222Q = 0;
        C20694m.m27259e(this);
        this.f67223T = InterfaceC20697p.c.f67251a;
        this.f67224U = C20705x.f67268f;
        this.f67225V = style;
        this.f67226W = 9205357640488583168L;
        this.f67227X = C6544d.f22020e;
        this.f67228Y = C10086y.f36820a;
        this.f67229Z = 9205357640488583168L;
        this.f67230a0 = 9205357640488583168L;
        this.f67231b0 = 0L;
        this.f67232c0 = Float.NaN;
        this.f67233d0 = -1.0f;
        this.f67234e0 = C7017y.f23612i;
        C10085x c10085x = C10085x.f36819a;
        this.f67235f0 = c10085x;
        this.f67236g0 = C20707z.f67275d;
        this.f67237h0 = 1.0f;
        this.f67240k0 = c10085x;
        this.f67241l0 = C8535l.m11031b(new C5805j(4));
        this.f67242m0 = new C20680V(this);
        this.f67243n0 = C20690i.f67218b;
        this.f67244o0 = new InterfaceC20661B() { // from class: mh.j
            @Override // mh.InterfaceC20661B
            public final void invoke() {
                C20692k c20692k = this.f67219a;
                if (C20694m.m27259e(c20692k)) {
                    if (Build.VERSION.SDK_INT >= 32) {
                        List<C20688g> list = c20692k.f67240k0;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            return;
                        }
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (!C19981l.m26521c(((C20688g) it.next()).f67213d, c20692k.f67239j0)) {
                            }
                        }
                        return;
                    }
                    C21024s.m27795a(c20692k);
                }
            }
        };
    }
}
