package I;

import J4.C1483x;
import com.apple.mediaservices.amskit.bindings.HTTPResponse;
import com.apple.mediaservices.amskit.icloud.ICloudAuthenticateTask;
import com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTaskKt;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6684a;

    public /* synthetic */ V0(int i10) {
        this.f6684a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6684a) {
            case 0:
                return new C1255o(((Integer) obj).intValue());
            case 1:
                ((Float) obj).floatValue();
                return Unit.f62964a;
            case 2:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.r0(1.08f);
                graphicsLayer.f1(1.08f);
                return Unit.f62964a;
            case 3:
                return Unit.f62964a;
            case 4:
                O1.h hVar = (O1.h) obj;
                return Float.valueOf(O1.h.b(hVar.f14399a) * O1.h.c(hVar.f14399a));
            case 5:
                return ICloudAuthenticateTask.perform$lambda$0((HTTPResponse) obj);
            case 6:
                return UICredentialsAuthenticationTaskKt.httpCodeSequence$lambda$2((gk.y) obj);
            default:
                C1483x it = (C1483x) obj;
                kotlin.jvm.internal.l.g(it, "it");
                if (it.isPlaying()) {
                    it.pause();
                } else {
                    it.play();
                }
                return Unit.f62964a;
        }
    }
}
