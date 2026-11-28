package p402T4;

import bi.AbstractC10064c;
import java.util.ArrayList;
import p195J3.C2495e;

/* JADX INFO: renamed from: T4.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6283B<T> extends AbstractC10064c<T> {

    /* JADX INFO: renamed from: a */
    public final int f21105a;

    /* JADX INFO: renamed from: b */
    public final int f21106b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f21107c;

    public C6283B(ArrayList arrayList, int i10, int i11) {
        this.f21105a = i10;
        this.f21106b = i11;
        this.f21107c = arrayList;
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f21107c.size() + this.f21105a + this.f21106b;
    }

    @Override // java.util.List
    public final T get(int i10) {
        int i11 = this.f21105a;
        if (i10 >= 0 && i10 < i11) {
            return null;
        }
        ArrayList arrayList = this.f21107c;
        if (i10 < arrayList.size() + i11 && i11 <= i10) {
            return (T) arrayList.get(i10 - i11);
        }
        int size = arrayList.size() + i11;
        if (i10 < mo822d() && size <= i10) {
            return null;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Illegal attempt to access index ", " in ItemSnapshotList of size ");
        sbM3981c.append(mo822d());
        throw new IndexOutOfBoundsException(sbM3981c.toString());
    }
}
