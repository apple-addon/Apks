package androidx.car.app;

import Nj.C1699g;
import Nj.H;
import Nj.J0;
import Nj.Y;
import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p224kb.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements p152h.b, b0, p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f29879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29880b;

    public /* synthetic */ m(Object obj, Object obj2) {
        this.f29879a = obj;
        this.f29880b = obj2;
    }

    @Override // p152h.b
    public void c(Object obj) {
        IOnRequestPermissionsListener iOnRequestPermissionsListener = (IOnRequestPermissionsListener) this.f29880b;
        int i10 = CarAppPermissionActivity.f29863W;
        CarAppPermissionActivity carAppPermissionActivity = (CarAppPermissionActivity) this.f29879a;
        carAppPermissionActivity.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Boolean bool = (Boolean) entry.getValue();
            if (bool == null || !bool.booleanValue()) {
                arrayList2.add((String) entry.getKey());
            } else {
                arrayList.add((String) entry.getKey());
            }
        }
        try {
            iOnRequestPermissionsListener.onRequestPermissionsResult((String[]) arrayList.toArray(new String[0]), (String[]) arrayList2.toArray(new String[0]));
        } catch (RemoteException unused) {
        }
        carAppPermissionActivity.finish();
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        SearchResultsEpoxyController.buildModels$lambda$18$lambda$9((MediaEntity) this.f29879a, (SearchResultsEpoxyController) this.f29880b, (Fa.g) abstractC3245w, (Fa.c) obj, i10);
    }

    @Override // p522zh.p
    public void subscribe(p522zh.n nVar) {
        Xj.c cVar = Y.f13596a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        final J0 j0C = C1699g.c(H.a(Xj.b.f26480b), null, null, new J((String) this.f29879a, (HashMap) this.f29880b, c0120a, null), 3);
        c0120a.b(new Dh.d() { // from class: kb.F
            @Override // Dh.d
            public final void cancel() {
                j0C.a(null);
            }
        });
    }
}
