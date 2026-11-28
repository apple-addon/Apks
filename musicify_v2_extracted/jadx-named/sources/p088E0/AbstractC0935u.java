package p088E0;

import java.util.Iterator;
import p232Kj.C3400s;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: E0.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0935u implements Iterator, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3046a;

    /* JADX INFO: renamed from: b */
    public Object[] f3047b;

    /* JADX INFO: renamed from: c */
    public int f3048c;

    /* JADX INFO: renamed from: d */
    public int f3049d;

    public AbstractC0935u(int i10) {
        C3400s c3400s = C3400s.f11425e;
        this.f3046a = i10;
        switch (i10) {
            case 1:
                this.f3047b = c3400s.f11429d;
                break;
            default:
                this.f3047b = C0934t.f3039e.f3043d;
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1632a(Object[] objArr, int i10, int i11) {
        this.f3047b = objArr;
        this.f3048c = i10;
        this.f3049d = i11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3046a) {
            case 0:
                return this.f3049d < this.f3048c;
            default:
                return this.f3049d < this.f3048c;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3046a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
