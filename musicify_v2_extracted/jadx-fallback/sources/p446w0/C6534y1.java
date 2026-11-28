package p446w0;

/* JADX INFO: renamed from: w0.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C6534y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f79991a;

    public /* synthetic */ C6534y1(int r1) {
            r0 = this;
            r0.<init>()
            r0.f79991a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p446w0.C6534y1
            if (r0 != 0) goto L5
            goto Ld
        L5:
            w0.y1 r2 = (p446w0.C6534y1) r2
            int r2 = r2.f79991a
            int r1 = r1.f79991a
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
            int r0 = r0.f79991a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            int r1 = r1.f79991a
            if (r1 != 0) goto L7
            java.lang.String r1 = "Picker"
            return r1
        L7:
            r0 = 1
            if (r1 != r0) goto Ld
            java.lang.String r1 = "Input"
            return r1
        Ld:
            java.lang.String r1 = "Unknown"
            return r1
    }
}
