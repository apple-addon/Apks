package p482xh;

import Nj.C1699g;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends n implements q<Integer, Object, Boolean, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<Integer, Y<Object>> f83940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q<Object> f83941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.G f83942c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Nj.G g10, l lVar, Q q2) {
        super(3);
        this.f83940a = lVar;
        this.f83941b = q2;
        this.f83942c = g10;
    }

    @Override // p308oi.q
    public final Unit invoke(Integer num, Object targetValue, Boolean bool) {
        int iIntValue = num.intValue();
        boolean zBooleanValue = bool.booleanValue();
        kotlin.jvm.internal.l.g(targetValue, "targetValue");
        Y<Object> newAnchors = this.f83940a.invoke(Integer.valueOf(iIntValue));
        Q<Object> q2 = this.f83941b;
        if (zBooleanValue) {
            C6870o<Object> c6870o = q2.f83967a;
            kotlin.jvm.internal.l.g(c6870o, "<this>");
            Nj.G g10 = this.f83942c;
            kotlin.jvm.internal.l.g(newAnchors, "newAnchors");
            if (!kotlin.jvm.internal.l.c(c6870o.e(), newAnchors)) {
                c6870o.f84077m.setValue(newAnchors);
                C1699g.c(g10, null, null, new C6859d(c6870o, targetValue, null), 3);
            }
        } else {
            q2.f83967a.j(newAnchors, targetValue);
        }
        return Unit.f62964a;
    }
}
