package p368Rb;

import com.apple.android.music.library3.C12947Q0;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import kotlin.Unit;
import mc.C20618O;
import p355Qj.InterfaceC4893u0;
import p712ja.C19374E0;
import p712ja.C19388L0;
import p803oi.InterfaceC21222a;
import p920w0.C24058b4;
import p920w0.C24066c4;
import p920w0.C24202u1;
import p920w0.C24207v;
import p984z0.C25551T;

/* JADX INFO: renamed from: Rb.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5067m implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17221a;

    public /* synthetic */ C5067m(int i10) {
        this.f17221a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f17221a) {
            case 0:
                C5068n.m7361a("LocalAppleTypography");
                throw null;
            case 1:
                return Unit.f64582a;
            case 2:
                return PageViewResult.UserCancelled.INSTANCE;
            case 3:
                C19388L0 c19388l0 = C19388L0.f62081a;
                C19374E0 c19374e0M25696a = C19388L0.m25696a();
                Boolean bool = Boolean.FALSE;
                return C12947Q0.m16667E(c19374e0M25696a.m25678c(C19388L0.f62084d, bool), C19388L0.f62082b, InterfaceC4893u0.a.f16418a, bool);
            case 4:
                C20618O.f66915a.getClass();
                C20618O.m27181j();
                return Unit.f64582a;
            case 5:
                C25551T c25551t = C24207v.f81678a;
                return C24202u1.f81609a;
            default:
                return new C24066c4(C24058b4.f80744a, C24058b4.f80745b, C24058b4.f80746c, C24058b4.f80747d, C24058b4.f80749f, C24058b4.f80748e, C24058b4.f80750g, C24058b4.f80751h);
        }
    }
}
