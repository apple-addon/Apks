package p388Sa;

import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import java.util.ArrayList;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sa.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5816u implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19561a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19562b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19563c;

    public /* synthetic */ C5816u(Object obj, int i10, Object obj2) {
        this.f19561a = i10;
        this.f19562b = obj;
        this.f19563c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f19561a) {
            case 0:
                return DownloadedMusicViewModel.getPreferenceItems$lambda$27$lambda$26$lambda$24((InterfaceC21233l) this.f19562b, (DownloadedMusicViewModel.C15034b) this.f19563c);
            default:
                ((ReplayRoomFragment) this.f19562b).playTracks((ArrayList) this.f19563c, false);
                return Unit.f64582a;
        }
    }
}
