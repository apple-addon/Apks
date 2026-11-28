package androidx.mediarouter.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q.h.c f32404a;

    public r(q.h.c cVar) {
        this.f32404a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        q.h.c cVar = this.f32404a;
        q qVar = q.this;
        N4.m.g gVar = cVar.f32384z;
        qVar.f32330f.getClass();
        if (gVar == null) {
            throw new NullPointerException("route must not be null");
        }
        N4.m.b();
        N4.a aVarC = N4.m.c();
        N4.m.d dVarA = aVarC.f12720d.a();
        if (dVarA != null) {
            List<N4.m.g> listSingletonList = Collections.singletonList(gVar);
            ArrayList arrayList = new ArrayList();
            for (N4.m.g gVar2 : listSingletonList) {
                N4.i.b.a aVar = (N4.i.b.a) dVarA.f12834x.get(gVar2.f12853c);
                if (aVar == null || !aVar.f12811e) {
                    gVar2.toString();
                } else {
                    arrayList.add(gVar2.f12852b);
                }
            }
            if (!arrayList.isEmpty()) {
                if (dVarA.g()) {
                    N4.i.e eVar = aVarC.f12721e;
                    if (!(eVar instanceof N4.i.b)) {
                        throw new IllegalStateException("There is no currently selected dynamic group route.");
                    }
                    ((N4.i.b) eVar).o(arrayList);
                } else {
                    if (dVarA.n() && aVarC.f(dVarA) != null) {
                        throw null;
                    }
                    dVarA.toString();
                }
            }
        }
        cVar.f32381v.setVisibility(4);
        cVar.w.setVisibility(0);
    }
}
