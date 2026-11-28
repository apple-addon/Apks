package p150H;

import bi.C10086y;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: renamed from: H.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1804f1 {

    /* JADX INFO: renamed from: a */
    public final C1769Q0 f5838a;

    /* JADX INFO: renamed from: b */
    public final C1795c1 f5839b;

    /* JADX INFO: renamed from: c */
    public final C1781X f5840c;

    /* JADX INFO: renamed from: d */
    public final C1778V0 f5841d;

    /* JADX INFO: renamed from: e */
    public final boolean f5842e;

    /* JADX INFO: renamed from: f */
    public final Map<Object, Object> f5843f;

    public C1804f1() {
        this((C1769Q0) null, (C1795c1) null, (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 127);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1804f1)) {
            return false;
        }
        C1804f1 c1804f1 = (C1804f1) obj;
        return C19981l.m26521c(this.f5838a, c1804f1.f5838a) && C19981l.m26521c(this.f5839b, c1804f1.f5839b) && C19981l.m26521c(this.f5840c, c1804f1.f5840c) && C19981l.m26521c(this.f5841d, c1804f1.f5841d) && this.f5842e == c1804f1.f5842e && C19981l.m26521c(this.f5843f, c1804f1.f5843f);
    }

    public final int hashCode() {
        C1769Q0 c1769q0 = this.f5838a;
        int iHashCode = (c1769q0 == null ? 0 : c1769q0.hashCode()) * 31;
        C1795c1 c1795c1 = this.f5839b;
        int iHashCode2 = (iHashCode + (c1795c1 == null ? 0 : c1795c1.hashCode())) * 31;
        C1781X c1781x = this.f5840c;
        int iHashCode3 = (iHashCode2 + (c1781x == null ? 0 : c1781x.hashCode())) * 31;
        C1778V0 c1778v0 = this.f5841d;
        return this.f5843f.hashCode() + C1364j.m2296b((iHashCode3 + (c1778v0 != null ? c1778v0.hashCode() : 0)) * 961, 31, this.f5842e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f5838a + ", slide=" + this.f5839b + ", changeSize=" + this.f5840c + ", scale=" + this.f5841d + ", veil=null, hold=" + this.f5842e + ", effectsMap=" + this.f5843f + ')';
    }

    public C1804f1(C1769Q0 c1769q0, C1795c1 c1795c1, C1781X c1781x, C1778V0 c1778v0, boolean z10, Map map) {
        this.f5838a = c1769q0;
        this.f5839b = c1795c1;
        this.f5840c = c1781x;
        this.f5841d = c1778v0;
        this.f5842e = z10;
        this.f5843f = map;
    }

    public /* synthetic */ C1804f1(C1769Q0 c1769q0, C1795c1 c1795c1, C1781X c1781x, C1778V0 c1778v0, LinkedHashMap linkedHashMap, int i10) {
        this((i10 & 1) != 0 ? null : c1769q0, (i10 & 2) != 0 ? null : c1795c1, (i10 & 4) != 0 ? null : c1781x, (i10 & 8) != 0 ? null : c1778v0, (i10 & 32) == 0, (i10 & 64) != 0 ? C10086y.f36820a : linkedHashMap);
    }
}
