package R4;

import O4.C1808s;
import android.os.Bundle;
import java.util.Arrays;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f16864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f16865d;

    public d(C1808s c1808s, int i10) {
        this.f16862a = c1808s.f14725f;
        this.f16863b = i10;
        c cVar = c1808s.f14727h;
        this.f16864c = cVar.a();
        Bundle bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
        this.f16865d = bundleA;
        cVar.f16856h.b(bundleA);
    }

    public d(Bundle state) {
        kotlin.jvm.internal.l.g(state, "state");
        String string = state.getString("nav-entry-state:id");
        if (string != null) {
            this.f16862a = string;
            this.f16863b = p218k5.b.a("nav-entry-state:destination-id", state);
            this.f16864c = p218k5.b.b("nav-entry-state:args", state);
            this.f16865d = p218k5.b.b("nav-entry-state:saved-state", state);
            return;
        }
        B3.h.n("nav-entry-state:id");
        throw null;
    }
}
