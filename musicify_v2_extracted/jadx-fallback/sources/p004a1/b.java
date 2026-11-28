package p004a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static void a(V0.W r3, int r4, android.graphics.BlurMaskFilter r5, int r6) {
            long r0 = V0.C2558y.f23304b
            r2 = r6 & 2
            if (r2 == 0) goto L7
            r4 = 3
        L7:
            r2 = r6 & 4
            if (r2 == 0) goto Lc
            r5 = 0
        Lc:
            r6 = r6 & 8
            if (r6 == 0) goto L12
            r6 = 0
            goto L13
        L12:
            r6 = 1
        L13:
            r3.c(r0)
            r3.e(r4)
            r3.i(r6)
            android.graphics.Paint r3 = r3.d()
            r3.setMaskFilter(r5)
            return
    }
}
