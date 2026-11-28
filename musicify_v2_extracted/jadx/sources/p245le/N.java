package p245le;

import Te.k;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.api.Scope;
import java.util.Objects;
import java.util.Set;
import p206je.C5155b;
import p283ne.C5538m;
import p283ne.F;
import p283ne.InterfaceC5534i;
import p283ne.i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f64364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f64365b;

    public N(O o10, k kVar) {
        this.f64364a = kVar;
        Objects.requireNonNull(o10);
        this.f64365b = o10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC5534i i0Var;
        Set<Scope> set;
        O o10 = this.f64365b;
        o10.getClass();
        k kVar = this.f64364a;
        C5155b c5155b = kVar.f21467b;
        if (c5155b.a0()) {
            F f10 = kVar.f21468c;
            C5538m.h(f10);
            C5155b c5155b2 = f10.f65907c;
            if (!c5155b2.a0()) {
                String strValueOf = String.valueOf(c5155b2);
                new Exception();
                "Sign-in succeeded with resolve account failure: ".concat(strValueOf);
                o10.l.b(c5155b2);
                o10.f64372k.j();
                return;
            }
            B b10 = o10.l;
            IBinder iBinder = f10.f65906b;
            if (iBinder == null) {
                i0Var = null;
            } else {
                int i10 = InterfaceC5534i.a.f66022f;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                i0Var = iInterfaceQueryLocalInterface instanceof InterfaceC5534i ? (InterfaceC5534i) iInterfaceQueryLocalInterface : new i0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
            }
            b10.getClass();
            if (i0Var == null || (set = o10.f64370i) == null) {
                new Exception();
                b10.b(new C5155b(4, null, null));
            } else {
                b10.f64339c = i0Var;
                b10.f64340d = set;
                if (b10.f64341e) {
                    b10.f64337a.h(i0Var, set);
                }
            }
        } else {
            o10.l.b(c5155b);
        }
        o10.f64372k.j();
    }
}
