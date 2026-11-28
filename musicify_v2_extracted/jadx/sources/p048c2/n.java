package p048c2;

import V1.c;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class n extends e {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ArrayList<e> f36557v0 = new ArrayList<>();

    @Override // p048c2.e
    public void H() {
        this.f36557v0.clear();
        super.H();
    }

    @Override // p048c2.e
    public final void K(c cVar) {
        super.K(cVar);
        int size = this.f36557v0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f36557v0.get(i10).K(cVar);
        }
    }

    public void Z() {
        ArrayList<e> arrayList = this.f36557v0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = this.f36557v0.get(i10);
            if (eVar instanceof n) {
                ((n) eVar).Z();
            }
        }
    }

    public final void a(e eVar) {
        this.f36557v0.add(eVar);
        e eVar2 = eVar.f36423W;
        if (eVar2 != null) {
            ((n) eVar2).f36557v0.remove(eVar);
            eVar.H();
        }
        eVar.f36423W = this;
    }
}
