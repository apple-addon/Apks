package p450w4;

import Z3.F;
import Z3.InterfaceC2808p;
import Z3.M;
import android.util.SparseArray;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements InterfaceC2808p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2808p f80237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n.a f80238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray<q> f80239c = new SparseArray<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f80240d;

    public o(InterfaceC2808p interfaceC2808p, n.a aVar) {
        this.f80237a = interfaceC2808p;
        this.f80238b = aVar;
    }

    @Override // Z3.InterfaceC2808p
    public final void b(F f10) {
        this.f80237a.b(f10);
    }

    @Override // Z3.InterfaceC2808p
    public final void endTracks() {
        this.f80237a.endTracks();
        if (!this.f80240d) {
            return;
        }
        int i10 = 0;
        while (true) {
            SparseArray<q> sparseArray = this.f80239c;
            if (i10 >= sparseArray.size()) {
                return;
            }
            sparseArray.valueAt(i10).f80252i = true;
            i10++;
        }
    }

    @Override // Z3.InterfaceC2808p
    public final M track(int i10, int i11) {
        if (i11 != 3 && i11 != 5) {
            this.f80240d = true;
        }
        InterfaceC2808p interfaceC2808p = this.f80237a;
        if (i11 != 3) {
            return interfaceC2808p.track(i10, i11);
        }
        SparseArray<q> sparseArray = this.f80239c;
        q qVar = sparseArray.get(i10);
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(interfaceC2808p.track(i10, i11), this.f80238b);
        sparseArray.put(i10, qVar2);
        return qVar2;
    }
}
