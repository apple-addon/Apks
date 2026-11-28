package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19034e;

    public T(boolean z10, int i10) {
        this((i10 & 1) != 0 ? false : z10, U.Inherit, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        T t9 = (T) obj;
        return this.f19030a == t9.f19030a && this.f19031b == t9.f19031b && this.f19032c == t9.f19032c && this.f19033d == t9.f19033d && this.f19034e == t9.f19034e;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + F9.j.b(F9.j.b(F9.j.b(F9.j.b(this.f19030a * 31, 31, this.f19031b), 31, this.f19032c), 31, this.f19033d), 31, this.f19034e);
    }

    public T(boolean z10, U u9, boolean z11) {
        p506z0.T t9 = C2116k.f19054a;
        int i10 = !z10 ? 262152 : 262144;
        i10 = u9 == U.SecureOn ? i10 | com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ : i10;
        i10 = z11 ? i10 : i10 | 512;
        boolean z12 = u9 == U.Inherit;
        this.f19030a = i10;
        this.f19031b = z12;
        this.f19032c = true;
        this.f19033d = true;
        this.f19034e = true;
    }
}
