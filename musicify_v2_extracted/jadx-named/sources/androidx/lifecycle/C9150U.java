package androidx.lifecycle;

import android.os.Bundle;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p728k5.C19676b;
import p728k5.C19677c;
import p728k5.InterfaceC19679e;
import p843r2.C22902c;
import p865s3.AbstractC23015a;
import p865s3.C23018d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: androidx.lifecycle.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9150U {

    /* JADX INFO: renamed from: a */
    public static final b f31965a = new b();

    /* JADX INFO: renamed from: b */
    public static final c f31966b = new c();

    /* JADX INFO: renamed from: c */
    public static final d f31967c = new d();

    /* JADX INFO: renamed from: androidx.lifecycle.U$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements C9165e0.c {
        @Override // androidx.lifecycle.C9165e0.c
        /* JADX INFO: renamed from: c */
        public final AbstractC9159b0 mo12800c(InterfaceC23815d modelClass, C23018d c23018d) {
            C19981l.m26525g(modelClass, "modelClass");
            return new SavedStateHandlesVM();
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.U$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements AbstractC23015a.b<InterfaceC19679e> {
    }

    /* JADX INFO: renamed from: androidx.lifecycle.U$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements AbstractC23015a.b<InterfaceC9169g0> {
    }

    /* JADX INFO: renamed from: androidx.lifecycle.U$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements AbstractC23015a.b<Bundle> {
    }

    /* JADX INFO: renamed from: a */
    public static final SavedStateHandle m12797a(AbstractC23015a abstractC23015a) {
        SavedStateHandle savedStateHandle;
        C19981l.m26525g(abstractC23015a, "<this>");
        InterfaceC19679e interfaceC19679e = (InterfaceC19679e) abstractC23015a.mo29348a(f31965a);
        if (interfaceC19679e == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) abstractC23015a.mo29348a(f31966b);
        if (interfaceC9169g0 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) abstractC23015a.mo29348a(f31967c);
        String str = (String) abstractC23015a.mo29348a(C9165e0.f32015b);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        C19677c.b bVarM26259b = interfaceC19679e.getSavedStateRegistry().m26259b();
        Bundle bundle2 = null;
        C9151V c9151v = bVarM26259b instanceof C9151V ? (C9151V) bVarM26259b : null;
        if (c9151v == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        SavedStateHandlesVM savedStateHandlesVMM12799c = m12799c(interfaceC9169g0);
        SavedStateHandle savedStateHandle2 = savedStateHandlesVMM12799c.getHandles().get(str);
        if (savedStateHandle2 != null) {
            return savedStateHandle2;
        }
        c9151v.m12801b();
        Bundle bundle3 = c9151v.f31970c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                c9151v.f31970c = null;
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
            C19981l.m26522d(classLoader);
            bundle.setClassLoader(classLoader);
            savedStateHandle = new SavedStateHandle(C19676b.m26257e(bundle));
        }
        savedStateHandlesVMM12799c.getHandles().put(str, savedStateHandle);
        return savedStateHandle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final <T extends InterfaceC19679e & InterfaceC9169g0> void m12798b(T t9) {
        C19981l.m26525g(t9, "<this>");
        AbstractC9187u.b bVarMo12770b = t9.getLifecycle().mo12770b();
        if (bVarMo12770b != AbstractC9187u.b.INITIALIZED && bVarMo12770b != AbstractC9187u.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t9.getSavedStateRegistry().m26259b() == null) {
            C9151V c9151v = new C9151V(t9.getSavedStateRegistry(), t9);
            t9.getSavedStateRegistry().m26260c("androidx.lifecycle.internal.SavedStateHandlesProvider", c9151v);
            t9.getLifecycle().mo12769a(new C9148S(c9151v));
        }
    }

    /* JADX INFO: renamed from: c */
    public static final SavedStateHandlesVM m12799c(InterfaceC9169g0 interfaceC9169g0) {
        C19981l.m26525g(interfaceC9169g0, "<this>");
        C9165e0 c9165e0M12815a = C9165e0.b.m12815a(interfaceC9169g0, new a(), 4);
        return (SavedStateHandlesVM) c9165e0M12815a.f32016a.m29701a("androidx.lifecycle.internal.SavedStateHandlesVM", C19965G.f64588a.mo26494b(SavedStateHandlesVM.class));
    }
}
