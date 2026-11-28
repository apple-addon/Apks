package N5;

import Ve.InterfaceC2602e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: renamed from: N5.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1671w implements InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13123b;

    public C1671w(com.android.billingclient.api.d dVar, ArrayList arrayList) {
        this.f13122a = arrayList;
        this.f13123b = dVar;
    }

    public boolean a(U5.r rVar) {
        boolean zContainsKey;
        synchronized (this.f13123b) {
            zContainsKey = ((LinkedHashMap) ((E6.a) this.f13122a).f3198a).containsKey(rVar);
        }
        return zContainsKey;
    }

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k kVar) {
        ((p245le.r) this.f13123b).f64452b.remove((Ve.l) this.f13122a);
    }

    public C1670v c(U5.r id2) {
        C1670v c1670vA;
        kotlin.jvm.internal.l.g(id2, "id");
        synchronized (this.f13123b) {
            c1670vA = ((E6.a) this.f13122a).a(id2);
        }
        return c1670vA;
    }

    public C1670v d(U5.r rVar) {
        C1670v c1670vD;
        synchronized (this.f13123b) {
            c1670vD = ((E6.a) this.f13122a).d(rVar);
        }
        return c1670vD;
    }

    public C1671w(p245le.r rVar, Ve.l lVar) {
        this.f13122a = lVar;
        Objects.requireNonNull(rVar);
        this.f13123b = rVar;
    }

    public C1671w(E6.a aVar) {
        this.f13122a = aVar;
        this.f13123b = new Object();
    }
}
