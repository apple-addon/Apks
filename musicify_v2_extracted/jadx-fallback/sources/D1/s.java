package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends D1.f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E8.d f2525f;

    public s(E8.d r1) {
            r0 = this;
            r0.<init>()
            r0.f2525f = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L16
        L3:
            boolean r0 = r2 instanceof D1.s
            if (r0 != 0) goto L8
            goto L14
        L8:
            D1.s r2 = (D1.s) r2
            E8.d r2 = r2.f2525f
            E8.d r1 = r1.f2525f
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L16
        L14:
            r1 = 0
            return r1
        L16:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            E8.d r0 = r0.f2525f
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LoadedFontFamily(typeface="
            r0.<init>(r1)
            E8.d r2 = r2.f2525f
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
