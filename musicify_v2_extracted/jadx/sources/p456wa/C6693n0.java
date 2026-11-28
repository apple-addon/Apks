package p456wa;

import C4.f;
import F3.m;
import Nj.G;
import Qj.InterfaceC1833h;
import Qj.m0;
import Rb.n;
import Sa.P;
import U.InterfaceC2412l;
import U.L;
import U.w;
import V0.C2541g;
import V0.C2558y;
import Vb.A0;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.modalbottomsheet.d;
import com.google.android.renderscript.Toolkit;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.v;
import p150gi.e;
import p150gi.i;
import p252m1.InterfaceC5453k;
import p268mh.C5525w;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.C7012z0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6995q0;
import p506z0.S0;
import p506z0.T;
import p506z0.V;

/* JADX INFO: renamed from: wa.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6693n0 {

    /* JADX INFO: renamed from: wa.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.replayinapp.ReplayLegacyBackgroundShaderKt$LegacyBottomBackgroundShader$2$1", f = "ReplayLegacyBackgroundShader.kt", l = {207}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f82119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ L f82120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f82121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC6995q0 f82122d;

        /* JADX INFO: renamed from: wa.n0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0869a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC6995q0 f82123a;

            public C0869a(InterfaceC6995q0 interfaceC6995q0) {
                this.f82123a = interfaceC6995q0;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                float fFloatValue = ((Number) obj).floatValue();
                InterfaceC6995q0 interfaceC6995q0 = this.f82123a;
                interfaceC6995q0.o(fFloatValue);
                System.out.println(interfaceC6995q0.a());
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(L l, int i10, InterfaceC6995q0 interfaceC6995q0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f82120b = l;
            this.f82121c = i10;
            this.f82122d = interfaceC6995q0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f82120b, this.f82121c, this.f82122d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f82119a;
            if (i10 == 0) {
                r.b(obj);
                final L l = this.f82120b;
                final int i11 = this.f82121c;
                m0 m0VarL = f.l(new p308oi.a() { // from class: wa.m0
                    @Override // p308oi.a
                    public final Object invoke() {
                        int iA;
                        w wVarJ = l.j();
                        InterfaceC2412l interfaceC2412l = (InterfaceC2412l) v.m0(wVarJ.h());
                        if (interfaceC2412l == null || interfaceC2412l.getIndex() != wVarJ.k() - 1) {
                            iA = i11;
                        } else {
                            InterfaceC2412l interfaceC2412l2 = (InterfaceC2412l) v.m0(wVarJ.h());
                            int size = interfaceC2412l2 != null ? interfaceC2412l2.getSize() : 0;
                            int i12 = wVarJ.i();
                            InterfaceC2412l interfaceC2412l3 = (InterfaceC2412l) v.m0(wVarJ.h());
                            iA = size - (i12 - (interfaceC2412l3 != null ? interfaceC2412l3.a() : 0));
                        }
                        return Float.valueOf(iA);
                    }
                });
                C0869a c0869a = new C0869a(this.f82122d);
                this.f82119a = 1;
                if (m0VarL.collect(c0869a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final int i10, final int i11, final L l, InterfaceC6988n interfaceC6988n) {
        C6994q c6994qI = interfaceC6988n.i(-1227598184);
        int i12 = (c6994qI.e(i10) ? 4 : 2) | i11 | (c6994qI.O(l) ? 32 : 16);
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            T t9 = AndroidCompositionLocals_androidKt.f29971a;
            int iF = ExtensionsKt.f(((Configuration) c6994qI.y(t9)).screenWidthDp, c6994qI);
            int iF2 = ExtensionsKt.f(((Configuration) c6994qI.y(t9)).screenHeightDp, c6994qI);
            float f10 = iF;
            float f11 = iF2;
            float f12 = (f11 / 3.0f) / 16.0f;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((f10 / 2.0f) / 16.0f)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((f10 / 1.5f) / 16.0f)) << 32) | (((long) Float.floatToRawIntBits(ExtensionsKt.f(C6684j.f82091e, c6994qI) / 16.0f)) & 4294967295L);
            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L);
            List listA = P0.a(c6994qI, i10);
            List list = listA;
            if (list == null || list.isEmpty()) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(i10, l, i11) { // from class: wa.j0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f82092a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ L f82093b;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(1);
                            L l10 = this.f82093b;
                            C6693n0.a(this.f82092a, iM, l10, (InterfaceC6988n) obj);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (f10 / 16.0f), (int) (f11 / 16.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            c(m.L(((C2558y) listA.get(0)).f23313a), (f10 - Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32))) / 16.0f, (f11 - ((Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)) / 2.0f) * 1)) / 16.0f, jFloatToRawIntBits2, canvas);
            c(m.L(((C2558y) listA.get(2)).f23313a), ((Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> 32)) / 1.5f) * (-1.0f)) / 16.0f, (f11 - Float.intBitsToFloat((int) (jFloatToRawIntBits3 & 4294967295L))) / 16.0f, jFloatToRawIntBits3, canvas);
            c(m.L(((C2558y) listA.get(1)).f23313a), 0.0f, (f11 - (Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) / 2.0f)) / 16.0f, jFloatToRawIntBits, canvas);
            Bitmap bitmapB = Toolkit.b(Toolkit.a(Toolkit.f55374a, bitmapCreateBitmap, 25), iF, iF2);
            c6994qI.P(-1882350257);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new C7012z0(f11);
                c6994qI.t(objA);
            }
            InterfaceC6995q0 interfaceC6995q0 = (InterfaceC6995q0) objA;
            c6994qI.Y(false);
            c6994qI.P(-1882345756);
            boolean zE = c6994qI.e(iF2) | ((i12 & 112) == 32);
            Object objA2 = c6994qI.A();
            if (zE || objA2 == c0912a) {
                objA2 = new a(l, iF2, interfaceC6995q0, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            V.g(l, (p) objA2, c6994qI);
            C5525w c5525w = (C5525w) c6994qI.y(n.f17007b);
            O0.i iVarK = O0.i.a.f14365a;
            if (c5525w != null) {
                iVarK = Gj.f.k(iVarK, c5525w, 0.0f, 6);
            }
            c6994qI.P(-1882305283);
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = new A0(interfaceC6995q0, 7);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            K.A0.c(new C2541g(bitmapB), null, V0.L.a(iVarK, (l) objA3), InterfaceC5453k.a.f64985g, c6994qI, 24624, BR.isInitialized);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p(i10, l, i11) { // from class: wa.k0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f82097a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ L f82098b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    L l10 = this.f82098b;
                    C6693n0.a(this.f82097a, iM, l10, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final int i10, final p308oi.a<Float> alpha, final p308oi.a<Float> translateY, InterfaceC6988n interfaceC6988n, final int i11) {
        kotlin.jvm.internal.l.g(alpha, "alpha");
        kotlin.jvm.internal.l.g(translateY, "translateY");
        C6994q c6994qI = interfaceC6988n.i(1235828121);
        if ((((c6994qI.e(i10) ? 4 : 2) | i11) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            T t9 = AndroidCompositionLocals_androidKt.f29971a;
            int iF = ExtensionsKt.f(((Configuration) c6994qI.y(t9)).screenWidthDp, c6994qI);
            int iF2 = ExtensionsKt.f(((Configuration) c6994qI.y(t9)).screenHeightDp, c6994qI);
            float f10 = iF;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((f10 / 2.0f) / 16.0f)) << 32) | (((long) Float.floatToRawIntBits(ExtensionsKt.f(C6684j.f82087a, c6994qI) / 16.0f)) & 4294967295L);
            float f11 = C6684j.f82089c;
            float f12 = iF2;
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(ExtensionsKt.f(f11, c6994qI) / 16.0f)) << 32) | (((long) Float.floatToRawIntBits((f12 / 2.5f) / 16.0f)) & 4294967295L);
            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits((f10 / 1.5f) / 16.0f)) << 32) | (((long) Float.floatToRawIntBits(ExtensionsKt.f(C6684j.f82090d, c6994qI) / 16.0f)) & 4294967295L);
            List listA = P0.a(c6994qI, i10);
            List list = listA;
            if (list == null || list.isEmpty()) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(i10, alpha, translateY, i11) { // from class: wa.l0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f82101a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ a f82102b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ a f82103c;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(BR.thumbnailBGColor);
                            a aVar = this.f82102b;
                            a aVar2 = this.f82103c;
                            C6693n0.b(this.f82101a, aVar, aVar2, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (f10 / 16.0f), (int) (f12 / 16.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            c(m.L(((C2558y) listA.get(0)).f23313a), (iF - ExtensionsKt.f(f11 / 2.5f, c6994qI)) / 16.0f, 0.0f, jFloatToRawIntBits2, canvas);
            c(m.L(((C2558y) listA.get(2)).f23313a), (f10 - Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> 32))) / 16.0f, ((Float.intBitsToFloat((int) (jFloatToRawIntBits3 & 4294967295L)) / 2.0f) * (-1)) / 16.0f, jFloatToRawIntBits3, canvas);
            c(m.L(((C2558y) listA.get(1)).f23313a), (f10 - (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) / 1.5f)) / 16.0f, ExtensionsKt.f(C6684j.f82088b, c6994qI) / 16.0f, jFloatToRawIntBits, canvas);
            Bitmap bitmapB = Toolkit.b(Toolkit.a(Toolkit.f55374a, bitmapCreateBitmap, 25), iF, iF2);
            C5525w c5525w = (C5525w) c6994qI.y(n.f17007b);
            O0.i iVarK = O0.i.a.f14365a;
            if (c5525w != null) {
                iVarK = Gj.f.k(iVarK, c5525w, 0.0f, 6);
            }
            c6994qI.P(1524507074);
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new P(alpha, 5, translateY);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            K.A0.c(new C2541g(bitmapB), null, V0.L.a(iVarK, (l) objA), InterfaceC5453k.a.f64985g, c6994qI, 24624, BR.isInitialized);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new d(i10, alpha, translateY, i11);
        }
    }

    public static final void c(int i10, float f10, float f11, long j10, Canvas canvas) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i10);
        canvas.drawOval(new RectF(f10, f11, Float.intBitsToFloat((int) (j10 >> 32)) + f10, Float.intBitsToFloat((int) (j10 & 4294967295L)) + f11), paint);
    }
}
