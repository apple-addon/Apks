package Z2;

import java.util.Map;

/* JADX INFO: renamed from: Z2.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2788x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<Integer, Map<l1, Integer>> f27926c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2788x0() {
        int i10 = 0;
        this(i10, i10, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2788x0)) {
            return false;
        }
        C2788x0 c2788x0 = (C2788x0) obj;
        return this.f27924a == c2788x0.f27924a && this.f27925b == c2788x0.f27925b && kotlin.jvm.internal.l.c(this.f27926c, c2788x0.f27926c);
    }

    public final int hashCode() {
        return this.f27926c.hashCode() + I.W.a(this.f27925b, Integer.hashCode(this.f27924a) * 31, 31);
    }

    public final String toString() {
        return "InsertedViewInfo(mainViewId=" + this.f27924a + ", complexViewId=" + this.f27925b + ", children=" + this.f27926c + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2788x0(int i10, int i11, Map<Integer, ? extends Map<l1, Integer>> map) {
        this.f27924a = i10;
        this.f27925b = i11;
        this.f27926c = map;
    }

    public /* synthetic */ C2788x0(int i10, int i11, Map map, int i12) {
        this((i12 & 1) != 0 ? -1 : i10, (i12 & 2) != 0 ? -1 : i11, (i12 & 4) != 0 ? p042bi.y.f36259a : map);
    }
}
