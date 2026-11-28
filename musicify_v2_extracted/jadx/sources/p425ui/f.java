package p425ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends d implements c<Integer> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f76983d = new f(1, 0, 1);

    @Override // p425ui.c
    public final Comparable e() {
        return Integer.valueOf(this.f76976a);
    }

    @Override // p425ui.d
    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (isEmpty() && ((f) obj).isEmpty()) {
            return true;
        }
        f fVar = (f) obj;
        if (this.f76976a == fVar.f76976a) {
            return this.f76977b == fVar.f76977b;
        }
        return false;
    }

    @Override // p425ui.c
    public final Comparable f() {
        return Integer.valueOf(this.f76977b);
    }

    public final boolean g(int i10) {
        return this.f76976a <= i10 && i10 <= this.f76977b;
    }

    @Override // p425ui.d
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f76976a * 31) + this.f76977b;
    }

    @Override // p425ui.d, p425ui.c
    public final boolean isEmpty() {
        return this.f76976a > this.f76977b;
    }

    @Override // p425ui.d
    public final String toString() {
        return this.f76976a + ".." + this.f76977b;
    }
}
