package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25208a;

    public O(int r1) {
            r0 = this;
            r0.<init>()
            r0.f25208a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof X.O
            r1 = 0
            if (r0 == 0) goto Lf
            X.O r3 = (X.O) r3
            int r3 = r3.f25208a
            int r2 = r2.f25208a
            if (r2 != r3) goto Lf
            r2 = 1
            return r2
        Lf:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f25208a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }
}
