package J4;

import android.os.Bundle;
import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T0 implements C1391e1.c, com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8274c;

    public /* synthetic */ T0(Object obj, Object obj2, Object obj3) {
        this.f8272a = obj;
        this.f8273b = obj2;
        this.f8274c = obj3;
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        C1391e1 c1391e1 = (C1391e1) this.f8272a;
        c1391e1.getClass();
        rVar.K1(c1391e1.f8499c, i10, ((r4) this.f8273b).b(), (Bundle) this.f8274c, false);
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        ListenNowEpoxyController.buildCircleCoverShelf$lambda$87$lambda$84$lambda$83$lambda$82$lambda$81((MediaEntity) this.f8272a, (ListenNowEpoxyController) this.f8273b, (Recommendation) this.f8274c, (com.apple.android.music.v1) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
