package androidx.mediarouter.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p278N4.AbstractC3828i;
import p278N4.C3820a;
import p278N4.C3832m;

/* JADX INFO: renamed from: androidx.mediarouter.app.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC9263r implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC9262q.h.c f32897a;

    public ViewOnClickListenerC9263r(DialogC9262q.h.c cVar) {
        this.f32897a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogC9262q.h.c cVar = this.f32897a;
        DialogC9262q dialogC9262q = DialogC9262q.this;
        C3832m.g gVar = cVar.f32877z;
        dialogC9262q.f32819f.getClass();
        if (gVar == null) {
            throw new NullPointerException("route must not be null");
        }
        C3832m.m5878b();
        C3820a c3820aM5879c = C3832m.m5879c();
        C3832m.d dVarM5899a = c3820aM5879c.f12874d.m5899a();
        if (dVarM5899a != null) {
            List<C3832m.g> listSingletonList = Collections.singletonList(gVar);
            ArrayList arrayList = new ArrayList();
            for (C3832m.g gVar2 : listSingletonList) {
                AbstractC3828i.b.a aVar = (AbstractC3828i.b.a) dVarM5899a.f12993x.get(gVar2.f13012c);
                if (aVar == null || !aVar.f12969e) {
                    gVar2.toString();
                } else {
                    arrayList.add(gVar2.f13011b);
                }
            }
            if (!arrayList.isEmpty()) {
                if (dVarM5899a.m5904g()) {
                    AbstractC3828i.e eVar = c3820aM5879c.f12875e;
                    if (!(eVar instanceof AbstractC3828i.b)) {
                        throw new IllegalStateException("There is no currently selected dynamic group route.");
                    }
                    ((AbstractC3828i.b) eVar).mo5852o(arrayList);
                } else {
                    if (dVarM5899a.m5893n() && c3820aM5879c.m5822f(dVarM5899a) != null) {
                        throw null;
                    }
                    dVarM5899a.toString();
                }
            }
        }
        cVar.f32873v.setVisibility(4);
        cVar.f32874w.setVisibility(0);
    }
}
