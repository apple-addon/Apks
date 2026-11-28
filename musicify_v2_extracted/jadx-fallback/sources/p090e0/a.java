package p090e0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57063a;

    public a(int r1) {
            r0 = this;
            r0.<init>()
            r0.f57063a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p090e0.a
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            e0.a r3 = (p090e0.a) r3
            int r3 = r3.f57063a
            int r2 = r2.f57063a
            if (r2 != r3) goto L10
            r2 = 1
            return r2
        L10:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f57063a
            return r0
    }
}
