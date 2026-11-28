package p501Y3;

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
import com.google.android.exoplayer2.C16311C;
import java.nio.Buffer;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p047C3.C0505T;
import p047C3.C0545s;
import p047C3.C0550x;
import p216K3.RunnableC3164L;
import p481X3.InterfaceC7647n;
import p481X3.RunnableC7631H;

/* JADX INFO: renamed from: Y3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7914j extends GLSurfaceView {

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList<b> f27018a;

    /* JADX INFO: renamed from: b */
    public final SensorManager f27019b;

    /* JADX INFO: renamed from: c */
    public final Sensor f27020c;

    /* JADX INFO: renamed from: d */
    public final C7908d f27021d;

    /* JADX INFO: renamed from: e */
    public final Handler f27022e;

    /* JADX INFO: renamed from: f */
    public final C7913i f27023f;

    /* JADX INFO: renamed from: g */
    public SurfaceTexture f27024g;

    /* JADX INFO: renamed from: h */
    public Surface f27025h;

    /* JADX INFO: renamed from: j */
    public boolean f27026j;

    /* JADX INFO: renamed from: k */
    public boolean f27027k;

    /* JADX INFO: renamed from: l */
    public boolean f27028l;

    /* JADX INFO: renamed from: Y3.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements GLSurfaceView.Renderer, C7908d.a {

        /* JADX INFO: renamed from: a */
        public final C7913i f27029a;

        /* JADX INFO: renamed from: d */
        public final float[] f27032d;

        /* JADX INFO: renamed from: e */
        public final float[] f27033e;

        /* JADX INFO: renamed from: f */
        public final float[] f27034f;

        /* JADX INFO: renamed from: g */
        public float f27035g;

        /* JADX INFO: renamed from: h */
        public float f27036h;

        /* JADX INFO: renamed from: b */
        public final float[] f27030b = new float[16];

        /* JADX INFO: renamed from: c */
        public final float[] f27031c = new float[16];

        /* JADX INFO: renamed from: j */
        public final float[] f27037j = new float[16];

        /* JADX INFO: renamed from: k */
        public final float[] f27038k = new float[16];

        public a(C7913i c7913i) {
            float[] fArr = new float[16];
            this.f27032d = fArr;
            float[] fArr2 = new float[16];
            this.f27033e = fArr2;
            float[] fArr3 = new float[16];
            this.f27034f = fArr3;
            this.f27029a = c7913i;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
            this.f27036h = 3.1415927f;
        }

        @Override // p501Y3.C7908d.a
        /* JADX INFO: renamed from: a */
        public final synchronized void mo10371a(float f10, float[] fArr) {
            float[] fArr2 = this.f27032d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            float f11 = -f10;
            this.f27036h = f11;
            Matrix.setRotateM(this.f27033e, 0, -this.f27035g, (float) Math.cos(f11), (float) Math.sin(this.f27036h), 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onDrawFrame(GL10 gl10) {
            float[] fArr;
            Long lM924d;
            synchronized (this) {
                Matrix.multiplyMM(this.f27038k, 0, this.f27032d, 0, this.f27034f, 0);
                Matrix.multiplyMM(this.f27037j, 0, this.f27033e, 0, this.f27038k, 0);
            }
            Matrix.multiplyMM(this.f27031c, 0, this.f27030b, 0, this.f27037j, 0);
            C7913i c7913i = this.f27029a;
            float[] fArr2 = this.f27031c;
            GLES20.glClear(C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK);
            try {
                C0545s.m1047a();
            } catch (C0545s.a e10) {
                C0550x.m1060e("Failed to draw a frame", e10);
            }
            if (c7913i.f27005a.compareAndSet(true, false)) {
                SurfaceTexture surfaceTexture = c7913i.f27014k;
                surfaceTexture.getClass();
                surfaceTexture.updateTexImage();
                try {
                    C0545s.m1047a();
                } catch (C0545s.a e11) {
                    C0550x.m1060e("Failed to draw a frame", e11);
                }
                if (c7913i.f27006b.compareAndSet(true, false)) {
                    Matrix.setIdentityM(c7913i.f27011g, 0);
                }
                long timestamp = c7913i.f27014k.getTimestamp();
                C0505T<Long> c0505t = c7913i.f27009e;
                synchronized (c0505t) {
                    lM924d = c0505t.m924d(timestamp, false);
                }
                Long l = lM924d;
                if (l != null) {
                    C7907c c7907c = c7913i.f27008d;
                    float[] fArr3 = c7913i.f27011g;
                    float[] fArrM926f = c7907c.f26971c.m926f(l.longValue());
                    if (fArrM926f != null) {
                        float f10 = fArrM926f[0];
                        float f11 = -fArrM926f[1];
                        float f12 = -fArrM926f[2];
                        float length = Matrix.length(f10, f11, f12);
                        float[] fArr4 = c7907c.f26970b;
                        if (length != 0.0f) {
                            Matrix.setRotateM(fArr4, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
                        } else {
                            Matrix.setIdentityM(fArr4, 0);
                        }
                        if (!c7907c.f26972d) {
                            C7907c.m10370a(c7907c.f26969a, c7907c.f26970b);
                            c7907c.f26972d = true;
                        }
                        Matrix.multiplyMM(fArr3, 0, c7907c.f26969a, 0, c7907c.f26970b, 0);
                    }
                }
                C7909e c7909eM926f = c7913i.f27010f.m926f(timestamp);
                if (c7909eM926f != null) {
                    C7911g c7911g = c7913i.f27007c;
                    c7911g.getClass();
                    if (C7911g.m10373b(c7909eM926f)) {
                        c7911g.f26992a = c7909eM926f.f26982c;
                        c7911g.f26993b = new C7911g.a(c7909eM926f.f26980a.f26984a[0]);
                        if (!c7909eM926f.f26983d) {
                            C7909e.b bVar = c7909eM926f.f26981b.f26984a[0];
                            float[] fArr5 = bVar.f26987c;
                            int length2 = fArr5.length;
                            float[] fArr6 = bVar.f26988d;
                        }
                    }
                }
            }
            Matrix.multiplyMM(c7913i.f27012h, 0, fArr2, 0, c7913i.f27011g, 0);
            C7911g c7911g2 = c7913i.f27007c;
            int i10 = c7913i.f27013j;
            float[] fArr7 = c7913i.f27012h;
            C7911g.a aVar = c7911g2.f26993b;
            if (aVar == null) {
                return;
            }
            int i11 = c7911g2.f26992a;
            if (i11 == 1) {
                fArr = C7911g.f26990j;
            } else {
                fArr = i11 == 2 ? C7911g.f26991k : C7911g.f26989i;
            }
            GLES20.glUniformMatrix3fv(c7911g2.f26996e, 1, false, fArr, 0);
            GLES20.glUniformMatrix4fv(c7911g2.f26995d, 1, false, fArr7, 0);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, i10);
            GLES20.glUniform1i(c7911g2.f26999h, 0);
            try {
                C0545s.m1047a();
            } catch (C0545s.a e12) {
                C0550x.m1060e("Failed to bind uniforms", e12);
            }
            GLES20.glVertexAttribPointer(c7911g2.f26997f, 3, 5126, false, 12, (Buffer) aVar.f27001b);
            try {
                C0545s.m1047a();
            } catch (C0545s.a e13) {
                C0550x.m1060e("Failed to load position data", e13);
            }
            GLES20.glVertexAttribPointer(c7911g2.f26998g, 2, 5126, false, 8, (Buffer) aVar.f27002c);
            try {
                C0545s.m1047a();
            } catch (C0545s.a e14) {
                C0550x.m1060e("Failed to load texture data", e14);
            }
            GLES20.glDrawArrays(aVar.f27003d, 0, aVar.f27000a);
            try {
                C0545s.m1047a();
            } catch (C0545s.a e15) {
                C0550x.m1060e("Failed to render", e15);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.f27030b, 0, f10 > 1.0f ? (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d) : 90.0f, f10, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public final synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            C7914j c7914j = C7914j.this;
            c7914j.f27022e.post(new RunnableC7631H(c7914j, 1, this.f27029a.m10375b()));
        }
    }

    /* JADX INFO: renamed from: Y3.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo10377a(Surface surface);

        /* JADX INFO: renamed from: c */
        void mo10378c();
    }

    public C7914j(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m10376a() {
        boolean z10 = this.f27026j && this.f27027k;
        Sensor sensor = this.f27020c;
        if (sensor == null || z10 == this.f27028l) {
            return;
        }
        C7908d c7908d = this.f27021d;
        SensorManager sensorManager = this.f27019b;
        if (z10) {
            sensorManager.registerListener(c7908d, sensor, 0);
        } else {
            sensorManager.unregisterListener(c7908d);
        }
        this.f27028l = z10;
    }

    public InterfaceC7905a getCameraMotionListener() {
        return this.f27023f;
    }

    public InterfaceC7647n getVideoFrameMetadataListener() {
        return this.f27023f;
    }

    public Surface getVideoSurface() {
        return this.f27025h;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f27022e.post(new RunnableC3164L(this, 1));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.f27027k = false;
        m10376a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.f27027k = true;
        m10376a();
    }

    public void setDefaultStereoMode(int i10) {
        this.f27023f.f27015l = i10;
    }

    public void setUseSensorRotation(boolean z10) {
        this.f27026j = z10;
        m10376a();
    }

    public C7914j(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27018a = new CopyOnWriteArrayList<>();
        this.f27022e = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.f27019b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f27020c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        C7913i c7913i = new C7913i();
        this.f27023f = c7913i;
        a aVar = new a(c7913i);
        View.OnTouchListener viewOnTouchListenerC7915k = new ViewOnTouchListenerC7915k(context, aVar);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.f27021d = new C7908d(windowManager.getDefaultDisplay(), viewOnTouchListenerC7915k, aVar);
        this.f27026j = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(viewOnTouchListenerC7915k);
    }
}
