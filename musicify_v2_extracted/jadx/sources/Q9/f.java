package Q9;

import E1.M;
import Sb.C2266q1;
import Sb.C2279s1;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import kotlin.Unit;
import p031b7.C3064b;
import p031b7.C3071i;
import p233l0.b1;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15749b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f15748a = i10;
        this.f15749b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f15749b;
        switch (this.f15748a) {
            case 0:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 1:
                C3064b c3064b = (C3064b) obj;
                return new C3071i(c3064b.f35245a, c3064b.f35250f, (InterfaceC6589a) c3064b.f35249e.getValue(), C3064b.f35243g, C3064b.f35244h);
            case 2:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                ((View) obj).setBackgroundColor(0);
                return Unit.f62964a;
            case 3:
                int i10 = AlbumPageFragment.f39671k;
                return ((AlbumPageFragment) obj).y1().peekAutoPlay();
            case 4:
                return ((com.apple.android.music.foothill.impl.a) obj).getClass().getSimpleName().concat("-StoreApi");
            case 5:
                return ListenNowFragment.v1((ListenNowFragment) obj);
            case 6:
                String str = PlayerSongViewFragment.f46687t0;
                ((PlayerSongViewFragment) obj).M1(1.0f, 1, 1);
                return Unit.f62964a;
            case 7:
                int i11 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                M9.p.p(M.g(accountSettingsFragment), R.id.settings_manage_subscription, null, accountSettingsFragment.f49257b, null, 10);
                return Unit.f62964a;
            case 8:
                C2279s1 c2279s1 = ((SocialEditProfileOptionsFragment) obj).f50044f;
                if (c2279s1 != null) {
                    C2266q1.b(c2279s1.f20447a, c2279s1.f20451e);
                }
                return Unit.f62964a;
            default:
                return M.c.a((b1) obj);
        }
    }
}
