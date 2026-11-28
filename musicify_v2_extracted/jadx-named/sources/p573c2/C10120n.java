package p573c2;

import java.util.ArrayList;
import p439V1.C7021c;

/* JADX INFO: renamed from: c2.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C10120n extends C10111e {

    /* JADX INFO: renamed from: v0 */
    public ArrayList<C10111e> f37125v0 = new ArrayList<>();

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: H */
    public void mo14522H() {
        this.f37125v0.clear();
        super.mo14522H();
    }

    @Override // p573c2.C10111e
    /* JADX INFO: renamed from: K */
    public final void mo14525K(C7021c c7021c) {
        super.mo14525K(c7021c);
        int size = this.f37125v0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f37125v0.get(i10).mo14525K(c7021c);
        }
    }

    /* JADX INFO: renamed from: Z */
    public void mo14557Z() {
        ArrayList<C10111e> arrayList = this.f37125v0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C10111e c10111e = this.f37125v0.get(i10);
            if (c10111e instanceof C10120n) {
                ((C10120n) c10111e).mo14557Z();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14580a(C10111e c10111e) {
        this.f37125v0.add(c10111e);
        C10111e c10111e2 = c10111e.f36988W;
        if (c10111e2 != null) {
            ((C10120n) c10111e2).f37125v0.remove(c10111e);
            c10111e.mo14522H();
        }
        c10111e.f36988W = this;
    }
}
