package p196J4;

import android.os.RemoteException;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p226Kd.C3288c;
import p286Nd.C3982l;
import p328Pd.InterfaceC4612b;
import p434Uf.AbstractC6765E;
import p829q8.AbstractC22672ua;
import p987z3.BinderC25730i;
import p987z3.C25744w;

/* JADX INFO: renamed from: J4.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2574H implements C2694e1.c, InterfaceC4612b.a, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8207a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8208b;

    public /* synthetic */ C2574H(Object obj, Object obj2) {
        this.f8207a = obj;
        this.f8208b = obj2;
    }

    @Override // p328Pd.InterfaceC4612b.a
    /* JADX INFO: renamed from: d */
    public Object mo4207d() {
        C3982l c3982l = (C3982l) this.f8207a;
        c3982l.getClass();
        for (Map.Entry entry : ((HashMap) this.f8208b).entrySet()) {
            c3982l.f13586i.mo6806h(((Integer) entry.getValue()).intValue(), C3288c.a.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        C2694e1 c2694e1 = (C2694e1) this.f8207a;
        c2694e1.getClass();
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        int i11 = 0;
        while (true) {
            List list = (List) this.f8208b;
            if (i11 >= list.size()) {
                interfaceC2770r.mo4398I1(c2694e1.f8594c, i10, new BinderC25730i(aVar.m9128g()), true);
                return;
            } else {
                aVar.m9111c(((C25744w) list.get(i11)).m32162d(c2694e1.m4354x0(), true));
                i11++;
            }
        }
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22672ua abstractC22672ua = viewDataBinding instanceof AbstractC22672ua ? (AbstractC22672ua) viewDataBinding : null;
        if (abstractC22672ua != null) {
            boolean zM26521c = C19981l.m26521c((Boolean) this.f8207a, Boolean.TRUE);
            View view = abstractC22672ua.f31017d;
            if (!zM26521c) {
                view.setTag(R.id.media_entity_id, null);
                return;
            }
            view.setTag(R.id.media_entity_id, "seeAll" + ((MediaEntity) this.f8208b).getId());
        }
    }
}
