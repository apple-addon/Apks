package p236l3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63409a;

    public /* synthetic */ c(int r1) {
            r0 = this;
            r0.<init>()
            r0.f63409a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p236l3.c
            if (r0 != 0) goto L5
            goto Ld
        L5:
            l3.c r2 = (p236l3.c) r2
            int r2 = r2.f63409a
            int r1 = r1.f63409a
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
            int r0 = r0.f63409a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            r0 = 1
            int r1 = r1.f63409a
            if (r1 != r0) goto L8
            java.lang.String r1 = "Left"
            return r1
        L8:
            r0 = 2
            if (r1 != r0) goto Le
            java.lang.String r1 = "Right"
            return r1
        Le:
            r0 = 3
            if (r1 != r0) goto L14
            java.lang.String r1 = "Center"
            return r1
        L14:
            r0 = 4
            if (r1 != r0) goto L1a
            java.lang.String r1 = "Start"
            return r1
        L1a:
            r0 = 5
            if (r1 != r0) goto L20
            java.lang.String r1 = "End"
            return r1
        L20:
            java.lang.String r1 = "Invalid"
            return r1
    }
}
