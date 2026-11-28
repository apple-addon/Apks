package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f67491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f67492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f67493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p507z1.Q f67494d;

    public B(int r1, int r2, int r3, p507z1.Q r4) {
            r0 = this;
            r0.<init>()
            r0.f67491a = r1
            r0.f67492b = r2
            r0.f67493c = r3
            r0.f67494d = r4
            return
    }

    public final p0.D.a a(int r4) {
            r3 = this;
            p0.D$a r0 = new p0.D$a
            z1.Q r3 = r3.f67494d
            K1.g r3 = com.apple.android.music.library3.librarypin.p.i(r3, r4)
            r1 = 1
            r0.<init>(r3, r4, r1)
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SelectionInfo(id=1, range=("
            r0.<init>(r1)
            int r1 = r4.f67491a
            r0.append(r1)
            r2 = 45
            r0.append(r2)
            z1.Q r3 = r4.f67494d
            K1.g r1 = com.apple.android.music.library3.librarypin.p.i(r3, r1)
            r0.append(r1)
            r1 = 44
            r0.append(r1)
            int r1 = r4.f67492b
            r0.append(r1)
            r0.append(r2)
            K1.g r1 = com.apple.android.music.library3.librarypin.p.i(r3, r1)
            r0.append(r1)
            java.lang.String r1 = "), prevOffset="
            r0.append(r1)
            int r4 = r4.f67493c
            r1 = 41
            java.lang.String r4 = J3.C1366x.d(r0, r4, r1)
            return r4
    }
}
