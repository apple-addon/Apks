package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final L f1641c = new L(-1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1643b;

    static {
        new L(0, 0);
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public L(int i10, int i11) {
        F3.m.n((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0));
        this.f1642a = i10;
        this.f1643b = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof L) {
            L l = (L) obj;
            if (this.f1642a == l.f1642a && this.f1643b == l.f1643b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f1642a;
        int i11 = i10 << 16;
        return this.f1643b ^ ((i10 >>> 16) | i11);
    }

    public final String toString() {
        return this.f1642a + "x" + this.f1643b;
    }
}
