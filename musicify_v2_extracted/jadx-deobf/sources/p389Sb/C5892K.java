package p389Sb;

import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amsuikit.p588ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.p588ui.components.LargeButtonKt;
import kotlin.Unit;
import p073D7.C0802h;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p477X.C7541d;
import p477X.C7562y;
import p602db.C18081g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p970y7.InterfaceC25297H;

/* JADX INFO: renamed from: Sb.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5892K implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19848a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19849b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19850c;

    public /* synthetic */ C5892K(Object obj, int i10, Object obj2) {
        this.f19848a = i10;
        this.f19849b = obj;
        this.f19850c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10;
        Object obj = this.f19849b;
        Object obj2 = this.f19850c;
        switch (this.f19848a) {
            case 0:
                ((InterfaceC21233l) obj).invoke(Integer.valueOf(((EnumC5927P) obj2).m8349a()));
                return Unit.f64582a;
            case 1:
                C7541d c7541d = (C7541d) obj;
                if (c7541d.mo4865c()) {
                    C4101g.m6221c((InterfaceC4052G) obj2, null, null, new C7562y(c7541d, null), 3);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 2:
                int i10 = LibraryComposeContentFragment.f45610U;
                ((LibraryComposeContentFragment) obj).getLibraryViewModel().removePinItemFromCache((MediaEntity) obj2);
                return Unit.f64582a;
            case 3:
                return LargeButtonKt.LargeButton$lambda$1$lambda$0((ButtonLoadingState) obj, (InterfaceC21222a) obj2);
            case 4:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj2;
                return "toggleFollow rejected for " + ((C18081g) obj).f58221a + " httpStatusCode=" + (mediaApiResponse != null ? mediaApiResponse.getHttpStatusCode() : null);
            default:
                ((InterfaceC21233l) obj).invoke(new InterfaceC25297H.a(((C0802h) obj2).f2693a));
                return Unit.f64582a;
        }
    }
}
