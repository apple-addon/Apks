package p022B0;

import java.util.List;
import p025B3.C0230b;
import p195J3.C2519q;

/* JADX INFO: renamed from: B0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0213d {
    /* JADX INFO: renamed from: a */
    public static final void m415a(int i10, List list) {
        int size = list.size();
        if (i10 < 0 || i10 >= size) {
            m417c(i10, size);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m416b(int i10, int i11, List list) {
        if (i10 > i11) {
            m420f(i10, i11);
        }
        if (i10 < 0) {
            m418d(i10);
        }
        if (i11 > list.size()) {
            m419e(i11, list.size());
        }
    }

    /* JADX INFO: renamed from: c */
    private static final void m417c(int i10, int i11) {
        throw new IndexOutOfBoundsException(C0230b.m479a("Index ", i10, " is out of bounds. The list has ", i11, " elements."));
    }

    /* JADX INFO: renamed from: d */
    private static final void m418d(int i10) {
        throw new IndexOutOfBoundsException(C2519q.m4021d(i10, "fromIndex (", ") is less than 0."));
    }

    /* JADX INFO: renamed from: e */
    private static final void m419e(int i10, int i11) {
        throw new IndexOutOfBoundsException("toIndex (" + i10 + ") is more than than the list size (" + i11 + ')');
    }

    /* JADX INFO: renamed from: f */
    private static final void m420f(int i10, int i11) {
        throw new IllegalArgumentException(C0230b.m479a("Indices are out of order. fromIndex (", i10, ") is greater than toIndex (", i11, ")."));
    }
}
