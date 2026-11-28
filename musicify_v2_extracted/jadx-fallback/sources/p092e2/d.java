package p092e2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends X1.j {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p092e2.d {
        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setAlpha(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends p092e2.d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public android.util.SparseArray<androidx.constraintlayout.widget.a> f57087f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float[] f57088g;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // X1.j
        public final void b(float r1, int r2) {
                r0 = this;
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = "don't call for custom attribute call setPoint(pos, ConstraintAttribute)"
                r0.<init>(r1)
                throw r0
        }

        @Override // X1.j
        public final void c(int r13) {
                r12 = this;
                android.util.SparseArray<androidx.constraintlayout.widget.a> r0 = r12.f57087f
                int r1 = r0.size()
                r2 = 0
                java.lang.Object r3 = r0.valueAt(r2)
                androidx.constraintlayout.widget.a r3 = (androidx.constraintlayout.widget.a) r3
                int r3 = r3.c()
                double[] r4 = new double[r1]
                float[] r5 = new float[r3]
                r12.f57088g = r5
                r5 = 2
                int[] r5 = new int[r5]
                r6 = 1
                r5[r6] = r3
                r5[r2] = r1
                java.lang.Class r3 = java.lang.Double.TYPE
                java.lang.Object r3 = java.lang.reflect.Array.newInstance(r3, r5)
                double[][] r3 = (double[][]) r3
                r5 = r2
            L28:
                if (r5 >= r1) goto L55
                int r6 = r0.keyAt(r5)
                java.lang.Object r7 = r0.valueAt(r5)
                androidx.constraintlayout.widget.a r7 = (androidx.constraintlayout.widget.a) r7
                double r8 = (double) r6
                r10 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
                double r8 = r8 * r10
                r4[r5] = r8
                float[] r6 = r12.f57088g
                r7.b(r6)
                r6 = r2
            L43:
                float[] r7 = r12.f57088g
                int r8 = r7.length
                if (r6 >= r8) goto L52
                r8 = r3[r5]
                r7 = r7[r6]
                double r9 = (double) r7
                r8[r6] = r9
                int r6 = r6 + 1
                goto L43
            L52:
                int r5 = r5 + 1
                goto L28
            L55:
                X1.b r13 = X1.b.a(r13, r4, r3)
                r12.f25449a = r13
                return
        }

        @Override // p092e2.d
        public final void d(android.view.View r4, float r5) {
                r3 = this;
                X1.b r0 = r3.f25449a
                double r1 = (double) r5
                float[] r5 = r3.f57088g
                r0.d(r1, r5)
                android.util.SparseArray<androidx.constraintlayout.widget.a> r5 = r3.f57087f
                r0 = 0
                java.lang.Object r5 = r5.valueAt(r0)
                androidx.constraintlayout.widget.a r5 = (androidx.constraintlayout.widget.a) r5
                float[] r3 = r3.f57088g
                p092e2.a.b(r5, r4, r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends p092e2.d {
        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setElevation(r0)
                return
        }
    }

    /* JADX INFO: renamed from: e2.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0666d extends p092e2.d {
        public C0666d() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends p092e2.d {
        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setPivotX(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends p092e2.d {
        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setPivotY(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends p092e2.d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f57089f;

        @Override // p092e2.d
        public final void d(android.view.View r4, float r5) {
                r3 = this;
                boolean r0 = r4 instanceof p113f2.q
                if (r0 == 0) goto Le
                f2.q r4 = (p113f2.q) r4
                float r3 = r3.a(r5)
                r4.setProgress(r3)
                return
            Le:
                boolean r0 = r3.f57089f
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
                r3.f57089f = r0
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
    public static class h extends p092e2.d {
        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setRotation(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends p092e2.d {
        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setRotationX(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j extends p092e2.d {
        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setRotationY(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k extends p092e2.d {
        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setScaleX(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends p092e2.d {
        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setScaleY(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class m extends p092e2.d {
        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setTranslationX(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class n extends p092e2.d {
        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setTranslationY(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class o extends p092e2.d {
        @Override // p092e2.d
        public final void d(android.view.View r1, float r2) {
                r0 = this;
                float r0 = r0.a(r2)
                r1.setTranslationZ(r0)
                return
        }
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void d(android.view.View r1, float r2);
}
