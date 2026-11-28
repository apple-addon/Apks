package p808p1;

import ai.C8537n;
import android.graphics.Paint;
import android.graphics.RenderNode;
import android.os.Build;
import android.view.ViewParent;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import com.apple.android.music.library3.librarypin.C13018p;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p112F3.C1255m;
import p152H1.C1878n;
import p194J2.C2443a;
import p195J3.C2497f;
import p295O1.C4296j;
import p295O1.C4298l;
import p295O1.C4299m;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p352Qg.C4791b;
import p419U0.C6542b;
import p419U0.C6543c;
import p419U0.C6544d;
import p419U0.C6545e;
import p438V0.AbstractC6974U;
import p438V0.C6973T;
import p438V0.C6980a;
import p438V0.C6985c0;
import p438V0.C7000k;
import p438V0.C7003l0;
import p438V0.C7004m;
import p438V0.C7017y;
import p438V0.InterfaceC6963I;
import p438V0.InterfaceC6977X;
import p438V0.InterfaceC7016x;
import p478X0.C7564a;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p498Y0.C7883h;
import p649g1.C18623c;
import p741l1.C20115a;
import p786o1.AbstractC20995d0;
import p786o1.InterfaceC21019p0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: p1.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21375A0 implements InterfaceC21019p0 {

    /* JADX INFO: renamed from: H */
    public int f69430H;

    /* JADX INFO: renamed from: L */
    public long f69431L;

    /* JADX INFO: renamed from: M */
    public AbstractC6974U f69432M;

    /* JADX INFO: renamed from: Q */
    public boolean f69433Q;

    /* JADX INFO: renamed from: T */
    public boolean f69434T;

    /* JADX INFO: renamed from: U */
    public boolean f69435U;

    /* JADX INFO: renamed from: V */
    public boolean f69436V;

    /* JADX INFO: renamed from: W */
    public final C21504z0 f69437W;

    /* JADX INFO: renamed from: a */
    public C7880e f69438a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6963I f69439b;

    /* JADX INFO: renamed from: c */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f69440c;

    /* JADX INFO: renamed from: d */
    public InterfaceC21237p<? super InterfaceC7016x, ? super C7880e, Unit> f69441d;

    /* JADX INFO: renamed from: e */
    public AbstractC20995d0.f f69442e;

    /* JADX INFO: renamed from: f */
    public long f69443f;

    /* JADX INFO: renamed from: g */
    public boolean f69444g;

    /* JADX INFO: renamed from: h */
    public final float[] f69445h;

    /* JADX INFO: renamed from: j */
    public float[] f69446j;

    /* JADX INFO: renamed from: k */
    public boolean f69447k;

    /* JADX INFO: renamed from: l */
    public InterfaceC4289c f69448l;

    /* JADX INFO: renamed from: x */
    public EnumC4300n f69449x;

    /* JADX INFO: renamed from: y */
    public final C7564a f69450y;

    public C21375A0(C7880e c7880e, InterfaceC6963I interfaceC6963I, ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, InterfaceC21237p interfaceC21237p, AbstractC20995d0.f fVar) {
        this.f69438a = c7880e;
        this.f69439b = interfaceC6963I;
        this.f69440c = viewTreeObserverOnGlobalLayoutListenerC8824a;
        this.f69441d = interfaceC21237p;
        this.f69442e = fVar;
        long j10 = Log.LOG_LEVEL_OFF;
        this.f69443f = (j10 & 4294967295L) | (j10 << 32);
        this.f69445h = C6973T.m9363a();
        this.f69448l = C18623c.m24747b();
        this.f69449x = EnumC4300n.Ltr;
        this.f69450y = new C7564a();
        this.f69431L = C7003l0.f23589b;
        this.f69435U = true;
        this.f69437W = new C21504z0(this);
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: a */
    public final void mo27784a(float[] fArr) {
        C6973T.m9367e(fArr, m28140m());
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: b */
    public final void mo27785b(C6542b c6542b, boolean z10) {
        float[] fArrM28139l = z10 ? m28139l() : m28140m();
        if (this.f69435U) {
            return;
        }
        if (fArrM28139l != null) {
            C6973T.m9365c(fArrM28139l, c6542b);
            return;
        }
        c6542b.f22015a = 0.0f;
        c6542b.f22016b = 0.0f;
        c6542b.f22017c = 0.0f;
        c6542b.f22018d = 0.0f;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: c */
    public final long mo27786c(long j10, boolean z10) {
        float[] fArrM28140m;
        if (z10) {
            fArrM28140m = m28139l();
            if (fArrM28140m == null) {
                return 9187343241974906880L;
            }
        } else {
            fArrM28140m = m28140m();
        }
        return this.f69435U ? j10 : C6973T.m9364b(j10, fArrM28140m);
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: d */
    public final void mo27787d(long j10) {
        if (C4298l.m6491b(j10, this.f69443f)) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f69440c;
        if (viewTreeObserverOnGlobalLayoutListenerC8824a.f30518x) {
            viewTreeObserverOnGlobalLayoutListenerC8824a.m11473R(-4.0f);
        }
        this.f69443f = j10;
        if (this.f69447k || this.f69444g) {
            return;
        }
        viewTreeObserverOnGlobalLayoutListenerC8824a.invalidate();
        if (true != this.f69447k) {
            this.f69447k = true;
            viewTreeObserverOnGlobalLayoutListenerC8824a.m11456A(this, true);
        }
    }

    @Override // p786o1.InterfaceC21019p0
    public final void destroy() {
        C4791b c4791b;
        Reference referencePoll;
        C0212c c0212c;
        this.f69441d = null;
        this.f69442e = null;
        this.f69444g = true;
        boolean z10 = this.f69447k;
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f69440c;
        if (z10) {
            this.f69447k = false;
            viewTreeObserverOnGlobalLayoutListenerC8824a.m11456A(this, false);
        }
        InterfaceC6963I interfaceC6963I = this.f69439b;
        if (interfaceC6963I != null) {
            interfaceC6963I.mo8264a(this.f69438a);
            do {
                c4791b = viewTreeObserverOnGlobalLayoutListenerC8824a.f30470X0;
                referencePoll = ((ReferenceQueue) c4791b.f16025b).poll();
                c0212c = (C0212c) c4791b.f16024a;
                if (referencePoll != null) {
                    c0212c.m411s(referencePoll);
                }
            } while (referencePoll != null);
            c0212c.m403e(new WeakReference(this, (ReferenceQueue) c4791b.f16025b));
            viewTreeObserverOnGlobalLayoutListenerC8824a.f30497i0.m2028k(this);
        }
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: e */
    public final void mo27788e(C6985c0 c6985c0) {
        AbstractC20995d0.f fVar;
        int i10;
        AbstractC20995d0.f fVar2;
        int i11 = c6985c0.f23529a | this.f69430H;
        this.f69449x = c6985c0.f23525V;
        this.f69448l = c6985c0.f23524U;
        int i12 = i11 & 4096;
        if (i12 != 0) {
            this.f69431L = c6985c0.f23519H;
        }
        if ((i11 & 1) != 0) {
            C7880e c7880e = this.f69438a;
            float f10 = c6985c0.f23530b;
            C7883h c7883h = c7880e.f26896a;
            if (c7883h.f26931j != f10) {
                c7883h.f26931j = f10;
                c7883h.f26924c.setScaleX(f10);
            }
        }
        if ((i11 & 2) != 0) {
            C7880e c7880e2 = this.f69438a;
            float f11 = c6985c0.f23531c;
            C7883h c7883h2 = c7880e2.f26896a;
            if (c7883h2.f26932k != f11) {
                c7883h2.f26932k = f11;
                c7883h2.f26924c.setScaleY(f11);
            }
        }
        if ((i11 & 4) != 0) {
            this.f69438a.m10327h(c6985c0.f23532d);
        }
        if ((i11 & 8) != 0) {
            C7880e c7880e3 = this.f69438a;
            float f12 = c6985c0.f23533e;
            C7883h c7883h3 = c7880e3.f26896a;
            if (c7883h3.f26933l != f12) {
                c7883h3.f26933l = f12;
                c7883h3.f26924c.setTranslationX(f12);
            }
        }
        if ((i11 & 16) != 0) {
            C7880e c7880e4 = this.f69438a;
            float f13 = c6985c0.f23534f;
            C7883h c7883h4 = c7880e4.f26896a;
            if (c7883h4.f26934m != f13) {
                c7883h4.f26934m = f13;
                c7883h4.f26924c.setTranslationY(f13);
            }
        }
        boolean z10 = true;
        if ((i11 & 32) != 0) {
            C7880e c7880e5 = this.f69438a;
            float f14 = c6985c0.f23535g;
            C7883h c7883h5 = c7880e5.f26896a;
            if (c7883h5.f26935n != f14) {
                c7883h5.f26935n = f14;
                c7883h5.f26924c.setElevation(f14);
                c7880e5.f26902g = true;
                c7880e5.m10320a();
            }
            if (c6985c0.f23535g > 0.0f && !this.f69436V && (fVar2 = this.f69442e) != null) {
                fVar2.invoke();
            }
        }
        if ((i11 & 64) != 0) {
            C7880e c7880e6 = this.f69438a;
            long j10 = c6985c0.f23536h;
            C7883h c7883h6 = c7880e6.f26896a;
            if (!C7017y.m9470c(j10, c7883h6.f26936o)) {
                c7883h6.f26936o = j10;
                c7883h6.f26924c.setAmbientShadowColor(C1255m.m2187L(j10));
            }
        }
        if ((i11 & 128) != 0) {
            C7880e c7880e7 = this.f69438a;
            long j11 = c6985c0.f23537j;
            C7883h c7883h7 = c7880e7.f26896a;
            if (!C7017y.m9470c(j11, c7883h7.f26937p)) {
                c7883h7.f26937p = j11;
                c7883h7.f26924c.setSpotShadowColor(C1255m.m2187L(j11));
            }
        }
        if ((i11 & 1024) != 0) {
            C7880e c7880e8 = this.f69438a;
            float f15 = c6985c0.f23540x;
            C7883h c7883h8 = c7880e8.f26896a;
            if (c7883h8.f26940s != f15) {
                c7883h8.f26940s = f15;
                c7883h8.f26924c.setRotationZ(f15);
            }
        }
        if ((i11 & 256) != 0) {
            C7880e c7880e9 = this.f69438a;
            float f16 = c6985c0.f23538k;
            C7883h c7883h9 = c7880e9.f26896a;
            if (c7883h9.f26938q != f16) {
                c7883h9.f26938q = f16;
                c7883h9.f26924c.setRotationX(f16);
            }
        }
        if ((i11 & 512) != 0) {
            C7880e c7880e10 = this.f69438a;
            float f17 = c6985c0.f23539l;
            C7883h c7883h10 = c7880e10.f26896a;
            if (c7883h10.f26939r != f17) {
                c7883h10.f26939r = f17;
                c7883h10.f26924c.setRotationY(f17);
            }
        }
        if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            C7880e c7880e11 = this.f69438a;
            float f18 = c6985c0.f23541y;
            C7883h c7883h11 = c7880e11.f26896a;
            if (c7883h11.f26941t != f18) {
                c7883h11.f26941t = f18;
                c7883h11.f26924c.setCameraDistance(f18);
            }
        }
        if (i12 != 0) {
            if (C7003l0.m9445a(this.f69431L, C7003l0.f23589b)) {
                C7880e c7880e12 = this.f69438a;
                if (!C6543c.m8812b(c7880e12.f26917v, 9205357640488583168L)) {
                    c7880e12.f26917v = 9205357640488583168L;
                    c7880e12.f26896a.f26924c.resetPivot();
                }
            } else {
                C7880e c7880e13 = this.f69438a;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(C7003l0.m9447c(this.f69431L) * ((int) (this.f69443f & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(C7003l0.m9446b(this.f69431L) * ((int) (this.f69443f >> 32)))) << 32);
                if (!C6543c.m8812b(c7880e13.f26917v, jFloatToRawIntBits)) {
                    c7880e13.f26917v = jFloatToRawIntBits;
                    long j12 = 9223372034707292159L & jFloatToRawIntBits;
                    RenderNode renderNode = c7880e13.f26896a.f26924c;
                    if (j12 == 9205357640488583168L) {
                        renderNode.resetPivot();
                    } else {
                        renderNode.setPivotX(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
                        renderNode.setPivotY(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)));
                    }
                }
            }
        }
        if ((i11 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            this.f69438a.m10328i(c6985c0.f23521M);
        }
        if ((131072 & i11) != 0) {
            this.f69438a.m10329j(c6985c0.f23526W);
        }
        if ((262144 & i11) != 0) {
            C7883h c7883h12 = this.f69438a.f26896a;
        }
        if ((524288 & i11) != 0) {
            C7880e c7880e14 = this.f69438a;
            int i13 = c6985c0.f23527X;
            C7883h c7883h13 = c7880e14.f26896a;
            if (c7883h13.f26930i != i13) {
                c7883h13.f26930i = i13;
                Paint paint = c7883h13.f26926e;
                if (paint == null) {
                    paint = new Paint();
                    c7883h13.f26926e = paint;
                }
                paint.setBlendMode(C6980a.m9405a(i13));
                c7883h13.m10339f();
            }
        }
        if ((32768 & i11) != 0) {
            C7880e c7880e15 = this.f69438a;
            int i14 = c6985c0.f23522Q;
            if (i14 == 0) {
                i10 = 0;
            } else if (i14 == 1) {
                i10 = 1;
            } else {
                i10 = 2;
                if (i14 != 2) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            C7883h c7883h14 = c7880e15.f26896a;
            if (c7883h14.f26946y != i10) {
                c7883h14.f26946y = i10;
                c7883h14.m10339f();
            }
        }
        if ((i11 & 7963) != 0) {
            this.f69433Q = true;
            this.f69434T = true;
        }
        if (C19981l.m26521c(this.f69432M, c6985c0.f23528Y)) {
            z10 = false;
        } else {
            AbstractC6974U abstractC6974U = c6985c0.f23528Y;
            this.f69432M = abstractC6974U;
            if (abstractC6974U != null) {
                C7882g.m10333b(this.f69438a, abstractC6974U);
                if ((abstractC6974U instanceof AbstractC6974U.a) && Build.VERSION.SDK_INT < 33 && (fVar = this.f69442e) != null) {
                    fVar.invoke();
                }
            }
        }
        this.f69430H = c6985c0.f23529a;
        if (i11 != 0 || z10) {
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f69440c;
            ViewParent parent = viewTreeObserverOnGlobalLayoutListenerC8824a.getParent();
            if (parent != null) {
                parent.onDescendantInvalidated(viewTreeObserverOnGlobalLayoutListenerC8824a, viewTreeObserverOnGlobalLayoutListenerC8824a);
            }
            if (viewTreeObserverOnGlobalLayoutListenerC8824a.f30518x) {
                viewTreeObserverOnGlobalLayoutListenerC8824a.m11473R(0.0f);
            }
        }
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: f */
    public final void mo27789f(InterfaceC7016x interfaceC7016x, C7880e c7880e) {
        mo27794k();
        this.f69436V = this.f69438a.f26896a.f26935n > 0.0f;
        C7564a c7564a = this.f69450y;
        C7564a.b bVar = c7564a.f25710b;
        bVar.m10023e(interfaceC7016x);
        bVar.f25718b = c7880e;
        C7882g.m10332a(c7564a, this.f69438a);
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: g */
    public final boolean mo27790g(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        C7880e c7880e = this.f69438a;
        if (!c7880e.f26918w) {
            return true;
        }
        AbstractC6974U abstractC6974UM10324e = c7880e.m10324e();
        if (abstractC6974UM10324e instanceof AbstractC6974U.b) {
            C6544d c6544d = ((AbstractC6974U.b) abstractC6974UM10324e).f23506a;
            return c6544d.f22021a <= fIntBitsToFloat && fIntBitsToFloat < c6544d.f22023c && c6544d.f22022b <= fIntBitsToFloat2 && fIntBitsToFloat2 < c6544d.f22024d;
        }
        if (!(abstractC6974UM10324e instanceof AbstractC6974U.c)) {
            if (abstractC6974UM10324e instanceof AbstractC6974U.a) {
                return C21427Z0.m28169a(((AbstractC6974U.a) abstractC6974UM10324e).f23505a, fIntBitsToFloat, fIntBitsToFloat2);
            }
            throw new C8537n();
        }
        C6545e c6545e = ((AbstractC6974U.c) abstractC6974UM10324e).f23507a;
        if (fIntBitsToFloat >= c6545e.f22025a) {
            float f10 = c6545e.f22027c;
            if (fIntBitsToFloat < f10) {
                float f11 = c6545e.f22026b;
                if (fIntBitsToFloat2 >= f11) {
                    float f12 = c6545e.f22028d;
                    if (fIntBitsToFloat2 < f12) {
                        long j11 = c6545e.f22029e;
                        int i10 = (int) (j11 >> 32);
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i10);
                        long j12 = c6545e.f22030f;
                        int i11 = (int) (j12 >> 32);
                        if (Float.intBitsToFloat(i11) + fIntBitsToFloat3 <= c6545e.m8831b()) {
                            long j13 = c6545e.f22032h;
                            int i12 = (int) (j13 >> 32);
                            float fIntBitsToFloat4 = Float.intBitsToFloat(i12);
                            long j14 = c6545e.f22031g;
                            int i13 = (int) (j14 >> 32);
                            if (Float.intBitsToFloat(i13) + fIntBitsToFloat4 <= c6545e.m8831b()) {
                                int i14 = (int) (j11 & 4294967295L);
                                int i15 = (int) (j13 & 4294967295L);
                                if (Float.intBitsToFloat(i15) + Float.intBitsToFloat(i14) <= c6545e.m8830a()) {
                                    int i16 = (int) (j12 & 4294967295L);
                                    int i17 = (int) (j14 & 4294967295L);
                                    if (Float.intBitsToFloat(i17) + Float.intBitsToFloat(i16) <= c6545e.m8830a()) {
                                        float fIntBitsToFloat5 = Float.intBitsToFloat(i10);
                                        float f13 = c6545e.f22025a;
                                        float f14 = fIntBitsToFloat5 + f13;
                                        float fIntBitsToFloat6 = Float.intBitsToFloat(i14) + f11;
                                        float fIntBitsToFloat7 = f10 - Float.intBitsToFloat(i11);
                                        float fIntBitsToFloat8 = f11 + Float.intBitsToFloat(i16);
                                        float fIntBitsToFloat9 = f10 - Float.intBitsToFloat(i13);
                                        float fIntBitsToFloat10 = f12 - Float.intBitsToFloat(i17);
                                        float fIntBitsToFloat11 = f12 - Float.intBitsToFloat(i15);
                                        float fIntBitsToFloat12 = Float.intBitsToFloat(i12) + f13;
                                        if (fIntBitsToFloat < f14 && fIntBitsToFloat2 < fIntBitsToFloat6) {
                                            return C21427Z0.m28170b(fIntBitsToFloat, fIntBitsToFloat2, f14, fIntBitsToFloat6, c6545e.f22029e);
                                        }
                                        if (fIntBitsToFloat < fIntBitsToFloat12 && fIntBitsToFloat2 > fIntBitsToFloat11) {
                                            return C21427Z0.m28170b(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat12, fIntBitsToFloat11, c6545e.f22032h);
                                        }
                                        if (fIntBitsToFloat > fIntBitsToFloat7 && fIntBitsToFloat2 < fIntBitsToFloat8) {
                                            return C21427Z0.m28170b(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat7, fIntBitsToFloat8, c6545e.f22030f);
                                        }
                                        if (fIntBitsToFloat > fIntBitsToFloat9 && fIntBitsToFloat2 > fIntBitsToFloat10) {
                                            return C21427Z0.m28170b(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat9, fIntBitsToFloat10, c6545e.f22031g);
                                        }
                                    }
                                }
                            }
                            fIntBitsToFloat2 = fIntBitsToFloat2;
                            fIntBitsToFloat = fIntBitsToFloat;
                        }
                        C7000k c7000kM9449a = C7004m.m9449a();
                        c7000kM9449a.mo9386A(c6545e, InterfaceC6977X.a.CounterClockwise);
                        return C21427Z0.m28169a(c7000kM9449a, fIntBitsToFloat, fIntBitsToFloat2);
                    }
                }
            }
        }
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: getUnderlyingMatrix-sQKQjiQ */
    public final float[] mo32872getUnderlyingMatrixsQKQjiQ() {
        return m28140m();
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: h */
    public final void mo27791h(InterfaceC21237p interfaceC21237p, AbstractC20995d0.f fVar) {
        InterfaceC6963I interfaceC6963I = this.f69439b;
        if (interfaceC6963I == null) {
            throw C2497f.m3983a("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.f69438a.f26914s) {
            C20115a.m26656a("layer should have been released before reuse");
        }
        this.f69438a = interfaceC6963I.mo8266c();
        this.f69444g = false;
        this.f69441d = interfaceC21237p;
        this.f69442e = fVar;
        this.f69433Q = false;
        this.f69434T = false;
        this.f69435U = true;
        C6973T.m9366d(this.f69445h);
        float[] fArr = this.f69446j;
        if (fArr != null) {
            C6973T.m9366d(fArr);
        }
        this.f69431L = C7003l0.f23589b;
        this.f69436V = false;
        long j10 = Log.LOG_LEVEL_OFF;
        this.f69443f = (j10 & 4294967295L) | (j10 << 32);
        this.f69432M = null;
        this.f69430H = 0;
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: i */
    public final void mo27792i(float[] fArr) {
        float[] fArrM28139l = m28139l();
        if (fArrM28139l != null) {
            C6973T.m9367e(fArr, fArrM28139l);
        }
    }

    @Override // p786o1.InterfaceC21019p0
    public final void invalidate() {
        if (this.f69447k || this.f69444g) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f69440c;
        viewTreeObserverOnGlobalLayoutListenerC8824a.invalidate();
        if (true != this.f69447k) {
            this.f69447k = true;
            viewTreeObserverOnGlobalLayoutListenerC8824a.m11456A(this, true);
        }
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: j */
    public final void mo27793j(long j10) {
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f69440c;
        if (viewTreeObserverOnGlobalLayoutListenerC8824a.f30518x) {
            viewTreeObserverOnGlobalLayoutListenerC8824a.m11473R(-4.0f);
        }
        C7880e c7880e = this.f69438a;
        if (!C4296j.m6482b(c7880e.f26915t, j10)) {
            c7880e.f26915t = j10;
            long j11 = c7880e.f26916u;
            int i10 = (int) (j10 >> 32);
            int i11 = (int) (j10 & 4294967295L);
            C7883h c7883h = c7880e.f26896a;
            RenderNode renderNode = c7883h.f26924c;
            renderNode.setPosition(i10, i11, ((int) (j11 >> 32)) + i10, ((int) (4294967295L & j11)) + i11);
            c7883h.f26925d = C4299m.m6495c(j11);
        }
        ViewParent parent = viewTreeObserverOnGlobalLayoutListenerC8824a.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(viewTreeObserverOnGlobalLayoutListenerC8824a, viewTreeObserverOnGlobalLayoutListenerC8824a);
        }
    }

    @Override // p786o1.InterfaceC21019p0
    /* JADX INFO: renamed from: k */
    public final void mo27794k() {
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f69440c;
        boolean z10 = viewTreeObserverOnGlobalLayoutListenerC8824a.f30518x;
        if (this.f69447k) {
            if (!C7003l0.m9445a(this.f69431L, C7003l0.f23589b) && !C4298l.m6491b(this.f69438a.f26916u, this.f69443f)) {
                C7880e c7880e = this.f69438a;
                float fM9446b = C7003l0.m9446b(this.f69431L) * ((int) (this.f69443f >> 32));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(C7003l0.m9447c(this.f69431L) * ((int) (this.f69443f & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fM9446b) << 32);
                if (!C6543c.m8812b(c7880e.f26917v, jFloatToRawIntBits)) {
                    c7880e.f26917v = jFloatToRawIntBits;
                    long j10 = 9223372034707292159L & jFloatToRawIntBits;
                    RenderNode renderNode = c7880e.f26896a.f26924c;
                    if (j10 == 9205357640488583168L) {
                        renderNode.resetPivot();
                    } else {
                        renderNode.setPivotX(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
                        renderNode.setPivotY(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)));
                    }
                }
            }
            this.f69438a.m10326g(this.f69448l, this.f69449x, this.f69443f, this.f69437W);
            if (this.f69447k) {
                this.f69447k = false;
                viewTreeObserverOnGlobalLayoutListenerC8824a.m11456A(this, false);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final float[] m28139l() {
        float[] fArrM9363a = this.f69446j;
        if (fArrM9363a == null) {
            fArrM9363a = C6973T.m9363a();
            this.f69446j = fArrM9363a;
        }
        if (this.f69434T) {
            this.f69434T = false;
            float[] fArrM28140m = m28140m();
            if (this.f69435U) {
                return fArrM28140m;
            }
            if (!C1878n.m3123f(fArrM28140m, fArrM9363a)) {
                fArrM9363a[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrM9363a[0])) {
            return null;
        }
        return fArrM9363a;
    }

    /* JADX INFO: renamed from: m */
    public final float[] m28140m() {
        boolean z10 = this.f69433Q;
        float[] fArr = this.f69445h;
        if (z10) {
            C7880e c7880e = this.f69438a;
            long jM3844g = c7880e.f26917v;
            if ((9223372034707292159L & jM3844g) == 9205357640488583168L) {
                jM3844g = C2443a.m3844g(C4299m.m6495c(this.f69443f));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jM3844g >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM3844g & 4294967295L));
            C7883h c7883h = c7880e.f26896a;
            float f10 = c7883h.f26933l;
            float f11 = c7883h.f26934m;
            float f12 = c7883h.f26938q;
            float f13 = c7883h.f26939r;
            float f14 = c7883h.f26940s;
            float f15 = c7883h.f26931j;
            float f16 = c7883h.f26932k;
            double d10 = ((double) f12) * 0.017453292519943295d;
            float fSin = (float) Math.sin(d10);
            float fCos = (float) Math.cos(d10);
            float f17 = -fSin;
            float f18 = (f11 * fCos) - (0.0f * fSin);
            float f19 = (0.0f * fCos) + (f11 * fSin);
            double d11 = ((double) f13) * 0.017453292519943295d;
            float fSin2 = (float) Math.sin(d11);
            float fCos2 = (float) Math.cos(d11);
            float f20 = -fSin2;
            float f21 = fSin * fSin2;
            float f22 = fSin * fCos2;
            float f23 = fCos * fSin2;
            float f24 = fCos * fCos2;
            float f25 = (f19 * fSin2) + (f10 * fCos2);
            float f26 = (f19 * fCos2) + ((-f10) * fSin2);
            double d12 = ((double) f14) * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d12);
            float fCos3 = (float) Math.cos(d12);
            float f27 = -fSin3;
            float f28 = (fCos3 * f21) + (f27 * fCos2);
            float f29 = (f21 * fSin3) + (fCos2 * fCos3);
            float f30 = fSin3 * fCos;
            float f31 = f29 * f15;
            float f32 = f30 * f15;
            float f33 = ((fSin3 * f22) + (fCos3 * f20)) * f15;
            float f34 = f28 * f16;
            float f35 = fCos * fCos3 * f16;
            float f36 = ((fCos3 * f22) + (f27 * f20)) * f16;
            float f37 = f23 * 1.0f;
            float f38 = f17 * 1.0f;
            float f39 = f24 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f31;
                fArr[1] = f32;
                fArr[2] = f33;
                fArr[3] = 0.0f;
                fArr[4] = f34;
                fArr[5] = f35;
                fArr[6] = f36;
                fArr[7] = 0.0f;
                fArr[8] = f37;
                fArr[9] = f38;
                fArr[10] = f39;
                fArr[11] = 0.0f;
                float f40 = -fIntBitsToFloat;
                fArr[12] = ((f31 * f40) - (fIntBitsToFloat2 * f34)) + f25 + fIntBitsToFloat;
                fArr[13] = ((f32 * f40) - (fIntBitsToFloat2 * f35)) + f18 + fIntBitsToFloat2;
                fArr[14] = ((f40 * f33) - (fIntBitsToFloat2 * f36)) + f26;
                fArr[15] = 1.0f;
            }
            this.f69433Q = false;
            this.f69435U = C13018p.m16748k(fArr);
        }
        return fArr;
    }
}
