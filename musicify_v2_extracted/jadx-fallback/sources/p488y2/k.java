package p488y2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.accessibility.AccessibilityNodeProvider f84821a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends android.view.accessibility.AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p488y2.k f84822a;

        public a(p488y2.k r1) {
                r0 = this;
                r0.<init>()
                r0.f84822a = r1
                return
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final android.view.accessibility.AccessibilityNodeInfo createAccessibilityNodeInfo(int r1) {
                r0 = this;
                y2.k r0 = r0.f84822a
                y2.j r0 = r0.b(r1)
                if (r0 != 0) goto La
                r0 = 0
                return r0
            La:
                android.view.accessibility.AccessibilityNodeInfo r0 = r0.f84798a
                return r0
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final java.util.List<android.view.accessibility.AccessibilityNodeInfo> findAccessibilityNodeInfosByText(java.lang.String r1, int r2) {
                r0 = this;
                y2.k r0 = r0.f84822a
                r0.getClass()
                r0 = 0
                return r0
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final android.view.accessibility.AccessibilityNodeInfo findFocus(int r1) {
                r0 = this;
                y2.k r0 = r0.f84822a
                y2.j r0 = r0.c(r1)
                if (r0 != 0) goto La
                r0 = 0
                return r0
            La:
                android.view.accessibility.AccessibilityNodeInfo r0 = r0.f84798a
                return r0
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final boolean performAction(int r1, int r2, android.os.Bundle r3) {
                r0 = this;
                y2.k r0 = r0.f84822a
                boolean r0 = r0.d(r1, r2, r3)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends y2.k.a {
        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final void addExtraDataToAccessibilityNodeInfo(int r2, android.view.accessibility.AccessibilityNodeInfo r3, java.lang.String r4, android.os.Bundle r5) {
                r1 = this;
                y2.j r0 = new y2.j
                r0.<init>(r3)
                y2.k r1 = r1.f84822a
                r1.a(r2, r0, r4, r5)
                return
        }
    }

    public k() {
            r1 = this;
            r1.<init>()
            y2.k$b r0 = new y2.k$b
            r0.<init>(r1)
            r1.f84821a = r0
            return
    }

    public k(android.view.accessibility.AccessibilityNodeProvider r1) {
            r0 = this;
            r0.<init>()
            r0.f84821a = r1
            return
    }

    public void a(int r1, p488y2.j r2, java.lang.String r3, android.os.Bundle r4) {
            r0 = this;
            return
    }

    public p488y2.j b(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public p488y2.j c(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean d(int r1, int r2, android.os.Bundle r3) {
            r0 = this;
            r0 = 0
            return r0
    }
}
