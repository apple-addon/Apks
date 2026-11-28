package mh;

import java.util.Iterator;

/* JADX INFO: renamed from: mh.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C20701t implements InterfaceC20661B {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20702u f67257a;

    public /* synthetic */ C20701t(C20702u c20702u) {
        this.f67257a = c20702u;
    }

    @Override // mh.InterfaceC20661B
    public final void invoke() {
        Iterator it = this.f67257a.f67258L.f67214e.iterator();
        while (it.hasNext()) {
            ((InterfaceC20661B) it.next()).invoke();
        }
    }
}
