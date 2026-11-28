package p482xh;

import Nj.G;
import kotlin.jvm.internal.n;
import p308oi.l;
import p506z0.Q;
import p506z0.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends n implements l<S, Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q<Object> f83943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<Integer, Y<Object>> f83944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G f83945c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(G g10, l lVar, Q q2) {
        super(1);
        this.f83943a = q2;
        this.f83944b = lVar;
        this.f83945c = g10;
    }

    @Override // p308oi.l
    public final Q invoke(S s10) {
        S DisposableEffect = s10;
        kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
        G g10 = this.f83945c;
        l<Integer, Y<Object>> lVar = this.f83944b;
        Q<Object> q2 = this.f83943a;
        G g11 = new G(g10, lVar, q2);
        q2.f83970d.add(g11);
        return new F(q2, g11);
    }
}
