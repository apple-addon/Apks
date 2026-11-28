package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends Gd.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f5359a;

    public d(java.util.ArrayList r1) {
            r0 = this;
            r0.<init>()
            r0.f5359a = r1
            return
    }

    @Override // Gd.n
    public final java.util.List<Gd.u> a() {
            r0 = this;
            java.util.ArrayList r0 = r0.f5359a
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof Gd.n
            if (r0 == 0) goto L15
            Gd.n r2 = (Gd.n) r2
            java.util.ArrayList r1 = r1.f5359a
            java.util.List r2 = r2.a()
            boolean r1 = r1.equals(r2)
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r1 = this;
            java.util.ArrayList r1 = r1.f5359a
            int r1 = r1.hashCode()
            r0 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BatchedLogRequest{logRequests="
            r0.<init>(r1)
            java.util.ArrayList r2 = r2.f5359a
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
