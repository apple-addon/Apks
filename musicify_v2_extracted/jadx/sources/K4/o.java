package K4;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends g.C0092g<List<C1624d.h>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g.h f10616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f10617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g.e f10618h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(g.e eVar, String str, g.h hVar, Bundle bundle) {
        super(str);
        this.f10618h = eVar;
        this.f10616f = hVar;
        this.f10617g = bundle;
    }

    @Override // K4.g.C0092g
    public final void a() {
        this.f10616f.f10601a.detach();
    }

    @Override // K4.g.C0092g
    public final void d(List<C1624d.h> list) {
        List<C1624d.h> listA = list;
        g.h hVar = this.f10616f;
        if (listA == null) {
            hVar.a(null);
            return;
        }
        if ((this.f10600e & 1) != 0) {
            g gVar = g.this;
            listA = g.a(listA, this.f10617g);
        }
        ArrayList arrayList = new ArrayList(listA == null ? 0 : listA.size());
        if (listA != null) {
            for (C1624d.h hVar2 : listA) {
                Parcel parcelObtain = Parcel.obtain();
                hVar2.writeToParcel(parcelObtain, 0);
                arrayList.add(parcelObtain);
            }
        }
        hVar.a(arrayList);
    }
}
