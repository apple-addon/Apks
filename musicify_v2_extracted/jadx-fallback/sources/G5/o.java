package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F5.b f5053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5054b;

    public o(android.graphics.Rect r2, float r3) {
            r1 = this;
            F5.b r0 = new F5.b
            r0.<init>(r2)
            r1.<init>()
            r1.f5053a = r0
            r1.f5054b = r3
            return
    }

    public final android.graphics.Rect a() {
            r4 = this;
            F5.b r4 = r4.f5053a
            r4.getClass()
            android.graphics.Rect r0 = new android.graphics.Rect
            int r1 = r4.f3877a
            int r2 = r4.f3878b
            int r3 = r4.f3879c
            int r4 = r4.f3880d
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            if (r5 == 0) goto Lb
            java.lang.Class r1 = r5.getClass()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.Class<G5.o> r2 = G5.o.class
            boolean r1 = r2.equals(r1)
            r2 = 0
            if (r1 != 0) goto L16
            return r2
        L16:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.window.layout.WindowMetrics"
            kotlin.jvm.internal.l.e(r5, r1)
            G5.o r5 = (G5.o) r5
            F5.b r1 = r4.f5053a
            F5.b r3 = r5.f5053a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L28
            return r2
        L28:
            float r4 = r4.f5054b
            float r5 = r5.f5054b
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L31
            return r0
        L31:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            F5.b r0 = r1.f5053a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            float r1 = r1.f5054b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "WindowMetrics(_bounds="
            r0.<init>(r1)
            F5.b r1 = r2.f5053a
            r0.append(r1)
            java.lang.String r1 = ", density="
            r0.append(r1)
            float r2 = r2.f5054b
            r1 = 41
            java.lang.String r2 = H.C1151a.e(r0, r2, r1)
            return r2
    }
}
