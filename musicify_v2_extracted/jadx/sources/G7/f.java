package G7;

import I.C1231c;
import Wb.A;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.playback.controller.MediaPlayerController;
import kotlin.Unit;
import p242la.D1;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5085b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f5084a = i10;
        this.f5085b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f5085b;
        switch (this.f5084a) {
            case 0:
                ((WebViewModel) obj2).initiateRequest((String) obj);
                break;
            case 1:
                ((A) obj2).f24848e.o(((Number) ((C1231c) obj).d()).floatValue());
                break;
            case 2:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                kotlin.jvm.internal.l.g(listener, "listener");
                listener.onRemoteSessionJoined((Y9.f) obj2);
                break;
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((InterfaceC7000t0) obj2).setValue(bool);
                break;
            default:
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                drawWithContent.Z1();
                X0.e.J1(drawWithContent, ((D1) obj2).f63513a, 0L, 0L, 0.0f, null, null, 0, 126);
                break;
        }
        return Unit.f62964a;
    }
}
