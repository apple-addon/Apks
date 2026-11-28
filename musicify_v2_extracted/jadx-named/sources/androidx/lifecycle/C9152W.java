package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p268Mf.C3725e;
import p728k5.C19676b;
import p728k5.C19677c;
import p728k5.InterfaceC19679e;
import p865s3.C23018d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: androidx.lifecycle.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9152W extends C9165e0.e implements C9165e0.c {

    /* JADX INFO: renamed from: a */
    public final Application f31972a;

    /* JADX INFO: renamed from: b */
    public final C9165e0.a f31973b;

    /* JADX INFO: renamed from: c */
    public final Bundle f31974c;

    /* JADX INFO: renamed from: d */
    public final AbstractC9187u f31975d;

    /* JADX INFO: renamed from: e */
    public final C19677c f31976e;

    public C9152W() {
        this.f31973b = new C9165e0.a();
    }

    @Override // androidx.lifecycle.C9165e0.c
    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) m12804e(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.C9165e0.c
    /* JADX INFO: renamed from: b */
    public final AbstractC9159b0 mo12802b(Class cls, C23018d c23018d) {
        C9165e0.f fVar = C9165e0.f32015b;
        LinkedHashMap linkedHashMap = c23018d.f76902a;
        String str = (String) linkedHashMap.get(fVar);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(C9150U.f31965a) == null || linkedHashMap.get(C9150U.f31966b) == null) {
            if (this.f31975d != null) {
                return m12804e(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(C9165e0.a.f32018d);
        boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
        Constructor constructorM12805a = (!zIsAssignableFrom || application == null) ? C9153X.m12805a(C9153X.f31978b, cls) : C9153X.m12805a(C9153X.f31977a, cls);
        if (constructorM12805a == null) {
            return this.f31973b.mo12802b(cls, c23018d);
        }
        return (!zIsAssignableFrom || application == null) ? C9153X.m12806b(cls, constructorM12805a, C9150U.m12797a(c23018d)) : C9153X.m12806b(cls, constructorM12805a, application, C9150U.m12797a(c23018d));
    }

    @Override // androidx.lifecycle.C9165e0.c
    /* JADX INFO: renamed from: c */
    public final AbstractC9159b0 mo12800c(InterfaceC23815d modelClass, C23018d c23018d) {
        C19981l.m26525g(modelClass, "modelClass");
        return mo12802b(C20883a.m27451h(modelClass), c23018d);
    }

    @Override // androidx.lifecycle.C9165e0.e
    /* JADX INFO: renamed from: d */
    public final void mo12803d(AbstractC9159b0 abstractC9159b0) {
        AbstractC9187u abstractC9187u = this.f31975d;
        if (abstractC9187u != null) {
            C19677c c19677c = this.f31976e;
            C19981l.m26522d(c19677c);
            C9184r.m12821a(abstractC9159b0, c19677c, abstractC9187u);
        }
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC9159b0 m12804e(Class cls, String str) {
        SavedStateHandle savedStateHandle;
        AbstractC9187u abstractC9187u = this.f31975d;
        if (abstractC9187u == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
        Application application = this.f31972a;
        Constructor constructorM12805a = (!zIsAssignableFrom || application == null) ? C9153X.m12805a(C9153X.f31978b, cls) : C9153X.m12805a(C9153X.f31977a, cls);
        if (constructorM12805a == null) {
            if (application != null) {
                return this.f31973b.mo12234a(cls);
            }
            if (C9165e0.d.f32020a == null) {
                C9165e0.d.f32020a = new C9165e0.d();
            }
            C19981l.m26522d(C9165e0.d.f32020a);
            return C3725e.m5744e(cls);
        }
        C19677c c19677c = this.f31976e;
        C19981l.m26522d(c19677c);
        Bundle bundleM26258a = c19677c.m26258a(str);
        if (bundleM26258a == null) {
            bundleM26258a = this.f31974c;
        }
        if (bundleM26258a == null) {
            savedStateHandle = new SavedStateHandle();
        } else {
            ClassLoader classLoader = SavedStateHandle.class.getClassLoader();
            C19981l.m26522d(classLoader);
            bundleM26258a.setClassLoader(classLoader);
            savedStateHandle = new SavedStateHandle(C19676b.m26257e(bundleM26258a));
        }
        C9149T c9149t = new C9149T(savedStateHandle, str);
        c9149t.m12793a(abstractC9187u, c19677c);
        AbstractC9187u.b bVarMo12770b = abstractC9187u.mo12770b();
        if (bVarMo12770b == AbstractC9187u.b.INITIALIZED || bVarMo12770b.m12827a(AbstractC9187u.b.STARTED)) {
            c19677c.m26261d();
        } else {
            abstractC9187u.mo12769a(new C9185s(abstractC9187u, c19677c));
        }
        AbstractC9159b0 abstractC9159b0M12806b = (!zIsAssignableFrom || application == null) ? C9153X.m12806b(cls, constructorM12805a, savedStateHandle) : C9153X.m12806b(cls, constructorM12805a, application, savedStateHandle);
        abstractC9159b0M12806b.addCloseable("androidx.lifecycle.savedstate.vm.tag", c9149t);
        return abstractC9159b0M12806b;
    }

    @SuppressLint({"LambdaLast"})
    public C9152W(Application application, InterfaceC19679e interfaceC19679e, Bundle bundle) {
        C9165e0.a aVar;
        this.f31976e = interfaceC19679e.getSavedStateRegistry();
        this.f31975d = interfaceC19679e.getLifecycle();
        this.f31974c = bundle;
        this.f31972a = application;
        if (application != null) {
            if (C9165e0.a.f32017c == null) {
                C9165e0.a.f32017c = new C9165e0.a(application);
            }
            aVar = C9165e0.a.f32017c;
            C19981l.m26522d(aVar);
        } else {
            aVar = new C9165e0.a();
        }
        this.f31973b = aVar;
    }
}
