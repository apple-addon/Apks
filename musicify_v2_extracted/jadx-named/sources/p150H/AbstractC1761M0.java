package p150H;

import bi.C10056H;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: H.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1761M0 {

    /* JADX INFO: renamed from: a */
    public static final C1763N0 f5720a = new C1763N0(new C1804f1((C1769Q0) null, (C1795c1) null, (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 127));

    /* JADX INFO: renamed from: a */
    public abstract C1804f1 mo2990a();

    /* JADX INFO: renamed from: b */
    public final C1763N0 m2991b(AbstractC1761M0 abstractC1761M0) {
        C1769Q0 c1769q0 = abstractC1761M0.mo2990a().f5838a;
        if (c1769q0 == null) {
            c1769q0 = mo2990a().f5838a;
        }
        C1795c1 c1795c1 = abstractC1761M0.mo2990a().f5839b;
        if (c1795c1 == null) {
            c1795c1 = mo2990a().f5839b;
        }
        C1781X c1781x = abstractC1761M0.mo2990a().f5840c;
        if (c1781x == null) {
            c1781x = mo2990a().f5840c;
        }
        C1778V0 c1778v0 = abstractC1761M0.mo2990a().f5841d;
        if (c1778v0 == null) {
            c1778v0 = mo2990a().f5841d;
        }
        abstractC1761M0.mo2990a().getClass();
        mo2990a().getClass();
        return new C1763N0(new C1804f1(c1769q0, c1795c1, c1781x, c1778v0, C10056H.m14327v(mo2990a().f5843f, abstractC1761M0.mo2990a().f5843f), 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC1761M0) && C19981l.m26521c(((AbstractC1761M0) obj).mo2990a(), mo2990a());
    }

    public final int hashCode() {
        return mo2990a().hashCode();
    }

    public final String toString() {
        if (equals(f5720a)) {
            return "EnterTransition.None";
        }
        C1804f1 c1804f1Mo2990a = mo2990a();
        StringBuilder sb2 = new StringBuilder("EnterTransition: \nFade - ");
        C1769Q0 c1769q0 = c1804f1Mo2990a.f5838a;
        sb2.append(c1769q0 != null ? c1769q0.toString() : null);
        sb2.append(",\nSlide - ");
        C1795c1 c1795c1 = c1804f1Mo2990a.f5839b;
        sb2.append(c1795c1 != null ? c1795c1.toString() : null);
        sb2.append(",\nShrink - ");
        C1781X c1781x = c1804f1Mo2990a.f5840c;
        sb2.append(c1781x != null ? c1781x.toString() : null);
        sb2.append(",\nScale - ");
        C1778V0 c1778v0 = c1804f1Mo2990a.f5841d;
        sb2.append(c1778v0 != null ? c1778v0.toString() : null);
        return sb2.toString();
    }
}
