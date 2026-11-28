package p254m3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p254m3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65083a;

    public d(int r1) {
            r0 = this;
            r0.<init>()
            r0.f65083a = r1
            return
    }

    @Override // p254m3.a
    public final long a(android.content.Context r1) {
            r0 = this;
            int r0 = r0.f65083a
            int r0 = r1.getColor(r0)
            long r0 = F3.m.c(r0)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L12
        L3:
            boolean r0 = r2 instanceof p254m3.d
            if (r0 != 0) goto L8
            goto L10
        L8:
            m3.d r2 = (p254m3.d) r2
            int r1 = r1.f65083a
            int r2 = r2.f65083a
            if (r1 == r2) goto L12
        L10:
            r1 = 0
            return r1
        L12:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f65083a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ResourceColorProvider(resId="
            r0.<init>(r1)
            int r2 = r2.f65083a
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
