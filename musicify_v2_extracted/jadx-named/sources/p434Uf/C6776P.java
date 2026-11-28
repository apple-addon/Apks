package p434Uf;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Uf.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6776P extends AbstractC6837z0<Object> {

    /* JADX INFO: renamed from: a */
    public boolean f23004a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23005b;

    public C6776P(Object obj) {
        this.f23005b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f23004a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f23004a) {
            throw new NoSuchElementException();
        }
        this.f23004a = true;
        return this.f23005b;
    }
}
