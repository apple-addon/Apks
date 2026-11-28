package p477X;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.metrics.C13332c;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.C4296j;
import p343Q7.C4746e;
import p408Ta.C6429s;
import p457W.C7365z0;
import p682i0.InterfaceC19036h;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;
import p902ui.C23535f;
import p920w0.C23937K2;
import p920w0.C24154n4;
import p920w0.EnumC24162o4;
import p984z0.C25538M;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: X.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7544g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25642a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25643b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25644c;

    public /* synthetic */ C7544g(Object obj, int i10, Object obj2) {
        this.f25642a = i10;
        this.f25643b = obj;
        this.f25644c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC21222a<Unit> interfaceC21222a;
        Object obj = this.f25644c;
        Object obj2 = this.f25643b;
        switch (this.f25642a) {
            case 0:
                C7515C c7515c = (C7515C) ((C25538M) obj2).getValue();
                C7541d c7541d = (C7541d) obj;
                return new C7518F(c7541d, c7515c, new C7365z0((C23535f) c7541d.f25573d.f25543f.getValue(), c7515c));
            case 1:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj2;
                int integer = playlistEditFragment.getResources().getInteger(R.integer.slide_animation_duration);
                C6429s.f21652a.getClass();
                C6429s.m8670g((InterfaceC4052G) obj, integer);
                PlaylistEditViewModel playlistEditViewModelM15517A1 = playlistEditFragment.m15517A1();
                Context contextRequireContext = playlistEditFragment.requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                playlistEditViewModelM15517A1.goToEditCoverFragment(contextRequireContext);
                playlistEditFragment.m15518D1();
                return Unit.f64582a;
            case 2:
                int i10 = LibraryComposeContentFragment.f45610U;
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj;
                C4746e c4746e = (C4746e) interfaceC25623t0.getValue();
                if (c4746e != null && (interfaceC21222a = c4746e.f15900g) != null) {
                    interfaceC21222a.invoke();
                }
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.banner;
                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DISMISS;
                C4746e c4746e2 = (C4746e) interfaceC25623t0.getValue();
                String str = c4746e2 != null ? c4746e2.f15902i : null;
                C4746e c4746e3 = (C4746e) interfaceC25623t0.getValue();
                String str2 = c4746e3 != null ? c4746e3.f15904k : null;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                libraryComposeContentFragment.getClass();
                C13332c.m16937h(libraryComposeContentFragment, clickTargetType, clickActionType, str, null, null, null, null, str2, null, 512);
                return Unit.f64582a;
            case 3:
                return new C4296j(C0953M.m1678s(((InterfaceC19036h) obj2).mo25089N((InterfaceC20458A) ((InterfaceC21222a) obj).invoke())));
            default:
                C24154n4 c24154n4 = (C24154n4) obj2;
                if (c24154n4.f81236d.f84559d.invoke(EnumC24162o4.PartiallyExpanded).booleanValue()) {
                    C4101g.m6221c((InterfaceC4052G) obj, null, null, new C23937K2(c24154n4, null), 3);
                }
                return Boolean.TRUE;
        }
    }
}
