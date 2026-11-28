package p869s7;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10076o;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15564i;
import com.google.android.exoplayer2.C16311C;
import java.lang.reflect.Method;
import kotlin.Unit;
import p212K.C2949E;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p326Pb.C4601c;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p438V0.C6972S;
import p438V0.C7017y;
import p503Y5.C7935r;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p688i6.C19102g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: s7.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23117y {
    /* JADX INFO: renamed from: a */
    public static final void m29410a(InterfaceC4280i interfaceC4280i, final String str, final String str2, final float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1453462116);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(633634655);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                Method enclosingMethod = C23116x.class.getEnclosingMethod();
                objMo31795A = enclosingMethod != null ? enclosingMethod.getName() : null;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            if (str == null) {
                c25613qMo31819i.mo31810P(-1832033461);
                c25613qMo31819i.mo31810P(633639321);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = C15564i.m19423f(str2 == null ? "" : str2);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                String str3 = (String) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(interfaceC4280i2, 30);
                C25519E1 c25519e1 = C5068n.f17225d;
                InterfaceC4280i interfaceC4280iM4885a = C3058w.m4885a(interfaceC4280iM8203n, new C6972S(C10076o.m14390t(new C7017y(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36174N), new C7017y(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36175O)), null, (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), 0), C8365h.f29043a, 4);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4885a, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                C23995S5.m30325b(str3, C5620q.f19077a.mo8226a(C5589f1.m8212w(InterfaceC4280i.a.f14547a, null, 3), InterfaceC4274c.a.f14524e), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 6, 0, 131064);
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
                interfaceC4280i2 = interfaceC4280i;
            } else {
                c25613qMo31819i.mo31810P(-1831182170);
                interfaceC4280i2 = interfaceC4280i;
                InterfaceC4280i interfaceC4280iM8203n2 = C5589f1.m8203n(interfaceC4280i2, f10);
                C8364g c8364g = C8365h.f29043a;
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C2949E.m4782a(1, C7017y.f23608e, interfaceC4280iM8203n2, c8364g), c8364g);
                C19102g.a aVar2 = new C19102g.a((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b));
                aVar2.f61181c = str;
                C19102g c19102gM25311a = aVar2.m25311a();
                c25613qMo31819i.mo31810P(633677496);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = new C4601c(5);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                C7935r.m10398a(c19102gM25311a, interfaceC4280iM5179f, null, null, (InterfaceC21233l) objMo31795A3, null, null, 0, c25613qMo31819i, 100663344, 0, 65272);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: s7.w
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    String str4 = str2;
                    float f11 = f10;
                    C23117y.m29410a(interfaceC4280i2, str, str4, f11, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
