package sc;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: sc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23166g {
    /* JADX INFO: renamed from: a */
    public static final void m29473a(final int i10, InterfaceC4280i.a aVar, final String str, final String str2, final List items, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(items, "items");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1187111008);
        int i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(items) ? 32 : 16) | C13449BR.showDescription | (c25613qMo31819i.mo31809O(str2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            int i12 = i11 << 3;
            C23184y.m29478b(str, false, false, str2, C1853i.m3073c(1427555968, true, new C23165f(items), c25613qMo31819i), c25613qMo31819i, (i12 & 112) | 196614 | (i12 & 57344), 12);
        }
        final InterfaceC4280i.a aVar2 = aVar;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, aVar2, str, str2, items) { // from class: sc.d

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f77335a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ List f77336b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC4280i.a f77337c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ String f77338d;

                {
                    this.f77335a = str;
                    this.f77336b = items;
                    this.f77337c = aVar2;
                    this.f77338d = str2;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str3 = this.f77335a;
                    C23166g.m29473a(iM16738m, this.f77337c, str3, this.f77338d, this.f77336b, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }
}
