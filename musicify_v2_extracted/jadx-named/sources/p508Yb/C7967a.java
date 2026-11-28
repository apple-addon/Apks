package p508Yb;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p252M.C3565c;
import p282N8.InterfaceC3945q;
import p740l0.C20036U0;
import p740l0.C20052b1;
import p803oi.InterfaceC21222a;
import p970y7.InterfaceC25297H;

/* JADX INFO: renamed from: Yb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7967a implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27285a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27286b;

    public /* synthetic */ C7967a(Object obj, int i10) {
        this.f27285a = i10;
        this.f27286b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f27286b;
        switch (this.f27285a) {
            case 0:
                return new PageRenderEvent((AbstractC7971e) obj);
            case 1:
                InterfaceC25297H.c cVar = InterfaceC25297H.c.f86813a;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                View view = albumPageFragment.getView();
                int i10 = AlbumPageFragment.f40849k;
                albumPageFragment.m15599A1(cVar, view, albumPageFragment.m15607y1().getData());
                return Unit.f64582a;
            case 2:
                int i11 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                String string = accountSettingsFragment.getString(R.string.account_payment_information);
                C19981l.m26524f(string, "getString(...)");
                C17167h0.m21480h(accountSettingsFragment, string, "edit-address");
                return Unit.f64582a;
            case 3:
                return ProfileEditViewModel.updateSharedPreferencesForImage$lambda$22((Exception) obj);
            case 4:
                C13332c.m16937h((InterfaceC3945q) obj, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DISMISS, "Close", null, null, null, null, null, null, 992);
                return Unit.f64582a;
            default:
                return C3565c.m5479a((C20052b1) obj) != null ? C20036U0.f64740b : C20036U0.f64739a;
        }
    }
}
