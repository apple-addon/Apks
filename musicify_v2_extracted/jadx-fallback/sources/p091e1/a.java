package p091e1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57078a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.<init>()
            r0.f57078a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p091e1.a
            if (r0 != 0) goto L5
            goto Ld
        L5:
            e1.a r2 = (p091e1.a) r2
            int r2 = r2.f57078a
            int r1 = r1.f57078a
            if (r1 == r2) goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f57078a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            r0 = 1
            int r1 = r1.f57078a
            if (r1 != r0) goto L8
            java.lang.String r1 = "Touch"
            return r1
        L8:
            r0 = 2
            if (r1 != r0) goto Le
            java.lang.String r1 = "Keyboard"
            return r1
        Le:
            java.lang.String r1 = "Error"
            return r1
    }
}
