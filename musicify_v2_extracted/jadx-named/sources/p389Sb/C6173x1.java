package p389Sb;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import java.util.HashMap;
import kotlin.Unit;
import p219K6.C3241b;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.x1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6173x1 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20817a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f20818b;

    public /* synthetic */ C6173x1(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f20817a = i10;
        this.f20818b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC25623t0 interfaceC25623t0 = this.f20818b;
        switch (this.f20817a) {
            case 0:
                interfaceC25623t0.setValue(Boolean.valueOf(!((Boolean) interfaceC25623t0.getValue()).booleanValue()));
                return Unit.f64582a;
            case 1:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                return Boolean.valueOf(((C3241b) interfaceC25623t0.getValue()) != null);
            default:
                interfaceC25623t0.setValue(Boolean.FALSE);
                return Unit.f64582a;
        }
    }
}
