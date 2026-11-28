package p388Sa;

import ai.C8537n;
import android.animation.ValueAnimator;
import android.os.Build;
import bi.C10080s;
import com.apple.android.music.R;
import com.apple.android.music.common.views.DancingProgressBar;
import com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao_Impl;
import com.apple.android.music.settings2.model.SettingsViewModel;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p095E7.C1005b;
import p150H.C1763N0;
import p150H.C1767P0;
import p150H.C1791b0;
import p150H.C1793c;
import p150H.InterfaceC1825q;
import p408Ta.C6415j;
import p438V0.InterfaceC6967M;
import p480X2.AbstractC7612o;
import p480X2.C7598a;
import p480X2.C7603f;
import p480X2.C7609l;
import p480X2.C7611n;
import p480X2.InterfaceC7601d;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;
import p500Y2.AbstractC7898c;
import p500Y2.C7897b;
import p520Z2.C8066I0;
import p520Z2.C8068J0;
import p520Z2.C8074M0;
import p520Z2.C8076N0;
import p520Z2.C8078O0;
import p520Z2.C8080P0;
import p520Z2.C8082Q0;
import p520Z2.C8083R0;
import p520Z2.C8084S;
import p520Z2.C8085S0;
import p520Z2.C8087T0;
import p520Z2.C8088U;
import p520Z2.C8089U0;
import p520Z2.C8090V;
import p520Z2.C8091V0;
import p520Z2.C8138m1;
import p651g3.C18637B;
import p651g3.C18641a;
import p651g3.C18654n;
import p651g3.C18660t;
import p651g3.C18661u;
import p743l3.C20120a;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sa.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5782T implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19484a;

    public /* synthetic */ C5782T(int i10) {
        this.f19484a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C7611n c7611n;
        C7611n c7611n2;
        switch (this.f19484a) {
            case 0:
                return SettingsViewModel.getPreferenceItems$lambda$7(((Integer) obj).intValue());
            case 1:
                DancingProgressBar view = (DancingProgressBar) obj;
                C19981l.m26525g(view, "view");
                view.f43462j = false;
                for (DancingProgressBar.C12057a c12057a : view.f43458e) {
                    c12057a.f43465c = false;
                    c12057a.f43464b = false;
                    c12057a.f43463a = DancingProgressBar.this.f43456c;
                    ValueAnimator valueAnimator = c12057a.f43466d;
                    if (valueAnimator.isRunning()) {
                        valueAnimator.cancel();
                    }
                }
                return Unit.f64582a;
            case 2:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9354r(0.99f);
                return Unit.f64582a;
            case 3:
                final InterfaceC7608k interfaceC7608k = (InterfaceC7608k) obj;
                boolean z10 = interfaceC7608k instanceof AbstractC7612o;
                if (z10) {
                    AbstractC7612o abstractC7612o = (AbstractC7612o) interfaceC7608k;
                    C18654n c18654n = new C18654n();
                    C10080s.m14400D(abstractC7612o.f25876c, c18654n.f25876c);
                    c18654n.f60128e = abstractC7612o.f25873d;
                    c18654n.f60127d = abstractC7612o.mo10106a();
                    ArrayList arrayList = abstractC7612o.f25876c;
                    arrayList.clear();
                    arrayList.add(c18654n);
                    abstractC7612o.f25873d = C18641a.f60103e;
                }
                if (z10 || (interfaceC7608k instanceof C8084S)) {
                    return interfaceC7608k;
                }
                final boolean z11 = interfaceC7608k instanceof C7609l;
                InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
                if (z11 && Build.VERSION.SDK_INT > 30) {
                    C7609l c7609l = (C7609l) interfaceC7608k;
                    InterfaceC7616s interfaceC7616s = c7609l.f25866d;
                    Pair pair = interfaceC7616s.mo10103a(C8076N0.f28061a) ? (Pair) interfaceC7616s.mo10104b(new Pair(null, aVar), C8078O0.f28063a) : new Pair(null, interfaceC7616s);
                    InterfaceC7601d.b bVar = (InterfaceC7601d.b) pair.component1();
                    InterfaceC7616s interfaceC7616s2 = (InterfaceC7616s) pair.component2();
                    if (bVar != null) {
                        c7609l.f25866d = interfaceC7616s2;
                    }
                    InterfaceC7616s interfaceC7616s3 = c7609l.f25866d;
                    Pair pair2 = interfaceC7616s3.mo10103a(C8080P0.f28067a) ? (Pair) interfaceC7616s3.mo10104b(new Pair(null, aVar), C8082Q0.f28070a) : new Pair(null, interfaceC7616s3);
                    InterfaceC7601d.b bVar2 = (InterfaceC7601d.b) pair2.component1();
                    InterfaceC7616s interfaceC7616s4 = (InterfaceC7616s) pair2.component2();
                    if (bVar2 != null) {
                        c7609l.f25866d = interfaceC7616s4;
                    }
                }
                if (!interfaceC7608k.mo10106a().mo10103a(new InterfaceC21233l() { // from class: Z2.H0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        InterfaceC7616s.b bVar3 = (InterfaceC7616s.b) obj2;
                        return Boolean.valueOf((bVar3 instanceof InterfaceC7601d.b) || (z11 && Build.VERSION.SDK_INT <= 30) || ((bVar3 instanceof C7897b) && !C8074M0.m10619b(interfaceC7608k)));
                    }
                })) {
                    return interfaceC7608k;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                InterfaceC7616s interfaceC7616sMo10106a = interfaceC7608k.mo10106a();
                Pair pair3 = interfaceC7616sMo10106a.mo10103a(C8083R0.f28071a) ? (Pair) interfaceC7616sMo10106a.mo10104b(new Pair(null, aVar), C8085S0.f28074a) : new Pair(null, interfaceC7616sMo10106a);
                InterfaceC7601d interfaceC7601d = (InterfaceC7601d) pair3.component1();
                InterfaceC7616s interfaceC7616s5 = (InterfaceC7616s) pair3.component2();
                if (interfaceC7601d == null) {
                    c7611n = null;
                } else if (z11) {
                    c7611n = new C7611n();
                    c7611n.f25868a = C18637B.m24769b(aVar);
                    c7611n.f25869b = new C7598a(R.drawable.glance_button_outline);
                    InterfaceC7601d.a aVar2 = interfaceC7601d instanceof InterfaceC7601d.a ? (InterfaceC7601d.a) interfaceC7601d : null;
                    if (aVar2 != null) {
                        c7611n.f25870c = new C8138m1(aVar2.f25852a);
                    }
                    c7611n.f25872e = 2;
                } else if (interfaceC7601d instanceof InterfaceC7601d.b) {
                    c7611n = new C7611n();
                    c7611n.f25868a = C18637B.m24769b(aVar);
                    InterfaceC7601d.b bVar3 = (InterfaceC7601d.b) interfaceC7601d;
                    c7611n.f25869b = bVar3.f25853a;
                    c7611n.f25872e = bVar3.f25854b;
                    C7603f c7603f = bVar3.f25855c;
                    c7611n.f25870c = c7603f != null ? c7603f.f25857a : null;
                    c7611n.f25871d = null;
                } else {
                    if (!(interfaceC7601d instanceof InterfaceC7601d.a)) {
                        throw new C8537n();
                    }
                    arrayList3.add(interfaceC7601d);
                    c7611n = null;
                }
                ((Number) interfaceC7616s5.mo10104b(0, new C8066I0(0, (byte) 0))).intValue();
                Pair pair4 = interfaceC7616s5.mo10103a(C8087T0.f28076a) ? (Pair) interfaceC7616s5.mo10104b(new Pair(null, aVar), C8089U0.f28078a) : new Pair(null, interfaceC7616s5);
                C7897b c7897b = (C7897b) pair4.component1();
                InterfaceC7616s interfaceC7616s6 = (InterfaceC7616s) pair4.component2();
                arrayList2.add(c7897b);
                if (c7897b == null || C8074M0.m10619b(interfaceC7608k)) {
                    c7611n2 = null;
                } else {
                    C7598a c7598a = z11 ? new C7598a(R.drawable.glance_button_ripple) : new C7598a(R.drawable.glance_ripple);
                    c7611n2 = new C7611n();
                    c7611n2.f25868a = C18637B.m24769b(aVar);
                    c7611n2.f25869b = c7598a;
                }
                C8090V c8090v = interfaceC7616s6.mo10103a(new C1005b(2)) ? (C8090V) interfaceC7616s6.mo10104b(new C8090V((InterfaceC7616s) null, 3), new C8068J0()) : new C8090V(interfaceC7616s6, 1);
                arrayList2.add(c8090v.f28079a);
                arrayList3.add(C18637B.m24769b(c8090v.f28080b));
                if (interfaceC7608k instanceof C7609l) {
                    C7609l c7609l2 = (C7609l) interfaceC7608k;
                    arrayList2.add(new C8088U(c7609l2.f25867e));
                    C20120a c20120a = new C20120a();
                    InterfaceC7616s interfaceC7616s7 = c7609l2.f25866d;
                    c20120a.f65031d = interfaceC7616s7;
                    c20120a.f25877a = c7609l2.f25877a;
                    c20120a.f25878b = c7609l2.f25878b;
                    c20120a.f25879c = c7609l2.f25879c;
                    if (interfaceC7616s7.mo10104b(null, C8091V0.f28081a) == null) {
                        float f10 = 16;
                        float f11 = 8;
                        arrayList3.add(new C18661u(C18660t.m24790e(f10), C18660t.m24790e(f11), C18660t.m24790e(f10), C18660t.m24790e(f11), 9));
                    }
                    interfaceC7608k = c20120a;
                }
                C18654n c18654n2 = new C18654n();
                c18654n2.f60127d = C8074M0.m10618a(arrayList2);
                interfaceC7608k.mo10108c(C8074M0.m10618a(arrayList3));
                if (z11) {
                    c18654n2.f60128e = C18641a.f60104f;
                }
                ArrayList arrayList4 = c18654n2.f25876c;
                if (c7611n != null) {
                    arrayList4.add(c7611n);
                }
                arrayList4.add(interfaceC7608k);
                if (c7611n2 != null) {
                    arrayList4.add(c7611n2);
                }
                return c18654n2;
            case 4:
                return (AbstractC7898c) obj;
            case 5:
                InterfaceC1825q AnimatedContent = (InterfaceC1825q) obj;
                C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
                C1763N0 c1763n0 = C6415j.f21574a;
                C1767P0 c1767p0 = C6415j.f21575b;
                int i10 = C1793c.f5791b;
                return new C1791b0(c1763n0, c1767p0);
            case 6:
                return Long.valueOf(EmojiRecentlyUsedDao_Impl.size$lambda$1("SELECT COUNT(*) FROM emoji_recently_used", (InterfaceC21050a) obj));
            default:
                return Unit.f64582a;
        }
    }
}
