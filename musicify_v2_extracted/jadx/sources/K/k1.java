package K;

import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.social.viewmodel.SocialProfileViewModel;
import kotlin.Unit;
import p024b0.T1;
import p331q0.C5765j;
import p506z0.C7012z0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9724b;

    public /* synthetic */ k1(Object obj, int i10) {
        this.f9723a = i10;
        this.f9724b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        float fA;
        Object obj = this.f9724b;
        switch (this.f9723a) {
            case 0:
                return Float.valueOf(((m1) obj).f9745L.f9759a.p());
            case 1:
                T1 t9 = (T1) obj;
                C7015c c7015c = t9.f34377b;
                p507z1.Q q2 = (p507z1.Q) t9.f34376a.getValue();
                return Boolean.valueOf(kotlin.jvm.internal.l.c(c7015c, q2 != null ? q2.f86313a.f86303a : null));
            case 2:
                return PlaylistFragment.t1((PlaylistFragment) obj);
            case 3:
                ((LibraryDetailsPageFragment) obj).onOptionsItemSelected(new MenuItemC3531b0(R.id.favorite_artist_item));
                return Unit.f62964a;
            case 4:
                int i10 = SettingsFragment.f49489Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                M9.p.p(E1.M.g(settingsFragment), R.id.settings_manage_downloaded_content, null, settingsFragment.f49502d, null, 10);
                return Unit.f62964a;
            case 5:
                int i11 = SocialProfileFragment.f50066g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                socialProfileFragment.v1(false);
                socialProfileFragment.t1().blockProfile();
                return Unit.f62964a;
            case 6:
                return Boolean.valueOf(((p1) obj).f9759a.p() == 0);
            case 7:
                return F9.j.c("reload(): could not resolve handle=", ((SocialProfileViewModel) obj).handle, " to a profileId");
            default:
                C5765j c5765j = (C5765j) obj;
                float fC = c5765j.b().c(c5765j.f69205e.getValue());
                float fC2 = c5765j.b().c(c5765j.f69206f.getValue()) - fC;
                float fAbs = Math.abs(fC2);
                if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
                    fA = 1.0f;
                } else {
                    C7012z0 c7012z0 = c5765j.f69207g;
                    if (Float.isNaN(c7012z0.a())) {
                        throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
                    }
                    fA = (c7012z0.a() - fC) / fC2;
                    if (fA < 1.0E-6f) {
                        fA = 0.0f;
                    } else if (fA > 0.999999f) {
                        fA = 1.0f;
                    }
                }
                return Float.valueOf(fA);
        }
    }
}
