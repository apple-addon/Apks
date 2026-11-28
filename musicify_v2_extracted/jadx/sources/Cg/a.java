package Cg;

import C3.C1004w;
import Ed.g;
import K3.InterfaceC1605h;
import Kh.i;
import Ve.InterfaceC2599b;
import Ve.k;
import X8.m0;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.i0;
import com.apple.android.music.C3257c1;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.library.LibraryShowsDetailViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import java.nio.charset.Charset;
import kotlin.jvm.internal.l;
import p501yg.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements g, C1004w.a, Dh.g, b0, i0, Dh.e, InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2146a;

    public /* synthetic */ a(int i10) {
        this.f2146a = i10;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        LibraryShowsDetailViewModel.lambda$onStart$0((Boolean) obj);
    }

    @Override // Ed.g
    public Object apply(Object obj) {
        switch (this.f2146a) {
            case 0:
                b.f2147b.getClass();
                return p521zg.a.f87518a.b((F) obj).getBytes(Charset.forName(C.UTF8_NAME));
            case 1:
            default:
                Throwable ex = (Throwable) obj;
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                l.g(ex, "ex");
                ex.getMessage();
                return i.f11080a;
            case 2:
                Response response = (Response) obj;
                BaseResponse baseResponse = new BaseResponse();
                if (response.getStatusCode() < 200 || response.getStatusCode() >= 300) {
                    baseResponse.setErrorThrowable(new Exception("HTTP " + response.getStatusCode()));
                }
                return baseResponse;
        }
    }

    @Override // Ve.InterfaceC2599b
    public Object c(k kVar) {
        return FcmBroadcastProcessor.lambda$bindToMessagingService$3(kVar);
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1605h.a) obj).a();
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        SharePlaySessionManagerEpoxyController.buildModels$lambda$3$lambda$2((C3257c1) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    public /* synthetic */ a(m0 m0Var, MediaEntity mediaEntity) {
        this.f2146a = 4;
    }
}
