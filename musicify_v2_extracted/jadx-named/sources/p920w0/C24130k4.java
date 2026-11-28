package p920w0;

import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p118F9.C1356b;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2047D;
import p170I.C2075R0;
import p170I.C2128m;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5585e0;
import p377S.C5605l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p822q0.C21784b0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.k4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24130k4 {

    /* JADX INFO: renamed from: a */
    public static final float f81134a = 22;

    /* JADX INFO: renamed from: b */
    public static final C2075R0 f81135b = C2128m.m3509f(C13449BR.negativeOptionDrawable, 0, C2047D.f6659a, 2);

    /* JADX INFO: renamed from: a */
    public static final void m30387a(C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        C1852h c1852h2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1033612924);
        if (c25613qMo31819i.mo31829s(i10 & 1, (i10 & 19) != 18)) {
            String strM491l = C0236h.m491l(c25613qMo31819i, R.string.m3c_bottom_sheet_drag_handle_description);
            C5585e0 c5585e0 = new C5585e0(InterfaceC4274c.a.f14533n);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(c5585e0, c25613qMo31819i);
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
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c1852h2 = c1852h;
            C24068c6.m30365b(C24016V5.m30349a(c25613qMo31819i), C1853i.m3073c(2059851063, true, new C24122j4(strM491l), c25613qMo31819i), C24068c6.m30366c(c25613qMo31819i), null, false, c1852h2, c25613qMo31819i, 100663344);
            c25613qMo31819i.m31917Y(true);
        } else {
            c1852h2 = c1852h;
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C21784b0(c1852h2, i10);
        }
    }
}
