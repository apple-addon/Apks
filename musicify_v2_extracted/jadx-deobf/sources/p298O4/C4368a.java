package p298O4;

import android.content.Context;
import android.content.ContextWrapper;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.mediaservices.amskit.accounts.AccountProvider;
import com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderImpl;
import com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0973h;
import p127Fi.C1443i;
import p170I.C2137p;
import p343Q7.C4746e;
import p419U0.C6543c;
import p803oi.InterfaceC21233l;
import p807p0.C21335g0;
import p868s6.C23063g;
import p985z1.C25664W;

/* JADX INFO: renamed from: O4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4368a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14895a;

    public /* synthetic */ C4368a(int i10) {
        this.f14895a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f14895a) {
            case 0:
                Context it = (Context) obj;
                C19981l.m26525g(it, "it");
                if (it instanceof ContextWrapper) {
                    return ((ContextWrapper) it).getBaseContext();
                }
                return null;
            case 1:
                C21335g0 c21335g0 = (C21335g0) obj;
                String str = c21335g0.f69313g.f88265b;
                long j10 = c21335g0.f69312f;
                int i10 = C25664W.f88246c;
                int iM2487g = C1443i.m2487g((int) (j10 & 4294967295L), str);
                if (iM2487g != -1) {
                    return new C0973h(0, iM2487g - ((int) (4294967295L & c21335g0.f69312f)));
                }
                return null;
            case 2:
                return MLIViewModel.postBannerAction$lambda$0((C4746e) obj);
            case 3:
                return Unit.f64582a;
            case 4:
                return AccountProvider.getCookieProvider$lambda$0((HTTPCookieProviderImpl) obj);
            case 5:
                return GooglePurchaseTask.showInAppMessages$lambda$17((C23063g.a) obj);
            default:
                C2137p c2137p = (C2137p) obj;
                float f10 = c2137p.f6879a;
                return new C6543c((((long) Float.floatToRawIntBits(c2137p.f6880b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
        }
    }
}
