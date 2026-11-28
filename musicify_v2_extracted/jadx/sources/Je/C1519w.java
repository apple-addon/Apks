package Je;

import java.util.Iterator;

/* JADX INFO: renamed from: Je.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1519w extends AbstractC1515s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f9380d;

    public C1519w(Object obj) {
        this.f9380d = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f9380d.equals(obj);
    }

    @Override // Je.AbstractC1511n
    public final void d(Object[] objArr) {
        objArr[0] = this.f9380d;
    }

    @Override // Je.AbstractC1511n
    /* JADX INFO: renamed from: g */
    public final AbstractC1520x iterator() {
        return new C1516t(this.f9380d);
    }

    @Override // Je.AbstractC1515s, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f9380d.hashCode();
    }

    @Override // Je.AbstractC1511n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C1516t(this.f9380d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return F9.j.c("[", this.f9380d.toString(), "]");
    }
}
