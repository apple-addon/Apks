package p446w0;

import F9.h;
import I.E;
import V0.C2558y;
import p486y0.A;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f78663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f78664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f78665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f78666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f78667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f78668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f78669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f78670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f78671i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f78672j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f78673k;
    public final long l;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78674a;

        static {
            int[] iArr = new int[p487y1.a.values().length];
            try {
                iArr[p487y1.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p487y1.a.Indeterminate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p487y1.a.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f78674a = iArr;
        }
    }

    public V(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        this.f78663a = j10;
        this.f78664b = j11;
        this.f78665c = j12;
        this.f78666d = j13;
        this.f78667e = j14;
        this.f78668f = j15;
        this.f78669g = j16;
        this.f78670h = j17;
        this.f78671i = j18;
        this.f78672j = j19;
        this.f78673k = j20;
        this.l = j21;
    }

    public static E a(p487y1.a aVar, InterfaceC6988n interfaceC6988n) {
        if (aVar == p487y1.a.Off) {
            interfaceC6988n.P(1539262271);
            E eB = U2.b(A.FastEffects, interfaceC6988n);
            interfaceC6988n.J();
            return eB;
        }
        interfaceC6988n.P(1539355581);
        E eB2 = U2.b(A.DefaultEffects, interfaceC6988n);
        interfaceC6988n.J();
        return eB2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof V)) {
            return false;
        }
        V v9 = (V) obj;
        return C2558y.c(this.f78663a, v9.f78663a) && C2558y.c(this.f78664b, v9.f78664b) && C2558y.c(this.f78665c, v9.f78665c) && C2558y.c(this.f78666d, v9.f78666d) && C2558y.c(this.f78667e, v9.f78667e) && C2558y.c(this.f78668f, v9.f78668f) && C2558y.c(this.f78669g, v9.f78669g) && C2558y.c(this.f78670h, v9.f78670h) && C2558y.c(this.f78671i, v9.f78671i) && C2558y.c(this.f78672j, v9.f78672j) && C2558y.c(this.f78673k, v9.f78673k) && C2558y.c(this.l, v9.l);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.l) + h.b(h.b(h.b(h.b(h.b(h.b(h.b(h.b(h.b(h.b(Long.hashCode(this.f78663a) * 31, 31, this.f78664b), 31, this.f78665c), 31, this.f78666d), 31, this.f78667e), 31, this.f78668f), 31, this.f78669g), 31, this.f78670h), 31, this.f78671i), 31, this.f78672j), 31, this.f78673k);
    }
}
