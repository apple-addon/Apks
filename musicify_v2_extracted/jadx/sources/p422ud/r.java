package p422ud;

import java.io.Serializable;
import p164hd.InterfaceC5015i;
import p164hd.p;
import p303od.a;
import p303od.c;
import p303od.q;
import p342qd.f;
import p342qd.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class r implements c, Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f76816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient InterfaceC5015i.d f76817b;

    public r(q qVar) {
        this.f76816a = qVar == null ? q.f67390k : qVar;
    }

    @Override // p303od.c
    public final InterfaceC5015i.d b(f<?> fVar, Class<?> cls) {
        InterfaceC5015i.d dVar = this.f76817b;
        if (dVar != null) {
            return dVar;
        }
        InterfaceC5015i.d dVarD = fVar.d(cls);
        a aVarC = fVar.c();
        g gVarA = a();
        InterfaceC5015i.d dVarH = gVarA != null ? aVarC.h(gVarA) : null;
        if (dVarD != null) {
            if (dVarH != null) {
                dVarD = dVarD.d(dVarH);
            }
            dVarH = dVarD;
        } else if (dVarH == null) {
            dVarH = c.f67366J;
        }
        this.f76817b = dVarH;
        return dVarH;
    }

    @Override // p303od.c
    public final p.b c(f<?> fVar, Class<?> cls) {
        a aVarC = fVar.c();
        g gVarA = a();
        if (gVarA == null) {
            g gVar = (g) fVar;
            gVar.h(cls).getClass();
            p.b bVar = gVar.f74290h.f74276a;
            if (bVar == null) {
                return null;
            }
            return bVar;
        }
        g gVar2 = (g) fVar;
        gVar2.h(gVarA.T0()).getClass();
        gVar2.h(cls).getClass();
        p.b bVar2 = gVar2.f74290h.f74276a;
        if (bVar2 == null) {
            bVar2 = null;
        }
        p.b bVar3 = bVar2 != null ? bVar2 : null;
        p.b bVarY = aVarC.y(gVarA);
        return bVar3 == null ? bVarY : bVar3.a(bVarY);
    }

    public r(p478xd.c cVar) {
        this.f76816a = cVar.f76816a;
        this.f76817b = cVar.f76817b;
    }
}
