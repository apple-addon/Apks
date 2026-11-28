package p985z1;

import be.C9955C;
import bi.C10085x;
import com.google.android.exoplayer2.util.Log;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p108F.C1228w;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p902ui.C23539j;

/* JADX INFO: renamed from: z1.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25661T {

    /* JADX INFO: renamed from: a */
    public final AbstractC0751f.a f88241a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4289c f88242b;

    /* JADX INFO: renamed from: c */
    public final EnumC4300n f88243c;

    /* JADX INFO: renamed from: d */
    public final C9955C f88244d;

    public C25661T(AbstractC0751f.a aVar, InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n, int i10) {
        this.f88241a = aVar;
        this.f88242b = interfaceC4289c;
        this.f88243c = enumC4300n;
        this.f88244d = i10 > 0 ? new C9955C(i10) : null;
    }

    /* JADX INFO: renamed from: a */
    public static C25659Q m31981a(C25661T c25661t, String str, C25665X c25665x, int i10, long j10, int i11) {
        int i12 = (i11 & 4) != 0 ? 1 : 2;
        boolean z10 = (i11 & 8) != 0;
        int i13 = (i11 & 16) != 0 ? Integer.MAX_VALUE : i10;
        long jM6460b = (i11 & 32) != 0 ? C4288b.m6460b(0, 0, 15) : j10;
        EnumC4300n enumC4300n = c25661t.f88243c;
        InterfaceC4289c interfaceC4289c = c25661t.f88242b;
        AbstractC0751f.a aVar = c25661t.f88241a;
        c25661t.getClass();
        return m31982b(c25661t, new C25672c(str), c25665x, i12, z10, i13, jM6460b, enumC4300n, interfaceC4289c, aVar, 32);
    }

    /* JADX INFO: renamed from: b */
    public static C25659Q m31982b(C25661T c25661t, C25672c c25672c, C25665X c25665x, int i10, boolean z10, int i11, long j10, EnumC4300n enumC4300n, InterfaceC4289c interfaceC4289c, AbstractC0751f.a aVar, int i12) {
        C25659Q c25659q;
        int i13 = 1;
        int i14 = (i12 & 4) != 0 ? 1 : i10;
        C10085x c10085x = C10085x.f36819a;
        c25661t.getClass();
        C25658P c25658p = new C25658P(c25672c, c25665x, c10085x, i11, z10, i14, interfaceC4289c, enumC4300n, aVar, j10);
        C25659Q c25659q2 = null;
        C9955C c9955c = c25661t.f88244d;
        if (c9955c != null) {
            C25680k c25680k = new C25680k(c25658p);
            C1228w c1228w = (C1228w) c9955c.f36455a;
            if (c1228w != null) {
                c25659q = (C25659Q) c1228w.m2135c(c25680k);
            } else if (C19981l.m26521c((C25680k) c9955c.f36456b, c25680k)) {
                c25659q = (C25659Q) c9955c.f36457c;
            }
            if (c25659q != null && !c25659q.f88232b.f88315a.mo3106a()) {
                c25659q2 = c25659q;
            }
        }
        if (c25659q2 != null) {
            C25688s c25688s = c25659q2.f88232b;
            return new C25659Q(c25658p, c25688s, C4288b.m6462d(j10, (((long) ((int) Math.ceil(c25688s.f88319e))) & 4294967295L) | (((long) ((int) Math.ceil(c25688s.f88318d))) << 32)));
        }
        C25689t c25689t = new C25689t(c25672c, C25666Y.m31999a(c25665x, enumC4300n), c10085x, interfaceC4289c, aVar);
        int iM6455j = C4287a.m6455j(j10);
        int iM6453h = ((z10 || i14 == 2 || i14 == 4 || i14 == 5) && C4287a.m6449d(j10)) ? C4287a.m6453h(j10) : Log.LOG_LEVEL_OFF;
        if (z10 || (i14 != 2 && i14 != 4 && i14 != 5)) {
            i13 = i11;
        }
        if (iM6455j != iM6453h) {
            iM6453h = C23539j.m29860h((int) Math.ceil(c25689t.mo3107b()), iM6455j, iM6453h);
        }
        C25688s c25688s2 = new C25688s(c25689t, C4287a.a.m6458b(0, iM6453h, 0, C4287a.m6452g(j10)), i13, i14);
        C25659Q c25659q3 = new C25659Q(c25658p, c25688s2, C4288b.m6462d(j10, (((long) ((int) Math.ceil(c25688s2.f88319e))) & 4294967295L) | (((long) ((int) Math.ceil(c25688s2.f88318d))) << 32)));
        if (c9955c != null) {
            C1228w c1228w2 = (C1228w) c9955c.f36455a;
            if (c1228w2 != null) {
                c1228w2.m2136d(new C25680k(c25658p), c25659q3);
                return c25659q3;
            }
            c9955c.f36456b = new C25680k(c25658p);
            c9955c.f36457c = c25659q3;
        }
        return c25659q3;
    }
}
