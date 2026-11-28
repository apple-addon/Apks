package androidx.lifecycle;

import ai.InterfaceC8534k;
import androidx.lifecycle.AbstractC9159b0;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: androidx.lifecycle.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9163d0<VM extends AbstractC9159b0> implements InterfaceC8534k<VM> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23815d<VM> f32009a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a<C9167f0> f32010b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21222a<C9165e0.c> f32011c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21222a<AbstractC23015a> f32012d;

    /* JADX INFO: renamed from: e */
    public VM f32013e;

    /* JADX WARN: Multi-variable type inference failed */
    public C9163d0(InterfaceC23815d<VM> viewModelClass, InterfaceC21222a<? extends C9167f0> interfaceC21222a, InterfaceC21222a<? extends C9165e0.c> interfaceC21222a2, InterfaceC21222a<? extends AbstractC23015a> interfaceC21222a3) {
        C19981l.m26525g(viewModelClass, "viewModelClass");
        this.f32009a = viewModelClass;
        this.f32010b = interfaceC21222a;
        this.f32011c = interfaceC21222a2;
        this.f32012d = interfaceC21222a3;
    }

    @Override // ai.InterfaceC8534k
    public final Object getValue() {
        VM vm = this.f32013e;
        if (vm != null) {
            return vm;
        }
        C9167f0 store = this.f32010b.invoke();
        C9165e0.c factory = this.f32011c.invoke();
        AbstractC23015a extras = this.f32012d.invoke();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C19981l.m26525g(extras, "extras");
        VM vm2 = (VM) new C9165e0(store, factory, extras).m12813b(this.f32009a);
        this.f32013e = vm2;
        return vm2;
    }

    @Override // ai.InterfaceC8534k
    public final boolean isInitialized() {
        return this.f32013e != null;
    }
}
