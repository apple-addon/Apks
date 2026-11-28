package p112F3;

import java.util.ArrayList;
import p047C3.C0519d0;

/* JADX INFO: renamed from: F3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1244b implements InterfaceC1248f {

    /* JADX INFO: renamed from: a */
    public final boolean f3736a;

    /* JADX INFO: renamed from: b */
    public final ArrayList<InterfaceC1241C> f3737b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c */
    public int f3738c;

    /* JADX INFO: renamed from: d */
    public C1256n f3739d;

    public AbstractC1244b(boolean z10) {
        this.f3736a = z10;
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: a */
    public final void mo2165a(InterfaceC1241C interfaceC1241C) {
        interfaceC1241C.getClass();
        ArrayList<InterfaceC1241C> arrayList = this.f3737b;
        if (arrayList.contains(interfaceC1241C)) {
            return;
        }
        arrayList.add(interfaceC1241C);
        this.f3738c++;
    }

    /* JADX INFO: renamed from: c */
    public final void m2170c(int i10) {
        C1256n c1256n = this.f3739d;
        int i11 = C0519d0.f1713a;
        for (int i12 = 0; i12 < this.f3738c; i12++) {
            this.f3737b.get(i12).mo2169e(c1256n, this.f3736a, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2171d() {
        C1256n c1256n = this.f3739d;
        int i10 = C0519d0.f1713a;
        for (int i11 = 0; i11 < this.f3738c; i11++) {
            this.f3737b.get(i11).mo2167c(c1256n, this.f3736a);
        }
        this.f3739d = null;
    }

    /* JADX INFO: renamed from: e */
    public final void m2172e(C1256n c1256n) {
        for (int i10 = 0; i10 < this.f3738c; i10++) {
            this.f3737b.get(i10).getClass();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m2173f(C1256n c1256n) {
        this.f3739d = c1256n;
        for (int i10 = 0; i10 < this.f3738c; i10++) {
            this.f3737b.get(i10).mo2168d(c1256n, this.f3736a);
        }
    }
}
