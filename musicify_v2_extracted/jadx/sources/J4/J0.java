package J4;

import Pe.C1817a;
import Ve.InterfaceC2603f;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.R;
import com.apple.android.music.concerts.ConcertHubViewModel;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p338q8.AbstractC6207y2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J0 implements C1391e1.c, G2.e, com.airbnb.epoxy.e0, InterfaceC2603f, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8147b;

    public /* synthetic */ J0(Object obj, Object obj2) {
        this.f8146a = obj;
        this.f8147b = obj2;
    }

    @Override // J4.G2.e
    public void c(C1452q2.d dVar, int i10) throws RemoteException {
        dVar.e(i10, (r4) this.f8146a, (Bundle) this.f8147b);
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        C1391e1 c1391e1 = (C1391e1) this.f8146a;
        c1391e1.getClass();
        p509z3.E e10 = (p509z3.E) this.f8147b;
        Bundle bundle = new Bundle();
        bundle.putFloat(p509z3.E.f86452e, e10.f86454a);
        bundle.putFloat(p509z3.E.f86453f, e10.f86455b);
        rVar.O(c1391e1.f8499c, i10, bundle);
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        LibraryMainContentEpoxyController.buildBannerModel$lambda$45$lambda$43((Q7.e) this.f8146a, (LibraryMainContentEpoxyController) this.f8147b, (com.apple.android.music.M) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        ConcertHubViewModel.initShowTooltip$lambda$3((ConcertHubViewModel) this.f8146a, (C1817a) this.f8147b, exc);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        AbstractC3235l.a aVar = (AbstractC3235l.a) obj;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC6207y2 abstractC6207y2 = viewDataBinding instanceof AbstractC6207y2 ? (AbstractC6207y2) viewDataBinding : null;
        if (abstractC6207y2 != null) {
            abstractC6207y2.f30564d.setTag(R.id.media_entity_id, A.c.d(((MediaEntity) this.f8146a).getId(), ((MediaEntity) this.f8147b).getId()));
        }
    }
}
