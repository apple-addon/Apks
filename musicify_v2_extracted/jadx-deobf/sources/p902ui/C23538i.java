package p902ui;

/* JADX INFO: renamed from: ui.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23538i extends C23536g implements InterfaceC23532c<Long> {

    /* JADX INFO: renamed from: d */
    public static final C23538i f78747d = new C23538i(1, 0);

    @Override // p902ui.InterfaceC23532c
    /* JADX INFO: renamed from: e */
    public final Comparable mo29855e() {
        return Long.valueOf(this.f78740a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C23538i)) {
            return false;
        }
        if (isEmpty() && ((C23538i) obj).isEmpty()) {
            return true;
        }
        C23538i c23538i = (C23538i) obj;
        if (this.f78740a == c23538i.f78740a) {
            return this.f78741b == c23538i.f78741b;
        }
        return false;
    }

    @Override // p902ui.InterfaceC23532c
    /* JADX INFO: renamed from: f */
    public final Comparable mo29856f() {
        return Long.valueOf(this.f78741b);
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j10 = this.f78740a;
        long j11 = ((long) 31) * (j10 ^ (j10 >>> 32));
        long j12 = this.f78741b;
        return (int) (j11 + (j12 ^ (j12 >>> 32)));
    }

    @Override // p902ui.InterfaceC23532c
    public final boolean isEmpty() {
        return this.f78740a > this.f78741b;
    }

    public final String toString() {
        return this.f78740a + ".." + this.f78741b;
    }
}
