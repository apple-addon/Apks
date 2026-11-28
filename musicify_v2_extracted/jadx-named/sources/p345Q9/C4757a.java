package p345Q9;

import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;
import p170I.C2067N;
import p212K.C2942A0;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p377S.C5605l;
import p539a0.C8365h;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p888u1.C23398c;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Q9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4757a {
    /* JADX INFO: renamed from: a */
    public static final void m7041a(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(modifier, "modifier");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1273781797);
        if ((i10 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(modifier, C8365h.f29043a);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM5179f, c25613qMo31819i);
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
            C2942A0.m4779a(C23398c.m29691a(R.drawable.appicon_non_launcher, c25613qMo31819i, 6), null, C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f), null, null, 0.0f, null, c25613qMo31819i, C13449BR.timeCaption, 120);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C2067N(i10, 2, modifier);
        }
    }
}
