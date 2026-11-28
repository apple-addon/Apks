package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface i1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p312p1.i1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p1.i1.a f67930a = null;

        /* JADX INFO: renamed from: p1.i1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0795a extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p312p1.AbstractC5643a f67931a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p1.i1.a.b f67932b;

            public C0795a(p312p1.AbstractC5643a r1, p1.i1.a.b r2) {
                    r0 = this;
                    r0.f67931a = r1
                    r0.f67932b = r2
                    r1 = 0
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.a
            public final kotlin.Unit invoke() {
                    r1 = this;
                    p1.a r0 = r1.f67931a
                    p1.i1$a$b r1 = r1.f67932b
                    r0.removeOnAttachStateChangeListener(r1)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements android.view.View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p312p1.AbstractC5643a f67933a;

            public b(p312p1.AbstractC5643a r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f67933a = r1
                    return
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(android.view.View r1) {
                    r0 = this;
                    return
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(android.view.View r1) {
                    r0 = this;
                    p1.a r0 = r0.f67933a
                    r0.d()
                    return
            }
        }

        static {
                p1.i1$a r0 = new p1.i1$a
                r0.<init>()
                p1.i1.a.f67930a = r0
                return
        }

        @Override // p312p1.i1
        public final p308oi.a<kotlin.Unit> a(p312p1.AbstractC5643a r2) {
                r1 = this;
                p1.i1$a$b r1 = new p1.i1$a$b
                r1.<init>(r2)
                r2.addOnAttachStateChangeListener(r1)
                p1.i1$a$a r0 = new p1.i1$a$a
                r0.<init>(r2, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p312p1.i1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.AbstractC2922u f67934a;

        public b(com.apple.android.music.player2.FullScreenVideoActivity r1) {
                r0 = this;
                r0.<init>()
                androidx.lifecycle.D r1 = r1.f61764a
                r0.f67934a = r1
                return
        }

        @Override // p312p1.i1
        public final p308oi.a<kotlin.Unit> a(p312p1.AbstractC5643a r1) {
                r0 = this;
                androidx.lifecycle.u r0 = r0.f67934a
                p1.n1 r0 = p312p1.o1.a(r1, r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p312p1.i1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p1.i1.c f67935a = null;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p312p1.AbstractC5643a f67936a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p1.i1.c.ViewOnAttachStateChangeListenerC0796c f67937b;

            public a(p312p1.AbstractC5643a r1, p1.i1.c.ViewOnAttachStateChangeListenerC0796c r2) {
                    r0 = this;
                    r0.f67936a = r1
                    r0.f67937b = r2
                    r1 = 0
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.a
            public final kotlin.Unit invoke() {
                    r1 = this;
                    p1.a r0 = r1.f67936a
                    p1.i1$c$c r1 = r1.f67937b
                    r0.removeOnAttachStateChangeListener(r1)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F<p308oi.a<kotlin.Unit>> f67938a;

            public b(kotlin.jvm.internal.F<p308oi.a<kotlin.Unit>> r1) {
                    r0 = this;
                    r0.f67938a = r1
                    r1 = 0
                    r0.<init>(r1)
                    return
            }

            @Override // p308oi.a
            public final kotlin.Unit invoke() {
                    r0 = this;
                    kotlin.jvm.internal.F<oi.a<kotlin.Unit>> r0 = r0.f67938a
                    T r0 = r0.f62969a
                    oi.a r0 = (p308oi.a) r0
                    r0.invoke()
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        /* JADX INFO: renamed from: p1.i1$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class ViewOnAttachStateChangeListenerC0796c implements android.view.View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p312p1.AbstractC5643a f67939a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.F<p308oi.a<kotlin.Unit>> f67940b;

            public ViewOnAttachStateChangeListenerC0796c(p312p1.AbstractC5643a r1, kotlin.jvm.internal.F<p308oi.a<kotlin.Unit>> r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f67939a = r1
                    r0.f67940b = r2
                    return
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(android.view.View r3) {
                    r2 = this;
                    p1.a r3 = r2.f67939a
                    androidx.lifecycle.C r0 = Jc.a.b(r3)
                    if (r0 == 0) goto L18
                    androidx.lifecycle.u r0 = r0.getLifecycle()
                    p1.n1 r0 = p312p1.o1.a(r3, r0)
                    kotlin.jvm.internal.F<oi.a<kotlin.Unit>> r1 = r2.f67940b
                    r1.f62969a = r0
                    r3.removeOnAttachStateChangeListener(r2)
                    return
                L18:
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    java.lang.String r0 = "View tree for "
                    r2.<init>(r0)
                    r2.append(r3)
                    java.lang.String r3 = " has no ViewTreeLifecycleOwner"
                    r2.append(r3)
                    java.lang.String r2 = r2.toString()
                    p234l1.a.c(r2)
                    ai.h r2 = new ai.h
                    r2.<init>()
                    throw r2
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(android.view.View r1) {
                    r0 = this;
                    return
            }
        }

        static {
                p1.i1$c r0 = new p1.i1$c
                r0.<init>()
                p1.i1.c.f67935a = r0
                return
        }

        @Override // p312p1.i1
        public final p308oi.a<kotlin.Unit> a(p312p1.AbstractC5643a r3) {
                r2 = this;
                boolean r2 = r3.isAttachedToWindow()
                if (r2 == 0) goto L31
                androidx.lifecycle.C r2 = Jc.a.b(r3)
                if (r2 == 0) goto L15
                androidx.lifecycle.u r2 = r2.getLifecycle()
                p1.n1 r2 = p312p1.o1.a(r3, r2)
                return r2
            L15:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r0 = "View tree for "
                r2.<init>(r0)
                r2.append(r3)
                java.lang.String r3 = " has no ViewTreeLifecycleOwner"
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                p234l1.a.c(r2)
                ai.h r2 = new ai.h
                r2.<init>()
                throw r2
            L31:
                kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
                r2.<init>()
                p1.i1$c$c r0 = new p1.i1$c$c
                r0.<init>(r3, r2)
                r3.addOnAttachStateChangeListener(r0)
                p1.i1$c$a r1 = new p1.i1$c$a
                r1.<init>(r3, r0)
                r2.f62969a = r1
                p1.i1$c$b r3 = new p1.i1$c$b
                r3.<init>(r2)
                return r3
        }
    }

    p308oi.a<kotlin.Unit> a(p312p1.AbstractC5643a r1);
}
