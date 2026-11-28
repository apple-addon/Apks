package Yb;

import N8.q;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p233l0.U0;
import p233l0.b1;
import p493y7.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26920b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f26919a = i10;
        this.f26920b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f26920b;
        switch (this.f26919a) {
            case 0:
                return new PageRenderEvent((e) obj);
            case 1:
                H.c cVar = H.c.f84926a;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                View view = albumPageFragment.getView();
                int i10 = AlbumPageFragment.f39671k;
                albumPageFragment.A1(cVar, view, albumPageFragment.y1().getData());
                return Unit.f62964a;
            case 2:
                int i11 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                String string = accountSettingsFragment.getString(R.string.account_payment_information);
                l.f(string, "getString(...)");
                C4609h0.h(accountSettingsFragment, string, "edit-address");
                return Unit.f62964a;
            case 3:
                return ProfileEditViewModel.updateSharedPreferencesForImage$lambda$22((Exception) obj);
            case 4:
                com.apple.android.music.metrics.c.h((q) obj, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DISMISS, "Close", null, null, null, null, null, null, 992);
                return Unit.f62964a;
            default:
                return M.c.a((b1) obj) != null ? U0.f63119b : U0.f63118a;
        }
    }
}
