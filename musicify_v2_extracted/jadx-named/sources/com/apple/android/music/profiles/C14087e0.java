package com.apple.android.music.profiles;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10953Z0;
import com.apple.android.music.common.coil.EnumC11823a;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p112F3.C1255m;
import p118F9.C1365k;
import p195J3.C2533x;
import p212K.C2949E;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p355Qj.C4880o;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5540J0;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5647z;
import p378S0.C5662l;
import p378S0.C5672v;
import p389Sb.C5858F0;
import p389Sb.C5976W0;
import p438V0.C6981a0;
import p438V0.C7017y;
import p484X6.C7681f;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p757m1.C20535o;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: com.apple.android.music.profiles.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14087e0 {
    /* JADX INFO: renamed from: a */
    public static final void m17629a(InterfaceC4280i.a aVar, C14085d0 headerData, C25672c c25672c, InterfaceC21222a onEditorialNotesClick, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC4280i.a aVar2;
        C19981l.m26525g(headerData, "headerData");
        C19981l.m26525g(onEditorialNotesClick, "onEditorialNotesClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(69013861);
        int i11 = i10 | 6 | (c25613qMo31819i.mo31809O(headerData) ? 32 : 16) | (c25613qMo31819i.mo31809O(c25672c) ? 256 : 128) | (c25613qMo31819i.mo31797C(onEditorialNotesClick) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
        } else {
            aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(aVar2, 0.0f, C14089f0.f49016a, 1);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-415708640);
            String str = headerData.f49001b;
            if (str != null) {
                C23995S5.m30325b(str, C5550O0.m8150h(C5589f1.m8194e(aVar2, 1.0f), ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131064);
                c25613qMo31819i = c25613qMo31819i;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-415694658);
            if (c25672c != null) {
                C0953M.m1662c(C5589f1.m8195f(aVar2, C14089f0.f49017b), c25613qMo31819i);
                C5976W0.m8375a(C5550O0.m8150h(aVar2, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2), c25672c, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, 0L, 0, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36263q.m24823d(c25613qMo31819i), onEditorialNotesClick, c25613qMo31819i, (i11 << 12) & 29360128, 56);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7681f(aVar2, headerData, c25672c, onEditorialNotesClick, i10, 1);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX INFO: renamed from: b */
    public static final void m17630b(C14085d0 headerData, InterfaceC25604n interfaceC25604n, int i10) {
        long jM2189c;
        C25613q c25613q;
        InterfaceC4280i.a aVar;
        C4276e c4276e;
        ?? r10;
        boolean z10;
        C19981l.m26525g(headerData, "headerData");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1049228243);
        if (((i10 | (c25613qMo31819i.mo31809O(headerData) ? 4 : 2)) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar2, 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8194e2 = C5589f1.m8194e(aVar2, 1.0f);
            List<String> list = C5054I.f17205a;
            InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(interfaceC4280iM8194e2, ((Resources) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getFloat(R.dimen.header_page_b_aspect_ratio), false);
            C4276e c4276e2 = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e2, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8136a, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            String str = headerData.f49004e;
            if (str != null) {
                try {
                    jM2189c = C1255m.m2189c(Color.parseColor(str));
                } catch (Exception unused) {
                    jM2189c = C7017y.f23607d;
                }
            } else {
                jM2189c = C7017y.f23607d;
            }
            InterfaceC20527k.a.C26251a c26251a = InterfaceC20527k.a.f66630a;
            if (headerData.f49003d != null) {
                c25613qMo31819i.mo31810P(1797227197);
                InterfaceC4280i drawTopGradient = C5589f1.m8193d(aVar2, 1.0f);
                long j10 = C14089f0.f49022g;
                C20535o c20535o = ExtensionsKt.f52459a;
                C19981l.m26525g(drawTopGradient, "$this$drawTopGradient");
                aVar = aVar2;
                r10 = 0;
                c4276e = c4276e2;
                C5858F0.m8328a(C5662l.m8258c(drawTopGradient, new C4880o(j10, 1)), ((Resources) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getFloat(R.dimen.header_page_b_aspect_ratio), headerData.f49003d, null, EnumC11823a.JPG.m16011a(), c26251a, new ColorDrawable(C1255m.m2187L(jM2189c)), null, 0, null, null, null, null, c25613qMo31819i, 221184, 0, 8072);
                c25613q = c25613qMo31819i;
                c25613q.m31917Y(false);
            } else {
                c25613q = c25613qMo31819i;
                aVar = aVar2;
                c4276e = c4276e2;
                r10 = 0;
                c25613q.mo31810P(1797871253);
                C5605l.m8222a(C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), jM2189c, C6981a0.f23513a), c25613q, 0);
                c25613q.m31917Y(false);
            }
            c25613q.mo31810P(-1881656227);
            String str2 = headerData.f49006g;
            if (str2 == null) {
                z10 = true;
            } else {
                InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14526g);
                float f10 = C14089f0.f49018c;
                InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(C5550O0.m8152j(interfaceC4280iMo8226a, f10, 0.0f, 0.0f, f10, 6), C14089f0.f49019d);
                float f11 = C14089f0.f49020e;
                C8364g c8364g = C8365h.f29043a;
                long j11 = C7017y.f23605b;
                long jM9469b = C7017y.m9469b(j11, 0.3f);
                long jM9469b2 = C7017y.m9469b(j11, 0.3f);
                if (C4292f.m6471a(f11, (float) r10) > 0) {
                    interfaceC4280iM8203n = interfaceC4280iM8203n.mo6436d1(new C5672v(f11, c8364g, false, jM9469b, jM9469b2));
                }
                InterfaceC4280i interfaceC4280iM4782a = C2949E.m4782a(C0953M.m1665f(c25613q, R.dimen.image_border_stroke_width), ((C9916a) c25613q.mo31835y(C5068n.f17225d)).f36176P, C3300f.m5179f(interfaceC4280iM8203n, c8364g), c8364g);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, r10);
                int iHashCode3 = Long.hashCode(c25613q.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM4782a, c25613q);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar4);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, InterfaceC21000g.a.f68445f, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613q);
                C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613q);
                C25613q c25613q2 = c25613q;
                C5858F0.m8328a(C5589f1.m8193d(aVar, 1.0f), 1.0f, str2, null, EnumC11823a.JPG.m16011a(), c26251a, new ColorDrawable(C1255m.m2187L(C7017y.f23606c)), null, 0, null, null, null, null, c25613q2, 221238, 0, 8072);
                c25613q = c25613q2;
                z10 = true;
                c25613q.m31917Y(true);
                Unit unit = Unit.f64582a;
            }
            C1365k.m2303g(c25613q, r10, z10, z10);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10953Z0(headerData, i10);
        }
    }
}
