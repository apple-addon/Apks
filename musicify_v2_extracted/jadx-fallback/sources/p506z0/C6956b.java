package p506z0;

/* JADX INFO: renamed from: z0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6956b extends p426uj.AbstractC6315g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f85998a;

    public C6956b(int r1) {
            r0 = this;
            r0.<init>()
            r0.f85998a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p506z0.C6956b
            if (r0 == 0) goto Le
            z0.b r2 = (p506z0.C6956b) r2
            int r2 = r2.f85998a
            int r1 = r1.f85998a
            if (r2 != r1) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f85998a
            int r0 = r0 * 31
            return r0
    }
}
