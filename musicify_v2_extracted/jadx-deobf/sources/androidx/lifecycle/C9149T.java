package androidx.lifecycle;

import kotlin.jvm.internal.C19981l;
import p728k5.C19677c;

/* JADX INFO: renamed from: androidx.lifecycle.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9149T implements InterfaceC9129A, AutoCloseable {

    /* JADX INFO: renamed from: a */
    public final String f31962a;

    /* JADX INFO: renamed from: b */
    public final SavedStateHandle f31963b;

    /* JADX INFO: renamed from: c */
    public boolean f31964c;

    public C9149T(SavedStateHandle savedStateHandle, String str) {
        this.f31962a = str;
        this.f31963b = savedStateHandle;
    }

    /* JADX INFO: renamed from: a */
    public final void m12793a(AbstractC9187u lifecycle, C19677c registry) {
        C19981l.m26525g(registry, "registry");
        C19981l.m26525g(lifecycle, "lifecycle");
        if (this.f31964c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f31964c = true;
        lifecycle.mo12769a(this);
        registry.m26260c(this.f31962a, this.f31963b.f31961b.f76395e);
    }

    @Override // androidx.lifecycle.InterfaceC9129A
    /* JADX INFO: renamed from: i */
    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
        if (aVar == AbstractC9187u.a.ON_DESTROY) {
            this.f31964c = false;
            interfaceC9131C.getLifecycle().mo12772d(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
