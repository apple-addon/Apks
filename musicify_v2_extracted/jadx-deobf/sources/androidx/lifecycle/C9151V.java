package androidx.lifecycle;

import ai.C8535l;
import ai.C8543t;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p116F7.C1323f;
import p728k5.C19677c;
import p728k5.C19680f;
import p843r2.C22902c;

/* JADX INFO: renamed from: androidx.lifecycle.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9151V implements C19677c.b {

    /* JADX INFO: renamed from: a */
    public final C19677c f31968a;

    /* JADX INFO: renamed from: b */
    public boolean f31969b;

    /* JADX INFO: renamed from: c */
    public Bundle f31970c;

    /* JADX INFO: renamed from: d */
    public final C8543t f31971d;

    public C9151V(C19677c savedStateRegistry, InterfaceC9169g0 viewModelStoreOwner) {
        C19981l.m26525g(savedStateRegistry, "savedStateRegistry");
        C19981l.m26525g(viewModelStoreOwner, "viewModelStoreOwner");
        this.f31968a = savedStateRegistry;
        this.f31971d = C8535l.m11031b(new C1323f(viewModelStoreOwner, 3));
    }

    @Override // p728k5.C19677c.b
    /* JADX INFO: renamed from: a */
    public final Bundle mo12148a() {
        Bundle bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.f31970c;
        if (bundle != null) {
            bundleM29230a.putAll(bundle);
        }
        for (Map.Entry<String, SavedStateHandle> entry : ((SavedStateHandlesVM) this.f31971d.getValue()).getHandles().entrySet()) {
            String key = entry.getKey();
            Bundle bundleMo12148a = entry.getValue().f31961b.f76395e.mo12148a();
            if (!bundleMo12148a.isEmpty()) {
                C19680f.m26265b(bundleM29230a, key, bundleMo12148a);
            }
        }
        this.f31969b = false;
        return bundleM29230a;
    }

    /* JADX INFO: renamed from: b */
    public final void m12801b() {
        if (this.f31969b) {
            return;
        }
        Bundle bundleM26258a = this.f31968a.m26258a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Bundle bundle = this.f31970c;
        if (bundle != null) {
            bundleM29230a.putAll(bundle);
        }
        if (bundleM26258a != null) {
            bundleM29230a.putAll(bundleM26258a);
        }
        this.f31970c = bundleM29230a;
        this.f31969b = true;
    }
}
