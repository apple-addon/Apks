package p985z1;

import com.google.android.exoplayer2.C16311C;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p118F9.C1362h;
import p131G1.C1483c;
import p134G4.C1521c;
import p214K1.C3069a;
import p214K1.C3071c;
import p214K1.C3077i;
import p214K1.C3080l;
import p214K1.InterfaceC3079k;
import p295O1.C4302p;
import p295O1.C4304r;
import p438V0.AbstractC7014v;
import p438V0.C6989e0;
import p438V0.C7017y;
import p478X0.AbstractC7569f;

/* JADX INFO: renamed from: z1.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25654L implements C25672c.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3079k f88198a;

    /* JADX INFO: renamed from: b */
    public final long f88199b;

    /* JADX INFO: renamed from: c */
    public final C0761p f88200c;

    /* JADX INFO: renamed from: d */
    public final C0759n f88201d;

    /* JADX INFO: renamed from: e */
    public final C0760o f88202e;

    /* JADX INFO: renamed from: f */
    public final AbstractC0751f f88203f;

    /* JADX INFO: renamed from: g */
    public final String f88204g;

    /* JADX INFO: renamed from: h */
    public final long f88205h;

    /* JADX INFO: renamed from: i */
    public final C3069a f88206i;

    /* JADX INFO: renamed from: j */
    public final C3080l f88207j;

    /* JADX INFO: renamed from: k */
    public final C1483c f88208k;

    /* JADX INFO: renamed from: l */
    public final long f88209l;

    /* JADX INFO: renamed from: m */
    public final C3077i f88210m;

    /* JADX INFO: renamed from: n */
    public final C6989e0 f88211n;

    /* JADX INFO: renamed from: o */
    public final C25645C f88212o;

    /* JADX INFO: renamed from: p */
    public final AbstractC7569f f88213p;

    public C25654L(long j10, long j11, C0761p c0761p, C0759n c0759n, C0760o c0760o, AbstractC0751f abstractC0751f, String str, long j12, C3069a c3069a, C3080l c3080l, C1483c c1483c, long j13, C3077i c3077i, C6989e0 c6989e0, C25645C c25645c) {
        this(j10 != 16 ? new C3071c(j10) : InterfaceC3079k.a.f9992a, j11, c0761p, c0759n, c0760o, abstractC0751f, str, j12, c3069a, c3080l, c1483c, j13, c3077i, c6989e0, c25645c, null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m31964a(C25654L c25654l) {
        if (this == c25654l) {
            return true;
        }
        return C4302p.m6498a(this.f88199b, c25654l.f88199b) && C19981l.m26521c(this.f88200c, c25654l.f88200c) && C19981l.m26521c(this.f88201d, c25654l.f88201d) && C19981l.m26521c(this.f88202e, c25654l.f88202e) && C19981l.m26521c(this.f88203f, c25654l.f88203f) && C19981l.m26521c(this.f88204g, c25654l.f88204g) && C4302p.m6498a(this.f88205h, c25654l.f88205h) && C19981l.m26521c(this.f88206i, c25654l.f88206i) && C19981l.m26521c(this.f88207j, c25654l.f88207j) && C19981l.m26521c(this.f88208k, c25654l.f88208k) && C7017y.m9470c(this.f88209l, c25654l.f88209l) && C19981l.m26521c(this.f88212o, c25654l.f88212o);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m31965b(C25654L c25654l) {
        return C19981l.m26521c(this.f88198a, c25654l.f88198a) && C19981l.m26521c(this.f88210m, c25654l.f88210m) && C19981l.m26521c(this.f88211n, c25654l.f88211n) && C19981l.m26521c(this.f88213p, c25654l.f88213p);
    }

    /* JADX INFO: renamed from: c */
    public final C25654L m31966c(C25654L c25654l) {
        if (c25654l == null) {
            return this;
        }
        InterfaceC3079k interfaceC3079k = c25654l.f88198a;
        return C25655M.m31967a(this, interfaceC3079k.mo4889a(), interfaceC3079k.mo4890d(), interfaceC3079k.getAlpha(), c25654l.f88199b, c25654l.f88200c, c25654l.f88201d, c25654l.f88202e, c25654l.f88203f, c25654l.f88204g, c25654l.f88205h, c25654l.f88206i, c25654l.f88207j, c25654l.f88208k, c25654l.f88209l, c25654l.f88210m, c25654l.f88211n, c25654l.f88212o, c25654l.f88213p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25654L)) {
            return false;
        }
        C25654L c25654l = (C25654L) obj;
        return m31964a(c25654l) && m31965b(c25654l);
    }

    public final int hashCode() {
        InterfaceC3079k interfaceC3079k = this.f88198a;
        long jMo4889a = interfaceC3079k.mo4889a();
        int i10 = C7017y.f23613j;
        int iHashCode = Long.hashCode(jMo4889a) * 31;
        AbstractC7014v abstractC7014vMo4890d = interfaceC3079k.mo4890d();
        int iHashCode2 = (Float.hashCode(interfaceC3079k.getAlpha()) + ((iHashCode + (abstractC7014vMo4890d != null ? abstractC7014vMo4890d.hashCode() : 0)) * 31)) * 31;
        C4304r[] c4304rArr = C4302p.f14591b;
        int iM2292b = C1362h.m2292b(iHashCode2, 31, this.f88199b);
        C0761p c0761p = this.f88200c;
        int i11 = (iM2292b + (c0761p != null ? c0761p.f2520a : 0)) * 31;
        C0759n c0759n = this.f88201d;
        int iHashCode3 = (i11 + (c0759n != null ? Integer.hashCode(c0759n.f2512a) : 0)) * 31;
        C0760o c0760o = this.f88202e;
        int iHashCode4 = (iHashCode3 + (c0760o != null ? Integer.hashCode(c0760o.f2513a) : 0)) * 31;
        AbstractC0751f abstractC0751f = this.f88203f;
        int iHashCode5 = (iHashCode4 + (abstractC0751f != null ? abstractC0751f.hashCode() : 0)) * 31;
        String str = this.f88204g;
        int iM2292b2 = C1362h.m2292b((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f88205h);
        C3069a c3069a = this.f88206i;
        int iHashCode6 = (iM2292b2 + (c3069a != null ? Float.hashCode(c3069a.f9968a) : 0)) * 31;
        C3080l c3080l = this.f88207j;
        int iHashCode7 = (iHashCode6 + (c3080l != null ? c3080l.hashCode() : 0)) * 31;
        C1483c c1483c = this.f88208k;
        int iM2292b3 = C1362h.m2292b((iHashCode7 + (c1483c != null ? c1483c.f4558a.hashCode() : 0)) * 31, 31, this.f88209l);
        C3077i c3077i = this.f88210m;
        int i12 = (iM2292b3 + (c3077i != null ? c3077i.f9990a : 0)) * 31;
        C6989e0 c6989e0 = this.f88211n;
        int iHashCode8 = (i12 + (c6989e0 != null ? c6989e0.hashCode() : 0)) * 31;
        C25645C c25645c = this.f88212o;
        int iHashCode9 = (iHashCode8 + (c25645c != null ? c25645c.hashCode() : 0)) * 31;
        AbstractC7569f abstractC7569f = this.f88213p;
        return iHashCode9 + (abstractC7569f != null ? abstractC7569f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanStyle(color=");
        InterfaceC3079k interfaceC3079k = this.f88198a;
        sb2.append((Object) C7017y.m9476i(interfaceC3079k.mo4889a()));
        sb2.append(", brush=");
        sb2.append(interfaceC3079k.mo4890d());
        sb2.append(", alpha=");
        sb2.append(interfaceC3079k.getAlpha());
        sb2.append(", fontSize=");
        sb2.append((Object) C4302p.m6502e(this.f88199b));
        sb2.append(", fontWeight=");
        sb2.append(this.f88200c);
        sb2.append(", fontStyle=");
        sb2.append(this.f88201d);
        sb2.append(", fontSynthesis=");
        sb2.append(this.f88202e);
        sb2.append(", fontFamily=");
        sb2.append(this.f88203f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(this.f88204g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) C4302p.m6502e(this.f88205h));
        sb2.append(", baselineShift=");
        sb2.append(this.f88206i);
        sb2.append(", textGeometricTransform=");
        sb2.append(this.f88207j);
        sb2.append(", localeList=");
        sb2.append(this.f88208k);
        sb2.append(", background=");
        C1521c.m2626f(this.f88209l, ", textDecoration=", sb2);
        sb2.append(this.f88210m);
        sb2.append(", shadow=");
        sb2.append(this.f88211n);
        sb2.append(", platformStyle=");
        sb2.append(this.f88212o);
        sb2.append(", drawStyle=");
        sb2.append(this.f88213p);
        sb2.append(')');
        return sb2.toString();
    }

    public C25654L(InterfaceC3079k interfaceC3079k, long j10, C0761p c0761p, C0759n c0759n, C0760o c0760o, AbstractC0751f abstractC0751f, String str, long j11, C3069a c3069a, C3080l c3080l, C1483c c1483c, long j12, C3077i c3077i, C6989e0 c6989e0, C25645C c25645c, AbstractC7569f abstractC7569f) {
        this.f88198a = interfaceC3079k;
        this.f88199b = j10;
        this.f88200c = c0761p;
        this.f88201d = c0759n;
        this.f88202e = c0760o;
        this.f88203f = abstractC0751f;
        this.f88204g = str;
        this.f88205h = j11;
        this.f88206i = c3069a;
        this.f88207j = c3080l;
        this.f88208k = c1483c;
        this.f88209l = j12;
        this.f88210m = c3077i;
        this.f88211n = c6989e0;
        this.f88212o = c25645c;
        this.f88213p = abstractC7569f;
    }

    public C25654L(long j10, long j11, C0761p c0761p, C0759n c0759n, C0760o c0760o, AbstractC0751f abstractC0751f, String str, long j12, C3069a c3069a, C3080l c3080l, C1483c c1483c, long j13, C3077i c3077i, C6989e0 c6989e0, int i10) {
        this((i10 & 1) != 0 ? C7017y.f23612i : j10, (i10 & 2) != 0 ? C4302p.f14592c : j11, (i10 & 4) != 0 ? null : c0761p, (i10 & 8) != 0 ? null : c0759n, (i10 & 16) != 0 ? null : c0760o, (i10 & 32) != 0 ? null : abstractC0751f, (i10 & 64) != 0 ? null : str, (i10 & 128) != 0 ? C4302p.f14592c : j12, (i10 & 256) != 0 ? null : c3069a, (i10 & 512) != 0 ? null : c3080l, (i10 & 1024) != 0 ? null : c1483c, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? C7017y.f23612i : j13, (i10 & 4096) != 0 ? null : c3077i, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? null : c6989e0, (C25645C) null);
    }
}
