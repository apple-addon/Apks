package Z5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.drawable.BitmapDrawable f28167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28168b;

    public g(android.graphics.drawable.BitmapDrawable r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f28167a = r1
            r0.f28168b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L19
        L3:
            boolean r0 = r3 instanceof Z5.g
            if (r0 == 0) goto L1b
            Z5.g r3 = (Z5.g) r3
            android.graphics.drawable.BitmapDrawable r0 = r3.f28167a
            android.graphics.drawable.BitmapDrawable r1 = r2.f28167a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1b
            boolean r2 = r2.f28168b
            boolean r3 = r3.f28168b
            if (r2 != r3) goto L1b
        L19:
            r2 = 1
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            android.graphics.drawable.BitmapDrawable r0 = r1.f28167a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r1.f28168b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
