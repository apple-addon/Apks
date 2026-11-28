package K4;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends g.C0092g<List<C1624d.h>> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g.h f10610f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, g.h hVar) {
        super(str);
        this.f10610f = hVar;
    }

    @Override // K4.g.C0092g
    public final void a() {
        this.f10610f.f10601a.detach();
    }

    @Override // K4.g.C0092g
    public final void d(List<C1624d.h> list) {
        ArrayList arrayList;
        List<C1624d.h> list2 = list;
        if (list2 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(list2.size());
            for (C1624d.h hVar : list2) {
                Parcel parcelObtain = Parcel.obtain();
                hVar.writeToParcel(parcelObtain, 0);
                arrayList2.add(parcelObtain);
            }
            arrayList = arrayList2;
        }
        this.f10610f.a(arrayList);
    }
}
