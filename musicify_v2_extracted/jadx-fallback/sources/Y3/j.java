package Y3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends android.opengl.GLSurfaceView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList<Y3.j.b> f26659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.hardware.SensorManager f26660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.hardware.Sensor f26661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y3.d f26662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.os.Handler f26663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Y3.i f26664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.graphics.SurfaceTexture f26665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.view.Surface f26666h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f26667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f26668k;
    public boolean l;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements android.opengl.GLSurfaceView.Renderer, Y3.d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y3.i f26669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float[] f26670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f26671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[] f26672d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float[] f26673e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float[] f26674f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f26675g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f26676h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float[] f26677j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final float[] f26678k;
        public final /* synthetic */ Y3.j l;

        public a(Y3.j r5, Y3.i r6) {
                r4 = this;
                r4.<init>()
                r4.l = r5
                r5 = 16
                float[] r0 = new float[r5]
                r4.f26670b = r0
                float[] r0 = new float[r5]
                r4.f26671c = r0
                float[] r0 = new float[r5]
                r4.f26672d = r0
                float[] r1 = new float[r5]
                r4.f26673e = r1
                float[] r2 = new float[r5]
                r4.f26674f = r2
                float[] r3 = new float[r5]
                r4.f26677j = r3
                float[] r5 = new float[r5]
                r4.f26678k = r5
                r4.f26669a = r6
                r5 = 0
                android.opengl.Matrix.setIdentityM(r0, r5)
                android.opengl.Matrix.setIdentityM(r1, r5)
                android.opengl.Matrix.setIdentityM(r2, r5)
                r5 = 1078530011(0x40490fdb, float:3.1415927)
                r4.f26676h = r5
                return
        }

        @Override // Y3.d.a
        public final synchronized void a(float r7, float[] r8) {
                r6 = this;
                monitor-enter(r6)
                float[] r0 = r6.f26672d     // Catch: java.lang.Throwable -> L25
                int r1 = r0.length     // Catch: java.lang.Throwable -> L25
                r2 = 0
                java.lang.System.arraycopy(r8, r2, r0, r2, r1)     // Catch: java.lang.Throwable -> L25
                float r7 = -r7
                r6.f26676h = r7     // Catch: java.lang.Throwable -> L25
                float r8 = r6.f26675g     // Catch: java.lang.Throwable -> L25
                float r2 = -r8
                double r7 = (double) r7     // Catch: java.lang.Throwable -> L25
                double r7 = java.lang.Math.cos(r7)     // Catch: java.lang.Throwable -> L25
                float r3 = (float) r7     // Catch: java.lang.Throwable -> L25
                float r7 = r6.f26676h     // Catch: java.lang.Throwable -> L25
                double r7 = (double) r7     // Catch: java.lang.Throwable -> L25
                double r7 = java.lang.Math.sin(r7)     // Catch: java.lang.Throwable -> L25
                float r4 = (float) r7     // Catch: java.lang.Throwable -> L25
                float[] r0 = r6.f26673e     // Catch: java.lang.Throwable -> L25
                r1 = 0
                r5 = 0
                android.opengl.Matrix.setRotateM(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L25
                monitor-exit(r6)
                return
            L25:
                r0 = move-exception
                r7 = r0
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L25
                throw r7
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(javax.microedition.khronos.opengles.GL10 r21) {
                r20 = this;
                r1 = r20
                monitor-enter(r20)
                float[] r2 = r1.f26678k     // Catch: java.lang.Throwable -> L1ce
                float[] r4 = r1.f26672d     // Catch: java.lang.Throwable -> L1ce
                float[] r6 = r1.f26674f     // Catch: java.lang.Throwable -> L1ce
                r3 = 0
                r5 = 0
                r7 = 0
                android.opengl.Matrix.multiplyMM(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L1ce
                float[] r8 = r1.f26677j     // Catch: java.lang.Throwable -> L1ce
                float[] r10 = r1.f26673e     // Catch: java.lang.Throwable -> L1ce
                float[] r12 = r1.f26678k     // Catch: java.lang.Throwable -> L1ce
                r9 = 0
                r11 = 0
                r13 = 0
                android.opengl.Matrix.multiplyMM(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L1ce
                monitor-exit(r20)     // Catch: java.lang.Throwable -> L1ce
                float[] r2 = r1.f26671c
                float[] r4 = r1.f26670b
                float[] r6 = r1.f26677j
                r3 = 0
                r5 = 0
                r7 = 0
                android.opengl.Matrix.multiplyMM(r2, r3, r4, r5, r6, r7)
                Y3.i r2 = r1.f26669a
                float[] r5 = r1.f26671c
                r0 = 16384(0x4000, float:2.2959E-41)
                android.opengl.GLES20.glClear(r0)
                C3.C1000s.a()     // Catch: C3.C1000s.a -> L35
                goto L3b
            L35:
                r0 = move-exception
                java.lang.String r1 = "Failed to draw a frame"
                C3.C1005x.e(r1, r0)
            L3b:
                java.util.concurrent.atomic.AtomicBoolean r0 = r2.f26647a
                r1 = 1
                r9 = 0
                boolean r0 = r0.compareAndSet(r1, r9)
                r10 = 2
                if (r0 == 0) goto L144
                android.graphics.SurfaceTexture r0 = r2.f26656k
                r0.getClass()
                r0.updateTexImage()
                C3.C1000s.a()     // Catch: C3.C1000s.a -> L52
                goto L58
            L52:
                r0 = move-exception
                java.lang.String r3 = "Failed to draw a frame"
                C3.C1005x.e(r3, r0)
            L58:
                java.util.concurrent.atomic.AtomicBoolean r0 = r2.f26648b
                boolean r0 = r0.compareAndSet(r1, r9)
                if (r0 == 0) goto L65
                float[] r0 = r2.f26653g
                android.opengl.Matrix.setIdentityM(r0, r9)
            L65:
                android.graphics.SurfaceTexture r0 = r2.f26656k
                long r3 = r0.getTimestamp()
                C3.T<java.lang.Long> r6 = r2.f26651e
                monitor-enter(r6)
                java.lang.Object r0 = r6.d(r3, r9)     // Catch: java.lang.Throwable -> L141
                monitor-exit(r6)
                java.lang.Long r0 = (java.lang.Long) r0
                if (r0 == 0) goto Lcf
                Y3.c r6 = r2.f26650d
                float[] r11 = r2.f26653g
                long r7 = r0.longValue()
                C3.T<float[]> r0 = r6.f26613c
                java.lang.Object r0 = r0.f(r7)
                float[] r0 = (float[]) r0
                if (r0 != 0) goto L8a
                goto Lcf
            L8a:
                r7 = r0[r9]
                r8 = r0[r1]
                float r8 = -r8
                r0 = r0[r10]
                float r0 = -r0
                float r12 = android.opengl.Matrix.length(r7, r8, r0)
                r13 = 0
                int r13 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
                float[] r14 = r6.f26612b
                if (r13 == 0) goto Lb1
                r13 = r11
                double r10 = (double) r12
                double r10 = java.lang.Math.toDegrees(r10)
                float r10 = (float) r10
                float r17 = r7 / r12
                float r18 = r8 / r12
                float r19 = r0 / r12
                r15 = 0
                r16 = r10
                android.opengl.Matrix.setRotateM(r14, r15, r16, r17, r18, r19)
                goto Lb5
            Lb1:
                r13 = r11
                android.opengl.Matrix.setIdentityM(r14, r9)
            Lb5:
                boolean r0 = r6.f26614d
                if (r0 != 0) goto Lc2
                float[] r0 = r6.f26611a
                float[] r7 = r6.f26612b
                Y3.c.a(r0, r7)
                r6.f26614d = r1
            Lc2:
                float[] r15 = r6.f26612b
                float[] r0 = r6.f26611a
                r16 = 0
                r14 = 0
                r12 = 0
                r11 = r13
                r13 = r0
                android.opengl.Matrix.multiplyMM(r11, r12, r13, r14, r15, r16)
            Lcf:
                C3.T<Y3.e> r0 = r2.f26652f
                java.lang.Object r0 = r0.f(r3)
                Y3.e r0 = (Y3.e) r0
                if (r0 == 0) goto L144
                Y3.g r3 = r2.f26649c
                r3.getClass()
                boolean r4 = Y3.g.b(r0)
                if (r4 != 0) goto Le5
                goto L144
            Le5:
                int r4 = r0.f26624c
                r3.f26634a = r4
                Y3.g$a r4 = new Y3.g$a
                Y3.e$a r6 = r0.f26622a
                Y3.e$b[] r6 = r6.f26626a
                r6 = r6[r9]
                r4.<init>(r6)
                r3.f26635b = r4
                boolean r3 = r0.f26625d
                if (r3 == 0) goto Lfb
                goto L144
            Lfb:
                Y3.e$a r0 = r0.f26623b
                Y3.e$b[] r0 = r0.f26626a
                r0 = r0[r9]
                float[] r3 = r0.f26629c
                int r4 = r3.length
                int r4 = r3.length
                int r4 = r4 * 4
                java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocateDirect(r4)
                java.nio.ByteOrder r6 = java.nio.ByteOrder.nativeOrder()
                java.nio.ByteBuffer r4 = r4.order(r6)
                java.nio.FloatBuffer r4 = r4.asFloatBuffer()
                java.nio.FloatBuffer r3 = r4.put(r3)
                java.nio.Buffer r3 = r3.flip()
                java.nio.FloatBuffer r3 = (java.nio.FloatBuffer) r3
                float[] r0 = r0.f26630d
                int r3 = r0.length
                int r3 = r3 * 4
                java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocateDirect(r3)
                java.nio.ByteOrder r4 = java.nio.ByteOrder.nativeOrder()
                java.nio.ByteBuffer r3 = r3.order(r4)
                java.nio.FloatBuffer r3 = r3.asFloatBuffer()
                java.nio.FloatBuffer r0 = r3.put(r0)
                java.nio.Buffer r0 = r0.flip()
                java.nio.FloatBuffer r0 = (java.nio.FloatBuffer) r0
                goto L144
            L141:
                r0 = move-exception
                monitor-exit(r6)     // Catch: java.lang.Throwable -> L141
                throw r0
            L144:
                float[] r3 = r2.f26654h
                float[] r7 = r2.f26653g
                r6 = 0
                r8 = 0
                r4 = 0
                android.opengl.Matrix.multiplyMM(r3, r4, r5, r6, r7, r8)
                Y3.g r3 = r2.f26649c
                int r0 = r2.f26655j
                float[] r2 = r2.f26654h
                Y3.g$a r4 = r3.f26635b
                if (r4 != 0) goto L15a
                goto L1cd
            L15a:
                int r5 = r3.f26634a
                if (r5 != r1) goto L161
                float[] r5 = Y3.g.f26632j
                goto L169
            L161:
                r6 = 2
                if (r5 != r6) goto L167
                float[] r5 = Y3.g.f26633k
                goto L169
            L167:
                float[] r5 = Y3.g.f26631i
            L169:
                int r6 = r3.f26638e
                android.opengl.GLES20.glUniformMatrix3fv(r6, r1, r9, r5, r9)
                int r5 = r3.f26637d
                android.opengl.GLES20.glUniformMatrix4fv(r5, r1, r9, r2, r9)
                r1 = 33984(0x84c0, float:4.7622E-41)
                android.opengl.GLES20.glActiveTexture(r1)
                r1 = 36197(0x8d65, float:5.0723E-41)
                android.opengl.GLES20.glBindTexture(r1, r0)
                int r0 = r3.f26641h
                android.opengl.GLES20.glUniform1i(r0, r9)
                C3.C1000s.a()     // Catch: C3.C1000s.a -> L188
                goto L18e
            L188:
                r0 = move-exception
                java.lang.String r1 = "Failed to bind uniforms"
                C3.C1005x.e(r1, r0)
            L18e:
                int r10 = r3.f26639f
                java.nio.FloatBuffer r15 = r4.f26643b
                r11 = 3
                r14 = 12
                r12 = 5126(0x1406, float:7.183E-42)
                r13 = 0
                android.opengl.GLES20.glVertexAttribPointer(r10, r11, r12, r13, r14, r15)
                C3.C1000s.a()     // Catch: C3.C1000s.a -> L19f
                goto L1a5
            L19f:
                r0 = move-exception
                java.lang.String r1 = "Failed to load position data"
                C3.C1005x.e(r1, r0)
            L1a5:
                int r10 = r3.f26640g
                java.nio.FloatBuffer r15 = r4.f26644c
                r11 = 2
                r14 = 8
                r12 = 5126(0x1406, float:7.183E-42)
                r13 = 0
                android.opengl.GLES20.glVertexAttribPointer(r10, r11, r12, r13, r14, r15)
                C3.C1000s.a()     // Catch: C3.C1000s.a -> L1b6
                goto L1bc
            L1b6:
                r0 = move-exception
                java.lang.String r1 = "Failed to load texture data"
                C3.C1005x.e(r1, r0)
            L1bc:
                int r0 = r4.f26645d
                int r1 = r4.f26642a
                android.opengl.GLES20.glDrawArrays(r0, r9, r1)
                C3.C1000s.a()     // Catch: C3.C1000s.a -> L1c7
                goto L1cd
            L1c7:
                r0 = move-exception
                java.lang.String r1 = "Failed to render"
                C3.C1005x.e(r1, r0)
            L1cd:
                return
            L1ce:
                r0 = move-exception
                monitor-exit(r20)     // Catch: java.lang.Throwable -> L1ce
                throw r0
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(javax.microedition.khronos.opengles.GL10 r7, int r8, int r9) {
                r6 = this;
                r7 = 0
                android.opengl.GLES20.glViewport(r7, r7, r8, r9)
                float r7 = (float) r8
                float r8 = (float) r9
                float r3 = r7 / r8
                r7 = 1065353216(0x3f800000, float:1.0)
                int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                if (r7 <= 0) goto L2b
                r7 = 4631530004285489152(0x4046800000000000, double:45.0)
                double r7 = java.lang.Math.toRadians(r7)
                double r7 = java.lang.Math.tan(r7)
                double r0 = (double) r3
                double r7 = r7 / r0
                double r7 = java.lang.Math.atan(r7)
                double r7 = java.lang.Math.toDegrees(r7)
                r0 = 4611686018427387904(0x4000000000000000, double:2.0)
                double r7 = r7 * r0
                float r7 = (float) r7
            L29:
                r2 = r7
                goto L2e
            L2b:
                r7 = 1119092736(0x42b40000, float:90.0)
                goto L29
            L2e:
                r4 = 1036831949(0x3dcccccd, float:0.1)
                r5 = 1120403456(0x42c80000, float:100.0)
                float[] r0 = r6.f26670b
                r1 = 0
                android.opengl.Matrix.perspectiveM(r0, r1, r2, r3, r4, r5)
                return
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final synchronized void onSurfaceCreated(javax.microedition.khronos.opengles.GL10 r4, javax.microedition.khronos.egl.EGLConfig r5) {
                r3 = this;
                monitor-enter(r3)
                Y3.j r4 = r3.l     // Catch: java.lang.Throwable -> L16
                Y3.i r5 = r3.f26669a     // Catch: java.lang.Throwable -> L16
                android.graphics.SurfaceTexture r5 = r5.b()     // Catch: java.lang.Throwable -> L16
                android.os.Handler r0 = r4.f26663e     // Catch: java.lang.Throwable -> L16
                X3.H r1 = new X3.H     // Catch: java.lang.Throwable -> L16
                r2 = 1
                r1.<init>(r4, r2, r5)     // Catch: java.lang.Throwable -> L16
                r0.post(r1)     // Catch: java.lang.Throwable -> L16
                monitor-exit(r3)
                return
            L16:
                r4 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L16
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(android.view.Surface r1);

        void c();
    }

    public j(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public j(android.content.Context r7, android.util.AttributeSet r8) {
            r6 = this;
            r0 = 1
            r1 = 2
            r6.<init>(r7, r8)
            java.util.concurrent.CopyOnWriteArrayList r8 = new java.util.concurrent.CopyOnWriteArrayList
            r8.<init>()
            r6.f26659a = r8
            android.os.Handler r8 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r8.<init>(r2)
            r6.f26663e = r8
            java.lang.String r8 = "sensor"
            java.lang.Object r8 = r7.getSystemService(r8)
            r8.getClass()
            android.hardware.SensorManager r8 = (android.hardware.SensorManager) r8
            r6.f26660b = r8
            r2 = 15
            android.hardware.Sensor r2 = r8.getDefaultSensor(r2)
            if (r2 != 0) goto L32
            r2 = 11
            android.hardware.Sensor r2 = r8.getDefaultSensor(r2)
        L32:
            r6.f26661c = r2
            Y3.i r8 = new Y3.i
            r8.<init>()
            r6.f26664f = r8
            Y3.j$a r2 = new Y3.j$a
            r2.<init>(r6, r8)
            Y3.k r8 = new Y3.k
            r8.<init>(r7, r2)
            java.lang.String r3 = "window"
            java.lang.Object r7 = r7.getSystemService(r3)
            android.view.WindowManager r7 = (android.view.WindowManager) r7
            r7.getClass()
            android.view.Display r7 = r7.getDefaultDisplay()
            Y3.d r3 = new Y3.d
            Y3.d$a[] r4 = new Y3.d.a[r1]
            r5 = 0
            r4[r5] = r8
            r4[r0] = r2
            r3.<init>(r7, r4)
            r6.f26662d = r3
            r6.f26667j = r0
            r6.setEGLContextClientVersion(r1)
            r6.setRenderer(r2)
            r6.setOnTouchListener(r8)
            return
    }

    public final void a() {
            r5 = this;
            boolean r0 = r5.f26667j
            r1 = 0
            if (r0 == 0) goto Lb
            boolean r0 = r5.f26668k
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = r1
        Lc:
            android.hardware.Sensor r2 = r5.f26661c
            if (r2 == 0) goto L24
            boolean r3 = r5.l
            if (r0 != r3) goto L15
            goto L24
        L15:
            Y3.d r3 = r5.f26662d
            android.hardware.SensorManager r4 = r5.f26660b
            if (r0 == 0) goto L1f
            r4.registerListener(r3, r2, r1)
            goto L22
        L1f:
            r4.unregisterListener(r3)
        L22:
            r5.l = r0
        L24:
            return
    }

    public Y3.a getCameraMotionListener() {
            r0 = this;
            Y3.i r0 = r0.f26664f
            return r0
    }

    public X3.n getVideoFrameMetadataListener() {
            r0 = this;
            Y3.i r0 = r0.f26664f
            return r0
    }

    public android.view.Surface getVideoSurface() {
            r0 = this;
            android.view.Surface r0 = r0.f26666h
            return r0
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
            r3 = this;
            super.onDetachedFromWindow()
            android.os.Handler r0 = r3.f26663e
            K3.L r1 = new K3.L
            r2 = 1
            r1.<init>(r3, r2)
            r0.post(r1)
            return
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
            r1 = this;
            r0 = 0
            r1.f26668k = r0
            r1.a()
            super.onPause()
            return
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
            r1 = this;
            super.onResume()
            r0 = 1
            r1.f26668k = r0
            r1.a()
            return
    }

    public void setDefaultStereoMode(int r1) {
            r0 = this;
            Y3.i r0 = r0.f26664f
            r0.l = r1
            return
    }

    public void setUseSensorRotation(boolean r1) {
            r0 = this;
            r0.f26667j = r1
            r0.a()
            return
    }
}
