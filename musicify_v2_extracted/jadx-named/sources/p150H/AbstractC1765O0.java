package p150H;

import bi.C10056H;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: H.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1765O0 {

    /* JADX INFO: renamed from: a */
    public static final C1767P0 f5725a = new C1767P0(new C1804f1((C1769Q0) null, (C1795c1) null, (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 127));

    /* JADX INFO: renamed from: b */
    public static final C1767P0 f5726b = new C1767P0(new C1804f1((C1769Q0) null, (C1795c1) null, (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 95));

    /* JADX INFO: renamed from: a */
    public abstract C1804f1 mo2992a();

    /* JADX INFO: renamed from: b */
    public final C1767P0 m2993b(AbstractC1765O0 abstractC1765O0) {
        C1769Q0 c1769q0 = abstractC1765O0.mo2992a().f5838a;
        if (c1769q0 == null) {
            c1769q0 = mo2992a().f5838a;
        }
        C1795c1 c1795c1 = abstractC1765O0.mo2992a().f5839b;
        if (c1795c1 == null) {
            c1795c1 = mo2992a().f5839b;
        }
        C1781X c1781x = abstractC1765O0.mo2992a().f5840c;
        if (c1781x == null) {
            c1781x = mo2992a().f5840c;
        }
        C1778V0 c1778v0 = abstractC1765O0.mo2992a().f5841d;
        if (c1778v0 == null) {
            c1778v0 = mo2992a().f5841d;
        }
        abstractC1765O0.mo2992a().getClass();
        mo2992a().getClass();
        return new C1767P0(new C1804f1(c1769q0, c1795c1, c1781x, c1778v0, abstractC1765O0.mo2992a().f5842e || mo2992a().f5842e, C10056H.m14327v(mo2992a().f5843f, abstractC1765O0.mo2992a().f5843f)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC1765O0) && C19981l.m26521c(((AbstractC1765O0) obj).mo2992a(), mo2992a());
    }

    public final int hashCode() {
        return mo2992a().hashCode();
    }

    public final String toString() {
        if (equals(f5725a)) {
            return "ExitTransition.None";
        }
        if (equals(f5726b)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        C1804f1 c1804f1Mo2992a = mo2992a();
        StringBuilder sb2 = new StringBuilder("ExitTransition: \nFade - ");
        C1769Q0 c1769q0 = c1804f1Mo2992a.f5838a;
        sb2.append(c1769q0 != null ? c1769q0.toString() : null);
        sb2.append(",\nSlide - ");
        C1795c1 c1795c1 = c1804f1Mo2992a.f5839b;
        sb2.append(c1795c1 != null ? c1795c1.toString() : null);
        sb2.append(",\nShrink - ");
        C1781X c1781x = c1804f1Mo2992a.f5840c;
        sb2.append(c1781x != null ? c1781x.toString() : null);
        sb2.append(",\nScale - ");
        C1778V0 c1778v0 = c1804f1Mo2992a.f5841d;
        sb2.append(c1778v0 != null ? c1778v0.toString() : null);
        sb2.append(",\nKeepUntilTransitionsFinished - ");
        sb2.append(c1804f1Mo2992a.f5842e);
        return sb2.toString();
    }
}
