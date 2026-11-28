package p489Xc;

import ad.InterfaceC8484d;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;
import p195J3.C2501h;

/* JADX INFO: renamed from: Xc.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7804k {

    /* JADX INFO: renamed from: a */
    public final Set<InterfaceC8484d> f26656a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    public final HashSet f26657b = new HashSet();

    /* JADX INFO: renamed from: c */
    public boolean f26658c;

    /* JADX INFO: renamed from: a */
    public final boolean m10261a(InterfaceC8484d interfaceC8484d) {
        boolean z10 = true;
        if (interfaceC8484d == null) {
            return true;
        }
        boolean zRemove = this.f26656a.remove(interfaceC8484d);
        if (!this.f26657b.remove(interfaceC8484d) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            interfaceC8484d.clear();
        }
        return z10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{numRequests=");
        sb2.append(this.f26656a.size());
        sb2.append(", isPaused=");
        return C2501h.m3991b(sb2, this.f26658c, "}");
    }
}
