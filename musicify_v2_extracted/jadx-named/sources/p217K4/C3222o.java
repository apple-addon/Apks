package p217K4;

import android.os.Bundle;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: K4.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3222o extends AbstractServiceC3214g.g<List<C3211d.h>> {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractServiceC3214g.h f10738f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Bundle f10739g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractServiceC3214g.e f10740h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3222o(AbstractServiceC3214g.e eVar, String str, AbstractServiceC3214g.h hVar, Bundle bundle) {
        super(str);
        this.f10740h = eVar;
        this.f10738f = hVar;
        this.f10739g = bundle;
    }

    @Override // p217K4.AbstractServiceC3214g.g
    /* JADX INFO: renamed from: a */
    public final void mo5072a() {
        this.f10738f.f10723a.detach();
    }

    @Override // p217K4.AbstractServiceC3214g.g
    /* JADX INFO: renamed from: d */
    public final void mo5071d(List<C3211d.h> list) {
        List<C3211d.h> listM5069a = list;
        AbstractServiceC3214g.h hVar = this.f10738f;
        if (listM5069a == null) {
            hVar.m5077a(null);
            return;
        }
        if ((this.f10722e & 1) != 0) {
            AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
            listM5069a = AbstractServiceC3214g.m5069a(listM5069a, this.f10739g);
        }
        ArrayList arrayList = new ArrayList(listM5069a == null ? 0 : listM5069a.size());
        if (listM5069a != null) {
            for (C3211d.h hVar2 : listM5069a) {
                Parcel parcelObtain = Parcel.obtain();
                hVar2.writeToParcel(parcelObtain, 0);
                arrayList.add(parcelObtain);
            }
        }
        hVar.m5077a(arrayList);
    }
}
