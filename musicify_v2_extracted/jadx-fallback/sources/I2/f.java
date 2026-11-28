package I2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static int a(float r1) {
            r0 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r1
            int r0 = (int) r0
            if (r0 == 0) goto L7
            return r0
        L7:
            r0 = 0
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 != 0) goto Le
            r1 = 0
            return r1
        Le:
            if (r1 <= 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = -1
            return r1
    }

    public static void b(android.view.View r0, U8.b r1, boolean r2) {
            r0.setOnClickListener(r1)
            r0.setClickable(r2)
            return
    }

    public static void c(android.view.View r3, float r4) {
            int r4 = a(r4)
            int r0 = r3.getPaddingLeft()
            int r1 = r3.getPaddingTop()
            int r2 = r3.getPaddingRight()
            r3.setPadding(r0, r1, r2, r4)
            return
    }

    public static void d(android.view.View r3, float r4) {
            int r4 = a(r4)
            int r0 = r3.getPaddingStart()
            int r1 = r3.getPaddingTop()
            int r2 = r3.getPaddingBottom()
            r3.setPaddingRelative(r0, r1, r4, r2)
            return
    }

    public static void e(android.view.View r3, float r4) {
            int r4 = a(r4)
            int r0 = r3.getPaddingTop()
            int r1 = r3.getPaddingEnd()
            int r2 = r3.getPaddingBottom()
            r3.setPaddingRelative(r4, r0, r1, r2)
            return
    }

    public static void f(android.view.View r3, float r4) {
            int r4 = a(r4)
            int r0 = r3.getPaddingLeft()
            int r1 = r3.getPaddingRight()
            int r2 = r3.getPaddingBottom()
            r3.setPadding(r0, r4, r1, r2)
            return
    }
}
