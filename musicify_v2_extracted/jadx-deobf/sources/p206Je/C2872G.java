package p206Je;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Je.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2872G implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f9445a = 0;

    /* JADX INFO: renamed from: b */
    public final int f9446b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC2876K f9447c;

    public C2872G(AbstractC2876K abstractC2876K) {
        this.f9447c = abstractC2876K;
        this.f9446b = abstractC2876K.mo4718f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9445a < this.f9446b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f9445a;
        if (i10 >= this.f9446b) {
            throw new NoSuchElementException();
        }
        this.f9445a = i10 + 1;
        return Byte.valueOf(this.f9447c.mo4717e(i10));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
