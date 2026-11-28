package p987z3;

import android.net.Uri;
import android.util.Pair;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p035Bd.C0354c;
import p047C3.C0519d0;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: z3.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25712M {

    /* JADX INFO: renamed from: a */
    public static final a f88414a = new a();

    /* JADX INFO: renamed from: b */
    public static final String f88415b;

    /* JADX INFO: renamed from: c */
    public static final String f88416c;

    /* JADX INFO: renamed from: d */
    public static final String f88417d;

    /* JADX INFO: renamed from: z3.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC25712M {
        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: b */
        public final int mo3564b(Object obj) {
            return -1;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: f */
        public final b mo3567f(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: h */
        public final int mo3617h() {
            return 0;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: l */
        public final Object mo3570l(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: m */
        public final d mo3571m(int i10, d dVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: o */
        public final int mo3618o() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: z3.M$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: i */
        public static final String f88418i;

        /* JADX INFO: renamed from: j */
        public static final String f88419j;

        /* JADX INFO: renamed from: k */
        public static final String f88420k;

        /* JADX INFO: renamed from: l */
        public static final String f88421l;

        /* JADX INFO: renamed from: m */
        public static final String f88422m;

        /* JADX INFO: renamed from: n */
        public static final String f88423n;

        /* JADX INFO: renamed from: a */
        public Object f88424a;

        /* JADX INFO: renamed from: b */
        public Object f88425b;

        /* JADX INFO: renamed from: c */
        public int f88426c;

        /* JADX INFO: renamed from: d */
        public long f88427d;

        /* JADX INFO: renamed from: e */
        public long f88428e;

        /* JADX INFO: renamed from: f */
        public boolean f88429f;

        /* JADX INFO: renamed from: g */
        public C25722a f88430g = C25722a.f88621f;

        /* JADX INFO: renamed from: h */
        public String f88431h;

        static {
            int i10 = C0519d0.f1713a;
            f88418i = Integer.toString(0, 36);
            f88419j = Integer.toString(1, 36);
            f88420k = Integer.toString(2, 36);
            f88421l = Integer.toString(3, 36);
            f88422m = Integer.toString(4, 36);
            f88423n = Integer.toString(5, 36);
        }

        /* JADX INFO: renamed from: a */
        public final long m32092a(int i10, int i11) {
            C25722a.a aVarM32122a = this.f88430g.m32122a(i10);
            return aVarM32122a.f88646b != -1 ? aVarM32122a.f88651g[i11] : C16311C.TIME_UNSET;
        }

        /* JADX INFO: renamed from: b */
        public final int m32093b(long j10) {
            int i10;
            C25722a.a aVarM32122a;
            int i11;
            C25722a c25722a = this.f88430g;
            long j11 = this.f88427d;
            c25722a.getClass();
            if (j10 != Long.MIN_VALUE && (j11 == C16311C.TIME_UNSET || j10 < j11)) {
                int i12 = c25722a.f88630d;
                while (true) {
                    i10 = c25722a.f88627a;
                    if (i12 >= i10 || ((c25722a.m32122a(i12).f88645a == Long.MIN_VALUE || c25722a.m32122a(i12).f88645a > j10) && ((i11 = (aVarM32122a = c25722a.m32122a(i12)).f88646b) == -1 || aVarM32122a.m32123a(-1) < i11))) {
                        break;
                    }
                    i12++;
                }
                if (i12 < i10 && (j11 == C16311C.TIME_UNSET || c25722a.m32122a(i12).f88645a <= j11)) {
                    return i12;
                }
            }
            return -1;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0024  */
        /* JADX INFO: renamed from: c */
        public final int m32094c(long j10) {
            int i10;
            C25722a c25722a = this.f88430g;
            long j11 = this.f88427d;
            int i11 = c25722a.f88627a;
            int i12 = i11 - 1;
            if (i12 == i11 - 1) {
                C25722a.a aVarM32122a = c25722a.m32122a(i12);
                if (aVarM32122a.f88656l && aVarM32122a.f88645a == Long.MIN_VALUE && aVarM32122a.f88646b == -1) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
            } else {
                i10 = 0;
            }
            int i13 = i12 - i10;
            while (i13 >= 0 && j10 != Long.MIN_VALUE) {
                C25722a.a aVarM32122a2 = c25722a.m32122a(i13);
                long j12 = aVarM32122a2.f88645a;
                if (j12 != Long.MIN_VALUE) {
                    if (j10 >= j12) {
                        break;
                    }
                    i13--;
                } else {
                    if (j11 != C16311C.TIME_UNSET && ((!aVarM32122a2.f88656l || j12 != Long.MIN_VALUE || aVarM32122a2.f88646b != -1) && j10 >= j11)) {
                        break;
                    }
                    i13--;
                }
            }
            if (i13 >= 0) {
                C25722a.a aVarM32122a3 = c25722a.m32122a(i13);
                int i14 = aVarM32122a3.f88646b;
                if (i14 != -1) {
                    for (int i15 = 0; i15 < i14; i15++) {
                        int i16 = aVarM32122a3.f88650f[i15];
                        if (i16 != 0 && i16 != 1) {
                        }
                    }
                }
                return i13;
            }
            return -1;
        }

        /* JADX INFO: renamed from: d */
        public final long m32095d(int i10) {
            return this.f88430g.m32122a(i10).f88645a;
        }

        /* JADX INFO: renamed from: e */
        public final int m32096e(int i10, int i11) {
            C25722a.a aVarM32122a = this.f88430g.m32122a(i10);
            if (aVarM32122a.f88646b != -1) {
                return aVarM32122a.f88650f[i11];
            }
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class.equals(obj.getClass())) {
                b bVar = (b) obj;
                if (Objects.equals(this.f88424a, bVar.f88424a) && Objects.equals(this.f88425b, bVar.f88425b) && this.f88426c == bVar.f88426c && this.f88427d == bVar.f88427d && this.f88428e == bVar.f88428e && this.f88429f == bVar.f88429f && Objects.equals(this.f88430g, bVar.f88430g) && Objects.equals(this.f88431h, bVar.f88431h)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public final int m32097f(int i10) {
            return this.f88430g.m32122a(i10).m32123a(-1);
        }

        /* JADX INFO: renamed from: g */
        public final boolean m32098g(int i10) {
            C25722a c25722a = this.f88430g;
            int i11 = c25722a.f88627a;
            if (i10 != i11 - 1 || i10 != i11 - 1) {
                return false;
            }
            C25722a.a aVarM32122a = c25722a.m32122a(i10);
            return aVarM32122a.f88656l && aVarM32122a.f88645a == Long.MIN_VALUE && aVarM32122a.f88646b == -1;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m32099h(int i10) {
            return this.f88430g.m32122a(i10).f88655k;
        }

        public final int hashCode() {
            Object obj = this.f88424a;
            int iHashCode = (C13449BR.isDividerVisible + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f88425b;
            int iHashCode2 = (((iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31) + this.f88426c) * 31;
            long j10 = this.f88427d;
            int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f88428e;
            int iHashCode3 = (this.f88430g.hashCode() + ((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f88429f ? 1 : 0)) * 31)) * 31;
            String str = this.f88431h;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i */
        public final void m32100i(Object obj, Object obj2, int i10, long j10, long j11, C25722a c25722a, boolean z10) {
            this.f88424a = obj;
            this.f88425b = obj2;
            this.f88426c = i10;
            this.f88427d = j10;
            this.f88428e = j11;
            this.f88430g = c25722a;
            this.f88429f = z10;
            this.f88431h = null;
        }
    }

    /* JADX INFO: renamed from: z3.M$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC25712M {

        /* JADX INFO: renamed from: e */
        public final C6809l0 f88432e;

        /* JADX INFO: renamed from: f */
        public final C6809l0 f88433f;

        /* JADX INFO: renamed from: g */
        public final int[] f88434g;

        /* JADX INFO: renamed from: h */
        public final int[] f88435h;

        public c(C6809l0 c6809l0, C6809l0 c6809l1, int[] iArr) {
            C1255m.m2200n(c6809l0.f23114d == iArr.length);
            this.f88432e = c6809l0;
            this.f88433f = c6809l1;
            this.f88434g = iArr;
            this.f88435h = new int[iArr.length];
            for (int i10 = 0; i10 < iArr.length; i10++) {
                this.f88435h[iArr[i10]] = i10;
            }
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: a */
        public final int mo3563a(boolean z10) {
            if (m32091p()) {
                return -1;
            }
            if (z10) {
                return this.f88434g[0];
            }
            return 0;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: b */
        public final int mo3564b(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: c */
        public final int mo3565c(boolean z10) {
            if (m32091p()) {
                return -1;
            }
            C6809l0 c6809l0 = this.f88432e;
            if (!z10) {
                return c6809l0.f23114d - 1;
            }
            return this.f88434g[c6809l0.f23114d - 1];
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: e */
        public final int mo3566e(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 == mo3565c(z10)) {
                if (i11 == 2) {
                    return mo3563a(z10);
                }
                return -1;
            }
            if (!z10) {
                return i10 + 1;
            }
            return this.f88434g[this.f88435h[i10] + 1];
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: f */
        public final b mo3567f(int i10, b bVar, boolean z10) {
            b bVar2 = (b) this.f88433f.get(i10);
            bVar.m32100i(bVar2.f88424a, bVar2.f88425b, bVar2.f88426c, bVar2.f88427d, bVar2.f88428e, bVar2.f88430g, bVar2.f88429f);
            return bVar;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: h */
        public final int mo3617h() {
            return this.f88433f.f23114d;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: k */
        public final int mo3569k(int i10, int i11, boolean z10) {
            if (i11 == 1) {
                return i10;
            }
            if (i10 == mo3563a(z10)) {
                if (i11 == 2) {
                    return mo3565c(z10);
                }
                return -1;
            }
            if (!z10) {
                return i10 - 1;
            }
            return this.f88434g[this.f88435h[i10] - 1];
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: l */
        public final Object mo3570l(int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: m */
        public final d mo3571m(int i10, d dVar, long j10) {
            d dVar2 = (d) this.f88432e.get(i10);
            dVar.m32102b(dVar2.f88453a, dVar2.f88455c, dVar2.f88456d, dVar2.f88458f, dVar2.f88459g, dVar2.f88460h, dVar2.f88461i, dVar2.f88462j, dVar2.f88463k, dVar2.f88465m, dVar2.f88466n, dVar2.f88467o, dVar2.f88468p, dVar2.f88469q);
            dVar.f88464l = dVar2.f88464l;
            return dVar;
        }

        @Override // p987z3.AbstractC25712M
        /* JADX INFO: renamed from: o */
        public final int mo3618o() {
            return this.f88432e.f23114d;
        }
    }

    /* JADX INFO: renamed from: z3.M$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: A */
        public static final String f88436A;

        /* JADX INFO: renamed from: B */
        public static final String f88437B;

        /* JADX INFO: renamed from: C */
        public static final String f88438C;

        /* JADX INFO: renamed from: D */
        public static final String f88439D;

        /* JADX INFO: renamed from: E */
        public static final String f88440E;

        /* JADX INFO: renamed from: F */
        public static final String f88441F;

        /* JADX INFO: renamed from: G */
        public static final String f88442G;

        /* JADX INFO: renamed from: H */
        public static final String f88443H;

        /* JADX INFO: renamed from: r */
        public static final Object f88444r = new Object();

        /* JADX INFO: renamed from: s */
        public static final Object f88445s = new Object();

        /* JADX INFO: renamed from: t */
        public static final C25744w f88446t;

        /* JADX INFO: renamed from: u */
        public static final String f88447u;

        /* JADX INFO: renamed from: v */
        public static final String f88448v;

        /* JADX INFO: renamed from: w */
        public static final String f88449w;

        /* JADX INFO: renamed from: x */
        public static final String f88450x;

        /* JADX INFO: renamed from: y */
        public static final String f88451y;

        /* JADX INFO: renamed from: z */
        public static final String f88452z;

        /* JADX INFO: renamed from: b */
        @Deprecated
        public Object f88454b;

        /* JADX INFO: renamed from: d */
        public C0354c f88456d;

        /* JADX INFO: renamed from: f */
        public long f88458f;

        /* JADX INFO: renamed from: g */
        public long f88459g;

        /* JADX INFO: renamed from: h */
        public long f88460h;

        /* JADX INFO: renamed from: i */
        public boolean f88461i;

        /* JADX INFO: renamed from: j */
        public boolean f88462j;

        /* JADX INFO: renamed from: k */
        public C25744w.f f88463k;

        /* JADX INFO: renamed from: l */
        public boolean f88464l;

        /* JADX INFO: renamed from: m */
        public long f88465m;

        /* JADX INFO: renamed from: n */
        public long f88466n;

        /* JADX INFO: renamed from: o */
        public int f88467o;

        /* JADX INFO: renamed from: p */
        public int f88468p;

        /* JADX INFO: renamed from: q */
        public long f88469q;

        /* JADX INFO: renamed from: e */
        public AbstractC6765E<C25735n> f88457e = C6809l0.f23112e;

        /* JADX INFO: renamed from: a */
        public Object f88453a = f88444r;

        /* JADX INFO: renamed from: c */
        public C25744w f88455c = f88446t;

        static {
            C25744w.g gVar;
            C25744w.c.a aVar = new C25744w.c.a();
            C25744w.e.a aVar2 = new C25744w.e.a();
            List list = Collections.EMPTY_LIST;
            C6809l0 c6809l0 = C6809l0.f23112e;
            C25744w.f.a aVar3 = new C25744w.f.a();
            C25744w.h hVar = C25744w.h.f89030d;
            Uri uri = Uri.EMPTY;
            C1255m.m2211y(aVar2.f88991b == null || aVar2.f88990a != null);
            C25744w.e eVar = null;
            if (uri != null) {
                if (aVar2.f88990a != null) {
                    eVar = new C25744w.e(aVar2);
                }
                gVar = new C25744w.g(uri, null, eVar, null, list, null, c6809l0, C16311C.TIME_UNSET);
            } else {
                gVar = null;
            }
            f88446t = new C25744w("androidx.media3.common.Timeline", new C25744w.d(aVar), gVar, new C25744w.f(aVar3), C25746y.f89063L, hVar);
            f88447u = Integer.toString(1, 36);
            f88448v = Integer.toString(2, 36);
            f88449w = Integer.toString(3, 36);
            f88450x = Integer.toString(4, 36);
            f88451y = Integer.toString(5, 36);
            f88452z = Integer.toString(6, 36);
            f88436A = Integer.toString(7, 36);
            f88437B = Integer.toString(8, 36);
            f88438C = Integer.toString(9, 36);
            f88439D = Integer.toString(10, 36);
            f88440E = Integer.toString(11, 36);
            f88441F = Integer.toString(12, 36);
            f88442G = Integer.toString(13, 36);
            f88443H = Integer.toString(14, 36);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m32101a() {
            return this.f88463k != null;
        }

        /* JADX INFO: renamed from: b */
        public final void m32102b(Object obj, C25744w c25744w, C0354c c0354c, long j10, long j11, long j12, boolean z10, boolean z11, C25744w.f fVar, long j13, long j14, int i10, int i11, long j15) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            m32103c(obj, c25744w, c0354c, j10, j11, j12, z10, z11, fVar, j13, j14, i10, i11, j15, C6809l0.f23112e);
        }

        /* JADX INFO: renamed from: c */
        public final void m32103c(Object obj, C25744w c25744w, C0354c c0354c, long j10, long j11, long j12, boolean z10, boolean z11, C25744w.f fVar, long j13, long j14, int i10, int i11, long j15, AbstractC6765E abstractC6765E) {
            this.f88453a = obj;
            this.f88455c = c25744w != null ? c25744w : f88446t;
            if (c25744w != null) {
                C25744w.g gVar = c25744w.f88926b;
            }
            this.f88454b = null;
            this.f88456d = c0354c;
            this.f88458f = j10;
            this.f88459g = j11;
            this.f88460h = j12;
            this.f88461i = z10;
            this.f88462j = z11;
            this.f88463k = fVar;
            this.f88465m = j13;
            this.f88466n = j14;
            this.f88467o = i10;
            this.f88468p = i11;
            this.f88469q = j15;
            this.f88464l = false;
            this.f88457e = abstractC6765E;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !d.class.equals(obj.getClass())) {
                return false;
            }
            d dVar = (d) obj;
            return Objects.equals(this.f88453a, dVar.f88453a) && Objects.equals(this.f88455c, dVar.f88455c) && Objects.equals(this.f88456d, dVar.f88456d) && Objects.equals(this.f88463k, dVar.f88463k) && this.f88458f == dVar.f88458f && this.f88459g == dVar.f88459g && this.f88460h == dVar.f88460h && this.f88461i == dVar.f88461i && this.f88462j == dVar.f88462j && this.f88464l == dVar.f88464l && this.f88465m == dVar.f88465m && this.f88466n == dVar.f88466n && this.f88467o == dVar.f88467o && this.f88468p == dVar.f88468p && this.f88469q == dVar.f88469q && this.f88457e.equals(dVar.f88457e);
        }

        public final int hashCode() {
            int iHashCode = (this.f88455c.hashCode() + ((this.f88453a.hashCode() + C13449BR.isDividerVisible) * 31)) * 31;
            C0354c c0354c = this.f88456d;
            int iHashCode2 = (iHashCode + (c0354c == null ? 0 : c0354c.hashCode())) * 31;
            C25744w.f fVar = this.f88463k;
            int iHashCode3 = (iHashCode2 + (fVar != null ? fVar.hashCode() : 0)) * 31;
            long j10 = this.f88458f;
            int i10 = (iHashCode3 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f88459g;
            int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f88460h;
            int i12 = (((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f88461i ? 1 : 0)) * 31) + (this.f88462j ? 1 : 0)) * 31) + (this.f88464l ? 1 : 0)) * 31;
            long j13 = this.f88465m;
            int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f88466n;
            int i14 = (((((i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f88467o) * 31) + this.f88468p) * 31;
            long j15 = this.f88469q;
            return this.f88457e.hashCode() + ((i14 + ((int) (j15 ^ (j15 >>> 32)))) * 31);
        }
    }

    static {
        int i10 = C0519d0.f1713a;
        f88415b = Integer.toString(0, 36);
        f88416c = Integer.toString(1, 36);
        f88417d = Integer.toString(2, 36);
    }

    /* JADX INFO: renamed from: a */
    public int mo3563a(boolean z10) {
        return m32091p() ? -1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo3564b(Object obj);

    /* JADX INFO: renamed from: c */
    public int mo3565c(boolean z10) {
        if (m32091p()) {
            return -1;
        }
        return mo3618o() - 1;
    }

    /* JADX INFO: renamed from: d */
    public final int m32087d(int i10, b bVar, d dVar, int i11, boolean z10) {
        int i12 = mo3567f(i10, bVar, false).f88426c;
        if (mo3571m(i12, dVar, 0L).f88468p != i10) {
            return i10 + 1;
        }
        int iMo3566e = mo3566e(i12, i11, z10);
        if (iMo3566e == -1) {
            return -1;
        }
        return mo3571m(iMo3566e, dVar, 0L).f88467o;
    }

    /* JADX INFO: renamed from: e */
    public int mo3566e(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == mo3565c(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == mo3565c(z10) ? mo3563a(z10) : i10 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int iMo3565c;
        if (this != obj) {
            if (obj instanceof AbstractC25712M) {
                AbstractC25712M abstractC25712M = (AbstractC25712M) obj;
                if (abstractC25712M.mo3618o() == mo3618o() && abstractC25712M.mo3617h() == mo3617h()) {
                    d dVar = new d();
                    b bVar = new b();
                    d dVar2 = new d();
                    b bVar2 = new b();
                    for (int i10 = 0; i10 < mo3618o(); i10++) {
                        if (mo3571m(i10, dVar, 0L).equals(abstractC25712M.mo3571m(i10, dVar2, 0L))) {
                        }
                    }
                    for (int i11 = 0; i11 < mo3617h(); i11++) {
                        if (mo3567f(i11, bVar, true).equals(abstractC25712M.mo3567f(i11, bVar2, true))) {
                        }
                    }
                    int iMo3563a = mo3563a(true);
                    if (iMo3563a == abstractC25712M.mo3563a(true) && (iMo3565c = mo3565c(true)) == abstractC25712M.mo3565c(true)) {
                        while (iMo3563a != iMo3565c) {
                            int iMo3566e = mo3566e(iMo3563a, 0, true);
                            if (iMo3566e == abstractC25712M.mo3566e(iMo3563a, 0, true)) {
                                iMo3563a = iMo3566e;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract b mo3567f(int i10, b bVar, boolean z10);

    /* JADX INFO: renamed from: g */
    public b mo3568g(Object obj, b bVar) {
        return mo3567f(mo3564b(obj), bVar, true);
    }

    /* JADX INFO: renamed from: h */
    public abstract int mo3617h();

    public int hashCode() {
        d dVar = new d();
        b bVar = new b();
        int iMo3618o = mo3618o() + C13449BR.isDividerVisible;
        for (int i10 = 0; i10 < mo3618o(); i10++) {
            iMo3618o = (iMo3618o * 31) + mo3571m(i10, dVar, 0L).hashCode();
        }
        int iMo3617h = mo3617h() + (iMo3618o * 31);
        for (int i11 = 0; i11 < mo3617h(); i11++) {
            iMo3617h = (iMo3617h * 31) + mo3567f(i11, bVar, true).hashCode();
        }
        int iMo3563a = mo3563a(true);
        while (iMo3563a != -1) {
            iMo3617h = (iMo3617h * 31) + iMo3563a;
            iMo3563a = mo3566e(iMo3563a, 0, true);
        }
        return iMo3617h;
    }

    /* JADX INFO: renamed from: i */
    public final Pair<Object, Long> m32088i(d dVar, b bVar, int i10, long j10) {
        Pair<Object, Long> pairM32089j = m32089j(dVar, bVar, i10, j10, 0L);
        pairM32089j.getClass();
        return pairM32089j;
    }

    /* JADX INFO: renamed from: j */
    public final Pair<Object, Long> m32089j(d dVar, b bVar, int i10, long j10, long j11) {
        C1255m.m2205s(i10, mo3618o());
        mo3571m(i10, dVar, j11);
        if (j10 == C16311C.TIME_UNSET) {
            j10 = dVar.f88465m;
            if (j10 == C16311C.TIME_UNSET) {
                return null;
            }
        }
        int i11 = dVar.f88467o;
        mo3567f(i11, bVar, false);
        while (i11 < dVar.f88468p && bVar.f88428e != j10) {
            int i12 = i11 + 1;
            if (mo3567f(i12, bVar, false).f88428e > j10) {
                break;
            }
            i11 = i12;
        }
        mo3567f(i11, bVar, true);
        long jMin = j10 - bVar.f88428e;
        long j12 = bVar.f88427d;
        if (j12 != C16311C.TIME_UNSET) {
            jMin = Math.min(jMin, j12 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = bVar.f88425b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    /* JADX INFO: renamed from: k */
    public int mo3569k(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == mo3563a(z10)) {
                return -1;
            }
            return i10 - 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == mo3563a(z10) ? mo3565c(z10) : i10 - 1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: l */
    public abstract Object mo3570l(int i10);

    /* JADX INFO: renamed from: m */
    public abstract d mo3571m(int i10, d dVar, long j10);

    /* JADX INFO: renamed from: n */
    public final void m32090n(int i10, d dVar) {
        mo3571m(i10, dVar, 0L);
    }

    /* JADX INFO: renamed from: o */
    public abstract int mo3618o();

    /* JADX INFO: renamed from: p */
    public final boolean m32091p() {
        return mo3618o() == 0;
    }
}
