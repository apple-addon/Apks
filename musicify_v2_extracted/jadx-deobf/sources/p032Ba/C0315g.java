package p032Ba;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.C8878g;
import androidx.lifecycle.C9161c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C15357u;
import com.apple.android.music.R;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings2.fragment.C14859C;
import com.apple.android.music.settings2.fragment.ListPreferenceFragment;
import com.apple.android.music.settings2.model.SettingsViewModel;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p118F9.C1357c;
import p118F9.C1365k;
import p174I3.C2248v;
import p174I3.C2252x;
import p228Kf.AbstractC3296b;
import p228Kf.C3300f;
import p228Kf.C3303i;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p388Sa.C5768E;
import p452Ve.C7190F;
import p452Ve.C7203m;
import p452Ve.ExecutorC7189E;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19419b;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22101Na;
import p890u3.C23408a;
import p984z0.InterfaceC25617r0;

/* JADX INFO: renamed from: Ba.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0315g implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1100a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1101b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1102c;

    public /* synthetic */ C0315g(Object obj, int i10, Object obj2) {
        this.f1100a = i10;
        this.f1101b = obj;
        this.f1102c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Integer numMo5175a;
        int i10 = 0;
        Object obj2 = this.f1102c;
        Object obj3 = this.f1101b;
        switch (this.f1100a) {
            case 0:
                Context context = (Context) obj;
                C19981l.m26525g(context, "context");
                BlurView blurView = ((AbstractC22101Na) C8878g.m11715d(LayoutInflater.from(context), R.layout.option_button_blur, null, false, C8878g.f31039b)).f72367X;
                View decorView = ((Activity) obj3).getWindow().getDecorView();
                C19981l.m26524f(decorView, "getDecorView(...)");
                blurView.m24335b((BlurTarget) obj2).mo3102c().mo3103d(decorView.getBackground());
                return blurView;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                String id2 = ((MediaEntity) ((List) obj2).get(iIntValue)).getId();
                if (id2 == null) {
                    id2 = C1357c.m2282a(iIntValue, "idx-");
                }
                return C1365k.m2299c(new StringBuilder(), (String) obj3, "#", id2);
            case 2:
                C3303i c3303i = (C3303i) obj2;
                AbstractC3296b abstractC3296b = (AbstractC3296b) obj;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                int iIntValue2 = (abstractC3296b == null || (numMo5175a = abstractC3296b.mo5175a()) == null) ? 0 : numMo5175a.intValue();
                AppleMusicApplication appleMusicApplication2 = (AppleMusicApplication) obj3;
                C19419b.f62274a.getClass();
                C19419b.m25773a().m25683h(C19419b.f62279f, Integer.valueOf(iIntValue2));
                if (iIntValue2 == 1) {
                    try {
                        C7190F c7190fMo5177b = c3303i.mo5177b(new C3300f(0));
                        C2248v c2248v = new C2248v(appleMusicApplication2, 4);
                        c7190fMo5177b.getClass();
                        ExecutorC7189E executorC7189E = C7203m.f24507a;
                        c7190fMo5177b.mo9665e(executorC7189E, c2248v);
                        c7190fMo5177b.mo9667g(executorC7189E, new C2252x(new C5768E(appleMusicApplication2), 3));
                    } catch (Exception unused) {
                        C0514b.m951j(appleMusicApplication2, new C15357u(i10));
                    }
                    break;
                } else {
                    AppleMusicApplication.C10541a.m15194b().get().logError("Google Play Age Signals not shared, status: " + iIntValue2);
                }
                return Unit.f64582a;
            case 3:
                int i11 = AccountSettingsSubscriptionFragment.f50647h;
                ((AccountSettingsSubscriptionFragment) obj3).m18987u1((ManageSubscriptionsBaseVM) obj2);
                return Unit.f64582a;
            default:
                Serializable it = (Serializable) obj;
                C19981l.m26525g(it, "it");
                Integer num = it instanceof Integer ? (Integer) it : null;
                ListPreferenceFragment listPreferenceFragment = (ListPreferenceFragment) obj3;
                int iIntValue3 = num != null ? num.intValue() : listPreferenceFragment.f50806b;
                int i12 = ListPreferenceFragment.f50804g;
                ((InterfaceC25617r0) obj2).mo31949f(iIntValue3);
                C23408a c23408aM12808a = C9161c0.m12808a((SettingsViewModel) listPreferenceFragment.f50805a.getValue());
                C7858c c7858c = C4087Y.f13770a;
                C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C14859C(listPreferenceFragment, iIntValue3, null), 2);
                return Unit.f64582a;
        }
    }
}
