package p377S;

import androidx.databinding.ViewDataBinding;
import com.apple.android.music.commerce.fragments.WelcomeUpsellFragment;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.player.C13583A;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p295O1.C4294h;
import p295O1.C4298l;
import p295O1.InterfaceC4289c;
import p756m0.C20440i;
import p757m1.InterfaceC20510b0;
import p786o1.C21004i;
import p803oi.InterfaceC21233l;
import p808p1.C21471o0;
import p932wc.InterfaceC24677b;
import p953xc.C25093d;

/* JADX INFO: renamed from: S.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5553Q implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18893a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18894b;

    public /* synthetic */ C5553Q(Object obj, int i10) {
        this.f18893a = i10;
        this.f18894b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f18894b;
        switch (this.f18893a) {
            case 0:
                C0212c c0212c = (C0212c) obj2;
                Object[] objArr = c0212c.f732a;
                int i10 = c0212c.f734c;
                for (int i11 = 0; i11 < i10; i11++) {
                    ((InterfaceC20510b0) objArr[i11]).mo8766n();
                }
                return Unit.f64582a;
            case 1:
                BagConfig storeConfig = (BagConfig) obj;
                C19981l.m26525g(storeConfig, "storeConfig");
                WelcomeUpsellFragment welcomeUpsellFragment = (WelcomeUpsellFragment) obj2;
                String str = welcomeUpsellFragment.f41366H;
                welcomeUpsellFragment.mo15686o1();
                return Unit.f64582a;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                int i12 = ReportConcernFragment.f44140c;
                return ((Map.Entry) ((List) obj2).get(iIntValue)).getKey();
            case 3:
                ViewDataBinding splitIntoCharacters = (ViewDataBinding) obj;
                C19981l.m26525g(splitIntoCharacters, "$this$splitIntoCharacters");
                ((C13583A) obj2).getClass();
                return C13583A.m17161w0(splitIntoCharacters);
            case 4:
                return UIKitNavigationBarKt.NavigationBarContent_ikp_DcA$lambda$10$lambda$3$lambda$2((InterfaceC21233l) obj2, (C4298l) obj);
            case 5:
                C4294h c4294h = (C4294h) obj;
                C20440i c20440i = (C20440i) obj2;
                InterfaceC4289c interfaceC4289c = (InterfaceC4289c) C21004i.m27763a(c20440i, C21471o0.f69651h);
                int iMo6324x0 = interfaceC4289c.mo6324x0(C4294h.m6477c(c4294h.f14582a));
                c20440i.f66356W.setValue(new C4298l((((long) interfaceC4289c.mo6324x0(C4294h.m6476b(c4294h.f14582a))) & 4294967295L) | (((long) iMo6324x0) << 32)));
                return Unit.f64582a;
            default:
                C25093d c25093d = (C25093d) obj2;
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                try {
                    c25093d.f85611d = Integer.parseInt(it);
                    break;
                } catch (Exception e10) {
                    e10.getMessage();
                    c25093d.m31188g(InterfaceC24677b.b.INITIALIZED);
                }
                return Unit.f64582a;
        }
    }
}
