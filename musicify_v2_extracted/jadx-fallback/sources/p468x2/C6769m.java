package p468x2;

/* JADX INFO: renamed from: x2.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6769m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.view.ViewParent f82872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.view.ViewParent f82873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.view.View f82874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f82876e;

    public C6769m(android.view.View r1) {
            r0 = this;
            r0.<init>()
            r0.f82874c = r1
            return
    }

    public final boolean a(float r3, float r4, boolean r5) {
            r2 = this;
            boolean r0 = r2.f82875d
            r1 = 0
            if (r0 == 0) goto L15
            android.view.ViewParent r0 = r2.e(r1)
            if (r0 == 0) goto L15
            android.view.View r2 = r2.f82874c
            boolean r2 = r0.onNestedFling(r2, r3, r4, r5)     // Catch: java.lang.AbstractMethodError -> L12
            return r2
        L12:
            java.util.Objects.toString(r0)
        L15:
            return r1
    }

    public final boolean b(float r3, float r4) {
            r2 = this;
            boolean r0 = r2.f82875d
            r1 = 0
            if (r0 == 0) goto L15
            android.view.ViewParent r0 = r2.e(r1)
            if (r0 == 0) goto L15
            android.view.View r2 = r2.f82874c
            boolean r2 = r0.onNestedPreFling(r2, r3, r4)     // Catch: java.lang.AbstractMethodError -> L12
            return r2
        L12:
            java.util.Objects.toString(r0)
        L15:
            return r1
    }

    public final boolean c(int r13, int r14, int r15, int[] r16, int[] r17) {
            r12 = this;
            r6 = r17
            boolean r1 = r12.f82875d
            r7 = 0
            if (r1 == 0) goto L74
            android.view.ViewParent r1 = r12.e(r15)
            if (r1 != 0) goto Lf
            goto L74
        Lf:
            r8 = 1
            if (r13 != 0) goto L1c
            if (r14 == 0) goto L15
            goto L1c
        L15:
            if (r6 == 0) goto L74
            r6[r7] = r7
            r6[r8] = r7
            return r7
        L1c:
            android.view.View r9 = r12.f82874c
            if (r6 == 0) goto L2a
            r9.getLocationInWindow(r6)
            r2 = r6[r7]
            r3 = r6[r8]
            r10 = r2
            r11 = r3
            goto L2c
        L2a:
            r10 = r7
            r11 = r10
        L2c:
            if (r16 != 0) goto L3b
            int[] r2 = r12.f82876e
            if (r2 != 0) goto L37
            r2 = 2
            int[] r2 = new int[r2]
            r12.f82876e = r2
        L37:
            int[] r2 = r12.f82876e
            r4 = r2
            goto L3d
        L3b:
            r4 = r16
        L3d:
            r4[r7] = r7
            r4[r8] = r7
            boolean r2 = r1 instanceof p468x2.InterfaceC6770n
            android.view.View r0 = r12.f82874c
            if (r2 == 0) goto L53
            x2.n r1 = (p468x2.InterfaceC6770n) r1
            r2 = r1
            r1 = r0
            r0 = r2
            r2 = r13
            r3 = r14
            r5 = r15
            r0.k(r1, r2, r3, r4, r5)
            goto L5c
        L53:
            if (r15 != 0) goto L5c
            r1.onNestedPreScroll(r0, r13, r14, r4)     // Catch: java.lang.AbstractMethodError -> L59
            goto L5c
        L59:
            java.util.Objects.toString(r1)
        L5c:
            if (r6 == 0) goto L6b
            r9.getLocationInWindow(r6)
            r0 = r6[r7]
            int r0 = r0 - r10
            r6[r7] = r0
            r0 = r6[r8]
            int r0 = r0 - r11
            r6[r8] = r0
        L6b:
            r0 = r4[r7]
            if (r0 != 0) goto L73
            r0 = r4[r8]
            if (r0 == 0) goto L74
        L73:
            r7 = r8
        L74:
            return r7
    }

    public final boolean d(int r15, int r16, int r17, int r18, int[] r19, int r20, int[] r21) {
            r14 = this;
            r0 = r19
            r7 = r20
            boolean r1 = r14.f82875d
            r9 = 0
            if (r1 == 0) goto L9d
            android.view.ViewParent r2 = r14.e(r7)
            if (r2 != 0) goto L11
            goto L9d
        L11:
            r10 = 1
            if (r15 != 0) goto L22
            if (r16 != 0) goto L22
            if (r17 != 0) goto L22
            if (r18 == 0) goto L1b
            goto L22
        L1b:
            if (r0 == 0) goto L9d
            r0[r9] = r9
            r0[r10] = r9
            return r9
        L22:
            android.view.View r11 = r14.f82874c
            if (r0 == 0) goto L30
            r11.getLocationInWindow(r0)
            r1 = r0[r9]
            r3 = r0[r10]
            r12 = r1
            r13 = r3
            goto L32
        L30:
            r12 = r9
            r13 = r12
        L32:
            if (r21 != 0) goto L45
            int[] r1 = r14.f82876e
            if (r1 != 0) goto L3d
            r1 = 2
            int[] r1 = new int[r1]
            r14.f82876e = r1
        L3d:
            int[] r1 = r14.f82876e
            r1[r9] = r9
            r1[r10] = r9
            r8 = r1
            goto L47
        L45:
            r8 = r21
        L47:
            boolean r1 = r2 instanceof p468x2.InterfaceC6771o
            android.view.View r3 = r14.f82874c
            if (r1 == 0) goto L5c
            r1 = r2
            x2.o r1 = (p468x2.InterfaceC6771o) r1
            r4 = r16
            r5 = r17
            r6 = r18
            r2 = r3
            r3 = r15
            r1.m(r2, r3, r4, r5, r6, r7, r8)
            goto L8d
        L5c:
            r14 = r8[r9]
            int r14 = r14 + r17
            r8[r9] = r14
            r14 = r8[r10]
            int r14 = r14 + r18
            r8[r10] = r14
            boolean r14 = r2 instanceof p468x2.InterfaceC6770n
            if (r14 == 0) goto L7d
            r1 = r2
            x2.n r1 = (p468x2.InterfaceC6770n) r1
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r20
            r2 = r3
            r3 = r15
            r1.n(r2, r3, r4, r5, r6, r7)
            goto L8d
        L7d:
            if (r20 != 0) goto L8d
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r2.onNestedScroll(r3, r4, r5, r6, r7)     // Catch: java.lang.AbstractMethodError -> L8a
            goto L8d
        L8a:
            java.util.Objects.toString(r2)
        L8d:
            if (r0 == 0) goto L9c
            r11.getLocationInWindow(r0)
            r14 = r0[r9]
            int r14 = r14 - r12
            r0[r9] = r14
            r14 = r0[r10]
            int r14 = r14 - r13
            r0[r10] = r14
        L9c:
            return r10
        L9d:
            return r9
    }

    public final android.view.ViewParent e(int r2) {
            r1 = this;
            if (r2 == 0) goto La
            r0 = 1
            if (r2 == r0) goto L7
            r1 = 0
            return r1
        L7:
            android.view.ViewParent r1 = r1.f82873b
            return r1
        La:
            android.view.ViewParent r1 = r1.f82872a
            return r1
    }

    public final boolean f(int r1) {
            r0 = this;
            android.view.ViewParent r0 = r0.e(r1)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public final void g(boolean r2) {
            r1 = this;
            boolean r0 = r1.f82875d
            if (r0 == 0) goto Lb
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            android.view.View r0 = r1.f82874c
            x2.E.d.p(r0)
        Lb:
            r1.f82875d = r2
            return
    }

    public final boolean h(int r8, int r9) {
            r7 = this;
            boolean r0 = r7.f(r9)
            r1 = 1
            if (r0 == 0) goto L8
            goto L4a
        L8:
            boolean r0 = r7.f82875d
            r2 = 0
            if (r0 == 0) goto L57
            android.view.View r0 = r7.f82874c
            android.view.ViewParent r3 = r0.getParent()
            r4 = r0
        L14:
            if (r3 == 0) goto L57
            boolean r5 = r3 instanceof p468x2.InterfaceC6770n
            if (r5 == 0) goto L22
            r6 = r3
            x2.n r6 = (p468x2.InterfaceC6770n) r6
            boolean r6 = r6.o(r4, r0, r8, r9)
            goto L2d
        L22:
            if (r9 != 0) goto L2c
            boolean r6 = r3.onStartNestedScroll(r4, r0, r8)     // Catch: java.lang.AbstractMethodError -> L29
            goto L2d
        L29:
            java.util.Objects.toString(r3)
        L2c:
            r6 = r2
        L2d:
            if (r6 == 0) goto L4b
            if (r9 == 0) goto L37
            if (r9 == r1) goto L34
            goto L39
        L34:
            r7.f82873b = r3
            goto L39
        L37:
            r7.f82872a = r3
        L39:
            if (r5 == 0) goto L41
            x2.n r3 = (p468x2.InterfaceC6770n) r3
            r3.i(r4, r0, r8, r9)
            goto L4a
        L41:
            if (r9 != 0) goto L4a
            r3.onNestedScrollAccepted(r4, r0, r8)     // Catch: java.lang.AbstractMethodError -> L47
            goto L4a
        L47:
            java.util.Objects.toString(r3)
        L4a:
            return r1
        L4b:
            boolean r5 = r3 instanceof android.view.View
            if (r5 == 0) goto L52
            r4 = r3
            android.view.View r4 = (android.view.View) r4
        L52:
            android.view.ViewParent r3 = r3.getParent()
            goto L14
        L57:
            return r2
    }

    public final void i(int r4) {
            r3 = this;
            android.view.ViewParent r0 = r3.e(r4)
            if (r0 == 0) goto L27
            boolean r1 = r0 instanceof p468x2.InterfaceC6770n
            android.view.View r2 = r3.f82874c
            if (r1 == 0) goto L12
            x2.n r0 = (p468x2.InterfaceC6770n) r0
            r0.j(r2, r4)
            goto L1b
        L12:
            if (r4 != 0) goto L1b
            r0.onStopNestedScroll(r2)     // Catch: java.lang.AbstractMethodError -> L18
            goto L1b
        L18:
            java.util.Objects.toString(r0)
        L1b:
            r0 = 0
            if (r4 == 0) goto L25
            r1 = 1
            if (r4 == r1) goto L22
            goto L27
        L22:
            r3.f82873b = r0
            goto L27
        L25:
            r3.f82872a = r0
        L27:
            return
    }
}
