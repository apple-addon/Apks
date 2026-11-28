package p174I3;

/* JADX INFO: renamed from: I3.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2251w0 {

    /* JADX INFO: renamed from: c */
    public static final C2251w0 f7250c = new C2251w0(0, false);

    /* JADX INFO: renamed from: a */
    public final int f7251a;

    /* JADX INFO: renamed from: b */
    public final boolean f7252b;

    public C2251w0(int i10, boolean z10) {
        this.f7251a = i10;
        this.f7252b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2251w0.class == obj.getClass()) {
            C2251w0 c2251w0 = (C2251w0) obj;
            if (this.f7251a == c2251w0.f7251a && this.f7252b == c2251w0.f7252b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f7251a << 1) + (this.f7252b ? 1 : 0);
    }
}
