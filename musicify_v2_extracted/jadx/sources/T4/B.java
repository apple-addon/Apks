package T4;

import J3.C1334e;
import java.util.ArrayList;
import p042bi.AbstractC3139c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B<T> extends AbstractC3139c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f20844c;

    public B(ArrayList arrayList, int i10, int i11) {
        this.f20842a = i10;
        this.f20843b = i11;
        this.f20844c = arrayList;
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f20844c.size() + this.f20842a + this.f20843b;
    }

    @Override // java.util.List
    public final T get(int i10) {
        int i11 = this.f20842a;
        if (i10 >= 0 && i10 < i11) {
            return null;
        }
        ArrayList arrayList = this.f20844c;
        if (i10 < arrayList.size() + i11 && i11 <= i10) {
            return (T) arrayList.get(i10 - i11);
        }
        int size = arrayList.size() + i11;
        if (i10 < d() && size <= i10) {
            return null;
        }
        StringBuilder sbC = C1334e.c(i10, "Illegal attempt to access index ", " in ItemSnapshotList of size ");
        sbC.append(d());
        throw new IndexOutOfBoundsException(sbC.toString());
    }
}
