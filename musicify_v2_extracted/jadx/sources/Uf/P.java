package Uf;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends z0<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22713b;

    public P(Object obj) {
        this.f22713b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f22712a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f22712a) {
            throw new NoSuchElementException();
        }
        this.f22712a = true;
        return this.f22713b;
    }
}
