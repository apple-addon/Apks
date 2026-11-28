package p092e2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends X1.e {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p092e2.c {
        @Override // p092e2.c
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setAlpha(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends p092e2.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float[] f57084g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.constraintlayout.widget.a f57085h;

        public b() {
                r1 = this;
                r1.<init>()
                r0 = 1
                float[] r0 = new float[r0]
                r1.f57084g = r0
                return
        }

        @Override // X1.e
        public final void b(androidx.constraintlayout.widget.a r1) {
                r0 = this;
                r0.f57085h = r1
                return
        }

        @Override // p092e2.c
        public final void d(android.view.View r3, float r4) {
                r2 = this;
                r0 = 0
                float r4 = r2.a(r4)
                float[] r1 = r2.f57084g
                r1[r0] = r4
                androidx.constraintlayout.widget.a r2 = r2.f57085h
                p092e2.a.b(r2, r3, r1)
                return
        }
    }

    /* JADX INFO: renamed from: e2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0665c extends p092e2.c {
        @Override // p092e2.c
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setElevation(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends p092e2.c {
        public d() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // p092e2.c
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends p092e2.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f57086g;

        @Override // p092e2.c
        public final void d(android.view.View r4, float r5) {
                r3 = this;
                boolean r0 = r4 instanceof p113f2.q
                if (r0 == 0) goto Le
                f2.q r4 = (p113f2.q) r4
                float r3 = r3.a(r5)
                r4.setProgress(r3)
                return
            Le:
                boolean r0 = r3.f57086g
                if (r0 == 0) goto L13
                goto L39
            L13:
                java.lang.Class r0 = r4.getClass()     // Catch: java.lang.NoSuchMethodException -> L24
                java.lang.String r1 = "setProgress"
                java.lang.Class r2 = java.lang.Float.TYPE     // Catch: java.lang.NoSuchMethodException -> L24
                java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.NoSuchMethodException -> L24
                java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L24
                goto L28
            L24:
                r0 = 1
                r3.f57086g = r0
                r0 = 0
            L28:
                if (r0 == 0) goto L39
                float r3 = r3.a(r5)     // Catch: java.lang.Throwable -> L39
                java.lang.Float r3 = java.lang.Float.valueOf(r3)     // Catch: java.lang.Throwable -> L39
                java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L39
                r0.invoke(r4, r3)     // Catch: java.lang.Throwable -> L39
            L39:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends p092e2.c {
        @Override // p092e2.c
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setRotation(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends p092e2.c {
        @Override // p092e2.c
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setRotationX(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends p092e2.c {
        @Override // p092e2.c
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setRotationY(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends p092e2.c {
        @Override // p092e2.c
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setScaleX(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j extends p092e2.c {
        @Override // p092e2.c
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setScaleY(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k extends p092e2.c {
        @Override // p092e2.c
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setTranslationX(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends p092e2.c {
        @Override // p092e2.c
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setTranslationY(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class m extends p092e2.c {
        @Override // p092e2.c
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setTranslationZ(r0)
                return
        }
    }

    public c() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f25418c = r0
            r1 = 0
            r2.f25419d = r1
            r2.f25420e = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f25421f = r0
            return
    }

    public abstract void d(android.view.View r1, float r2);
}
