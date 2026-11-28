package I;

import O.C1767o0;
import Ta.EnumC2380e;
import android.content.Intent;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment;
import kotlin.Pair;
import kotlin.Unit;
import p263mc.AbstractC5499s;
import p506z0.D1;

/* JADX INFO: renamed from: I.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1273x0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6937b;

    public /* synthetic */ C1273x0(Object obj, int i10) {
        this.f6936a = i10;
        this.f6937b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        float f10;
        boolean z10 = true;
        Object obj = this.f6937b;
        switch (this.f6936a) {
            case 0:
                C0 c10 = (C0) obj;
                if (kotlin.jvm.internal.l.c(c10.f6561d.getValue(), c10.f6558a.f6712b.getValue()) && c10.f6564g.m() == Long.MIN_VALUE && !((Boolean) c10.f6565h.getValue()).booleanValue()) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 1:
                return (C1767o0.a) Pj.l.b(((Pj.c) obj).B());
            case 2:
                int i10 = Ua.F.g.f22306a[((EnumC2380e) obj).ordinal()];
                if (i10 == 1 || i10 == 2) {
                    f10 = 0.2f;
                } else {
                    if (i10 != 3 && i10 != 4) {
                        throw new p020ai.n();
                    }
                    f10 = 0.3f;
                }
                return Float.valueOf(f10);
            case 3:
                int i11 = IcloudMemberInviteOptionsFragment.f43438f;
                ((IcloudMemberInviteOptionsFragment) obj).f43439e.setValue(Boolean.FALSE);
                return Unit.f62964a;
            case 4:
                int i12 = AlbumFragment.f38618a0;
                ((AlbumFragment) obj).onOptionsItemSelected(new MenuItemC3531b0(R.id.share_menu_item));
                return Unit.f62964a;
            case 5:
                int i13 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                M9.p.p(E1.M.g(accountSettingsFragment), R.id.social_onboarding_profile_setup, p352r2.c.a(new Pair(Event.PAGE_CONTEXT, accountSettingsFragment.getMetricPageContext())), accountSettingsFragment.f49257b, null, 8);
                return Unit.f62964a;
            case 6:
                int i14 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                internalDebugSettingsFragment.w1(R.string.debug_capture_logs_saved, R.string.debug_capture_logs_failed, new Fj.o(7), new InternalDebugSettingsFragment.f(2, null));
                return Unit.f62964a;
            case 7:
                int i15 = SocialProfileFollowRequestsFragment.f50059b;
                ((SocialProfileFollowRequestsFragment) obj).r1().approveAll();
                return Unit.f62964a;
            case 8:
                ((kotlin.jvm.internal.B) obj).f62965a = true;
                return Unit.f62964a;
            case 9:
                p218k5.e eVar = (p218k5.e) obj;
                eVar.getLifecycle().a(new p218k5.a(eVar));
                return Unit.f62964a;
            case 10:
                return Float.valueOf(((Number) ((D1) obj).getValue()).floatValue());
            default:
                AbstractC5499s abstractC5499s = (AbstractC5499s) obj;
                abstractC5499s.i1().saveAndFinish();
                Intent intentPutExtra = new Intent().putExtra("appWidgetId", abstractC5499s.f65416a);
                kotlin.jvm.internal.l.f(intentPutExtra, "putExtra(...)");
                ActivityC2871t activity = abstractC5499s.getActivity();
                if (activity != null) {
                    activity.setResult(-1, intentPutExtra);
                }
                ActivityC2871t activity2 = abstractC5499s.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                return Unit.f62964a;
        }
    }
}
