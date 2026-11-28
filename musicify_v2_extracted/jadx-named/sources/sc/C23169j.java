package sc;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: sc.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23169j {
    /* JADX INFO: renamed from: a */
    public static final void m29474a(final String title, final String str, final String str2, InterfaceC4280i.a aVar, InterfaceC25604n interfaceC25604n, final int i10) {
        C19981l.m26525g(title, "title");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1622378975);
        if ((((c25613qMo31819i.mo31809O(title) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128) | 3072) & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            C23184y.m29478b(null, false, false, null, C1853i.m3073c(1231988927, true, new C23168i(str2, (C23176q) c25613qMo31819i.mo31835y(C23159A.f77329a), title, str), c25613qMo31819i), c25613qMo31819i, 196998, 26);
        }
        final InterfaceC4280i.a aVar2 = aVar;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(title, str, str2, aVar2, i10) { // from class: sc.h

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f77342a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f77343b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f77344c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC4280i.a f77345d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str3 = this.f77344c;
                    InterfaceC4280i.a aVar3 = this.f77345d;
                    C23169j.m29474a(this.f77342a, this.f77343b, str3, aVar3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
