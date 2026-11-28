package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w0 f7176c = new w0(0, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7178b;

    public w0(int i10, boolean z10) {
        this.f7177a = i10;
        this.f7178b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w0.class == obj.getClass()) {
            w0 w0Var = (w0) obj;
            if (this.f7177a == w0Var.f7177a && this.f7178b == w0Var.f7178b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f7177a << 1) + (this.f7178b ? 1 : 0);
    }
}
