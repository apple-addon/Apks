package p217K4;

import android.os.Parcel;

/* JADX INFO: renamed from: K4.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3221n extends AbstractServiceC3214g.g<C3211d.h> {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractServiceC3214g.h f10737f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3221n(String str, AbstractServiceC3214g.h hVar) {
        super(str);
        this.f10737f = hVar;
    }

    @Override // p217K4.AbstractServiceC3214g.g
    /* JADX INFO: renamed from: a */
    public final void mo5072a() {
        this.f10737f.f10723a.detach();
    }

    @Override // p217K4.AbstractServiceC3214g.g
    /* JADX INFO: renamed from: d */
    public final void mo5071d(C3211d.h hVar) {
        C3211d.h hVar2 = hVar;
        AbstractServiceC3214g.h hVar3 = this.f10737f;
        if (hVar2 == null) {
            hVar3.m5077a(null);
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        hVar2.writeToParcel(parcelObtain, 0);
        hVar3.m5077a(parcelObtain);
    }
}
