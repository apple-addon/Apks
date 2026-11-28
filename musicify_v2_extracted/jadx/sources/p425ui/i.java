package p425ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends g implements c<Long> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f76991d = new i(1, 0);

    @Override // p425ui.c
    public final Comparable e() {
        return Long.valueOf(this.f76984a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        if (isEmpty() && ((i) obj).isEmpty()) {
            return true;
        }
        i iVar = (i) obj;
        if (this.f76984a == iVar.f76984a) {
            return this.f76985b == iVar.f76985b;
        }
        return false;
    }

    @Override // p425ui.c
    public final Comparable f() {
        return Long.valueOf(this.f76985b);
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j10 = this.f76984a;
        long j11 = ((long) 31) * (j10 ^ (j10 >>> 32));
        long j12 = this.f76985b;
        return (int) (j11 + (j12 ^ (j12 >>> 32)));
    }

    @Override // p425ui.c
    public final boolean isEmpty() {
        return this.f76984a > this.f76985b;
    }

    public final String toString() {
        return this.f76984a + ".." + this.f76985b;
    }
}
