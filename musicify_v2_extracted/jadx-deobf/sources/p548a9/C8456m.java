package p548a9;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p149Gj.C1715f;
import p151H0.C1852h;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p296O2.C4315j;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C5852E1;
import p389Sb.C6157v;
import p418U.C6517c;
import p568bc.C9927l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: a9.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8456m {
    /* JADX INFO: renamed from: a */
    public static final void m10967a(final String title, InterfaceC4280i.a aVar, boolean z10, final C8452i c8452i, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        boolean z11;
        int i12;
        final InterfaceC4280i.a aVar2;
        final boolean z12;
        C19981l.m26525g(title, "title");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(769464672);
        int i13 = i10 | (c25613qMo31819i.mo31809O(title) ? 4 : 2);
        int i14 = i13 | 48;
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 = i13 | C13449BR.textColorOverride;
            z11 = z10;
        } else {
            z11 = z10;
            i12 = i14 | (c25613qMo31819i.mo31813c(z11) ? 256 : 128);
        }
        int i16 = i12 | (c25613qMo31819i.mo31809O(c8452i) ? 2048 : 1024) | 24576;
        if ((74899 & i16) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            z12 = z11;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            if (i15 != 0) {
                z11 = false;
            }
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar3, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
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
            C20704w c20704wM2927m = C1715f.m2927m(c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(aVar3, c20704wM2927m, 0.0f, 6);
            C6157v.f20766a.getClass();
            C5559T0 c5559t0M6555j = C4315j.m6555j(C6157v.m8445e(false, 0.0f, c25613qMo31819i, C13449BR.showMoreOptionsButton, 2), C5550O0.m8143a(((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b, 2), c25613qMo31819i);
            c25613qMo31819i.mo31810P(904113605);
            boolean z13 = ((i16 & 14) == 4) | ((i16 & 7168) == 2048);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z13 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C8453j(title, c1852h, c8452i, 0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            aVar2 = aVar3;
            boolean z14 = z11;
            C6517c.m8768a(interfaceC4280iM2925k, null, c5559t0M6555j, null, null, null, false, null, (InterfaceC21233l) objMo31795A, c25613qMo31819i, 0, 506);
            c25613qMo31819i.mo31810P(904134820);
            if (z14) {
                C5852E1.m8325a(null, c25613qMo31819i, 0, 1);
            }
            c25613qMo31819i.m31917Y(false);
            C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C8445b.f29274a, c25613qMo31819i, 56);
            c25613qMo31819i.m31917Y(true);
            z12 = z14;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(title, aVar2, z12, c8452i, c1852h, i10, i11) { // from class: a9.k

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f29301a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i.a f29302b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f29303c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C8452i f29304d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C1852h f29305e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ int f29306f;

                {
                    this.f29306f = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(196609);
                    C1852h c1852h2 = this.f29305e;
                    int i17 = this.f29306f;
                    C8456m.m10967a(this.f29301a, this.f29302b, this.f29303c, this.f29304d, c1852h2, (InterfaceC25604n) obj, iM16738m, i17);
                    return Unit.f64582a;
                }
            };
        }
    }
}
