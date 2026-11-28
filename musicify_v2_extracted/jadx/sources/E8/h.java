package E8;

import Qj.y0;
import Qj.z0;
import Rf.C2018d;
import T4.C2367q;
import Ve.InterfaceC2602e;
import Ve.k;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements Dh.e, InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3286b;

    public /* synthetic */ h(Object obj, Object obj2) {
        this.f3285a = obj;
        this.f3286b = obj2;
    }

    public synchronized Map a() {
        try {
            if (((Map) this.f3286b) == null) {
                this.f3286b = Collections.unmodifiableMap(new HashMap((HashMap) this.f3285a));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (Map) this.f3286b;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        Throwable throwable = (Throwable) obj;
        l.g(throwable, "throwable");
        p379s8.a aVar = ((e) this.f3285a).f3271d;
        i iVar = new i(A.b.e("DownloadManagerV3", throwable.getMessage()));
        aVar.getClass();
        iVar.getMessage();
        p080dc.c.c(iVar);
        ((e) this.f3285a).f3273f.i(new C8.b((H8.b) this.f3286b));
        e eVar = (e) this.f3285a;
        LinkedHashMap linkedHashMap = eVar.f3278x;
        H8.b bVar = (H8.b) this.f3286b;
        synchronized (linkedHashMap) {
            eVar.f3278x.remove(Long.valueOf(bVar.f6179a));
            Unit unit = Unit.f62964a;
        }
    }

    @Override // Ve.InterfaceC2602e
    public void b(k kVar) {
        C2018d c2018d = (C2018d) this.f3285a;
        Ve.l lVar = (Ve.l) this.f3286b;
        synchronized (c2018d.f18264f) {
            c2018d.f18263e.remove(lVar);
        }
    }

    public void c(Object data) {
        l.g(data, "data");
        y0 y0Var = (y0) this.f3285a;
        Pair pair = new Pair(Integer.valueOf(((Number) ((Pair) y0Var.getValue()).getFirst()).intValue() + 1), data);
        y0Var.getClass();
        y0Var.j(null, pair);
    }

    public h(int i10) {
        y0 y0VarA = z0.a(new Pair(Integer.MIN_VALUE, null));
        this.f3285a = y0VarA;
        this.f3286b = new C2367q(y0VarA, 0);
    }

    public h() {
        this.f3285a = new HashMap();
    }
}
