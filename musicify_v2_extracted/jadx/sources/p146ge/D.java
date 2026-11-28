package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58725a;

    public D(int i10) {
        this.f58725a = i10;
    }

    public final boolean a(int i10) {
        return (this.f58725a & i10) == i10;
    }

    public final boolean b() {
        return !(!a(32) || a(64) || a(128)) || a(64);
    }

    public final boolean c() {
        return b() || a(128);
    }
}
