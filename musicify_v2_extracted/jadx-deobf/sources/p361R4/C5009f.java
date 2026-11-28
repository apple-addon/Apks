package p361R4;

import android.os.Bundle;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10085x;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p298O4.C4350G;
import p298O4.C4386s;
import p558b0.C9633R1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p970y7.C25301L;
import p970y7.C25302M;
import p970y7.C25303N;
import p970y7.C25304O;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: R4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5009f implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17081a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17082b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17083c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f17084d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f17085e;

    public /* synthetic */ C5009f(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f17081a = i10;
        this.f17082b = obj;
        this.f17083c = obj2;
        this.f17084d = obj3;
        this.f17085e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f17081a) {
            case 0:
                C4386s it = (C4386s) obj;
                C19981l.m26525g(it, "it");
                ((C19960B) this.f17082b).f64583a = true;
                ((C5016m) this.f17083c).m7303a((C4350G) this.f17084d, (Bundle) this.f17085e, it, C10085x.f36819a);
                return Unit.f64582a;
            case 1:
                return VerifySMSViewKt.VerifyView$lambda$4$lambda$3((PageViewState) this.f17082b, (PageViewContents.DisplayPage.VerifySMS) this.f17083c, (PageViewFinanceHandler.Factory) this.f17084d, (InterfaceC21222a) this.f17085e, (String) obj);
            default:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) this.f17085e;
                String str = (String) interfaceC25623t0.getValue();
                if (str != null && str.length() != 0) {
                    return new C25303N();
                }
                CollectionItemView collectionItemView = ((MediaEntity) this.f17082b).toCollectionItemView(null);
                if (collectionItemView == null) {
                    return new C25302M();
                }
                String artworkBGColor = collectionItemView.getArtworkBGColor();
                if (artworkBGColor == null) {
                    artworkBGColor = (String) this.f17083c;
                }
                return new C25301L(C25304O.m31371b(collectionItemView, artworkBGColor, (InterfaceC9131C) this.f17084d, new C9633R1(interfaceC25623t0, 4)));
        }
    }
}
