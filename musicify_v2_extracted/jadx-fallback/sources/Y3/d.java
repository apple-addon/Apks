package Y3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements android.hardware.SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f26615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f26616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f26617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f26618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.view.Display f26619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Y3.d.a[] f26620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26621g;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(float r1, float[] r2);
    }

    public d(android.view.Display r3, Y3.d.a... r4) {
            r2 = this;
            r2.<init>()
            r0 = 16
            float[] r1 = new float[r0]
            r2.f26615a = r1
            float[] r1 = new float[r0]
            r2.f26616b = r1
            float[] r0 = new float[r0]
            r2.f26617c = r0
            r0 = 3
            float[] r0 = new float[r0]
            r2.f26618d = r0
            r2.f26619e = r3
            r2.f26620f = r4
            return
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(android.hardware.Sensor r1, int r2) {
            r0 = this;
            return
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(android.hardware.SensorEvent r11) {
            r10 = this;
            float[] r11 = r11.values
            float[] r0 = r10.f26615a
            android.hardware.SensorManager.getRotationMatrixFromVector(r0, r11)
            android.view.Display r11 = r10.f26619e
            int r11 = r11.getRotation()
            float[] r6 = r10.f26616b
            r7 = 1
            r8 = 2
            r9 = 0
            if (r11 == 0) goto L31
            r1 = 129(0x81, float:1.81E-43)
            if (r11 == r7) goto L28
            r2 = 130(0x82, float:1.82E-43)
            if (r11 == r8) goto L2a
            r1 = 3
            if (r11 != r1) goto L22
            r1 = r2
            r2 = r7
            goto L2a
        L22:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>()
            throw r10
        L28:
            r2 = r1
            r1 = r8
        L2a:
            int r11 = r6.length
            java.lang.System.arraycopy(r0, r9, r6, r9, r11)
            android.hardware.SensorManager.remapCoordinateSystem(r6, r1, r2, r0)
        L31:
            r11 = 131(0x83, float:1.84E-43)
            android.hardware.SensorManager.remapCoordinateSystem(r0, r7, r11, r6)
            float[] r11 = r10.f26618d
            android.hardware.SensorManager.getOrientation(r6, r11)
            r11 = r11[r8]
            r4 = 0
            r5 = 0
            r1 = 0
            r2 = 1119092736(0x42b40000, float:90.0)
            r3 = 1065353216(0x3f800000, float:1.0)
            android.opengl.Matrix.rotateM(r0, r1, r2, r3, r4, r5)
            boolean r1 = r10.f26621g
            float[] r4 = r10.f26617c
            if (r1 != 0) goto L52
            Y3.c.a(r4, r0)
            r10.f26621g = r7
        L52:
            int r1 = r6.length
            java.lang.System.arraycopy(r0, r9, r6, r9, r1)
            r5 = 0
            r1 = 0
            r3 = 0
            r2 = r6
            android.opengl.Matrix.multiplyMM(r0, r1, r2, r3, r4, r5)
            Y3.d$a[] r10 = r10.f26620f
        L5f:
            if (r9 >= r8) goto L69
            r1 = r10[r9]
            r1.a(r11, r0)
            int r9 = r9 + 1
            goto L5f
        L69:
            return
    }
}
