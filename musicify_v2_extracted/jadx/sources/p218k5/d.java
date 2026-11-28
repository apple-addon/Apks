package p218k5;

import android.os.Bundle;
import androidx.lifecycle.AbstractC2922u;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p256m5.b;
import p352r2.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f61876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f61877b;

    public d(b bVar) {
        this.f61876a = bVar;
        this.f61877b = new c(bVar);
    }

    public final void a(Bundle bundle) {
        b bVar = this.f61876a;
        if (!bVar.f65101e) {
            bVar.a();
        }
        e eVar = bVar.f65097a;
        if (eVar.getLifecycle().b().a(AbstractC2922u.b.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + eVar.getLifecycle().b()).toString());
        }
        if (bVar.f65103g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleB = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleB = b.b("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
        bVar.f65102f = bundleB;
        bVar.f65103g = true;
    }

    public final void b(Bundle bundle) {
        b bVar = this.f61876a;
        Bundle bundleA = c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle2 = bVar.f65102f;
        if (bundle2 != null) {
            bundleA.putAll(bundle2);
        }
        synchronized (bVar.f65099c) {
            try {
                for (Map.Entry entry : bVar.f65100d.entrySet()) {
                    f.b(bundleA, (String) entry.getKey(), ((c.b) entry.getValue()).a());
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bundleA.isEmpty()) {
            return;
        }
        f.b(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleA);
    }
}
