package p984z0;

import ai.C8531h;
import android.os.Trace;
import bi.C10087z;
import com.apple.android.music.browse.C10645i;
import com.google.android.gms.internal.measurement.C17253t2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p001A0.C0006a;
import p001A0.C0013h;
import p022B0.C0214e;
import p022B0.C0215f;
import p108F.AbstractC1196X;
import p108F.C1175B;
import p108F.C1180G;
import p108F.C1184K;
import p108F.C1185L;
import p108F.C1186M;
import p108F.C1195W;
import p111F2.C1236a;
import p151H0.C1859o;
import p253M0.AbstractC3591x;
import p253M0.InterfaceC3590w;
import p274N0.C3792h;
import p368Rb.C5072r;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p806p.AbstractC21289b;

/* JADX INFO: renamed from: z0.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25505A implements InterfaceC25536L, InterfaceC25582f1, InterfaceC25552T0, InterfaceC25515D0 {

    /* JADX INFO: renamed from: H */
    public C1184K<Object, Object> f87722H;

    /* JADX INFO: renamed from: L */
    public boolean f87723L;

    /* JADX INFO: renamed from: M */
    public InterfaceC25591i1 f87724M;

    /* JADX INFO: renamed from: Q */
    public C25524G0 f87725Q;

    /* JADX INFO: renamed from: T */
    public C25505A f87726T;

    /* JADX INFO: renamed from: U */
    public int f87727U;

    /* JADX INFO: renamed from: V */
    public final C17253t2 f87728V;

    /* JADX INFO: renamed from: W */
    public final C1859o f87729W;

    /* JADX INFO: renamed from: X */
    public final C25613q f87730X;

    /* JADX INFO: renamed from: Y */
    public int f87731Y;

    /* JADX INFO: renamed from: Z */
    public InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> f87732Z;

    /* JADX INFO: renamed from: a */
    public final AbstractC25634x f87733a;

    /* JADX INFO: renamed from: b */
    public final AbstractC21289b f87734b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference<Object> f87735c;

    /* JADX INFO: renamed from: d */
    public final Object f87736d;

    /* JADX INFO: renamed from: e */
    public final C1186M f87737e;

    /* JADX INFO: renamed from: f */
    public final C25600l1 f87738f;

    /* JADX INFO: renamed from: g */
    public final C1184K<Object, Object> f87739g;

    /* JADX INFO: renamed from: h */
    public final C1185L<C25550S0> f87740h;

    /* JADX INFO: renamed from: j */
    public final C1185L<C25550S0> f87741j;

    /* JADX INFO: renamed from: k */
    public final C1184K<Object, Object> f87742k;

    /* JADX INFO: renamed from: l */
    public final C0006a f87743l;

    /* JADX INFO: renamed from: x */
    public final C0006a f87744x;

    /* JADX INFO: renamed from: y */
    public final C1184K<Object, Object> f87745y;

    public C25505A() {
        throw null;
    }

    public C25505A(AbstractC25634x abstractC25634x, AbstractC21289b abstractC21289b) {
        this.f87733a = abstractC25634x;
        this.f87734b = abstractC21289b;
        this.f87735c = new AtomicReference<>(null);
        this.f87736d = new Object();
        C1186M c1186m = new C1186M(new C1185L((Object) null));
        this.f87737e = c1186m;
        C25600l1 c25600l1 = new C25600l1();
        if (abstractC25634x.mo31731e()) {
            c25600l1.f87987l = new C1175B<>();
        }
        if (abstractC25634x.mo31733g()) {
            c25600l1.m31788e();
        }
        this.f87738f = c25600l1;
        this.f87739g = C1195W.m2076b();
        this.f87740h = new C1185L<>((Object) null);
        this.f87741j = new C1185L<>((Object) null);
        this.f87742k = C1195W.m2076b();
        C0006a c0006a = new C0006a();
        this.f87743l = c0006a;
        C0006a c0006a2 = new C0006a();
        this.f87744x = c0006a2;
        this.f87745y = C1195W.m2076b();
        this.f87722H = C1195W.m2076b();
        C17253t2 c17253t2 = new C17253t2();
        c17253t2.f55328a = abstractC25634x;
        this.f87728V = c17253t2;
        this.f87729W = new C1859o();
        C25613q c25613q = new C25613q(abstractC21289b, abstractC25634x, c25600l1, c1186m, c0006a, c0006a2, c17253t2, this);
        abstractC25634x.mo31944r(c25613q);
        this.f87730X = c25613q;
        boolean z10 = abstractC25634x instanceof C25554U0;
        this.f87732Z = C25589i.f87947a;
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: A */
    public final void mo31640A() {
        synchronized (this.f87736d) {
            try {
                for (Object obj : this.f87738f.f87979c) {
                    C25550S0 c25550s0 = obj instanceof C25550S0 ? (C25550S0) obj : null;
                    if (c25550s0 != null) {
                        c25550s0.invalidate();
                    }
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: B */
    public final <R> R mo31641B(InterfaceC25536L interfaceC25536L, int i10, InterfaceC21222a<? extends R> interfaceC21222a) {
        if (interfaceC25536L == null || interfaceC25536L.equals(this) || i10 < 0) {
            return interfaceC21222a.invoke();
        }
        this.f87726T = (C25505A) interfaceC25536L;
        this.f87727U = i10;
        try {
            return interfaceC21222a.invoke();
        } finally {
            this.f87726T = null;
            this.f87727U = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x01f5 A[Catch: all -> 0x01fd, TryCatch #8 {all -> 0x01fd, blocks: (B:133:0x01ed, B:135:0x01f5, B:137:0x01f9), top: B:160:0x01ed }] */
    /* JADX WARN: Code duplicated, block: B:173:0x014a A[EDGE_INSN: B:173:0x014a->B:84:0x014a BREAK  A[LOOP:2: B:62:0x00f2->B:80:0x0136], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0136 A[Catch: all -> 0x0126, LOOP:2: B:62:0x00f2->B:80:0x0136, LOOP_END, TryCatch #3 {all -> 0x0126, blocks: (B:70:0x0118, B:72:0x0122, B:76:0x012b, B:84:0x014a, B:90:0x016a, B:93:0x017d, B:80:0x0136, B:85:0x014f, B:99:0x019d, B:101:0x01aa), top: B:151:0x0118 }] */
    /* JADX INFO: renamed from: C */
    public final void m31642C(C0006a c0006a) throws Throwable {
        InterfaceC25571c interfaceC25571c;
        C1859o c1859o;
        C0006a c0006a2;
        C0006a c0006a3;
        boolean z10;
        long[] jArr;
        int i10;
        C0006a c0006a4;
        long[] jArr2;
        char c10;
        long j10;
        long j11;
        int i11;
        boolean zM2081b;
        int i12;
        boolean z11 = true;
        C0006a c0006a5 = this.f87744x;
        C25613q c25613q = this.f87730X;
        C3792h c3792hM31926h0 = c25613q.m31926h0();
        C1859o c1859o2 = this.f87729W;
        c1859o2.m3085g(this.f87737e, c3792hM31926h0);
        try {
            if (c0006a.f8b.m48j1()) {
                try {
                    if (c0006a5.f8b.m48j1() && this.f87725Q == null) {
                        c1859o2.m3081b();
                    }
                    return;
                } finally {
                    c1859o2.m3080a();
                }
            }
            C25524G0 c25524g0 = this.f87725Q;
            if (c25524g0 == null || (interfaceC25571c = c25524g0.f87790l) == null) {
                interfaceC25571c = this.f87734b;
            }
            Trace.beginSection(C19981l.m26521c(interfaceC25571c, c25524g0 != null ? c25524g0.f87790l : null) ? "Compose:recordChanges" : "Compose:applyChanges");
            try {
                C25524G0 c25524g1 = this.f87725Q;
                if (c25524g1 == null || (c1859o = c25524g1.f87789k) == null) {
                    c1859o = c1859o2;
                }
                interfaceC25571c.getClass();
                C25609o1 c25609o1M31790g = this.f87738f.m31790g();
                int i13 = 0;
                try {
                    c0006a.m34h1(interfaceC25571c, c25609o1M31790g, c1859o, c25613q.m31926h0());
                    Unit unit = Unit.f64582a;
                    c25609o1M31790g.m31875e(true);
                    interfaceC25571c.mo27647g();
                    Trace.endSection();
                    c1859o2.m3082c();
                    c1859o2.m3083d();
                    if (this.f87723L) {
                        try {
                            try {
                                Trace.beginSection("Compose:unobserve");
                                try {
                                    this.f87723L = false;
                                    C1184K<Object, Object> c1184k = this.f87739g;
                                    long[] jArr3 = c1184k.f3557a;
                                    int length = jArr3.length - 2;
                                    if (length >= 0) {
                                        int i14 = 0;
                                        while (true) {
                                            long j12 = jArr3[i14];
                                            char c11 = 7;
                                            long j13 = -9187201950435737472L;
                                            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i15 = 8;
                                                int i16 = 8 - ((~(i14 - length)) >>> 31);
                                                z10 = z11;
                                                int i17 = i13;
                                                while (i17 < i16) {
                                                    if ((j12 & 255) < 128) {
                                                        c10 = c11;
                                                        int i18 = (i14 << 3) + i17;
                                                        j11 = j13;
                                                        Object obj = c1184k.f3558b[i18];
                                                        Object obj2 = c1184k.f3559c[i18];
                                                        if (obj2 instanceof C1185L) {
                                                            C19981l.m26523e(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                                            C1185L c1185l = (C1185L) obj2;
                                                            Object[] objArr = c1185l.f3565b;
                                                            long[] jArr4 = c1185l.f3564a;
                                                            int i19 = i15;
                                                            int length2 = jArr4.length - 2;
                                                            i10 = i17;
                                                            if (length2 >= 0) {
                                                                j10 = j12;
                                                                int i20 = 0;
                                                                while (true) {
                                                                    long j14 = jArr4[i20];
                                                                    c0006a4 = c0006a5;
                                                                    jArr2 = jArr3;
                                                                    if ((((~j14) << c10) & j14 & j11) == j11) {
                                                                        if (i20 != length2) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i20++;
                                                                        c0006a5 = c0006a4;
                                                                        jArr3 = jArr2;
                                                                        i19 = 8;
                                                                    } else {
                                                                        int i21 = 8 - ((~(i20 - length2)) >>> 31);
                                                                        int i22 = 0;
                                                                        while (i22 < i21) {
                                                                            if ((j14 & 255) < 128) {
                                                                                i12 = i22;
                                                                                int i23 = (i20 << 3) + i12;
                                                                                try {
                                                                                    if (!((C25550S0) objArr[i23]).m31706b()) {
                                                                                        c1185l.m2056m(i23);
                                                                                    }
                                                                                } catch (Throwable th2) {
                                                                                    th = th2;
                                                                                    Trace.endSection();
                                                                                    throw th;
                                                                                }
                                                                            } else {
                                                                                i12 = i22;
                                                                            }
                                                                            j14 >>= i19;
                                                                            i22 = i12 + 1;
                                                                        }
                                                                        if (i21 != i19) {
                                                                            break;
                                                                        }
                                                                        if (i20 != length2) {
                                                                            break;
                                                                        }
                                                                        i20++;
                                                                        c0006a5 = c0006a4;
                                                                        jArr3 = jArr2;
                                                                        i19 = 8;
                                                                    }
                                                                }
                                                            } else {
                                                                c0006a4 = c0006a5;
                                                                jArr2 = jArr3;
                                                                j10 = j12;
                                                            }
                                                            zM2081b = c1185l.m2081b();
                                                        } else {
                                                            i10 = i17;
                                                            c0006a4 = c0006a5;
                                                            jArr2 = jArr3;
                                                            j10 = j12;
                                                            C19981l.m26523e(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                                            zM2081b = !((C25550S0) obj2).m31706b() ? z10 : false;
                                                        }
                                                        if (zM2081b) {
                                                            c1184k.m2045l(i18);
                                                        }
                                                        i11 = 8;
                                                    } else {
                                                        i10 = i17;
                                                        c0006a4 = c0006a5;
                                                        jArr2 = jArr3;
                                                        c10 = c11;
                                                        j10 = j12;
                                                        j11 = j13;
                                                        i11 = i15;
                                                    }
                                                    j12 = j10 >> i11;
                                                    i17 = i10 + 1;
                                                    c11 = c10;
                                                    i15 = i11;
                                                    j13 = j11;
                                                    c0006a5 = c0006a4;
                                                    jArr3 = jArr2;
                                                }
                                                c0006a2 = c0006a5;
                                                jArr = jArr3;
                                                if (i16 != i15) {
                                                    break;
                                                }
                                            } else {
                                                z10 = z11;
                                                c0006a2 = c0006a5;
                                                jArr = jArr3;
                                            }
                                            if (i14 == length) {
                                                break;
                                            }
                                            i14++;
                                            z11 = z10;
                                            c0006a5 = c0006a2;
                                            jArr3 = jArr;
                                            i13 = 0;
                                        }
                                    } else {
                                        c0006a2 = c0006a5;
                                    }
                                    m31643D();
                                    Unit unit2 = Unit.f64582a;
                                    Trace.endSection();
                                    c0006a3 = c0006a2;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                c0006a5 = c0006a5;
                                if (c0006a5.f8b.m48j1()) {
                                    c1859o2.m3081b();
                                }
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            c0006a5 = c0006a5;
                            if (c0006a5.f8b.m48j1()) {
                                c1859o2.m3081b();
                            }
                            throw th;
                        }
                    } else {
                        c0006a3 = c0006a5;
                    }
                    try {
                        if (c0006a3.f8b.m48j1() && this.f87725Q == null) {
                            c1859o2.m3081b();
                        }
                        return;
                    } finally {
                        c1859o2.m3080a();
                    }
                } catch (Throwable th6) {
                    try {
                        c25609o1M31790g.m31875e(false);
                        throw th6;
                    } catch (Throwable th7) {
                        th = th7;
                        try {
                            Trace.endSection();
                            throw th;
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    }
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            c0006a5 = c0006a5;
        }
        try {
            if (c0006a5.f8b.m48j1() && this.f87725Q == null) {
                c1859o2.m3081b();
            }
            throw th;
        } finally {
            c1859o2.m3080a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a6 A[LOOP:2: B:16:0x005f->B:30:0x00a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x00b5 A[EDGE_INSN: B:83:0x00b5->B:32:0x00b5 BREAK  A[LOOP:2: B:16:0x005f->B:30:0x00a6], SYNTHETIC] */
    /* JADX INFO: renamed from: D */
    public final void m31643D() {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        long[] jArr2;
        int i10;
        long j13;
        char c11;
        long j14;
        long j15;
        int i11;
        boolean zM2081b;
        int i12;
        long j16;
        C1184K<Object, Object> c1184k = this.f87742k;
        long[] jArr3 = c1184k.f3557a;
        int length = jArr3.length - 2;
        char c12 = 7;
        long j17 = -9187201950435737472L;
        int i13 = 8;
        if (length >= 0) {
            int i14 = 0;
            long j18 = 128;
            while (true) {
                long j19 = jArr3[i14];
                j11 = 255;
                if ((((~j19) << c12) & j19 & j17) != j17) {
                    int i15 = 8 - ((~(i14 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j19 & 255) < j18) {
                            c11 = c12;
                            int i17 = (i14 << 3) + i16;
                            j14 = j17;
                            Object obj = c1184k.f3558b[i17];
                            Object obj2 = c1184k.f3559c[i17];
                            boolean z10 = obj2 instanceof C1185L;
                            C1184K<Object, Object> c1184k2 = this.f87739g;
                            if (z10) {
                                C19981l.m26523e(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                C1185L c1185l = (C1185L) obj2;
                                Object[] objArr = c1185l.f3565b;
                                long[] jArr4 = c1185l.f3564a;
                                j15 = j18;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j13 = j19;
                                    int i18 = i13;
                                    int i19 = 0;
                                    while (true) {
                                        long j20 = jArr4[i19];
                                        jArr2 = jArr3;
                                        i10 = length;
                                        if ((((~j20) << c11) & j20 & j14) == j14) {
                                            if (i19 != length2) {
                                                break;
                                                break;
                                            }
                                            i19++;
                                            jArr3 = jArr2;
                                            length = i10;
                                            i18 = 8;
                                        } else {
                                            int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                            int i21 = 0;
                                            while (i21 < i20) {
                                                if ((j20 & 255) < j15) {
                                                    i12 = i21;
                                                    int i22 = (i19 << 3) + i12;
                                                    j16 = j20;
                                                    if (!c1184k2.m2070b((InterfaceC25540N) objArr[i22])) {
                                                        c1185l.m2056m(i22);
                                                    }
                                                } else {
                                                    i12 = i21;
                                                    j16 = j20;
                                                }
                                                j20 = j16 >> i18;
                                                i21 = i12 + 1;
                                            }
                                            if (i20 != i18) {
                                                break;
                                            }
                                            if (i19 != length2) {
                                                break;
                                            }
                                            i19++;
                                            jArr3 = jArr2;
                                            length = i10;
                                            i18 = 8;
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i10 = length;
                                    j13 = j19;
                                }
                                zM2081b = c1185l.m2081b();
                            } else {
                                jArr2 = jArr3;
                                i10 = length;
                                j13 = j19;
                                j15 = j18;
                                C19981l.m26523e(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                zM2081b = !c1184k2.m2070b((InterfaceC25540N) obj2);
                            }
                            if (zM2081b) {
                                c1184k.m2045l(i17);
                            }
                            i11 = 8;
                        } else {
                            jArr2 = jArr3;
                            i10 = length;
                            j13 = j19;
                            c11 = c12;
                            j14 = j17;
                            j15 = j18;
                            i11 = i13;
                        }
                        j19 = j13 >> i11;
                        i16++;
                        i13 = i11;
                        c12 = c11;
                        j17 = j14;
                        j18 = j15;
                        jArr3 = jArr2;
                        length = i10;
                    }
                    jArr = jArr3;
                    int i23 = length;
                    c10 = c12;
                    j10 = j17;
                    j12 = j18;
                    if (i15 != i13) {
                        break;
                    } else {
                        length = i23;
                    }
                } else {
                    jArr = jArr3;
                    c10 = c12;
                    j10 = j17;
                    j12 = j18;
                }
                if (i14 == length) {
                    break;
                }
                i14++;
                c12 = c10;
                j17 = j10;
                j18 = j12;
                jArr3 = jArr;
                i13 = 8;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 255;
            j12 = 128;
        }
        C1185L<C25550S0> c1185l2 = this.f87741j;
        if (!c1185l2.m2082c()) {
            return;
        }
        Object[] objArr2 = c1185l2.f3565b;
        long[] jArr5 = c1185l2.f3564a;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i24 = 0;
        while (true) {
            long j21 = jArr5[i24];
            if ((((~j21) << c10) & j21 & j10) != j10) {
                int i25 = 8 - ((~(i24 - length3)) >>> 31);
                for (int i26 = 0; i26 < i25; i26++) {
                    if ((j21 & j11) < j12) {
                        int i27 = (i24 << 3) + i26;
                        if (!(((C25550S0) objArr2[i27]).f87830g != null)) {
                            c1185l2.m2056m(i27);
                        }
                    }
                    j21 >>= 8;
                }
                if (i25 != 8) {
                    return;
                }
            }
            if (i24 == length3) {
                return;
            } else {
                i24++;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final boolean m31644E() {
        boolean z10;
        synchronized (this.f87736d) {
            z10 = true;
            if (this.f87731Y != 1) {
                z10 = false;
            }
            if (z10) {
                this.f87731Y = 0;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: F */
    public final C25524G0 m31645F(boolean z10, InterfaceC21237p interfaceC21237p) {
        if (this.f87725Q != null) {
            C25535K0.m31695b("A pausable composition is in progress");
        }
        Object obj = this.f87736d;
        C25524G0 c25524g0 = new C25524G0(this, this.f87733a, this.f87730X, this.f87737e, interfaceC21237p, z10, this.f87734b, obj);
        this.f87725Q = c25524g0;
        return c25524g0;
    }

    /* JADX INFO: renamed from: G */
    public final void m31646G() {
        AtomicReference<Object> atomicReference = this.f87735c;
        Object obj = C25508B.f87754a;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                C25628v.m31961b("pending composition has not been applied");
                throw new C8531h();
            }
            if (andSet instanceof Set) {
                m31671u((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                C25628v.m31961b("corrupt pendingModifications drain: " + atomicReference);
                throw new C8531h();
            }
            for (Set<? extends Object> set : (Set[]) andSet) {
                m31671u(set, true);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m31647H() {
        AtomicReference<Object> atomicReference = this.f87735c;
        Object andSet = atomicReference.getAndSet(null);
        if (C19981l.m26521c(andSet, C25508B.f87754a)) {
            return;
        }
        if (andSet instanceof Set) {
            m31671u((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set<? extends Object> set : (Set[]) andSet) {
                m31671u(set, false);
            }
            return;
        }
        if (andSet != null) {
            C25628v.m31961b("corrupt pendingModifications drain: " + atomicReference);
            throw new C8531h();
        }
        if (this.f87725Q == null) {
            C25628v.m31960a("calling recordModificationsOf and applyChanges concurrently is not supported");
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m31648I() {
        AtomicReference<Object> atomicReference = this.f87735c;
        Object andSet = atomicReference.getAndSet(C10087z.f36821a);
        if (C19981l.m26521c(andSet, C25508B.f87754a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            m31671u((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            C25628v.m31961b("corrupt pendingModifications drain: " + atomicReference);
            throw new C8531h();
        }
        for (Set<? extends Object> set : (Set[]) andSet) {
            m31671u(set, false);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m31649J() {
        String str;
        int i10 = this.f87731Y;
        if (i10 != 0) {
            if (i10 == 1) {
                str = "The composition should be activated before setting content.";
            } else if (i10 != 2) {
                str = i10 != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            C25535K0.m31695b(str);
        }
        if (this.f87725Q == null) {
            return;
        }
        C25535K0.m31695b("A pausable composition is in progress");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00cd A[Catch: all -> 0x0042, LOOP:0: B:47:0x008c->B:61:0x00cd, LOOP_END, TryCatch #0 {all -> 0x0042, blocks: (B:4:0x000b, B:6:0x0010, B:8:0x0018, B:10:0x001f, B:14:0x0029, B:16:0x002f, B:13:0x0024, B:25:0x0047, B:27:0x004d, B:32:0x0058, B:36:0x005e, B:37:0x0067, B:39:0x006b, B:40:0x0074, B:42:0x007c, B:44:0x0080, B:47:0x008c, B:49:0x009c, B:51:0x00a8, B:53:0x00b2, B:57:0x00c1, B:61:0x00cd, B:62:0x00d0, B:65:0x00d5), top: B:78:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00d5 A[Catch: all -> 0x0042, EDGE_INSN: B:65:0x00d5->B:66:0x00da BREAK  A[LOOP:0: B:47:0x008c->B:61:0x00cd], TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:4:0x000b, B:6:0x0010, B:8:0x0018, B:10:0x001f, B:14:0x0029, B:16:0x002f, B:13:0x0024, B:25:0x0047, B:27:0x004d, B:32:0x0058, B:36:0x005e, B:37:0x0067, B:39:0x006b, B:40:0x0074, B:42:0x007c, B:44:0x0080, B:47:0x008c, B:49:0x009c, B:51:0x00a8, B:53:0x00b2, B:57:0x00c1, B:61:0x00cd, B:62:0x00d0, B:65:0x00d5), top: B:78:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5 A[SYNTHETIC] */
    /* JADX INFO: renamed from: K */
    public final EnumC25572c0 m31650K(C25550S0 c25550s0, C25565a c25565a, Object obj) {
        synchronized (this.f87736d) {
            try {
                C25505A c25505a = this.f87726T;
                C25505A c25505a2 = null;
                if (c25505a != null) {
                    C25600l1 c25600l1 = this.f87738f;
                    int i10 = this.f87727U;
                    if (c25600l1.f87983g) {
                        C25628v.m31960a("Writer is active");
                    }
                    if (i10 < 0 || i10 >= c25600l1.f87978b) {
                        C25628v.m31960a("Invalid group index");
                    }
                    if (c25600l1.m31791q(c25565a)) {
                        int i11 = c25600l1.f87977a[(i10 * 5) + 3] + i10;
                        int i12 = c25565a.f87904a;
                        if (i10 > i12 || i12 >= i11) {
                            c25505a = null;
                        }
                    } else {
                        c25505a = null;
                    }
                    c25505a2 = c25505a;
                }
                if (c25505a2 == null) {
                    C25613q c25613q = this.f87730X;
                    if (c25613q.f88039F && c25613q.m31903D0(c25550s0, obj)) {
                        return EnumC25572c0.IMMINENT;
                    }
                    if (obj != null && (obj instanceof InterfaceC25540N)) {
                        Object objM2072d = this.f87722H.m2072d(c25550s0);
                        if (objM2072d != null) {
                            if (!(objM2072d instanceof C1185L)) {
                                if (objM2072d != C25588h1.f87946a) {
                                    C0215f.m421a(this.f87722H, c25550s0, obj);
                                    break;
                                }
                            } else {
                                C1185L c1185l = (C1185L) objM2072d;
                                Object[] objArr = c1185l.f3565b;
                                long[] jArr = c1185l.f3564a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    C0215f.m421a(this.f87722H, c25550s0, obj);
                                    break;
                                }
                                int i13 = 0;
                                loop0: while (true) {
                                    long j10 = jArr[i13];
                                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i13 == length) {
                                            C0215f.m421a(this.f87722H, c25550s0, obj);
                                            break;
                                        }
                                        i13++;
                                    } else {
                                        int i14 = 8;
                                        int i15 = 8 - ((~(i13 - length)) >>> 31);
                                        int i16 = 0;
                                        while (i16 < i15) {
                                            if ((j10 & 255) < 128 && objArr[(i13 << 3) + i16] == C25588h1.f87946a) {
                                                break loop0;
                                            }
                                            j10 >>= i14;
                                            i16++;
                                            i14 = i14;
                                        }
                                        if (i15 == i14) {
                                            if (i13 == length) {
                                                i13++;
                                            }
                                        }
                                        C0215f.m421a(this.f87722H, c25550s0, obj);
                                        break;
                                    }
                                }
                            }
                        } else {
                            C0215f.m421a(this.f87722H, c25550s0, obj);
                            break;
                        }
                    } else {
                        this.f87722H.m2046m(c25550s0, C25588h1.f87946a);
                    }
                }
                if (c25505a2 != null) {
                    return c25505a2.m31650K(c25550s0, c25565a, obj);
                }
                this.f87733a.mo31738m(this);
                return this.f87730X.f88039F ? EnumC25572c0.DEFERRED : EnumC25572c0.SCHEDULED;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m31651L(Object obj) {
        Object objM2072d = this.f87739g.m2072d(obj);
        if (objM2072d == null) {
            return;
        }
        boolean z10 = objM2072d instanceof C1185L;
        C1184K<Object, Object> c1184k = this.f87745y;
        if (!z10) {
            C25550S0 c25550s0 = (C25550S0) objM2072d;
            if (c25550s0.m31707c(obj) == EnumC25572c0.IMMINENT) {
                C0215f.m421a(c1184k, obj, c25550s0);
                return;
            }
            return;
        }
        C1185L c1185l = (C1185L) objM2072d;
        Object[] objArr = c1185l.f3565b;
        long[] jArr = c1185l.f3564a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        C25550S0 c25550s1 = (C25550S0) objArr[(i10 << 3) + i12];
                        if (c25550s1.m31707c(obj) == EnumC25572c0.IMMINENT) {
                            C0215f.m421a(c1184k, obj, c25550s1);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ca A[LOOP:0: B:30:0x0078->B:45:0x00ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ce A[EDGE_INSN: B:52:0x00ce->B:46:0x00ce BREAK  A[LOOP:0: B:30:0x0078->B:45:0x00ca], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    @Override // p984z0.InterfaceC25536L, p984z0.InterfaceC25552T0
    /* JADX INFO: renamed from: a */
    public final void mo31652a(Object obj) {
        C25550S0 c25550s0M31924f0;
        int i10;
        boolean z10;
        C25613q c25613q = this.f87730X;
        if (c25613q.f88034A <= 0 && (c25550s0M31924f0 = c25613q.m31924f0()) != null) {
            int i11 = c25550s0M31924f0.f87825b | 1;
            c25550s0M31924f0.f87825b = i11;
            if ((i11 & 32) == 0) {
                C1180G<Object> c1180g = c25550s0M31924f0.f87829f;
                if (c1180g == null) {
                    c1180g = new C1180G<>((Object) null);
                    c25550s0M31924f0.f87829f = c1180g;
                }
                int i12 = c25550s0M31924f0.f87828e;
                int iM2020e = c1180g.m2020e(obj);
                if (iM2020e < 0) {
                    iM2020e = ~iM2020e;
                    i10 = -1;
                } else {
                    i10 = c1180g.f3532c[iM2020e];
                }
                c1180g.f3531b[iM2020e] = obj;
                c1180g.f3532c[iM2020e] = i12;
                if (i10 == c25550s0M31924f0.f87828e) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            this.f87728V.m21714a();
            if (z10) {
                return;
            }
            if (obj instanceof AbstractC3591x) {
                ((AbstractC3591x) obj).m5576j(1);
            }
            C0215f.m421a(this.f87739g, obj, c25550s0M31924f0);
            if (obj instanceof InterfaceC25540N) {
                InterfaceC25540N<?> interfaceC25540N = (InterfaceC25540N) obj;
                C25538M.a aVarMo31700t = interfaceC25540N.mo31700t();
                C1184K<Object, Object> c1184k = this.f87742k;
                C0215f.m423c(c1184k, obj);
                C1180G c1180g2 = aVarMo31700t.f87808e;
                Object[] objArr = c1180g2.f3531b;
                long[] jArr = c1180g2.f3530a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j10 = jArr[i13];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i13 != length) {
                                break;
                                break;
                            }
                            i13++;
                        } else {
                            int i14 = 8;
                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                            int i16 = 0;
                            while (i16 < i15) {
                                if ((j10 & 255) < 128) {
                                    InterfaceC3590w interfaceC3590w = (InterfaceC3590w) objArr[(i13 << 3) + i16];
                                    if (interfaceC3590w instanceof AbstractC3591x) {
                                        ((AbstractC3591x) interfaceC3590w).m5576j(1);
                                    }
                                    C0215f.m421a(c1184k, interfaceC3590w, obj);
                                }
                                j10 >>= i14;
                                i16++;
                                i14 = i14;
                            }
                            if (i15 != i14) {
                                break;
                            } else if (i13 != length) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                    }
                }
                Object obj2 = aVarMo31700t.f87809f;
                C1184K<InterfaceC25540N<?>, Object> c1184k2 = c25550s0M31924f0.f87830g;
                if (c1184k2 == null) {
                    c1184k2 = new C1184K<>((Object) null);
                    c25550s0M31924f0.f87830g = c1184k2;
                }
                c1184k2.m2046m(interfaceC25540N, obj2);
            }
        }
    }

    @Override // p984z0.InterfaceC25582f1
    /* JADX INFO: renamed from: b */
    public final void mo31653b(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        m31644E();
        m31649J();
        C25613q c25613q = this.f87730X;
        c25613q.f88080z = 100;
        c25613q.f88079y = true;
        this.f87732Z = interfaceC21237p;
        this.f87733a.mo31728a(this, interfaceC21237p);
        c25613q.m31920b0();
    }

    @Override // p984z0.InterfaceC25631w
    /* JADX INFO: renamed from: c */
    public final void mo11528c(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        boolean zM31644E = m31644E();
        m31649J();
        AbstractC25634x abstractC25634x = this.f87733a;
        if (!zM31644E) {
            this.f87732Z = interfaceC21237p;
            abstractC25634x.mo31728a(this, interfaceC21237p);
            return;
        }
        C25613q c25613q = this.f87730X;
        c25613q.f88080z = 100;
        c25613q.f88079y = true;
        this.f87732Z = interfaceC21237p;
        abstractC25634x.mo31728a(this, interfaceC21237p);
        c25613q.m31920b0();
    }

    @Override // p984z0.InterfaceC25552T0
    /* JADX INFO: renamed from: d */
    public final void mo31654d() {
        this.f87723L = true;
        this.f87728V.m21714a();
    }

    @Override // p984z0.InterfaceC25631w
    public final void dispose() {
        int i10 = 3;
        synchronized (this.f87736d) {
            try {
                if (this.f87730X.f88039F) {
                    C25535K0.m31695b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.f87731Y != 3) {
                    this.f87731Y = 3;
                    this.f87732Z = C25589i.f87948b;
                    C0006a c0006a = this.f87730X.f88045L;
                    if (c0006a != null) {
                        m31642C(c0006a);
                    }
                    boolean z10 = this.f87738f.f87978b > 0;
                    if (z10 || !this.f87737e.f3570a.m2081b()) {
                        C1859o c1859o = this.f87729W;
                        try {
                            c1859o.m3085g(this.f87737e, this.f87730X.m31926h0());
                            if (z10) {
                                this.f87734b.getClass();
                                C25609o1 c25609o1M31790g = this.f87738f.m31790g();
                                try {
                                    c25609o1M31790g.m31883n(c25609o1M31790g.f88017t, new C10645i(this.f87729W, i10));
                                    c25609o1M31790g.m31856J();
                                    Unit unit = Unit.f64582a;
                                    c25609o1M31790g.m31875e(true);
                                    this.f87734b.clear();
                                    this.f87734b.mo27647g();
                                    c1859o.m3082c();
                                } catch (Throwable th2) {
                                    c25609o1M31790g.m31875e(false);
                                    throw th2;
                                }
                            }
                            c1859o.m3081b();
                            c1859o.m3080a();
                        } catch (Throwable th3) {
                            c1859o.m3080a();
                            throw th3;
                        }
                    }
                    C25613q c25613q = this.f87730X;
                    c25613q.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        c25613q.f88056b.mo31946w(c25613q);
                        c25613q.f88038E.clear();
                        c25613q.f88073s.clear();
                        c25613q.f88059e.f8b.m46h1();
                        c25613q.f88076v = null;
                        c25613q.f88055a.clear();
                        Unit unit2 = Unit.f64582a;
                        Trace.endSection();
                    } catch (Throwable th4) {
                        Trace.endSection();
                        throw th4;
                    }
                }
                Unit unit3 = Unit.f64582a;
            } catch (Throwable th5) {
                throw th5;
            }
        }
        this.f87733a.mo31746x(this);
    }

    @Override // p984z0.InterfaceC25631w
    /* JADX INFO: renamed from: e */
    public final boolean mo31655e() {
        return this.f87731Y == 3;
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: f */
    public final void mo31656f() {
        synchronized (this.f87736d) {
            try {
                if (this.f87744x.f8b.m49k1()) {
                    m31642C(this.f87744x);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                try {
                    if (!this.f87737e.f3570a.m2081b()) {
                        C1859o c1859o = this.f87729W;
                        try {
                            c1859o.m3085g(this.f87737e, this.f87730X.m31926h0());
                            c1859o.m3081b();
                        } finally {
                            c1859o.m3080a();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    mo31675y();
                    throw th3;
                }
            }
        }
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: g */
    public final void mo31657g(C5072r c5072r) {
        C25613q c25613q = this.f87730X;
        if (c25613q.f88039F) {
            C25628v.m31960a("Preparing a composition while composing is not supported");
        }
        c25613q.f88039F = true;
        try {
            c5072r.invoke();
        } finally {
            c25613q.f88039F = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: h */
    public final void mo31658h(C0214e c0214e) {
        Object obj;
        while (true) {
            Object obj2 = this.f87735c.get();
            if (obj2 == null || obj2.equals(C25508B.f87754a)) {
                obj = c0214e;
            } else if (obj2 instanceof Set) {
                obj = new Set[]{obj2, c0214e};
            } else {
                if (!(obj2 instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f87735c).toString());
                }
                Set[] setArr = (Set[]) obj2;
                int length = setArr.length;
                Object[] objArrCopyOf = Arrays.copyOf(setArr, length + 1);
                objArrCopyOf[length] = c0214e;
                obj = objArrCopyOf;
            }
            AtomicReference<Object> atomicReference = this.f87735c;
            do {
                if (atomicReference.compareAndSet(obj2, obj)) {
                    if (obj2 == null) {
                        synchronized (this.f87736d) {
                            m31647H();
                            Unit unit = Unit.f64582a;
                        }
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == obj2);
        }
    }

    @Override // p984z0.InterfaceC25552T0
    /* JADX INFO: renamed from: i */
    public final EnumC25572c0 mo31659i(C25550S0 c25550s0, Object obj) {
        C25505A c25505a;
        int i10 = c25550s0.f87825b;
        if ((i10 & 2) != 0) {
            c25550s0.f87825b = i10 | 4;
        }
        C25565a c25565a = c25550s0.f87826c;
        if (c25565a == null || !c25565a.m31761a()) {
            return EnumC25572c0.IGNORED;
        }
        if (this.f87738f.m31791q(c25565a)) {
            if (c25550s0.f87827d == null) {
                return EnumC25572c0.IGNORED;
            }
            EnumC25572c0 enumC25572c0M31650K = m31650K(c25550s0, c25565a, obj);
            if (enumC25572c0M31650K != EnumC25572c0.IGNORED) {
                this.f87728V.m21714a();
            }
            return enumC25572c0M31650K;
        }
        synchronized (this.f87736d) {
            c25505a = this.f87726T;
        }
        if (c25505a != null) {
            C25613q c25613q = c25505a.f87730X;
            if (c25613q.f88039F && c25613q.m31903D0(c25550s0, obj)) {
                return EnumC25572c0.IMMINENT;
            }
        }
        return EnumC25572c0.IGNORED;
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: j */
    public final void mo31660j(C25608o0 c25608o0) {
        C1859o c1859o = this.f87729W;
        try {
            c1859o.m3085g(this.f87737e, this.f87730X.m31926h0());
            C25609o1 c25609o1M31790g = c25608o0.f87997a.m31790g();
            try {
                c25609o1M31790g.m31883n(c25609o1M31790g.f88017t, new C10645i(c1859o, 3));
                c25609o1M31790g.m31856J();
                Unit unit = Unit.f64582a;
                c25609o1M31790g.m31875e(true);
                c1859o.m3082c();
                c1859o.m3080a();
            } catch (Throwable th2) {
                c25609o1M31790g.m31875e(false);
                throw th2;
            }
        } catch (Throwable th3) {
            c1859o.m3080a();
            throw th3;
        }
    }

    @Override // p984z0.InterfaceC25515D0
    /* JADX INFO: renamed from: k */
    public final C25524G0 mo31661k(InterfaceC21237p interfaceC21237p) {
        m31644E();
        m31649J();
        return m31645F(true, interfaceC21237p);
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: l */
    public final boolean mo31662l() {
        synchronized (this.f87736d) {
            C25524G0 c25524g0 = this.f87725Q;
            boolean zM49k1 = false;
            if (c25524g0 != null && (c25524g0.f87786h.get() != EnumC25527H0.Recomposing || c25524g0.f87787i != C1236a.m2153e())) {
                AtomicReference<EnumC25527H0> atomicReference = c25524g0.f87786h;
                EnumC25527H0 enumC25527H0 = EnumC25527H0.ApplyPending;
                EnumC25527H0 enumC25527H1 = EnumC25527H0.RecomposePending;
                while (!atomicReference.compareAndSet(enumC25527H0, enumC25527H1) && atomicReference.get() == enumC25527H0) {
                }
                c25524g0.f87790l.f87901a.m1991e(9);
                return false;
            }
            m31646G();
            try {
                C1184K<Object, Object> c1184k = this.f87722H;
                this.f87722H = C1195W.m2076b();
                try {
                    C25613q c25613q = this.f87730X;
                    InterfaceC25591i1 interfaceC25591i1 = this.f87724M;
                    C0013h c0013h = c25613q.f88059e.f8b;
                    if (!c0013h.m48j1()) {
                        C25628v.m31960a("Expected applyChanges() to have been called");
                    }
                    if (c1184k.f3561e > 0 || !c25613q.f88073s.isEmpty()) {
                        c25613q.f88049P = interfaceC25591i1;
                        try {
                            c25613q.m31915W(c1184k, null);
                            c25613q.f88049P = null;
                            zM49k1 = c0013h.m49k1();
                        } catch (Throwable th2) {
                            c25613q.f88049P = null;
                            throw th2;
                        }
                    }
                    if (!zM49k1) {
                        m31647H();
                    }
                    return zM49k1;
                } catch (Throwable th3) {
                    this.f87722H = c1184k;
                    throw th3;
                }
            } catch (Throwable th4) {
                try {
                    if (!this.f87737e.f3570a.m2081b()) {
                        C1859o c1859o = this.f87729W;
                        try {
                            c1859o.m3085g(this.f87737e, this.f87730X.m31926h0());
                            c1859o.m3081b();
                        } finally {
                            c1859o.m3080a();
                        }
                    }
                    throw th4;
                } catch (Throwable th5) {
                    mo31675y();
                    throw th5;
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m31663m(Object obj, boolean z10) {
        Object objM2072d = this.f87739g.m2072d(obj);
        if (objM2072d == null) {
            return;
        }
        boolean z11 = objM2072d instanceof C1185L;
        C1185L<C25550S0> c1185l = this.f87740h;
        C1185L<C25550S0> c1185l2 = this.f87741j;
        C1184K<Object, Object> c1184k = this.f87745y;
        if (!z11) {
            C25550S0 c25550s0 = (C25550S0) objM2072d;
            if (C0215f.m422b(c1184k, obj, c25550s0) || c25550s0.m31707c(obj) == EnumC25572c0.IGNORED) {
                return;
            }
            if (c25550s0.f87830g == null || z10) {
                c1185l.m2047d(c25550s0);
                return;
            } else {
                c1185l2.m2047d(c25550s0);
                return;
            }
        }
        C1185L c1185l3 = (C1185L) objM2072d;
        Object[] objArr = c1185l3.f3565b;
        long[] jArr = c1185l3.f3564a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        C25550S0 c25550s1 = (C25550S0) objArr[(i10 << 3) + i12];
                        if (!C0215f.m422b(c1184k, obj, c25550s1) && c25550s1.m31707c(obj) != EnumC25572c0.IGNORED) {
                            if (c25550s1.f87830g == null || z10) {
                                c1185l.m2047d(c25550s1);
                            } else {
                                c1185l2.m2047d(c25550s1);
                            }
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b A[LOOP:0: B:7:0x001c->B:21:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b A[SYNTHETIC] */
    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: n */
    public final boolean mo31664n(Set<? extends Object> set) {
        boolean z10 = set instanceof C0214e;
        C1184K<Object, Object> c1184k = this.f87742k;
        C1184K<Object, Object> c1184k2 = this.f87739g;
        if (z10) {
            AbstractC1196X<T> abstractC1196X = ((C0214e) set).f741a;
            Object[] objArr = abstractC1196X.f3565b;
            long[] jArr = abstractC1196X.f3564a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                loop0: while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                Object obj = objArr[(i10 << 3) + i12];
                                if (c1184k2.m2070b(obj) || c1184k.m2070b(obj)) {
                                    break loop0;
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 == 8) {
                            if (i10 != length) {
                                i10++;
                            }
                        }
                    } else if (i10 != length) {
                        i10++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (c1184k2.m2070b(obj2) || c1184k.m2070b(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: o */
    public final void mo31665o(ArrayList arrayList) {
        C25613q c25613q = this.f87730X;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!C19981l.m26521c(((C25611p0) ((Pair) arrayList.get(i10)).getFirst()).f88026c, this)) {
                C25628v.m31960a("Check failed");
                break;
            }
        }
        try {
            c25613q.getClass();
            try {
                c25613q.m31927i0(arrayList);
                c25613q.m31911S();
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                c25613q.m31909Q();
                throw th2;
            }
        } catch (Throwable th3) {
            C1186M c1186m = this.f87737e;
            try {
                if (!c1186m.f3570a.m2081b()) {
                    C1859o c1859o = this.f87729W;
                    try {
                        c1859o.m3085g(c1186m, c25613q.m31926h0());
                        c1859o.m3081b();
                    } finally {
                        c1859o.m3080a();
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                mo31675y();
                throw th4;
            }
        }
    }

    @Override // p984z0.InterfaceC25515D0
    /* JADX INFO: renamed from: p */
    public final C25524G0 mo31666p(InterfaceC21237p interfaceC21237p) {
        return m31645F(m31644E(), interfaceC21237p);
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: q */
    public final InterfaceC25591i1 mo31667q(InterfaceC25591i1 interfaceC25591i1) {
        InterfaceC25591i1 interfaceC25591i2 = this.f87724M;
        this.f87724M = interfaceC25591i1;
        return interfaceC25591i2;
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: r */
    public final void mo31668r() {
        synchronized (this.f87736d) {
            try {
                m31642C(this.f87743l);
                m31647H();
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                try {
                    if (!this.f87737e.f3570a.m2081b()) {
                        C1859o c1859o = this.f87729W;
                        try {
                            c1859o.m3085g(this.f87737e, this.f87730X.m31926h0());
                            c1859o.m3081b();
                        } finally {
                            c1859o.m3080a();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    mo31675y();
                    throw th3;
                }
            }
        }
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: s */
    public final void mo31669s(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        try {
            synchronized (this.f87736d) {
                m31646G();
                C1184K<Object, Object> c1184k = this.f87722H;
                this.f87722H = C1195W.m2076b();
                try {
                    C25613q c25613q = this.f87730X;
                    InterfaceC25591i1 interfaceC25591i1 = this.f87724M;
                    if (!c25613q.f88059e.f8b.m48j1()) {
                        C25628v.m31960a("Expected applyChanges() to have been called");
                    }
                    c25613q.f88049P = interfaceC25591i1;
                    try {
                        c25613q.m31915W(c1184k, interfaceC21237p);
                        c25613q.f88049P = null;
                        Unit unit = Unit.f64582a;
                    } catch (Throwable th2) {
                        c25613q.f88049P = null;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    this.f87722H = c1184k;
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                if (!this.f87737e.f3570a.m2081b()) {
                    C1859o c1859o = this.f87729W;
                    try {
                        c1859o.m3085g(this.f87737e, this.f87730X.m31926h0());
                        c1859o.m3081b();
                    } finally {
                        c1859o.m3080a();
                    }
                }
                throw th4;
            } catch (Throwable th5) {
                mo31675y();
                throw th5;
            }
        }
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: t */
    public final boolean mo31670t() {
        return this.f87730X.f88039F;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x022e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0230 A[LOOP:6: B:94:0x01dc->B:111:0x0230, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:196:0x00cb A[EDGE_INSN: B:196:0x00cb->B:38:0x00cb BREAK  A[LOOP:2: B:23:0x0076->B:35:0x00b4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x023d A[EDGE_INSN: B:204:0x023d->B:113:0x023d BREAK  A[LOOP:6: B:94:0x01dc->B:111:0x0230], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x017d A[EDGE_INSN: B:219:0x017d->B:75:0x017d BREAK  A[LOOP:13: B:62:0x0141->B:73:0x0175], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4 A[LOOP:2: B:23:0x0076->B:35:0x00b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x0173 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0175 A[LOOP:13: B:62:0x0141->B:73:0x0175, LOOP_END] */
    /* JADX INFO: renamed from: u */
    public final void m31671u(Set<? extends Object> set, boolean z10) {
        boolean z11;
        long j10;
        long j11;
        long j12;
        char c10;
        long[] jArr;
        String str;
        String str2;
        long j13;
        boolean zM2080a;
        String str3;
        long j14;
        long[] jArr2;
        int i10;
        long[] jArr3;
        int i11;
        int i12;
        long j15;
        boolean zM2081b;
        int i13;
        long j16;
        char c11;
        long j17;
        int i14;
        int i15;
        boolean z12 = set instanceof C0214e;
        C1184K<Object, Object> c1184k = this.f87742k;
        Object obj = null;
        int i16 = 8;
        if (z12) {
            AbstractC1196X<T> abstractC1196X = ((C0214e) set).f741a;
            Object[] objArr = abstractC1196X.f3565b;
            long[] jArr4 = abstractC1196X.f3564a;
            z11 = true;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i17 = 0;
                j10 = 128;
                j11 = 255;
                while (true) {
                    long j18 = jArr4[i17];
                    char c12 = 7;
                    j12 = -9187201950435737472L;
                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i18 = 8 - ((~(i17 - length)) >>> 31);
                        int i19 = 0;
                        while (i19 < i18) {
                            if ((j18 & 255) < 128) {
                                Object obj2 = objArr[(i17 << 3) + i19];
                                c11 = c12;
                                if (obj2 instanceof C25550S0) {
                                    ((C25550S0) obj2).m31707c(obj);
                                    j17 = j18;
                                    i14 = i19;
                                } else {
                                    m31663m(obj2, z10);
                                    Object objM2072d = c1184k.m2072d(obj2);
                                    if (objM2072d == null) {
                                        j17 = j18;
                                        i14 = i19;
                                    } else if (objM2072d instanceof C1185L) {
                                        C1185L c1185l = (C1185L) objM2072d;
                                        Object[] objArr2 = c1185l.f3565b;
                                        long[] jArr5 = c1185l.f3564a;
                                        int length2 = jArr5.length - 2;
                                        if (length2 >= 0) {
                                            j17 = j18;
                                            int i20 = 0;
                                            while (true) {
                                                long j19 = jArr5[i20];
                                                i14 = i19;
                                                Object[] objArr3 = objArr2;
                                                if ((((~j19) << c11) & j19 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i20 != length2) {
                                                        break;
                                                        break;
                                                    }
                                                    i20++;
                                                    i19 = i14;
                                                    objArr2 = objArr3;
                                                    i16 = 8;
                                                } else {
                                                    int i21 = 8 - ((~(i20 - length2)) >>> 31);
                                                    int i22 = 0;
                                                    while (i22 < i21) {
                                                        if ((j19 & 255) < 128) {
                                                            m31663m((InterfaceC25540N) objArr3[(i20 << 3) + i22], z10);
                                                        }
                                                        j19 >>= i16;
                                                        i22++;
                                                        i16 = i16;
                                                    }
                                                    if (i21 != i16) {
                                                        break;
                                                    }
                                                    if (i20 != length2) {
                                                        break;
                                                    }
                                                    i20++;
                                                    i19 = i14;
                                                    objArr2 = objArr3;
                                                    i16 = 8;
                                                }
                                            }
                                        } else {
                                            j17 = j18;
                                            i14 = i19;
                                        }
                                    } else {
                                        j17 = j18;
                                        i14 = i19;
                                        m31663m((InterfaceC25540N) objM2072d, z10);
                                    }
                                    Unit unit = Unit.f64582a;
                                }
                                i15 = 8;
                            } else {
                                c11 = c12;
                                j17 = j18;
                                i14 = i19;
                                i15 = i16;
                            }
                            j18 = j17 >> i15;
                            i19 = i14 + 1;
                            i16 = i15;
                            c12 = c11;
                            obj = null;
                        }
                        c10 = c12;
                        if (i18 != i16) {
                            break;
                        }
                    } else {
                        c10 = 7;
                    }
                    if (i17 == length) {
                        break;
                    }
                    i17++;
                    obj = null;
                    i16 = 8;
                }
            } else {
                j10 = 128;
                j11 = 255;
                j12 = -9187201950435737472L;
                c10 = 7;
            }
        } else {
            z11 = true;
            j10 = 128;
            j11 = 255;
            j12 = -9187201950435737472L;
            c10 = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof C25550S0) {
                    ((C25550S0) obj3).m31707c(null);
                } else {
                    m31663m(obj3, z10);
                    Object objM2072d2 = c1184k.m2072d(obj3);
                    if (objM2072d2 != null) {
                        if (objM2072d2 instanceof C1185L) {
                            C1185L c1185l2 = (C1185L) objM2072d2;
                            Object[] objArr4 = c1185l2.f3565b;
                            long[] jArr6 = c1185l2.f3564a;
                            int length3 = jArr6.length - 2;
                            if (length3 >= 0) {
                                int i23 = 0;
                                while (true) {
                                    long j20 = jArr6[i23];
                                    if ((((~j20) << 7) & j20 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i23 != length3) {
                                            break;
                                            break;
                                        }
                                        i23++;
                                    } else {
                                        int i24 = 8 - ((~(i23 - length3)) >>> 31);
                                        for (int i25 = 0; i25 < i24; i25++) {
                                            if ((j20 & 255) < 128) {
                                                m31663m((InterfaceC25540N) objArr4[(i23 << 3) + i25], z10);
                                            }
                                            j20 >>= 8;
                                        }
                                        if (i24 != 8) {
                                            break;
                                        } else if (i23 != length3) {
                                            break;
                                        } else {
                                            i23++;
                                        }
                                    }
                                }
                            }
                        } else {
                            m31663m((InterfaceC25540N) objM2072d2, z10);
                        }
                    }
                    Unit unit2 = Unit.f64582a;
                }
            }
        }
        String str4 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>";
        C1184K<Object, Object> c1184k2 = this.f87739g;
        C1185L<C25550S0> c1185l3 = this.f87740h;
        if (z10) {
            C1185L<C25550S0> c1185l4 = this.f87741j;
            if (c1185l4.m2082c()) {
                long[] jArr7 = c1184k2.f3557a;
                int length4 = jArr7.length - 2;
                if (length4 >= 0) {
                    int i26 = 0;
                    while (true) {
                        long j21 = jArr7[i26];
                        if ((((~j21) << c10) & j21 & j12) != j12) {
                            int i27 = 8 - ((~(i26 - length4)) >>> 31);
                            int i28 = 0;
                            while (i28 < i27) {
                                if ((j21 & j11) < j10) {
                                    int i29 = (i26 << 3) + i28;
                                    Object obj4 = c1184k2.f3558b[i29];
                                    Object obj5 = c1184k2.f3559c[i29];
                                    if (obj5 instanceof C1185L) {
                                        C19981l.m26523e(obj5, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                        C1185L c1185l5 = (C1185L) obj5;
                                        Object[] objArr5 = c1185l5.f3565b;
                                        long[] jArr8 = c1185l5.f3564a;
                                        jArr3 = jArr7;
                                        int length5 = jArr8.length - 2;
                                        if (length5 >= 0) {
                                            j15 = j21;
                                            int i30 = 0;
                                            while (true) {
                                                long j22 = jArr8[i30];
                                                i11 = length4;
                                                i12 = i26;
                                                if ((((~j22) << c10) & j22 & j12) != j12) {
                                                    int i31 = 8 - ((~(i30 - length5)) >>> 31);
                                                    for (int i32 = 0; i32 < i31; i32 = i13 + 1) {
                                                        if ((j22 & j11) < j10) {
                                                            i13 = i32;
                                                            int i33 = (i30 << 3) + i13;
                                                            j16 = j22;
                                                            C25550S0 c25550s0 = (C25550S0) objArr5[i33];
                                                            if (c1185l4.m2080a(c25550s0) || c1185l3.m2080a(c25550s0)) {
                                                                c1185l5.m2056m(i33);
                                                            }
                                                        } else {
                                                            i13 = i32;
                                                            j16 = j22;
                                                        }
                                                        j22 = j16 >> 8;
                                                    }
                                                    if (i31 != 8) {
                                                        break;
                                                    }
                                                    if (i30 != length5) {
                                                        break;
                                                    }
                                                    i30++;
                                                    length4 = i11;
                                                    i26 = i12;
                                                } else if (i30 != length5) {
                                                    break;
                                                    break;
                                                } else {
                                                    i30++;
                                                    length4 = i11;
                                                    i26 = i12;
                                                }
                                            }
                                        } else {
                                            i11 = length4;
                                            i12 = i26;
                                            j15 = j21;
                                        }
                                        zM2081b = c1185l5.m2081b();
                                    } else {
                                        jArr3 = jArr7;
                                        i11 = length4;
                                        i12 = i26;
                                        j15 = j21;
                                        C19981l.m26523e(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        C25550S0 c25550s1 = (C25550S0) obj5;
                                        zM2081b = (c1185l4.m2080a(c25550s1) || c1185l3.m2080a(c25550s1)) ? z11 : false;
                                    }
                                    if (zM2081b) {
                                        c1184k2.m2045l(i29);
                                    }
                                } else {
                                    jArr3 = jArr7;
                                    i11 = length4;
                                    i12 = i26;
                                    j15 = j21;
                                }
                                j21 = j15 >> 8;
                                i28++;
                                jArr7 = jArr3;
                                length4 = i11;
                                i26 = i12;
                            }
                            jArr2 = jArr7;
                            int i34 = length4;
                            int i35 = i26;
                            if (i27 != 8) {
                                break;
                            }
                            length4 = i34;
                            i10 = i35;
                        } else {
                            jArr2 = jArr7;
                            i10 = i26;
                        }
                        if (i10 == length4) {
                            break;
                        }
                        i26 = i10 + 1;
                        jArr7 = jArr2;
                    }
                }
                c1185l4.m2048e();
                m31643D();
                return;
            }
        }
        if (c1185l3.m2082c()) {
            long[] jArr9 = c1184k2.f3557a;
            int length6 = jArr9.length - 2;
            if (length6 >= 0) {
                int i36 = 0;
                while (true) {
                    long j23 = jArr9[i36];
                    if ((((~j23) << c10) & j23 & j12) != j12) {
                        int i37 = 8 - ((~(i36 - length6)) >>> 31);
                        int i38 = 0;
                        while (i38 < i37) {
                            if ((j23 & j11) < j10 ? z11 : false) {
                                int i39 = (i36 << 3) + i38;
                                Object obj6 = c1184k2.f3558b[i39];
                                Object obj7 = c1184k2.f3559c[i39];
                                if (obj7 instanceof C1185L) {
                                    C19981l.m26523e(obj7, str4);
                                    C1185L c1185l6 = (C1185L) obj7;
                                    Object[] objArr6 = c1185l6.f3565b;
                                    long[] jArr10 = c1185l6.f3564a;
                                    int length7 = jArr10.length - 2;
                                    if (length7 >= 0) {
                                        j13 = j23;
                                        int i40 = 0;
                                        while (true) {
                                            long j24 = jArr10[i40];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr11 = jArr10;
                                            if ((((~j24) << c10) & j24 & j12) != j12) {
                                                int i41 = 8 - ((~(i40 - length7)) >>> 31);
                                                int i42 = 0;
                                                while (i42 < i41) {
                                                    if ((j24 & j11) < j10 ? z11 : false) {
                                                        str3 = str4;
                                                        int i43 = (i40 << 3) + i42;
                                                        j14 = j24;
                                                        if (c1185l3.m2080a((C25550S0) objArr7[i43])) {
                                                            c1185l6.m2056m(i43);
                                                        }
                                                    } else {
                                                        str3 = str4;
                                                        j14 = j24;
                                                    }
                                                    i42++;
                                                    str4 = str3;
                                                    j24 = j14 >> 8;
                                                }
                                                str2 = str4;
                                                if (i41 != 8) {
                                                    break;
                                                }
                                            } else {
                                                str2 = str4;
                                            }
                                            if (i40 == length7) {
                                                break;
                                            }
                                            i40++;
                                            objArr6 = objArr7;
                                            jArr10 = jArr11;
                                            str4 = str2;
                                        }
                                    } else {
                                        str2 = str4;
                                        j13 = j23;
                                    }
                                    zM2080a = c1185l6.m2081b();
                                } else {
                                    str2 = str4;
                                    j13 = j23;
                                    C19981l.m26523e(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                    zM2080a = c1185l3.m2080a((C25550S0) obj7);
                                }
                                if (zM2080a) {
                                    c1184k2.m2045l(i39);
                                }
                            } else {
                                jArr9 = jArr9;
                                str2 = str4;
                                j13 = j23;
                            }
                            i38++;
                            j23 = j13 >> 8;
                            jArr9 = jArr9;
                            str4 = str2;
                        }
                        jArr = jArr9;
                        str = str4;
                        if (i37 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr9;
                        str = str4;
                    }
                    if (i36 == length6) {
                        break;
                    }
                    i36++;
                    jArr9 = jArr;
                    str4 = str;
                }
            }
            m31643D();
            c1185l3.m2048e();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x004f, LOOP:0: B:11:0x001f->B:23:0x0059, LOOP_END, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:20:0x0051, B:23:0x0059, B:24:0x005c, B:25:0x0061), top: B:30:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0061 A[EDGE_INSN: B:33:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:11:0x001f->B:23:0x0059], SYNTHETIC] */
    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: v */
    public final void mo31672v(Object obj) {
        synchronized (this.f87736d) {
            try {
                m31651L(obj);
                Object objM2072d = this.f87742k.m2072d(obj);
                if (objM2072d != null) {
                    if (objM2072d instanceof C1185L) {
                        C1185L c1185l = (C1185L) objM2072d;
                        Object[] objArr = c1185l.f3565b;
                        long[] jArr = c1185l.f3564a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i10 = 0;
                            while (true) {
                                long j10 = jArr[i10];
                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i10 != length) {
                                        break;
                                        break;
                                    }
                                    i10++;
                                } else {
                                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                                    for (int i12 = 0; i12 < i11; i12++) {
                                        if ((255 & j10) < 128) {
                                            m31651L((InterfaceC25540N) objArr[(i10 << 3) + i12]);
                                        }
                                        j10 >>= 8;
                                    }
                                    if (i11 != 8) {
                                        break;
                                    } else if (i10 != length) {
                                        break;
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    } else {
                        m31651L((InterfaceC25540N) objM2072d);
                    }
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p984z0.InterfaceC25582f1
    /* JADX INFO: renamed from: w */
    public final void mo31673w() {
        synchronized (this.f87736d) {
            try {
                if (this.f87725Q != null) {
                    C25535K0.m31695b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z10 = this.f87738f.f87978b > 0;
                if (z10 || !this.f87737e.f3570a.m2081b()) {
                    Trace.beginSection("Compose:deactivate");
                    try {
                        C1859o c1859o = this.f87729W;
                        try {
                            c1859o.m3085g(this.f87737e, this.f87730X.m31926h0());
                            if (z10) {
                                this.f87734b.getClass();
                                C25609o1 c25609o1M31790g = this.f87738f.m31790g();
                                try {
                                    c25609o1M31790g.m31883n(c25609o1M31790g.f88017t, new C25622t(this.f87729W, c25609o1M31790g));
                                    Unit unit = Unit.f64582a;
                                    c25609o1M31790g.m31875e(true);
                                    this.f87734b.mo27647g();
                                    c1859o.m3082c();
                                } catch (Throwable th2) {
                                    c25609o1M31790g.m31875e(false);
                                    throw th2;
                                }
                            }
                            c1859o.m3081b();
                            c1859o.m3080a();
                            Unit unit2 = Unit.f64582a;
                            Trace.endSection();
                        } catch (Throwable th3) {
                            c1859o.m3080a();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        Trace.endSection();
                        throw th4;
                    }
                }
                this.f87739g.m2040g();
                this.f87742k.m2040g();
                this.f87722H.m2040g();
                this.f87743l.f8b.m46h1();
                this.f87744x.f8b.m46h1();
                C25613q c25613q = this.f87730X;
                c25613q.f88038E.clear();
                c25613q.f88073s.clear();
                c25613q.f88059e.f8b.m46h1();
                c25613q.f88076v = null;
                this.f87731Y = 1;
                Unit unit3 = Unit.f64582a;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    @Override // p984z0.InterfaceC25631w
    /* JADX INFO: renamed from: x */
    public final boolean mo31674x() {
        boolean z10;
        synchronized (this.f87736d) {
            z10 = this.f87722H.f3561e > 0;
        }
        return z10;
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: y */
    public final void mo31675y() {
        this.f87735c.set(null);
        this.f87743l.f8b.m46h1();
        this.f87744x.f8b.m46h1();
        C1186M c1186m = this.f87737e;
        if (c1186m.f3570a.m2081b()) {
            return;
        }
        C1859o c1859o = this.f87729W;
        try {
            c1859o.m3085g(c1186m, this.f87730X.m31926h0());
            c1859o.m3081b();
        } finally {
            c1859o.m3080a();
        }
    }

    @Override // p984z0.InterfaceC25536L
    /* JADX INFO: renamed from: z */
    public final void mo31676z() {
        synchronized (this.f87736d) {
            try {
                this.f87730X.f88076v = null;
                if (!this.f87737e.f3570a.m2081b()) {
                    C1859o c1859o = this.f87729W;
                    try {
                        c1859o.m3085g(this.f87737e, this.f87730X.m31926h0());
                        c1859o.m3081b();
                        c1859o.m3080a();
                    } catch (Throwable th2) {
                        c1859o.m3080a();
                        throw th2;
                    }
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th3) {
                try {
                    if (!this.f87737e.f3570a.m2081b()) {
                        C1859o c1859o2 = this.f87729W;
                        try {
                            c1859o2.m3085g(this.f87737e, this.f87730X.m31926h0());
                            c1859o2.m3081b();
                        } finally {
                            c1859o2.m3080a();
                        }
                    }
                    throw th3;
                } catch (Throwable th4) {
                    mo31675y();
                    throw th4;
                }
            }
        }
    }
}
