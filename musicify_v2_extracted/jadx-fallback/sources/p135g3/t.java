package p135g3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    public static final float a(java.util.List r3, android.content.res.Resources r4) {
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r0 = 0
            float r0 = (float) r0
            java.util.Iterator r3 = r3.iterator()
        L8:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r3.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            float r1 = r4.getDimension(r1)
            android.util.DisplayMetrics r2 = r4.getDisplayMetrics()
            float r2 = r2.density
            float r1 = r1 / r2
            float r0 = r0 + r1
            goto L8
        L25:
            return r0
    }

    public static final X2.s b(X2.s r6, float r7) {
            g3.s r1 = e(r7)
            g3.u r0 = new g3.u
            r5 = 9
            r2 = r1
            r3 = r1
            r4 = r1
            r0.<init>(r1, r2, r3, r4, r5)
            X2.s r6 = r6.d(r0)
            return r6
    }

    public static final X2.s c(X2.s r6, float r7, float r8, float r9, float r10) {
            g3.u r0 = new g3.u
            g3.s r1 = e(r7)
            g3.s r2 = e(r8)
            g3.s r3 = e(r9)
            g3.s r4 = e(r10)
            r5 = 9
            r0.<init>(r1, r2, r3, r4, r5)
            X2.s r6 = r6.d(r0)
            return r6
    }

    public static X2.s d(X2.s r2, float r3, float r4, float r5, float r6, int r7) {
            r0 = r7 & 1
            r1 = 0
            if (r0 == 0) goto L6
            float r3 = (float) r1
        L6:
            r0 = r7 & 2
            if (r0 == 0) goto Lb
            float r4 = (float) r1
        Lb:
            r0 = r7 & 4
            if (r0 == 0) goto L10
            float r5 = (float) r1
        L10:
            r7 = r7 & 8
            if (r7 == 0) goto L15
            float r6 = (float) r1
        L15:
            X2.s r2 = c(r2, r3, r4, r5, r6)
            return r2
    }

    public static final p135g3.s e(float r2) {
            g3.s r0 = new g3.s
            r1 = 2
            r0.<init>(r2, r1)
            return r0
    }
}
