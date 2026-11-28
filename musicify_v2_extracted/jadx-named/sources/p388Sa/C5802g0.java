package p388Sa;

import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;

/* JADX INFO: renamed from: Sa.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5802g0 {

    /* JADX INFO: renamed from: a */
    public final boolean f19538a;

    /* JADX INFO: renamed from: b */
    public final List<C5798e0> f19539b;

    /* JADX INFO: renamed from: c */
    public final C5796d0 f19540c;

    /* JADX WARN: Multi-variable type inference failed */
    public C5802g0() {
        this((ArrayList) null, (C5796d0) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5802g0)) {
            return false;
        }
        C5802g0 c5802g0 = (C5802g0) obj;
        return this.f19538a == c5802g0.f19538a && C19981l.m26521c(this.f19539b, c5802g0.f19539b) && C19981l.m26521c(this.f19540c, c5802g0.f19540c);
    }

    public final int hashCode() {
        int iM2293d = C1363i.m2293d(Boolean.hashCode(this.f19538a) * 31, 31, this.f19539b);
        C5796d0 c5796d0 = this.f19540c;
        return iM2293d + (c5796d0 == null ? 0 : c5796d0.hashCode());
    }

    public final String toString() {
        return "SubscriptionScreenState(isLoading=" + this.f19538a + ", subscriptions=" + this.f19539b + ", details=" + this.f19540c + ")";
    }

    public C5802g0(boolean z10, List<C5798e0> subscriptions, C5796d0 c5796d0) {
        C19981l.m26525g(subscriptions, "subscriptions");
        this.f19538a = z10;
        this.f19539b = subscriptions;
        this.f19540c = c5796d0;
    }

    public /* synthetic */ C5802g0(ArrayList arrayList, C5796d0 c5796d0, int i10) {
        this((i10 & 1) != 0, (List<C5798e0>) ((i10 & 2) != 0 ? C10085x.f36819a : arrayList), (i10 & 4) != 0 ? null : c5796d0);
    }
}
