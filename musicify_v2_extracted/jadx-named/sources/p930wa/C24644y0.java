package p930wa;

import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p214K1.C3076h;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p303O9.C4420l;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5578c;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C5852E1;
import p389Sb.C6045f1;
import p480X2.C7618u;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: wa.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24644y0 {
    /* JADX INFO: renamed from: a */
    public static final void m30679a(int i10, InterfaceC4280i.a aVar, String message, InterfaceC25604n interfaceC25604n) {
        InterfaceC4280i.a aVar2;
        C19981l.m26525g(message, "message");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1384391181);
        int i11 = i10 | 6 | (c25613qMo31819i.mo31809O(message) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            int i12 = (int) (((double) ((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenHeightDp) * 0.265d);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar3, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C23995S5.m30325b(message, C5589f1.m8194e(C5550O0.m8152j(aVar3, 0.0f, i12, 0.0f, 0.0f, 13), 0.8f), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36255i.m24823d(c25613qMo31819i), c25613qMo31819i, (i11 >> 3) & 14, 0, 130040);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
            aVar2 = aVar3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C7618u(i10, 2, aVar2, message);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30680b(InterfaceC4280i.a aVar, List list, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(809810319);
        int i11 = i10 | 6 | (c25613qMo31819i.mo31797C(list) ? 32 : 16);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            C6045f1.m8396b(C5550O0.m8152j(aVar2, 0.0f, (int) (((double) ((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenHeightDp) * 0.265d), 0.0f, 0.0f, 13), list, null, c25613qMo31819i, i11 & 1008);
            aVar = aVar2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C4420l(i10, 2, aVar, list);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30681c(InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1914040634);
        if (i10 == 0 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C5852E1.m8326b(C5550O0.m8152j(InterfaceC4280i.a.f14547a, 0.0f, (int) (((double) ((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenHeightDp) * 0.265d), 0.0f, 0.0f, 13), c25613qMo31819i, 0, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5578c(i10, 3);
        }
    }
}
