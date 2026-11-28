package Sa;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<e0> f19292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f19293c;

    /* JADX WARN: Multi-variable type inference failed */
    public g0() {
        this((ArrayList) null, (d0) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f19291a == g0Var.f19291a && kotlin.jvm.internal.l.c(this.f19292b, g0Var.f19292b) && kotlin.jvm.internal.l.c(this.f19293c, g0Var.f19293c);
    }

    public final int hashCode() {
        int iD = F9.i.d(Boolean.hashCode(this.f19291a) * 31, 31, this.f19292b);
        d0 d0Var = this.f19293c;
        return iD + (d0Var == null ? 0 : d0Var.hashCode());
    }

    public final String toString() {
        return "SubscriptionScreenState(isLoading=" + this.f19291a + ", subscriptions=" + this.f19292b + ", details=" + this.f19293c + ")";
    }

    public g0(boolean z10, List<e0> subscriptions, d0 d0Var) {
        kotlin.jvm.internal.l.g(subscriptions, "subscriptions");
        this.f19291a = z10;
        this.f19292b = subscriptions;
        this.f19293c = d0Var;
    }

    public /* synthetic */ g0(ArrayList arrayList, d0 d0Var, int i10) {
        this((i10 & 1) != 0, (List<e0>) ((i10 & 2) != 0 ? p042bi.x.f36258a : arrayList), (i10 & 4) != 0 ? null : d0Var);
    }
}
