package p137G7;

import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.playback.controller.MediaPlayerController;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20149D1;
import p170I.C2098c;
import p469Wb.C7435A;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p507Y9.C7955f;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: G7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1578f implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5122a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5123b;

    public /* synthetic */ C1578f(Object obj, int i10) {
        this.f5122a = i10;
        this.f5123b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f5123b;
        switch (this.f5122a) {
            case 0:
                ((WebViewModel) obj2).initiateRequest((String) obj);
                break;
            case 1:
                ((C7435A) obj2).f25182e.mo31896o(((Number) ((C2098c) obj).m3481d()).floatValue());
                break;
            case 2:
                MediaPlayerController.Listener listener = (MediaPlayerController.Listener) obj;
                C19981l.m26525g(listener, "listener");
                listener.onRemoteSessionJoined((C7955f) obj2);
                break;
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((InterfaceC25623t0) obj2).setValue(bool);
                break;
            default:
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                drawWithContent.mo10035Z1();
                InterfaceC7568e.m10037J1(drawWithContent, ((C20149D1) obj2).f65139a, 0L, 0L, 0.0f, null, null, 0, 126);
                break;
        }
        return Unit.f64582a;
    }
}
