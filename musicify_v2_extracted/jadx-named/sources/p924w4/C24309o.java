package p924w4;

import android.util.SparseArray;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;

/* JADX INFO: renamed from: w4.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24309o implements InterfaceC8202p {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8202p f82064a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24308n.a f82065b;

    /* JADX INFO: renamed from: c */
    public final SparseArray<C24311q> f82066c = new SparseArray<>();

    /* JADX INFO: renamed from: d */
    public boolean f82067d;

    public C24309o(InterfaceC8202p interfaceC8202p, InterfaceC24308n.a aVar) {
        this.f82064a = interfaceC8202p;
        this.f82065b = aVar;
    }

    @Override // p521Z3.InterfaceC8202p
    /* JADX INFO: renamed from: b */
    public final void mo5365b(InterfaceC8176F interfaceC8176F) {
        this.f82064a.mo5365b(interfaceC8176F);
    }

    @Override // p521Z3.InterfaceC8202p
    public final void endTracks() {
        this.f82064a.endTracks();
        if (!this.f82067d) {
            return;
        }
        int i10 = 0;
        while (true) {
            SparseArray<C24311q> sparseArray = this.f82066c;
            if (i10 >= sparseArray.size()) {
                return;
            }
            sparseArray.valueAt(i10).f82079i = true;
            i10++;
        }
    }

    @Override // p521Z3.InterfaceC8202p
    public final InterfaceC8183M track(int i10, int i11) {
        if (i11 != 3 && i11 != 5) {
            this.f82067d = true;
        }
        InterfaceC8202p interfaceC8202p = this.f82064a;
        if (i11 != 3) {
            return interfaceC8202p.track(i10, i11);
        }
        SparseArray<C24311q> sparseArray = this.f82066c;
        C24311q c24311q = sparseArray.get(i10);
        if (c24311q != null) {
            return c24311q;
        }
        C24311q c24311q2 = new C24311q(interfaceC8202p.track(i10, i11), this.f82065b);
        sparseArray.put(i10, c24311q2);
        return c24311q2;
    }
}
