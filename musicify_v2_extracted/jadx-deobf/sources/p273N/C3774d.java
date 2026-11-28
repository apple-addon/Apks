package p273N;

import p118F9.C1362h;
import p134G4.C1521c;
import p438V0.C7017y;

/* JADX INFO: renamed from: N.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3774d {

    /* JADX INFO: renamed from: a */
    public final long f12748a;

    /* JADX INFO: renamed from: b */
    public final long f12749b;

    /* JADX INFO: renamed from: c */
    public final long f12750c;

    /* JADX INFO: renamed from: d */
    public final long f12751d;

    /* JADX INFO: renamed from: e */
    public final long f12752e;

    public C3774d(long j10, long j11, long j12, long j13, long j14) {
        this.f12748a = j10;
        this.f12749b = j11;
        this.f12750c = j12;
        this.f12751d = j13;
        this.f12752e = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3774d)) {
            return false;
        }
        C3774d c3774d = (C3774d) obj;
        return C7017y.m9470c(this.f12748a, c3774d.f12748a) && C7017y.m9470c(this.f12749b, c3774d.f12749b) && C7017y.m9470c(this.f12750c, c3774d.f12750c) && C7017y.m9470c(this.f12751d, c3774d.f12751d) && C7017y.m9470c(this.f12752e, c3774d.f12752e);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f12752e) + C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f12748a) * 31, 31, this.f12749b), 31, this.f12750c), 31, this.f12751d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ContextMenuColors(backgroundColor=");
        C1521c.m2626f(this.f12748a, ", textColor=", sb2);
        C1521c.m2626f(this.f12749b, ", iconColor=", sb2);
        C1521c.m2626f(this.f12750c, ", disabledTextColor=", sb2);
        C1521c.m2626f(this.f12751d, ", disabledIconColor=", sb2);
        sb2.append((Object) C7017y.m9476i(this.f12752e));
        sb2.append(')');
        return sb2.toString();
    }
}
