package p482xh;

import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends n implements l<O1.l, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q<Object> f83951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<Integer, Y<Object>> f83952b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public K(Q<Object> q2, l<? super Integer, ? extends Y<Object>> lVar) {
        super(1);
        this.f83951a = q2;
        this.f83952b = lVar;
    }

    @Override // p308oi.l
    public final Unit invoke(O1.l lVar) {
        int i10 = (int) (lVar.f14406a & 4294967295L);
        Q<Object> q2 = this.f83951a;
        q2.f83972f.f(i10);
        Y<Object> yInvoke = this.f83952b.invoke(Integer.valueOf(i10));
        C6870o<Object> c6870o = q2.f83967a;
        c6870o.j(yInvoke, c6870o.f84073h.getValue());
        return Unit.f62964a;
    }
}
