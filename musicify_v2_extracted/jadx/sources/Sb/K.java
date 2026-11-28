package Sb;

import Nj.C1699g;
import X.C2677d;
import X.C2697y;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState;
import com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class K implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19596c;

    public /* synthetic */ K(Object obj, int i10, Object obj2) {
        this.f19594a = i10;
        this.f19595b = obj;
        this.f19596c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        boolean z10;
        Object obj = this.f19595b;
        Object obj2 = this.f19596c;
        switch (this.f19594a) {
            case 0:
                ((p308oi.l) obj).invoke(Integer.valueOf(((P) obj2).a()));
                return Unit.f62964a;
            case 1:
                C2677d c2677d = (C2677d) obj;
                if (c2677d.c()) {
                    C1699g.c((Nj.G) obj2, null, null, new C2697y(c2677d, null), 3);
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 2:
                int i10 = LibraryComposeContentFragment.f44381U;
                ((LibraryComposeContentFragment) obj).getLibraryViewModel().removePinItemFromCache((MediaEntity) obj2);
                return Unit.f62964a;
            case 3:
                return LargeButtonKt.LargeButton$lambda$1$lambda$0((ButtonLoadingState) obj, (p308oi.a) obj2);
            case 4:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj2;
                return "toggleFollow rejected for " + ((p079db.g) obj).f56715a + " httpStatusCode=" + (mediaApiResponse != null ? mediaApiResponse.getHttpStatusCode() : null);
            default:
                ((p308oi.l) obj).invoke(new y7.H.a(((D7.h) obj2).f2691a));
                return Unit.f62964a;
        }
    }
}
