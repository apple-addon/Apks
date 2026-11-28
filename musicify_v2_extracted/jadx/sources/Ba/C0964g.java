package Ba;

import C3.C0984b;
import I3.C1300v;
import I3.C1302x;
import Nj.C1699g;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C4084u;
import com.apple.android.music.R;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings2.fragment.ListPreferenceFragment;
import com.apple.android.music.settings2.model.SettingsViewModel;
import eightbitlab.com.blurview.BlurTarget;
import eightbitlab.com.blurview.BlurView;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import p202ja.C5105b;
import p338q8.Na;
import p506z0.InterfaceC6996r0;

/* JADX INFO: renamed from: Ba.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0964g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1120c;

    public /* synthetic */ C0964g(Object obj, int i10, Object obj2) {
        this.f1118a = i10;
        this.f1119b = obj;
        this.f1120c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Integer numA;
        int i10 = 0;
        Object obj2 = this.f1120c;
        Object obj3 = this.f1119b;
        switch (this.f1118a) {
            case 0:
                Context context = (Context) obj;
                kotlin.jvm.internal.l.g(context, "context");
                BlurView blurView = ((Na) androidx.databinding.g.d(LayoutInflater.from(context), R.layout.option_button_blur, null, false, androidx.databinding.g.f30585b)).f70659X;
                View decorView = ((Activity) obj3).getWindow().getDecorView();
                kotlin.jvm.internal.l.f(decorView, "getDecorView(...)");
                blurView.b((BlurTarget) obj2).c().d(decorView.getBackground());
                return blurView;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                String id2 = ((MediaEntity) ((List) obj2).get(iIntValue)).getId();
                if (id2 == null) {
                    id2 = F9.c.a(iIntValue, "idx-");
                }
                return F9.k.c(new StringBuilder(), (String) obj3, "#", id2);
            case 2:
                Kf.i iVar = (Kf.i) obj2;
                Kf.b bVar = (Kf.b) obj;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                int iIntValue2 = (bVar == null || (numA = bVar.a()) == null) ? 0 : numA.intValue();
                AppleMusicApplication appleMusicApplication2 = (AppleMusicApplication) obj3;
                C5105b.f60694a.getClass();
                C5105b.a().h(C5105b.f60699f, Integer.valueOf(iIntValue2));
                if (iIntValue2 == 1) {
                    try {
                        Ve.F fB = iVar.b(new Kf.f(0));
                        C1300v c1300v = new C1300v(appleMusicApplication2, 4);
                        fB.getClass();
                        Ve.E e10 = Ve.m.f24188a;
                        fB.e(e10, c1300v);
                        fB.g(e10, new C1302x(new Sa.E(appleMusicApplication2), 3));
                    } catch (Exception unused) {
                        C0984b.j(appleMusicApplication2, new C4084u(i10));
                    }
                    break;
                } else {
                    AppleMusicApplication.a.b().get().logError("Google Play Age Signals not shared, status: " + iIntValue2);
                }
                return Unit.f62964a;
            case 3:
                int i11 = AccountSettingsSubscriptionFragment.f49278h;
                ((AccountSettingsSubscriptionFragment) obj3).u1((ManageSubscriptionsBaseVM) obj2);
                return Unit.f62964a;
            default:
                Serializable it = (Serializable) obj;
                kotlin.jvm.internal.l.g(it, "it");
                Integer num = it instanceof Integer ? (Integer) it : null;
                ListPreferenceFragment listPreferenceFragment = (ListPreferenceFragment) obj3;
                int iIntValue3 = num != null ? num.intValue() : listPreferenceFragment.f49436b;
                int i12 = ListPreferenceFragment.f49434g;
                ((InterfaceC6996r0) obj2).f(iIntValue3);
                p413u3.a aVarA = androidx.lifecycle.c0.a((SettingsViewModel) listPreferenceFragment.f49435a.getValue());
                Xj.c cVar = Nj.Y.f13596a;
                C1699g.c(aVarA, Xj.b.f26480b, null, new com.apple.android.music.settings2.fragment.C(listPreferenceFragment, iIntValue3, null), 2);
                return Unit.f62964a;
        }
    }
}
