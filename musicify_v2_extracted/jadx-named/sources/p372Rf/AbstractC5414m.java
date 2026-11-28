package p372Rf;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: Rf.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5414m extends AbstractC5410i implements Set {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f18518c = 0;

    /* JADX INFO: renamed from: b */
    public transient AbstractC5413l f18519b;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5414m) {
            ((AbstractC5414m) obj).mo8044q();
            if (obj.hashCode() != 0) {
                return false;
            }
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return size() == set.size() && containsAll(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public abstract C5411j iterator();

    /* JADX INFO: renamed from: q */
    public void mo8044q() {
        throw null;
    }
}
