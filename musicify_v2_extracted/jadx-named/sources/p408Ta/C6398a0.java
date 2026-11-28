package p408Ta;

import android.graphics.RenderEffect;
import android.graphics.Shader;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p150H.C1787a;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p377S.C5589f1;
import p377S.C5605l;
import p378S0.C5656f;
import p378S0.C5662l;
import p389Sb.C6074j0;
import p419U0.C6546f;
import p438V0.AbstractC6983b0;
import p438V0.C6966L;
import p438V0.C7006n;
import p478X0.AbstractC7569f;
import p478X0.C7564a;
import p478X0.C7572i;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ta.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6398a0 {
    /* JADX INFO: renamed from: a */
    public static final void m8654a(InterfaceC21222a alphaValue, final AbstractC6411h abstractC6411h, final int i10, InterfaceC25604n interfaceC25604n, int i11) {
        C19981l.m26525g(alphaValue, "alphaValue");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-942279111);
        int i12 = (c25613qMo31819i.mo31809O(abstractC6411h) ? 32 : 16) | i11 | (c25613qMo31819i.mo31815e(i10) ? 256 : 128);
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.m31941z0();
            if ((i11 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
            c25613qMo31819i.mo31810P(178020096);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C6074j0(alphaValue, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8193d, (InterfaceC21233l) objMo31795A);
            c25613qMo31819i.mo31810P(178024523);
            boolean z10 = true;
            boolean z11 = (i12 & 112) == 32;
            if ((((i12 & 896) ^ C13449BR.showDescription) <= 256 || !c25613qMo31819i.mo31815e(i10)) && (i12 & C13449BR.showDescription) != 256) {
                z10 = false;
            }
            boolean z12 = z11 | z10;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21233l() { // from class: Ta.U
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C5656f drawWithCache = (C5656f) obj;
                        C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                        return drawWithCache.m8254d(new C6393W(i10, 0, abstractC6411h));
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C5605l.m8222a(C5662l.m8257b(interfaceC4280iM9336a, (InterfaceC21233l) objMo31795A2), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6392V(alphaValue, abstractC6411h, i10, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m8655b(InterfaceC7566c colorBlob, long j10, float f10, long j11, boolean z10, AbstractC7569f abstractC7569f, InterfaceC21233l interfaceC21233l, C6546f c6546f, int i10) throws Throwable {
        long j12;
        float f11 = (i10 & 4) != 0 ? 360.0f : f10;
        long j13 = (i10 & 8) != 0 ? 0L : j11;
        AbstractC7569f style = (i10 & 32) != 0 ? C7572i.f25725a : abstractC7569f;
        C6546f c6546f2 = (i10 & 256) != 0 ? null : c6546f;
        C19981l.m26525g(colorBlob, "$this$colorBlob");
        C19981l.m26525g(style, "style");
        C7564a.b bVarMo10004E1 = colorBlob.mo10004E1();
        long jM10022d = bVarMo10004E1.m10022d();
        bVarMo10004E1.m10019a().save();
        try {
            interfaceC21233l.invoke(bVarMo10004E1.f25717a);
            try {
                if (c6546f2 != null) {
                    try {
                        InterfaceC7568e.m10049w1(colorBlob, j10, 0.0f, f11, z10, j13, c6546f2.f22033a, 0.0f, style, 3, 64);
                    } catch (Throwable th2) {
                        th = th2;
                        jM10022d = jM10022d;
                        j12 = jM10022d;
                        C1787a.m3023i(bVarMo10004E1, j12);
                        throw th;
                    }
                } else {
                    InterfaceC7568e.m10049w1(colorBlob, j10, 0.0f, f11, z10, j13, 0L, 0.0f, style, 3, 96);
                }
                C1787a.m3023i(bVarMo10004E1, jM10022d);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            j12 = jM10022d;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final C7006n m8656c(float f10, Shader.TileMode edgeTreatment) {
        C19981l.m26525g(edgeTreatment, "edgeTreatment");
        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(Math.max(1.0f, f10), Math.max(1.0f, f10), edgeTreatment);
        C19981l.m26524f(renderEffectCreateBlurEffect, "createBlurEffect(...)");
        return new C7006n(renderEffectCreateBlurEffect);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m8657d(EnumC11156j enumC11156j) {
        C19981l.m26525g(enumC11156j, "<this>");
        return enumC11156j == EnumC11156j.GENERATING || enumC11156j == EnumC11156j.GENERATED_TRACKS_LOADED || enumC11156j == EnumC11156j.REFINING;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m8658e(EnumC11156j enumC11156j) {
        C19981l.m26525g(enumC11156j, "<this>");
        return enumC11156j == EnumC11156j.IDLE || enumC11156j == EnumC11156j.PRE_INPUT || enumC11156j == EnumC11156j.LOADED || enumC11156j == EnumC11156j.REFINING || enumC11156j == EnumC11156j.ERROR;
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC6983b0 m8659f(InterfaceC21222a blurDp, InterfaceC4289c density, InterfaceC25604n interfaceC25604n) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        C19981l.m26525g(blurDp, "blurDp");
        C19981l.m26525g(density, "density");
        interfaceC25604n.mo31810P(1880133564);
        InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(blurDp, interfaceC25604n);
        interfaceC25604n.mo31810P(1520051212);
        boolean zMo31809O = interfaceC25604n.mo31809O(density) | interfaceC25604n.mo31814d(5.0f);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == c26305a) {
            objMo31795A = C0558f.m1091f(new C6395Y(density, 0, interfaceC25623t0M1095j));
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
        interfaceC25604n.mo31804J();
        float fFloatValue = ((Number) interfaceC25516D1.getValue()).floatValue();
        interfaceC25604n.mo31810P(1520059389);
        boolean zMo31814d = interfaceC25604n.mo31814d(fFloatValue);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31814d || objMo31795A2 == c26305a) {
            objMo31795A2 = m8656c(((Number) interfaceC25516D1.getValue()).floatValue(), tileMode);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        AbstractC6983b0 abstractC6983b0 = (AbstractC6983b0) objMo31795A2;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return abstractC6983b0;
    }
}
