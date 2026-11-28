package Ba;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment;
import com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment;
import kotlin.Unit;
import p233l0.C5305t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class O implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1041b;

    public /* synthetic */ O(Object obj, int i10) {
        this.f1040a = i10;
        this.f1041b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f1041b;
        switch (this.f1040a) {
            case 0:
                M9.p.d((Context) obj, R.id.action_account_settings, null, 6);
                return Unit.f62964a;
            case 1:
                return (Integer) ((Wb.s) obj).f24947a.getValue();
            case 2:
                ((p308oi.l) obj).invoke(Boolean.FALSE);
                return Unit.f62964a;
            case 3:
                return Boolean.valueOf(((LibraryComposeContentFragment) obj).getLibraryViewModel().isServiceDownloading());
            case 4:
                int i10 = AudioQualitySettingsFragment.f49321f;
                ((AudioQualitySettingsFragment) obj).s1(com.apple.android.music.settings2.model.a.WIFI);
                return Unit.f62964a;
            case 5:
                FollowFriendsStepFragment followFriendsStepFragment = (FollowFriendsStepFragment) obj;
                if (followFriendsStepFragment.i1()) {
                    followFriendsStepFragment.dismiss();
                } else {
                    M9.p.p(E1.M.g(followFriendsStepFragment), R.id.social_onboarding_privacy_setup, Yb.e.f1(followFriendsStepFragment), null, null, 12);
                }
                return Unit.f62964a;
            default:
                ((C5305t) obj).f63374Y.p();
                return Boolean.TRUE;
        }
    }
}
