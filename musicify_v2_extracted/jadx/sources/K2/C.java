package K2;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends kotlin.jvm.internal.n implements p308oi.a<l0<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f9899a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(C1585m<Object> c1585m) {
        super(0);
        this.f9899a = c1585m;
    }

    @Override // p308oi.a
    public final l0<Object> invoke() throws IOException {
        P p8 = this.f9899a.f10047a;
        File canonicalFile = p8.f9944c.invoke().getCanonicalFile();
        synchronized (P.f9941e) {
            String path = canonicalFile.getAbsolutePath();
            LinkedHashSet linkedHashSet = P.f9940d;
            if (linkedHashSet.contains(path)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            kotlin.jvm.internal.l.f(path, "path");
            linkedHashSet.add(path);
        }
        return new T(canonicalFile, p8.f9942a, p8.f9943b.invoke(canonicalFile), new O(canonicalFile, 0));
    }
}
