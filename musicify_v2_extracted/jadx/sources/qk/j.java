package qk;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f.c f74576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f74577f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, f.c cVar, v vVar) {
        super(str, true);
        this.f74576e = cVar;
        this.f74577f = vVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, qk.v] */
    @Override // mk.a
    public final long a() {
        long jA;
        int i10;
        r[] rVarArr;
        f.c cVar = this.f74576e;
        v vVar = this.f74577f;
        cVar.getClass();
        F f10 = new F();
        f fVar = f.this;
        synchronized (fVar.f74538Y) {
            synchronized (fVar) {
                try {
                    v vVar2 = fVar.f74532Q;
                    ?? vVar3 = new v();
                    vVar3.b(vVar2);
                    vVar3.b(vVar);
                    f10.f62969a = vVar3;
                    jA = ((long) vVar3.a()) - ((long) vVar2.a());
                    rVarArr = (jA == 0 || fVar.f74542b.isEmpty()) ? null : (r[]) fVar.f74542b.values().toArray(new r[0]);
                    v vVar4 = (v) f10.f62969a;
                    kotlin.jvm.internal.l.g(vVar4, "<set-?>");
                    fVar.f74532Q = vVar4;
                    fVar.f74550k.c(new g(fVar.f74543c + " onSettings", fVar, f10), 0L);
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            try {
                fVar.f74538Y.a((v) f10.f62969a);
            } catch (IOException e10) {
                fVar.b(e10);
            }
            Unit unit2 = Unit.f62964a;
        }
        if (rVarArr == null) {
            return -1L;
        }
        for (r rVar : rVarArr) {
            synchronized (rVar) {
                rVar.f74614f += jA;
                if (jA > 0) {
                    rVar.notifyAll();
                }
                Unit unit3 = Unit.f62964a;
            }
        }
        return -1L;
    }
}
