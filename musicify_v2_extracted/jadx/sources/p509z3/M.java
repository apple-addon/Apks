package p509z3;

import C3.d0;
import F3.m;
import Uf.E;
import Uf.l0;
import android.net.Uri;
import android.util.Pair;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f86495a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f86496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f86497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f86498d;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends M {
        @Override // p509z3.M
        public final int b(Object obj) {
            return -1;
        }

        @Override // p509z3.M
        public final b f(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p509z3.M
        public final int h() {
            return 0;
        }

        @Override // p509z3.M
        public final Object l(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p509z3.M
        public final d m(int i10, d dVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p509z3.M
        public final int o() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f86499i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f86500j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f86501k;
        public static final String l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final String f86502m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final String f86503n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f86504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f86505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f86506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f86507d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f86508e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f86509f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public C7038a f86510g = C7038a.f86695f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f86511h;

        static {
            int i10 = d0.f1720a;
            f86499i = Integer.toString(0, 36);
            f86500j = Integer.toString(1, 36);
            f86501k = Integer.toString(2, 36);
            l = Integer.toString(3, 36);
            f86502m = Integer.toString(4, 36);
            f86503n = Integer.toString(5, 36);
        }

        public final long a(int i10, int i11) {
            C7038a.C0917a c0917aA = this.f86510g.a(i10);
            return c0917aA.f86719b != -1 ? c0917aA.f86724g[i11] : C.TIME_UNSET;
        }

        public final int b(long j10) {
            int i10;
            C7038a.C0917a c0917aA;
            int i11;
            C7038a c7038a = this.f86510g;
            long j11 = this.f86507d;
            c7038a.getClass();
            if (j10 != Long.MIN_VALUE && (j11 == C.TIME_UNSET || j10 < j11)) {
                int i12 = c7038a.f86704d;
                while (true) {
                    i10 = c7038a.f86701a;
                    if (i12 >= i10 || ((c7038a.a(i12).f86718a == Long.MIN_VALUE || c7038a.a(i12).f86718a > j10) && ((i11 = (c0917aA = c7038a.a(i12)).f86719b) == -1 || c0917aA.a(-1) < i11))) {
                        break;
                    }
                    i12++;
                }
                if (i12 < i10 && (j11 == C.TIME_UNSET || c7038a.a(i12).f86718a <= j11)) {
                    return i12;
                }
            }
            return -1;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0024  */
        public final int c(long j10) {
            int i10;
            C7038a c7038a = this.f86510g;
            long j11 = this.f86507d;
            int i11 = c7038a.f86701a;
            int i12 = i11 - 1;
            if (i12 == i11 - 1) {
                C7038a.C0917a c0917aA = c7038a.a(i12);
                if (c0917aA.l && c0917aA.f86718a == Long.MIN_VALUE && c0917aA.f86719b == -1) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
            } else {
                i10 = 0;
            }
            int i13 = i12 - i10;
            while (i13 >= 0 && j10 != Long.MIN_VALUE) {
                C7038a.C0917a c0917aA2 = c7038a.a(i13);
                long j12 = c0917aA2.f86718a;
                if (j12 != Long.MIN_VALUE) {
                    if (j10 >= j12) {
                        break;
                    }
                    i13--;
                } else {
                    if (j11 != C.TIME_UNSET && ((!c0917aA2.l || j12 != Long.MIN_VALUE || c0917aA2.f86719b != -1) && j10 >= j11)) {
                        break;
                    }
                    i13--;
                }
            }
            if (i13 >= 0) {
                C7038a.C0917a c0917aA3 = c7038a.a(i13);
                int i14 = c0917aA3.f86719b;
                if (i14 != -1) {
                    for (int i15 = 0; i15 < i14; i15++) {
                        int i16 = c0917aA3.f86723f[i15];
                        if (i16 != 0 && i16 != 1) {
                        }
                    }
                }
                return i13;
            }
            return -1;
        }

        public final long d(int i10) {
            return this.f86510g.a(i10).f86718a;
        }

        public final int e(int i10, int i11) {
            C7038a.C0917a c0917aA = this.f86510g.a(i10);
            if (c0917aA.f86719b != -1) {
                return c0917aA.f86723f[i11];
            }
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (Objects.equals(this.f86504a, bVar.f86504a) && Objects.equals(this.f86505b, bVar.f86505b) && this.f86506c == bVar.f86506c && this.f86507d == bVar.f86507d && this.f86508e == bVar.f86508e && this.f86509f == bVar.f86509f && Objects.equals(this.f86510g, bVar.f86510g) && Objects.equals(this.f86511h, bVar.f86511h)) {
                    return true;
                }
            }
            return false;
        }

        public final int f(int i10) {
            return this.f86510g.a(i10).a(-1);
        }

        public final boolean g(int i10) {
            C7038a c7038a = this.f86510g;
            int i11 = c7038a.f86701a;
            if (i10 != i11 - 1 || i10 != i11 - 1) {
                return false;
            }
            C7038a.C0917a c0917aA = c7038a.a(i10);
            return c0917aA.l && c0917aA.f86718a == Long.MIN_VALUE && c0917aA.f86719b == -1;
        }

        public final boolean h(int i10) {
            return this.f86510g.a(i10).f86728k;
        }

        public final int hashCode() {
            Object obj = this.f86504a;
            int iHashCode = (BR.isDividerVisible + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f86505b;
            int iHashCode2 = (((iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31) + this.f86506c) * 31;
            long j10 = this.f86507d;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f86508e;
            int iHashCode3 = (this.f86510g.hashCode() + ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f86509f ? 1 : 0)) * 31)) * 31;
            String str = this.f86511h;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        public final void i(Object obj, Object obj2, int i10, long j10, long j11, C7038a c7038a, boolean z10) {
            this.f86504a = obj;
            this.f86505b = obj2;
            this.f86506c = i10;
            this.f86507d = j10;
            this.f86508e = j11;
            this.f86510g = c7038a;
            this.f86509f = z10;
            this.f86511h = null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends M {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final l0 f86512e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final l0 f86513f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int[] f86514g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int[] f86515h;

        public c(l0 l0Var, l0 l0Var2, int[] iArr) {
            m.n(l0Var.f22822d == iArr.length);
            this.f86512e = l0Var;
            this.f86513f = l0Var2;
            this.f86514g = iArr;
            this.f86515h = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f86515h[iArr[i10]] = i10;
            }
        }

        @Override // p509z3.M
        public final int a(boolean z10) {
            if (p()) {
                return -1;
            }
            if (z10) {
                return this.f86514g[0];
            }
            return 0;
        }

        @Override // p509z3.M
        public final int b(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // p509z3.M
        public final int c(boolean z10) {
            if (p()) {
                return -1;
            }
            l0 l0Var = this.f86512e;
            if (!z10) {
                return l0Var.f22822d - 1;
            }
            return this.f86514g[l0Var.f22822d - 1];
        }

        @Override // p509z3.M
        public final int e(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 == c(z10)) {
                if (i11 == 2) {
                    return a(z10);
                }
                return -1;
            }
            if (!z10) {
                return i10 + 1;
            }
            return this.f86514g[this.f86515h[i10] + 1];
        }

        @Override // p509z3.M
        public final b f(int i10, b bVar, boolean z10) {
            b bVar2 = (b) this.f86513f.get(i10);
            bVar.i(bVar2.f86504a, bVar2.f86505b, bVar2.f86506c, bVar2.f86507d, bVar2.f86508e, bVar2.f86510g, bVar2.f86509f);
            return bVar;
        }

        @Override // p509z3.M
        public final int h() {
            return this.f86513f.f22822d;
        }

        @Override // p509z3.M
        public final int k(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 == a(z10)) {
                if (i11 == 2) {
                    return c(z10);
                }
                return -1;
            }
            if (!z10) {
                return i10 - 1;
            }
            return this.f86514g[this.f86515h[i10] - 1];
        }

        @Override // p509z3.M
        public final Object l(int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // p509z3.M
        public final d m(int i10, d dVar, long j10) {
            d dVar2 = (d) this.f86512e.get(i10);
            dVar.b(dVar2.f86532a, dVar2.f86534c, dVar2.f86535d, dVar2.f86537f, dVar2.f86538g, dVar2.f86539h, dVar2.f86540i, dVar2.f86541j, dVar2.f86542k, dVar2.f86543m, dVar2.f86544n, dVar2.f86545o, dVar2.f86546p, dVar2.f86547q);
            dVar.l = dVar2.l;
            return dVar;
        }

        @Override // p509z3.M
        public final int o() {
            return this.f86512e.f22822d;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public static final String f86516A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public static final String f86517B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public static final String f86518C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public static final String f86519D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public static final String f86520E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public static final String f86521F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public static final String f86522G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public static final String f86523H;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final Object f86524r = new Object();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final Object f86525s = new Object();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final C7059w f86526t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final String f86527u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final String f86528v;
        public static final String w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final String f86529x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final String f86530y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final String f86531z;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public Object f86533b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Bd.c f86535d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f86537f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f86538g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f86539h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f86540i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f86541j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public C7059w.f f86542k;
        public boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f86543m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public long f86544n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f86545o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f86546p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f86547q;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public E<C7051n> f86536e = l0.f22820e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f86532a = f86524r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C7059w f86534c = f86526t;

        static {
            C7059w.g gVar;
            C7059w.c.a aVar = new C7059w.c.a();
            C7059w.e.a aVar2 = new C7059w.e.a();
            List list = Collections.EMPTY_LIST;
            l0 l0Var = l0.f22820e;
            C7059w.f.a aVar3 = new C7059w.f.a();
            C7059w.h hVar = C7059w.h.f87090d;
            Uri uri = Uri.EMPTY;
            m.y(aVar2.f87052b == null || aVar2.f87051a != null);
            C7059w.e eVar = null;
            if (uri != null) {
                if (aVar2.f87051a != null) {
                    eVar = new C7059w.e(aVar2);
                }
                gVar = new C7059w.g(uri, null, eVar, null, list, null, l0Var, C.TIME_UNSET);
            } else {
                gVar = null;
            }
            f86526t = new C7059w("androidx.media3.common.Timeline", new C7059w.d(aVar), gVar, new C7059w.f(aVar3), y.f87122L, hVar);
            f86527u = Integer.toString(1, 36);
            f86528v = Integer.toString(2, 36);
            w = Integer.toString(3, 36);
            f86529x = Integer.toString(4, 36);
            f86530y = Integer.toString(5, 36);
            f86531z = Integer.toString(6, 36);
            f86516A = Integer.toString(7, 36);
            f86517B = Integer.toString(8, 36);
            f86518C = Integer.toString(9, 36);
            f86519D = Integer.toString(10, 36);
            f86520E = Integer.toString(11, 36);
            f86521F = Integer.toString(12, 36);
            f86522G = Integer.toString(13, 36);
            f86523H = Integer.toString(14, 36);
        }

        public final boolean a() {
            return this.f86542k != null;
        }

        public final void b(Object obj, C7059w c7059w, Bd.c cVar, long j10, long j11, long j12, boolean z10, boolean z11, C7059w.f fVar, long j13, long j14, int i10, int i11, long j15) {
            E.b bVar = E.f22670b;
            c(obj, c7059w, cVar, j10, j11, j12, z10, z11, fVar, j13, j14, i10, i11, j15, l0.f22820e);
        }

        public final void c(Object obj, C7059w c7059w, Bd.c cVar, long j10, long j11, long j12, boolean z10, boolean z11, C7059w.f fVar, long j13, long j14, int i10, int i11, long j15, E e10) {
            this.f86532a = obj;
            this.f86534c = c7059w != null ? c7059w : f86526t;
            if (c7059w != null) {
                C7059w.g gVar = c7059w.f86990b;
            }
            this.f86533b = null;
            this.f86535d = cVar;
            this.f86537f = j10;
            this.f86538g = j11;
            this.f86539h = j12;
            this.f86540i = z10;
            this.f86541j = z11;
            this.f86542k = fVar;
            this.f86543m = j13;
            this.f86544n = j14;
            this.f86545o = i10;
            this.f86546p = i11;
            this.f86547q = j15;
            this.l = false;
            this.f86536e = e10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !d.class.equals(obj.getClass())) {
                return false;
            }
            d dVar = (d) obj;
            return Objects.equals(this.f86532a, dVar.f86532a) && Objects.equals(this.f86534c, dVar.f86534c) && Objects.equals(this.f86535d, dVar.f86535d) && Objects.equals(this.f86542k, dVar.f86542k) && this.f86537f == dVar.f86537f && this.f86538g == dVar.f86538g && this.f86539h == dVar.f86539h && this.f86540i == dVar.f86540i && this.f86541j == dVar.f86541j && this.l == dVar.l && this.f86543m == dVar.f86543m && this.f86544n == dVar.f86544n && this.f86545o == dVar.f86545o && this.f86546p == dVar.f86546p && this.f86547q == dVar.f86547q && this.f86536e.equals(dVar.f86536e);
        }

        public final int hashCode() {
            int iHashCode = (this.f86534c.hashCode() + ((this.f86532a.hashCode() + BR.isDividerVisible) * 31)) * 31;
            Bd.c cVar = this.f86535d;
            int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
            C7059w.f fVar = this.f86542k;
            int iHashCode3 = (iHashCode2 + (fVar != null ? fVar.hashCode() : 0)) * 31;
            long j10 = this.f86537f;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f86538g;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f86539h;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f86540i ? 1 : 0)) * 31) + (this.f86541j ? 1 : 0)) * 31) + (this.l ? 1 : 0)) * 31;
            long j13 = this.f86543m;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f86544n;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f86545o) * 31) + this.f86546p) * 31;
            long j15 = this.f86547q;
            return this.f86536e.hashCode() + ((i14 + ((int) (j15 ^ (j15 >>> 32)))) * 31);
        }
    }

    static {
        int i10 = d0.f1720a;
        f86496b = Integer.toString(0, 36);
        f86497c = Integer.toString(1, 36);
        f86498d = Integer.toString(2, 36);
    }

    public int a(boolean z10) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z10) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i10, b bVar, d dVar, int i11, boolean z10) {
        int i12 = f(i10, bVar, false).f86506c;
        if (m(i12, dVar, 0L).f86546p != i10) {
            return i10 + 1;
        }
        int iE = e(i12, i11, z10);
        if (iE == -1) {
            return -1;
        }
        return m(iE, dVar, 0L).f86545o;
    }

    public int e(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == c(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == c(z10) ? a(z10) : i10 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof M) {
                M m10 = (M) obj;
                if (m10.o() == o() && m10.h() == h()) {
                    d dVar = new d();
                    b bVar = new b();
                    d dVar2 = new d();
                    b bVar2 = new b();
                    for (int i10 = 0; i10 < o(); i10++) {
                        if (m(i10, dVar, 0L).equals(m10.m(i10, dVar2, 0L))) {
                        }
                    }
                    for (int i11 = 0; i11 < h(); i11++) {
                        if (f(i11, bVar, true).equals(m10.f(i11, bVar2, true))) {
                        }
                    }
                    int iA = a(true);
                    if (iA == m10.a(true) && (iC = c(true)) == m10.c(true)) {
                        while (iA != iC) {
                            int iE = e(iA, 0, true);
                            if (iE == m10.e(iA, 0, true)) {
                                iA = iE;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract b f(int i10, b bVar, boolean z10);

    public b g(Object obj, b bVar) {
        return f(b(obj), bVar, true);
    }

    public abstract int h();

    public int hashCode() {
        d dVar = new d();
        b bVar = new b();
        int iO = o() + BR.isDividerVisible;
        for (int i10 = 0; i10 < o(); i10++) {
            iO = (iO * 31) + m(i10, dVar, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i11 = 0; i11 < h(); i11++) {
            iH = (iH * 31) + f(i11, bVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            iH = (iH * 31) + iA;
            iA = e(iA, 0, true);
        }
        return iH;
    }

    public final Pair<Object, Long> i(d dVar, b bVar, int i10, long j10) {
        Pair<Object, Long> pairJ = j(dVar, bVar, i10, j10, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair<Object, Long> j(d dVar, b bVar, int i10, long j10, long j11) {
        m.s(i10, o());
        m(i10, dVar, j11);
        if (j10 == C.TIME_UNSET) {
            j10 = dVar.f86543m;
            if (j10 == C.TIME_UNSET) {
                return null;
            }
        }
        int i11 = dVar.f86545o;
        f(i11, bVar, false);
        while (i11 < dVar.f86546p && bVar.f86508e != j10) {
            int i12 = i11 + 1;
            if (f(i12, bVar, false).f86508e > j10) {
                break;
            }
            i11 = i12;
        }
        f(i11, bVar, true);
        long jMin = j10 - bVar.f86508e;
        long j12 = bVar.f86507d;
        if (j12 != C.TIME_UNSET) {
            jMin = Math.min(jMin, j12 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = bVar.f86505b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == a(z10)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == a(z10) ? c(z10) : i10 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object l(int i10);

    public abstract d m(int i10, d dVar, long j10);

    public final void n(int i10, d dVar) {
        m(i10, dVar, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
