package p731k8;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import java.time.LocalDateTime;
import kotlin.Unit;
import p195J3.C2533x;
import p214K1.C3076h;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C5866G1;
import p389Sb.C5961U;
import p389Sb.C5968V;
import p438V0.C7017y;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19848w {
    /* JADX INFO: renamed from: a */
    public static final void m26329a(InterfaceC4280i.a aVar, final String str, final C7017y c7017y, final LocalDateTime localDateTime, final String str2, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC4280i.a aVar2;
        final InterfaceC4280i.a aVar3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(502249380);
        int i11 = i10 | 6 | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(c7017y) ? 256 : 128) | (c25613qMo31819i.mo31797C(localDateTime) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar3 = aVar;
        } else {
            InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C5589f1.m8194e(aVar4, 1.0f), "concert_details_header", c25613qMo31819i);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19296b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar5 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar5);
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
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar4, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar5);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar4, C19851x.f64164a);
            float f10 = C19851x.f64165b;
            C5866G1.m8330a(ExtensionsKt.m19296b(C5550O0.m8152j(interfaceC4280iM8203n, 0.0f, 0.0f, f10, f10, 3), "concert_details_artwork", c25613qMo31819i), str, null, 1.0f, C8365h.f29043a, true, EnumC19326a.SPECIFIC_RECTANGLE.m25649a(), c7017y, null, null, 0, null, c25613qMo31819i, (i11 & 112) | 199680 | ((i11 << 15) & 29360128), 0, 3844);
            C5961U.m8366a(ExtensionsKt.m19296b(c5620q.mo8226a(aVar4, InterfaceC4274c.a.f14528i), "concert_details_calendar_badge", c25613qMo31819i), localDateTime, C5968V.m8368a(c25613qMo31819i), false, c25613qMo31819i, (i11 >> 6) & 112, 8);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.mo31810P(-1087833490);
            if (str2 != null) {
                aVar2 = aVar4;
                C23995S5.m30325b(str2, ExtensionsKt.m19296b(C5550O0.m8152j(aVar4, 0.0f, C19851x.f64166c, 0.0f, 0.0f, 13), "concert_details_artist_name", c25613qMo31819i), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i), c25613qMo31819i, (i11 >> 12) & 14, 0, 130040);
                c25613qMo31819i = c25613qMo31819i;
            } else {
                aVar2 = aVar4;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            aVar3 = aVar2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, c7017y, localDateTime, str2, i10) { // from class: k8.v

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f64147b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C7017y f64148c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ LocalDateTime f64149d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f64150e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    LocalDateTime localDateTime2 = this.f64149d;
                    String str3 = this.f64150e;
                    C19848w.m26329a(this.f64146a, this.f64147b, this.f64148c, localDateTime2, str3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
