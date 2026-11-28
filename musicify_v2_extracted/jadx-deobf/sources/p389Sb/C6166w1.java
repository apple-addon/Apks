package p389Sb;

import androidx.fragment.app.ActivityC9033t;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment;
import com.apple.android.music.songcredits2.SongCreditsFragment;
import com.google.android.exoplayer2.C16311C;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.internal.C19963E;
import mc.C20611H;
import mc.C20618O;
import p000A.C0001b;
import p089E1.C0953M;
import p140Ga.C1628c;
import p170I.C2137p;
import p262M9.C3671p;
import p292Nj.C4101g;
import p419U0.C6543c;
import p437V.C6924Z;
import p437V.InterfaceC6942n;
import p609e.C18214y;
import p705j3.C19279f;
import p705j3.C19281h;
import p803oi.InterfaceC21222a;
import p807p0.C21319X;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.w1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6166w1 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20789a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20790b;

    public /* synthetic */ C6166w1(Object obj, int i10) {
        this.f20789a = i10;
        this.f20790b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C18214y c18214yMo12349m0;
        switch (this.f20789a) {
            case 0:
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) this.f20790b;
                interfaceC25623t0.setValue(Boolean.valueOf(!((Boolean) interfaceC25623t0.getValue()).booleanValue()));
                return Unit.f64582a;
            case 1:
                int i10 = IcloudMemberInviteOptionsFragment.f44656f;
                ((IcloudMemberInviteOptionsFragment) this.f20790b).finish();
                return Unit.f64582a;
            case 2:
                InterfaceC6942n interfaceC6942n = (InterfaceC6942n) C10083v.m14457m0(((C6924Z) this.f20790b).m9318i().mo9285h());
                return Integer.valueOf(interfaceC6942n != null ? interfaceC6942n.getIndex() : 0);
            case 3:
                return Boolean.valueOf(PlaylistEditViewModel.onEditPlaylistStateChanged$lambda$10((PlaylistEditViewModel) this.f20790b));
            case 4:
                return Float.valueOf(((Float) this.f20790b).floatValue() / 100.0f);
            case 5:
                C14660d c14660d = SearchLandingFragment.f50202l;
                return new C1628c((SearchLandingFragment) this.f20790b);
            case 6:
                int i11 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) this.f20790b;
                C3671p.m5699p(C0953M.m1666g(accountSettingsFragment), R.id.settings_sdk_linked_apps, null, accountSettingsFragment.f50625b, null, 10);
                return Unit.f64582a;
            case 7:
                ActivityC9033t activity = ((SocialProfileFollowRequestsFragment) this.f20790b).getActivity();
                if (activity != null && (c18214yMo12349m0 = activity.mo12349m0()) != null) {
                    c18214yMo12349m0.m24234d();
                }
                return Unit.f64582a;
            case 8:
                return C0001b.m5e("loadUserProfileWithHandleSuggestion() - Error loading handle suggestions: ", ((Exception) this.f20790b).getMessage());
            case 9:
                ((SongCreditsFragment) this.f20790b).onOptionsItemSelected(new MenuItemC12124b0(R.id.action_overflow));
                return Unit.f64582a;
            case 10:
                C19281h c19281h = (C19281h) this.f20790b;
                long jLongValue = ((Number) c19281h.f61640e.invoke()).longValue();
                C19963E c19963e = new C19963E();
                C19963E c19963e2 = new C19963E();
                synchronized (c19281h.f61642g) {
                    c19963e.f64586a = jLongValue - c19281h.f61644j;
                    c19963e2.f64586a = C16311C.NANOS_PER_SECOND / ((long) c19281h.f61643h);
                    Unit unit = Unit.f64582a;
                }
                C4101g.m6221c(c19281h.f61636a, null, null, new C19279f(c19963e, c19963e2, c19281h, jLongValue, null), 3);
                return Unit.f64582a;
            case 11:
                ((AtomicInteger) this.f20790b).decrementAndGet();
                return Unit.f64582a;
            case 12:
                C2137p c2137p = C21319X.f69248a;
                return new C6543c(((C6543c) ((InterfaceC25516D1) this.f20790b).getValue()).f22019a);
            case 13:
                C20611H c20611h = (C20611H) this.f20790b;
                String str = c20611h.f66884b;
                C20618O.m27182k(C20618O.f66915a, c20611h.f66886d, 0, false, 6);
                return Unit.f64582a;
            default:
                int i12 = ReplayInAppFragment.f49762e;
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) this.f20790b;
                replayInAppFragment.dismissAlertDialog();
                ((ReplayShareViewModel) replayInAppFragment.f49764b.getValue()).cancelDownloading();
                return Unit.f64582a;
        }
    }
}
