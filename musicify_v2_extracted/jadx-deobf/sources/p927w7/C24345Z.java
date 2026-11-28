package p927w7;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.modalbottomsheet.C15976l;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C5921O0;
import p438V0.C7017y;
import p503Y5.C7935r;
import p688i6.C19102g;
import p708j6.EnumC19320f;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24345Z {
    /* JADX INFO: renamed from: a */
    public static final void m30545a(long j10, String str, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1883716850);
        if ((((c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | 48) & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            j10 = C7017y.f23609f;
            int i11 = C24363i0.f82327a;
            C7017y.m9476i(j10);
            C19102g.a aVar = new C19102g.a((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b));
            aVar.f61181c = str;
            aVar.f61198t = EnumC19320f.FIT;
            C7935r.m10399b(aVar.m25311a(), null, null, InterfaceC20527k.a.f66631b, null, c25613qMo31819i, 1572912, 4028);
        }
        long j11 = j10;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5921O0(str, i10, 1, j11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30546b(int i10, InterfaceC4280i modifier, List legacyArtwork, InterfaceC25604n interfaceC25604n) {
        int i11;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(legacyArtwork, "legacyArtwork");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(473023190);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31809O(modifier) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(legacyArtwork) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else if (legacyArtwork.size() >= 4) {
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(modifier, C13449BR.horizontalMargin);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8203n, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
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
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            C5584e.k kVar = C5584e.f18972a;
            C4276e.b bVar2 = InterfaceC4274c.a.f14529j;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(kVar, bVar2, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar2, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            m30545a(0L, (String) legacyArtwork.get(0), c25613qMo31819i, 0);
            m30545a(0L, (String) legacyArtwork.get(1), c25613qMo31819i, 0);
            c25613qMo31819i.m31917Y(true);
            C5574a1 c5574a1M8172a2 = C5569Y0.m8172a(kVar, bVar2, c25613qMo31819i, 0);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(aVar2, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            m30545a(0L, (String) legacyArtwork.get(2), c25613qMo31819i, 0);
            m30545a(0L, (String) legacyArtwork.get(3), c25613qMo31819i, 0);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15976l(i10, 1, modifier, legacyArtwork);
        }
    }
}
