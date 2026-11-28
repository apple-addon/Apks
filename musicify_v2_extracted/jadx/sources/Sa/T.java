package Sa;

import H.C1154b0;
import H.C1155c;
import H.InterfaceC1183q;
import Ta.C2385j;
import X2.C2699a;
import X2.C2704f;
import X2.InterfaceC2702d;
import Z2.I0;
import Z2.J0;
import Z2.M0;
import Z2.N0;
import Z2.O0;
import Z2.P0;
import Z2.Q0;
import Z2.R0;
import Z2.S0;
import Z2.T0;
import Z2.U0;
import Z2.V0;
import Z2.m1;
import android.animation.ValueAnimator;
import android.os.Build;
import com.apple.android.music.R;
import com.apple.android.music.common.views.DancingProgressBar;
import com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl;
import com.apple.android.music.settings2.model.SettingsViewModel;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import p135g3.C4987a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class T implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19237a;

    public /* synthetic */ T(int i10) {
        this.f19237a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        X2.n nVar;
        X2.n nVar2;
        switch (this.f19237a) {
            case 0:
                return SettingsViewModel.getPreferenceItems$lambda$7(((Integer) obj).intValue());
            case 1:
                DancingProgressBar view = (DancingProgressBar) obj;
                kotlin.jvm.internal.l.g(view, "view");
                view.f42264j = false;
                for (DancingProgressBar.a aVar : view.f42260e) {
                    aVar.f42267c = false;
                    aVar.f42266b = false;
                    aVar.f42265a = DancingProgressBar.this.f42258c;
                    ValueAnimator valueAnimator = aVar.f42268d;
                    if (valueAnimator.isRunning()) {
                        valueAnimator.cancel();
                    }
                }
                return Unit.f62964a;
            case 2:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.r(0.99f);
                return Unit.f62964a;
            case 3:
                final X2.k kVar = (X2.k) obj;
                boolean z10 = kVar instanceof X2.o;
                if (z10) {
                    X2.o oVar = (X2.o) kVar;
                    p135g3.n nVar3 = new p135g3.n();
                    p042bi.s.D(oVar.f25531c, nVar3.f25531c);
                    nVar3.f58573e = oVar.f25528d;
                    nVar3.f58572d = oVar.a();
                    ArrayList arrayList = oVar.f25531c;
                    arrayList.clear();
                    arrayList.add(nVar3);
                    oVar.f25528d = C4987a.f58548e;
                }
                if (z10 || (kVar instanceof Z2.S)) {
                    return kVar;
                }
                final boolean z11 = kVar instanceof X2.l;
                X2.s.a aVar2 = X2.s.a.f25535a;
                if (z11 && Build.VERSION.SDK_INT > 30) {
                    X2.l lVar = (X2.l) kVar;
                    X2.s sVar = lVar.f25521d;
                    Pair pair = sVar.a(N0.f27669a) ? (Pair) sVar.b(new Pair(null, aVar2), O0.f27671a) : new Pair(null, sVar);
                    InterfaceC2702d.b bVar = (InterfaceC2702d.b) pair.component1();
                    X2.s sVar2 = (X2.s) pair.component2();
                    if (bVar != null) {
                        lVar.f25521d = sVar2;
                    }
                    X2.s sVar3 = lVar.f25521d;
                    Pair pair2 = sVar3.a(P0.f27675a) ? (Pair) sVar3.b(new Pair(null, aVar2), Q0.f27678a) : new Pair(null, sVar3);
                    InterfaceC2702d.b bVar2 = (InterfaceC2702d.b) pair2.component1();
                    X2.s sVar4 = (X2.s) pair2.component2();
                    if (bVar2 != null) {
                        lVar.f25521d = sVar4;
                    }
                }
                if (!kVar.a().a(new p308oi.l() { // from class: Z2.H0
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        X2.s.b bVar3 = (X2.s.b) obj2;
                        return Boolean.valueOf((bVar3 instanceof InterfaceC2702d.b) || (z11 && Build.VERSION.SDK_INT <= 30) || ((bVar3 instanceof Y2.b) && !M0.b(kVar)));
                    }
                })) {
                    return kVar;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                X2.s sVarA = kVar.a();
                Pair pair3 = sVarA.a(R0.f27679a) ? (Pair) sVarA.b(new Pair(null, aVar2), S0.f27682a) : new Pair(null, sVarA);
                InterfaceC2702d interfaceC2702d = (InterfaceC2702d) pair3.component1();
                X2.s sVar5 = (X2.s) pair3.component2();
                if (interfaceC2702d == null) {
                    nVar = null;
                } else if (z11) {
                    nVar = new X2.n();
                    nVar.f25523a = p135g3.B.b(aVar2);
                    nVar.f25524b = new C2699a(R.drawable.glance_button_outline);
                    InterfaceC2702d.a aVar3 = interfaceC2702d instanceof InterfaceC2702d.a ? (InterfaceC2702d.a) interfaceC2702d : null;
                    if (aVar3 != null) {
                        nVar.f25525c = new m1(aVar3.f25507a);
                    }
                    nVar.f25527e = 2;
                } else if (interfaceC2702d instanceof InterfaceC2702d.b) {
                    nVar = new X2.n();
                    nVar.f25523a = p135g3.B.b(aVar2);
                    InterfaceC2702d.b bVar3 = (InterfaceC2702d.b) interfaceC2702d;
                    nVar.f25524b = bVar3.f25508a;
                    nVar.f25527e = bVar3.f25509b;
                    C2704f c2704f = bVar3.f25510c;
                    nVar.f25525c = c2704f != null ? c2704f.f25512a : null;
                    nVar.f25526d = null;
                } else {
                    if (!(interfaceC2702d instanceof InterfaceC2702d.a)) {
                        throw new p020ai.n();
                    }
                    arrayList3.add(interfaceC2702d);
                    nVar = null;
                }
                ((Number) sVar5.b(0, new I0(0, (byte) 0))).intValue();
                Pair pair4 = sVar5.a(T0.f27684a) ? (Pair) sVar5.b(new Pair(null, aVar2), U0.f27686a) : new Pair(null, sVar5);
                Y2.b bVar4 = (Y2.b) pair4.component1();
                X2.s sVar6 = (X2.s) pair4.component2();
                arrayList2.add(bVar4);
                if (bVar4 == null || M0.b(kVar)) {
                    nVar2 = null;
                } else {
                    C2699a c2699a = z11 ? new C2699a(R.drawable.glance_button_ripple) : new C2699a(R.drawable.glance_ripple);
                    nVar2 = new X2.n();
                    nVar2.f25523a = p135g3.B.b(aVar2);
                    nVar2.f25524b = c2699a;
                }
                Z2.V v9 = sVar6.a(new E7.b(2)) ? (Z2.V) sVar6.b(new Z2.V((X2.s) null, 3), new J0()) : new Z2.V(sVar6, 1);
                arrayList2.add(v9.f27687a);
                arrayList3.add(p135g3.B.b(v9.f27688b));
                if (kVar instanceof X2.l) {
                    X2.l lVar2 = (X2.l) kVar;
                    arrayList2.add(new Z2.U(lVar2.f25522e));
                    p236l3.a aVar4 = new p236l3.a();
                    X2.s sVar7 = lVar2.f25521d;
                    aVar4.f63407d = sVar7;
                    aVar4.f25532a = lVar2.f25532a;
                    aVar4.f25533b = lVar2.f25533b;
                    aVar4.f25534c = lVar2.f25534c;
                    if (sVar7.b(null, V0.f27689a) == null) {
                        float f10 = 16;
                        float f11 = 8;
                        arrayList3.add(new p135g3.u(p135g3.t.e(f10), p135g3.t.e(f11), p135g3.t.e(f10), p135g3.t.e(f11), 9));
                    }
                    kVar = aVar4;
                }
                p135g3.n nVar4 = new p135g3.n();
                nVar4.f58572d = M0.a(arrayList2);
                kVar.c(M0.a(arrayList3));
                if (z11) {
                    nVar4.f58573e = C4987a.f58549f;
                }
                ArrayList arrayList4 = nVar4.f25531c;
                if (nVar != null) {
                    arrayList4.add(nVar);
                }
                arrayList4.add(kVar);
                if (nVar2 != null) {
                    arrayList4.add(nVar2);
                }
                return nVar4;
            case 4:
                return (Y2.c) obj;
            case 5:
                InterfaceC1183q AnimatedContent = (InterfaceC1183q) obj;
                kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
                H.N0 n10 = C2385j.f21309a;
                H.P0 p8 = C2385j.f21310b;
                int i10 = C1155c.f5745b;
                return new C1154b0(n10, p8);
            case 6:
                return Long.valueOf(EmojiRecentlyUsedDao_Impl.size$lambda$1("SELECT COUNT(*) FROM emoji_recently_used", (p295o5.a) obj));
            default:
                return Unit.f62964a;
        }
    }
}
