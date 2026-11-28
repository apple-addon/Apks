package Pf;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Of.g f15438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f15439c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p pVar, Ve.l lVar, Of.g gVar) {
        super(lVar);
        this.f15439c = pVar;
        this.f15438b = gVar;
    }

    @Override // Pf.h
    public final void a() {
        p pVar = this.f15439c;
        e eVar = pVar.f15457m;
        ArrayList<h> arrayList = pVar.f15449d;
        Of.g gVar = this.f15438b;
        g gVar2 = pVar.f15447b;
        if (eVar != null || pVar.f15452g) {
            if (!pVar.f15452g) {
                gVar.run();
                return;
            } else {
                gVar2.a("Waiting to bind to the service.", new Object[0]);
                arrayList.add(gVar);
                return;
            }
        }
        gVar2.a("Initiate binding to the service.", new Object[0]);
        arrayList.add(gVar);
        o oVar = new o(pVar);
        pVar.l = oVar;
        pVar.f15452g = true;
        if (pVar.f15446a.bindService(pVar.f15453h, oVar, 1)) {
            return;
        }
        gVar2.a("Failed to bind to the service.", new Object[0]);
        pVar.f15452g = false;
        for (h hVar : arrayList) {
            q qVar = new q("Failed to bind to the service.");
            Ve.l lVar = hVar.f15436a;
            if (lVar != null) {
                lVar.c(qVar);
            }
        }
        arrayList.clear();
    }
}
