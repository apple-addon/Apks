package p092e2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends X1.o {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p092e2.e {
        @Override // p092e2.e
        public final boolean e(float r1, long r2, M0.k r4, android.view.View r5) {
                r0 = this;
                float r1 = r0.d(r1, r2, r4, r5)
                r5.setAlpha(r1)
                boolean r0 = r0.f25484h
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends p092e2.e {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public java.lang.String f57090i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public android.util.SparseArray<androidx.constraintlayout.widget.a> f57091j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public android.util.SparseArray<float[]> f57092k;
        public float[] l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float[] f57093m;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // X1.o
        public final void b(float r1, float r2, float r3, int r4, int r5) {
                r0 = this;
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = "don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)"
                r0.<init>(r1)
                throw r0
        }

        @Override // X1.o
        public final void c(int r17) {
                r16 = this;
                r0 = r16
                android.util.SparseArray<androidx.constraintlayout.widget.a> r1 = r0.f57091j
                int r2 = r1.size()
                r3 = 0
                java.lang.Object r4 = r1.valueAt(r3)
                androidx.constraintlayout.widget.a r4 = (androidx.constraintlayout.widget.a) r4
                int r4 = r4.c()
                double[] r5 = new double[r2]
                int r6 = r4 + 2
                float[] r7 = new float[r6]
                r0.l = r7
                float[] r7 = new float[r4]
                r0.f57093m = r7
                r7 = 2
                int[] r7 = new int[r7]
                r8 = 1
                r7[r8] = r6
                r7[r3] = r2
                java.lang.Class r6 = java.lang.Double.TYPE
                java.lang.Object r6 = java.lang.reflect.Array.newInstance(r6, r7)
                double[][] r6 = (double[][]) r6
                r7 = r3
            L30:
                if (r7 >= r2) goto L73
                int r9 = r1.keyAt(r7)
                java.lang.Object r10 = r1.valueAt(r7)
                androidx.constraintlayout.widget.a r10 = (androidx.constraintlayout.widget.a) r10
                android.util.SparseArray<float[]> r11 = r0.f57092k
                java.lang.Object r11 = r11.valueAt(r7)
                float[] r11 = (float[]) r11
                double r12 = (double) r9
                r14 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
                double r12 = r12 * r14
                r5[r7] = r12
                float[] r9 = r0.l
                r10.b(r9)
                r9 = r3
            L53:
                float[] r10 = r0.l
                int r12 = r10.length
                if (r9 >= r12) goto L62
                r12 = r6[r7]
                r10 = r10[r9]
                double r13 = (double) r10
                r12[r9] = r13
                int r9 = r9 + 1
                goto L53
            L62:
                r9 = r6[r7]
                r10 = r11[r3]
                double r12 = (double) r10
                r9[r4] = r12
                int r10 = r4 + 1
                r11 = r11[r8]
                double r11 = (double) r11
                r9[r10] = r11
                int r7 = r7 + 1
                goto L30
            L73:
                r7 = r17
                X1.b r1 = X1.b.a(r7, r5, r6)
                r0.f25477a = r1
                return
        }

        @Override // p092e2.e
        public final boolean e(float r11, long r12, M0.k r14, android.view.View r15) {
                r10 = this;
                X1.b r0 = r10.f25477a
                double r1 = (double) r11
                float[] r11 = r10.l
                r0.d(r1, r11)
                float[] r11 = r10.l
                int r0 = r11.length
                int r0 = r0 + (-2)
                r0 = r11[r0]
                int r1 = r11.length
                r2 = 1
                int r1 = r1 - r2
                r11 = r11[r1]
                long r3 = r10.last_time
                long r3 = r12 - r3
                float r1 = r10.last_cycle
                boolean r1 = java.lang.Float.isNaN(r1)
                r5 = 0
                if (r1 == 0) goto L33
                java.lang.String r1 = r10.f57090i
                float r14 = r14.f(r15, r1)
                r10.last_cycle = r14
                float r14 = r10.last_cycle
                boolean r14 = java.lang.Float.isNaN(r14)
                if (r14 == 0) goto L33
                r10.last_cycle = r5
            L33:
                float r14 = r10.last_cycle
                double r6 = (double) r14
                double r3 = (double) r3
                r8 = 4472406533629990549(0x3e112e0be826d695, double:1.0E-9)
                double r3 = r3 * r8
                double r8 = (double) r0
                double r3 = r3 * r8
                double r3 = r3 + r6
                r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                double r3 = r3 % r6
                float r14 = (float) r3
                r10.last_cycle = r14
                r10.last_time = r12
                float r12 = r10.last_cycle
                float r12 = r10.a(r12)
                r13 = 0
                r10.f25484h = r13
                r14 = r13
            L52:
                float[] r1 = r10.f57093m
                int r3 = r1.length
                if (r14 >= r3) goto L71
                boolean r3 = r10.f25484h
                float[] r4 = r10.l
                r4 = r4[r14]
                double r6 = (double) r4
                r8 = 0
                int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r6 == 0) goto L66
                r6 = r2
                goto L67
            L66:
                r6 = r13
            L67:
                r3 = r3 | r6
                r10.f25484h = r3
                float r4 = r4 * r12
                float r4 = r4 + r11
                r1[r14] = r4
                int r14 = r14 + 1
                goto L52
            L71:
                android.util.SparseArray<androidx.constraintlayout.widget.a> r11 = r10.f57091j
                java.lang.Object r11 = r11.valueAt(r13)
                androidx.constraintlayout.widget.a r11 = (androidx.constraintlayout.widget.a) r11
                float[] r12 = r10.f57093m
                p092e2.a.b(r11, r15, r12)
                int r11 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r11 == 0) goto L84
                r10.f25484h = r2
            L84:
                boolean r10 = r10.f25484h
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends p092e2.e {
        @Override // p092e2.e
        public final boolean e(float r1, long r2, M0.k r4, android.view.View r5) {
                r0 = this;
                float r1 = r0.d(r1, r2, r4, r5)
                r5.setElevation(r1)
                boolean r0 = r0.f25484h
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends p092e2.e {
        public d() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // p092e2.e
        public final boolean e(float r1, long r2, M0.k r4, android.view.View r5) {
                r0 = this;
                boolean r0 = r0.f25484h
                return r0
        }
    }

    /* JADX INFO: renamed from: e2.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0667e extends p092e2.e {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f57094i;

        @Override // p092e2.e
        public final boolean e(float r4, long r5, M0.k r7, android.view.View r8) {
                r3 = this;
                boolean r0 = r8 instanceof p113f2.q
                if (r0 == 0) goto Lf
                r0 = r8
                f2.q r0 = (p113f2.q) r0
                float r4 = r3.d(r4, r5, r7, r8)
                r0.setProgress(r4)
                goto L3b
            Lf:
                boolean r0 = r3.f57094i
                if (r0 == 0) goto L15
                r3 = 0
                return r3
            L15:
                java.lang.Class r0 = r8.getClass()     // Catch: java.lang.NoSuchMethodException -> L26
                java.lang.String r1 = "setProgress"
                java.lang.Class r2 = java.lang.Float.TYPE     // Catch: java.lang.NoSuchMethodException -> L26
                java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.NoSuchMethodException -> L26
                java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch: java.lang.NoSuchMethodException -> L26
                goto L2a
            L26:
                r0 = 1
                r3.f57094i = r0
                r0 = 0
            L2a:
                if (r0 == 0) goto L3b
                float r4 = r3.d(r4, r5, r7, r8)     // Catch: java.lang.Throwable -> L3b
                java.lang.Float r4 = java.lang.Float.valueOf(r4)     // Catch: java.lang.Throwable -> L3b
                java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: java.lang.Throwable -> L3b
                r0.invoke(r8, r4)     // Catch: java.lang.Throwable -> L3b
            L3b:
                boolean r3 = r3.f25484h
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends p092e2.e {
        @Override // p092e2.e
        public final boolean e(float r1, long r2, M0.k r4, android.view.View r5) {
                r0 = this;
                float r1 = r0.d(r1, r2, r4, r5)
                r5.setRotation(r1)
                boolean r0 = r0.f25484h
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends p092e2.e {
        @Override // p092e2.e
        public final boolean e(float r1, long r2, M0.k r4, android.view.View r5) {
                r0 = this;
                float r1 = r0.d(r1, r2, r4, r5)
                r5.setRotationX(r1)
                boolean r0 = r0.f25484h
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends p092e2.e {
        @Override // p092e2.e
        public final boolean e(float r1, long r2, M0.k r4, android.view.View r5) {
                r0 = this;
                float r1 = r0.d(r1, r2, r4, r5)
                r5.setRotationY(r1)
                boolean r0 = r0.f25484h
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends p092e2.e {
        @Override // p092e2.e
        public final boolean e(float r1, long r2, M0.k r4, android.view.View r5) {
                r0 = this;
                float r1 = r0.d(r1, r2, r4, r5)
                r5.setScaleX(r1)
                boolean r0 = r0.f25484h
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j extends p092e2.e {
        @Override // p092e2.e
        public final boolean e(float r1, long r2, M0.k r4, android.view.View r5) {
                r0 = this;
                float r1 = r0.d(r1, r2, r4, r5)
                r5.setScaleY(r1)
                boolean r0 = r0.f25484h
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k extends p092e2.e {
        @Override // p092e2.e
        public final boolean e(float r1, long r2, M0.k r4, android.view.View r5) {
                r0 = this;
                float r1 = r0.d(r1, r2, r4, r5)
                r5.setTranslationX(r1)
                boolean r0 = r0.f25484h
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends p092e2.e {
        @Override // p092e2.e
        public final boolean e(float r1, long r2, M0.k r4, android.view.View r5) {
                r0 = this;
                float r1 = r0.d(r1, r2, r4, r5)
                r5.setTranslationY(r1)
                boolean r0 = r0.f25484h
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class m extends p092e2.e {
        @Override // p092e2.e
        public final boolean e(float r1, long r2, M0.k r4, android.view.View r5) {
                r0 = this;
                float r1 = r0.d(r1, r2, r4, r5)
                r5.setTranslationZ(r1)
                boolean r0 = r0.f25484h
                return r0
        }
    }

    public e() {
            r5 = this;
            r5.<init>()
            r0 = 0
            r5.f25478b = r0
            r1 = 10
            int[] r2 = new int[r1]
            r5.f25479c = r2
            r2 = 2
            int[] r2 = new int[r2]
            r3 = 1
            r4 = 3
            r2[r3] = r4
            r2[r0] = r1
            java.lang.Class r1 = java.lang.Float.TYPE
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r2)
            float[][] r1 = (float[][]) r1
            r5.f25480d = r1
            float[] r1 = new float[r4]
            r5.f25483g = r1
            r5.f25484h = r0
            return
    }

    public final float d(float r19, long r20, M0.k r22, android.view.View r23) {
            r18 = this;
            r0 = r18
            r1 = r20
            r3 = r22
            r4 = r23
            X1.b r5 = r0.f25477a
            r6 = r19
            double r6 = (double) r6
            float[] r8 = r0.f25483g
            r5.d(r6, r8)
            float[] r5 = r0.f25483g
            r6 = 1
            r7 = r5[r6]
            r8 = 0
            int r9 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            r10 = 2
            r11 = 0
            if (r9 != 0) goto L23
            r0.f25484h = r11
            r0 = r5[r10]
            return r0
        L23:
            float r5 = r0.last_cycle
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L3d
            java.lang.String r5 = r0.f25482f
            float r5 = r3.f(r4, r5)
            r0.last_cycle = r5
            float r5 = r0.last_cycle
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 == 0) goto L3d
            r0.last_cycle = r8
        L3d:
            long r12 = r0.last_time
            long r12 = r1 - r12
            float r5 = r0.last_cycle
            double r14 = (double) r5
            double r12 = (double) r12
            r16 = 4472406533629990549(0x3e112e0be826d695, double:1.0E-9)
            double r12 = r12 * r16
            r19 = r8
            r5 = r9
            double r8 = (double) r7
            double r12 = r12 * r8
            double r12 = r12 + r14
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r12 = r12 % r7
            float r7 = (float) r12
            r0.last_cycle = r7
            java.lang.String r7 = r0.f25482f
            float r8 = r0.last_cycle
            java.lang.Object r3 = r3.f11891a
            java.util.HashMap r3 = (java.util.HashMap) r3
            boolean r9 = r3.containsKey(r4)
            if (r9 != 0) goto L76
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            float[] r12 = new float[r6]
            r12[r11] = r8
            r9.put(r7, r12)
            r3.put(r4, r9)
            goto Laa
        L76:
            java.lang.Object r9 = r3.get(r4)
            java.util.HashMap r9 = (java.util.HashMap) r9
            if (r9 != 0) goto L83
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
        L83:
            boolean r12 = r9.containsKey(r7)
            if (r12 != 0) goto L94
            float[] r12 = new float[r6]
            r12[r11] = r8
            r9.put(r7, r12)
            r3.put(r4, r9)
            goto Laa
        L94:
            java.lang.Object r3 = r9.get(r7)
            float[] r3 = (float[]) r3
            if (r3 != 0) goto L9e
            float[] r3 = new float[r11]
        L9e:
            int r4 = r3.length
            if (r4 > 0) goto La5
            float[] r3 = java.util.Arrays.copyOf(r3, r6)
        La5:
            r3[r11] = r8
            r9.put(r7, r3)
        Laa:
            r0.last_time = r1
            float[] r1 = r0.f25483g
            r1 = r1[r11]
            float r2 = r0.last_cycle
            float r2 = r0.a(r2)
            float[] r3 = r0.f25483g
            r3 = r3[r10]
            float r2 = r2 * r1
            float r2 = r2 + r3
            int r1 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            if (r1 != 0) goto Lc4
            if (r5 == 0) goto Lc3
            goto Lc4
        Lc3:
            r6 = r11
        Lc4:
            r0.f25484h = r6
            return r2
    }

    public abstract boolean e(float r1, long r2, M0.k r4, android.view.View r5);
}
