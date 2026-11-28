package p196J4;

import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.music.C10580M;
import com.apple.android.music.R;
import com.apple.android.music.concerts.ConcertHubViewModel;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p000A.C0002c;
import p329Pe.C4617a;
import p343Q7.C4746e;
import p452Ve.InterfaceC7196f;
import p829q8.AbstractC22732y2;
import p987z3.C25704E;

/* JADX INFO: renamed from: J4.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2585J0 implements C2694e1.c, C2572G2.e, InterfaceC10419e0, InterfaceC7196f, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8239a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8240b;

    public /* synthetic */ C2585J0(Object obj, Object obj2) {
        this.f8239a = obj;
        this.f8240b = obj2;
    }

    @Override // p196J4.C2572G2.e
    /* JADX INFO: renamed from: c */
    public void mo2433c(C2767q2.d dVar, int i10) throws RemoteException {
        dVar.mo4297e(i10, (C2775r4) this.f8239a, (Bundle) this.f8240b);
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        C2694e1 c2694e1 = (C2694e1) this.f8239a;
        c2694e1.getClass();
        C25704E c25704e = (C25704E) this.f8240b;
        Bundle bundle = new Bundle();
        bundle.putFloat(C25704E.f88370e, c25704e.f88372a);
        bundle.putFloat(C25704E.f88371f, c25704e.f88373b);
        interfaceC2770r.mo4408O(c2694e1.f8594c, i10, bundle);
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        LibraryMainContentEpoxyController.buildBannerModel$lambda$45$lambda$43((C4746e) this.f8239a, (LibraryMainContentEpoxyController) this.f8240b, (C10580M) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        ConcertHubViewModel.initShowTooltip$lambda$3((ConcertHubViewModel) this.f8239a, (C4617a) this.f8240b, exc);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        AbstractC10432l.a aVar = (AbstractC10432l.a) obj;
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22732y2 abstractC22732y2 = viewDataBinding instanceof AbstractC22732y2 ? (AbstractC22732y2) viewDataBinding : null;
        if (abstractC22732y2 != null) {
            abstractC22732y2.f31017d.setTag(R.id.media_entity_id, C0002c.m10d(((MediaEntity) this.f8239a).getId(), ((MediaEntity) this.f8240b).getId()));
        }
    }
}
