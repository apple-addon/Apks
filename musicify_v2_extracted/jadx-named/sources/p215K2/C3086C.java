package p215K2;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: K2.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3086C extends AbstractC19983n implements InterfaceC21222a<InterfaceC3132l0<Object>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3133m<Object> f10011a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3086C(C3133m<Object> c3133m) {
        super(0);
        this.f10011a = c3133m;
    }

    @Override // p803oi.InterfaceC21222a
    public final InterfaceC3132l0<Object> invoke() throws IOException {
        C3099P c3099p = this.f10011a.f10159a;
        File canonicalFile = c3099p.f10056c.invoke().getCanonicalFile();
        synchronized (C3099P.f10053e) {
            String path = canonicalFile.getAbsolutePath();
            LinkedHashSet linkedHashSet = C3099P.f10052d;
            if (linkedHashSet.contains(path)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            C19981l.m26524f(path, "path");
            linkedHashSet.add(path);
        }
        return new C3102T(canonicalFile, c3099p.f10054a, c3099p.f10055b.invoke(canonicalFile), new C3098O(canonicalFile, 0));
    }
}
