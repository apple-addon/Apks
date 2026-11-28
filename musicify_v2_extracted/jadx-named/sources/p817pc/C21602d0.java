package p817pc;

import android.content.Context;
import com.apple.android.music.profiles.C14005A;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p480X2.C7607j;
import p480X2.InterfaceC7616s;
import p632f3.AbstractC18383a;
import p651g3.C18637B;
import p651g3.C18660t;
import p651g3.C18665y;
import p651g3.InterfaceC18666z;
import p743l3.C20124e;
import p743l3.C20125f;
import p797oc.C21181b;
import p797oc.C21182c;
import p803oi.InterfaceC21238q;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: pc.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C21602d0 {

    /* JADX INFO: renamed from: pc.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC18666z, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f70173a;

        public a(String str) {
            this.f70173a = str;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC18666z interfaceC18666z, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC18666z Row = interfaceC18666z;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            num.intValue();
            C19981l.m26525g(Row, "$this$Row");
            C20125f c20125fM27876a = C21182c.m27876a(C21182c.f69034b, ((AbstractC18383a) interfaceC25604n2.mo31835y(C7607j.f25865e)).f59402r, interfaceC25604n2, 4);
            InterfaceC7616s interfaceC7616sM24774g = C18637B.m24774g(InterfaceC7616s.a.f25880a);
            String str = this.f70173a;
            if (str == null) {
                str = "";
            }
            C20124e.m26664a(str, interfaceC7616sM24774g, c20125fM27876a, 1, interfaceC25604n2, 3072, 0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m28288a(String str, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1206719806);
        if ((((c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
            float f10 = C21181b.f69016j;
            C18665y.m24791a(C18660t.m24788c(aVar, f10, C21181b.f69026t / ((Context) c25613qMo31819i.mo31835y(C7607j.f25862b)).getResources().getConfiguration().fontScale, (2 * f10) + 6, 4), 0, 0, C1853i.m3073c(-1830533666, true, new a(str), c25613qMo31819i), c25613qMo31819i, 3072, 6);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C14005A(i10, 2, str);
        }
    }
}
