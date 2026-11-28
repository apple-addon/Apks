package p985z1;

import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p118F9.C1362h;
import p118F9.C1363i;
import p118F9.C1364j;
import p131G1.C1483c;
import p170I.C2084W;
import p214K1.C3069a;
import p214K1.C3080l;
import p295O1.C4287a;
import p295O1.C4302p;
import p295O1.C4304r;
import p438V0.C7017y;

/* JADX INFO: renamed from: z1.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25680k {

    /* JADX INFO: renamed from: a */
    public final C25658P f88297a;

    public C25680k(C25658P c25658p) {
        this.f88297a = c25658p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25680k)) {
            return false;
        }
        C25658P c25658p = this.f88297a;
        C25680k c25680k = (C25680k) obj;
        if (!C19981l.m26521c(c25658p.f88221a, c25680k.f88297a.f88221a)) {
            return false;
        }
        C25658P c25658p2 = c25680k.f88297a;
        return c25658p.f88222b.m31997c(c25658p2.f88222b) && C19981l.m26521c(c25658p.f88223c, c25658p2.f88223c) && c25658p.f88224d == c25658p2.f88224d && c25658p.f88225e == c25658p2.f88225e && c25658p.f88226f == c25658p2.f88226f && C19981l.m26521c(c25658p.f88227g, c25658p2.f88227g) && c25658p.f88228h == c25658p2.f88228h && c25658p.f88229i == c25658p2.f88229i && C4287a.m6447b(c25658p.f88230j, c25658p2.f88230j);
    }

    public final int hashCode() {
        C25658P c25658p = this.f88297a;
        int iHashCode = c25658p.f88221a.hashCode() * 31;
        C25665X c25665x = c25658p.f88222b;
        C25654L c25654l = c25665x.f88249a;
        c25654l.getClass();
        C4304r[] c4304rArr = C4302p.f14591b;
        int iHashCode2 = Long.hashCode(c25654l.f88199b) * 31;
        C0761p c0761p = c25654l.f88200c;
        int i10 = (iHashCode2 + (c0761p != null ? c0761p.f2520a : 0)) * 31;
        C0759n c0759n = c25654l.f88201d;
        int iHashCode3 = (i10 + (c0759n != null ? Integer.hashCode(c0759n.f2512a) : 0)) * 31;
        C0760o c0760o = c25654l.f88202e;
        int iHashCode4 = (iHashCode3 + (c0760o != null ? Integer.hashCode(c0760o.f2513a) : 0)) * 31;
        AbstractC0751f abstractC0751f = c25654l.f88203f;
        int iHashCode5 = (iHashCode4 + (abstractC0751f != null ? abstractC0751f.hashCode() : 0)) * 31;
        String str = c25654l.f88204g;
        int iM2292b = C1362h.m2292b((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, c25654l.f88205h);
        C3069a c3069a = c25654l.f88206i;
        int iHashCode6 = (iM2292b + (c3069a != null ? Float.hashCode(c3069a.f9968a) : 0)) * 31;
        C3080l c3080l = c25654l.f88207j;
        int iHashCode7 = (iHashCode6 + (c3080l != null ? c3080l.hashCode() : 0)) * 31;
        C1483c c1483c = c25654l.f88208k;
        int iHashCode8 = (iHashCode7 + (c1483c != null ? c1483c.f4558a.hashCode() : 0)) * 31;
        int i11 = C7017y.f23613j;
        int iM2292b2 = C1362h.m2292b(iHashCode8, 31, c25654l.f88209l);
        C25645C c25645c = c25654l.f88212o;
        int iHashCode9 = (c25665x.f88250b.hashCode() + ((iM2292b2 + (c25645c != null ? c25645c.hashCode() : 0)) * 31)) * 31;
        C25646D c25646d = c25665x.f88251c;
        return Long.hashCode(c25658p.f88230j) + ((c25658p.f88229i.hashCode() + ((c25658p.f88228h.hashCode() + ((c25658p.f88227g.hashCode() + C2084W.m3470a(c25658p.f88226f, C1364j.m2296b((C1363i.m2293d((iHashCode9 + (c25646d != null ? c25646d.hashCode() : 0) + iHashCode) * 31, 31, c25658p.f88223c) + c25658p.f88224d) * 31, 31, c25658p.f88225e), 31)) * 31)) * 31)) * 31);
    }
}
