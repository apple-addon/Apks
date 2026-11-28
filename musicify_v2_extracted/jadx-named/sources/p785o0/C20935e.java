package p785o0;

import bi.C10085x;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p558b0.C9697l1;
import p985z1.C25643A;
import p985z1.C25658P;
import p985z1.C25659Q;
import p985z1.C25665X;
import p985z1.C25666Y;
import p985z1.C25672c;
import p985z1.C25688s;
import p985z1.C25689t;

/* JADX INFO: renamed from: o0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20935e {

    /* JADX INFO: renamed from: a */
    public C25672c f67988a;

    /* JADX INFO: renamed from: b */
    public AbstractC0751f.a f67989b;

    /* JADX INFO: renamed from: c */
    public int f67990c;

    /* JADX INFO: renamed from: d */
    public boolean f67991d;

    /* JADX INFO: renamed from: e */
    public int f67992e;

    /* JADX INFO: renamed from: f */
    public int f67993f;

    /* JADX INFO: renamed from: g */
    public List<C25672c.d<C25643A>> f67994g;

    /* JADX INFO: renamed from: h */
    public C20933c f67995h;

    /* JADX INFO: renamed from: j */
    public InterfaceC4289c f67997j;

    /* JADX INFO: renamed from: k */
    public C25665X f67998k;

    /* JADX INFO: renamed from: l */
    public C25689t f67999l;

    /* JADX INFO: renamed from: m */
    public EnumC4300n f68000m;

    /* JADX INFO: renamed from: n */
    public C25659Q f68001n;

    /* JADX INFO: renamed from: q */
    public long f68004q;

    /* JADX INFO: renamed from: i */
    public long f67996i = C20931a.f67976a;

    /* JADX INFO: renamed from: o */
    public int f68002o = -1;

    /* JADX INFO: renamed from: p */
    public int f68003p = -1;

    public C20935e(C25672c c25672c, C25665X c25665x, AbstractC0751f.a aVar, int i10, boolean z10, int i11, int i12, List list) {
        this.f67988a = c25672c;
        this.f67989b = aVar;
        this.f67990c = i10;
        this.f67991d = z10;
        this.f67992e = i11;
        this.f67993f = i12;
        this.f67994g = list;
        this.f67998k = c25665x;
    }

    /* JADX INFO: renamed from: a */
    public final int m27522a(int i10, EnumC4300n enumC4300n) {
        int i11 = this.f68002o;
        int i12 = this.f68003p;
        if (i10 == i11 && i11 != -1) {
            return i12;
        }
        long jM6459a = C4288b.m6459a(0, i10, 0, Log.LOG_LEVEL_OFF);
        if (this.f67993f > 1) {
            C20933c c20933c = this.f67995h;
            C25665X c25665x = this.f67998k;
            InterfaceC4289c interfaceC4289c = this.f67997j;
            C19981l.m26522d(interfaceC4289c);
            C20933c c20933cM27521a = C20933c.a.m27521a(c20933c, enumC4300n, c25665x, interfaceC4289c, this.f67989b);
            this.f67995h = c20933cM27521a;
            jM6459a = c20933cM27521a.m27520a(this.f67993f, jM6459a);
        }
        int iM14029a = C9697l1.m14029a(m27523b(jM6459a, enumC4300n).f88319e);
        int iM6454i = C4287a.m6454i(jM6459a);
        if (iM14029a < iM6454i) {
            iM14029a = iM6454i;
        }
        this.f68002o = i10;
        this.f68003p = iM14029a;
        return iM14029a;
    }

    /* JADX INFO: renamed from: b */
    public final C25688s m27523b(long j10, EnumC4300n enumC4300n) {
        C25689t c25689tM27526e = m27526e(enumC4300n);
        long jM27519a = C20932b.m27519a(c25689tM27526e.mo3107b(), this.f67990c, j10, this.f67991d);
        boolean z10 = this.f67991d;
        int i10 = this.f67990c;
        int i11 = this.f67992e;
        return new C25688s(c25689tM27526e, jM27519a, ((z10 || !(i10 == 2 || i10 == 4 || i10 == 5)) && i11 >= 1) ? i11 : 1, i10);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m27524c(long j10, EnumC4300n enumC4300n) {
        this.f68004q = (this.f68004q << 2) | 3;
        if (this.f67993f > 1) {
            C20933c c20933c = this.f67995h;
            C25665X c25665x = this.f67998k;
            InterfaceC4289c interfaceC4289c = this.f67997j;
            C19981l.m26522d(interfaceC4289c);
            C20933c c20933cM27521a = C20933c.a.m27521a(c20933c, enumC4300n, c25665x, interfaceC4289c, this.f67989b);
            this.f67995h = c20933cM27521a;
            j10 = c20933cM27521a.m27520a(this.f67993f, j10);
        }
        C25659Q c25659q = this.f68001n;
        if (c25659q != null) {
            C25688s c25688s = c25659q.f88232b;
            if (!c25688s.f88315a.mo3106a()) {
                C25658P c25658p = c25659q.f88231a;
                if (enumC4300n == c25658p.f88228h) {
                    long j11 = c25658p.f88230j;
                    if (C4287a.m6447b(j10, j11) || (C4287a.m6453h(j10) == C4287a.m6453h(j11) && C4287a.m6455j(j10) == C4287a.m6455j(j11) && C4287a.m6452g(j10) >= c25688s.f88319e && !c25688s.f88317c)) {
                        C25659Q c25659q2 = this.f68001n;
                        C19981l.m26522d(c25659q2);
                        if (C4287a.m6447b(j10, c25659q2.f88231a.f88230j)) {
                            return false;
                        }
                        C25659Q c25659q3 = this.f68001n;
                        C19981l.m26522d(c25659q3);
                        this.f68001n = m27527f(enumC4300n, j10, c25659q3.f88232b);
                        return true;
                    }
                }
            }
        }
        this.f68001n = m27527f(enumC4300n, j10, m27523b(j10, enumC4300n));
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m27525d(InterfaceC4289c interfaceC4289c) {
        long jM27517a;
        InterfaceC4289c interfaceC4289c2 = this.f67997j;
        if (interfaceC4289c != null) {
            int i10 = C20931a.f67977b;
            jM27517a = C20931a.m27517a(interfaceC4289c.getDensity(), interfaceC4289c.mo6325y1());
        } else {
            jM27517a = C20931a.f67976a;
        }
        if (interfaceC4289c2 == null) {
            this.f67997j = interfaceC4289c;
            this.f67996i = jM27517a;
        } else if (interfaceC4289c == null || this.f67996i != jM27517a) {
            this.f67997j = interfaceC4289c;
            this.f67996i = jM27517a;
            this.f68004q = (this.f68004q << 2) | 1;
            this.f67999l = null;
            this.f68001n = null;
            this.f68003p = -1;
            this.f68002o = -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public final C25689t m27526e(EnumC4300n enumC4300n) {
        C25689t c25689t = this.f67999l;
        if (c25689t == null || enumC4300n != this.f68000m || c25689t.mo3106a()) {
            this.f68000m = enumC4300n;
            C25672c c25672c = this.f67988a;
            C25665X c25665xM31999a = C25666Y.m31999a(this.f67998k, enumC4300n);
            InterfaceC4289c interfaceC4289c = this.f67997j;
            C19981l.m26522d(interfaceC4289c);
            AbstractC0751f.a aVar = this.f67989b;
            List list = this.f67994g;
            if (list == null) {
                list = C10085x.f36819a;
            }
            c25689t = new C25689t(c25672c, c25665xM31999a, list, interfaceC4289c, aVar);
        }
        this.f67999l = c25689t;
        return c25689t;
    }

    /* JADX INFO: renamed from: f */
    public final C25659Q m27527f(EnumC4300n enumC4300n, long j10, C25688s c25688s) {
        float fMin = Math.min(c25688s.f88315a.mo3107b(), c25688s.f88318d);
        C25672c c25672c = this.f67988a;
        C25665X c25665x = this.f67998k;
        List list = this.f67994g;
        if (list == null) {
            list = C10085x.f36819a;
        }
        int i10 = this.f67992e;
        boolean z10 = this.f67991d;
        int i11 = this.f67990c;
        InterfaceC4289c interfaceC4289c = this.f67997j;
        C19981l.m26522d(interfaceC4289c);
        return new C25659Q(new C25658P(c25672c, c25665x, list, i10, z10, i11, interfaceC4289c, enumC4300n, this.f67989b, j10), c25688s, C4288b.m6462d(j10, (((long) C9697l1.m14029a(fMin)) << 32) | (((long) C9697l1.m14029a(c25688s.f88319e)) & 4294967295L)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MultiParagraphLayoutCache(textLayoutResult=");
        sb2.append(this.f68001n != null ? "<TextLayoutResult>" : "null");
        sb2.append(", lastDensity=");
        sb2.append((Object) C20931a.m27518b(this.f67996i));
        sb2.append(", history=");
        sb2.append(this.f68004q);
        sb2.append(", constraints=");
        C25659Q c25659q = this.f68001n;
        sb2.append(c25659q != null ? new C4287a(c25659q.f88231a.f88230j) : "null");
        sb2.append(')');
        return sb2.toString();
    }
}
