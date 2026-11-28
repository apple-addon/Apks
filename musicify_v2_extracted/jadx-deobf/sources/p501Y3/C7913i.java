package p501Y3;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p047C3.C0497K;
import p047C3.C0505T;
import p047C3.C0545s;
import p047C3.C0550x;
import p481X3.InterfaceC7647n;
import p987z3.C25739r;

/* JADX INFO: renamed from: Y3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7913i implements InterfaceC7647n, InterfaceC7905a {

    /* JADX INFO: renamed from: j */
    public int f27013j;

    /* JADX INFO: renamed from: k */
    public SurfaceTexture f27014k;

    /* JADX INFO: renamed from: y */
    public byte[] f27017y;

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f27005a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f27006b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c */
    public final C7911g f27007c = new C7911g();

    /* JADX INFO: renamed from: d */
    public final C7907c f27008d = new C7907c();

    /* JADX INFO: renamed from: e */
    public final C0505T<Long> f27009e = new C0505T<>();

    /* JADX INFO: renamed from: f */
    public final C0505T<C7909e> f27010f = new C0505T<>();

    /* JADX INFO: renamed from: g */
    public final float[] f27011g = new float[16];

    /* JADX INFO: renamed from: h */
    public final float[] f27012h = new float[16];

    /* JADX INFO: renamed from: l */
    public volatile int f27015l = 0;

    /* JADX INFO: renamed from: x */
    public int f27016x = -1;

    @Override // p481X3.InterfaceC7647n
    /* JADX INFO: renamed from: a */
    public final void mo3561a(long j10, long j11, C25739r c25739r, MediaFormat mediaFormat) {
        int i10;
        ArrayList<C7909e.a> arrayListM10372a;
        this.f27009e.m921a(j11, Long.valueOf(j10));
        byte[] bArr = c25739r.f88812C;
        int i11 = c25739r.f88813D;
        byte[] bArr2 = this.f27017y;
        int i12 = this.f27016x;
        this.f27017y = bArr;
        if (i11 == -1) {
            i11 = this.f27015l;
        }
        this.f27016x = i11;
        if (i12 == i11 && Arrays.equals(bArr2, this.f27017y)) {
            return;
        }
        byte[] bArr3 = this.f27017y;
        C7909e c7909e = null;
        if (bArr3 != null) {
            int i13 = this.f27016x;
            C0497K c0497k = new C0497K(bArr3);
            try {
                c0497k.m884O(4);
                int iM894m = c0497k.m894m();
                c0497k.m883N(0);
                if (iM894m == 1886547818) {
                    c0497k.m884O(8);
                    int i14 = c0497k.f1632b;
                    int i15 = c0497k.f1633c;
                    while (true) {
                        if (i14 < i15) {
                            int iM894m2 = c0497k.m894m() + i14;
                            if (iM894m2 > i14 && iM894m2 <= i15) {
                                int iM894m3 = c0497k.m894m();
                                if (iM894m3 != 2037673328 && iM894m3 != 1836279920) {
                                    c0497k.m883N(iM894m2);
                                    i14 = iM894m2;
                                }
                                c0497k.m882M(iM894m2);
                                arrayListM10372a = C7910f.m10372a(c0497k);
                            }
                        }
                        arrayListM10372a = null;
                    }
                } else {
                    arrayListM10372a = C7910f.m10372a(c0497k);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (arrayListM10372a != null) {
                int size = arrayListM10372a.size();
                if (size == 1) {
                    C7909e.a aVar = arrayListM10372a.get(0);
                    c7909e = new C7909e(aVar, aVar, i13);
                } else if (size == 2) {
                    c7909e = new C7909e(arrayListM10372a.get(0), arrayListM10372a.get(1), i13);
                }
            }
        }
        if (c7909e == null || !C7911g.m10373b(c7909e)) {
            int i16 = this.f27016x;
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
            C7909e.a aVar2 = new C7909e.a(new C7909e.b(0, fArr, fArr2, 1));
            c7909e = new C7909e(aVar2, aVar2, i16);
        }
        this.f27010f.m921a(j11, c7909e);
    }

    /* JADX INFO: renamed from: b */
    public final SurfaceTexture m10375b() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            C0545s.m1047a();
            this.f27007c.m10374a();
            C0545s.m1047a();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            C0545s.m1047a();
            int i10 = iArr[0];
            GLES20.glBindTexture(36197, i10);
            C0545s.m1047a();
            GLES20.glTexParameteri(36197, 10240, 9729);
            C0545s.m1047a();
            GLES20.glTexParameteri(36197, 10241, 9729);
            C0545s.m1047a();
            GLES20.glTexParameteri(36197, 10242, 33071);
            C0545s.m1047a();
            GLES20.glTexParameteri(36197, 10243, 33071);
            C0545s.m1047a();
            this.f27013j = i10;
        } catch (C0545s.a e10) {
            C0550x.m1060e("Failed to initialize the renderer", e10);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f27013j);
        this.f27014k = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: Y3.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.f27004a.f27005a.set(true);
            }
        });
        return this.f27014k;
    }

    @Override // p501Y3.InterfaceC7905a
    public final void onCameraMotion(long j10, float[] fArr) {
        this.f27008d.f26971c.m921a(j10, fArr);
    }

    @Override // p501Y3.InterfaceC7905a
    public final void onCameraMotionReset() {
        this.f27009e.m922b();
        C7907c c7907c = this.f27008d;
        c7907c.f26971c.m922b();
        c7907c.f26972d = false;
        this.f27006b.set(true);
    }
}
