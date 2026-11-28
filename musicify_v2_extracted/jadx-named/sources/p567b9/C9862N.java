package p567b9;

import android.content.Context;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11156j;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.icloud2.fragment.FamilyInviteFragment;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.Link;
import java.util.HashMap;
import kotlin.Unit;
import p089E1.C0953M;
import p377S.C5634u1;
import p398T0.InterfaceC6251o;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b9.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9862N implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35985a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f35986b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f35987c;

    public /* synthetic */ C9862N(Object obj, int i10, Object obj2) {
        this.f35985a = i10;
        this.f35986b = obj;
        this.f35987c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f35987c;
        Object obj2 = this.f35986b;
        switch (this.f35985a) {
            case 0:
                int i10 = FamilyInviteFragment.f44588f;
                ((FamilyInviteFragment) obj2).m16378x1(((FamilyInviteFragment.C12486a) obj).f44591a, true);
                break;
            case 1:
                ((C5634u1) obj2).invoke((Link) obj);
                break;
            case 2:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                PlaylistEditCoverFragment playlistEditCoverFragment = (PlaylistEditCoverFragment) obj2;
                playlistEditCoverFragment.m15511x1().playlistDescriptionUpdated((String) ((InterfaceC25623t0) obj).getValue());
                playlistEditCoverFragment.onBackPressed();
                break;
            default:
                ((InterfaceC6251o) obj2).mo8556x(false);
                HashMap<String, String> map2 = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                if (playlistEditFragment.m15517A1().getEditState().getValue() != EnumC11156j.REFINING) {
                    playlistEditFragment.m15517A1().startAddMusicMode(playlistEditFragment.getArguments(), C0953M.m1666g(playlistEditFragment));
                    playlistEditFragment.m15518D1();
                    Context contextRequireContext = playlistEditFragment.requireContext();
                    EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                    ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                    EnumC13331b.m16921t(contextRequireContext, clickTargetType, ClickEvent.ClickActionType.SELECT, "addMusic", null, null, null);
                    PlaylistEditFragment.m15514C1(playlistEditFragment, clickTargetType, ClickEvent.ClickActionType.ADD, null, playlistEditFragment.getMetricPageId(), null, null, 492);
                }
                break;
        }
        return Unit.f64582a;
    }
}
