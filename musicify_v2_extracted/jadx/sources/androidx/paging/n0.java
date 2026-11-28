package androidx.paging;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n0<Object> f32825e = new n0<>(0, p042bi.x.f36258a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f32826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<T> f32827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Integer> f32829d;

    /* JADX WARN: Multi-variable type inference failed */
    public n0(int[] originalPageOffsets, List<? extends T> data, int i10, List<Integer> list) {
        kotlin.jvm.internal.l.g(originalPageOffsets, "originalPageOffsets");
        kotlin.jvm.internal.l.g(data, "data");
        this.f32826a = originalPageOffsets;
        this.f32827b = data;
        this.f32828c = i10;
        this.f32829d = list;
        if (originalPageOffsets.length == 0) {
            throw new IllegalArgumentException("originalPageOffsets cannot be empty when constructing TransformablePage");
        }
        if (list == null || list.size() == data.size()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("If originalIndices (size = ");
        kotlin.jvm.internal.l.d(list);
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
        if (obj == null || n0.class != obj.getClass()) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Arrays.equals(this.f32826a, n0Var.f32826a) && kotlin.jvm.internal.l.c(this.f32827b, n0Var.f32827b) && this.f32828c == n0Var.f32828c && kotlin.jvm.internal.l.c(this.f32829d, n0Var.f32829d);
    }

    public final int hashCode() {
        int iD = (F9.i.d(Arrays.hashCode(this.f32826a) * 31, 31, this.f32827b) + this.f32828c) * 31;
        List<Integer> list = this.f32829d;
        return iD + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "TransformablePage(originalPageOffsets=" + Arrays.toString(this.f32826a) + ", data=" + this.f32827b + ", hintOriginalPageOffset=" + this.f32828c + ", hintOriginalIndices=" + this.f32829d + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n0(int i10, List<? extends T> data) {
        this(new int[]{i10}, data, i10, null);
        kotlin.jvm.internal.l.g(data, "data");
    }
}
