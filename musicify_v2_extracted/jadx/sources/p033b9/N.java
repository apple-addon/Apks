package p033b9;

import E1.M;
import S.u1;
import T0.InterfaceC2347o;
import android.content.Context;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.j;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.icloud2.fragment.FamilyInviteFragment;
import com.apple.android.music.metrics.b;
import com.apple.android.music.model.Link;
import java.util.HashMap;
import kotlin.Unit;
import p308oi.a;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35440c;

    public /* synthetic */ N(Object obj, int i10, Object obj2) {
        this.f35438a = i10;
        this.f35439b = obj;
        this.f35440c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f35440c;
        Object obj2 = this.f35439b;
        switch (this.f35438a) {
            case 0:
                int i10 = FamilyInviteFragment.f43370f;
                ((FamilyInviteFragment) obj2).x1(((FamilyInviteFragment.a) obj).f43373a, true);
                break;
            case 1:
                ((u1) obj2).invoke((Link) obj);
                break;
            case 2:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                PlaylistEditCoverFragment playlistEditCoverFragment = (PlaylistEditCoverFragment) obj2;
                playlistEditCoverFragment.x1().playlistDescriptionUpdated((String) ((InterfaceC7000t0) obj).getValue());
                playlistEditCoverFragment.onBackPressed();
                break;
            default:
                ((InterfaceC2347o) obj2).x(false);
                HashMap<String, String> map2 = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                if (playlistEditFragment.A1().getEditState().getValue() != j.REFINING) {
                    playlistEditFragment.A1().startAddMusicMode(playlistEditFragment.getArguments(), M.g(playlistEditFragment));
                    playlistEditFragment.D1();
                    Context contextRequireContext = playlistEditFragment.requireContext();
                    b bVar = b.INSTANCE;
                    ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                    b.t(contextRequireContext, clickTargetType, ClickEvent.ClickActionType.SELECT, "addMusic", null, null, null);
                    PlaylistEditFragment.C1(playlistEditFragment, clickTargetType, ClickEvent.ClickActionType.ADD, null, playlistEditFragment.getMetricPageId(), null, null, 492);
                }
                break;
        }
        return Unit.f62964a;
    }
}
