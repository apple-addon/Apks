package W7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public static android.util.Pair a(float r5, int r6, int r7) {
            int r0 = android.view.View.MeasureSpec.getMode(r7)
            int r1 = android.view.View.MeasureSpec.getSize(r7)
            int r2 = android.view.View.MeasureSpec.getMode(r6)
            int r3 = android.view.View.MeasureSpec.getSize(r6)
            r4 = 1073741824(0x40000000, float:2.0)
            if (r0 != r4) goto L21
            double r0 = (double) r1
            double r5 = (double) r5
            double r0 = r0 * r5
            long r5 = java.lang.Math.round(r0)
            int r5 = (int) r5
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r4)
            goto L5b
        L21:
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r7) goto L4f
            if (r2 != r7) goto L4f
            r6 = 1065353216(0x3f800000, float:1.0)
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 >= 0) goto L3e
            double r6 = (double) r1
            double r2 = (double) r5
            double r6 = r6 * r2
            long r5 = java.lang.Math.round(r6)
            int r5 = (int) r5
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r4)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r4)
            goto L5b
        L3e:
            double r6 = (double) r3
            double r0 = (double) r5
            double r6 = r6 / r0
            long r5 = java.lang.Math.round(r6)
            int r5 = (int) r5
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r4)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r4)
            goto L5b
        L4f:
            double r0 = (double) r3
            double r2 = (double) r5
            double r0 = r0 / r2
            long r0 = java.lang.Math.round(r0)
            int r5 = (int) r0
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r4)
        L5b:
            android.util.Pair r5 = new android.util.Pair
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r5.<init>(r6, r7)
            return r5
    }
}
