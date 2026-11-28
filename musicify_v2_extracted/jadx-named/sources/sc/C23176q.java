package sc;

import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p118F9.C1362h;
import p438V0.C7017y;
import p568bc.C9923h;

/* JADX INFO: renamed from: sc.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23176q {

    /* JADX INFO: renamed from: f */
    public static final C23176q f77375f;

    /* JADX INFO: renamed from: a */
    public final long f77376a;

    /* JADX INFO: renamed from: b */
    public final long f77377b;

    /* JADX INFO: renamed from: c */
    public final long f77378c;

    /* JADX INFO: renamed from: d */
    public final C7017y f77379d;

    /* JADX INFO: renamed from: e */
    public final C7017y f77380e;

    static {
        long j10 = C9923h.f36345t0;
        f77375f = new C23176q(j10, C9923h.f36349v0, j10, null, null);
    }

    public C23176q(long j10, long j11, long j12, C7017y c7017y, C7017y c7017y2) {
        this.f77376a = j10;
        this.f77377b = j11;
        this.f77378c = j12;
        this.f77379d = c7017y;
        this.f77380e = c7017y2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23176q)) {
            return false;
        }
        C23176q c23176q = (C23176q) obj;
        return C7017y.m9470c(this.f77376a, c23176q.f77376a) && C7017y.m9470c(this.f77377b, c23176q.f77377b) && C7017y.m9470c(this.f77378c, c23176q.f77378c) && C19981l.m26521c(this.f77379d, c23176q.f77379d) && C19981l.m26521c(this.f77380e, c23176q.f77380e);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        int iM2292b = C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f77376a) * 31, 31, this.f77377b), 31, this.f77378c);
        C7017y c7017y = this.f77379d;
        int iHashCode = (iM2292b + (c7017y == null ? 0 : Long.hashCode(c7017y.f23614a))) * 31;
        C7017y c7017y2 = this.f77380e;
        return iHashCode + (c7017y2 != null ? Long.hashCode(c7017y2.f23614a) : 0);
    }

    public final String toString() {
        String strM9476i = C7017y.m9476i(this.f77376a);
        String strM9476i2 = C7017y.m9476i(this.f77377b);
        String strM9476i3 = C7017y.m9476i(this.f77378c);
        StringBuilder sbM226b = C0087m.m226b("WidgetPreviewColors(primaryText=", strM9476i, ", secondaryText=", strM9476i2, ", accent=");
        sbM226b.append(strM9476i3);
        sbM226b.append(", background=");
        sbM226b.append(this.f77379d);
        sbM226b.append(", shield=");
        sbM226b.append(this.f77380e);
        sbM226b.append(")");
        return sbM226b.toString();
    }
}
