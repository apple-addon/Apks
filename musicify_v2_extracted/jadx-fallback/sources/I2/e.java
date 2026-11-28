package I2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static void a(android.widget.TextView r5, java.lang.CharSequence r6) {
            java.lang.CharSequence r0 = r5.getText()
            if (r6 == r0) goto L49
            if (r6 != 0) goto Lf
            int r1 = r0.length()
            if (r1 != 0) goto Lf
            goto L49
        Lf:
            boolean r1 = r6 instanceof android.text.Spanned
            if (r1 == 0) goto L1a
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L42
            goto L49
        L1a:
            r1 = 1
            r2 = 0
            if (r6 != 0) goto L20
            r3 = r1
            goto L21
        L20:
            r3 = r2
        L21:
            if (r0 != 0) goto L24
            goto L25
        L24:
            r1 = r2
        L25:
            if (r3 == r1) goto L28
            goto L42
        L28:
            if (r6 != 0) goto L2b
            goto L49
        L2b:
            int r1 = r6.length()
            int r3 = r0.length()
            if (r1 == r3) goto L36
            goto L42
        L36:
            if (r2 >= r1) goto L49
            char r3 = r6.charAt(r2)
            char r4 = r0.charAt(r2)
            if (r3 == r4) goto L46
        L42:
            r5.setText(r6)
            return
        L46:
            int r2 = r2 + 1
            goto L36
        L49:
            return
    }
}
