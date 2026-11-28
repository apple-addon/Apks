package p468x2;

/* JADX INFO: renamed from: x2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6761e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.DisplayCutout f82863a;

    /* JADX INFO: renamed from: x2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static android.graphics.Path a(android.view.DisplayCutout r0) {
                android.graphics.Path r0 = r0.getCutoutPath()
                return r0
        }
    }

    public C6761e(android.view.DisplayCutout r1) {
            r0 = this;
            r0.<init>()
            r0.f82863a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto L1a
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<x2.e> r1 = p468x2.C6761e.class
            if (r1 == r0) goto Lf
            goto L1a
        Lf:
            x2.e r3 = (p468x2.C6761e) r3
            android.view.DisplayCutout r2 = r2.f82863a
            android.view.DisplayCutout r3 = r3.f82863a
            boolean r2 = java.util.Objects.equals(r2, r3)
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            android.view.DisplayCutout r0 = r0.f82863a
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DisplayCutoutCompat{"
            r0.<init>(r1)
            android.view.DisplayCutout r2 = r2.f82863a
            r0.append(r2)
            java.lang.String r2 = "}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
