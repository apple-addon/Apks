package p482xh;

import Nj.C1699g;
import Nj.G;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends n implements l<Float, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f83949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q<Object> f83950b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(G g10, Q<Object> q2) {
        super(1);
        this.f83949a = g10;
        this.f83950b = q2;
    }

    @Override // p308oi.l
    public final Unit invoke(Float f10) {
        C1699g.c(this.f83949a, null, null, new I(this.f83950b, f10.floatValue(), null), 3);
        return Unit.f62964a;
    }
}
