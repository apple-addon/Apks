package p233l0;

import C4.f;
import Nj.C1709l;
import Nj.C1727u0;
import V.C2528t;
import kotlin.jvm.internal.l;
import p020ai.h;
import p020ai.n;
import p020ai.r;
import p024b0.C2991b1;
import p213k0.e;
import p270n0.c;
import p506z0.C0;
import p506z0.M;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f63325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2991b1 f63326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC5296o f63327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M f63328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0 f63329e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: l0.m1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C0752a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f63330a;

            static {
                int[] iArr = new int[p1.values().length];
                try {
                    iArr[p1.Start.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p1.End.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f63330a = iArr;
            }
        }

        public static long a(long j10, D0 d10, G0 g10) {
            long jD;
            int i10 = W.f86328c;
            long jA = d10.a((int) (j10 >> 32), true);
            long jA2 = W.d(j10) ? jA : d10.a((int) (j10 & 4294967295L), true);
            p1 p1Var = null;
            p1 p1Var2 = g10 != null ? g10.f63046a : null;
            if (W.d(j10)) {
                p1Var = p1Var2;
            } else if (g10 != null) {
                p1Var = g10.f63047b;
            }
            if (p1Var2 != null && !W.d(jA)) {
                int i11 = C0752a.f63330a[p1Var2.ordinal()];
                if (i11 == 1) {
                    int i12 = (int) (jA >> 32);
                    jA = C1727u0.d(i12, i12);
                } else {
                    if (i11 != 2) {
                        throw new n();
                    }
                    int i13 = (int) (jA & 4294967295L);
                    jA = C1727u0.d(i13, i13);
                }
            }
            if (p1Var != null && !W.d(jA2)) {
                int i14 = C0752a.f63330a[p1Var.ordinal()];
                if (i14 == 1) {
                    int i15 = (int) (jA2 >> 32);
                    jD = C1727u0.d(i15, i15);
                } else {
                    if (i14 != 2) {
                        throw new n();
                    }
                    int i16 = (int) (jA2 & 4294967295L);
                    jD = C1727u0.d(i16, i16);
                }
                jA2 = jD;
            }
            int iMin = Math.min(W.g(jA), W.g(jA2));
            int iMax = Math.max(W.f(jA), W.f(jA2));
            return W.h(j10) ? C1727u0.d(iMax, iMin) : C1727u0.d(iMin, iMax);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p213k0.b f63331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final D0 f63332b;

        public b(p213k0.b bVar, D0 d10) {
            this.f63331a = bVar;
            this.f63332b = d10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return l.c(this.f63331a, bVar.f63331a) && l.c(this.f63332b, bVar.f63332b);
        }

        public final int hashCode() {
            return this.f63332b.hashCode() + (this.f63331a.hashCode() * 31);
        }

        public final String toString() {
            return "TransformedText(text=" + ((Object) this.f63331a) + ", offsetMapping=" + this.f63332b + ')';
        }
    }

    public m1(e eVar, C2991b1 c2991b1, InterfaceC5296o interfaceC5296o) {
        this.f63325a = eVar;
        this.f63326b = c2991b1;
        this.f63327c = interfaceC5296o;
        this.f63328d = interfaceC5296o != null ? f.f(new C2528t(this, 2, interfaceC5296o)) : null;
        p1 p1Var = p1.Start;
        this.f63329e = f.h(new G0(p1Var, p1Var));
    }

    public static void h(m1 m1Var, CharSequence charSequence, c cVar, boolean z10, int i10) {
        boolean z11 = (i10 & 2) == 0;
        if ((i10 & 4) != 0) {
            cVar = c.MergeIfPossible;
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        C2991b1 c2991b1 = m1Var.f63326b;
        e eVar = m1Var.f63325a;
        eVar.f61749b.a().b();
        p213k0.a aVar = eVar.f61749b;
        if (z11) {
            aVar.e(null);
        }
        long j10 = aVar.f61732d;
        aVar.c(W.g(j10), W.f(j10), charSequence);
        int length = charSequence.length() + W.g(j10);
        Re.M.g(aVar, length, length);
        m1Var.l(aVar);
        e.a(eVar, c2991b1, z10, cVar);
    }

    public static void i(m1 m1Var, String str, long j10, boolean z10, int i10) {
        c cVar = c.MergeIfPossible;
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        C2991b1 c2991b1 = m1Var.f63326b;
        e eVar = m1Var.f63325a;
        eVar.f61749b.a().b();
        p213k0.a aVar = eVar.f61749b;
        long jE = m1Var.e(j10);
        aVar.c(W.g(jE), W.f(jE), str);
        int length = str.length() + W.g(jE);
        Re.M.g(aVar, length, length);
        m1Var.l(aVar);
        e.a(eVar, c2991b1, z10, cVar);
    }

    public final void a() {
        C2991b1 c2991b1 = this.f63326b;
        c cVar = c.MergeIfPossible;
        e eVar = this.f63325a;
        eVar.f61749b.a().b();
        p213k0.a aVar = eVar.f61749b;
        int iF = W.f(aVar.f61732d);
        Re.M.g(aVar, iF, iF);
        e.a(eVar, c2991b1, true, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final p129fi.a b(C5282h c5282h, p150gi.c cVar) {
        n1 n1Var;
        if (cVar instanceof n1) {
            n1Var = (n1) cVar;
            int i10 = n1Var.f63345d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1Var.f63345d = i10 - Integer.MIN_VALUE;
            } else {
                n1Var = new n1(this, cVar);
            }
        } else {
            n1Var = new n1(this, cVar);
        }
        Object obj = n1Var.f63343b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = n1Var.f63345d;
        if (i11 == 0) {
            r.b(obj);
            n1Var.f63342a = c5282h;
            n1Var.f63345d = 1;
            C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(n1Var));
            c1709l.s();
            this.f63325a.f61753f.e(c5282h);
            c1709l.u(new o1(this, c5282h));
            if (c1709l.r() == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }

    public final void c() {
        C2991b1 c2991b1 = this.f63326b;
        c cVar = c.NeverMerge;
        e eVar = this.f63325a;
        eVar.f61749b.a().b();
        p213k0.a aVar = eVar.f61749b;
        aVar.c(W.g(aVar.f61732d), W.f(aVar.f61732d), "");
        int iG = W.g(aVar.f61732d);
        Re.M.g(aVar, iG, iG);
        l(aVar);
        e.a(eVar, c2991b1, true, cVar);
    }

    public final p213k0.b d() {
        b bVar;
        M m10 = this.f63328d;
        return (m10 == null || (bVar = (b) m10.getValue()) == null) ? this.f63325a.b() : bVar.f63331a;
    }

    public final long e(long j10) {
        b bVar;
        M m10 = this.f63328d;
        D0 d10 = (m10 == null || (bVar = (b) m10.getValue()) == null) ? null : bVar.f63332b;
        if (d10 == null) {
            return j10;
        }
        int i10 = W.f86328c;
        long jA = d10.a((int) (j10 >> 32), false);
        long jA2 = W.d(j10) ? jA : d10.a((int) (4294967295L & j10), false);
        int iMin = Math.min(W.g(jA), W.g(jA2));
        int iMax = Math.max(W.f(jA), W.f(jA2));
        return W.h(j10) ? C1727u0.d(iMax, iMin) : C1727u0.d(iMin, iMax);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        if (!l.c(this.f63325a, m1Var.f63325a) || !l.c(this.f63327c, m1Var.f63327c)) {
            return false;
        }
        m1Var.getClass();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long f(long j10) {
        b bVar;
        M m10 = this.f63328d;
        D0 d10 = (m10 == null || (bVar = (b) m10.getValue()) == null) ? null : bVar.f63332b;
        return d10 != null ? a.a(j10, d10, (G0) this.f63329e.getValue()) : j10;
    }

    public final void g(CharSequence charSequence) {
        C2991b1 c2991b1 = this.f63326b;
        c cVar = c.MergeIfPossible;
        e eVar = this.f63325a;
        eVar.f61749b.a().b();
        p213k0.a aVar = eVar.f61749b;
        aVar.c(0, aVar.f61730b.length(), "");
        aVar.append(charSequence.toString());
        l(aVar);
        e.a(eVar, c2991b1, true, cVar);
    }

    public final int hashCode() {
        int iHashCode = this.f63325a.hashCode() * 31;
        InterfaceC5296o interfaceC5296o = this.f63327c;
        return (iHashCode + (interfaceC5296o != null ? interfaceC5296o.hashCode() : 0)) * 31;
    }

    public final void j(long j10) {
        k(e(j10));
    }

    public final void k(long j10) {
        C2991b1 c2991b1 = this.f63326b;
        c cVar = c.MergeIfPossible;
        e eVar = this.f63325a;
        eVar.f61749b.a().b();
        p213k0.a aVar = eVar.f61749b;
        int i10 = W.f86328c;
        Re.M.g(aVar, (int) (j10 >> 32), (int) (j10 & 4294967295L));
        e.a(eVar, c2991b1, true, cVar);
    }

    public final void l(p213k0.a aVar) {
        if (aVar.a().f63333a.f757c <= 0 || !W.d(aVar.f61732d)) {
            return;
        }
        p1 p1Var = p1.Start;
        this.f63329e.setValue(new G0(p1Var, p1Var));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TransformedTextFieldState(textFieldState=");
        e eVar = this.f63325a;
        sb2.append(eVar);
        sb2.append(", outputTransformation=null, outputTransformedText=null, codepointTransformation=");
        sb2.append(this.f63327c);
        sb2.append(", codepointTransformedText=");
        sb2.append(this.f63328d);
        sb2.append(", outputText=\"");
        sb2.append((Object) eVar.b());
        sb2.append("\", visualText=\"");
        sb2.append((Object) d());
        sb2.append("\")");
        return sb2.toString();
    }
}
