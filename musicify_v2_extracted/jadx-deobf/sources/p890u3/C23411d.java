package p890u3;

import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p296O2.C4315j;
import p865s3.AbstractC23015a;
import p865s3.C23018d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: u3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23411d {

    /* JADX INFO: renamed from: a */
    public final C9167f0 f78159a;

    /* JADX INFO: renamed from: b */
    public final C9165e0.c f78160b;

    /* JADX INFO: renamed from: c */
    public final AbstractC23015a f78161c;

    /* JADX INFO: renamed from: d */
    public final C4315j f78162d;

    public C23411d(C9167f0 store, C9165e0.c factory, AbstractC23015a defaultExtras) {
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C19981l.m26525g(defaultExtras, "defaultExtras");
        this.f78159a = store;
        this.f78160b = factory;
        this.f78161c = defaultExtras;
        this.f78162d = new C4315j();
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC9159b0 m29701a(String key, InterfaceC23815d modelClass) {
        AbstractC9159b0 viewModel;
        AbstractC9159b0 abstractC9159b0Mo12234a;
        C19981l.m26525g(modelClass, "modelClass");
        C19981l.m26525g(key, "key");
        synchronized (this.f78162d) {
            try {
                C9167f0 c9167f0 = this.f78159a;
                c9167f0.getClass();
                viewModel = (AbstractC9159b0) c9167f0.f32021a.get(key);
                if (modelClass.mo26512c(viewModel)) {
                    Object obj = this.f78160b;
                    if (obj instanceof C9165e0.e) {
                        C19981l.m26522d(viewModel);
                        ((C9165e0.e) obj).mo12803d(viewModel);
                    }
                    C19981l.m26523e(viewModel, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl.getViewModel");
                } else {
                    C23018d c23018d = new C23018d(this.f78161c);
                    c23018d.f76902a.put(C9165e0.f32015b, key);
                    C9165e0.c factory = this.f78160b;
                    C19981l.m26525g(factory, "factory");
                    try {
                        try {
                            abstractC9159b0Mo12234a = factory.mo12800c(modelClass, c23018d);
                        } catch (AbstractMethodError unused) {
                            abstractC9159b0Mo12234a = factory.mo12234a(C20883a.m27451h(modelClass));
                        }
                    } catch (AbstractMethodError unused2) {
                        abstractC9159b0Mo12234a = factory.mo12802b(C20883a.m27451h(modelClass), c23018d);
                    }
                    viewModel = abstractC9159b0Mo12234a;
                    C9167f0 c9167f1 = this.f78159a;
                    c9167f1.getClass();
                    C19981l.m26525g(viewModel, "viewModel");
                    AbstractC9159b0 abstractC9159b0 = (AbstractC9159b0) c9167f1.f32021a.put(key, viewModel);
                    if (abstractC9159b0 != null) {
                        abstractC9159b0.clear$lifecycle_viewmodel();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return viewModel;
    }
}
