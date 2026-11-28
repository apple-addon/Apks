package p728k5;

import android.os.Bundle;
import androidx.lifecycle.AbstractC9187u;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p761m5.C20577b;
import p843r2.C22902c;

/* JADX INFO: renamed from: k5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19678d {

    /* JADX INFO: renamed from: a */
    public final C20577b f63480a;

    /* JADX INFO: renamed from: b */
    public final C19677c f63481b;

    public C19678d(C20577b c20577b) {
        this.f63480a = c20577b;
        this.f63481b = new C19677c(c20577b);
    }

    /* JADX INFO: renamed from: a */
    public final void m26262a(Bundle bundle) {
        C20577b c20577b = this.f63480a;
        if (!c20577b.f66752e) {
            c20577b.m27123a();
        }
        InterfaceC19679e interfaceC19679e = c20577b.f66748a;
        if (interfaceC19679e.getLifecycle().mo12770b().m12827a(AbstractC9187u.b.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + interfaceC19679e.getLifecycle().mo12770b()).toString());
        }
        if (c20577b.f66754g) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        Bundle bundleM26254b = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleM26254b = C19676b.m26254b("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
        c20577b.f66753f = bundleM26254b;
        c20577b.f66754g = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m26263b(Bundle bundle) {
        C20577b c20577b = this.f63480a;
        Bundle bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle2 = c20577b.f66753f;
        if (bundle2 != null) {
            bundleM29230a.putAll(bundle2);
        }
        synchronized (c20577b.f66750c) {
            try {
                for (Map.Entry entry : c20577b.f66751d.entrySet()) {
                    C19680f.m26265b(bundleM29230a, (String) entry.getKey(), ((C19677c.b) entry.getValue()).mo12148a());
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bundleM29230a.isEmpty()) {
            return;
        }
        C19680f.m26265b(bundle, "androidx.lifecycle.BundlableSavedStateRegistry.key", bundleM29230a);
    }
}
