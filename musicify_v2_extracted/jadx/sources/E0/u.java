package E0;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class u implements Iterator, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f3044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3046d;

    public u(int i10) {
        Kj.s sVar = Kj.s.f11299e;
        this.f3043a = i10;
        switch (i10) {
            case 1:
                this.f3044b = sVar.f11303d;
                break;
            default:
                this.f3044b = t.f3036e.f3040d;
                break;
        }
    }

    public void a(Object[] objArr, int i10, int i11) {
        this.f3044b = objArr;
        this.f3045c = i10;
        this.f3046d = i11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3043a) {
            case 0:
                return this.f3046d < this.f3045c;
            default:
                return this.f3046d < this.f3045c;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3043a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
