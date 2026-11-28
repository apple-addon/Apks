package K;

import Sb.F5;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.model.FcKind;
import java.util.HashMap;
import kotlin.Unit;
import p024b0.J1;
import p242la.C5382v0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9478b;

    public /* synthetic */ K0(Object obj, int i10) {
        this.f9477a = i10;
        this.f9478b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f9478b;
        switch (this.f9477a) {
            case 0:
                ((M0) obj).t2();
                return Unit.f62964a;
            case 1:
                J1 j10 = (J1) obj;
                return Boolean.valueOf(j10.f34272a.a() < j10.f34273b.a());
            case 2:
                return p088dk.h.c("com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.StringOrObject", dk.c.b.f56951a, new p088dk.e[0], new F5((p044bk.g) obj, 3));
            case 3:
                return C4.f.h(((p079db.b) obj).f56690a);
            case 4:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                playlistEditFragment.getClass();
                Bundle bundle = new Bundle();
                DialogHostFragmentKt.b(bundle);
                bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, p240l8.a.CONCERN_TYPE_PLAYLIST_EDIT.toString());
                bundle.putString(ReportConcernViewModel.RAC_REQUEST_PARAM_SESSION_ID, playlistEditFragment.A1().getSessionId());
                bundle.putString(ReportConcernViewModel.RAC_REQUEST_PARAM_REVISION_ID, playlistEditFragment.A1().getRevisionId());
                M9.p.p(E1.M.g(playlistEditFragment), R.id.report_concern_fragment, bundle, null, null, 12);
                playlistEditFragment.D1();
                PlaylistEditFragment.C1(playlistEditFragment, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.REPORT, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, playlistEditFragment.getMetricPageId(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                return Unit.f62964a;
            case 5:
                int i10 = LibraryPinsFragment.f43875Q;
                LibraryPinsFragment libraryPinsFragment = (LibraryPinsFragment) obj;
                libraryPinsFragment.z1().updatePullToRefreshState(true);
                libraryPinsFragment.z1().onRefresh();
                return Unit.f62964a;
            case 6:
                N8.d dVar = (N8.d) obj;
                if (dVar != null) {
                    String str = p220k7.f.f61884a;
                    N8.c.b bVar = new N8.c.b();
                    String str2 = p220k7.f.f61884a;
                    bVar.f13233a = str2;
                    bVar.f13240h = str2;
                    bVar.f13234b = "bubbleTip";
                    bVar.f13236d = -1;
                    bVar.b(System.currentTimeMillis());
                    dVar.h(bVar.a(), "0");
                }
                return Unit.f62964a;
            default:
                p308oi.a<Unit> aVar = ((C5382v0) obj).f64199h;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
        }
    }
}
