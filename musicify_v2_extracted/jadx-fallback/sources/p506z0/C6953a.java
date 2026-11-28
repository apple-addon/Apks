package p506z0;

/* JADX INFO: renamed from: z0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6953a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85995a;

    public C6953a(int r1) {
            r0 = this;
            r0.<init>()
            r0.f85995a = r1
            return
    }

    public final boolean a() {
            r1 = this;
            int r1 = r1.f85995a
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = "{ location = "
            r0.append(r1)
            int r2 = r2.f85995a
            java.lang.String r1 = " }"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
