package Sa;

import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: Sa.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2146u implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19316c;

    public /* synthetic */ C2146u(Object obj, int i10, Object obj2) {
        this.f19314a = i10;
        this.f19315b = obj;
        this.f19316c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f19314a) {
            case 0:
                return DownloadedMusicViewModel.getPreferenceItems$lambda$27$lambda$26$lambda$24((p308oi.l) this.f19315b, (DownloadedMusicViewModel.b) this.f19316c);
            default:
                ((ReplayRoomFragment) this.f19315b).playTracks((ArrayList) this.f19316c, false);
                return Unit.f62964a;
        }
    }
}
