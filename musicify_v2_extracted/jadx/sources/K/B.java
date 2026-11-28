package K;

import V0.C2536b;
import V0.C2541g;
import V0.C2545k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2541g f9426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2536b f9427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public X0.a f9428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C2545k f9429d;

    public B() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return kotlin.jvm.internal.l.c(this.f9426a, b10.f9426a) && kotlin.jvm.internal.l.c(this.f9427b, b10.f9427b) && kotlin.jvm.internal.l.c(this.f9428c, b10.f9428c) && kotlin.jvm.internal.l.c(this.f9429d, b10.f9429d);
    }

    public final int hashCode() {
        C2541g c2541g = this.f9426a;
        int iHashCode = (c2541g == null ? 0 : c2541g.hashCode()) * 31;
        C2536b c2536b = this.f9427b;
        int iHashCode2 = (iHashCode + (c2536b == null ? 0 : c2536b.hashCode())) * 31;
        X0.a aVar = this.f9428c;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        C2545k c2545k = this.f9429d;
        return iHashCode3 + (c2545k != null ? c2545k.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f9426a + ", canvas=" + this.f9427b + ", canvasDrawScope=" + this.f9428c + ", borderPath=" + this.f9429d + ')';
    }

    public B(int i10) {
        this.f9426a = null;
        this.f9427b = null;
        this.f9428c = null;
        this.f9429d = null;
    }
}
