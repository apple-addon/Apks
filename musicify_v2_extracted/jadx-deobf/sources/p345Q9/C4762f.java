package p345Q9;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.foothill.impl.C12379a;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import kotlin.Unit;
import p089E1.C0953M;
import p252M.C3565c;
import p262M9.C3671p;
import p389Sb.C6124q1;
import p389Sb.C6138s1;
import p565b7.C9821b;
import p565b7.C9828i;
import p740l0.C20052b1;
import p803oi.InterfaceC21222a;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: Q9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4762f implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15944a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15945b;

    public /* synthetic */ C4762f(Object obj, int i10) {
        this.f15944a = i10;
        this.f15945b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f15945b;
        switch (this.f15944a) {
            case 0:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 1:
                C9821b c9821b = (C9821b) obj;
                return new C9828i(c9821b.f35792a, c9821b.f35797f, (InterfaceC24474a) c9821b.f35796e.getValue(), C9821b.f35790g, C9821b.f35791h);
            case 2:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                ((View) obj).setBackgroundColor(0);
                return Unit.f64582a;
            case 3:
                int i10 = AlbumPageFragment.f40849k;
                return ((AlbumPageFragment) obj).m15607y1().peekAutoPlay();
            case 4:
                return ((C12379a) obj).getClass().getSimpleName().concat("-StoreApi");
            case 5:
                return ListenNowFragment.m16822v1((ListenNowFragment) obj);
            case 6:
                String str = PlayerSongViewFragment.f47959t0;
                ((PlayerSongViewFragment) obj).m17444M1(1.0f, 1, 1);
                return Unit.f64582a;
            case 7:
                int i11 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                C3671p.m5699p(C0953M.m1666g(accountSettingsFragment), R.id.settings_manage_subscription, null, accountSettingsFragment.f50625b, null, 10);
                return Unit.f64582a;
            case 8:
                C6138s1 c6138s1 = ((SocialEditProfileOptionsFragment) obj).f51415f;
                if (c6138s1 != null) {
                    C6124q1.m8438b(c6138s1.f20709a, c6138s1.f20713e);
                }
                return Unit.f64582a;
            default:
                return C3565c.m5479a((C20052b1) obj);
        }
    }
}
