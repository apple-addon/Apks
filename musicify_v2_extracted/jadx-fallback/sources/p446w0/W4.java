package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zj.c f78731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C0 f78732b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p446w0.N4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p446w0.InterfaceC6441k5 f78733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Nj.C1709l f78734b;

        public a(p446w0.InterfaceC6441k5 r1, Nj.C1709l r2) {
                r0 = this;
                r0.<init>()
                r0.f78733a = r1
                r0.f78734b = r2
                return
        }

        @Override // p446w0.N4
        public final p446w0.InterfaceC6441k5 a() {
                r0 = this;
                w0.k5 r0 = r0.f78733a
                return r0
        }

        @Override // p446w0.N4
        public final void b() {
                r1 = this;
                Nj.l r1 = r1.f78734b
                boolean r0 = r1.isActive()
                if (r0 == 0) goto Ld
                w0.j5 r0 = p446w0.EnumC6434j5.ActionPerformed
                r1.resumeWith(r0)
            Ld:
                return
        }

        @Override // p446w0.N4
        public final void dismiss() {
                r1 = this;
                Nj.l r1 = r1.f78734b
                boolean r0 = r1.isActive()
                if (r0 == 0) goto Ld
                w0.j5 r0 = p446w0.EnumC6434j5.Dismissed
                r1.resumeWith(r0)
            Ld:
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L26
            L3:
                if (r3 == 0) goto L28
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<w0.W4$a> r1 = w0.W4.a.class
                if (r1 == r0) goto Le
                goto L28
            Le:
                w0.W4$a r3 = (w0.W4.a) r3
                w0.k5 r0 = r2.f78733a
                w0.k5 r1 = r3.f78733a
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L1b
                goto L28
            L1b:
                Nj.l r2 = r2.f78734b
                Nj.l r3 = r3.f78734b
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L26
                goto L28
            L26:
                r2 = 1
                return r2
            L28:
                r2 = 0
                return r2
        }

        public final int hashCode() {
                r1 = this;
                w0.k5 r0 = r1.f78733a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                Nj.l r1 = r1.f78734b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p446w0.InterfaceC6441k5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f78735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p446w0.O4 f78736b;

        public b(java.lang.String r1, p446w0.O4 r2) {
                r0 = this;
                r0.<init>()
                r0.f78735a = r1
                r0.f78736b = r2
                return
        }

        @Override // p446w0.InterfaceC6441k5
        public final java.lang.String a() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p446w0.InterfaceC6441k5
        public final boolean b() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L22
            L3:
                if (r3 == 0) goto L24
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<w0.W4$b> r1 = w0.W4.b.class
                if (r1 == r0) goto Le
                goto L24
            Le:
                w0.W4$b r3 = (w0.W4.b) r3
                java.lang.String r0 = r2.f78735a
                java.lang.String r1 = r3.f78735a
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L1b
                goto L24
            L1b:
                w0.O4 r2 = r2.f78736b
                w0.O4 r3 = r3.f78736b
                if (r2 == r3) goto L22
                goto L24
            L22:
                r2 = 1
                return r2
            L24:
                r2 = 0
                return r2
        }

        @Override // p446w0.InterfaceC6441k5
        public final p446w0.O4 getDuration() {
                r0 = this;
                w0.O4 r0 = r0.f78736b
                return r0
        }

        @Override // p446w0.InterfaceC6441k5
        public final java.lang.String getMessage() {
                r0 = this;
                java.lang.String r0 = r0.f78735a
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f78735a
                int r0 = r0.hashCode()
                int r0 = r0 * 961
                r1 = 0
                r2 = 31
                int r0 = F9.j.b(r0, r2, r1)
                w0.O4 r3 = r3.f78736b
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }
    }

    public W4() {
            r1 = this;
            r1.<init>()
            Zj.c r0 = Zj.d.a()
            r1.f78731a = r0
            r0 = 0
            z0.C0 r0 = C4.f.h(r0)
            r1.f78732b = r0
            return
    }

    public final java.lang.Object a(w0.W4.b r8, kotlin.coroutines.Continuation r9) {
            r7 = this;
            boolean r0 = r9 instanceof p446w0.X4
            if (r0 == 0) goto L13
            r0 = r9
            w0.X4 r0 = (p446w0.X4) r0
            int r1 = r0.f78769e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f78769e = r1
            goto L18
        L13:
            w0.X4 r0 = new w0.X4
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f78767c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f78769e
            z0.C0 r3 = r7.f78732b
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L41
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            Zj.a r7 = r0.f78766b
            p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L2f
            goto L74
        L2f:
            r8 = move-exception
            goto L7b
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            Zj.a r7 = r0.f78766b
            w0.k5 r8 = r0.f78765a
            p020ai.r.b(r9)
            goto L53
        L41:
            p020ai.r.b(r9)
            r0.f78765a = r8
            Zj.c r7 = r7.f78731a
            r0.f78766b = r7
            r0.f78769e = r5
            java.lang.Object r9 = r7.a(r0)
            if (r9 != r1) goto L53
            goto L73
        L53:
            r0.f78765a = r8     // Catch: java.lang.Throwable -> L2f
            r0.f78766b = r7     // Catch: java.lang.Throwable -> L2f
            r0.f78769e = r4     // Catch: java.lang.Throwable -> L2f
            Nj.l r9 = new Nj.l     // Catch: java.lang.Throwable -> L2f
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)     // Catch: java.lang.Throwable -> L2f
            r9.<init>(r5, r0)     // Catch: java.lang.Throwable -> L2f
            r9.s()     // Catch: java.lang.Throwable -> L2f
            w0.W4$a r0 = new w0.W4$a     // Catch: java.lang.Throwable -> L2f
            r0.<init>(r8, r9)     // Catch: java.lang.Throwable -> L2f
            r3.setValue(r0)     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r9 = r9.r()     // Catch: java.lang.Throwable -> L2f
            if (r9 != r1) goto L74
        L73:
            return r1
        L74:
            r3.setValue(r6)     // Catch: java.lang.Throwable -> L7f
            r7.b(r6)
            return r9
        L7b:
            r3.setValue(r6)     // Catch: java.lang.Throwable -> L7f
            throw r8     // Catch: java.lang.Throwable -> L7f
        L7f:
            r8 = move-exception
            r7.b(r6)
            throw r8
    }
}
