package H2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends p468x2.C6757a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final android.graphics.Rect f6013H = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final H2.a.C0062a f6014L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final H2.a.b f6015M = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.Rect f6016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.Rect f6017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.Rect f6018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f6019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.view.accessibility.AccessibilityManager f6020h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.material.chip.Chip f6021j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public H2.a.c f6022k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f6023x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f6024y;

    /* JADX INFO: renamed from: H2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0062a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends p488y2.k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ H2.a f6025b;

        public c(H2.a r1) {
                r0 = this;
                r0.f6025b = r1
                r0.<init>()
                return
        }

        @Override // p488y2.k
        public final p488y2.j b(int r1) {
                r0 = this;
                H2.a r0 = r0.f6025b
                y2.j r0 = r0.n(r1)
                android.view.accessibility.AccessibilityNodeInfo r0 = r0.f84798a
                android.view.accessibility.AccessibilityNodeInfo r0 = android.view.accessibility.AccessibilityNodeInfo.obtain(r0)
                y2.j r1 = new y2.j
                r1.<init>(r0)
                return r1
        }

        @Override // p488y2.k
        public final p488y2.j c(int r3) {
                r2 = this;
                r0 = 2
                H2.a r1 = r2.f6025b
                if (r3 != r0) goto L8
                int r3 = r1.l
                goto La
            L8:
                int r3 = r1.f6023x
            La:
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r3 != r0) goto L10
                r2 = 0
                return r2
            L10:
                y2.j r2 = r2.b(r3)
                return r2
        }

        @Override // p488y2.k
        public final boolean d(int r6, int r7, android.os.Bundle r8) {
                r5 = this;
                H2.a r5 = r5.f6025b
                com.google.android.material.chip.Chip r0 = r5.f6021j
                r1 = -1
                if (r6 == r1) goto L84
                r8 = 1
                if (r7 == r8) goto L7f
                r1 = 2
                if (r7 == r1) goto L7a
                r1 = 64
                r2 = 65536(0x10000, float:9.1835E-41)
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = 0
                if (r7 == r1) goto L4e
                r1 = 128(0x80, float:1.8E-43)
                if (r7 == r1) goto L40
                com.google.android.material.chip.Chip$b r5 = (com.google.android.material.chip.Chip.b) r5
                r0 = 16
                if (r7 != r0) goto L3f
                com.google.android.material.chip.Chip r5 = r5.f54565Q
                if (r6 != 0) goto L29
                boolean r5 = r5.performClick()
                return r5
            L29:
                if (r6 != r8) goto L3f
                r5.playSoundEffect(r4)
                android.view.View$OnClickListener r6 = r5.f54559h
                if (r6 == 0) goto L36
                r6.onClick(r5)
                r4 = r8
            L36:
                boolean r6 = r5.f54552V
                if (r6 == 0) goto L3f
                com.google.android.material.chip.Chip$b r5 = r5.f54551U
                r5.q(r8, r8)
            L3f:
                return r4
            L40:
                int r7 = r5.l
                if (r7 != r6) goto L4d
                r5.l = r3
                r0.invalidate()
                r5.q(r6, r2)
                return r8
            L4d:
                return r4
            L4e:
                android.view.accessibility.AccessibilityManager r7 = r5.f6020h
                boolean r1 = r7.isEnabled()
                if (r1 == 0) goto L79
                boolean r7 = r7.isTouchExplorationEnabled()
                if (r7 != 0) goto L5d
                goto L79
            L5d:
                int r7 = r5.l
                if (r7 == r6) goto L79
                if (r7 == r3) goto L6d
                r5.l = r3
                com.google.android.material.chip.Chip r1 = r5.f6021j
                r1.invalidate()
                r5.q(r7, r2)
            L6d:
                r5.l = r6
                r0.invalidate()
                r7 = 32768(0x8000, float:4.5918E-41)
                r5.q(r6, r7)
                return r8
            L79:
                return r4
            L7a:
                boolean r5 = r5.j(r6)
                return r5
            L7f:
                boolean r5 = r5.p(r6)
                return r5
            L84:
                java.util.WeakHashMap<android.view.View, x2.Q> r5 = p468x2.E.f82782a
                boolean r5 = r0.performAccessibilityAction(r7, r8)
                return r5
        }
    }

    static {
            android.graphics.Rect r0 = new android.graphics.Rect
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.<init>(r1, r1, r2, r2)
            H2.a.f6013H = r0
            H2.a$a r0 = new H2.a$a
            r0.<init>()
            H2.a.f6014L = r0
            H2.a$b r0 = new H2.a$b
            r0.<init>()
            H2.a.f6015M = r0
            return
    }

    public a(com.google.android.material.chip.Chip r3) {
            r2 = this;
            r2.<init>()
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r2.f6016d = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r2.f6017e = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r2.f6018f = r0
            r0 = 2
            int[] r0 = new int[r0]
            r2.f6019g = r0
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2.l = r0
            r2.f6023x = r0
            r2.f6024y = r0
            r2.f6021j = r3
            android.content.Context r0 = r3.getContext()
            java.lang.String r1 = "accessibility"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.accessibility.AccessibilityManager r0 = (android.view.accessibility.AccessibilityManager) r0
            r2.f6020h = r0
            r2 = 1
            r3.setFocusable(r2)
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r3.getImportantForAccessibility()
            if (r0 != 0) goto L44
            r3.setImportantForAccessibility(r2)
        L44:
            return
    }

    @Override // p468x2.C6757a
    public final p488y2.k b(android.view.View r1) {
            r0 = this;
            H2.a$c r1 = r0.f6022k
            if (r1 != 0) goto Lb
            H2.a$c r1 = new H2.a$c
            r1.<init>(r0)
            r0.f6022k = r1
        Lb:
            H2.a$c r0 = r0.f6022k
            return r0
    }

    @Override // p468x2.C6757a
    public final void d(android.view.View r3, p488y2.j r4) {
            r2 = this;
            android.view.View$AccessibilityDelegate r0 = r2.f82839a
            android.view.accessibility.AccessibilityNodeInfo r1 = r4.f84798a
            r0.onInitializeAccessibilityNodeInfo(r3, r1)
            com.google.android.material.chip.Chip$b r2 = (com.google.android.material.chip.Chip.b) r2
            com.google.android.material.chip.Chip r2 = r2.f54565Q
            com.google.android.material.chip.a r3 = r2.f54556e
            if (r3 == 0) goto L15
            boolean r3 = r3.f54621t0
            if (r3 == 0) goto L15
            r3 = 1
            goto L16
        L15:
            r3 = 0
        L16:
            r1.setCheckable(r3)
            boolean r3 = r2.isClickable()
            r1.setClickable(r3)
            java.lang.CharSequence r3 = r2.getAccessibilityClassName()
            r4.h(r3)
            java.lang.CharSequence r2 = r2.getText()
            r4.l(r2)
            return
    }

    public final boolean j(int r4) {
            r3 = this;
            int r0 = r3.f6023x
            r1 = 0
            if (r0 == r4) goto L6
            return r1
        L6:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3.f6023x = r0
            r0 = r3
            com.google.android.material.chip.Chip$b r0 = (com.google.android.material.chip.Chip.b) r0
            r2 = 1
            if (r4 != r2) goto L17
            com.google.android.material.chip.Chip r0 = r0.f54565Q
            r0.f54546H = r1
            r0.refreshDrawableState()
        L17:
            r0 = 8
            r3.q(r4, r0)
            return r2
    }

    public final p488y2.j k(int r12) {
            r11 = this;
            android.view.accessibility.AccessibilityNodeInfo r0 = android.view.accessibility.AccessibilityNodeInfo.obtain()
            y2.j r1 = new y2.j
            r1.<init>(r0)
            r2 = 1
            r0.setEnabled(r2)
            r0.setFocusable(r2)
            java.lang.String r3 = "android.view.View"
            r1.h(r3)
            android.graphics.Rect r3 = H2.a.f6013H
            r0.setBoundsInParent(r3)
            r0.setBoundsInScreen(r3)
            r4 = -1
            r1.f84799b = r4
            com.google.android.material.chip.Chip r5 = r11.f6021j
            r0.setParent(r5)
            r11.o(r12, r1)
            java.lang.CharSequence r6 = r1.g()
            if (r6 != 0) goto L3d
            java.lang.CharSequence r6 = r0.getContentDescription()
            if (r6 == 0) goto L35
            goto L3d
        L35:
            java.lang.RuntimeException r11 = new java.lang.RuntimeException
            java.lang.String r12 = "Callbacks must add text or a content description in populateNodeForVirtualViewId()"
            r11.<init>(r12)
            throw r11
        L3d:
            android.graphics.Rect r6 = r11.f6017e
            r1.f(r6)
            boolean r7 = r6.equals(r3)
            if (r7 != 0) goto L149
            int r7 = r0.getActions()
            r8 = r7 & 64
            if (r8 != 0) goto L141
            r8 = 128(0x80, float:1.8E-43)
            r7 = r7 & r8
            if (r7 != 0) goto L139
            android.content.Context r7 = r5.getContext()
            java.lang.String r7 = r7.getPackageName()
            r0.setPackageName(r7)
            r1.f84800c = r12
            r0.setSource(r5, r12)
            int r7 = r11.l
            r9 = 0
            if (r7 != r12) goto L71
            r0.setAccessibilityFocused(r2)
            r1.a(r8)
            goto L79
        L71:
            r0.setAccessibilityFocused(r9)
            r7 = 64
            r1.a(r7)
        L79:
            int r7 = r11.f6023x
            if (r7 != r12) goto L7f
            r12 = r2
            goto L80
        L7f:
            r12 = r9
        L80:
            if (r12 == 0) goto L87
            r7 = 2
            r1.a(r7)
            goto L90
        L87:
            boolean r7 = r0.isFocusable()
            if (r7 == 0) goto L90
            r1.a(r2)
        L90:
            r0.setFocused(r12)
            int[] r12 = r11.f6019g
            r5.getLocationOnScreen(r12)
            android.graphics.Rect r7 = r11.f6016d
            r0.getBoundsInScreen(r7)
            boolean r0 = r7.equals(r3)
            if (r0 == 0) goto Le2
            r1.f(r7)
            int r0 = r1.f84799b
            if (r0 == r4) goto Ld1
            android.view.accessibility.AccessibilityNodeInfo r0 = android.view.accessibility.AccessibilityNodeInfo.obtain()
            y2.j r8 = new y2.j
            r8.<init>(r0)
            int r0 = r1.f84799b
        Lb5:
            if (r0 == r4) goto Ld1
            r8.f84799b = r4
            android.view.accessibility.AccessibilityNodeInfo r10 = r8.f84798a
            r10.setParent(r5, r4)
            r10.setBoundsInParent(r3)
            r11.o(r0, r8)
            r8.f(r6)
            int r0 = r6.left
            int r10 = r6.top
            r7.offset(r0, r10)
            int r0 = r8.f84799b
            goto Lb5
        Ld1:
            r0 = r12[r9]
            int r3 = r5.getScrollX()
            int r0 = r0 - r3
            r3 = r12[r2]
            int r4 = r5.getScrollY()
            int r3 = r3 - r4
            r7.offset(r0, r3)
        Le2:
            android.graphics.Rect r11 = r11.f6018f
            boolean r0 = r5.getLocalVisibleRect(r11)
            if (r0 == 0) goto L138
            r0 = r12[r9]
            int r3 = r5.getScrollX()
            int r0 = r0 - r3
            r12 = r12[r2]
            int r3 = r5.getScrollY()
            int r12 = r12 - r3
            r11.offset(r0, r12)
            boolean r11 = r7.intersect(r11)
            if (r11 == 0) goto L138
            android.view.accessibility.AccessibilityNodeInfo r11 = r1.f84798a
            r11.setBoundsInScreen(r7)
            boolean r12 = r7.isEmpty()
            if (r12 == 0) goto L10d
            goto L138
        L10d:
            int r12 = r5.getWindowVisibility()
            if (r12 == 0) goto L114
            goto L138
        L114:
            android.view.ViewParent r12 = r5.getParent()
        L118:
            boolean r0 = r12 instanceof android.view.View
            if (r0 == 0) goto L133
            android.view.View r12 = (android.view.View) r12
            float r0 = r12.getAlpha()
            r3 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L138
            int r0 = r12.getVisibility()
            if (r0 == 0) goto L12e
            goto L138
        L12e:
            android.view.ViewParent r12 = r12.getParent()
            goto L118
        L133:
            if (r12 == 0) goto L138
            r11.setVisibleToUser(r2)
        L138:
            return r1
        L139:
            java.lang.RuntimeException r11 = new java.lang.RuntimeException
            java.lang.String r12 = "Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()"
            r11.<init>(r12)
            throw r11
        L141:
            java.lang.RuntimeException r11 = new java.lang.RuntimeException
            java.lang.String r12 = "Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()"
            r11.<init>(r12)
            throw r11
        L149:
            java.lang.RuntimeException r11 = new java.lang.RuntimeException
            java.lang.String r12 = "Callbacks must set parent bounds in populateNodeForVirtualViewId()"
            r11.<init>(r12)
            throw r11
    }

    public abstract void l(java.util.ArrayList r1);

    public final boolean m(int r21, android.graphics.Rect r22) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = 1
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0.l(r4)
            F.c0 r5 = new F.c0
            r5.<init>()
            r7 = 0
        L15:
            int r8 = r4.size()
            if (r7 >= r8) goto L38
            java.lang.Object r8 = r4.get(r7)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            y2.j r8 = r0.k(r8)
            java.lang.Object r9 = r4.get(r7)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            r5.g(r9, r8)
            int r7 = r7 + r3
            goto L15
        L38:
            int r4 = r0.f6023x
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 != r8) goto L40
            r4 = 0
            goto L46
        L40:
            java.lang.Object r4 = r5.e(r4)
            y2.j r4 = (p488y2.j) r4
        L46:
            H2.a$a r9 = H2.a.f6014L
            H2.a$b r10 = H2.a.f6015M
            com.google.android.material.chip.Chip r11 = r0.f6021j
            r12 = 2
            if (r1 == r3) goto L160
            if (r1 == r12) goto L160
            r12 = 130(0x82, float:1.82E-43)
            r14 = 66
            r15 = 33
            r7 = 17
            if (r1 == r7) goto L61
            if (r1 == r15) goto L61
            if (r1 == r14) goto L61
            if (r1 != r12) goto L64
        L61:
            r17 = r3
            goto L6c
        L64:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r0.<init>(r1)
            throw r0
        L6c:
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            int r6 = r0.f6023x
            java.lang.String r13 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            if (r6 == r8) goto L81
            y2.j r2 = r0.n(r6)
            r2.f(r3)
        L7e:
            r19 = -1
            goto Lba
        L81:
            if (r2 == 0) goto L87
            r3.set(r2)
            goto L7e
        L87:
            int r2 = r11.getWidth()
            int r6 = r11.getHeight()
            if (r1 == r7) goto Lb4
            if (r1 == r15) goto Lad
            if (r1 == r14) goto La5
            if (r1 != r12) goto L9f
            r6 = -1
            r11 = 0
            r3.set(r11, r6, r2, r6)
            r19 = r6
            goto Lba
        L9f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        La5:
            r2 = -1
            r11 = 0
            r3.set(r2, r11, r2, r6)
            r19 = r2
            goto Lba
        Lad:
            r11 = 0
            r19 = -1
            r3.set(r11, r6, r2, r6)
            goto Lba
        Lb4:
            r11 = 0
            r19 = -1
            r3.set(r2, r11, r2, r6)
        Lba:
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>(r3)
            if (r1 == r7) goto Lf0
            if (r1 == r15) goto Le5
            if (r1 == r14) goto Ld9
            if (r1 != r12) goto Ld3
            int r6 = r3.height()
            int r6 = r6 + 1
            int r6 = -r6
            r7 = 0
            r2.offset(r7, r6)
            goto Lfa
        Ld3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        Ld9:
            r7 = 0
            int r6 = r3.width()
            int r6 = r6 + 1
            int r6 = -r6
            r2.offset(r6, r7)
            goto Lfa
        Le5:
            r7 = 0
            int r6 = r3.height()
            int r6 = r6 + 1
            r2.offset(r7, r6)
            goto Lfa
        Lf0:
            r7 = 0
            int r6 = r3.width()
            int r6 = r6 + 1
            r2.offset(r6, r7)
        Lfa:
            r10.getClass()
            int r6 = r5.h()
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>()
            r11 = r7
            r16 = 0
        L109:
            if (r11 >= r6) goto L15c
            java.lang.Object r12 = r5.i(r11)
            y2.j r12 = (p488y2.j) r12
            if (r12 != r4) goto L114
            goto L159
        L114:
            r9.getClass()
            r12.f(r10)
            boolean r13 = H2.b.c(r1, r3, r10)
            if (r13 != 0) goto L121
            goto L159
        L121:
            boolean r13 = H2.b.c(r1, r3, r2)
            if (r13 != 0) goto L128
            goto L154
        L128:
            boolean r13 = H2.b.a(r1, r3, r10, r2)
            if (r13 == 0) goto L12f
            goto L154
        L12f:
            boolean r13 = H2.b.a(r1, r3, r2, r10)
            if (r13 == 0) goto L136
            goto L159
        L136:
            int r13 = H2.b.d(r1, r3, r10)
            int r14 = H2.b.e(r1, r3, r10)
            int r15 = r13 * 13
            int r15 = r15 * r13
            int r14 = r14 * r14
            int r14 = r14 + r15
            int r13 = H2.b.d(r1, r3, r2)
            int r15 = H2.b.e(r1, r3, r2)
            int r18 = r13 * 13
            int r18 = r18 * r13
            int r15 = r15 * r15
            int r15 = r15 + r18
            if (r14 >= r15) goto L159
        L154:
            r2.set(r10)
            r16 = r12
        L159:
            int r11 = r11 + 1
            goto L109
        L15c:
            r1 = r16
            goto L1d6
        L160:
            r17 = r3
            r7 = 0
            r19 = -1
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            int r2 = r11.getLayoutDirection()
            r3 = r17
            if (r2 != r3) goto L171
            r2 = 1
            goto L172
        L171:
            r2 = r7
        L172:
            r10.getClass()
            int r3 = r5.h()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r3)
            r11 = r7
        L17f:
            if (r11 >= r3) goto L18d
            java.lang.Object r10 = r5.i(r11)
            y2.j r10 = (p488y2.j) r10
            r6.add(r10)
            r10 = 1
            int r11 = r11 + r10
            goto L17f
        L18d:
            r10 = 1
            H2.b$a r3 = new H2.b$a
            r3.<init>(r2, r9)
            java.util.Collections.sort(r6, r3)
            if (r1 == r10) goto L1bc
            if (r1 != r12) goto L1b4
            int r1 = r6.size()
            if (r4 != 0) goto L1a3
            r2 = r19
            goto L1a7
        L1a3:
            int r2 = r6.lastIndexOf(r4)
        L1a7:
            int r2 = r2 + r10
            if (r2 >= r1) goto L1b1
            java.lang.Object r1 = r6.get(r2)
        L1ae:
            r16 = r1
            goto L1d3
        L1b1:
            r16 = 0
            goto L1d3
        L1b4:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}."
            r0.<init>(r1)
            throw r0
        L1bc:
            int r1 = r6.size()
            if (r4 != 0) goto L1c5
        L1c2:
            r17 = 1
            goto L1ca
        L1c5:
            int r1 = r6.indexOf(r4)
            goto L1c2
        L1ca:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L1b1
            java.lang.Object r1 = r6.get(r1)
            goto L1ae
        L1d3:
            y2.j r16 = (p488y2.j) r16
            goto L15c
        L1d6:
            if (r1 != 0) goto L1d9
            goto L1f8
        L1d9:
            boolean r2 = r5.f3595a
            if (r2 == 0) goto L1e0
            F.d0.a(r5)
        L1e0:
            int r2 = r5.f3598d
            r6 = r7
        L1e3:
            if (r6 >= r2) goto L1f2
            java.lang.Object[] r3 = r5.f3597c
            r3 = r3[r6]
            if (r3 != r1) goto L1ed
            r13 = r6
            goto L1f4
        L1ed:
            r17 = 1
            int r6 = r6 + 1
            goto L1e3
        L1f2:
            r13 = r19
        L1f4:
            int r8 = r5.f(r13)
        L1f8:
            boolean r0 = r0.p(r8)
            return r0
    }

    public final p488y2.j n(int r6) {
            r5 = this;
            r0 = -1
            if (r6 != r0) goto L4a
            com.google.android.material.chip.Chip r6 = r5.f6021j
            android.view.accessibility.AccessibilityNodeInfo r0 = android.view.accessibility.AccessibilityNodeInfo.obtain(r6)
            y2.j r1 = new y2.j
            r1.<init>(r0)
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            r6.onInitializeAccessibilityNodeInfo(r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r5.l(r2)
            int r5 = r0.getChildCount()
            if (r5 <= 0) goto L30
            int r5 = r2.size()
            if (r5 > 0) goto L28
            goto L30
        L28:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "Views cannot have both real and virtual children"
            r5.<init>(r6)
            throw r5
        L30:
            int r5 = r2.size()
            r0 = 0
        L35:
            if (r0 >= r5) goto L49
            java.lang.Object r3 = r2.get(r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            android.view.accessibility.AccessibilityNodeInfo r4 = r1.f84798a
            r4.addChild(r6, r3)
            int r0 = r0 + 1
            goto L35
        L49:
            return r1
        L4a:
            y2.j r5 = r5.k(r6)
            return r5
    }

    public abstract void o(int r1, p488y2.j r2);

    public final boolean p(int r3) {
            r2 = this;
            com.google.android.material.chip.Chip r0 = r2.f6021j
            boolean r1 = r0.isFocused()
            if (r1 != 0) goto Lf
            boolean r0 = r0.requestFocus()
            if (r0 != 0) goto Lf
            goto L1d
        Lf:
            int r0 = r2.f6023x
            if (r0 != r3) goto L14
            goto L1d
        L14:
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto L1b
            r2.j(r0)
        L1b:
            if (r3 != r1) goto L1f
        L1d:
            r2 = 0
            return r2
        L1f:
            r2.f6023x = r3
            r0 = r2
            com.google.android.material.chip.Chip$b r0 = (com.google.android.material.chip.Chip.b) r0
            r1 = 1
            if (r3 != r1) goto L2e
            com.google.android.material.chip.Chip r0 = r0.f54565Q
            r0.f54546H = r1
            r0.refreshDrawableState()
        L2e:
            r0 = 8
            r2.q(r3, r0)
            return r1
    }

    public final void q(int r5, int r6) {
            r4 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r5 == r0) goto L8b
            android.view.accessibility.AccessibilityManager r0 = r4.f6020h
            boolean r0 = r0.isEnabled()
            if (r0 != 0) goto Le
            goto L8b
        Le:
            com.google.android.material.chip.Chip r0 = r4.f6021j
            android.view.ViewParent r1 = r0.getParent()
            if (r1 != 0) goto L17
            goto L8b
        L17:
            r2 = -1
            if (r5 == r2) goto L81
            android.view.accessibility.AccessibilityEvent r6 = android.view.accessibility.AccessibilityEvent.obtain(r6)
            y2.j r4 = r4.n(r5)
            java.util.List r2 = r6.getText()
            java.lang.CharSequence r3 = r4.g()
            r2.add(r3)
            android.view.accessibility.AccessibilityNodeInfo r4 = r4.f84798a
            java.lang.CharSequence r2 = r4.getContentDescription()
            r6.setContentDescription(r2)
            boolean r2 = r4.isScrollable()
            r6.setScrollable(r2)
            boolean r2 = r4.isPassword()
            r6.setPassword(r2)
            boolean r2 = r4.isEnabled()
            r6.setEnabled(r2)
            boolean r2 = r4.isChecked()
            r6.setChecked(r2)
            java.util.List r2 = r6.getText()
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L6b
            java.lang.CharSequence r2 = r6.getContentDescription()
            if (r2 == 0) goto L63
            goto L6b
        L63:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = "Callbacks must add text or a content description in populateEventForVirtualViewId()"
            r4.<init>(r5)
            throw r4
        L6b:
            java.lang.CharSequence r4 = r4.getClassName()
            r6.setClassName(r4)
            r6.setSource(r0, r5)
            android.content.Context r4 = r0.getContext()
            java.lang.String r4 = r4.getPackageName()
            r6.setPackageName(r4)
            goto L88
        L81:
            android.view.accessibility.AccessibilityEvent r6 = android.view.accessibility.AccessibilityEvent.obtain(r6)
            r0.onInitializeAccessibilityEvent(r6)
        L88:
            r1.requestSendAccessibilityEvent(r0, r6)
        L8b:
            return
    }
}
