package p581cb;

import com.apple.applemediaservices.onboardingkit.PrivacyLinkKt;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: cb.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10244i1 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37596a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f37597b;

    public /* synthetic */ C10244i1(int i10, InterfaceC21222a interfaceC21222a) {
        this.f37596a = i10;
        this.f37597b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f37596a) {
            case 0:
                this.f37597b.invoke();
                return Unit.f64582a;
            default:
                return PrivacyLinkKt.PrivacyLink$lambda$3$lambda$2(this.f37597b);
        }
    }
}
