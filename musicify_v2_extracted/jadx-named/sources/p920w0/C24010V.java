package p920w0;

import p118F9.C1362h;
import p170I.InterfaceC2049E;
import p438V0.C7017y;
import p963y0.EnumC25222A;
import p964y1.EnumC25271a;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24010V {

    /* JADX INFO: renamed from: a */
    public final long f80446a;

    /* JADX INFO: renamed from: b */
    public final long f80447b;

    /* JADX INFO: renamed from: c */
    public final long f80448c;

    /* JADX INFO: renamed from: d */
    public final long f80449d;

    /* JADX INFO: renamed from: e */
    public final long f80450e;

    /* JADX INFO: renamed from: f */
    public final long f80451f;

    /* JADX INFO: renamed from: g */
    public final long f80452g;

    /* JADX INFO: renamed from: h */
    public final long f80453h;

    /* JADX INFO: renamed from: i */
    public final long f80454i;

    /* JADX INFO: renamed from: j */
    public final long f80455j;

    /* JADX INFO: renamed from: k */
    public final long f80456k;

    /* JADX INFO: renamed from: l */
    public final long f80457l;

    /* JADX INFO: renamed from: w0.V$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f80458a;

        static {
            int[] iArr = new int[EnumC25271a.values().length];
            try {
                iArr[EnumC25271a.f86678On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25271a.Indeterminate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC25271a.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f80458a = iArr;
        }
    }

    public C24010V(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        this.f80446a = j10;
        this.f80447b = j11;
        this.f80448c = j12;
        this.f80449d = j13;
        this.f80450e = j14;
        this.f80451f = j15;
        this.f80452g = j16;
        this.f80453h = j17;
        this.f80454i = j18;
        this.f80455j = j19;
        this.f80456k = j20;
        this.f80457l = j21;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC2049E m30348a(EnumC25271a enumC25271a, InterfaceC25604n interfaceC25604n) {
        if (enumC25271a == EnumC25271a.Off) {
            interfaceC25604n.mo31810P(1539262271);
            InterfaceC2049E interfaceC2049EM30346b = C24006U2.m30346b(EnumC25222A.FastEffects, interfaceC25604n);
            interfaceC25604n.mo31804J();
            return interfaceC2049EM30346b;
        }
        interfaceC25604n.mo31810P(1539355581);
        InterfaceC2049E interfaceC2049EM30346b2 = C24006U2.m30346b(EnumC25222A.DefaultEffects, interfaceC25604n);
        interfaceC25604n.mo31804J();
        return interfaceC2049EM30346b2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C24010V)) {
            return false;
        }
        C24010V c24010v = (C24010V) obj;
        return C7017y.m9470c(this.f80446a, c24010v.f80446a) && C7017y.m9470c(this.f80447b, c24010v.f80447b) && C7017y.m9470c(this.f80448c, c24010v.f80448c) && C7017y.m9470c(this.f80449d, c24010v.f80449d) && C7017y.m9470c(this.f80450e, c24010v.f80450e) && C7017y.m9470c(this.f80451f, c24010v.f80451f) && C7017y.m9470c(this.f80452g, c24010v.f80452g) && C7017y.m9470c(this.f80453h, c24010v.f80453h) && C7017y.m9470c(this.f80454i, c24010v.f80454i) && C7017y.m9470c(this.f80455j, c24010v.f80455j) && C7017y.m9470c(this.f80456k, c24010v.f80456k) && C7017y.m9470c(this.f80457l, c24010v.f80457l);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f80457l) + C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f80446a) * 31, 31, this.f80447b), 31, this.f80448c), 31, this.f80449d), 31, this.f80450e), 31, this.f80451f), 31, this.f80452g), 31, this.f80453h), 31, this.f80454i), 31, this.f80455j), 31, this.f80456k);
    }
}
