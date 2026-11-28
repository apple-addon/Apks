package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f18701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F f18703c;

    public X0() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X0)) {
            return false;
        }
        X0 x10 = (X0) obj;
        return Float.compare(this.f18701a, x10.f18701a) == 0 && this.f18702b == x10.f18702b && kotlin.jvm.internal.l.c(this.f18703c, x10.f18703c);
    }

    public final int hashCode() {
        int iB = F9.j.b(Float.hashCode(this.f18701a) * 31, 31, this.f18702b);
        F f10 = this.f18703c;
        return (iB + (f10 == null ? 0 : f10.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f18701a + ", fill=" + this.f18702b + ", crossAxisAlignment=" + this.f18703c + ", flowLayoutData=null)";
    }

    public X0(int i10) {
        this.f18701a = 0.0f;
        this.f18702b = true;
        this.f18703c = null;
    }
}
