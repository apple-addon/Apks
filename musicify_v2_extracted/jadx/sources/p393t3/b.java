package p393t3;

import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import kotlin.jvm.internal.l;
import p374s3.a;
import p445vi.d;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b0 a(d dVar, g0 g0Var, a extras, InterfaceC6988n interfaceC6988n) {
        e0 e0VarA;
        if (g0Var instanceof InterfaceC2919q) {
            f0 store = g0Var.getViewModelStore();
            e0.c factory = ((InterfaceC2919q) g0Var).getDefaultViewModelProviderFactory();
            l.g(store, "store");
            l.g(factory, "factory");
            l.g(extras, "extras");
            e0VarA = new e0(store, factory, extras);
        } else {
            e0VarA = e0.b.a(g0Var, null, 6);
        }
        return e0VarA.b(dVar);
    }
}
