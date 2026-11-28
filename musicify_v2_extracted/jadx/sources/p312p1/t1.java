package p312p1;

import Jc.a;
import Nj.H;
import O0.k;
import Uj.C2505d;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import p020ai.h;
import p020ai.t;
import p108ei.e;
import p108ei.f;
import p506z0.C6972g0;
import p506z0.E0;
import p506z0.InterfaceC6983k0;
import p506z0.U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t1 implements u1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5, types: [ei.e] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v7, types: [ei.e] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, p1.K0] */
    @Override // p312p1.u1
    public final U0 a(View view) {
        e eVar;
        E0 e10;
        LinkedHashMap linkedHashMap = C1.f67783a;
        e eVar2 = f.f57341a;
        t tVar = T.f67837x;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            eVar = (e) T.f67837x.getValue();
        } else {
            eVar = T.f67838y.get();
            if (eVar == null) {
                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
            }
        }
        e eVarPlus = eVar.plus(eVar2);
        InterfaceC6983k0 interfaceC6983k0 = (InterfaceC6983k0) eVarPlus.get(InterfaceC6983k0.a.f86048a);
        if (interfaceC6983k0 != null) {
            E0 e11 = new E0(interfaceC6983k0);
            C6972g0 c6972g0 = e11.f85865b;
            synchronized (c6972g0.f86028a) {
                c6972g0.f86031d = false;
                Unit unit = Unit.f62964a;
            }
            e10 = e11;
        } else {
            e10 = null;
        }
        F f10 = new F();
        k kVar = (k) eVarPlus.get(k.a.f14379a);
        ?? r10 = kVar;
        if (kVar == null) {
            ?? k10 = new K0();
            f10.f62969a = k10;
            r10 = k10;
        }
        if (e10 != null) {
            eVar2 = e10;
        }
        e eVarPlus2 = eVarPlus.plus(eVar2).plus(r10);
        U0 u9 = new U0(eVarPlus2);
        synchronized (u9.f85932d) {
            u9.f85948u = true;
            Unit unit2 = Unit.f62964a;
        }
        C2505d c2505dA = H.a(eVarPlus2);
        C cB = a.b(view);
        AbstractC2922u lifecycle = cB != null ? cB.getLifecycle() : null;
        if (lifecycle != null) {
            view.addOnAttachStateChangeListener(new y1(view, u9));
            lifecycle.a(new z1(c2505dA, e10, u9, f10, view));
            return u9;
        }
        p234l1.a.c("ViewTreeLifecycleOwner not found from " + view);
        throw new h();
    }
}
