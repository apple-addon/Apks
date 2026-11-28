package p170I;

import com.apple.mediaservices.amskit.bindings.HTTPResponse;
import com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask;
import com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTaskKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p295O1.C4294h;
import p438V0.InterfaceC6967M;
import p660gk.C18830y;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: I.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2083V0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6749a;

    public /* synthetic */ C2083V0(int i10) {
        this.f6749a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f6749a) {
            case 0:
                return new C2134o(((Integer) obj).intValue());
            case 1:
                ((Float) obj).floatValue();
                return Unit.f64582a;
            case 2:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9355r0(1.08f);
                graphicsLayer.mo9351f1(1.08f);
                return Unit.f64582a;
            case 3:
                return Unit.f64582a;
            case 4:
                C4294h c4294h = (C4294h) obj;
                return Float.valueOf(C4294h.m6476b(c4294h.f14582a) * C4294h.m6477c(c4294h.f14582a));
            case 5:
                return ICloudAuthenticateTask.perform$lambda$0((HTTPResponse) obj);
            case 6:
                return UICredentialsAuthenticationTaskKt.httpCodeSequence$lambda$2((C18830y) obj);
            default:
                C2806x it = (C2806x) obj;
                C19981l.m26525g(it, "it");
                if (it.isPlaying()) {
                    it.pause();
                } else {
                    it.play();
                }
                return Unit.f64582a;
        }
    }
}
