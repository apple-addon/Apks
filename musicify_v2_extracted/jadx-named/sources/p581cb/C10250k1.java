package p581cb;

import android.graphics.drawable.Icon;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction;
import kotlin.Unit;
import p355Qj.InterfaceC4871j0;
import p648g0.C18592B;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p930wa.C24637v;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10250k1 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37622a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f37623b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f37624c;

    public /* synthetic */ C10250k1(int i10, int i11, Object obj, Object obj2) {
        this.f37622a = i11;
        this.f37623b = obj;
        this.f37624c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37622a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                C10253l1.m14739c((String) this.f37623b, (String) this.f37624c, (InterfaceC25604n) obj, iM16738m);
                return Unit.f64582a;
            case 1:
                return PlayStoreBuyAction.Companion.makeFactory$lambda$1((AMSKit) this.f37623b, (InterfaceC4871j0) this.f37624c, (AMSAnyMap) obj, (WebClientContext) obj2);
            case 2:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(49);
                ((C18592B) this.f37623b).m24727b((Icon) this.f37624c, (InterfaceC25604n) obj, iM16738m2);
                return Unit.f64582a;
            default:
                ((Integer) obj2).getClass();
                int iM16738m3 = C13017o.m16738m(7);
                C24637v.m30677f((MusicSummaries) this.f37623b, (InterfaceC21233l) this.f37624c, (InterfaceC25604n) obj, iM16738m3);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C10250k1(AMSKit aMSKit, InterfaceC4871j0 interfaceC4871j0) {
        this.f37622a = 1;
        this.f37623b = aMSKit;
        this.f37624c = interfaceC4871j0;
    }
}
