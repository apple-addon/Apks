package Rb;

import Nj.C1699g;
import Nj.L0;
import Nj.Y;
import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.utils.C4153i;
import com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse;
import kotlin.Unit;

/* JADX INFO: renamed from: Rb.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1880i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17001a;

    public /* synthetic */ C1880i(int i10) {
        this.f17001a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f17001a) {
            case 0:
                return C3882a.f46318g;
            case 1:
                return Unit.f62964a;
            case 2:
                return MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            case 3:
                int i10 = ICloudMemberEnterPasswordFragment.f43428e;
                return C4.f.h("");
            case 4:
                return Unit.f62964a;
            case 5:
                return Unit.f62964a;
            case 6:
                L0 l0C = Gj.p.c();
                Xj.c cVar = Y.f13596a;
                return C1699g.c(Nj.H.a(ei.e.a.C0675a.c(l0C, Xj.b.f26480b)), null, null, new C4153i.d(2, null), 3);
            case 7:
                return UpdateTokenResponse._childSerializers$_anonymous_();
            case 8:
                return Unit.f62964a;
            default:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
        }
    }
}
