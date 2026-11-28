package Ta;

/* JADX INFO: renamed from: Ta.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2388m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V0.C2548n f21335a;

    public C2388m(V0.C2548n r1) {
            r0 = this;
            r0.<init>()
            r0.f21335a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L16
        L3:
            boolean r0 = r2 instanceof Ta.C2388m
            if (r0 != 0) goto L8
            goto L14
        L8:
            Ta.m r2 = (Ta.C2388m) r2
            V0.n r1 = r1.f21335a
            V0.n r2 = r2.f21335a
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
            V0.n r0 = r0.f21335a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GenerationBackgroundParams(blurEffect="
            r0.<init>(r1)
            V0.n r2 = r2.f21335a
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
