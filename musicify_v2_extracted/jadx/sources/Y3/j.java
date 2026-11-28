package Y3;

import C3.C1000s;
import C3.C1005x;
import C3.T;
import K3.L;
import X3.H;
import X3.n;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import com.google.android.exoplayer2.C;
import java.nio.Buffer;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends GLSurfaceView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArrayList<b> f26659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SensorManager f26660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Sensor f26661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f26662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f26663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f26664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SurfaceTexture f26665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Surface f26666h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f26667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f26668k;
    public boolean l;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements GLSurfaceView.Renderer, d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i f26669a;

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

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float[] f26670b = new float[16];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f26671c = new float[16];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float[] f26677j = new float[16];

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final float[] f26678k = new float[16];

        public a(i iVar) {
            float[] fArr = new float[16];
            this.f26672d = fArr;
            float[] fArr2 = new float[16];
            this.f26673e = fArr2;
            float[] fArr3 = new float[16];
            this.f26674f = fArr3;
            this.f26669a = iVar;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
            this.f26676h = 3.1415927f;
        }

        @Override // Y3.d.a
        public final synchronized void a(float f10, float[] fArr) {
            float[] fArr2 = this.f26672d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            float f11 = -f10;
            this.f26676h = f11;
            Matrix.setRotateM(this.f26673e, 0, -this.f26675g, (float) Math.cos(f11), (float) Math.sin(this.f26676h), 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
            float[] fArr;
            Long lD;
            synchronized (this) {
                Matrix.multiplyMM(this.f26678k, 0, this.f26672d, 0, this.f26674f, 0);
                Matrix.multiplyMM(this.f26677j, 0, this.f26673e, 0, this.f26678k, 0);
            }
            Matrix.multiplyMM(this.f26671c, 0, this.f26670b, 0, this.f26677j, 0);
            i iVar = this.f26669a;
            float[] fArr2 = this.f26671c;
            GLES20.glClear(C.ROLE_FLAG_HAS_CHAPTER_TRACK);
            try {
                C1000s.a();
            } catch (C1000s.a e10) {
                C1005x.e("Failed to draw a frame", e10);
            }
            if (iVar.f26647a.compareAndSet(true, false)) {
                SurfaceTexture surfaceTexture = iVar.f26656k;
                surfaceTexture.getClass();
                surfaceTexture.updateTexImage();
                try {
                    C1000s.a();
                } catch (C1000s.a e11) {
                    C1005x.e("Failed to draw a frame", e11);
                }
                if (iVar.f26648b.compareAndSet(true, false)) {
                    Matrix.setIdentityM(iVar.f26653g, 0);
                }
                long timestamp = iVar.f26656k.getTimestamp();
                T<Long> t9 = iVar.f26651e;
                synchronized (t9) {
                    lD = t9.d(timestamp, false);
                }
                Long l = lD;
                if (l != null) {
                    c cVar = iVar.f26650d;
                    float[] fArr3 = iVar.f26653g;
                    float[] fArrF = cVar.f26613c.f(l.longValue());
                    if (fArrF != null) {
                        float f10 = fArrF[0];
                        float f11 = -fArrF[1];
                        float f12 = -fArrF[2];
                        float length = Matrix.length(f10, f11, f12);
                        float[] fArr4 = cVar.f26612b;
                        if (length != 0.0f) {
                            Matrix.setRotateM(fArr4, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
                        } else {
                            Matrix.setIdentityM(fArr4, 0);
                        }
                        if (!cVar.f26614d) {
                            c.a(cVar.f26611a, cVar.f26612b);
                            cVar.f26614d = true;
                        }
                        Matrix.multiplyMM(fArr3, 0, cVar.f26611a, 0, cVar.f26612b, 0);
                    }
                }
                e eVarF = iVar.f26652f.f(timestamp);
                if (eVarF != null) {
                    g gVar = iVar.f26649c;
                    gVar.getClass();
                    if (g.b(eVarF)) {
                        gVar.f26634a = eVarF.f26624c;
                        gVar.f26635b = new g.a(eVarF.f26622a.f26626a[0]);
                        if (!eVarF.f26625d) {
                            e.b bVar = eVarF.f26623b.f26626a[0];
                            float[] fArr5 = bVar.f26629c;
                            int length2 = fArr5.length;
                            float[] fArr6 = bVar.f26630d;
                        }
                    }
                }
            }
            Matrix.multiplyMM(iVar.f26654h, 0, fArr2, 0, iVar.f26653g, 0);
            g gVar2 = iVar.f26649c;
            int i10 = iVar.f26655j;
            float[] fArr7 = iVar.f26654h;
            g.a aVar = gVar2.f26635b;
            if (aVar == null) {
                return;
            }
            int i11 = gVar2.f26634a;
            if (i11 == 1) {
                fArr = g.f26632j;
            } else {
                fArr = i11 == 2 ? g.f26633k : g.f26631i;
            }
            GLES20.glUniformMatrix3fv(gVar2.f26638e, 1, false, fArr, 0);
            GLES20.glUniformMatrix4fv(gVar2.f26637d, 1, false, fArr7, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, i10);
            GLES20.glUniform1i(gVar2.f26641h, 0);
            try {
                C1000s.a();
            } catch (C1000s.a e12) {
                C1005x.e("Failed to bind uniforms", e12);
            }
            GLES20.glVertexAttribPointer(gVar2.f26639f, 3, 5126, false, 12, (Buffer) aVar.f26643b);
            try {
                C1000s.a();
            } catch (C1000s.a e13) {
                C1005x.e("Failed to load position data", e13);
            }
            GLES20.glVertexAttribPointer(gVar2.f26640g, 2, 5126, false, 8, (Buffer) aVar.f26644c);
            try {
                C1000s.a();
            } catch (C1000s.a e14) {
                C1005x.e("Failed to load texture data", e14);
            }
            GLES20.glDrawArrays(aVar.f26645d, 0, aVar.f26642a);
            try {
                C1000s.a();
            } catch (C1000s.a e15) {
                C1005x.e("Failed to render", e15);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.f26670b, 0, f10 > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d) : 90.0f, f10, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            j jVar = j.this;
            jVar.f26663e.post(new H(jVar, 1, this.f26669a.b()));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(Surface surface);

        void c();
    }

    public j(Context context) {
        this(context, null);
    }

    public final void a() {
        boolean z10 = this.f26667j && this.f26668k;
        Sensor sensor = this.f26661c;
        if (sensor == null || z10 == this.l) {
            return;
        }
        d dVar = this.f26662d;
        SensorManager sensorManager = this.f26660b;
        if (z10) {
            sensorManager.registerListener(dVar, sensor, 0);
        } else {
            sensorManager.unregisterListener(dVar);
        }
        this.l = z10;
    }

    public Y3.a getCameraMotionListener() {
        return this.f26664f;
    }

    public n getVideoFrameMetadataListener() {
        return this.f26664f;
    }

    public Surface getVideoSurface() {
        return this.f26666h;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f26663e.post(new L(this, 1));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.f26668k = false;
        a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.f26668k = true;
        a();
    }

    public void setDefaultStereoMode(int i10) {
        this.f26664f.l = i10;
    }

    public void setUseSensorRotation(boolean z10) {
        this.f26667j = z10;
        a();
    }

    public j(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26659a = new CopyOnWriteArrayList<>();
        this.f26663e = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.f26660b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f26661c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        i iVar = new i();
        this.f26664f = iVar;
        a aVar = new a(iVar);
        View.OnTouchListener kVar = new k(context, aVar);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.f26662d = new d(windowManager.getDefaultDisplay(), kVar, aVar);
        this.f26667j = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(kVar);
    }
}
