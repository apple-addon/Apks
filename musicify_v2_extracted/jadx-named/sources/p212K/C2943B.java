package p212K;

import kotlin.jvm.internal.C19981l;
import p438V0.C6982b;
import p438V0.C6992g;
import p438V0.C7000k;
import p478X0.C7564a;

/* JADX INFO: renamed from: K.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2943B {

    /* JADX INFO: renamed from: a */
    public C6992g f9538a;

    /* JADX INFO: renamed from: b */
    public C6982b f9539b;

    /* JADX INFO: renamed from: c */
    public C7564a f9540c;

    /* JADX INFO: renamed from: d */
    public C7000k f9541d;

    public C2943B() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2943B)) {
            return false;
        }
        C2943B c2943b = (C2943B) obj;
        return C19981l.m26521c(this.f9538a, c2943b.f9538a) && C19981l.m26521c(this.f9539b, c2943b.f9539b) && C19981l.m26521c(this.f9540c, c2943b.f9540c) && C19981l.m26521c(this.f9541d, c2943b.f9541d);
    }

    public final int hashCode() {
        C6992g c6992g = this.f9538a;
        int iHashCode = (c6992g == null ? 0 : c6992g.hashCode()) * 31;
        C6982b c6982b = this.f9539b;
        int iHashCode2 = (iHashCode + (c6982b == null ? 0 : c6982b.hashCode())) * 31;
        C7564a c7564a = this.f9540c;
        int iHashCode3 = (iHashCode2 + (c7564a == null ? 0 : c7564a.hashCode())) * 31;
        C7000k c7000k = this.f9541d;
        return iHashCode3 + (c7000k != null ? c7000k.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f9538a + ", canvas=" + this.f9539b + ", canvasDrawScope=" + this.f9540c + ", borderPath=" + this.f9541d + ')';
    }

    public C2943B(int i10) {
        this.f9538a = null;
        this.f9539b = null;
        this.f9540c = null;
        this.f9541d = null;
    }
}
