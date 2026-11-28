package mh;

import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p170I.C2084W;
import p438V0.AbstractC7014v;
import p438V0.C7009q;
import p438V0.C7017y;

/* JADX INFO: renamed from: mh.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20707z {

    /* JADX INFO: renamed from: d */
    public static final C20707z f67275d = new C20707z(C7017y.f23612i, 3, null);

    /* JADX INFO: renamed from: e */
    public static final int f67276e = 3;

    /* JADX INFO: renamed from: a */
    public final long f67277a;

    /* JADX INFO: renamed from: b */
    public final int f67278b;

    /* JADX INFO: renamed from: c */
    public final AbstractC7014v f67279c;

    public C20707z(long j10, int i10, AbstractC7014v abstractC7014v) {
        this.f67277a = j10;
        this.f67278b = i10;
        this.f67279c = abstractC7014v;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m27266a() {
        return (this.f67277a == 16 && this.f67279c == null) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20707z)) {
            return false;
        }
        C20707z c20707z = (C20707z) obj;
        return C7017y.m9470c(this.f67277a, c20707z.f67277a) && this.f67278b == c20707z.f67278b && C19981l.m26521c(this.f67279c, c20707z.f67279c);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        int iM3470a = C2084W.m3470a(this.f67278b, Long.hashCode(this.f67277a) * 31, 31);
        AbstractC7014v abstractC7014v = this.f67279c;
        return iM3470a + (abstractC7014v == null ? 0 : abstractC7014v.hashCode());
    }

    public final String toString() {
        StringBuilder sbM226b = C0087m.m226b("HazeTint(color=", C7017y.m9476i(this.f67277a), ", blendMode=", C7009q.m9457b(this.f67278b), ", brush=");
        sbM226b.append(this.f67279c);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public C20707z(long j10) {
        this(j10, f67276e, null);
    }
}
