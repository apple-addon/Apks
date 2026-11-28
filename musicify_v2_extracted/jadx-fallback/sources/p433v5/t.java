package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p433v5.C6335b f77370a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.ThreadLocal<java.lang.ref.WeakReference<F.C1093a<android.view.ViewGroup, java.util.ArrayList<p433v5.p>>>> f77371b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.ArrayList<android.view.ViewGroup> f77372c = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements android.view.ViewTreeObserver.OnPreDrawListener, android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p433v5.p f77373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.view.ViewGroup f77374b;

        /* JADX INFO: renamed from: v5.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0852a extends p433v5.s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ F.C1093a f77375a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ v5.t.a f77376b;

            public C0852a(v5.t.a r1, F.C1093a r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f77376b = r1
                    r0.f77375a = r2
                    return
            }

            @Override // v5.p.d
            public final void e(p433v5.p r3) {
                    r2 = this;
                    v5.t$a r0 = r2.f77376b
                    android.view.ViewGroup r0 = r0.f77374b
                    F.a r1 = r2.f77375a
                    java.lang.Object r0 = r1.get(r0)
                    java.util.ArrayList r0 = (java.util.ArrayList) r0
                    r0.remove(r3)
                    r3.y(r2)
                    return
            }
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
                r17 = this;
                r0 = r17
                android.view.ViewGroup r1 = r0.f77374b
                android.view.ViewTreeObserver r2 = r1.getViewTreeObserver()
                r2.removeOnPreDrawListener(r0)
                r1.removeOnAttachStateChangeListener(r0)
                java.util.ArrayList<android.view.ViewGroup> r1 = p433v5.t.f77372c
                android.view.ViewGroup r3 = r0.f77374b
                boolean r1 = r1.remove(r3)
                r8 = 1
                if (r1 != 0) goto L1a
                return r8
            L1a:
                F.a r1 = p433v5.t.b()
                java.lang.Object r2 = r1.get(r3)
                java.util.ArrayList r2 = (java.util.ArrayList) r2
                r4 = 0
                if (r2 != 0) goto L31
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r1.put(r3, r2)
            L2f:
                r5 = r4
                goto L3c
            L31:
                int r5 = r2.size()
                if (r5 <= 0) goto L2f
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>(r2)
            L3c:
                v5.p r6 = r0.f77373a
                r2.add(r6)
                v5.t$a$a r2 = new v5.t$a$a
                r2.<init>(r0, r1)
                r6.a(r2)
                r0 = 0
                r6.i(r3, r0)
                if (r5 == 0) goto L63
                java.util.Iterator r1 = r5.iterator()
            L53:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L63
                java.lang.Object r2 = r1.next()
                v5.p r2 = (p433v5.p) r2
                r2.A(r3)
                goto L53
            L63:
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r6.f77354x = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r6.f77355y = r1
                v5.w r1 = r6.f77351h
                v5.w r2 = r6.f77352j
                F.a r5 = new F.a
                F.a<android.view.View, v5.v> r7 = r1.f77388a
                r5.<init>(r7)
                F.a r7 = new F.a
                F.a<android.view.View, v5.v> r9 = r2.f77388a
                r7.<init>(r9)
                r9 = r0
            L84:
                int[] r10 = r6.l
                int r11 = r10.length
                if (r9 >= r11) goto L1e4
                r10 = r10[r9]
                if (r10 == r8) goto L1a2
                r11 = 2
                if (r10 == r11) goto L150
                r11 = 3
                if (r10 == r11) goto Lfe
                r11 = 4
                if (r10 == r11) goto L9c
            L96:
                r16 = r8
                r17 = r9
                goto L1dd
            L9c:
                F.u<android.view.View> r10 = r1.f77390c
                F.u<android.view.View> r11 = r2.f77390c
                int r12 = r10.k()
                r13 = r0
            La5:
                if (r13 >= r12) goto L96
                java.lang.Object r14 = r10.l(r13)
                android.view.View r14 = (android.view.View) r14
                if (r14 == 0) goto Lf2
                boolean r15 = r6.v(r14)
                if (r15 == 0) goto Lf2
                r15 = r8
                r17 = r9
                long r8 = r10.h(r13)
                java.lang.Object r8 = r11.b(r8)
                android.view.View r8 = (android.view.View) r8
                if (r8 == 0) goto Lef
                boolean r9 = r6.v(r8)
                if (r9 == 0) goto Lef
                java.lang.Object r9 = r5.get(r14)
                v5.v r9 = (p433v5.v) r9
                java.lang.Object r16 = r7.get(r8)
                r0 = r16
                v5.v r0 = (p433v5.v) r0
                if (r9 == 0) goto Lef
                if (r0 == 0) goto Lef
                r16 = r15
                java.util.ArrayList<v5.v> r15 = r6.f77354x
                r15.add(r9)
                java.util.ArrayList<v5.v> r9 = r6.f77355y
                r9.add(r0)
                r5.remove(r14)
                r7.remove(r8)
                goto Lf6
            Lef:
                r16 = r15
                goto Lf6
            Lf2:
                r16 = r8
                r17 = r9
            Lf6:
                int r13 = r13 + 1
                r9 = r17
                r8 = r16
                r0 = 0
                goto La5
            Lfe:
                r16 = r8
                r17 = r9
                android.util.SparseArray<android.view.View> r0 = r1.f77389b
                android.util.SparseArray<android.view.View> r8 = r2.f77389b
                int r9 = r0.size()
                r10 = 0
            L10b:
                if (r10 >= r9) goto L1dd
                java.lang.Object r11 = r0.valueAt(r10)
                android.view.View r11 = (android.view.View) r11
                if (r11 == 0) goto L14d
                boolean r12 = r6.v(r11)
                if (r12 == 0) goto L14d
                int r12 = r0.keyAt(r10)
                java.lang.Object r12 = r8.get(r12)
                android.view.View r12 = (android.view.View) r12
                if (r12 == 0) goto L14d
                boolean r13 = r6.v(r12)
                if (r13 == 0) goto L14d
                java.lang.Object r13 = r5.get(r11)
                v5.v r13 = (p433v5.v) r13
                java.lang.Object r14 = r7.get(r12)
                v5.v r14 = (p433v5.v) r14
                if (r13 == 0) goto L14d
                if (r14 == 0) goto L14d
                java.util.ArrayList<v5.v> r15 = r6.f77354x
                r15.add(r13)
                java.util.ArrayList<v5.v> r13 = r6.f77355y
                r13.add(r14)
                r5.remove(r11)
                r7.remove(r12)
            L14d:
                int r10 = r10 + 1
                goto L10b
            L150:
                r16 = r8
                r17 = r9
                F.a<java.lang.String, android.view.View> r0 = r1.f77391d
                F.a<java.lang.String, android.view.View> r8 = r2.f77391d
                int r9 = r0.f3590c
                r10 = 0
            L15b:
                if (r10 >= r9) goto L1dd
                java.lang.Object r11 = r0.l(r10)
                android.view.View r11 = (android.view.View) r11
                if (r11 == 0) goto L19f
                boolean r12 = r6.v(r11)
                if (r12 == 0) goto L19f
                java.lang.Object r12 = r0.h(r10)
                java.lang.String r12 = (java.lang.String) r12
                java.lang.Object r12 = r8.get(r12)
                android.view.View r12 = (android.view.View) r12
                if (r12 == 0) goto L19f
                boolean r13 = r6.v(r12)
                if (r13 == 0) goto L19f
                java.lang.Object r13 = r5.get(r11)
                v5.v r13 = (p433v5.v) r13
                java.lang.Object r14 = r7.get(r12)
                v5.v r14 = (p433v5.v) r14
                if (r13 == 0) goto L19f
                if (r14 == 0) goto L19f
                java.util.ArrayList<v5.v> r15 = r6.f77354x
                r15.add(r13)
                java.util.ArrayList<v5.v> r13 = r6.f77355y
                r13.add(r14)
                r5.remove(r11)
                r7.remove(r12)
            L19f:
                int r10 = r10 + 1
                goto L15b
            L1a2:
                r16 = r8
                r17 = r9
                int r0 = r5.f3590c
                int r0 = r0 + (-1)
            L1aa:
                if (r0 < 0) goto L1dd
                java.lang.Object r8 = r5.h(r0)
                android.view.View r8 = (android.view.View) r8
                if (r8 == 0) goto L1da
                boolean r9 = r6.v(r8)
                if (r9 == 0) goto L1da
                java.lang.Object r8 = r7.remove(r8)
                v5.v r8 = (p433v5.v) r8
                if (r8 == 0) goto L1da
                android.view.View r9 = r8.f77386b
                boolean r9 = r6.v(r9)
                if (r9 == 0) goto L1da
                java.lang.Object r9 = r5.j(r0)
                v5.v r9 = (p433v5.v) r9
                java.util.ArrayList<v5.v> r10 = r6.f77354x
                r10.add(r9)
                java.util.ArrayList<v5.v> r9 = r6.f77355y
                r9.add(r8)
            L1da:
                int r0 = r0 + (-1)
                goto L1aa
            L1dd:
                int r9 = r17 + 1
                r8 = r16
                r0 = 0
                goto L84
            L1e4:
                r16 = r8
                r0 = 0
            L1e7:
                int r1 = r5.f3590c
                if (r0 >= r1) goto L206
                java.lang.Object r1 = r5.l(r0)
                v5.v r1 = (p433v5.v) r1
                android.view.View r2 = r1.f77386b
                boolean r2 = r6.v(r2)
                if (r2 == 0) goto L203
                java.util.ArrayList<v5.v> r2 = r6.f77354x
                r2.add(r1)
                java.util.ArrayList<v5.v> r1 = r6.f77355y
                r1.add(r4)
            L203:
                int r0 = r0 + 1
                goto L1e7
            L206:
                r0 = 0
            L207:
                int r1 = r7.f3590c
                if (r0 >= r1) goto L226
                java.lang.Object r1 = r7.l(r0)
                v5.v r1 = (p433v5.v) r1
                android.view.View r2 = r1.f77386b
                boolean r2 = r6.v(r2)
                if (r2 == 0) goto L223
                java.util.ArrayList<v5.v> r2 = r6.f77355y
                r2.add(r1)
                java.util.ArrayList<v5.v> r1 = r6.f77354x
                r1.add(r4)
            L223:
                int r0 = r0 + 1
                goto L207
            L226:
                F.a r0 = p433v5.p.q()
                int r1 = r0.f3590c
                android.view.WindowId r2 = r3.getWindowId()
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                int r1 = r1 + (-1)
            L237:
                if (r1 < 0) goto L29c
                java.lang.Object r5 = r0.h(r1)
                android.animation.Animator r5 = (android.animation.Animator) r5
                if (r5 == 0) goto L297
                java.lang.Object r7 = r0.get(r5)
                v5.p$b r7 = (v5.p.b) r7
                if (r7 == 0) goto L297
                android.view.View r8 = r7.f77356a
                if (r8 == 0) goto L297
                android.view.WindowId r9 = r7.f77359d
                boolean r9 = r2.equals(r9)
                if (r9 == 0) goto L297
                r15 = r16
                v5.v r9 = r6.s(r8, r15)
                v5.v r10 = r6.o(r8, r15)
                if (r9 != 0) goto L26e
                if (r10 != 0) goto L26e
                v5.w r10 = r6.f77352j
                F.a<android.view.View, v5.v> r10 = r10.f77388a
                java.lang.Object r8 = r10.get(r8)
                r10 = r8
                v5.v r10 = (p433v5.v) r10
            L26e:
                if (r9 != 0) goto L272
                if (r10 == 0) goto L297
            L272:
                v5.v r8 = r7.f77358c
                v5.p r7 = r7.f77360e
                boolean r8 = r7.t(r8, r10)
                if (r8 == 0) goto L297
                v5.p r7 = r7.p()
                r7.getClass()
                boolean r7 = r5.isRunning()
                if (r7 != 0) goto L294
                boolean r7 = r5.isStarted()
                if (r7 == 0) goto L290
                goto L294
            L290:
                r0.j(r1)
                goto L297
            L294:
                r5.cancel()
            L297:
                int r1 = r1 + (-1)
                r16 = 1
                goto L237
            L29c:
                r0 = 0
            L29d:
                int r1 = r4.size()
                if (r0 >= r1) goto L2bd
                java.lang.Object r1 = r4.get(r0)
                v5.p r1 = (p433v5.p) r1
                I.B0 r2 = v5.p.e.f77364O
                r1.w(r1, r2)
                boolean r2 = r1.f77338U
                if (r2 != 0) goto L2ba
                r15 = 1
                r1.f77338U = r15
                I8.a r2 = v5.p.e.f77363N
                r1.w(r1, r2)
            L2ba:
                int r0 = r0 + 1
                goto L29d
            L2bd:
                v5.w r4 = r6.f77351h
                v5.w r5 = r6.f77352j
                java.util.ArrayList<v5.v> r0 = r6.f77354x
                java.util.ArrayList<v5.v> r7 = r6.f77355y
                r2 = r6
                r6 = r0
                r2.m(r3, r4, r5, r6, r7)
                r2.B()
                r15 = 1
                return r15
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r1) {
                r0 = this;
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r3) {
                r2 = this;
                android.view.ViewGroup r3 = r2.f77374b
                android.view.ViewTreeObserver r0 = r3.getViewTreeObserver()
                r0.removeOnPreDrawListener(r2)
                r3.removeOnAttachStateChangeListener(r2)
                java.util.ArrayList<android.view.ViewGroup> r3 = p433v5.t.f77372c
                android.view.ViewGroup r0 = r2.f77374b
                r3.remove(r0)
                F.a r3 = p433v5.t.b()
                java.lang.Object r3 = r3.get(r0)
                java.util.ArrayList r3 = (java.util.ArrayList) r3
                if (r3 == 0) goto L39
                int r1 = r3.size()
                if (r1 <= 0) goto L39
                java.util.Iterator r3 = r3.iterator()
            L29:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L39
                java.lang.Object r1 = r3.next()
                v5.p r1 = (p433v5.p) r1
                r1.A(r0)
                goto L29
            L39:
                v5.p r2 = r2.f77373a
                r3 = 1
                r2.j(r3)
                return
        }
    }

    static {
            v5.b r0 = new v5.b
            r0.<init>()
            p433v5.t.f77370a = r0
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            p433v5.t.f77371b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            p433v5.t.f77372c = r0
            return
    }

    public static void a(android.view.ViewGroup r3, p433v5.p r4) {
            java.util.ArrayList<android.view.ViewGroup> r0 = p433v5.t.f77372c
            boolean r1 = r0.contains(r3)
            if (r1 != 0) goto L67
            boolean r1 = r3.isLaidOut()
            if (r1 == 0) goto L67
            r0.add(r3)
            if (r4 != 0) goto L15
            v5.b r4 = p433v5.t.f77370a
        L15:
            v5.p r4 = r4.k()
            F.a r0 = b()
            java.lang.Object r0 = r0.get(r3)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L3f
            int r1 = r0.size()
            if (r1 <= 0) goto L3f
            java.util.Iterator r0 = r0.iterator()
        L2f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r0.next()
            v5.p r1 = (p433v5.p) r1
            r1.x(r3)
            goto L2f
        L3f:
            r0 = 1
            r4.i(r3, r0)
            r0 = 2131364634(0x7f0a0b1a, float:1.834911E38)
            java.lang.Object r1 = r3.getTag(r0)
            v5.o r1 = (p433v5.o) r1
            r2 = 0
            if (r1 != 0) goto L66
            r3.setTag(r0, r2)
            v5.t$a r0 = new v5.t$a
            r0.<init>()
            r0.f77373a = r4
            r0.f77374b = r3
            r3.addOnAttachStateChangeListener(r0)
            android.view.ViewTreeObserver r3 = r3.getViewTreeObserver()
            r3.addOnPreDrawListener(r0)
            return
        L66:
            throw r2
        L67:
            return
    }

    public static F.C1093a<android.view.ViewGroup, java.util.ArrayList<p433v5.p>> b() {
            java.lang.ThreadLocal<java.lang.ref.WeakReference<F.a<android.view.ViewGroup, java.util.ArrayList<v5.p>>>> r0 = p433v5.t.f77371b
            java.lang.Object r1 = r0.get()
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            if (r1 == 0) goto L13
            java.lang.Object r1 = r1.get()
            F.a r1 = (F.C1093a) r1
            if (r1 == 0) goto L13
            return r1
        L13:
            F.a r1 = new F.a
            r1.<init>()
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r1)
            r0.set(r2)
            return r1
    }
}
