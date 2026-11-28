package p206Je;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Je.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2909t extends AbstractC2913x {

    /* JADX INFO: renamed from: b */
    public static final Object f9480b = new Object();

    /* JADX INFO: renamed from: a */
    public Object f9481a;

    public C2909t(Object obj) {
        this.f9481a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9481a != f9480b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f9481a;
        Object obj2 = f9480b;
        if (obj == obj2) {
            throw new NoSuchElementException();
        }
        this.f9481a = obj2;
        return obj;
    }
}
