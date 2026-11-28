package p206Je;

import java.util.Iterator;
import p118F9.C1364j;

/* JADX INFO: renamed from: Je.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2912w extends AbstractC2908s {

    /* JADX INFO: renamed from: d */
    public final transient Object f9492d;

    public C2912w(Object obj) {
        this.f9492d = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f9492d.equals(obj);
    }

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: d */
    public final void mo4736d(Object[] objArr) {
        objArr[0] = this.f9492d;
    }

    @Override // p206Je.AbstractC2903n
    /* JADX INFO: renamed from: g */
    public final AbstractC2913x iterator() {
        return new C2909t(this.f9492d);
    }

    @Override // p206Je.AbstractC2908s, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f9492d.hashCode();
    }

    @Override // p206Je.AbstractC2903n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C2909t(this.f9492d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return C1364j.m2297c("[", this.f9492d.toString(), "]");
    }
}
