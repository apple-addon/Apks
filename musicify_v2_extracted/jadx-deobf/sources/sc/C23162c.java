package sc;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: sc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23162c {
    /* JADX INFO: renamed from: a */
    public static final void m29472a(final int i10, InterfaceC4280i.a aVar, final String str, final String str2, final List items, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(items, "items");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1733707340);
        int i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(items) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128) | 3072;
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            C23184y.m29478b(str, false, false, str2, C1853i.m3073c(-2034205396, true, new C23161b(items), c25613qMo31819i), c25613qMo31819i, ((i11 << 3) & 112) | 196614 | ((i11 << 6) & 57344), 12);
        }
        final InterfaceC4280i.a aVar2 = aVar;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, aVar2, str, str2, items) { // from class: sc.a

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f77330a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ List f77331b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f77332c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC4280i.a f77333d;

                {
                    this.f77330a = str;
                    this.f77331b = items;
                    this.f77332c = str2;
                    this.f77333d = aVar2;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str3 = this.f77330a;
                    String str4 = this.f77332c;
                    C23162c.m29472a(iM16738m, this.f77333d, str3, str4, this.f77331b, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }
}
