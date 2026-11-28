package p501Y3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* JADX INFO: renamed from: Y3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7908d implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    public final float[] f26973a = new float[16];

    /* JADX INFO: renamed from: b */
    public final float[] f26974b = new float[16];

    /* JADX INFO: renamed from: c */
    public final float[] f26975c = new float[16];

    /* JADX INFO: renamed from: d */
    public final float[] f26976d = new float[3];

    /* JADX INFO: renamed from: e */
    public final Display f26977e;

    /* JADX INFO: renamed from: f */
    public final a[] f26978f;

    /* JADX INFO: renamed from: g */
    public boolean f26979g;

    /* JADX INFO: renamed from: Y3.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo10371a(float f10, float[] fArr);
    }

    public C7908d(Display display, a... aVarArr) {
        this.f26977e = display;
        this.f26978f = aVarArr;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i10;
        float[] fArr = sensorEvent.values;
        float[] fArr2 = this.f26973a;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        int rotation = this.f26977e.getRotation();
        float[] fArr3 = this.f26974b;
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
        float[] fArr4 = this.f26976d;
        SensorManager.getOrientation(fArr3, fArr4);
        float f10 = fArr4[2];
        Matrix.rotateM(fArr2, 0, 90.0f, 1.0f, 0.0f, 0.0f);
        boolean z10 = this.f26979g;
        float[] fArr5 = this.f26975c;
        if (!z10) {
            C7907c.m10370a(fArr5, fArr2);
            this.f26979g = true;
        }
        System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
        Matrix.multiplyMM(fArr2, 0, fArr3, 0, fArr5, 0);
        a[] aVarArr = this.f26978f;
        for (int i12 = 0; i12 < 2; i12++) {
            aVarArr[i12].mo10371a(f10, fArr2);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
