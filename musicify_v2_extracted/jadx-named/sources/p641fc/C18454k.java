package p641fc;

import android.os.Build;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0299W;
import p032Ba.C0308c0;
import p034Bc.C0348a;
import p034Bc.C0349b;
import p064Ck.C0660H;
import p096E8.C1030a;
import p111F2.C1236a;
import p152H1.C1878n;
import p212K.C2942A0;
import p212K.C2947D;
import p212K.C3037p;
import p212K.C3058w;
import p228Kf.C3300f;
import p293O.C4203d;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p363R6.C5033b;
import p377S.C5589f1;
import p377S.C5605l;
import p378S0.C5662l;
import p389Sb.C5825A2;
import p438V0.AbstractC7014v;
import p438V0.C6966L;
import p438V0.C6968N;
import p438V0.C6981a0;
import p438V0.C7017y;
import p448Va.C7082x;
import p457W.C7340n;
import p478X0.C7572i;
import p478X0.InterfaceC7568e;
import p498Y0.C7880e;
import p507Y9.C7958i;
import p757m1.C20534n0;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.C25641z0;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: fc.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18454k {
    /* JADX INFO: renamed from: a */
    public static final void m24591a(final List incomingColors, final boolean z10, final InterfaceC21233l onGenerateBitmap, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC25614q0 interfaceC25614q0;
        final InterfaceC25614q0 interfaceC25614q1;
        long j10;
        int i11;
        InterfaceC25614q0 interfaceC25614q2;
        C19981l.m26525g(incomingColors, "incomingColors");
        C19981l.m26525g(onGenerateBitmap, "onGenerateBitmap");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(50609262);
        int i12 = i10 | (c25613qMo31819i.mo31797C(incomingColors) ? 4 : 2) | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31797C(onGenerateBitmap) ? 256 : 128);
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(575922877);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C25641z0(1890.0f);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25614q0 interfaceC25614q3 = (InterfaceC25614q0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            double dMo31756a = interfaceC25614q3.mo31756a();
            long jM19319y = ExtensionsKt.m19319y((String) incomingColors.get(0));
            final long jM19319y2 = ExtensionsKt.m19319y((String) incomingColors.get(1));
            final long jM19319y3 = ExtensionsKt.m19319y((String) incomingColors.get(2));
            long jM19319y4 = ExtensionsKt.m19319y((String) incomingColors.get(3));
            C7880e c7880eM9359a = C6968N.m9359a(c25613qMo31819i);
            Boolean boolValueOf = Boolean.valueOf(z10);
            c25613qMo31819i.mo31810P(575937179);
            boolean zMo31797C = ((i12 & 112) == 32) | c25613qMo31819i.mo31797C(c7880eM9359a) | ((i12 & 896) == 256);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C18453j(z10, c7880eM9359a, onGenerateBitmap, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            long j11 = C7017y.f23608e;
            C6981a0.a aVar2 = C6981a0.f23513a;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(interfaceC4280iM8193d, j11, aVar2);
            c25613qMo31819i.mo31810P(575963309);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                interfaceC25614q0 = interfaceC25614q3;
                objMo31795A3 = new C0299W(interfaceC25614q0, 10);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                interfaceC25614q0 = interfaceC25614q3;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C20534n0.m27074a(interfaceC4280iM4886b, (InterfaceC21233l) objMo31795A3), aVar2);
            c25613qMo31819i.mo31810P(575967888);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(c7880eM9359a);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C7340n(c7880eM9359a, 10);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8258c = C5662l.m8258c(interfaceC4280iM5179f, (InterfaceC21233l) objMo31795A4);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            InterfaceC25614q0 interfaceC25614q4 = interfaceC25614q0;
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8258c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            final Pair[] pairArr = {new Pair(Float.valueOf(0.0f), new C7017y(jM19319y4)), new Pair(Float.valueOf(0.52f), new C7017y(jM19319y4)), new Pair(Float.valueOf(1.0f), new C7017y(jM19319y))};
            final float fHypot = (float) Math.hypot(dMo31756a, dMo31756a);
            InterfaceC4280i interfaceC4280iM8193d2 = C5589f1.m8193d(aVar, 1.0f);
            c25613qMo31819i.mo31810P(2143852233);
            boolean zMo31797C3 = c25613qMo31819i.mo31797C(pairArr) | c25613qMo31819i.mo31814d(fHypot);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (zMo31797C3 || objMo31795A5 == c26305a) {
                objMo31795A5 = new InterfaceC21233l() { // from class: fc.e
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7568e Canvas = (InterfaceC7568e) obj;
                        C19981l.m26525g(Canvas, "$this$Canvas");
                        InterfaceC7568e.m10037J1(Canvas, AbstractC7014v.a.m9463f((Pair[]) Arrays.copyOf(pairArr, 3), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), fHypot, 8), 0L, 0L, 0.0f, null, null, 0, 126);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            c25613qMo31819i.m31917Y(false);
            C1878n.m3120c(interfaceC4280iM8193d2, (InterfaceC21233l) objMo31795A5, c25613qMo31819i, 6);
            final Pair[] pairArr2 = {new Pair(Float.valueOf(0.0f), new C7017y(jM19319y)), new Pair(Float.valueOf(0.751f), new C7017y(jM19319y4)), new Pair(Float.valueOf(1.0f), new C7017y(jM19319y4))};
            final float fMo31756a = interfaceC25614q4.mo31756a();
            float f10 = 40;
            InterfaceC4280i interfaceC4280iM2150b = C1236a.m2150b(C5589f1.m8193d(aVar, 1.0f), f10, f10, aVar2);
            c25613qMo31819i.mo31810P(2143878146);
            boolean zMo31797C4 = c25613qMo31819i.mo31797C(pairArr2) | c25613qMo31819i.mo31814d(fMo31756a);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (zMo31797C4 || objMo31795A6 == c26305a) {
                interfaceC25614q1 = interfaceC25614q4;
                objMo31795A6 = new InterfaceC21233l() { // from class: fc.f
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7568e Canvas = (InterfaceC7568e) obj;
                        C19981l.m26525g(Canvas, "$this$Canvas");
                        InterfaceC25614q0 interfaceC25614q5 = interfaceC25614q1;
                        InterfaceC7568e.m10038M1(Canvas, AbstractC7014v.a.m9463f((Pair[]) Arrays.copyOf(pairArr2, 3), (((long) Float.floatToRawIntBits(interfaceC25614q5.mo31756a())) << 32) | (((long) Float.floatToRawIntBits(interfaceC25614q5.mo31756a())) & 4294967295L), fMo31756a, 8), interfaceC25614q5.mo31756a() / 2, 0L, null, 0, 124);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A6);
            } else {
                interfaceC25614q1 = interfaceC25614q4;
            }
            c25613qMo31819i.m31917Y(false);
            C1878n.m3120c(interfaceC4280iM2150b, (InterfaceC21233l) objMo31795A6, c25613qMo31819i, 0);
            final float fMo31756a2 = interfaceC25614q1.mo31756a() / 2;
            InterfaceC4280i interfaceC4280iM2150b2 = C1236a.m2150b(C5589f1.m8193d(aVar, 1.0f), f10, f10, aVar2);
            c25613qMo31819i.mo31810P(2143902264);
            boolean zMo31814d = c25613qMo31819i.mo31814d(fMo31756a2) | c25613qMo31819i.mo31816f(jM19319y3);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31814d || objMo31795A7 == c26305a) {
                objMo31795A7 = new InterfaceC21233l() { // from class: fc.g
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7568e Canvas = (InterfaceC7568e) obj;
                        C19981l.m26525g(Canvas, "$this$Canvas");
                        long jFloatToRawIntBits = Float.floatToRawIntBits(interfaceC25614q1.mo31756a());
                        float f11 = fMo31756a2;
                        InterfaceC7568e.m10037J1(Canvas, AbstractC7014v.a.m9462e(f11, 8, (jFloatToRawIntBits << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), C10076o.m14390t(new C7017y(jM19319y3), new C7017y(C7017y.f23611h))), 0L, 0L, 0.0f, null, null, 0, 126);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A7);
            }
            c25613qMo31819i.m31917Y(false);
            C1878n.m3120c(interfaceC4280iM2150b2, (InterfaceC21233l) objMo31795A7, c25613qMo31819i, 0);
            int i13 = Build.VERSION.SDK_INT;
            InterfaceC20527k.a.e eVar = InterfaceC20527k.a.f66631b;
            if (i13 >= 31) {
                c25613qMo31819i.mo31810P(2036962140);
                c25613qMo31819i.mo31810P(2143919444);
                Object objMo31795A8 = c25613qMo31819i.mo31795A();
                if (objMo31795A8 == c26305a) {
                    objMo31795A8 = new C3037p(3);
                    c25613qMo31819i.mo31830t(objMo31795A8);
                }
                c25613qMo31819i.m31917Y(false);
                float f11 = 15;
                InterfaceC4280i interfaceC4280iM2150b3 = C1236a.m2150b(C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A8), f11, f11, aVar2);
                interfaceC25614q2 = interfaceC25614q1;
                j10 = jM19319y4;
                i11 = 50;
                C2942A0.m4779a(C23398c.m29691a(R.drawable.burst_layer_1, c25613qMo31819i, 6), "", interfaceC4280iM2150b3, null, eVar, 0.0f, null, c25613qMo31819i, 24632, 104);
                float f12 = 50;
                InterfaceC4280i interfaceC4280iM7328d = C5033b.m7328d(C1236a.m2150b(C5589f1.m8193d(aVar, 1.0f), f12, f12, null), 0.5f);
                c25613qMo31819i.mo31810P(2143945490);
                Object objMo31795A9 = c25613qMo31819i.mo31795A();
                if (objMo31795A9 == c26305a) {
                    objMo31795A9 = new C0660H(interfaceC25614q2, 7);
                    c25613qMo31819i.mo31830t(objMo31795A9);
                }
                c25613qMo31819i.m31917Y(false);
                C1878n.m3120c(interfaceC4280iM7328d, (InterfaceC21233l) objMo31795A9, c25613qMo31819i, 48);
                InterfaceC4280i interfaceC4280iM7328d2 = C5033b.m7328d(C1236a.m2150b(C5589f1.m8193d(aVar, 1.0f), f12, f12, null), 0.5f);
                c25613qMo31819i.mo31810P(2143969134);
                Object objMo31795A10 = c25613qMo31819i.mo31795A();
                if (objMo31795A10 == c26305a) {
                    objMo31795A10 = new C0308c0(interfaceC25614q2, 8);
                    c25613qMo31819i.mo31830t(objMo31795A10);
                }
                c25613qMo31819i.m31917Y(false);
                C1878n.m3120c(interfaceC4280iM7328d2, (InterfaceC21233l) objMo31795A10, c25613qMo31819i, 48);
                InterfaceC4280i interfaceC4280iM7328d3 = C5033b.m7328d(C1236a.m2150b(C5589f1.m8193d(aVar, 1.0f), f12, f12, null), 0.2f);
                c25613qMo31819i.mo31810P(2143995604);
                Object objMo31795A11 = c25613qMo31819i.mo31795A();
                if (objMo31795A11 == c26305a) {
                    objMo31795A11 = new C7082x(interfaceC25614q2, 1);
                    c25613qMo31819i.mo31830t(objMo31795A11);
                }
                c25613qMo31819i.m31917Y(false);
                C1878n.m3120c(interfaceC4280iM7328d3, (InterfaceC21233l) objMo31795A11, c25613qMo31819i, 48);
                c25613qMo31819i.m31917Y(false);
            } else {
                j10 = jM19319y4;
                i11 = 50;
                interfaceC25614q2 = interfaceC25614q1;
                c25613qMo31819i.mo31810P(2039803011);
                c25613qMo31819i.mo31810P(2144012790);
                Object objMo31795A12 = c25613qMo31819i.mo31795A();
                if (objMo31795A12 == c26305a) {
                    objMo31795A12 = new C5825A2(7);
                    c25613qMo31819i.mo31830t(objMo31795A12);
                }
                c25613qMo31819i.m31917Y(false);
                C2942A0.m4779a(C23398c.m29691a(R.drawable.expression9_burst_layer1_1x1, c25613qMo31819i, 6), "", C5033b.m7328d(C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A12), 0.37f), null, eVar, 0.0f, null, c25613qMo31819i, 25016, 104);
                c25613qMo31819i.mo31810P(2144025782);
                Object objMo31795A13 = c25613qMo31819i.mo31795A();
                if (objMo31795A13 == c26305a) {
                    objMo31795A13 = new C4203d(6);
                    c25613qMo31819i.mo31830t(objMo31795A13);
                }
                c25613qMo31819i.m31917Y(false);
                C2942A0.m4779a(C23398c.m29691a(R.drawable.expression9_burst_layer2_1x1, c25613qMo31819i, 6), "", C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A13), null, eVar, 0.0f, null, c25613qMo31819i, 25016, 104);
                c25613qMo31819i.mo31810P(2144038548);
                Object objMo31795A14 = c25613qMo31819i.mo31795A();
                if (objMo31795A14 == c26305a) {
                    objMo31795A14 = new C2947D(6);
                    c25613qMo31819i.mo31830t(objMo31795A14);
                }
                c25613qMo31819i.m31917Y(false);
                C2942A0.m4779a(C23398c.m29691a(R.drawable.expression9_burst_layer3_1x1, c25613qMo31819i, 6), "", C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A14), null, eVar, 0.0f, null, c25613qMo31819i, 25016, 104);
                c25613qMo31819i.m31917Y(false);
            }
            final float fMo31756a3 = (interfaceC25614q2.mo31756a() / 540.0f) * 393.0f;
            float f13 = 25;
            InterfaceC4280i interfaceC4280iM2150b4 = C1236a.m2150b(C5589f1.m8193d(aVar, 1.0f), f13, f13, aVar2);
            c25613qMo31819i.mo31810P(2144060637);
            boolean zMo31816f = c25613qMo31819i.mo31816f(jM19319y2) | c25613qMo31819i.mo31814d(fMo31756a3);
            Object objMo31795A15 = c25613qMo31819i.mo31795A();
            if (zMo31816f || objMo31795A15 == c26305a) {
                objMo31795A15 = new InterfaceC21233l() { // from class: fc.h
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7568e Canvas = (InterfaceC7568e) obj;
                        C19981l.m26525g(Canvas, "$this$Canvas");
                        List listM14390t = C10076o.m14390t(new C7017y(jM19319y2), new C7017y(C7017y.f23611h));
                        long jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
                        float f14 = fMo31756a3;
                        InterfaceC7568e.m10038M1(Canvas, AbstractC7014v.a.m9462e(f14, 8, (jFloatToRawIntBits << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), listM14390t), f14, (((long) Float.floatToRawIntBits(f14)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32), C7572i.f25725a, 0, 104);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A15);
            }
            c25613qMo31819i.m31917Y(false);
            C1878n.m3120c(interfaceC4280iM2150b4, (InterfaceC21233l) objMo31795A15, c25613qMo31819i, 0);
            if (i13 >= 31) {
                c25613qMo31819i.mo31810P(2041829853);
                float f14 = i11;
                InterfaceC4280i interfaceC4280iM7328d4 = C5033b.m7328d(C1236a.m2150b(C5589f1.m8193d(aVar, 1.0f), f14, f14, aVar2), 0.25f);
                c25613qMo31819i.mo31810P(2144086690);
                Object objMo31795A16 = c25613qMo31819i.mo31795A();
                if (objMo31795A16 == c26305a) {
                    objMo31795A16 = new C1030a(interfaceC25614q2, 6);
                    c25613qMo31819i.mo31830t(objMo31795A16);
                }
                c25613qMo31819i.m31917Y(false);
                C1878n.m3120c(interfaceC4280iM7328d4, (InterfaceC21233l) objMo31795A16, c25613qMo31819i, 48);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(2042644874);
                c25613qMo31819i.mo31810P(2144104404);
                Object objMo31795A17 = c25613qMo31819i.mo31795A();
                if (objMo31795A17 == c26305a) {
                    objMo31795A17 = new C0348a(7);
                    c25613qMo31819i.mo31830t(objMo31795A17);
                }
                c25613qMo31819i.m31917Y(false);
                C2942A0.m4779a(C23398c.m29691a(R.drawable.expression9_top_ring_1x1, c25613qMo31819i, 6), "", C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A17), null, eVar, 0.0f, null, c25613qMo31819i, 25016, 104);
                c25613qMo31819i.m31917Y(false);
            }
            Pair pair = new Pair(Float.valueOf(0.0f), new C7017y(j10));
            Float fValueOf = Float.valueOf(0.551f);
            long j12 = C7017y.f23611h;
            Pair[] pairArr3 = {pair, new Pair(fValueOf, new C7017y(j12)), new Pair(Float.valueOf(1.0f), new C7017y(j12))};
            float f15 = i11;
            InterfaceC4280i interfaceC4280iM2150b5 = C1236a.m2150b(C5589f1.m8193d(aVar, 1.0f), f15, f15, aVar2);
            c25613qMo31819i.mo31810P(2144127840);
            Object objMo31795A18 = c25613qMo31819i.mo31795A();
            if (objMo31795A18 == c26305a) {
                objMo31795A18 = new C0349b(7);
                c25613qMo31819i.mo31830t(objMo31795A18);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM2150b5, (InterfaceC21233l) objMo31795A18);
            c25613qMo31819i.mo31810P(2144133479);
            boolean zMo31797C5 = c25613qMo31819i.mo31797C(pairArr3);
            Object objMo31795A19 = c25613qMo31819i.mo31795A();
            if (zMo31797C5 || objMo31795A19 == c26305a) {
                objMo31795A19 = new C7958i(pairArr3, 8);
                c25613qMo31819i.mo31830t(objMo31795A19);
            }
            c25613qMo31819i.m31917Y(false);
            C1878n.m3120c(interfaceC4280iM9336a, (InterfaceC21233l) objMo31795A19, c25613qMo31819i, 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(incomingColors, z10, onGenerateBitmap, i10) { // from class: fc.i

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ List f59647a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f59648b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21233l f59649c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z11 = this.f59648b;
                    InterfaceC21233l interfaceC21233l = this.f59649c;
                    C18454k.m24591a(this.f59647a, z11, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
