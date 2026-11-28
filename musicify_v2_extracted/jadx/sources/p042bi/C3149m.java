package p042bi;

import java.util.RandomAccess;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: bi.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3149m extends AbstractC3139c<Integer> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int[] f36251a;

    public C3149m(int[] iArr) {
        this.f36251a = iArr;
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            return n.M(((Number) obj).intValue(), this.f36251a);
        }
        return false;
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f36251a.length;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(this.f36251a[i10]);
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            return n.X(((Number) obj).intValue(), this.f36251a);
        }
        return -1;
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection
    public final boolean isEmpty() {
        return this.f36251a.length == 0;
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f36251a;
        l.g(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i10 = length - 1;
                if (iIntValue == iArr[length]) {
                    return length;
                }
                if (i10 >= 0) {
                    length = i10;
                }
            }
        }
        return -1;
    }
}
