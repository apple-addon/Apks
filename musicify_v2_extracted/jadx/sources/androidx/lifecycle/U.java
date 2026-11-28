package androidx.lifecycle;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f31500a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f31501b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f31502c = new d();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements e0.c {
        @Override // androidx.lifecycle.e0.c
        public final b0 c(p445vi.d modelClass, p374s3.d dVar) {
            kotlin.jvm.internal.l.g(modelClass, "modelClass");
            return new SavedStateHandlesVM();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements s3.a.b<p218k5.e> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements s3.a.b<g0> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements s3.a.b<Bundle> {
    }

    public static final SavedStateHandle a(p374s3.a aVar) {
        SavedStateHandle savedStateHandle;
        kotlin.jvm.internal.l.g(aVar, "<this>");
        p218k5.e eVar = (p218k5.e) aVar.a(f31500a);
        if (eVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        g0 g0Var = (g0) aVar.a(f31501b);
        if (g0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f31502c);
        String str = (String) aVar.a(e0.f31550b);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        k5.c.b bVarB = eVar.getSavedStateRegistry().b();
        Bundle bundle2 = null;
        V v9 = bVarB instanceof V ? (V) bVarB : null;
        if (v9 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        SavedStateHandlesVM savedStateHandlesVMC = c(g0Var);
        SavedStateHandle savedStateHandle2 = savedStateHandlesVMC.getHandles().get(str);
        if (savedStateHandle2 != null) {
            return savedStateHandle2;
        }
        v9.b();
        Bundle bundle3 = v9.f31505c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                v9.f31505c = null;
            }
            bundle2 = bundle4;
        }
        if (bundle2 != null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            savedStateHandle = new SavedStateHandle();
        } else {
            ClassLoader classLoader = SavedStateHandle.class.getClassLoader();
            kotlin.jvm.internal.l.d(classLoader);
            bundle.setClassLoader(classLoader);
            savedStateHandle = new SavedStateHandle(p218k5.b.e(bundle));
        }
        savedStateHandlesVMC.getHandles().put(str, savedStateHandle);
        return savedStateHandle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends p218k5.e & g0> void b(T t9) {
        kotlin.jvm.internal.l.g(t9, "<this>");
        AbstractC2922u.b bVarB = t9.getLifecycle().b();
        if (bVarB != AbstractC2922u.b.INITIALIZED && bVarB != AbstractC2922u.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t9.getSavedStateRegistry().b() == null) {
            V v9 = new V(t9.getSavedStateRegistry(), t9);
            t9.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", v9);
            t9.getLifecycle().a(new S(v9));
        }
    }

    public static final SavedStateHandlesVM c(g0 g0Var) {
        kotlin.jvm.internal.l.g(g0Var, "<this>");
        e0 e0VarA = e0.b.a(g0Var, new a(), 4);
        return (SavedStateHandlesVM) e0VarA.f31551a.a("androidx.lifecycle.internal.SavedStateHandlesVM", kotlin.jvm.internal.G.f62970a.b(SavedStateHandlesVM.class));
    }
}
