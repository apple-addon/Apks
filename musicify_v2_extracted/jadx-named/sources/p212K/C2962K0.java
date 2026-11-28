package p212K;

import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.FcKind;
import dk.AbstractC18175c;
import dk.C18180h;
import dk.InterfaceC18177e;
import java.util.HashMap;
import kotlin.Unit;
import la.C20292v0;
import p048C4.C0558f;
import p089E1.C0953M;
import p262M9.C3671p;
import p282N8.C3931c;
import p282N8.C3932d;
import p389Sb.C5863F5;
import p558b0.C9610J1;
import p569bk.C10095g;
import p602db.C18076b;
import p730k7.C19688f;
import p748l8.EnumC20133a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: K.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2962K0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9589a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9590b;

    public /* synthetic */ C2962K0(Object obj, int i10) {
        this.f9589a = i10;
        this.f9590b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f9590b;
        switch (this.f9589a) {
            case 0:
                ((C2966M0) obj).m4795t2();
                return Unit.f64582a;
            case 1:
                C9610J1 c9610j1 = (C9610J1) obj;
                return Boolean.valueOf(c9610j1.f34795a.mo31756a() < c9610j1.f34796b.mo31756a());
            case 2:
                return C18180h.m24206c("com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject", AbstractC18175c.b.f58462a, new InterfaceC18177e[0], new C5863F5((C10095g) obj, 3));
            case 3:
                return C0558f.m1093h(((C18076b) obj).f58196a);
            case 4:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                playlistEditFragment.getClass();
                Bundle bundle = new Bundle();
                DialogHostFragmentKt.m15259b(bundle);
                bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, EnumC20133a.CONCERN_TYPE_PLAYLIST_EDIT.toString());
                bundle.putString(ReportConcernViewModel.RAC_REQUEST_PARAM_SESSION_ID, playlistEditFragment.m15517A1().getSessionId());
                bundle.putString(ReportConcernViewModel.RAC_REQUEST_PARAM_REVISION_ID, playlistEditFragment.m15517A1().getRevisionId());
                C3671p.m5699p(C0953M.m1666g(playlistEditFragment), R.id.report_concern_fragment, bundle, null, null, 12);
                playlistEditFragment.m15518D1();
                PlaylistEditFragment.m15514C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.REPORT, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, playlistEditFragment.getMetricPageId(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                return Unit.f64582a;
            case 5:
                int i10 = LibraryPinsFragment.f45101Q;
                LibraryPinsFragment libraryPinsFragment = (LibraryPinsFragment) obj;
                libraryPinsFragment.m16518z1().updatePullToRefreshState(true);
                libraryPinsFragment.m16518z1().onRefresh();
                return Unit.f64582a;
            case 6:
                C3932d c3932d = (C3932d) obj;
                if (c3932d != null) {
                    String str = C19688f.f63488a;
                    C3931c.b bVar = new C3931c.b();
                    String str2 = C19688f.f63488a;
                    bVar.f13401a = str2;
                    bVar.f13408h = str2;
                    bVar.f13402b = "bubbleTip";
                    bVar.f13404d = -1;
                    bVar.m6023b(System.currentTimeMillis());
                    c3932d.m6035h(bVar.m6022a(), "0");
                }
                return Unit.f64582a;
            default:
                InterfaceC21222a<Unit> interfaceC21222a = ((C20292v0) obj).f65837h;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
        }
    }
}
