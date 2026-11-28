package Y3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f26615a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f26616b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f26617c = new float[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f26618d = new float[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Display f26619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a[] f26620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26621g;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(float f10, float[] fArr);
    }

    public d(Display display, a... aVarArr) {
        this.f26619e = display;
        this.f26620f = aVarArr;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i10;
        float[] fArr = sensorEvent.values;
        float[] fArr2 = this.f26615a;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        int rotation = this.f26619e.getRotation();
        float[] fArr3 = this.f26616b;
        if (rotation != 0) {
            int i11 = 129;
            if (rotation != 1) {
                i10 = 130;
                if (rotation != 2) {
                    if (rotation != 3) {
                        throw new IllegalStateException();
                    }
                    i11 = 130;
                    i10 = 1;
                }
            } else {
                i10 = 129;
                i11 = 2;
            }
            System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
            SensorManager.remapCoordinateSystem(fArr3, i11, i10, fArr2);
        }
        SensorManager.remapCoordinateSystem(fArr2, 1, 131, fArr3);
        float[] fArr4 = this.f26618d;
        SensorManager.getOrientation(fArr3, fArr4);
        float f10 = fArr4[2];
        Matrix.rotateM(fArr2, 0, 90.0f, 1.0f, 0.0f, 0.0f);
        boolean z10 = this.f26621g;
        float[] fArr5 = this.f26617c;
        if (!z10) {
            c.a(fArr5, fArr2);
            this.f26621g = true;
        }
        System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
        Matrix.multiplyMM(fArr2, 0, fArr3, 0, fArr5, 0);
        a[] aVarArr = this.f26620f;
        for (int i12 = 0; i12 < 2; i12++) {
            aVarArr[i12].a(f10, fArr2);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
