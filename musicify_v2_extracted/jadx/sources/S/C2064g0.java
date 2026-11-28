package S;

import V0.C2558y;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt;
import java.util.HashMap;
import kotlin.Unit;
import p291o1.C5571k;
import p291o1.C5583s;
import p507z1.C7015c;

/* JADX INFO: renamed from: S.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2064g0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18769b;

    public /* synthetic */ C2064g0(Object obj, int i10) {
        this.f18768a = i10;
        this.f18769b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f18769b;
        switch (this.f18768a) {
            case 0:
                p291o1.L0 l10 = (p291o1.L0) obj;
                kotlin.jvm.internal.l.e(l10, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode");
                ((AbstractC2067h0) obj2).f18777L = ((AbstractC2067h0) l10).f18778M;
                return Boolean.FALSE;
            case 1:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                ((PlaylistEditFragment) obj2).y1().resetPreviewState();
                return new PlaylistEditFragment.g();
            case 2:
                Q7.e eVar = (Q7.e) obj;
                int i10 = MainActivity.f40503n1;
                androidx.lifecycle.d0 d0Var = ((MainActivity) obj2).f40509g1;
                if (eVar != null) {
                    ((ActionBannerViewModel) d0Var.getValue()).postActionBanner(eVar);
                } else {
                    ((ActionBannerViewModel) d0Var.getValue()).dismissBanner();
                }
                return Unit.f62964a;
            case 3:
                AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity = (AccountSettingsSubscriptionActivity) obj2;
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionActivity.f49112S0;
                if ((manageSubscriptionsBaseVM != null ? manageSubscriptionsBaseVM.getPageResultIntent() : null) != null) {
                    ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2 = accountSettingsSubscriptionActivity.f49112S0;
                    accountSettingsSubscriptionActivity.setResult(-1, manageSubscriptionsBaseVM2 != null ? manageSubscriptionsBaseVM2.getPageResultIntent() : null);
                }
                return Unit.f62964a;
            case 4:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((ActivityViewModel) ((RestrictionsSettingsFragment) obj2).f49469b.getValue()).setAndPostAttributeChange(45, bool);
                return Unit.f62964a;
            case 5:
                return ServiceProductViewKt.ServiceProductView$lambda$4$lambda$3$lambda$2((PageViewContents.DisplayPage.ServiceProduct.Action) obj2, (gk.z) obj);
            case 6:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                ((p233l0.b1) obj2).f63155U.l.setValue(bool2);
                return Unit.f62964a;
            case 7:
                String str = ((C7015c) obj).f86347b;
                p290o0.q qVar = (p290o0.q) obj2;
                o0.q.a aVar = qVar.f66439b0;
                if (aVar == null) {
                    o0.q.a aVar2 = new o0.q.a(qVar.f66428L, str);
                    p290o0.f fVar = new p290o0.f(str, qVar.f66429M, qVar.f66430Q, qVar.f66431T, qVar.f66432U, qVar.f66433V, qVar.f66434W);
                    fVar.d(qVar.r2().f66347i);
                    aVar2.f66443d = fVar;
                    qVar.f66439b0 = aVar2;
                } else if (!kotlin.jvm.internal.l.c(str, aVar.f66441b)) {
                    aVar.f66441b = str;
                    p290o0.f fVar2 = aVar.f66443d;
                    if (fVar2 != null) {
                        p507z1.X x10 = qVar.f66429M;
                        D1.f.a aVar3 = qVar.f66430Q;
                        int i11 = qVar.f66431T;
                        boolean z10 = qVar.f66432U;
                        int i12 = qVar.f66433V;
                        int i13 = qVar.f66434W;
                        fVar2.f66339a = str;
                        fVar2.f66340b = x10;
                        fVar2.f66341c = aVar3;
                        fVar2.f66342d = i11;
                        fVar2.f66343e = z10;
                        fVar2.f66344f = i12;
                        fVar2.f66345g = i13;
                        fVar2.f66356s = (fVar2.f66356s << 2) | 2;
                        fVar2.c();
                    }
                }
                C5571k.g(qVar).Q();
                C5571k.g(qVar).P();
                C5583s.a(qVar);
                return Boolean.TRUE;
            default:
                X0.e eVar2 = (X0.e) obj;
                long j10 = ((C2558y) ((p506z0.D1) obj2).getValue()).f23313a;
                if (!C2558y.c(j10, C2558y.f23311i)) {
                    X0.e.u1(eVar2, j10, 0L, 0L, 0.0f, 0, 126);
                }
                return Unit.f62964a;
        }
    }
}
