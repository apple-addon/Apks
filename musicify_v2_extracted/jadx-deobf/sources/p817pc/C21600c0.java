package p817pc;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p295O1.C4292f;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;
import p651g3.C18646f;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21600c0 {
    /* JADX INFO: renamed from: a */
    public static final void m28287a(final List items, InterfaceC7616s interfaceC7616s, C4292f c4292f, final InterfaceC21238q itemContentProvider, InterfaceC25604n interfaceC25604n, final int i10) {
        C19981l.m26525g(items, "items");
        C19981l.m26525g(itemContentProvider, "itemContentProvider");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(374239596);
        if (((i10 | (c25613qMo31819i.mo31797C(items) ? 4 : 2) | 3248) & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                interfaceC7616s = InterfaceC7616s.a.f25880a;
                c4292f = new C4292f(0);
            } else {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            C18646f.m24781a(C18637B.m24770c(interfaceC7616s), null, C1853i.m3073c(-1828837174, true, new C21598b0(items, itemContentProvider, c4292f), c25613qMo31819i), c25613qMo31819i, C13449BR.showDescription, 2);
        }
        final InterfaceC7616s interfaceC7616s2 = interfaceC7616s;
        final C4292f c4292f2 = c4292f;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(items, interfaceC7616s2, c4292f2, itemContentProvider, i10) { // from class: pc.X

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ List f70137a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC7616s f70138b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C4292f f70139c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21238q f70140d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(24577);
                    C4292f c4292f3 = this.f70139c;
                    InterfaceC21238q interfaceC21238q = this.f70140d;
                    C21600c0.m28287a(this.f70137a, this.f70138b, c4292f3, interfaceC21238q, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
