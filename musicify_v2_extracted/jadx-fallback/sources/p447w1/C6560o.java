package p447w1;

/* JADX INFO: renamed from: w1.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6560o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Region f80149a;

    public C6560o() {
            r1 = this;
            r1.<init>()
            android.graphics.Region r0 = new android.graphics.Region
            r0.<init>()
            r1.f80149a = r0
            return
    }

    public final O1.k a() {
            r4 = this;
            android.graphics.Region r4 = r4.f80149a
            android.graphics.Rect r4 = r4.getBounds()
            O1.k r0 = new O1.k
            int r1 = r4.left
            int r2 = r4.top
            int r3 = r4.right
            int r4 = r4.bottom
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public final void b(O1.k r4) {
            r3 = this;
            android.graphics.Region r3 = r3.f80149a
            int r0 = r4.f14404c
            int r1 = r4.f14405d
            int r2 = r4.f14402a
            int r4 = r4.f14403b
            r3.set(r2, r4, r0, r1)
            return
    }
}
