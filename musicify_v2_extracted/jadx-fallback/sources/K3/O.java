package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {
    public static boolean a(int r3) {
            r0 = 8
            r1 = 1
            if (r3 == r0) goto L23
            r0 = 7
            if (r3 != r0) goto L9
            goto L23
        L9:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L18
            r2 = 26
            if (r3 == r2) goto L17
            r2 = 27
            if (r3 != r2) goto L18
        L17:
            return r1
        L18:
            r2 = 33
            if (r0 < r2) goto L21
            r0 = 30
            if (r3 != r0) goto L21
            return r1
        L21:
            r3 = 0
            return r3
        L23:
            return r1
    }
}
