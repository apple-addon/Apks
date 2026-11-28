package Y3;

import C3.C1000s;
import C3.C1005x;
import C3.K;
import C3.T;
import X3.n;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements n, a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f26655j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SurfaceTexture f26656k;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public byte[] f26658y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f26647a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f26648b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f26649c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f26650d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T<Long> f26651e = new T<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final T<e> f26652f = new T<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f26653g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f26654h = new float[16];
    public volatile int l = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f26657x = -1;

    @Override // X3.n
    public final void a(long j10, long j11, r rVar, MediaFormat mediaFormat) {
        int i10;
        ArrayList<e.a> arrayListA;
        this.f26651e.a(j11, Long.valueOf(j10));
        byte[] bArr = rVar.f86881C;
        int i11 = rVar.f86882D;
        byte[] bArr2 = this.f26658y;
        int i12 = this.f26657x;
        this.f26658y = bArr;
        if (i11 == -1) {
            i11 = this.l;
        }
        this.f26657x = i11;
        if (i12 == i11 && Arrays.equals(bArr2, this.f26658y)) {
            return;
        }
        byte[] bArr3 = this.f26658y;
        e eVar = null;
        if (bArr3 != null) {
            int i13 = this.f26657x;
            K k10 = new K(bArr3);
            try {
                k10.O(4);
                int iM = k10.m();
                k10.N(0);
                if (iM == 1886547818) {
                    k10.O(8);
                    int i14 = k10.f1639b;
                    int i15 = k10.f1640c;
                    while (true) {
                        if (i14 < i15) {
                            int iM2 = k10.m() + i14;
                            if (iM2 > i14 && iM2 <= i15) {
                                int iM3 = k10.m();
                                if (iM3 != 2037673328 && iM3 != 1836279920) {
                                    k10.N(iM2);
                                    i14 = iM2;
                                }
                                k10.M(iM2);
                                arrayListA = f.a(k10);
                            }
                        }
                        arrayListA = null;
                    }
                } else {
                    arrayListA = f.a(k10);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (arrayListA != null) {
                int size = arrayListA.size();
                if (size == 1) {
                    e.a aVar = arrayListA.get(0);
                    eVar = new e(aVar, aVar, i13);
                } else if (size == 2) {
                    eVar = new e(arrayListA.get(0), arrayListA.get(1), i13);
                }
            }
        }
        if (eVar == null || !g.b(eVar)) {
            int i16 = this.f26657x;
            float radians = (float) Math.toRadians(180.0f);
            float radians2 = (float) Math.toRadians(360.0f);
            float f10 = radians / 36;
            float f11 = radians2 / 72;
            float[] fArr = new float[15984];
            float[] fArr2 = new float[10656];
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            for (int i20 = 36; i17 < i20; i20 = 36) {
                float f12 = radians / 2.0f;
                float f13 = (i17 * f10) - f12;
                int i21 = i17 + 1;
                float f14 = (i21 * f10) - f12;
                int i22 = 0;
                while (i22 < 73) {
                    float f15 = f14;
                    int i23 = i21;
                    float f16 = radians;
                    int i24 = i18;
                    int i25 = i19;
                    int i26 = 2;
                    int i27 = 0;
                    while (i27 < i26) {
                        float f17 = i27 == 0 ? f13 : f15;
                        float f18 = radians2;
                        float f19 = i22 * f11;
                        float f20 = f13;
                        float f21 = f10;
                        double d10 = 50.0f;
                        double d11 = (f19 + 3.1415927f) - (f18 / 2.0f);
                        double dSin = Math.sin(d11) * d10;
                        double d12 = f17;
                        fArr[i24] = -((float) (Math.cos(d12) * dSin));
                        fArr[i24 + 1] = (float) (Math.sin(d12) * d10);
                        int i28 = i24 + 3;
                        fArr[i24 + 2] = (float) (Math.cos(d11) * d10 * Math.cos(d12));
                        fArr2[i25] = f19 / f18;
                        int i29 = i25 + 2;
                        fArr2[i25 + 1] = ((i17 + i27) * f21) / f16;
                        if ((i22 == 0 && i27 == 0) || (i22 == 72 && i27 == 1)) {
                            System.arraycopy(fArr, i24, fArr, i28, 3);
                            i24 += 6;
                            i10 = 2;
                            System.arraycopy(fArr2, i25, fArr2, i29, 2);
                            i25 += 4;
                        } else {
                            i10 = 2;
                            i24 = i28;
                            i25 = i29;
                        }
                        i27++;
                        i26 = i10;
                        radians2 = f18;
                        f13 = f20;
                        f10 = f21;
                    }
                    i22++;
                    i18 = i24;
                    i19 = i25;
                    f14 = f15;
                    i21 = i23;
                    radians = f16;
                    f10 = f10;
                }
                i17 = i21;
            }
            e.a aVar2 = new e.a(new e.b(0, fArr, fArr2, 1));
            eVar = new e(aVar2, aVar2, i16);
        }
        this.f26652f.a(j11, eVar);
    }

    public final SurfaceTexture b() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            C1000s.a();
            this.f26649c.a();
            C1000s.a();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            C1000s.a();
            int i10 = iArr[0];
            GLES20.glBindTexture(36197, i10);
            C1000s.a();
            GLES20.glTexParameteri(36197, 10240, 9729);
            C1000s.a();
            GLES20.glTexParameteri(36197, 10241, 9729);
            C1000s.a();
            GLES20.glTexParameteri(36197, 10242, 33071);
            C1000s.a();
            GLES20.glTexParameteri(36197, 10243, 33071);
            C1000s.a();
            this.f26655j = i10;
        } catch (C1000s.a e10) {
            C1005x.e("Failed to initialize the renderer", e10);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f26655j);
        this.f26656k = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: Y3.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f26646a.f26647a.set(true);
            }
        });
        return this.f26656k;
    }

    @Override // Y3.a
    public final void onCameraMotion(long j10, float[] fArr) {
        this.f26650d.f26613c.a(j10, fArr);
    }

    @Override // Y3.a
    public final void onCameraMotionReset() {
        this.f26651e.b();
        c cVar = this.f26650d;
        cVar.f26613c.b();
        cVar.f26614d = false;
        this.f26648b.set(true);
    }
}
