package p170I;

import ai.C8537n;
import android.content.Intent;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20644s;
import p089E1.C0953M;
import p128Fj.C1466o;
import p262M9.C3671p;
import p293O.C4237o0;
import p334Pj.C4677c;
import p334Pj.C4686l;
import p408Ta.EnumC6405e;
import p429Ua.C6681F;
import p728k5.C19675a;
import p728k5.InterfaceC19679e;
import p803oi.InterfaceC21222a;
import p843r2.C22902c;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: I.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2162x0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7004a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7005b;

    public /* synthetic */ C2162x0(Object obj, int i10) {
        this.f7004a = i10;
        this.f7005b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        float f10;
        boolean z10 = true;
        Object obj = this.f7005b;
        switch (this.f7004a) {
            case 0:
                C2046C0 c2046c0 = (C2046C0) obj;
                if (C19981l.m26521c(c2046c0.f6625d.getValue(), c2046c0.f6622a.f6777b.getValue()) && c2046c0.f6628g.mo31952m() == Long.MIN_VALUE && !((Boolean) c2046c0.f6629h.getValue()).booleanValue()) {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 1:
                return (C4237o0.a) C4686l.m6973b(((C4677c) obj).mo6936B());
            case 2:
                int i10 = C6681F.g.f22592a[((EnumC6405e) obj).ordinal()];
                if (i10 == 1 || i10 == 2) {
                    f10 = 0.2f;
                } else {
                    if (i10 != 3 && i10 != 4) {
                        throw new C8537n();
                    }
                    f10 = 0.3f;
                }
                return Float.valueOf(f10);
            case 3:
                int i11 = IcloudMemberInviteOptionsFragment.f44656f;
                ((IcloudMemberInviteOptionsFragment) obj).f44657e.setValue(Boolean.FALSE);
                return Unit.f64582a;
            case 4:
                int i12 = AlbumFragment.f39787a0;
                ((AlbumFragment) obj).onOptionsItemSelected(new MenuItemC12124b0(R.id.share_menu_item));
                return Unit.f64582a;
            case 5:
                int i13 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                C3671p.m5699p(C0953M.m1666g(accountSettingsFragment), R.id.social_onboarding_profile_setup, C22902c.m29230a(new Pair(Event.PAGE_CONTEXT, accountSettingsFragment.getMetricPageContext())), accountSettingsFragment.f50625b, null, 8);
                return Unit.f64582a;
            case 6:
                int i14 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                internalDebugSettingsFragment.m19003w1(R.string.debug_capture_logs_saved, R.string.debug_capture_logs_failed, new C1466o(7), new InternalDebugSettingsFragment.C14895f(2, null));
                return Unit.f64582a;
            case 7:
                int i15 = SocialProfileFollowRequestsFragment.f51430b;
                ((SocialProfileFollowRequestsFragment) obj).m19140r1().approveAll();
                return Unit.f64582a;
            case 8:
                ((C19960B) obj).f64583a = true;
                return Unit.f64582a;
            case 9:
                InterfaceC19679e interfaceC19679e = (InterfaceC19679e) obj;
                interfaceC19679e.getLifecycle().mo12769a(new C19675a(interfaceC19679e));
                return Unit.f64582a;
            case 10:
                return Float.valueOf(((Number) ((InterfaceC25516D1) obj).getValue()).floatValue());
            default:
                AbstractC20644s abstractC20644s = (AbstractC20644s) obj;
                abstractC20644s.mo27211i1().saveAndFinish();
                Intent intentPutExtra = new Intent().putExtra("appWidgetId", abstractC20644s.f67070a);
                C19981l.m26524f(intentPutExtra, "putExtra(...)");
                ActivityC9033t activity = abstractC20644s.getActivity();
                if (activity != null) {
                    activity.setResult(-1, intentPutExtra);
                }
                ActivityC9033t activity2 = abstractC20644s.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                return Unit.f64582a;
        }
    }
}
