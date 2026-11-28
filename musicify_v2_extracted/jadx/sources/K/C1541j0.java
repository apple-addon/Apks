package K;

import O.C1769p0;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.connect.fragments.ReportConcernFragment.b;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import java.io.File;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: K.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1541j0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9706c;

    public /* synthetic */ C1541j0(Object obj, int i10, Object obj2) {
        this.f9704a = i10;
        this.f9705b = obj;
        this.f9706c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f9706c;
        Object obj3 = this.f9705b;
        switch (this.f9704a) {
            case 0:
                ((Q.k) obj3).a((Q.j) obj2);
                break;
            case 1:
                U.E LazyColumn = (U.E) obj;
                int i10 = ReportConcernFragment.f42932c;
                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                List list = (List) obj3;
                ReportConcernFragment reportConcernFragment = (ReportConcernFragment) obj2;
                LazyColumn.b(list.size(), new S.Q(list, 2), new C1769p0(3), new H0.h(952802837, new ReportConcernFragment.a(list, reportConcernFragment), true));
                LazyColumn.g("COMMENTS_ID", "COMMENTS", new H0.h(-123426164, reportConcernFragment.new b(), true));
                break;
            default:
                String platformId = (String) obj;
                int i11 = ReplayInAppFragment.f48404e;
                kotlin.jvm.internal.l.g(platformId, "platformId");
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) obj3;
                if (replayInAppFragment.isAdded()) {
                    Yb.f.dismissModalBottomSheet$default(replayInAppFragment, null, 1, null);
                    ReplayShareViewModel replayShareViewModel = (ReplayShareViewModel) replayInAppFragment.f48406b.getValue();
                    ActivityC2871t activityC2871tRequireActivity = replayInAppFragment.requireActivity();
                    kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                    replayShareViewModel.shareAssetToPlatform((File) obj2, platformId, activityC2871tRequireActivity);
                }
                break;
        }
        return Unit.f62964a;
    }
}
