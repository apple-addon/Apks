package p808p1;

import ai.C8531h;
import ai.C8543t;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9131C;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import p204Jc.C2859a;
import p292Nj.C4054H;
import p294O0.InterfaceC4282k;
import p436Uj.C6877d;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p741l1.C20115a;
import p984z0.C25518E0;
import p984z0.C25554U0;
import p984z0.C25584g0;
import p984z0.InterfaceC25596k0;

/* JADX INFO: renamed from: p1.t1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C21487t1 implements InterfaceC21490u1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5, types: [ei.e] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v7, types: [ei.e] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, p1.K0] */
    @Override // p808p1.InterfaceC21490u1
    /* JADX INFO: renamed from: a */
    public final C25554U0 mo28196a(View view) {
        InterfaceC18310e interfaceC18310e;
        C25518E0 c25518e0;
        LinkedHashMap linkedHashMap = C21382C1.f69467a;
        InterfaceC18310e interfaceC18310e2 = C18311f.f58862a;
        C8543t c8543t = C21414T.f69521x;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            interfaceC18310e = (InterfaceC18310e) C21414T.f69521x.getValue();
        } else {
            interfaceC18310e = C21414T.f69522y.get();
            if (interfaceC18310e == null) {
                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
            }
        }
        InterfaceC18310e interfaceC18310ePlus = interfaceC18310e.plus(interfaceC18310e2);
        InterfaceC25596k0 interfaceC25596k0 = (InterfaceC25596k0) interfaceC18310ePlus.get(InterfaceC25596k0.a.f87957a);
        if (interfaceC25596k0 != null) {
            C25518E0 c25518e1 = new C25518E0(interfaceC25596k0);
            C25584g0 c25584g0 = c25518e1.f87770b;
            synchronized (c25584g0.f87937a) {
                c25584g0.f87940d = false;
                Unit unit = Unit.f64582a;
            }
            c25518e0 = c25518e1;
        } else {
            c25518e0 = null;
        }
        C19964F c19964f = new C19964F();
        InterfaceC4282k interfaceC4282k = (InterfaceC4282k) interfaceC18310ePlus.get(InterfaceC4282k.a.f14562a);
        ?? r10 = interfaceC4282k;
        if (interfaceC4282k == null) {
            ?? c21398k0 = new C21398K0();
            c19964f.f64587a = c21398k0;
            r10 = c21398k0;
        }
        if (c25518e0 != null) {
            interfaceC18310e2 = c25518e0;
        }
        InterfaceC18310e interfaceC18310ePlus2 = interfaceC18310ePlus.plus(interfaceC18310e2).plus(r10);
        C25554U0 c25554u0 = new C25554U0(interfaceC18310ePlus2);
        synchronized (c25554u0.f87838d) {
            c25554u0.f87855u = true;
            Unit unit2 = Unit.f64582a;
        }
        C6877d c6877dM6142a = C4054H.m6142a(interfaceC18310ePlus2);
        InterfaceC9131C interfaceC9131CM4704b = C2859a.m4704b(view);
        AbstractC9187u lifecycle = interfaceC9131CM4704b != null ? interfaceC9131CM4704b.getLifecycle() : null;
        if (lifecycle != null) {
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC21502y1(view, c25554u0));
            lifecycle.mo12769a(new C21505z1(c6877dM6142a, c25518e0, c25554u0, c19964f, view));
            return c25554u0;
        }
        C20115a.m26658c("ViewTreeLifecycleOwner not found from " + view);
        throw new C8531h();
    }
}
