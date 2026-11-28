package p413u3;

import O2.j;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import kotlin.jvm.internal.l;
import p374s3.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f76413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0.c f76414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f76415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f76416d;

    public d(f0 store, e0.c factory, a defaultExtras) {
        l.g(store, "store");
        l.g(factory, "factory");
        l.g(defaultExtras, "defaultExtras");
        this.f76413a = store;
        this.f76414b = factory;
        this.f76415c = defaultExtras;
        this.f76416d = new j();
    }

    public final b0 a(String key, p445vi.d modelClass) {
        b0 viewModel;
        b0 b0VarA;
        l.g(modelClass, "modelClass");
        l.g(key, "key");
        synchronized (this.f76416d) {
            try {
                f0 f0Var = this.f76413a;
                f0Var.getClass();
                viewModel = (b0) f0Var.f31556a.get(key);
                if (modelClass.c(viewModel)) {
                    Object obj = this.f76414b;
                    if (obj instanceof e0.e) {
                        l.d(viewModel);
                        ((e0.e) obj).d(viewModel);
                    }
                    l.e(viewModel, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl.getViewModel");
                } else {
                    p374s3.d dVar = new p374s3.d(this.f76415c);
                    dVar.f75176a.put(e0.f31550b, key);
                    e0.c factory = this.f76414b;
                    l.g(factory, "factory");
                    try {
                        try {
                            b0VarA = factory.c(modelClass, dVar);
                        } catch (AbstractMethodError unused) {
                            b0VarA = factory.a(p287ni.a.h(modelClass));
                        }
                    } catch (AbstractMethodError unused2) {
                        b0VarA = factory.b(p287ni.a.h(modelClass), dVar);
                    }
                    viewModel = b0VarA;
                    f0 f0Var2 = this.f76413a;
                    f0Var2.getClass();
                    l.g(viewModel, "viewModel");
                    b0 b0Var = (b0) f0Var2.f31556a.put(key, viewModel);
                    if (b0Var != null) {
                        b0Var.clear$lifecycle_viewmodel();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return viewModel;
    }
}
