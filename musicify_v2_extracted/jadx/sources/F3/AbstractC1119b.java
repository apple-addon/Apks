package F3;

import C3.d0;
import java.util.ArrayList;

/* JADX INFO: renamed from: F3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1119b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<C> f3726b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f3728d;

    public AbstractC1119b(boolean z10) {
        this.f3725a = z10;
    }

    @Override // F3.f
    public final void a(C c10) {
        c10.getClass();
        ArrayList<C> arrayList = this.f3726b;
        if (arrayList.contains(c10)) {
            return;
        }
        arrayList.add(c10);
        this.f3727c++;
    }

    public final void c(int i10) {
        n nVar = this.f3728d;
        int i11 = d0.f1720a;
        for (int i12 = 0; i12 < this.f3727c; i12++) {
            this.f3726b.get(i12).e(nVar, this.f3725a, i10);
        }
    }

    public final void d() {
        n nVar = this.f3728d;
        int i10 = d0.f1720a;
        for (int i11 = 0; i11 < this.f3727c; i11++) {
            this.f3726b.get(i11).c(nVar, this.f3725a);
        }
        this.f3728d = null;
    }

    public final void e(n nVar) {
        for (int i10 = 0; i10 < this.f3727c; i10++) {
            this.f3726b.get(i10).getClass();
        }
    }

    public final void f(n nVar) {
        this.f3728d = nVar;
        for (int i10 = 0; i10 < this.f3727c; i10++) {
            this.f3726b.get(i10).d(nVar, this.f3725a);
        }
    }
}
