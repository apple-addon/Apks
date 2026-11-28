package R0;

import U5.G;
import kotlin.jvm.internal.n;
import p233l0.g1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends n implements p308oi.l<d, k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f16305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g1 f16306b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(G g10, g1 g1Var) {
        super(1);
        this.f16305a = g10;
        this.f16306b = g1Var;
    }

    @Override // p308oi.l
    public final k invoke(d dVar) {
        if (((Boolean) this.f16305a.invoke(dVar)).booleanValue()) {
            return this.f16306b;
        }
        return null;
    }
}
