package p388Sa;

import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.settings.fragment.C14795b;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.settings2.model.NotificationsSettingsViewModel;
import com.apple.android.music.settings2.model.PinViewModel;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0278A;
import p087E.C0911a;
import p089E1.C0953M;
import p118F9.C1355a;
import p118F9.C1361g;
import p170I.C2046C0;
import p262M9.C3671p;
import p292Nj.C4101g;
import p295O1.C4298l;
import p438V0.InterfaceC6967M;
import p757m1.AbstractC20556y0;
import p792o7.C21062E;
import p803oi.InterfaceC21233l;
import p920w0.C23953M4;

/* JADX INFO: renamed from: Sa.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5773J implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19460a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19461b;

    public /* synthetic */ C5773J(Object obj, int i10) {
        this.f19460a = i10;
        this.f19461b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f19461b;
        switch (this.f19460a) {
            case 0:
                return NotificationsSettingsViewModel.getPreferenceItems$lambda$11$lambda$10((NotificationsSettingsViewModel) obj2, ((Boolean) obj).booleanValue());
            case 1:
                Album album = (Album) obj;
                int i10 = AlbumPageFragment.f40849k;
                C19981l.m26525g(album, "album");
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj2;
                C21062E c21062eM15608z1 = albumPageFragment.m15608z1();
                Bundle arguments = albumPageFragment.getArguments();
                c21062eM15608z1.getClass();
                CollectionItemView collectionItemView = album.toCollectionItemView(arguments);
                C1355a c1355aM27826G0 = C21062E.m27826G0(arguments);
                BaseActivity baseActivityM16067K = c21062eM15608z1.m16067K();
                C19981l.m26524f(baseActivityM16067K, "getContext(...)");
                C13606L0.m17219N(collectionItemView, c1355aM27826G0, baseActivityM16067K, false, null);
                return Unit.f64582a;
            case 2:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                System.identityHashCode(accountSettingsSubscriptionFragment.f50498g);
                System.identityHashCode(accountSettingsSubscriptionFragment);
                C4101g.m6221c(C0911a.m1575g(accountSettingsSubscriptionFragment), null, null, new C14795b(accountSettingsSubscriptionFragment, null), 3);
                return Unit.f64582a;
            case 3:
                String pin = (String) obj;
                int i11 = SettingsFragment.f50859Y;
                C19981l.m26525g(pin, "pin");
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                ((PinViewModel) settingsFragment.f50871c.getValue()).onPinEntered(pin, new C0278A(settingsFragment, 6));
                return Unit.f64582a;
            case 4:
                String moduleType = (String) obj;
                C19981l.m26525g(moduleType, "moduleType");
                int i12 = SocialProfileFragment.f51437g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj2;
                Bundle bundleM2291d = C1361g.m2291d("KEY_SOCIAL_PROFILE_MODULE_TYPE", moduleType);
                bundleM2291d.putString("key_profile_id", socialProfileFragment.m19142t1().getProfileId());
                C3671p.m5699p(C0953M.m1666g(socialProfileFragment), R.id.action_social_profile_room, bundleM2291d, null, null, 12);
                return Unit.f64582a;
            case 5:
                ((AbstractC20556y0.a) obj).m27094h((AbstractC20556y0) obj2, 0, 0, 0.0f);
                return Unit.f64582a;
            case 6:
                C4298l c4298l = (C4298l) obj;
                C23953M4 c23953m4 = (C23953M4) obj2;
                c23953m4.f80171k.mo31949f((int) (c4298l.f14589a >> 32));
                c23953m4.f80172l.mo31949f((int) (c4298l.f14589a & 4294967295L));
                return Unit.f64582a;
            default:
                ((InterfaceC6967M) obj).mo9354r(((Number) ((C2046C0.d) obj2).f6649h.getValue()).floatValue());
                return Unit.f64582a;
        }
    }
}
