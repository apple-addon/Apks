package p368Rb;

import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse;
import kotlin.Unit;
import p048C4.C0558f;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Rb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5063i implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17217a;

    public /* synthetic */ C5063i(int i10) {
        this.f17217a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f17217a) {
            case 0:
                return C13641a.f47589g;
            case 1:
                return Unit.f64582a;
            case 2:
                return MediaApiRepositoryHolder.INSTANCE.getMediaApi();
            case 3:
                int i10 = ICloudMemberEnterPasswordFragment.f44646e;
                return C0558f.m1093h("");
            case 4:
                return Unit.f64582a;
            case 5:
                return Unit.f64582a;
            case 6:
                C4063L0 c4063l0M2943c = C1725p.m2943c();
                C7858c c7858c = C4087Y.f13770a;
                return C4101g.m6221c(C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, ExecutorC7857b.f26834b)), null, null, new C15564i.d(2, null), 3);
            case 7:
                return UpdateTokenResponse._childSerializers$_anonymous_();
            case 8:
                return Unit.f64582a;
            default:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
        }
    }
}
