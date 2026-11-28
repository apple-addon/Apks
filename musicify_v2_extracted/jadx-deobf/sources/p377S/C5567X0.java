package p377S;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: renamed from: S.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5567X0 {

    /* JADX INFO: renamed from: a */
    public float f18942a;

    /* JADX INFO: renamed from: b */
    public boolean f18943b;

    /* JADX INFO: renamed from: c */
    public AbstractC5527F f18944c;

    public C5567X0() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5567X0)) {
            return false;
        }
        C5567X0 c5567x0 = (C5567X0) obj;
        return Float.compare(this.f18942a, c5567x0.f18942a) == 0 && this.f18943b == c5567x0.f18943b && C19981l.m26521c(this.f18944c, c5567x0.f18944c);
    }

    public final int hashCode() {
        int iM2296b = C1364j.m2296b(Float.hashCode(this.f18942a) * 31, 31, this.f18943b);
        AbstractC5527F abstractC5527F = this.f18944c;
        return (iM2296b + (abstractC5527F == null ? 0 : abstractC5527F.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f18942a + ", fill=" + this.f18943b + ", crossAxisAlignment=" + this.f18944c + ", flowLayoutData=null)";
    }

    public C5567X0(int i10) {
        this.f18942a = 0.0f;
        this.f18943b = true;
        this.f18944c = null;
    }
}
