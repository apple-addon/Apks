package p930wa;

import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p212K.C2980U;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5605l;
import p389Sb.C5866G1;
import p568bc.C9920e;
import p568bc.C9921f;
import p568bc.C9927l;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p795oa.C21161q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: wa.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24609h {
    /* JADX INFO: renamed from: a */
    public static final void m30665a(InterfaceC4280i interfaceC4280i, final String str, final String str2, final String str3, final String str4, final InterfaceC21237p onClicked, InterfaceC25604n interfaceC25604n, final int i10) {
        final InterfaceC4280i interfaceC4280i2;
        C25613q c25613q;
        C19981l.m26525g(onClicked, "onClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2037514023);
        int i11 = i10 | 6 | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128) | (c25613qMo31819i.mo31809O(str3) ? 2048 : 1024) | (c25613qMo31819i.mo31809O(str4) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(onClicked) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            float f10 = C24611i.f83925a;
            float f11 = C24611i.f83927c;
            C25519E1 c25519e1 = C5068n.f17224c;
            InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, f10, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, f11);
            c25613qMo31819i.mo31810P(-1632101217);
            boolean z10 = ((i11 & 112) == 32) | ((i11 & 7168) == 2048) | ((458752 & i11) == 131072);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C21161q(onClicked, str3, str, 1);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8151i, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            int i12 = (i11 >> 9) & 112;
            interfaceC4280i2 = aVar;
            C5866G1.m8330a(null, str4, null, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36377i, ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36233i, false, EnumC19326a.SPECIFIC_RECTANGLE.m25649a(), null, null, null, 0, null, c25613qMo31819i, i12, 0, 4005);
            c25613q = c25613qMo31819i;
            C9920e.m14195b(true, C1853i.m3073c(-124176065, true, new C24607g(str, str2, onClicked, str3), c25613q), c25613q, 54, 0);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, str3, str4, onClicked, i10) { // from class: wa.e

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f83901b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f83902c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f83903d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f83904e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21237p f83905f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str5 = this.f83903d;
                    String str6 = this.f83904e;
                    InterfaceC21237p interfaceC21237p = this.f83905f;
                    C24609h.m30665a(this.f83900a, this.f83901b, this.f83902c, str5, str6, interfaceC21237p, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
