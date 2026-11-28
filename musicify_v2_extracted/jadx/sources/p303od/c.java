package p303od;

import java.io.Serializable;
import p164hd.InterfaceC5015i;
import p164hd.p;
import p342qd.f;
import p422ud.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface c {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final InterfaceC5015i.d f67366J = new InterfaceC5015i.d();

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements c, Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f67367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f67368b;

        public a(g gVar, g gVar2, q qVar) {
            this.f67367a = gVar;
            this.f67368b = gVar2;
        }

        @Override // p303od.c
        public final g a() {
            return this.f67368b;
        }

        @Override // p303od.c
        public final InterfaceC5015i.d b(f<?> fVar, Class<?> cls) {
            InterfaceC5015i.d dVarH;
            InterfaceC5015i.d dVarD = fVar.d(cls);
            p303od.a aVarC = fVar.c();
            g gVar = this.f67368b;
            return (gVar == null || (dVarH = aVarC.h(gVar)) == null) ? dVarD : dVarD.d(dVarH);
        }

        @Override // p303od.c
        public final p.b c(f<?> fVar, Class<?> cls) {
            p.b bVarY;
            p342qd.g gVar = (p342qd.g) fVar;
            gVar.h(this.f67367a.f67370b).getClass();
            gVar.h(cls).getClass();
            p.b bVar = gVar.f74290h.f74276a;
            if (bVar == null) {
                bVar = null;
            }
            p.b bVar2 = bVar != null ? bVar : null;
            p303od.a aVarC = fVar.c();
            g gVar2 = this.f67368b;
            return (gVar2 == null || (bVarY = aVarC.y(gVar2)) == null) ? bVar2 : bVar2.a(bVarY);
        }
    }

    static {
        p.b bVar = p.b.f59216e;
    }

    g a();

    InterfaceC5015i.d b(f<?> fVar, Class<?> cls);

    p.b c(f<?> fVar, Class<?> cls);
}
