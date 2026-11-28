package L4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static void a(B3.a.C0012a r5) {
            r0 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r5.f861k = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r5.f860j = r0
            java.lang.CharSequence r0 = r5.f851a
            boolean r1 = r0 instanceof android.text.Spanned
            if (r1 == 0) goto L3f
            boolean r1 = r0 instanceof android.text.Spannable
            if (r1 != 0) goto L1a
            android.text.SpannableString r0 = android.text.SpannableString.valueOf(r0)
            r5.b(r0)
        L1a:
            java.lang.CharSequence r5 = r5.f851a
            r5.getClass()
            android.text.Spannable r5 = (android.text.Spannable) r5
            int r0 = r5.length()
            r1 = 0
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.lang.Object[] r0 = r5.getSpans(r1, r0, r2)
            int r2 = r0.length
        L2d:
            if (r1 >= r2) goto L3f
            r3 = r0[r1]
            boolean r4 = r3 instanceof android.text.style.AbsoluteSizeSpan
            if (r4 != 0) goto L39
            boolean r4 = r3 instanceof android.text.style.RelativeSizeSpan
            if (r4 == 0) goto L3c
        L39:
            r5.removeSpan(r3)
        L3c:
            int r1 = r1 + 1
            goto L2d
        L3f:
            return
    }

    public static float b(int r2, int r3, int r4, float r5) {
            r0 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r1 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r1 != 0) goto L8
            return r0
        L8:
            if (r2 == 0) goto L15
            r4 = 1
            if (r2 == r4) goto L12
            r3 = 2
            if (r2 == r3) goto L11
            return r0
        L11:
            return r5
        L12:
            float r2 = (float) r3
        L13:
            float r5 = r5 * r2
            return r5
        L15:
            float r2 = (float) r4
            goto L13
    }
}
