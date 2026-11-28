package p651g3;

import bi.C10083v;
import bi.C10085x;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p195J3.C2519q;
import p295O1.C4292f;

/* JADX INFO: renamed from: g3.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18659s {

    /* JADX INFO: renamed from: a */
    public final float f60137a;

    /* JADX INFO: renamed from: b */
    public final List<Integer> f60138b;

    static {
        new C18659s(0.0f, 3);
    }

    public C18659s() {
        throw null;
    }

    public C18659s(float f10, List list) {
        this.f60137a = f10;
        this.f60138b = list;
    }

    /* JADX INFO: renamed from: a */
    public final C18659s m24785a(C18659s c18659s) {
        return new C18659s(this.f60137a + c18659s.f60137a, C10083v.m14465u0(c18659s.f60138b, this.f60138b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18659s)) {
            return false;
        }
        C18659s c18659s = (C18659s) obj;
        return C4292f.m6472e(this.f60137a, c18659s.f60137a) && C19981l.m26521c(this.f60138b, c18659s.f60138b);
    }

    public final int hashCode() {
        return this.f60138b.hashCode() + (Float.hashCode(this.f60137a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PaddingDimension(dp=");
        C2519q.m4022e(this.f60137a, ", resourceIds=", sb2);
        sb2.append(this.f60138b);
        sb2.append(')');
        return sb2.toString();
    }

    public C18659s(float f10, int i10) {
        this((i10 & 1) != 0 ? 0 : f10, C10085x.f36819a);
    }
}
