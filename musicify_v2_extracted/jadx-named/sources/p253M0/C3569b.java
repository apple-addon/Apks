package p253M0;

import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p022B0.C0214e;
import p064Ck.C0662J;
import p108F.C1185L;
import p108F.C1197Y;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25535K0;

/* JADX INFO: renamed from: M0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C3569b extends AbstractC3574g {

    /* JADX INFO: renamed from: n */
    public static final int[] f12004n = new int[0];

    /* JADX INFO: renamed from: e */
    public final InterfaceC21233l<Object, Unit> f12005e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC21233l<Object, Unit> f12006f;

    /* JADX INFO: renamed from: g */
    public int f12007g;

    /* JADX INFO: renamed from: h */
    public C1185L<InterfaceC3590w> f12008h;

    /* JADX INFO: renamed from: i */
    public ArrayList f12009i;

    /* JADX INFO: renamed from: j */
    public C3579l f12010j;

    /* JADX INFO: renamed from: k */
    public int[] f12011k;

    /* JADX INFO: renamed from: l */
    public int f12012l;

    /* JADX INFO: renamed from: m */
    public boolean f12013m;

    public C3569b(long j10, C3579l c3579l, InterfaceC21233l<Object, Unit> interfaceC21233l, InterfaceC21233l<Object, Unit> interfaceC21233l2) {
        super(j10, c3579l);
        this.f12005e = interfaceC21233l;
        this.f12006f = interfaceC21233l2;
        this.f12010j = C3579l.f12032e;
        this.f12011k = f12004n;
        this.f12012l = 1;
    }

    /* JADX INFO: renamed from: A */
    public final void m5502A(long j10) {
        synchronized (C3581n.f12048c) {
            this.f12010j = this.f12010j.m5527q(j10);
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: B */
    public void mo5480B(C1185L<InterfaceC3590w> c1185l) {
        this.f12008h = c1185l;
    }

    /* JADX INFO: renamed from: C */
    public C3569b mo5481C(InterfaceC21233l<Object, Unit> interfaceC21233l, InterfaceC21233l<Object, Unit> interfaceC21233l2) {
        long j10;
        C3570c c3570c;
        if (this.f12022c) {
            C25535K0.m31694a("Cannot use a disposed snapshot");
        }
        if (this.f12013m && this.f12023d < 0) {
            C25535K0.m31695b("Unsupported operation on a disposed or applied snapshot");
        }
        m5502A(mo5487g());
        Object obj = C3581n.f12048c;
        synchronized (obj) {
            long j11 = C3581n.f12050e;
            j10 = 1;
            C3581n.f12050e = j11 + j10;
            C3581n.f12049d = C3581n.f12049d.m5527q(j11);
            C3579l c3579lMo5484d = mo5484d();
            mo5494r(c3579lMo5484d.m5527q(j11));
            c3570c = new C3570c(j11, C3581n.m5531d(c3579lMo5484d, mo5487g() + j10, j11), C3581n.m5538k(interfaceC21233l, mo5485e(), true), C3581n.m5539l(interfaceC21233l2, mo5489i()), this);
        }
        if (this.f12013m || this.f12022c) {
            return c3570c;
        }
        long jMo5487g = mo5487g();
        synchronized (obj) {
            long j12 = C3581n.f12050e;
            C3581n.f12050e = j12 + j10;
            mo5495s(j12);
            C3581n.f12049d = C3581n.f12049d.m5527q(mo5487g());
            Unit unit = Unit.f64582a;
        }
        mo5494r(C3581n.m5531d(mo5484d(), jMo5487g + j10, mo5487g()));
        return c3570c;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: b */
    public final void mo5503b() {
        C3581n.f12049d = C3581n.f12049d.m5524e(mo5487g()).m5523d(this.f12010j);
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: c */
    public void mo5483c() {
        if (this.f12022c) {
            return;
        }
        super.mo5483c();
        mo5491l();
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: f */
    public boolean mo5486f() {
        return false;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: h */
    public int mo5488h() {
        return this.f12007g;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: i */
    public InterfaceC21233l<Object, Unit> mo5489i() {
        return this.f12006f;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: k */
    public void mo5490k() {
        this.f12012l++;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008e A[LOOP:0: B:18:0x0039->B:35:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[EDGE_INSN: B:39:0x0091->B:36:0x0091 BREAK  A[LOOP:0: B:18:0x0039->B:35:0x008e], SYNTHETIC] */
    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: l */
    public void mo5491l() {
        if (this.f12012l <= 0) {
            C25535K0.m31694a("no pending nested snapshots");
        }
        int i10 = this.f12012l - 1;
        this.f12012l = i10;
        if (i10 != 0 || this.f12013m) {
            return;
        }
        C1185L<InterfaceC3590w> c1185lMo5499x = mo5499x();
        if (c1185lMo5499x != null) {
            if (this.f12013m) {
                C25535K0.m31695b("Unsupported operation on a snapshot that has been applied");
            }
            mo5480B(null);
            long jMo5487g = mo5487g();
            Object[] objArr = c1185lMo5499x.f3565b;
            long[] jArr = c1185lMo5499x.f3564a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i11 != length) {
                            break;
                            break;
                        }
                        i11++;
                    } else {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j10) < 128) {
                                for (AbstractC3592y abstractC3592yMo5552L = ((InterfaceC3590w) objArr[(i11 << 3) + i13]).mo5552L(); abstractC3592yMo5552L != null; abstractC3592yMo5552L = abstractC3592yMo5552L.f12097b) {
                                    long j11 = abstractC3592yMo5552L.f12096a;
                                    if (j11 == jMo5487g || C10083v.m14436T(this.f12010j, Long.valueOf(j11))) {
                                        C0662J c0662j = C3581n.f12046a;
                                        abstractC3592yMo5552L.f12096a = 0L;
                                    }
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i12 != 8) {
                            break;
                        } else if (i11 != length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            }
        }
        m5508a();
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: m */
    public void mo5492m() {
        if (this.f12013m || this.f12022c) {
            return;
        }
        m5505v();
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: n */
    public void mo5493n(InterfaceC3590w interfaceC3590w) {
        C1185L<InterfaceC3590w> c1185lMo5499x = mo5499x();
        if (c1185lMo5499x == null) {
            c1185lMo5499x = C1197Y.m2083a();
            mo5480B(c1185lMo5499x);
        }
        c1185lMo5499x.m2047d(interfaceC3590w);
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: p */
    public final void mo5504p() {
        int length = this.f12011k.length;
        for (int i10 = 0; i10 < length; i10++) {
            C3581n.m5548u(this.f12011k[i10]);
        }
        m5510o();
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: t */
    public void mo5496t(int i10) {
        this.f12007g = i10;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: u */
    public AbstractC3574g mo5497u(InterfaceC21233l<Object, Unit> interfaceC21233l) {
        long j10;
        C3571d c3571d;
        if (this.f12022c) {
            C25535K0.m31694a("Cannot use a disposed snapshot");
        }
        if (this.f12013m && this.f12023d < 0) {
            C25535K0.m31695b("Unsupported operation on a disposed or applied snapshot");
        }
        long jMo5487g = mo5487g();
        boolean z10 = this instanceof C3568a;
        m5502A(mo5487g());
        Object obj = C3581n.f12048c;
        synchronized (obj) {
            long j11 = C3581n.f12050e;
            j10 = 1;
            C3581n.f12050e = j11 + j10;
            C3581n.f12049d = C3581n.f12049d.m5527q(j11);
            c3571d = new C3571d(j11, C3581n.m5531d(mo5484d(), jMo5487g + j10, j11), C3581n.m5538k(interfaceC21233l, mo5485e(), true), this);
        }
        if (this.f12013m || this.f12022c) {
            return c3571d;
        }
        long jMo5487g2 = mo5487g();
        synchronized (obj) {
            long j12 = C3581n.f12050e;
            C3581n.f12050e = j12 + j10;
            mo5495s(j12);
            C3581n.f12049d = C3581n.f12049d.m5527q(mo5487g());
            Unit unit = Unit.f64582a;
        }
        mo5494r(C3581n.m5531d(mo5484d(), jMo5487g2 + j10, mo5487g()));
        return c3571d;
    }

    /* JADX INFO: renamed from: v */
    public final void m5505v() {
        long j10;
        m5502A(mo5487g());
        Unit unit = Unit.f64582a;
        if (this.f12013m || this.f12022c) {
            return;
        }
        long jMo5487g = mo5487g();
        synchronized (C3581n.f12048c) {
            long j11 = C3581n.f12050e;
            j10 = 1;
            C3581n.f12050e = j11 + j10;
            mo5495s(j11);
            C3581n.f12049d = C3581n.f12049d.m5527q(mo5487g());
        }
        mo5494r(C3581n.m5531d(mo5484d(), jMo5487g + j10, mo5487g()));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0151 A[EDGE_INSN: B:102:0x0151->B:77:0x0151 BREAK  A[LOOP:4: B:66:0x0123->B:76:0x014f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x010f A[Catch: all -> 0x0106, LOOP:2: B:48:0x00dd->B:60:0x010f, LOOP_END, TryCatch #0 {all -> 0x0106, blocks: (B:43:0x00c0, B:45:0x00cf, B:48:0x00dd, B:50:0x00ea, B:52:0x00f4, B:54:0x00fa, B:57:0x0108, B:63:0x0119, B:66:0x0123, B:68:0x012e, B:70:0x0138, B:72:0x013e, B:73:0x0148, B:76:0x014f, B:77:0x0151, B:79:0x0155, B:81:0x015c, B:82:0x0167, B:60:0x010f), top: B:90:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0111  */
    /* JADX WARN: Code duplicated, block: B:75:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x014f A[Catch: all -> 0x0106, LOOP:4: B:66:0x0123->B:76:0x014f, LOOP_END, TryCatch #0 {all -> 0x0106, blocks: (B:43:0x00c0, B:45:0x00cf, B:48:0x00dd, B:50:0x00ea, B:52:0x00f4, B:54:0x00fa, B:57:0x0108, B:63:0x0119, B:66:0x0123, B:68:0x012e, B:70:0x0138, B:72:0x013e, B:73:0x0148, B:76:0x014f, B:77:0x0151, B:79:0x0155, B:81:0x015c, B:82:0x0167, B:60:0x010f), top: B:90:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0117 A[EDGE_INSN: B:97:0x0117->B:62:0x0117 BREAK  A[LOOP:2: B:48:0x00dd->B:60:0x010f], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX INFO: renamed from: w */
    public AbstractC3576i mo5498w() {
        HashMap mapM5529b;
        ?? r10;
        C1185L<InterfaceC3590w> c1185l;
        char c10;
        long j10;
        long j11;
        C1185L<InterfaceC3590w> c1185lMo5499x = mo5499x();
        if (c1185lMo5499x != null) {
            long j12 = C3581n.f12055j.f12021b;
            mapM5529b = C3581n.m5529b(j12, this, C3581n.f12049d.m5524e(j12));
        } else {
            mapM5529b = null;
        }
        C10085x c10085x = C10085x.f36819a;
        synchronized (C3581n.f12048c) {
            try {
                C3581n.m5530c(this);
                if (c1185lMo5499x == null || c1185lMo5499x.f3567d == 0) {
                    mo5503b();
                    C3568a c3568a = C3581n.f12055j;
                    C1185L<InterfaceC3590w> c1185l2 = c3568a.f12008h;
                    C3581n.m5549v(c3568a, C3581n.f12046a);
                    if (c1185l2 == null || !c1185l2.m2082c()) {
                        r10 = c10085x;
                        c1185l = null;
                    } else {
                        r10 = C3581n.f12053h;
                        c1185l = c1185l2;
                    }
                } else {
                    C3568a c3568a2 = C3581n.f12055j;
                    AbstractC3576i abstractC3576iM5506z = m5506z(C3581n.f12050e, c1185lMo5499x, mapM5529b, C3581n.f12049d.m5524e(c3568a2.f12021b));
                    if (!C19981l.m26521c(abstractC3576iM5506z, AbstractC3576i.b.f12025a)) {
                        return abstractC3576iM5506z;
                    }
                    mo5503b();
                    c1185l = c3568a2.f12008h;
                    C3581n.m5549v(c3568a2, C3581n.f12046a);
                    mo5480B(null);
                    c3568a2.f12008h = null;
                    r10 = C3581n.f12053h;
                }
                Unit unit = Unit.f64582a;
                this.f12013m = true;
                if (c1185l != null) {
                    C0214e c0214e = new C0214e(c1185l);
                    if (!c1185l.m2081b()) {
                        int size = ((Collection) r10).size();
                        for (int i10 = 0; i10 < size; i10++) {
                            ((InterfaceC21237p) r10.get(i10)).invoke(c0214e, this);
                        }
                    }
                }
                if (c1185lMo5499x != null && c1185lMo5499x.m2082c()) {
                    C0214e c0214e2 = new C0214e(c1185lMo5499x);
                    int size2 = ((Collection) r10).size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        ((InterfaceC21237p) r10.get(i11)).invoke(c0214e2, this);
                    }
                }
                synchronized (C3581n.f12048c) {
                    try {
                        mo5504p();
                        C3581n.m5533f();
                        if (c1185l != null) {
                            Object[] objArr = c1185l.f3565b;
                            long[] jArr = c1185l.f3564a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i12 = 0;
                                c10 = 7;
                                j10 = 128;
                                while (true) {
                                    long j13 = jArr[i12];
                                    j11 = 255;
                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j13 & 255) < 128) {
                                                C3581n.m5544q((InterfaceC3590w) objArr[(i12 << 3) + i14]);
                                            }
                                            j13 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        }
                                        if (i12 != length) {
                                            break;
                                        }
                                        i12++;
                                    }
                                }
                            } else {
                                c10 = 7;
                                j10 = 128;
                                j11 = 255;
                            }
                        } else {
                            c10 = 7;
                            j10 = 128;
                            j11 = 255;
                        }
                        if (c1185lMo5499x != null) {
                            Object[] objArr2 = c1185lMo5499x.f3565b;
                            long[] jArr2 = c1185lMo5499x.f3564a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i15 = 0;
                                while (true) {
                                    long j14 = jArr2[i15];
                                    if ((((~j14) << c10) & j14 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i15 != length2) {
                                            break;
                                            break;
                                        }
                                        i15++;
                                    } else {
                                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                        for (int i17 = 0; i17 < i16; i17++) {
                                            if ((j14 & j11) < j10) {
                                                C3581n.m5544q((InterfaceC3590w) objArr2[(i15 << 3) + i17]);
                                            }
                                            j14 >>= 8;
                                        }
                                        if (i16 != 8) {
                                            break;
                                        }
                                        if (i15 != length2) {
                                            break;
                                        }
                                        i15++;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = this.f12009i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i18 = 0; i18 < size3; i18++) {
                                C3581n.m5544q((InterfaceC3590w) arrayList.get(i18));
                            }
                        }
                        this.f12009i = null;
                        Unit unit2 = Unit.f64582a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return AbstractC3576i.b.f12025a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public C1185L<InterfaceC3590w> mo5499x() {
        return this.f12008h;
    }

    @Override // p253M0.AbstractC3574g
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public InterfaceC21233l<Object, Unit> mo5485e() {
        return this.f12005e;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x011e A[PHI: r11 r17 r24 r25
      0x011e: PHI (r11v8 java.util.ArrayList) = 
      (r11v5 java.util.ArrayList)
      (r11v5 java.util.ArrayList)
      (r11v5 java.util.ArrayList)
      (r11v6 java.util.ArrayList)
      (r11v9 java.util.ArrayList)
     binds: [B:19:0x0098, B:22:0x00a0, B:33:0x00ca, B:50:0x011b, B:14:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x011e: PHI (r17v6 int) = (r17v5 int), (r17v5 int), (r17v5 int), (r17v5 int), (r17v7 int) binds: [B:19:0x0098, B:22:0x00a0, B:33:0x00ca, B:50:0x011b, B:14:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x011e: PHI (r24v3 java.util.ArrayList) = 
      (r24v2 java.util.ArrayList)
      (r24v2 java.util.ArrayList)
      (r24v2 java.util.ArrayList)
      (r24v2 java.util.ArrayList)
      (r24v4 java.util.ArrayList)
     binds: [B:19:0x0098, B:22:0x00a0, B:33:0x00ca, B:50:0x011b, B:14:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x011e: PHI (r25v7 M0.l) = (r25v5 M0.l), (r25v5 M0.l), (r25v5 M0.l), (r25v5 M0.l), (r25v8 M0.l) binds: [B:19:0x0098, B:22:0x00a0, B:33:0x00ca, B:50:0x011b, B:14:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0175  */
    /* JADX WARN: Code duplicated, block: B:68:0x017f  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b3 A[LOOP:3: B:78:0x01b1->B:79:0x01b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:87:0x0196 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: z */
    public final AbstractC3576i m5506z(long j10, C1185L c1185l, HashMap map, C3579l c3579l) throws Throwable {
        ArrayList arrayList;
        ArrayList arrayListM14465u0;
        ArrayList arrayList2;
        int size;
        int i10;
        ArrayList arrayList3;
        int size2;
        int i11;
        InterfaceC3590w interfaceC3590w;
        AbstractC3592y abstractC3592y;
        Object[] objArr;
        long[] jArr;
        Throwable th2;
        C3579l c3579l2;
        int i12;
        Object[] objArr2;
        long[] jArr2;
        long j11;
        C3579l c3579l3;
        int i13;
        ArrayList arrayList4;
        ArrayList arrayList5;
        AbstractC3592y abstractC3592yMo5574u;
        C3579l c3579lM5526g = mo5484d().m5527q(mo5487g()).m5526g(this.f12010j);
        Object[] objArr3 = c1185l.f3565b;
        long[] jArr3 = c1185l.f3564a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i14 = 0;
            arrayList2 = null;
            arrayListM14465u0 = null;
            Throwable th3 = null;
            while (true) {
                long j12 = jArr3[i14];
                C3579l c3579l4 = c3579lM5526g;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i15 = 8;
                    int i16 = 8 - ((~(i14 - length)) >>> 31);
                    th2 = th3;
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j12 & 255) < 128) {
                            i12 = i15;
                            InterfaceC3590w interfaceC3590w2 = (InterfaceC3590w) objArr3[(i14 << 3) + i17];
                            objArr2 = objArr3;
                            AbstractC3592y abstractC3592yMo5552L = interfaceC3590w2.mo5552L();
                            jArr2 = jArr3;
                            j11 = j12;
                            AbstractC3592y abstractC3592yM5546s = C3581n.m5546s(abstractC3592yMo5552L, j10, c3579l);
                            if (abstractC3592yM5546s == null) {
                                arrayList4 = arrayList2;
                                arrayList5 = arrayListM14465u0;
                                c3579l3 = c3579l4;
                            } else {
                                arrayList4 = arrayList2;
                                arrayList5 = arrayListM14465u0;
                                C3579l c3579l5 = c3579l4;
                                AbstractC3592y abstractC3592yM5546s2 = C3581n.m5546s(abstractC3592yMo5552L, mo5487g(), c3579l5);
                                if (abstractC3592yM5546s2 == null) {
                                    c3579l3 = c3579l5;
                                } else {
                                    i13 = i17;
                                    c3579l3 = c3579l5;
                                    if (abstractC3592yM5546s2.f12096a == 1 || abstractC3592yM5546s.equals(abstractC3592yM5546s2)) {
                                        arrayList2 = arrayList4;
                                        arrayListM14465u0 = arrayList5;
                                    } else {
                                        AbstractC3592y abstractC3592yM5546s3 = C3581n.m5546s(abstractC3592yMo5552L, mo5487g(), mo5484d());
                                        if (abstractC3592yM5546s3 == null) {
                                            C3581n.m5545r();
                                            throw th2;
                                        }
                                        if (map == null || (abstractC3592yMo5574u = (AbstractC3592y) map.get(abstractC3592yM5546s)) == null) {
                                            abstractC3592yMo5574u = interfaceC3590w2.mo5574u(abstractC3592yM5546s2, abstractC3592yM5546s, abstractC3592yM5546s3);
                                        }
                                        if (abstractC3592yMo5574u == null) {
                                            return new AbstractC3576i.a(this);
                                        }
                                        if (abstractC3592yMo5574u.equals(abstractC3592yM5546s3)) {
                                            arrayList2 = arrayList4;
                                            arrayListM14465u0 = arrayList5;
                                        } else if (abstractC3592yMo5574u.equals(abstractC3592yM5546s)) {
                                            arrayList2 = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayList2.add(new Pair(interfaceC3590w2, abstractC3592yM5546s.mo5573c(mo5487g())));
                                            arrayListM14465u0 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayListM14465u0.add(interfaceC3590w2);
                                        } else {
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            arrayList4.add(!abstractC3592yMo5574u.equals(abstractC3592yM5546s2) ? new Pair(interfaceC3590w2, abstractC3592yMo5574u) : new Pair(interfaceC3590w2, abstractC3592yM5546s2.mo5573c(mo5487g())));
                                            arrayList2 = arrayList4;
                                            arrayListM14465u0 = arrayList5;
                                        }
                                    }
                                }
                            }
                            i13 = i17;
                            arrayList2 = arrayList4;
                            arrayListM14465u0 = arrayList5;
                        } else {
                            i12 = i15;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            j11 = j12;
                            c3579l3 = c3579l4;
                            i13 = i17;
                        }
                        j12 = j11 >> i12;
                        i17 = i13 + 1;
                        objArr3 = objArr2;
                        i15 = i12;
                        jArr3 = jArr2;
                        c3579l4 = c3579l3;
                    }
                    objArr = objArr3;
                    jArr = jArr3;
                    c3579l2 = c3579l4;
                    if (i16 != i15) {
                        break;
                    }
                } else {
                    objArr = objArr3;
                    jArr = jArr3;
                    th2 = th3;
                    c3579l2 = c3579l4;
                }
                if (i14 != length) {
                    i14++;
                    th3 = th2;
                    objArr3 = objArr;
                    jArr3 = jArr;
                    c3579lM5526g = c3579l2;
                } else {
                    arrayList = arrayList2;
                }
            }
            if (arrayList2 != null) {
                m5505v();
                size2 = arrayList2.size();
                for (i11 = 0; i11 < size2; i11++) {
                    Pair pair = (Pair) arrayList2.get(i11);
                    interfaceC3590w = (InterfaceC3590w) pair.component1();
                    abstractC3592y = (AbstractC3592y) pair.component2();
                    abstractC3592y.f12096a = j10;
                    synchronized (C3581n.f12048c) {
                        abstractC3592y.f12097b = interfaceC3590w.mo5552L();
                        interfaceC3590w.mo5553d(abstractC3592y);
                        Unit unit = Unit.f64582a;
                    }
                }
            }
            if (arrayListM14465u0 != null) {
                size = arrayListM14465u0.size();
                for (i10 = 0; i10 < size; i10++) {
                    c1185l.m2055l((InterfaceC3590w) arrayListM14465u0.get(i10));
                }
                arrayList3 = this.f12009i;
                if (arrayList3 != null) {
                    arrayListM14465u0 = C10083v.m14465u0(arrayListM14465u0, arrayList3);
                }
                this.f12009i = arrayListM14465u0;
            }
            return AbstractC3576i.b.f12025a;
        }
        arrayList = null;
        arrayListM14465u0 = null;
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            m5505v();
            size2 = arrayList2.size();
            while (i11 < size2) {
                Pair pair2 = (Pair) arrayList2.get(i11);
                interfaceC3590w = (InterfaceC3590w) pair2.component1();
                abstractC3592y = (AbstractC3592y) pair2.component2();
                abstractC3592y.f12096a = j10;
                synchronized (C3581n.f12048c) {
                    abstractC3592y.f12097b = interfaceC3590w.mo5552L();
                    interfaceC3590w.mo5553d(abstractC3592y);
                    Unit unit2 = Unit.f64582a;
                }
            }
        }
        if (arrayListM14465u0 != null) {
            size = arrayListM14465u0.size();
            while (i10 < size) {
                c1185l.m2055l((InterfaceC3590w) arrayListM14465u0.get(i10));
            }
            arrayList3 = this.f12009i;
            if (arrayList3 != null) {
                arrayListM14465u0 = C10083v.m14465u0(arrayListM14465u0, arrayList3);
            }
            this.f12009i = arrayListM14465u0;
        }
        return AbstractC3576i.b.f12025a;
    }
}
