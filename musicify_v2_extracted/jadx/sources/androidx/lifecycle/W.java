package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W extends e0.e implements e0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f31507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0.a f31508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f31509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2922u f31510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p218k5.c f31511e;

    public W() {
        this.f31508b = new e0.a();
    }

    @Override // androidx.lifecycle.e0.c
    public final <T extends b0> T a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) e(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.e0.c
    public final b0 b(Class cls, p374s3.d dVar) {
        e0.f fVar = e0.f31550b;
        LinkedHashMap linkedHashMap = dVar.f75176a;
        String str = (String) linkedHashMap.get(fVar);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(U.f31500a) == null || linkedHashMap.get(U.f31501b) == null) {
            if (this.f31510d != null) {
                return e(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(e0.a.f31553d);
        boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? X.a(X.f31513b, cls) : X.a(X.f31512a, cls);
        if (constructorA == null) {
            return this.f31508b.b(cls, dVar);
        }
        return (!zIsAssignableFrom || application == null) ? X.b(cls, constructorA, U.a(dVar)) : X.b(cls, constructorA, application, U.a(dVar));
    }

    @Override // androidx.lifecycle.e0.c
    public final b0 c(p445vi.d modelClass, p374s3.d dVar) {
        kotlin.jvm.internal.l.g(modelClass, "modelClass");
        return b(p287ni.a.h(modelClass), dVar);
    }

    @Override // androidx.lifecycle.e0.e
    public final void d(b0 b0Var) {
        AbstractC2922u abstractC2922u = this.f31510d;
        if (abstractC2922u != null) {
            p218k5.c cVar = this.f31511e;
            kotlin.jvm.internal.l.d(cVar);
            r.a(b0Var, cVar, abstractC2922u);
        }
    }

    public final b0 e(Class cls, String str) {
        SavedStateHandle savedStateHandle;
        AbstractC2922u abstractC2922u = this.f31510d;
        if (abstractC2922u == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
        Application application = this.f31507a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? X.a(X.f31513b, cls) : X.a(X.f31512a, cls);
        if (constructorA == null) {
            if (application != null) {
                return this.f31508b.a(cls);
            }
            if (e0.d.f31555a == null) {
                e0.d.f31555a = new e0.d();
            }
            kotlin.jvm.internal.l.d(e0.d.f31555a);
            return Mf.e.e(cls);
        }
        p218k5.c cVar = this.f31511e;
        kotlin.jvm.internal.l.d(cVar);
        Bundle bundleA = cVar.a(str);
        if (bundleA == null) {
            bundleA = this.f31509c;
        }
        if (bundleA == null) {
            savedStateHandle = new SavedStateHandle();
        } else {
            ClassLoader classLoader = SavedStateHandle.class.getClassLoader();
            kotlin.jvm.internal.l.d(classLoader);
            bundleA.setClassLoader(classLoader);
            savedStateHandle = new SavedStateHandle(p218k5.b.e(bundleA));
        }
        T t9 = new T(savedStateHandle, str);
        t9.a(abstractC2922u, cVar);
        AbstractC2922u.b bVarB = abstractC2922u.b();
        if (bVarB == AbstractC2922u.b.INITIALIZED || bVarB.a(AbstractC2922u.b.STARTED)) {
            cVar.d();
        } else {
            abstractC2922u.a(new C2920s(abstractC2922u, cVar));
        }
        b0 b0VarB = (!zIsAssignableFrom || application == null) ? X.b(cls, constructorA, savedStateHandle) : X.b(cls, constructorA, application, savedStateHandle);
        b0VarB.addCloseable("androidx.lifecycle.savedstate.vm.tag", t9);
        return b0VarB;
    }

    @SuppressLint({"LambdaLast"})
    public W(Application application, p218k5.e eVar, Bundle bundle) {
        e0.a aVar;
        this.f31511e = eVar.getSavedStateRegistry();
        this.f31510d = eVar.getLifecycle();
        this.f31509c = bundle;
        this.f31507a = application;
        if (application != null) {
            if (e0.a.f31552c == null) {
                e0.a.f31552c = new e0.a(application);
            }
            aVar = e0.a.f31552c;
            kotlin.jvm.internal.l.d(aVar);
        } else {
            aVar = new e0.a();
        }
        this.f31508b = aVar;
    }
}
