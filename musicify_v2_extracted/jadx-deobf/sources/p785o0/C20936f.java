package p785o0;

import bi.C10085x;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p118F9.C1365k;
import p152H1.C1868d;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.EnumC4300n;
import p558b0.C9697l1;
import p757m1.InterfaceC20549v;
import p985z1.C25665X;
import p985z1.C25666Y;
import p985z1.C25670b;
import p985z1.InterfaceC25692w;

/* JADX INFO: renamed from: o0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20936f {

    /* JADX INFO: renamed from: a */
    public String f68005a;

    /* JADX INFO: renamed from: b */
    public C25665X f68006b;

    /* JADX INFO: renamed from: c */
    public AbstractC0751f.a f68007c;

    /* JADX INFO: renamed from: d */
    public int f68008d;

    /* JADX INFO: renamed from: e */
    public boolean f68009e;

    /* JADX INFO: renamed from: f */
    public int f68010f;

    /* JADX INFO: renamed from: g */
    public int f68011g;

    /* JADX INFO: renamed from: i */
    public InterfaceC20549v f68013i;

    /* JADX INFO: renamed from: j */
    public C25670b f68014j;

    /* JADX INFO: renamed from: k */
    public boolean f68015k;

    /* JADX INFO: renamed from: l */
    public long f68016l;

    /* JADX INFO: renamed from: m */
    public C20933c f68017m;

    /* JADX INFO: renamed from: n */
    public InterfaceC25692w f68018n;

    /* JADX INFO: renamed from: o */
    public EnumC4300n f68019o;

    /* JADX INFO: renamed from: s */
    public long f68023s;

    /* JADX INFO: renamed from: h */
    public long f68012h = C20931a.f67976a;

    /* JADX INFO: renamed from: p */
    public long f68020p = C4288b.m6466h(0, 0, 0, 0);

    /* JADX INFO: renamed from: q */
    public int f68021q = -1;

    /* JADX INFO: renamed from: r */
    public int f68022r = -1;

    public C20936f(String str, C25665X c25665x, AbstractC0751f.a aVar, int i10, boolean z10, int i11, int i12) {
        this.f68005a = str;
        this.f68006b = c25665x;
        this.f68007c = aVar;
        this.f68008d = i10;
        this.f68009e = z10;
        this.f68010f = i11;
        this.f68011g = i12;
        long j10 = 0;
        this.f68016l = (j10 & 4294967295L) | (j10 << 32);
    }

    /* JADX INFO: renamed from: f */
    public static long m27528f(C20936f c20936f, long j10, EnumC4300n enumC4300n) {
        C25665X c25665x = c20936f.f68006b;
        C20933c c20933c = c20936f.f68017m;
        InterfaceC20549v interfaceC20549v = c20936f.f68013i;
        C19981l.m26522d(interfaceC20549v);
        C20933c c20933cM27521a = C20933c.a.m27521a(c20933c, enumC4300n, c25665x, interfaceC20549v, c20936f.f68007c);
        c20936f.f68017m = c20933cM27521a;
        return c20933cM27521a.m27520a(c20936f.f68011g, j10);
    }

    /* JADX INFO: renamed from: a */
    public final int m27529a(int i10, EnumC4300n enumC4300n) {
        int i11 = this.f68021q;
        int i12 = this.f68022r;
        if (i10 == i11 && i11 != -1) {
            return i12;
        }
        long jM6459a = C4288b.m6459a(0, i10, 0, Log.LOG_LEVEL_OFF);
        if (this.f68011g > 1) {
            jM6459a = m27528f(this, jM6459a, enumC4300n);
        }
        InterfaceC25692w interfaceC25692wM27533e = m27533e(enumC4300n);
        long jM27519a = C20932b.m27519a(interfaceC25692wM27533e.mo3107b(), this.f68008d, jM6459a, this.f68009e);
        boolean z10 = this.f68009e;
        int i13 = this.f68008d;
        int i14 = this.f68010f;
        int iM14029a = C9697l1.m14029a(new C25670b((C1868d) interfaceC25692wM27533e, ((z10 || !(i13 == 2 || i13 == 4 || i13 == 5)) && i14 >= 1) ? i14 : 1, i13, jM27519a).m32003d());
        int iM6454i = C4287a.m6454i(jM6459a);
        if (iM14029a < iM6454i) {
            iM14029a = iM6454i;
        }
        this.f68021q = i10;
        this.f68022r = iM14029a;
        return iM14029a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m27530b(long j10, EnumC4300n enumC4300n) {
        InterfaceC25692w interfaceC25692w;
        this.f68023s = (this.f68023s << 2) | 3;
        boolean z10 = true;
        long jM27528f = this.f68011g > 1 ? m27528f(this, j10, enumC4300n) : j10;
        C25670b c25670b = this.f68014j;
        boolean z11 = false;
        if (c25670b != null && (interfaceC25692w = this.f68018n) != null && !interfaceC25692w.mo3106a() && enumC4300n == this.f68019o && (C4287a.m6447b(jM27528f, this.f68020p) || (C4287a.m6453h(jM27528f) == C4287a.m6453h(this.f68020p) && C4287a.m6455j(jM27528f) == C4287a.m6455j(this.f68020p) && C4287a.m6452g(jM27528f) >= c25670b.m32003d() && !c25670b.f88258d.f82d))) {
            if (!C4287a.m6447b(jM27528f, this.f68020p)) {
                C25670b c25670b2 = this.f68014j;
                C19981l.m26522d(c25670b2);
                long jM6462d = C4288b.m6462d(jM27528f, (((long) C9697l1.m14029a(Math.min(c25670b2.f88255a.f6029i.m119c(), c25670b2.m32008i()))) << 32) | (((long) C9697l1.m14029a(c25670b2.m32003d())) & 4294967295L));
                this.f68016l = jM6462d;
                if (this.f68008d == 3 || (((int) (jM6462d >> 32)) >= c25670b2.m32008i() && ((int) (4294967295L & jM6462d)) >= c25670b2.m32003d())) {
                    z10 = false;
                }
                this.f68015k = z10;
                this.f68020p = jM27528f;
            }
            return false;
        }
        InterfaceC25692w interfaceC25692wM27533e = m27533e(enumC4300n);
        long jM27519a = C20932b.m27519a(interfaceC25692wM27533e.mo3107b(), this.f68008d, jM27528f, this.f68009e);
        boolean z12 = this.f68009e;
        int i10 = this.f68008d;
        int i11 = this.f68010f;
        C25670b c25670b3 = new C25670b((C1868d) interfaceC25692wM27533e, ((z12 || !(i10 == 2 || i10 == 4 || i10 == 5)) && i11 >= 1) ? i11 : 1, i10, jM27519a);
        this.f68020p = jM27528f;
        long jM6462d2 = C4288b.m6462d(jM27528f, (((long) C9697l1.m14029a(c25670b3.m32003d())) & 4294967295L) | (((long) C9697l1.m14029a(c25670b3.m32008i())) << 32));
        this.f68016l = jM6462d2;
        if (this.f68008d != 3 && (((int) (jM6462d2 >> 32)) < c25670b3.m32008i() || ((int) (jM6462d2 & 4294967295L)) < c25670b3.m32003d())) {
            z11 = true;
        }
        this.f68015k = z11;
        this.f68014j = c25670b3;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m27531c() {
        this.f68014j = null;
        this.f68018n = null;
        this.f68019o = null;
        this.f68021q = -1;
        this.f68022r = -1;
        this.f68020p = C4288b.m6466h(0, 0, 0, 0);
        long j10 = 0;
        this.f68016l = (j10 & 4294967295L) | (j10 << 32);
        this.f68015k = false;
    }

    /* JADX INFO: renamed from: d */
    public final void m27532d(InterfaceC20549v interfaceC20549v) {
        long jM27517a;
        InterfaceC20549v interfaceC20549v2 = this.f68013i;
        if (interfaceC20549v != null) {
            int i10 = C20931a.f67977b;
            jM27517a = C20931a.m27517a(interfaceC20549v.getDensity(), interfaceC20549v.mo6325y1());
        } else {
            jM27517a = C20931a.f67976a;
        }
        if (interfaceC20549v2 == null) {
            this.f68013i = interfaceC20549v;
            this.f68012h = jM27517a;
        } else if (interfaceC20549v == null || this.f68012h != jM27517a) {
            this.f68013i = interfaceC20549v;
            this.f68012h = jM27517a;
            this.f68023s = (this.f68023s << 2) | 1;
            m27531c();
        }
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC25692w m27533e(EnumC4300n enumC4300n) {
        InterfaceC25692w c1868d = this.f68018n;
        if (c1868d == null || enumC4300n != this.f68019o || c1868d.mo3106a()) {
            this.f68019o = enumC4300n;
            String str = this.f68005a;
            C25665X c25665xM31999a = C25666Y.m31999a(this.f68006b, enumC4300n);
            C10085x c10085x = C10085x.f36819a;
            InterfaceC20549v interfaceC20549v = this.f68013i;
            C19981l.m26522d(interfaceC20549v);
            c1868d = new C1868d(str, c25665xM31999a, c10085x, c10085x, this.f68007c, interfaceC20549v);
        }
        this.f68018n = c1868d;
        return c1868d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb2.append(this.f68014j != null ? "<paragraph>" : "null");
        sb2.append(", lastDensity=");
        sb2.append((Object) C20931a.m27518b(this.f68012h));
        sb2.append(", history=");
        return C1365k.m2298b(this.f68023s, ", constraints=$)", sb2);
    }
}
