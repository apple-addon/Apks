package androidx.paging;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;
import p402T4.C6310b0;

/* JADX INFO: renamed from: androidx.paging.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9313d0<Key, Value> {

    /* JADX INFO: renamed from: a */
    public final List<AbstractC9309b0.b.C26106b<Key, Value>> f33203a;

    /* JADX INFO: renamed from: b */
    public final Integer f33204b;

    /* JADX INFO: renamed from: c */
    public final C6310b0 f33205c;

    /* JADX INFO: renamed from: d */
    public final int f33206d;

    public C9313d0(List<AbstractC9309b0.b.C26106b<Key, Value>> list, Integer num, C6310b0 c6310b0, int i10) {
        this.f33203a = list;
        this.f33204b = num;
        this.f33205c = c6310b0;
        this.f33206d = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9313d0)) {
            return false;
        }
        C9313d0 c9313d0 = (C9313d0) obj;
        return C19981l.m26521c(this.f33203a, c9313d0.f33203a) && C19981l.m26521c(this.f33204b, c9313d0.f33204b) && C19981l.m26521c(this.f33205c, c9313d0.f33205c) && this.f33206d == c9313d0.f33206d;
    }

    public final int hashCode() {
        int iHashCode = this.f33203a.hashCode();
        Integer num = this.f33204b;
        return Integer.hashCode(this.f33206d) + this.f33205c.hashCode() + iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PagingState(pages=");
        sb2.append(this.f33203a);
        sb2.append(", anchorPosition=");
        sb2.append(this.f33204b);
        sb2.append(", config=");
        sb2.append(this.f33205c);
        sb2.append(", leadingPlaceholderCount=");
        return C2533x.m4043d(sb2, this.f33206d, ')');
    }
}
