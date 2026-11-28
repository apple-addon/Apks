package V1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object[] f23349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23350b;

    public e() {
            r1 = this;
            r1.<init>()
            r0 = 256(0x100, float:3.59E-43)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1.f23349a = r0
            return
    }

    public final void a(V1.b r4) {
            r3 = this;
            int r0 = r3.f23350b
            java.lang.Object[] r1 = r3.f23349a
            int r2 = r1.length
            if (r0 >= r2) goto Ld
            r1[r0] = r4
            int r0 = r0 + 1
            r3.f23350b = r0
        Ld:
            return
    }
}
