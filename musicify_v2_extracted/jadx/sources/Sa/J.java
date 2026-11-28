package Sa;

import I.C0;
import Nj.C1699g;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.L0;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.settings2.model.NotificationsSettingsViewModel;
import com.apple.android.music.settings2.model.PinViewModel;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import kotlin.Unit;
import p252m1.y0;
import p446w0.M4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class J implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19214b;

    public /* synthetic */ J(Object obj, int i10) {
        this.f19213a = i10;
        this.f19214b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f19214b;
        switch (this.f19213a) {
            case 0:
                return NotificationsSettingsViewModel.getPreferenceItems$lambda$11$lambda$10((NotificationsSettingsViewModel) obj2, ((Boolean) obj).booleanValue());
            case 1:
                Album album = (Album) obj;
                int i10 = AlbumPageFragment.f39671k;
                kotlin.jvm.internal.l.g(album, "album");
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                p297o7.E eZ1 = albumPageFragment.z1();
                Bundle arguments = albumPageFragment.getArguments();
                eZ1.getClass();
                CollectionItemView collectionItemView = album.toCollectionItemView(arguments);
                F9.a aVarG0 = p297o7.E.G0(arguments);
                BaseActivity baseActivityK = eZ1.K();
                kotlin.jvm.internal.l.f(baseActivityK, "getContext(...)");
                L0.N(collectionItemView, aVarG0, baseActivityK, false, null);
                return Unit.f62964a;
            case 2:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                System.identityHashCode(accountSettingsSubscriptionFragment.f49131g);
                System.identityHashCode(accountSettingsSubscriptionFragment);
                C1699g.c(E.a.g(accountSettingsSubscriptionFragment), null, null, new com.apple.android.music.settings.fragment.b(accountSettingsSubscriptionFragment, null), 3);
                return Unit.f62964a;
            case 3:
                String pin = (String) obj;
                int i11 = SettingsFragment.f49489Y;
                kotlin.jvm.internal.l.g(pin, "pin");
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                ((PinViewModel) settingsFragment.f49501c.getValue()).onPinEntered(pin, new Ba.A(settingsFragment, 6));
                return Unit.f62964a;
            case 4:
                String moduleType = (String) obj;
                kotlin.jvm.internal.l.g(moduleType, "moduleType");
                int i12 = SocialProfileFragment.f50066g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj2;
                Bundle bundleD = F9.g.d("KEY_SOCIAL_PROFILE_MODULE_TYPE", moduleType);
                bundleD.putString("key_profile_id", socialProfileFragment.t1().getProfileId());
                M9.p.p(E1.M.g(socialProfileFragment), R.id.action_social_profile_room, bundleD, null, null, 12);
                return Unit.f62964a;
            case 5:
                ((y0.a) obj).h((y0) obj2, 0, 0, 0.0f);
                return Unit.f62964a;
            case 6:
                O1.l lVar = (O1.l) obj;
                M4 m10 = (M4) obj2;
                m10.f78394k.f((int) (lVar.f14406a >> 32));
                m10.l.f((int) (lVar.f14406a & 4294967295L));
                return Unit.f62964a;
            default:
                ((V0.M) obj).r(((Number) ((C0.d) obj2).f6585h.getValue()).floatValue());
                return Unit.f62964a;
        }
    }
}
