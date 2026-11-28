package p424U5;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.replayinapp.C14524q;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import java.io.File;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p293O.C4189X0;
import p438V0.AbstractC6983b0;
import p438V0.InterfaceC6967M;
import p757m1.AbstractC20556y0;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: U5.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6624H implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22375a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22376b;

    public /* synthetic */ C6624H(Object obj, int i10) {
        this.f22375a = i10;
        this.f22376b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        Object obj2 = this.f22376b;
        switch (this.f22375a) {
            case 0:
                String str = (String) obj2;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        arrayList.add(interfaceC21052cMo24558J0.mo13849y0(0));
                    }
                    interfaceC21052cMo24558J0.close();
                    return arrayList;
                } catch (Throwable th2) {
                    interfaceC21052cMo24558J0.close();
                    throw th2;
                }
            case 1:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9355r0(1.25f);
                graphicsLayer.mo9351f1(1.25f);
                graphicsLayer.mo9342L((AbstractC6983b0) obj2);
                graphicsLayer.mo9356v0(false);
                return Unit.f64582a;
            case 2:
                AbstractC20556y0.a.m27088k((AbstractC20556y0.a) obj, (AbstractC20556y0) obj2, 0, 0);
                return Unit.f64582a;
            case 3:
                Integer num = (Integer) obj;
                int i10 = AccountSettingsSubscriptionActivity.f50478U0;
                AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity = (AccountSettingsSubscriptionActivity) obj2;
                if (num != null && num.intValue() == 0) {
                    accountSettingsSubscriptionActivity.setResult(-1);
                } else if (num != null && num.intValue() == 110) {
                    accountSettingsSubscriptionActivity.m15649o0(false);
                    accountSettingsSubscriptionActivity.setResult(-1);
                } else if ((num != null && num.intValue() == 1) || ((num != null && num.intValue() == 114) || (num != null && num.intValue() == 111))) {
                    accountSettingsSubscriptionActivity.m15649o0(false);
                    accountSettingsSubscriptionActivity.setResult(0);
                } else if ((num != null && num.intValue() == 6) || (num != null && num.intValue() == 112)) {
                    accountSettingsSubscriptionActivity.m15649o0(false);
                }
                return Unit.f64582a;
            default:
                File assetFile = (File) obj;
                int i11 = MilestoneFullScreenFragment.f49743c;
                C19981l.m26525g(assetFile, "assetFile");
                MilestoneFullScreenFragment milestoneFullScreenFragment = (MilestoneFullScreenFragment) obj2;
                milestoneFullScreenFragment.dismissAlertDialog();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                milestoneFullScreenFragment.showModalBottomSheet(C14524q.m18819a(AppleMusicApplication.C10541a.m15193a(), assetFile, new C4189X0(milestoneFullScreenFragment, 6, assetFile)));
                return Unit.f64582a;
        }
    }
}
