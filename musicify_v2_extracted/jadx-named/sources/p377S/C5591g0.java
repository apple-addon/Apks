package p377S;

import androidx.lifecycle.C9163d0;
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
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p343Q7.C4746e;
import p438V0.C7017y;
import p478X0.InterfaceC7568e;
import p660gk.C18831z;
import p740l0.C20052b1;
import p785o0.C20936f;
import p785o0.C20947q;
import p786o1.C21008k;
import p786o1.C21024s;
import p786o1.InterfaceC20971L0;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25516D1;
import p985z1.C25665X;
import p985z1.C25672c;

/* JADX INFO: renamed from: S.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5591g0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19009a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19010b;

    public /* synthetic */ C5591g0(Object obj, int i10) {
        this.f19009a = i10;
        this.f19010b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f19010b;
        switch (this.f19009a) {
            case 0:
                InterfaceC20971L0 interfaceC20971L0 = (InterfaceC20971L0) obj;
                C19981l.m26523e(interfaceC20971L0, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode");
                ((AbstractC5594h0) obj2).f19018L = ((AbstractC5594h0) interfaceC20971L0).f19019M;
                return Boolean.FALSE;
            case 1:
                C25549S DisposableEffect = (C25549S) obj;
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                ((PlaylistEditFragment) obj2).m15525y1().resetPreviewState();
                return new PlaylistEditFragment.C10879g();
            case 2:
                C4746e c4746e = (C4746e) obj;
                int i10 = MainActivity.f41689n1;
                C9163d0 c9163d0 = ((MainActivity) obj2).f41695g1;
                if (c4746e != null) {
                    ((ActionBannerViewModel) c9163d0.getValue()).postActionBanner(c4746e);
                } else {
                    ((ActionBannerViewModel) c9163d0.getValue()).dismissBanner();
                }
                return Unit.f64582a;
            case 3:
                AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity = (AccountSettingsSubscriptionActivity) obj2;
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionActivity.f50479S0;
                if ((manageSubscriptionsBaseVM != null ? manageSubscriptionsBaseVM.getPageResultIntent() : null) != null) {
                    ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2 = accountSettingsSubscriptionActivity.f50479S0;
                    accountSettingsSubscriptionActivity.setResult(-1, manageSubscriptionsBaseVM2 != null ? manageSubscriptionsBaseVM2.getPageResultIntent() : null);
                }
                return Unit.f64582a;
            case 4:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((ActivityViewModel) ((RestrictionsSettingsFragment) obj2).f50839b.getValue()).setAndPostAttributeChange(45, bool);
                return Unit.f64582a;
            case 5:
                return ServiceProductViewKt.ServiceProductView$lambda$4$lambda$3$lambda$2((PageViewContents.DisplayPage.ServiceProduct.Action) obj2, (C18831z) obj);
            case 6:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                ((C20052b1) obj2).f64776U.f66399l.setValue(bool2);
                return Unit.f64582a;
            case 7:
                String str = ((C25672c) obj).f88265b;
                C20947q c20947q = (C20947q) obj2;
                C20947q.a aVar = c20947q.f68108b0;
                if (aVar == null) {
                    C20947q.a aVar2 = new C20947q.a(c20947q.f68097L, str);
                    C20936f c20936f = new C20936f(str, c20947q.f68098M, c20947q.f68099Q, c20947q.f68100T, c20947q.f68101U, c20947q.f68102V, c20947q.f68103W);
                    c20936f.m27532d(c20947q.m27541r2().f68013i);
                    aVar2.f68112d = c20936f;
                    c20947q.f68108b0 = aVar2;
                } else if (!C19981l.m26521c(str, aVar.f68110b)) {
                    aVar.f68110b = str;
                    C20936f c20936f2 = aVar.f68112d;
                    if (c20936f2 != null) {
                        C25665X c25665x = c20947q.f68098M;
                        AbstractC0751f.a aVar3 = c20947q.f68099Q;
                        int i11 = c20947q.f68100T;
                        boolean z10 = c20947q.f68101U;
                        int i12 = c20947q.f68102V;
                        int i13 = c20947q.f68103W;
                        c20936f2.f68005a = str;
                        c20936f2.f68006b = c25665x;
                        c20936f2.f68007c = aVar3;
                        c20936f2.f68008d = i11;
                        c20936f2.f68009e = z10;
                        c20936f2.f68010f = i12;
                        c20936f2.f68011g = i13;
                        c20936f2.f68023s = (c20936f2.f68023s << 2) | 2;
                        c20936f2.m27531c();
                    }
                }
                C21008k.m27770g(c20947q).m27572Q();
                C21008k.m27770g(c20947q).m27571P();
                C21024s.m27795a(c20947q);
                return Boolean.TRUE;
            default:
                InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                long j10 = ((C7017y) ((InterfaceC25516D1) obj2).getValue()).f23614a;
                if (!C7017y.m9470c(j10, C7017y.f23612i)) {
                    InterfaceC7568e.m10047u1(interfaceC7568e, j10, 0L, 0L, 0.0f, 0, 126);
                }
                return Unit.f64582a;
        }
    }
}
