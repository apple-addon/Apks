package androidx.paging;

import bi.C10085x;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;

/* JADX INFO: renamed from: androidx.paging.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9333n0<T> {

    /* JADX INFO: renamed from: e */
    public static final C9333n0<Object> f33325e = new C9333n0<>(0, C10085x.f36819a);

    /* JADX INFO: renamed from: a */
    public final int[] f33326a;

    /* JADX INFO: renamed from: b */
    public final List<T> f33327b;

    /* JADX INFO: renamed from: c */
    public final int f33328c;

    /* JADX INFO: renamed from: d */
    public final List<Integer> f33329d;

    /* JADX WARN: Multi-variable type inference failed */
    public C9333n0(int[] originalPageOffsets, List<? extends T> data, int i10, List<Integer> list) {
        C19981l.m26525g(originalPageOffsets, "originalPageOffsets");
        C19981l.m26525g(data, "data");
        this.f33326a = originalPageOffsets;
        this.f33327b = data;
        this.f33328c = i10;
        this.f33329d = list;
        if (originalPageOffsets.length == 0) {
            throw new IllegalArgumentException("originalPageOffsets cannot be empty when constructing TransformablePage");
        }
        if (list == null || list.size() == data.size()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("If originalIndices (size = ");
        C19981l.m26522d(list);
        sb2.append(list.size());
        sb2.append(") is provided, it must be same length as data (size = ");
        sb2.append(data.size());
        sb2.append(')');
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9333n0.class != obj.getClass()) {
            return false;
        }
        C9333n0 c9333n0 = (C9333n0) obj;
        return Arrays.equals(this.f33326a, c9333n0.f33326a) && C19981l.m26521c(this.f33327b, c9333n0.f33327b) && this.f33328c == c9333n0.f33328c && C19981l.m26521c(this.f33329d, c9333n0.f33329d);
    }

    public final int hashCode() {
        int iM2293d = (C1363i.m2293d(Arrays.hashCode(this.f33326a) * 31, 31, this.f33327b) + this.f33328c) * 31;
        List<Integer> list = this.f33329d;
        return iM2293d + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "TransformablePage(originalPageOffsets=" + Arrays.toString(this.f33326a) + ", data=" + this.f33327b + ", hintOriginalPageOffset=" + this.f33328c + ", hintOriginalIndices=" + this.f33329d + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9333n0(int i10, List<? extends T> data) {
        this(new int[]{i10}, data, i10, null);
        C19981l.m26525g(data, "data");
    }
}
