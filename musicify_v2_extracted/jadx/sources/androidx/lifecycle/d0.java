package androidx.lifecycle;

import androidx.lifecycle.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0<VM extends b0> implements p020ai.k<VM> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p445vi.d<VM> f31544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<f0> f31545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.a<e0.c> f31546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.a<p374s3.a> f31547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public VM f31548e;

    /* JADX WARN: Multi-variable type inference failed */
    public d0(p445vi.d<VM> viewModelClass, p308oi.a<? extends f0> aVar, p308oi.a<? extends e0.c> aVar2, p308oi.a<? extends p374s3.a> aVar3) {
        kotlin.jvm.internal.l.g(viewModelClass, "viewModelClass");
        this.f31544a = viewModelClass;
        this.f31545b = aVar;
        this.f31546c = aVar2;
        this.f31547d = aVar3;
    }

    @Override // p020ai.k
    public final Object getValue() {
        VM vm = this.f31548e;
        if (vm != null) {
            return vm;
        }
        f0 store = this.f31545b.invoke();
        e0.c factory = this.f31546c.invoke();
        p374s3.a extras = this.f31547d.invoke();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        kotlin.jvm.internal.l.g(extras, "extras");
        VM vm2 = (VM) new e0(store, factory, extras).b(this.f31544a);
        this.f31548e = vm2;
        return vm2;
    }

    @Override // p020ai.k
    public final boolean isInitialized() {
        return this.f31548e != null;
    }
}
