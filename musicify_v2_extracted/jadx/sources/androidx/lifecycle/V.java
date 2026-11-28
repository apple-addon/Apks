package androidx.lifecycle;

import F7.C1127f;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V implements k5.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p218k5.c f31503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f31505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p020ai.t f31506d;

    public V(p218k5.c savedStateRegistry, g0 viewModelStoreOwner) {
        kotlin.jvm.internal.l.g(savedStateRegistry, "savedStateRegistry");
        kotlin.jvm.internal.l.g(viewModelStoreOwner, "viewModelStoreOwner");
        this.f31503a = savedStateRegistry;
        this.f31506d = p020ai.l.b(new C1127f(viewModelStoreOwner, 3));
    }

    @Override // k5.c.b
    public final Bundle a() {
        Bundle bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.f31505c;
        if (bundle != null) {
            bundleA.putAll(bundle);
        }
        for (Map.Entry<String, SavedStateHandle> entry : ((SavedStateHandlesVM) this.f31506d.getValue()).getHandles().entrySet()) {
            String key = entry.getKey();
            Bundle bundleA2 = entry.getValue().f31496b.f74677e.a();
            if (!bundleA2.isEmpty()) {
                p218k5.f.b(bundleA, key, bundleA2);
            }
        }
        this.f31504b = false;
        return bundleA;
    }

    public final void b() {
        if (this.f31504b) {
            return;
        }
        Bundle bundleA = this.f31503a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleA2 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.f31505c;
        if (bundle != null) {
            bundleA2.putAll(bundle);
        }
        if (bundleA != null) {
            bundleA2.putAll(bundleA);
        }
        this.f31505c = bundleA2;
        this.f31504b = true;
    }
}
