package p196J4;

import android.os.Bundle;
import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C15603v1;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;

/* JADX INFO: renamed from: J4.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2634T0 implements C2694e1.c, InterfaceC10427i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8365a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8366b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8367c;

    public /* synthetic */ C2634T0(Object obj, Object obj2, Object obj3) {
        this.f8365a = obj;
        this.f8366b = obj2;
        this.f8367c = obj3;
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        C2694e1 c2694e1 = (C2694e1) this.f8365a;
        c2694e1.getClass();
        interfaceC2770r.mo4401K1(c2694e1.f8594c, i10, ((C2775r4) this.f8366b).m4614b(), (Bundle) this.f8367c, false);
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        ListenNowEpoxyController.m16787x62a5b017((MediaEntity) this.f8365a, (ListenNowEpoxyController) this.f8366b, (Recommendation) this.f8367c, (C15603v1) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
