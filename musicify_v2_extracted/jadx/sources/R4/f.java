package R4;

import O4.C1808s;
import O4.G;
import android.os.Bundle;
import androidx.lifecycle.C;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import kotlin.Unit;
import kotlin.jvm.internal.B;
import p024b0.R1;
import p042bi.x;
import p493y7.L;
import p493y7.M;
import p493y7.N;
import p493y7.O;
import p506z0.InterfaceC7000t0;
import p506z0.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f16871e;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f16867a = i10;
        this.f16868b = obj;
        this.f16869c = obj2;
        this.f16870d = obj3;
        this.f16871e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f16867a) {
            case 0:
                C1808s it = (C1808s) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((B) this.f16868b).f62965a = true;
                ((m) this.f16869c).a((G) this.f16870d, (Bundle) this.f16871e, it, x.f36258a);
                return Unit.f62964a;
            case 1:
                return VerifySMSViewKt.VerifyView$lambda$4$lambda$3((PageViewState) this.f16868b, (PageViewContents.DisplayPage.VerifySMS) this.f16869c, (PageViewFinanceHandler.Factory) this.f16870d, (p308oi.a) this.f16871e, (String) obj);
            default:
                S DisposableEffect = (S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) this.f16871e;
                String str = (String) interfaceC7000t0.getValue();
                if (str != null && str.length() != 0) {
                    return new N();
                }
                CollectionItemView collectionItemView = ((MediaEntity) this.f16868b).toCollectionItemView(null);
                if (collectionItemView == null) {
                    return new M();
                }
                String artworkBGColor = collectionItemView.getArtworkBGColor();
                if (artworkBGColor == null) {
                    artworkBGColor = (String) this.f16869c;
                }
                return new L(O.b(collectionItemView, artworkBGColor, (C) this.f16870d, new R1(interfaceC7000t0, 4)));
        }
    }
}
