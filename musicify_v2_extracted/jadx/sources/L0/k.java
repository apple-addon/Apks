package L0;

import F.K;
import java.util.List;
import java.util.Map;
import p506z0.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f11335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f11337c;

    public k(l lVar, Object obj, r rVar) {
        this.f11335a = lVar;
        this.f11336b = obj;
        this.f11337c = rVar;
    }

    @Override // p506z0.Q
    public final void dispose() {
        l lVar = this.f11335a;
        K<Object, n> k10 = lVar.f11340b;
        Object obj = this.f11336b;
        n nVarK = k10.k(obj);
        r rVar = this.f11337c;
        if (nVarK == rVar) {
            Map<String, List<Object>> mapC = rVar.c();
            boolean zIsEmpty = mapC.isEmpty();
            Map<Object, Map<String, List<Object>>> map = lVar.f11339a;
            if (zIsEmpty) {
                map.remove(obj);
            } else {
                map.put(obj, mapC);
            }
        }
    }
}
