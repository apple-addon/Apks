package J4;

import android.os.RemoteException;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p338q8.AbstractC6147ua;
import p509z3.BinderC7046i;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements C1391e1.c, Pd.b.a, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8115b;

    public /* synthetic */ H(Object obj, Object obj2) {
        this.f8114a = obj;
        this.f8115b = obj2;
    }

    @Override // Pd.b.a
    public Object d() {
        Nd.l lVar = (Nd.l) this.f8114a;
        lVar.getClass();
        for (Map.Entry entry : ((HashMap) this.f8115b).entrySet()) {
            lVar.f13416i.h(((Integer) entry.getValue()).intValue(), Kd.c.a.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        C1391e1 c1391e1 = (C1391e1) this.f8114a;
        c1391e1.getClass();
        Uf.E.b bVar = Uf.E.f22670b;
        Uf.E.a aVar = new Uf.E.a();
        int i11 = 0;
        while (true) {
            List list = (List) this.f8115b;
            if (i11 >= list.size()) {
                rVar.I1(c1391e1.f8499c, i10, new BinderC7046i(aVar.g()), true);
                return;
            } else {
                aVar.c(((C7059w) list.get(i11)).d(c1391e1.x0(), true));
                i11++;
            }
        }
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC6147ua abstractC6147ua = viewDataBinding instanceof AbstractC6147ua ? (AbstractC6147ua) viewDataBinding : null;
        if (abstractC6147ua != null) {
            boolean zC = kotlin.jvm.internal.l.c((Boolean) this.f8114a, Boolean.TRUE);
            View view = abstractC6147ua.f30564d;
            if (!zC) {
                view.setTag(R.id.media_entity_id, null);
                return;
            }
            view.setTag(R.id.media_entity_id, "seeAll" + ((MediaEntity) this.f8115b).getId());
        }
    }
}
