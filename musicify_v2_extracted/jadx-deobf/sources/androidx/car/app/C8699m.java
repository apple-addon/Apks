package androidx.car.app;

import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p083Dh.InterfaceC0872d;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25930p;
import p119Fa.C1375c;
import p119Fa.C1379g;
import p270Mh.C3747a;
import p292Nj.C4054H;
import p292Nj.C4059J0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p661h.InterfaceC18833b;
import p734kb.C19886J;

/* JADX INFO: renamed from: androidx.car.app.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8699m implements InterfaceC18833b, InterfaceC10411b0, InterfaceC25930p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f30316a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f30317b;

    public /* synthetic */ C8699m(Object obj, Object obj2) {
        this.f30316a = obj;
        this.f30317b = obj2;
    }

    @Override // p661h.InterfaceC18833b
    /* JADX INFO: renamed from: c */
    public void mo1509c(Object obj) {
        IOnRequestPermissionsListener iOnRequestPermissionsListener = (IOnRequestPermissionsListener) this.f30317b;
        int i10 = CarAppPermissionActivity.f30300W;
        CarAppPermissionActivity carAppPermissionActivity = (CarAppPermissionActivity) this.f30316a;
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

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        SearchResultsEpoxyController.buildModels$lambda$18$lambda$9((MediaEntity) this.f30316a, (SearchResultsEpoxyController) this.f30317b, (C1379g) abstractC10469w, (C1375c) obj, i10);
    }

    @Override // p1000zh.InterfaceC25930p
    public void subscribe(InterfaceC25928n interfaceC25928n) {
        C7858c c7858c = C4087Y.f13770a;
        C3747a.a aVar = (C3747a.a) interfaceC25928n;
        final C4059J0 c4059j0M6221c = C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C19886J((String) this.f30316a, (HashMap) this.f30317b, aVar, null), 3);
        aVar.m5759b(new InterfaceC0872d() { // from class: kb.F
            @Override // p083Dh.InterfaceC0872d
            public final void cancel() {
                c4059j0M6221c.mo6132a(null);
            }
        });
    }
}
