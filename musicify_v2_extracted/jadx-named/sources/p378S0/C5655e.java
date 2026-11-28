package p378S0;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: S0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5655e extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5654d f19161a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5656f f19162b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5655e(C5654d c5654d, C5656f c5656f) {
        super(0);
        this.f19161a = c5654d;
        this.f19162b = c5656f;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        this.f19161a.f19159T.invoke(this.f19162b);
        return Unit.f64582a;
    }
}
