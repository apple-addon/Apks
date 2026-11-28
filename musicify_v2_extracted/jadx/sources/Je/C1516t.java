package Je;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Je.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1516t extends AbstractC1520x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f9368b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f9369a;

    public C1516t(Object obj) {
        this.f9369a = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9369a != f9368b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f9369a;
        Object obj2 = f9368b;
        if (obj == obj2) {
            throw new NoSuchElementException();
        }
        this.f9369a = obj2;
        return obj;
    }
}
