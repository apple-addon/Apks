package p212K;

import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.social.viewmodel.SocialProfileViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p118F9.C1364j;
import p262M9.C3671p;
import p558b0.C9639T1;
import p803oi.InterfaceC21222a;
import p822q0.C21807j;
import p984z0.C25641z0;
import p985z1.C25659Q;
import p985z1.C25672c;

/* JADX INFO: renamed from: K.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3024k1 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9835a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9836b;

    public /* synthetic */ C3024k1(Object obj, int i10) {
        this.f9835a = i10;
        this.f9836b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        float fMo31756a;
        Object obj = this.f9836b;
        switch (this.f9835a) {
            case 0:
                return Float.valueOf(((C3030m1) obj).f9857L.f9871a.mo31950p());
            case 1:
                C9639T1 c9639t1 = (C9639T1) obj;
                C25672c c25672c = c9639t1.f34904b;
                C25659Q c25659q = (C25659Q) c9639t1.f34903a.getValue();
                return Boolean.valueOf(C19981l.m26521c(c25672c, c25659q != null ? c25659q.f88231a.f88221a : null));
            case 2:
                return PlaylistFragment.m15529t1((PlaylistFragment) obj);
            case 3:
                ((LibraryDetailsPageFragment) obj).onOptionsItemSelected(new MenuItemC12124b0(R.id.favorite_artist_item));
                return Unit.f64582a;
            case 4:
                int i10 = SettingsFragment.f50859Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                C3671p.m5699p(C0953M.m1666g(settingsFragment), R.id.settings_manage_downloaded_content, null, settingsFragment.f50872d, null, 10);
                return Unit.f64582a;
            case 5:
                int i11 = SocialProfileFragment.f51437g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                socialProfileFragment.m19144v1(false);
                socialProfileFragment.m19142t1().blockProfile();
                return Unit.f64582a;
            case 6:
                return Boolean.valueOf(((C3039p1) obj).f9871a.mo31950p() == 0);
            case 7:
                return C1364j.m2297c("reload(): could not resolve handle=", ((SocialProfileViewModel) obj).handle, " to a profileId");
            default:
                C21807j c21807j = (C21807j) obj;
                float fMo28466c = c21807j.m28491b().mo28466c(c21807j.f70905e.getValue());
                float fMo28466c2 = c21807j.m28491b().mo28466c(c21807j.f70906f.getValue()) - fMo28466c;
                float fAbs = Math.abs(fMo28466c2);
                if (Float.isNaN(fAbs) || fAbs <= 1.0E-6f) {
                    fMo31756a = 1.0f;
                } else {
                    C25641z0 c25641z0 = c21807j.f70907g;
                    if (Float.isNaN(c25641z0.mo31756a())) {
                        throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
                    }
                    fMo31756a = (c25641z0.mo31756a() - fMo28466c) / fMo28466c2;
                    if (fMo31756a < 1.0E-6f) {
                        fMo31756a = 0.0f;
                    } else if (fMo31756a > 0.999999f) {
                        fMo31756a = 1.0f;
                    }
                }
                return Float.valueOf(fMo31756a);
        }
    }
}
