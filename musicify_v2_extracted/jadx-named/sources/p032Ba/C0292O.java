package p032Ba;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment;
import com.apple.android.music.settings2.model.EnumC15099a;
import com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment;
import kotlin.Unit;
import p089E1.C0953M;
import p262M9.C3671p;
import p469Wb.C7456s;
import p508Yb.AbstractC7971e;
import p740l0.C20101t;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ba.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0292O implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1022a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1023b;

    public /* synthetic */ C0292O(Object obj, int i10) {
        this.f1022a = i10;
        this.f1023b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f1023b;
        switch (this.f1022a) {
            case 0:
                C3671p.m5687d((Context) obj, R.id.action_account_settings, null, 6);
                return Unit.f64582a;
            case 1:
                return (Integer) ((C7456s) obj).f25282a.getValue();
            case 2:
                ((InterfaceC21233l) obj).invoke(Boolean.FALSE);
                return Unit.f64582a;
            case 3:
                return Boolean.valueOf(((LibraryComposeContentFragment) obj).getLibraryViewModel().isServiceDownloading());
            case 4:
                int i10 = AudioQualitySettingsFragment.f50690f;
                ((AudioQualitySettingsFragment) obj).m18997s1(EnumC15099a.WIFI);
                return Unit.f64582a;
            case 5:
                FollowFriendsStepFragment followFriendsStepFragment = (FollowFriendsStepFragment) obj;
                if (followFriendsStepFragment.m19148i1()) {
                    followFriendsStepFragment.dismiss();
                } else {
                    C3671p.m5699p(C0953M.m1666g(followFriendsStepFragment), R.id.social_onboarding_privacy_setup, AbstractC7971e.m10417f1(followFriendsStepFragment), null, null, 12);
                }
                return Unit.f64582a;
            default:
                ((C20101t) obj).f64997Y.m28123p();
                return Boolean.TRUE;
        }
    }
}
