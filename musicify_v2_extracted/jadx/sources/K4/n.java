package K4;

import android.os.Parcel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends g.C0092g<C1624d.h> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g.h f10615f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, g.h hVar) {
        super(str);
        this.f10615f = hVar;
    }

    @Override // K4.g.C0092g
    public final void a() {
        this.f10615f.f10601a.detach();
    }

    @Override // K4.g.C0092g
    public final void d(C1624d.h hVar) {
        C1624d.h hVar2 = hVar;
        g.h hVar3 = this.f10615f;
        if (hVar2 == null) {
            hVar3.a(null);
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        hVar2.writeToParcel(parcelObtain, 0);
        hVar3.a(parcelObtain);
    }
}
