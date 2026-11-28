package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p468x2.InterfaceC6773q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ rf.A.b f74949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ rf.A.c f74950b;

        public a(rf.A.b r1, rf.A.c r2) {
                r0 = this;
                r0.<init>()
                r0.f74949a = r1
                r0.f74950b = r2
                return
        }

        @Override // p468x2.InterfaceC6773q
        public final p468x2.V f(android.view.View r4, p468x2.V r5) {
                r3 = this;
                rf.A$c r0 = new rf.A$c
                r0.<init>()
                rf.A$c r1 = r3.f74950b
                int r2 = r1.f74951a
                r0.f74951a = r2
                int r2 = r1.f74952b
                r0.f74952b = r2
                int r2 = r1.f74953c
                r0.f74953c = r2
                int r1 = r1.f74954d
                r0.f74954d = r1
                rf.A$b r3 = r3.f74949a
                x2.V r3 = r3.b(r4, r5, r0)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        p468x2.V b(android.view.View r1, p468x2.V r2, rf.A.c r3);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f74951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f74952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f74953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f74954d;
    }

    public static android.graphics.Rect a(android.view.View r5, android.view.View r6) {
            r0 = 2
            int[] r1 = new int[r0]
            r6.getLocationOnScreen(r1)
            r2 = 0
            r3 = r1[r2]
            r4 = 1
            r1 = r1[r4]
            int[] r0 = new int[r0]
            r5.getLocationOnScreen(r0)
            r5 = r0[r2]
            r0 = r0[r4]
            int r3 = r3 - r5
            int r1 = r1 - r0
            int r5 = r6.getWidth()
            int r5 = r5 + r3
            int r6 = r6.getHeight()
            int r6 = r6 + r1
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>(r3, r1, r5, r6)
            return r0
    }

    public static void b(android.view.View r5, rf.A.b r6) {
            rf.A$c r0 = new rf.A$c
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r1 = r5.getPaddingStart()
            int r2 = r5.getPaddingTop()
            int r3 = r5.getPaddingEnd()
            int r4 = r5.getPaddingBottom()
            r0.<init>()
            r0.f74951a = r1
            r0.f74952b = r2
            r0.f74953c = r3
            r0.f74954d = r4
            rf.A$a r1 = new rf.A$a
            r1.<init>(r6, r0)
            x2.E.d.m(r5, r1)
            boolean r6 = r5.isAttachedToWindow()
            if (r6 == 0) goto L31
            x2.E.c.b(r5)
            return
        L31:
            rf.B r6 = new rf.B
            r6.<init>()
            r5.addOnAttachStateChangeListener(r6)
            return
    }

    public static float c(android.content.Context r1, int r2) {
            android.content.res.Resources r1 = r1.getResources()
            float r2 = (float) r2
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            r0 = 1
            float r1 = android.util.TypedValue.applyDimension(r0, r2, r1)
            return r1
    }

    public static boolean d(android.view.View r1) {
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r1 = r1.getLayoutDirection()
            r0 = 1
            if (r1 != r0) goto La
            return r0
        La:
            r1 = 0
            return r1
    }

    public static android.graphics.PorterDuff.Mode e(int r1, android.graphics.PorterDuff.Mode r2) {
            r0 = 3
            if (r1 == r0) goto L1d
            r0 = 5
            if (r1 == r0) goto L1a
            r0 = 9
            if (r1 == r0) goto L17
            switch(r1) {
                case 14: goto L14;
                case 15: goto L11;
                case 16: goto Le;
                default: goto Ld;
            }
        Ld:
            return r2
        Le:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.ADD
            return r1
        L11:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SCREEN
            return r1
        L14:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.MULTIPLY
            return r1
        L17:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_ATOP
            return r1
        L1a:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
            return r1
        L1d:
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_OVER
            return r1
    }
}
