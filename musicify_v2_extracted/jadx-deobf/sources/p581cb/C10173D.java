package p581cb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.model.SocialProfileStatus;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p438V0.C7017y;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import sc.C23184y;

/* JADX INFO: renamed from: cb.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10173D implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37256a = 2;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f37257b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f37258c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f37259d;

    public /* synthetic */ C10173D(int i10, C7017y c7017y, InterfaceC4280i interfaceC4280i, int i11) {
        this.f37258c = i10;
        this.f37259d = c7017y;
        this.f37257b = interfaceC4280i;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f37256a) {
            case 0:
                num.intValue();
                C10189L.m14708c((SocialProfileStatus) this.f37259d, (InterfaceC21222a) this.f37257b, interfaceC25604n, C13017o.m16738m(this.f37258c | 1));
                break;
            case 1:
                num.getClass();
                C10276w0.m14753c(C13017o.m16738m(this.f37258c | 1), (InterfaceC4280i) this.f37259d, (InterfaceC21222a) this.f37257b, interfaceC25604n);
                break;
            default:
                num.getClass();
                int iM16738m = C13017o.m16738m(7);
                C23184y.m29481e(this.f37258c, (C7017y) this.f37259d, (InterfaceC4280i) this.f37257b, interfaceC25604n, iM16738m);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C10173D(SocialProfileStatus socialProfileStatus, InterfaceC21222a interfaceC21222a, int i10) {
        this.f37259d = socialProfileStatus;
        this.f37257b = interfaceC21222a;
        this.f37258c = i10;
    }

    public /* synthetic */ C10173D(InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, int i10) {
        this.f37257b = interfaceC21222a;
        this.f37259d = interfaceC4280i;
        this.f37258c = i10;
    }
}
