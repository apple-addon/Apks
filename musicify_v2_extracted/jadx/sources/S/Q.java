package S;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.commerce.fragments.WelcomeUpsellFragment;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p251m0.C5429i;
import p252m1.InterfaceC5436b0;
import p291o1.C5567i;
import p312p1.C5675o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18653b;

    public /* synthetic */ Q(Object obj, int i10) {
        this.f18652a = i10;
        this.f18653b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f18653b;
        switch (this.f18652a) {
            case 0:
                B0.c cVar = (B0.c) obj2;
                Object[] objArr = cVar.f755a;
                int i10 = cVar.f757c;
                for (int i11 = 0; i11 < i10; i11++) {
                    ((InterfaceC5436b0) objArr[i11]).n();
                }
                return Unit.f62964a;
            case 1:
                BagConfig storeConfig = (BagConfig) obj;
                kotlin.jvm.internal.l.g(storeConfig, "storeConfig");
                WelcomeUpsellFragment welcomeUpsellFragment = (WelcomeUpsellFragment) obj2;
                String str = welcomeUpsellFragment.f40184H;
                welcomeUpsellFragment.o1();
                return Unit.f62964a;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                int i12 = ReportConcernFragment.f42932c;
                return ((Map.Entry) ((List) obj2).get(iIntValue)).getKey();
            case 3:
                ViewDataBinding splitIntoCharacters = (ViewDataBinding) obj;
                kotlin.jvm.internal.l.g(splitIntoCharacters, "$this$splitIntoCharacters");
                ((com.apple.android.music.player.A) obj2).getClass();
                return com.apple.android.music.player.A.w0(splitIntoCharacters);
            case 4:
                return UIKitNavigationBarKt.NavigationBarContent_ikp_DcA$lambda$10$lambda$3$lambda$2((p308oi.l) obj2, (O1.l) obj);
            case 5:
                O1.h hVar = (O1.h) obj;
                C5429i c5429i = (C5429i) obj2;
                O1.c cVar2 = (O1.c) C5567i.a(c5429i, C5675o0.f67966h);
                int iX0 = cVar2.x0(O1.h.c(hVar.f14399a));
                c5429i.f64708W.setValue(new O1.l((((long) cVar2.x0(O1.h.b(hVar.f14399a))) & 4294967295L) | (((long) iX0) << 32)));
                return Unit.f62964a;
            default:
                p477xc.d dVar = (p477xc.d) obj2;
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                try {
                    dVar.f83757d = Integer.parseInt(it);
                    break;
                } catch (Exception e10) {
                    e10.getMessage();
                    dVar.g(p458wc.b.EnumC0873b.INITIALIZED);
                }
                return Unit.f62964a;
        }
    }
}
