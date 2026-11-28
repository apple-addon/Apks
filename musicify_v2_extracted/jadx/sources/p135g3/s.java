package p135g3;

import J3.C1358q;
import O1.f;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.v;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f58582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Integer> f58583b;

    static {
        new s(0.0f, 3);
    }

    public s() {
        throw null;
    }

    public s(float f10, List list) {
        this.f58582a = f10;
        this.f58583b = list;
    }

    public final s a(s sVar) {
        return new s(this.f58582a + sVar.f58582a, v.u0(sVar.f58583b, this.f58583b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return f.e(this.f58582a, sVar.f58582a) && l.c(this.f58583b, sVar.f58583b);
    }

    public final int hashCode() {
        return this.f58583b.hashCode() + (Float.hashCode(this.f58582a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PaddingDimension(dp=");
        C1358q.e(this.f58582a, ", resourceIds=", sb2);
        sb2.append(this.f58583b);
        sb2.append(')');
        return sb2.toString();
    }

    public s(float f10, int i10) {
        this((i10 & 1) != 0 ? 0 : f10, x.f36258a);
    }
}
