package bi;

import java.util.RandomAccess;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: bi.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10074m extends AbstractC10064c<Integer> implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int[] f36812a;

    public C10074m(int[] iArr) {
        this.f36812a = iArr;
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            return C10075n.m14353M(((Number) obj).intValue(), this.f36812a);
        }
        return false;
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f36812a.length;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(this.f36812a[i10]);
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final int indexOf(Object obj) {
        if (obj instanceof Integer) {
            return C10075n.m14364X(((Number) obj).intValue(), this.f36812a);
        }
        return -1;
    }

    @Override // bi.AbstractC10062a, java.util.Collection
    public final boolean isEmpty() {
        return this.f36812a.length == 0;
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Number) obj).intValue();
        int[] iArr = this.f36812a;
        C19981l.m26525g(iArr, "<this>");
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
