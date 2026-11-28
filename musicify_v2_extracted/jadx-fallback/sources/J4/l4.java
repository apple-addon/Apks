package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l4 {
    public static android.content.Intent a(android.content.Context r2, int r3, android.os.Bundle r4, java.lang.String r5, java.lang.Class<? extends J4.AbstractServiceC1423k3> r6) {
            boolean r0 = b(r3)
            F3.m.n(r0)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.MEDIA_BUTTON"
            r0.<init>(r1)
            android.net.Uri r5 = J4.G2.d(r5)
            r0.setData(r5)
            android.content.ComponentName r5 = new android.content.ComponentName
            r5.<init>(r2, r6)
            r0.setComponent(r5)
            if (r4 == 0) goto L22
            r0.putExtras(r4)
        L22:
            android.view.KeyEvent r2 = new android.view.KeyEvent
            r4 = 0
            r2.<init>(r4, r3)
            java.lang.String r3 = "android.intent.extra.KEY_EVENT"
            r0.putExtra(r3, r2)
            return r0
    }

    public static boolean b(int r1) {
            r0 = 87
            if (r1 == r0) goto L1b
            r0 = 88
            if (r1 == r0) goto L1b
            r0 = 86
            if (r1 == r0) goto L1b
            r0 = 90
            if (r1 == r0) goto L1b
            r0 = 89
            if (r1 == r0) goto L1b
            r0 = 85
            if (r1 != r0) goto L19
            goto L1b
        L19:
            r1 = 0
            return r1
        L1b:
            r1 = 1
            return r1
    }

    public static int c(int r1) {
            r0 = 1
            if (r1 == r0) goto L22
            r0 = 3
            if (r1 == r0) goto L1f
            r0 = 11
            if (r1 == r0) goto L1c
            r0 = 12
            if (r1 == r0) goto L19
            switch(r1) {
                case 6: goto L16;
                case 7: goto L16;
                case 8: goto L13;
                case 9: goto L13;
                default: goto L11;
            }
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 87
            return r1
        L16:
            r1 = 88
            return r1
        L19:
            r1 = 90
            return r1
        L1c:
            r1 = 89
            return r1
        L1f:
            r1 = 86
            return r1
        L22:
            r1 = 85
            return r1
    }
}
