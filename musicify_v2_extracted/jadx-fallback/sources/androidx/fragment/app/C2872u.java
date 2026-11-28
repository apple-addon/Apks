package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2872u {

    /* JADX INFO: renamed from: androidx.fragment.app.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.animation.Animation f31150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.animation.Animator f31151b;

        public a(android.animation.Animator r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f31150a = r0
                r1.f31151b = r2
                return
        }

        public a(android.view.animation.Animation r1) {
                r0 = this;
                r0.<init>()
                r0.f31150a = r1
                r1 = 0
                r0.f31151b = r1
                return
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends android.view.animation.AnimationSet implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.ViewGroup f31152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.view.View f31153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f31154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f31155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f31156e;

        public b(android.view.animation.Animation r2, android.view.ViewGroup r3, android.view.View r4) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r0 = 1
                r1.f31156e = r0
                r1.f31152a = r3
                r1.f31153b = r4
                r1.addAnimation(r2)
                r3.post(r1)
                return
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public final boolean getTransformation(long r3, android.view.animation.Transformation r5) {
                r2 = this;
                r0 = 1
                r2.f31156e = r0
                boolean r1 = r2.f31154c
                if (r1 == 0) goto Lb
                boolean r2 = r2.f31155d
                r2 = r2 ^ r0
                return r2
            Lb:
                boolean r3 = super.getTransformation(r3, r5)
                if (r3 != 0) goto L18
                r2.f31154c = r0
                android.view.ViewGroup r3 = r2.f31152a
                p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r3, r2)
            L18:
                return r0
        }

        @Override // android.view.animation.Animation
        public final boolean getTransformation(long r3, android.view.animation.Transformation r5, float r6) {
                r2 = this;
                r0 = 1
                r2.f31156e = r0
                boolean r1 = r2.f31154c
                if (r1 == 0) goto Lb
                boolean r2 = r2.f31155d
                r2 = r2 ^ r0
                return r2
            Lb:
                boolean r3 = super.getTransformation(r3, r5, r6)
                if (r3 != 0) goto L18
                r2.f31154c = r0
                android.view.ViewGroup r3 = r2.f31152a
                p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r3, r2)
            L18:
                return r0
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                boolean r0 = r2.f31154c
                android.view.ViewGroup r1 = r2.f31152a
                if (r0 != 0) goto L11
                boolean r0 = r2.f31156e
                if (r0 == 0) goto L11
                r0 = 0
                r2.f31156e = r0
                r1.post(r2)
                return
            L11:
                android.view.View r0 = r2.f31153b
                r1.endViewTransition(r0)
                r0 = 1
                r2.f31155d = r0
                return
        }
    }

    public static int a(android.content.Context r1, int r2) {
            r0 = 16973825(0x1030001, float:2.4060903E-38)
            int[] r2 = new int[]{r2}
            android.content.res.TypedArray r1 = r1.obtainStyledAttributes(r0, r2)
            r2 = 0
            r0 = -1
            int r2 = r1.getResourceId(r2, r0)
            r1.recycle()
            return r2
    }
}
