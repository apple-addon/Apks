package p839qk;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import mk.AbstractC20708a;

/* JADX INFO: renamed from: qk.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22880j extends AbstractC20708a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C22876f.c f76293e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C22892v f76294f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22880j(String str, C22876f.c cVar, C22892v c22892v) {
        super(str, true);
        this.f76293e = cVar;
        this.f76294f = c22892v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, qk.v] */
    @Override // mk.AbstractC20708a
    /* JADX INFO: renamed from: a */
    public final long mo26930a() {
        long jM29220a;
        int i10;
        C22888r[] c22888rArr;
        C22876f.c cVar = this.f76293e;
        C22892v c22892v = this.f76294f;
        cVar.getClass();
        C19964F c19964f = new C19964F();
        C22876f c22876f = C22876f.this;
        synchronized (c22876f.f76254Y) {
            synchronized (c22876f) {
                try {
                    C22892v c22892v2 = c22876f.f76248Q;
                    ?? c22892v3 = new C22892v();
                    c22892v3.m29221b(c22892v2);
                    c22892v3.m29221b(c22892v);
                    c19964f.f64587a = c22892v3;
                    jM29220a = ((long) c22892v3.m29220a()) - ((long) c22892v2.m29220a());
                    c22888rArr = (jM29220a == 0 || c22876f.f76258b.isEmpty()) ? null : (C22888r[]) c22876f.f76258b.values().toArray(new C22888r[0]);
                    C22892v c22892v4 = (C22892v) c19964f.f64587a;
                    C19981l.m26525g(c22892v4, "<set-?>");
                    c22876f.f76248Q = c22892v4;
                    c22876f.f76266k.m27270c(new C22877g(c22876f.f76259c + " onSettings", c22876f, c19964f), 0L);
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            try {
                c22876f.f76254Y.m29212a((C22892v) c19964f.f64587a);
            } catch (IOException e10) {
                c22876f.m29184b(e10);
            }
            Unit unit2 = Unit.f64582a;
        }
        if (c22888rArr == null) {
            return -1L;
        }
        for (C22888r c22888r : c22888rArr) {
            synchronized (c22888r) {
                c22888r.f76331f += jM29220a;
                if (jM29220a > 0) {
                    c22888r.notifyAll();
                }
                Unit unit3 = Unit.f64582a;
            }
        }
        return -1L;
    }
}
