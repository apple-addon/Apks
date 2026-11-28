package p520Z2;

import bi.C10086y;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p170I.C2084W;

/* JADX INFO: renamed from: Z2.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8166x0 {

    /* JADX INFO: renamed from: a */
    public final int f28319a;

    /* JADX INFO: renamed from: b */
    public final int f28320b;

    /* JADX INFO: renamed from: c */
    public final Map<Integer, Map<C8135l1, Integer>> f28321c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C8166x0() {
        int i10 = 0;
        this(i10, i10, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8166x0)) {
            return false;
        }
        C8166x0 c8166x0 = (C8166x0) obj;
        return this.f28319a == c8166x0.f28319a && this.f28320b == c8166x0.f28320b && C19981l.m26521c(this.f28321c, c8166x0.f28321c);
    }

    public final int hashCode() {
        return this.f28321c.hashCode() + C2084W.m3470a(this.f28320b, Integer.hashCode(this.f28319a) * 31, 31);
    }

    public final String toString() {
        return "InsertedViewInfo(mainViewId=" + this.f28319a + ", complexViewId=" + this.f28320b + ", children=" + this.f28321c + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8166x0(int i10, int i11, Map<Integer, ? extends Map<C8135l1, Integer>> map) {
        this.f28319a = i10;
        this.f28320b = i11;
        this.f28321c = map;
    }

    public /* synthetic */ C8166x0(int i10, int i11, Map map, int i12) {
        this((i12 & 1) != 0 ? -1 : i10, (i12 & 2) != 0 ? -1 : i11, (i12 & 4) != 0 ? C10086y.f36820a : map);
    }
}
