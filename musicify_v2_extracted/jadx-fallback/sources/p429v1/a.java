package p429v1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements android.view.ScrollCaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p447w1.y f77148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O1.k f77149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p429v1.a.InterfaceC0844a f77150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f77151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uj.C2505d f77152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A1.m f77153f;

    /* JADX INFO: renamed from: v1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0844a {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1", f = "ComposeScrollCaptureCallback.android.kt", l = {193}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f77154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p429v1.a f77155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.Runnable f77156c;

        public b(p429v1.a r1, java.lang.Runnable r2, kotlin.coroutines.Continuation<? super v1.a.b> r3) {
                r0 = this;
                r0.f77155b = r1
                r0.f77156c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                v1.a$b r2 = new v1.a$b
                v1.a r0 = r1.f77155b
                java.lang.Runnable r1 = r1.f77156c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                v1.a$b r0 = (v1.a.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f77154a
                v1.a r2 = r4.f77155b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L2e
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                A1.m r5 = r2.f77153f
                r4.f77154a = r3
                float r1 = r5.f142b
                r3 = 0
                float r3 = r3 - r1
                java.lang.Object r5 = r5.b(r3, r4)
                if (r5 != r0) goto L29
                goto L2b
            L29:
                kotlin.Unit r5 = kotlin.Unit.f62964a
            L2b:
                if (r5 != r0) goto L2e
                return r0
            L2e:
                v1.a$a r5 = r2.f77150c
                r5.a()
                java.lang.Runnable r4 = r4.f77156c
                r4.run()
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1", f = "ComposeScrollCaptureCallback.android.kt", l = {121}, m = "invokeSuspend", v = 1)
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f77157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p429v1.a f77158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.view.ScrollCaptureSession f77159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.graphics.Rect f77160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.util.function.Consumer<android.graphics.Rect> f77161e;

        public c(p429v1.a r1, android.view.ScrollCaptureSession r2, android.graphics.Rect r3, java.util.function.Consumer<android.graphics.Rect> r4, kotlin.coroutines.Continuation<? super v1.a.c> r5) {
                r0 = this;
                r0.f77158b = r1
                r0.f77159c = r2
                r0.f77160d = r3
                r0.f77161e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                v1.a$c r0 = new v1.a$c
                android.view.ScrollCaptureSession r2 = r6.f77159c
                android.graphics.Rect r3 = r6.f77160d
                java.util.function.Consumer<android.graphics.Rect> r4 = r6.f77161e
                v1.a r1 = r6.f77158b
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                v1.a$c r0 = (v1.a.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f77157a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L34
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                android.view.ScrollCaptureSession r8 = r7.f77159c
                O1.k r1 = new O1.k
                android.graphics.Rect r3 = r7.f77160d
                int r4 = r3.left
                int r5 = r3.top
                int r6 = r3.right
                int r3 = r3.bottom
                r1.<init>(r4, r5, r6, r3)
                r7.f77157a = r2
                v1.a r2 = r7.f77158b
                java.lang.Object r8 = p429v1.a.a(r2, r8, r1, r7)
                if (r8 != r0) goto L34
                return r0
            L34:
                O1.k r8 = (O1.k) r8
                android.graphics.Rect r8 = com.apple.android.music.library3.librarypin.q.p(r8)
                java.util.function.Consumer<android.graphics.Rect> r7 = r7.f77161e
                r7.accept(r8)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public a(p447w1.y r1, O1.k r2, Uj.C2505d r3, p429v1.a.InterfaceC0844a r4, androidx.compose.ui.platform.a r5) {
            r0 = this;
            r0.<init>()
            r0.f77148a = r1
            r0.f77149b = r2
            r0.f77150c = r4
            r0.f77151d = r5
            v1.f r1 = p429v1.f.f77174a
            Uj.d r4 = new Uj.d
            ei.e r3 = r3.getCoroutineContext()
            ei.e r1 = r3.plus(r1)
            r4.<init>(r1)
            r0.f77152e = r4
            A1.m r1 = new A1.m
            int r2 = r2.b()
            v1.d r3 = new v1.d
            r4 = 0
            r3.<init>(r0, r4)
            r1.<init>(r2, r3)
            r0.f77153f = r1
            return
    }

    public static final java.lang.Object a(p429v1.a r11, android.view.ScrollCaptureSession r12, O1.k r13, p150gi.c r14) {
            boolean r0 = r14 instanceof p429v1.b
            if (r0 == 0) goto L13
            r0 = r14
            v1.b r0 = (p429v1.b) r0
            int r1 = r0.f77168g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f77168g = r1
            goto L18
        L13:
            v1.b r0 = new v1.b
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.f77166e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f77168g
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L66
            if (r2 == r5) goto L52
            if (r2 == r4) goto L42
            if (r2 != r3) goto L3a
            int r12 = r0.f77165d
            int r13 = r0.f77164c
            O1.k r1 = r0.f77163b
            java.lang.Object r0 = r0.f77162a
            android.view.ScrollCaptureSession r0 = J3.C1345j0.e(r0)
            p020ai.r.b(r14)
            goto Lca
        L3a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L42:
            int r12 = r0.f77165d
            int r13 = r0.f77164c
            O1.k r2 = r0.f77163b
            java.lang.Object r4 = r0.f77162a
            android.view.ScrollCaptureSession r4 = J3.C1345j0.e(r4)
            p020ai.r.b(r14)
            goto Lad
        L52:
            int r12 = r0.f77165d
            int r13 = r0.f77164c
            O1.k r2 = r0.f77163b
            java.lang.Object r4 = r0.f77162a
            android.view.ScrollCaptureSession r4 = J3.C1345j0.e(r4)
            p020ai.r.b(r14)
            r6 = r12
            r14 = r13
            r13 = r2
            r12 = r4
            goto La9
        L66:
            p020ai.r.b(r14)
            int r14 = r13.f14403b
            A1.m r2 = r11.f77153f
            r0.f77162a = r12
            r0.f77163b = r13
            r0.f77164c = r14
            int r6 = r13.f14405d
            r0.f77165d = r6
            r0.f77168g = r5
            if (r14 > r6) goto L14c
            int r5 = r6 - r14
            int r7 = r2.f141a
            if (r5 > r7) goto L13a
            float r8 = (float) r14
            float r9 = r2.f142b
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 < 0) goto L92
            float r8 = (float) r6
            float r10 = (float) r7
            float r10 = r10 + r9
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 > 0) goto L92
            kotlin.Unit r2 = kotlin.Unit.f62964a
            goto La6
        L92:
            int r5 = r5 / r4
            int r5 = r5 + r14
            int r7 = r7 / r4
            int r5 = r5 - r7
            float r4 = (float) r5
            float r4 = r4 - r9
            java.lang.Object r2 = r2.b(r4, r0)
            if (r2 != r1) goto L9f
            goto La1
        L9f:
            kotlin.Unit r2 = kotlin.Unit.f62964a
        La1:
            if (r2 != r1) goto La4
            goto La6
        La4:
            kotlin.Unit r2 = kotlin.Unit.f62964a
        La6:
            if (r2 != r1) goto La9
            goto Lc7
        La9:
            r4 = r12
            r2 = r13
            r13 = r14
            r12 = r6
        Lad:
            r0.f77162a = r4
            r0.f77163b = r2
            r0.f77164c = r13
            r0.f77165d = r12
            r0.f77168g = r3
            ei.e r14 = r0.getContext()
            z0.k0 r14 = p506z0.C6987m0.a(r14)
            v1.c r3 = p429v1.c.f77169a
            java.lang.Object r14 = r14.o(r3, r0)
            if (r14 != r1) goto Lc8
        Lc7:
            return r1
        Lc8:
            r1 = r2
            r0 = r4
        Lca:
            A1.m r14 = r11.f77153f
            float r2 = r14.f142b
            int r2 = p347qi.a.b(r2)
            int r13 = r13 - r2
            int r14 = r14.f141a
            r2 = 0
            int r13 = p425ui.j.h(r13, r2, r14)
            A1.m r14 = r11.f77153f
            float r3 = r14.f142b
            int r3 = p347qi.a.b(r3)
            int r12 = r12 - r3
            int r14 = r14.f141a
            int r12 = p425ui.j.h(r12, r2, r14)
            int r14 = r1.f14402a
            if (r13 != r12) goto Lf0
            O1.k r11 = O1.k.f14401e
            return r11
        Lf0:
            android.view.Surface r2 = A1.i.d(r0)
            android.graphics.Canvas r2 = r2.lockHardwareCanvas()
            r2.save()     // Catch: java.lang.Throwable -> L131
            float r3 = (float) r14     // Catch: java.lang.Throwable -> L131
            float r3 = -r3
            float r4 = (float) r13     // Catch: java.lang.Throwable -> L131
            float r4 = -r4
            r2.translate(r3, r4)     // Catch: java.lang.Throwable -> L131
            O1.k r3 = r11.f77149b     // Catch: java.lang.Throwable -> L131
            int r4 = r3.f14402a     // Catch: java.lang.Throwable -> L131
            float r4 = (float) r4     // Catch: java.lang.Throwable -> L131
            float r4 = -r4
            int r3 = r3.f14403b     // Catch: java.lang.Throwable -> L131
            float r3 = (float) r3     // Catch: java.lang.Throwable -> L131
            float r3 = -r3
            r2.translate(r4, r3)     // Catch: java.lang.Throwable -> L131
            androidx.compose.ui.platform.a r3 = r11.f77151d     // Catch: java.lang.Throwable -> L131
            android.view.View r3 = r3.getRootView()     // Catch: java.lang.Throwable -> L131
            r3.draw(r2)     // Catch: java.lang.Throwable -> L131
            android.view.Surface r0 = A1.i.d(r0)
            r0.unlockCanvasAndPost(r2)
            A1.m r11 = r11.f77153f
            float r11 = r11.f142b
            int r11 = p347qi.a.b(r11)
            O1.k r0 = new O1.k
            int r13 = r13 + r11
            int r12 = r12 + r11
            int r11 = r1.f14404c
            r0.<init>(r14, r13, r11, r12)
            return r0
        L131:
            r11 = move-exception
            android.view.Surface r12 = A1.i.d(r0)
            r12.unlockCanvasAndPost(r2)
            throw r11
        L13a:
            java.lang.String r11 = "Expected range ("
            java.lang.String r12 = ") to be ≤ viewportSize="
            java.lang.String r11 = J3.r.d(r5, r7, r11, r12)
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L14c:
            r2.getClass()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Expected min="
            r11.<init>(r12)
            r11.append(r14)
            java.lang.String r12 = " ≤ max="
            r11.append(r12)
            r11.append(r6)
            java.lang.String r11 = r11.toString()
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
    }

    public final void onScrollCaptureEnd(java.lang.Runnable r5) {
            r4 = this;
            Uj.d r0 = r4.f77152e
            Nj.C0 r1 = Nj.C0.f13560a
            v1.a$b r2 = new v1.a$b
            r3 = 0
            r2.<init>(r4, r5, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final void onScrollCaptureImageRequest(android.view.ScrollCaptureSession r8, android.os.CancellationSignal r9, android.graphics.Rect r10, java.util.function.Consumer<android.graphics.Rect> r11) {
            r7 = this;
            Uj.d r0 = r7.f77152e
            v1.a$c r1 = new v1.a$c
            r6 = 0
            r2 = r7
            r3 = r8
            r4 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.J0 r7 = Nj.C1699g.c(r0, r8, r8, r1, r7)
            S0.u r8 = new S0.u
            r10 = 2
            r8.<init>(r9, r10)
            r7.G(r8)
            v1.e r8 = new v1.e
            r8.<init>(r7)
            r9.setOnCancelListener(r8)
            return
    }

    public final void onScrollCaptureSearch(android.os.CancellationSignal r1, java.util.function.Consumer<android.graphics.Rect> r2) {
            r0 = this;
            O1.k r0 = r0.f77149b
            android.graphics.Rect r0 = com.apple.android.music.library3.librarypin.q.p(r0)
            r2.accept(r0)
            return
    }

    public final void onScrollCaptureStart(android.view.ScrollCaptureSession r1, android.os.CancellationSignal r2, java.lang.Runnable r3) {
            r0 = this;
            A1.m r1 = r0.f77153f
            r2 = 0
            r1.f142b = r2
            v1.a$a r0 = r0.f77150c
            r0.b()
            r3.run()
            return
    }
}
