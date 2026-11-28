package p217K4;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: K4.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3219l extends AbstractServiceC3214g.g<List<C3211d.h>> {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractServiceC3214g.h f10732f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3219l(String str, AbstractServiceC3214g.h hVar) {
        super(str);
        this.f10732f = hVar;
    }

    @Override // p217K4.AbstractServiceC3214g.g
    /* JADX INFO: renamed from: a */
    public final void mo5072a() {
        this.f10732f.f10723a.detach();
    }

    @Override // p217K4.AbstractServiceC3214g.g
    /* JADX INFO: renamed from: d */
    public final void mo5071d(List<C3211d.h> list) {
        ArrayList arrayList;
        List<C3211d.h> list2 = list;
        if (list2 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(list2.size());
            for (C3211d.h hVar : list2) {
                Parcel parcelObtain = Parcel.obtain();
                hVar.writeToParcel(parcelObtain, 0);
                arrayList2.add(parcelObtain);
            }
            arrayList = arrayList2;
        }
        this.f10732f.m5077a(arrayList);
    }
}
