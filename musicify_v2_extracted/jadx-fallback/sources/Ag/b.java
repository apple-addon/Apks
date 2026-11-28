package Ag;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.io.Serializable f490b;

    public b() {
            r1 = this;
            r1.<init>()
            r0 = 10
            int[] r0 = new int[r0]
            r1.f490b = r0
            return
    }

    public int a(int r2) {
            r1 = this;
            int r0 = r1.f489a
            int r0 = r0 + (-1)
            if (r0 < 0) goto Ld
            java.io.Serializable r1 = r1.f490b
            int[] r1 = (int[]) r1
            r1 = r1[r0]
            return r1
        Ld:
            return r2
    }

    public int b() {
            r2 = this;
            java.io.Serializable r0 = r2.f490b
            int[] r0 = (int[]) r0
            int r1 = r2.f489a
            int r1 = r1 + (-1)
            r2.f489a = r1
            r2 = r0[r1]
            return r2
    }

    public void c(int r4) {
            r3 = this;
            java.io.Serializable r0 = r3.f490b
            int[] r0 = (int[]) r0
            int r1 = r3.f489a
            int r2 = r0.length
            if (r1 < r2) goto L17
            int r1 = r0.length
            int r1 = r1 * 2
            int[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r3.f490b = r0
        L17:
            int r1 = r3.f489a
            int r2 = r1 + 1
            r3.f489a = r2
            r0[r1] = r4
            return
    }
}
