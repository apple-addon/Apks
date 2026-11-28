package p212K;

import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.connect.fragments.ReportConcernFragment.C12292b;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p293O.C4240p0;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p377S.C5553Q;
import p418U.InterfaceC6502E;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: K.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3020j0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9816a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9817b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9818c;

    public /* synthetic */ C3020j0(Object obj, int i10, Object obj2) {
        this.f9816a = i10;
        this.f9817b = obj;
        this.f9818c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f9818c;
        Object obj3 = this.f9817b;
        switch (this.f9816a) {
            case 0:
                ((InterfaceC4709k) obj3).mo6985a((InterfaceC4708j) obj2);
                break;
            case 1:
                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                int i10 = ReportConcernFragment.f44140c;
                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                List list = (List) obj3;
                ReportConcernFragment reportConcernFragment = (ReportConcernFragment) obj2;
                LazyColumn.mo8745b(list.size(), new C5553Q(list, 2), new C4240p0(3), new C1852h(952802837, new ReportConcernFragment.C12291a(list, reportConcernFragment), true));
                LazyColumn.mo8747g("COMMENTS_ID", "COMMENTS", new C1852h(-123426164, reportConcernFragment.new C12292b(), true));
                break;
            default:
                String platformId = (String) obj;
                int i11 = ReplayInAppFragment.f49762e;
                C19981l.m26525g(platformId, "platformId");
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) obj3;
                if (replayInAppFragment.isAdded()) {
                    AbstractC7972f.dismissModalBottomSheet$default(replayInAppFragment, null, 1, null);
                    ReplayShareViewModel replayShareViewModel = (ReplayShareViewModel) replayInAppFragment.f49764b.getValue();
                    ActivityC9033t activityC9033tRequireActivity = replayInAppFragment.requireActivity();
                    C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                    replayShareViewModel.shareAssetToPlatform((File) obj2, platformId, activityC9033tRequireActivity);
                }
                break;
        }
        return Unit.f64582a;
    }
}
