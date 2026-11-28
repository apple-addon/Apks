package p930wa;

import ai.C8541r;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.modalbottomsheet.C15968d;
import com.google.android.renderscript.Toolkit;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p048C4.C0558f;
import p112F3.C1255m;
import p149Gj.C1715f;
import p212K.C2942A0;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4866h;
import p368Rb.C5068n;
import p388Sa.C5779P;
import p418U.C6509L;
import p418U.InterfaceC6526l;
import p418U.InterfaceC6537w;
import p438V0.C6966L;
import p438V0.C6992g;
import p438V0.C7017y;
import p449Vb.C7086A0;
import p757m1.InterfaceC20527k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.C25641z0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: wa.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24622n0 {

    /* JADX INFO: renamed from: wa.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayLegacyBackgroundShaderKt$LegacyBottomBackgroundShader$2$1", m24904f = "ReplayLegacyBackgroundShader.kt", m24905l = {207}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f83963a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6509L f83964b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f83965c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25614q0 f83966d;

        /* JADX INFO: renamed from: wa.n0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26281a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC25614q0 f83967a;

            public C26281a(InterfaceC25614q0 interfaceC25614q0) {
                this.f83967a = interfaceC25614q0;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                float fFloatValue = ((Number) obj).floatValue();
                InterfaceC25614q0 interfaceC25614q0 = this.f83967a;
                interfaceC25614q0.mo31896o(fFloatValue);
                System.out.println(interfaceC25614q0.mo31756a());
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6509L c6509l, int i10, InterfaceC25614q0 interfaceC25614q0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f83964b = c6509l;
            this.f83965c = i10;
            this.f83966d = interfaceC25614q0;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f83964b, this.f83965c, this.f83966d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f83963a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                final C6509L c6509l = this.f83964b;
                final int i11 = this.f83965c;
                C4877m0 c4877m0M1097l = C0558f.m1097l(new InterfaceC21222a() { // from class: wa.m0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        int iMo8727a;
                        InterfaceC6537w interfaceC6537wM8759j = c6509l.m8759j();
                        InterfaceC6526l interfaceC6526l = (InterfaceC6526l) C10083v.m14457m0(interfaceC6537wM8759j.mo8799h());
                        if (interfaceC6526l == null || interfaceC6526l.getIndex() != interfaceC6537wM8759j.mo8801k() - 1) {
                            iMo8727a = i11;
                        } else {
                            InterfaceC6526l interfaceC6526l2 = (InterfaceC6526l) C10083v.m14457m0(interfaceC6537wM8759j.mo8799h());
                            int size = interfaceC6526l2 != null ? interfaceC6526l2.getSize() : 0;
                            int iMo8800i = interfaceC6537wM8759j.mo8800i();
                            InterfaceC6526l interfaceC6526l3 = (InterfaceC6526l) C10083v.m14457m0(interfaceC6537wM8759j.mo8799h());
                            iMo8727a = size - (iMo8800i - (interfaceC6526l3 != null ? interfaceC6526l3.mo8727a() : 0));
                        }
                        return Float.valueOf(iMo8727a);
                    }
                });
                C26281a c26281a = new C26281a(this.f83966d);
                this.f83963a = 1;
                if (c4877m0M1097l.collect(c26281a, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m30666a(final int i10, final int i11, final C6509L c6509l, InterfaceC25604n interfaceC25604n) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1227598184);
        int i12 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11 | (c25613qMo31819i.mo31809O(c6509l) ? 32 : 16);
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25551T c25551t = AndroidCompositionLocals_androidKt.f30408a;
            int iM19300f = ExtensionsKt.m19300f(((Configuration) c25613qMo31819i.mo31835y(c25551t)).screenWidthDp, c25613qMo31819i);
            int iM19300f2 = ExtensionsKt.m19300f(((Configuration) c25613qMo31819i.mo31835y(c25551t)).screenHeightDp, c25613qMo31819i);
            float f10 = iM19300f;
            float f11 = iM19300f2;
            float f12 = (f11 / 3.0f) / 16.0f;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((f10 / 2.0f) / 16.0f)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((f10 / 1.5f) / 16.0f)) << 32) | (((long) Float.floatToRawIntBits(ExtensionsKt.m19300f(C24613j.f83935e, c25613qMo31819i) / 16.0f)) & 4294967295L);
            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L);
            List listM30663a = C24584P0.m30663a(c25613qMo31819i, i10);
            List list = listM30663a;
            if (list == null || list.isEmpty()) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, c6509l, i11) { // from class: wa.j0

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ int f83936a;

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ C6509L f83937b;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            C6509L c6509l2 = this.f83937b;
                            C24622n0.m30666a(this.f83936a, iM16738m, c6509l2, (InterfaceC25604n) obj);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (f10 / 16.0f), (int) (f11 / 16.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            m30668c(C1255m.m2187L(((C7017y) listM30663a.get(0)).f23614a), (f10 - Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32))) / 16.0f, (f11 - ((Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)) / 2.0f) * 1)) / 16.0f, jFloatToRawIntBits2, canvas);
            m30668c(C1255m.m2187L(((C7017y) listM30663a.get(2)).f23614a), ((Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> 32)) / 1.5f) * (-1.0f)) / 16.0f, (f11 - Float.intBitsToFloat((int) (jFloatToRawIntBits3 & 4294967295L))) / 16.0f, jFloatToRawIntBits3, canvas);
            m30668c(C1255m.m2187L(((C7017y) listM30663a.get(1)).f23614a), 0.0f, (f11 - (Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) / 2.0f)) / 16.0f, jFloatToRawIntBits, canvas);
            Bitmap bitmapM22597b = Toolkit.m22597b(Toolkit.m22596a(Toolkit.f56847a, bitmapCreateBitmap, 25), iM19300f, iM19300f2);
            c25613qMo31819i.mo31810P(-1882350257);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C25641z0(f11);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25614q0 interfaceC25614q0 = (InterfaceC25614q0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1882345756);
            boolean zMo31815e = c25613qMo31819i.mo31815e(iM19300f2) | ((i12 & 112) == 32);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31815e || objMo31795A2 == c26305a) {
                objMo31795A2 = new a(c6509l, iM19300f2, interfaceC25614q0, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(c6509l, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            C20704w c20704w = (C20704w) c25613qMo31819i.mo31835y(C5068n.f17223b);
            InterfaceC4280i interfaceC4280iM2925k = InterfaceC4280i.a.f14547a;
            if (c20704w != null) {
                interfaceC4280iM2925k = C1715f.m2925k(interfaceC4280iM2925k, c20704w, 0.0f, 6);
            }
            c25613qMo31819i.mo31810P(-1882305283);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C7086A0(interfaceC25614q0, 7);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C2942A0.m4781c(new C6992g(bitmapM22597b), null, C6966L.m9336a(interfaceC4280iM2925k, (InterfaceC21233l) objMo31795A3), InterfaceC20527k.a.f66636g, c25613qMo31819i, 24624, C13449BR.isInitialized);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p(i10, c6509l, i11) { // from class: wa.k0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ int f83941a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C6509L f83942b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C6509L c6509l2 = this.f83942b;
                    C24622n0.m30666a(this.f83941a, iM16738m, c6509l2, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30667b(final int i10, final InterfaceC21222a<Float> alpha, final InterfaceC21222a<Float> translateY, InterfaceC25604n interfaceC25604n, final int i11) {
        C19981l.m26525g(alpha, "alpha");
        C19981l.m26525g(translateY, "translateY");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1235828121);
        if ((((c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25551T c25551t = AndroidCompositionLocals_androidKt.f30408a;
            int iM19300f = ExtensionsKt.m19300f(((Configuration) c25613qMo31819i.mo31835y(c25551t)).screenWidthDp, c25613qMo31819i);
            int iM19300f2 = ExtensionsKt.m19300f(((Configuration) c25613qMo31819i.mo31835y(c25551t)).screenHeightDp, c25613qMo31819i);
            float f10 = iM19300f;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((f10 / 2.0f) / 16.0f)) << 32) | (((long) Float.floatToRawIntBits(ExtensionsKt.m19300f(C24613j.f83931a, c25613qMo31819i) / 16.0f)) & 4294967295L);
            float f11 = C24613j.f83933c;
            float f12 = iM19300f2;
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(ExtensionsKt.m19300f(f11, c25613qMo31819i) / 16.0f)) << 32) | (((long) Float.floatToRawIntBits((f12 / 2.5f) / 16.0f)) & 4294967295L);
            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits((f10 / 1.5f) / 16.0f)) << 32) | (((long) Float.floatToRawIntBits(ExtensionsKt.m19300f(C24613j.f83934d, c25613qMo31819i) / 16.0f)) & 4294967295L);
            List listM30663a = C24584P0.m30663a(c25613qMo31819i, i10);
            List list = listM30663a;
            if (list == null || list.isEmpty()) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, alpha, translateY, i11) { // from class: wa.l0

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ int f83945a;

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ InterfaceC21222a f83946b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ InterfaceC21222a f83947c;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(C13449BR.thumbnailBGColor);
                            InterfaceC21222a interfaceC21222a = this.f83946b;
                            InterfaceC21222a interfaceC21222a2 = this.f83947c;
                            C24622n0.m30667b(this.f83945a, interfaceC21222a, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (f10 / 16.0f), (int) (f12 / 16.0f), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            m30668c(C1255m.m2187L(((C7017y) listM30663a.get(0)).f23614a), (iM19300f - ExtensionsKt.m19300f(f11 / 2.5f, c25613qMo31819i)) / 16.0f, 0.0f, jFloatToRawIntBits2, canvas);
            m30668c(C1255m.m2187L(((C7017y) listM30663a.get(2)).f23614a), (f10 - Float.intBitsToFloat((int) (jFloatToRawIntBits3 >> 32))) / 16.0f, ((Float.intBitsToFloat((int) (jFloatToRawIntBits3 & 4294967295L)) / 2.0f) * (-1)) / 16.0f, jFloatToRawIntBits3, canvas);
            m30668c(C1255m.m2187L(((C7017y) listM30663a.get(1)).f23614a), (f10 - (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) / 1.5f)) / 16.0f, ExtensionsKt.m19300f(C24613j.f83932b, c25613qMo31819i) / 16.0f, jFloatToRawIntBits, canvas);
            Bitmap bitmapM22597b = Toolkit.m22597b(Toolkit.m22596a(Toolkit.f56847a, bitmapCreateBitmap, 25), iM19300f, iM19300f2);
            C20704w c20704w = (C20704w) c25613qMo31819i.mo31835y(C5068n.f17223b);
            InterfaceC4280i interfaceC4280iM2925k = InterfaceC4280i.a.f14547a;
            if (c20704w != null) {
                interfaceC4280iM2925k = C1715f.m2925k(interfaceC4280iM2925k, c20704w, 0.0f, 6);
            }
            c25613qMo31819i.mo31810P(1524507074);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5779P(alpha, 5, translateY);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C2942A0.m4781c(new C6992g(bitmapM22597b), null, C6966L.m9336a(interfaceC4280iM2925k, (InterfaceC21233l) objMo31795A), InterfaceC20527k.a.f66636g, c25613qMo31819i, 24624, C13449BR.isInitialized);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new C15968d(i10, alpha, translateY, i11);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30668c(int i10, float f10, float f11, long j10, Canvas canvas) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i10);
        canvas.drawOval(new RectF(f10, f11, Float.intBitsToFloat((int) (j10 >> 32)) + f10, Float.intBitsToFloat((int) (j10 & 4294967295L)) + f11), paint);
    }
}
