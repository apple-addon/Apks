package Sb;

import I.C1257p;
import Nj.C1699g;
import V.InterfaceC2523n;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.replayinapp.ReplayShareViewModel;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment;
import com.apple.android.music.songcredits2.SongCreditsFragment;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import p195j3.C5086f;
import p195j3.C5088h;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sb.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2307w1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20528b;

    public /* synthetic */ C2307w1(Object obj, int i10) {
        this.f20527a = i10;
        this.f20528b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        p089e.y yVarM0;
        switch (this.f20527a) {
            case 0:
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) this.f20528b;
                interfaceC7000t0.setValue(Boolean.valueOf(!((Boolean) interfaceC7000t0.getValue()).booleanValue()));
                return Unit.f62964a;
            case 1:
                int i10 = IcloudMemberInviteOptionsFragment.f43438f;
                ((IcloudMemberInviteOptionsFragment) this.f20528b).finish();
                return Unit.f62964a;
            case 2:
                InterfaceC2523n interfaceC2523n = (InterfaceC2523n) p042bi.v.m0(((V.Z) this.f20528b).i().h());
                return Integer.valueOf(interfaceC2523n != null ? interfaceC2523n.getIndex() : 0);
            case 3:
                return Boolean.valueOf(PlaylistEditViewModel.onEditPlaylistStateChanged$lambda$10((PlaylistEditViewModel) this.f20528b));
            case 4:
                return Float.valueOf(((Float) this.f20528b).floatValue() / 100.0f);
            case 5:
                com.apple.android.music.search.d dVar = SearchLandingFragment.l;
                return new Ga.c((SearchLandingFragment) this.f20528b);
            case 6:
                int i11 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) this.f20528b;
                M9.p.p(E1.M.g(accountSettingsFragment), R.id.settings_sdk_linked_apps, null, accountSettingsFragment.f49257b, null, 10);
                return Unit.f62964a;
            case 7:
                ActivityC2871t activity = ((SocialProfileFollowRequestsFragment) this.f20528b).getActivity();
                if (activity != null && (yVarM0 = activity.m0()) != null) {
                    yVarM0.d();
                }
                return Unit.f62964a;
            case 8:
                return A.b.e("loadUserProfileWithHandleSuggestion() - Error loading handle suggestions: ", ((Exception) this.f20528b).getMessage());
            case 9:
                ((SongCreditsFragment) this.f20528b).onOptionsItemSelected(new MenuItemC3531b0(R.id.action_overflow));
                return Unit.f62964a;
            case 10:
                C5088h c5088h = (C5088h) this.f20528b;
                long jLongValue = ((Number) c5088h.f60070e.invoke()).longValue();
                kotlin.jvm.internal.E e10 = new kotlin.jvm.internal.E();
                kotlin.jvm.internal.E e11 = new kotlin.jvm.internal.E();
                synchronized (c5088h.f60072g) {
                    e10.f62968a = jLongValue - c5088h.f60074j;
                    e11.f62968a = com.google.android.exoplayer2.C.NANOS_PER_SECOND / ((long) c5088h.f60073h);
                    Unit unit = Unit.f62964a;
                }
                C1699g.c(c5088h.f60066a, null, null, new C5086f(e10, e11, c5088h, jLongValue, null), 3);
                return Unit.f62964a;
            case 11:
                ((AtomicInteger) this.f20528b).decrementAndGet();
                return Unit.f62964a;
            case 12:
                C1257p c1257p = p311p0.X.f67568a;
                return new U0.c(((U0.c) ((p506z0.D1) this.f20528b).getValue()).f21743a);
            case 13:
                p263mc.H h3 = (p263mc.H) this.f20528b;
                String str = h3.f65232b;
                p263mc.O.k(p263mc.O.f65263a, h3.f65234d, 0, false, 6);
                return Unit.f62964a;
            default:
                int i12 = ReplayInAppFragment.f48404e;
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) this.f20528b;
                replayInAppFragment.dismissAlertDialog();
                ((ReplayShareViewModel) replayInAppFragment.f48406b.getValue()).cancelDownloading();
                return Unit.f62964a;
        }
    }
}
