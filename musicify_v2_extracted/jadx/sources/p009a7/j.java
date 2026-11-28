package p009a7;

import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28841c;

    public /* synthetic */ j(Object obj, int i10, Object obj2) {
        this.f28839a = i10;
        this.f28840b = obj;
        this.f28841c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f28841c;
        Object obj3 = this.f28840b;
        switch (this.f28839a) {
            case 0:
                BagConfig storeConfig = (BagConfig) obj;
                int i10 = AmplifyRedeemCodeFragment.f38311k;
                kotlin.jvm.internal.l.g(storeConfig, "storeConfig");
                ((AmplifyRedeemCodeFragment) obj3).r1().redeemCode((String) obj2);
                return Unit.f62964a;
            default:
                return ServiceMultiPlatterViewKt.ServiceMultiPlatterView$lambda$4$lambda$3((PageViewContents.DisplayPage.ServiceMultiPlatter) obj3, (PageViewState) obj2, ((Integer) obj).intValue());
        }
    }
}
