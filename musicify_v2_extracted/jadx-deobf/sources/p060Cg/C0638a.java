package p060Cg;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C10657c1;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.library.LibraryShowsDetailViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C16311C;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import java.nio.charset.Charset;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p101Ed.InterfaceC1065g;
import p216K3.InterfaceC3183h;
import p230Kh.C3328i;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7192b;
import p485X8.C7735m0;
import p978yg.AbstractC25403F;
import p999zg.C25914a;

/* JADX INFO: renamed from: Cg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0638a implements InterfaceC1065g, C0549w.a, InterfaceC0875g, InterfaceC10411b0, InterfaceC10427i0, InterfaceC0873e, InterfaceC7192b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2143a;

    public /* synthetic */ C0638a(int i10) {
        this.f2143a = i10;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        LibraryShowsDetailViewModel.lambda$onStart$0((Boolean) obj);
    }

    @Override // p101Ed.InterfaceC1065g
    public Object apply(Object obj) {
        switch (this.f2143a) {
            case 0:
                C0639b.f2144b.getClass();
                return C25914a.f89469a.m1293b((AbstractC25403F) obj).getBytes(Charset.forName(C16311C.UTF8_NAME));
            case 1:
            default:
                Throwable ex = (Throwable) obj;
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                C19981l.m26525g(ex, "ex");
                ex.getMessage();
                return C3328i.f11205a;
            case 2:
                Response response = (Response) obj;
                BaseResponse baseResponse = new BaseResponse();
                if (response.getStatusCode() < 200 || response.getStatusCode() >= 300) {
                    baseResponse.setErrorThrowable(new Exception("HTTP " + response.getStatusCode()));
                }
                return baseResponse;
        }
    }

    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public Object mo45c(AbstractC7201k abstractC7201k) {
        return FcmBroadcastProcessor.lambda$bindToMessagingService$3(abstractC7201k);
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC3183h.a) obj).mo4974a();
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        SharePlaySessionManagerEpoxyController.buildModels$lambda$3$lambda$2((C10657c1) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    public /* synthetic */ C0638a(C7735m0 c7735m0, MediaEntity mediaEntity) {
        this.f2143a = 4;
    }
}
