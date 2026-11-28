package p546a7;

import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: a7.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8437j implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29249a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f29250b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f29251c;

    public /* synthetic */ C8437j(Object obj, int i10, Object obj2) {
        this.f29249a = i10;
        this.f29250b = obj;
        this.f29251c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f29251c;
        Object obj3 = this.f29250b;
        switch (this.f29249a) {
            case 0:
                BagConfig storeConfig = (BagConfig) obj;
                int i10 = AmplifyRedeemCodeFragment.f39475k;
                C19981l.m26525g(storeConfig, "storeConfig");
                ((AmplifyRedeemCodeFragment) obj3).m15221r1().redeemCode((String) obj2);
                return Unit.f64582a;
            default:
                return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$4$lambda$3((PageViewContents.DisplayPage.ServiceMultiPlatter) obj3, (PageViewState) obj2, ((Integer) obj).intValue());
        }
    }
}
