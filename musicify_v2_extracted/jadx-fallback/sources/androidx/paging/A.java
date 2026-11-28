package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<p308oi.l<T4.C2364n, kotlin.Unit>> f32443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qj.y0 f32444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qj.l0 f32445c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<T4.C2364n, T4.C2364n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.A f32446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.C2951y f32447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.C2951y f32448c;

        public a(androidx.paging.A r1, androidx.paging.C2951y r2, androidx.paging.C2951y r3) {
                r0 = this;
                r0.f32446a = r1
                r0.f32447b = r2
                r0.f32448c = r3
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final T4.C2364n invoke(T4.C2364n r3) {
                r2 = this;
                T4.n r3 = (T4.C2364n) r3
                androidx.paging.y r0 = r2.f32448c
                androidx.paging.A r1 = r2.f32446a
                androidx.paging.y r2 = r2.f32447b
                T4.n r2 = androidx.paging.A.a(r1, r3, r2, r0)
                return r2
        }
    }

    public A() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.f32443a = r0
            r0 = 0
            Qj.y0 r0 = Qj.z0.a(r0)
            r1.f32444b = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r1.f32445c = r0
            return
    }

    public static final T4.C2364n a(androidx.paging.A r10, T4.C2364n r11, androidx.paging.C2951y r12, androidx.paging.C2951y r13) {
            r10.getClass()
            androidx.paging.x$c r10 = androidx.paging.AbstractC2950x.c.f32877c
            if (r11 == 0) goto Lb
            androidx.paging.x r0 = r11.f21023a
            if (r0 != 0) goto Lc
        Lb:
            r0 = r10
        Lc:
            androidx.paging.x r1 = r12.f32879a
            r2 = 0
            if (r13 == 0) goto L14
            androidx.paging.x r3 = r13.f32879a
            goto L15
        L14:
            r3 = r2
        L15:
            androidx.paging.x r5 = b(r0, r1, r1, r3)
            if (r11 == 0) goto L1f
            androidx.paging.x r0 = r11.f21024b
            if (r0 != 0) goto L20
        L1f:
            r0 = r10
        L20:
            if (r13 == 0) goto L25
            androidx.paging.x r1 = r13.f32880b
            goto L26
        L25:
            r1 = r2
        L26:
            androidx.paging.x r3 = r12.f32879a
            androidx.paging.x r4 = r12.f32880b
            androidx.paging.x r6 = b(r0, r3, r4, r1)
            if (r11 == 0) goto L36
            androidx.paging.x r11 = r11.f21025c
            if (r11 != 0) goto L35
            goto L36
        L35:
            r10 = r11
        L36:
            if (r13 == 0) goto L3a
            androidx.paging.x r2 = r13.f32881c
        L3a:
            androidx.paging.x r11 = r12.f32881c
            androidx.paging.x r7 = b(r10, r3, r11, r2)
            T4.n r4 = new T4.n
            r8 = r12
            r9 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            return r4
    }

    public static androidx.paging.AbstractC2950x b(androidx.paging.AbstractC2950x r0, androidx.paging.AbstractC2950x r1, androidx.paging.AbstractC2950x r2, androidx.paging.AbstractC2950x r3) {
            if (r3 != 0) goto L3
            return r2
        L3:
            boolean r2 = r0 instanceof androidx.paging.AbstractC2950x.b
            if (r2 == 0) goto L16
            boolean r1 = r1 instanceof androidx.paging.AbstractC2950x.c
            if (r1 == 0) goto L10
            boolean r1 = r3 instanceof androidx.paging.AbstractC2950x.c
            if (r1 == 0) goto L10
            return r3
        L10:
            boolean r1 = r3 instanceof androidx.paging.AbstractC2950x.a
            if (r1 == 0) goto L15
            return r3
        L15:
            return r0
        L16:
            return r3
    }

    public final void c(p308oi.l<? super T4.C2364n, T4.C2364n> r5) {
            r4 = this;
        L0:
            Qj.y0 r0 = r4.f32444b
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            T4.n r2 = (T4.C2364n) r2
            java.lang.Object r3 = r5.invoke(r2)
            T4.n r3 = (T4.C2364n) r3
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L33
            boolean r0 = r0.compareAndSet(r1, r3)
            if (r0 == 0) goto L0
            if (r3 == 0) goto L33
            java.util.concurrent.CopyOnWriteArrayList<oi.l<T4.n, kotlin.Unit>> r4 = r4.f32443a
            java.util.Iterator r4 = r4.iterator()
        L23:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L33
            java.lang.Object r5 = r4.next()
            oi.l r5 = (p308oi.l) r5
            r5.invoke(r3)
            goto L23
        L33:
            return
    }

    public final void d(androidx.paging.C2951y r2, androidx.paging.C2951y r3) {
            r1 = this;
            java.lang.String r0 = "sourceLoadStates"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.paging.A$a r0 = new androidx.paging.A$a
            r0.<init>(r1, r2, r3)
            r1.c(r0)
            return
    }
}
