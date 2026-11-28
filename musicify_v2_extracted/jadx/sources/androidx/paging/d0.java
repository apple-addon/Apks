package androidx.paging;

import J3.C1366x;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<b0.b.C0388b<Key, Value>> f32706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f32707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T4.b0 f32708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32709d;

    public d0(List<b0.b.C0388b<Key, Value>> list, Integer num, T4.b0 b0Var, int i10) {
        this.f32706a = list;
        this.f32707b = num;
        this.f32708c = b0Var;
        this.f32709d = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return kotlin.jvm.internal.l.c(this.f32706a, d0Var.f32706a) && kotlin.jvm.internal.l.c(this.f32707b, d0Var.f32707b) && kotlin.jvm.internal.l.c(this.f32708c, d0Var.f32708c) && this.f32709d == d0Var.f32709d;
    }

    public final int hashCode() {
        int iHashCode = this.f32706a.hashCode();
        Integer num = this.f32707b;
        return Integer.hashCode(this.f32709d) + this.f32708c.hashCode() + iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PagingState(pages=");
        sb2.append(this.f32706a);
        sb2.append(", anchorPosition=");
        sb2.append(this.f32707b);
        sb2.append(", config=");
        sb2.append(this.f32708c);
        sb2.append(", leadingPlaceholderCount=");
        return C1366x.d(sb2, this.f32709d, ')');
    }
}
