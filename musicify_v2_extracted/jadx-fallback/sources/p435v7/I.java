package p435v7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p140g8.a f77452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p140g8.a f77453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f77454c;

    public I(p140g8.a r1, p140g8.a r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f77452a = r1
            r0.f77453b = r2
            r0.f77454c = r3
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p435v7.I
            if (r1 != 0) goto L9
            goto L28
        L9:
            v7.I r4 = (p435v7.I) r4
            g8.a r1 = r4.f77452a
            g8.a r2 = r3.f77452a
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L16
            goto L28
        L16:
            g8.a r1 = r3.f77453b
            g8.a r2 = r4.f77453b
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L21
            goto L28
        L21:
            int r3 = r3.f77454c
            int r4 = r4.f77454c
            if (r3 != r4) goto L28
            return r0
        L28:
            r3 = 0
            return r3
    }

    public final int hashCode() {
            r3 = this;
            g8.a r0 = r3.f77452a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            g8.a r2 = r3.f77453b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r3 = r3.f77454c
            int r3 = I.W.a(r3, r2, r1)
            r0 = 3
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            int r0 = r3.f77454c
            java.lang.String r0 = K1.h.a(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "CollectionHeaderSubtitleConfig(oneLine="
            r1.<init>(r2)
            g8.a r2 = r3.f77452a
            r1.append(r2)
            java.lang.String r2 = ", wrapped="
            r1.append(r2)
            g8.a r3 = r3.f77453b
            r1.append(r3)
            java.lang.String r3 = ", textAlign="
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = ", maxLines=3)"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
