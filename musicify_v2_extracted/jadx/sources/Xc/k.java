package Xc;

import J3.C1340h;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<p015ad.d> f26303a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f26304b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26305c;

    public final boolean a(p015ad.d dVar) {
        boolean z10 = true;
        if (dVar == null) {
            return true;
        }
        boolean zRemove = this.f26303a.remove(dVar);
        if (!this.f26304b.remove(dVar) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            dVar.clear();
        }
        return z10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{numRequests=");
        sb2.append(this.f26303a.size());
        sb2.append(", isPaused=");
        return C1340h.b(sb2, this.f26305c, "}");
    }
}
