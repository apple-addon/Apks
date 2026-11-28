package U5;

import O.X0;
import V0.b0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import java.io.File;
import java.util.ArrayList;
import kotlin.Unit;
import p252m1.y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22093b;

    public /* synthetic */ H(Object obj, int i10) {
        this.f22092a = i10;
        this.f22093b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        Object obj2 = this.f22093b;
        switch (this.f22092a) {
            case 0:
                String str = (String) obj2;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    cVarJ0.J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        arrayList.add(cVarJ0.y0(0));
                    }
                    cVarJ0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    cVarJ0.close();
                    throw th2;
                }
            case 1:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.r0(1.25f);
                graphicsLayer.f1(1.25f);
                graphicsLayer.L((b0) obj2);
                graphicsLayer.v0(false);
                return Unit.f62964a;
            case 2:
                y0.a.k((y0.a) obj, (y0) obj2, 0, 0);
                return Unit.f62964a;
            case 3:
                Integer num = (Integer) obj;
                int i10 = AccountSettingsSubscriptionActivity.f49111U0;
                AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity = (AccountSettingsSubscriptionActivity) obj2;
                if (num != null && num.intValue() == 0) {
                    accountSettingsSubscriptionActivity.setResult(-1);
                } else if (num != null && num.intValue() == 110) {
                    accountSettingsSubscriptionActivity.o0(false);
                    accountSettingsSubscriptionActivity.setResult(-1);
                } else if ((num != null && num.intValue() == 1) || ((num != null && num.intValue() == 114) || (num != null && num.intValue() == 111))) {
                    accountSettingsSubscriptionActivity.o0(false);
                    accountSettingsSubscriptionActivity.setResult(0);
                } else if ((num != null && num.intValue() == 6) || (num != null && num.intValue() == 112)) {
                    accountSettingsSubscriptionActivity.o0(false);
                }
                return Unit.f62964a;
            default:
                File assetFile = (File) obj;
                int i11 = MilestoneFullScreenFragment.f48385c;
                kotlin.jvm.internal.l.g(assetFile, "assetFile");
                MilestoneFullScreenFragment milestoneFullScreenFragment = (MilestoneFullScreenFragment) obj2;
                milestoneFullScreenFragment.dismissAlertDialog();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                milestoneFullScreenFragment.showModalBottomSheet(com.apple.android.music.replayinapp.q.a(AppleMusicApplication.a.a(), assetFile, new X0(milestoneFullScreenFragment, 6, assetFile)));
                return Unit.f62964a;
        }
    }
}
