package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Integer f34189a;

    public D0() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Integer a(android.view.KeyEvent r3) {
            r2 = this;
            int r3 = r3.getUnicodeChar()
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r3
            r1 = 0
            if (r0 == 0) goto L15
            r0 = 2147483647(0x7fffffff, float:NaN)
            r3 = r3 & r0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.f34189a = r3
            return r1
        L15:
            java.lang.Integer r0 = r2.f34189a
            if (r0 == 0) goto L3a
            r2.f34189a = r1
            int r2 = r0.intValue()
            int r2 = android.view.KeyCharacterMap.getDeadChar(r2, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r0 = r2.intValue()
            if (r0 != 0) goto L2e
            goto L2f
        L2e:
            r1 = r2
        L2f:
            if (r1 == 0) goto L35
            int r3 = r1.intValue()
        L35:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            return r2
        L3a:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            return r2
    }
}
