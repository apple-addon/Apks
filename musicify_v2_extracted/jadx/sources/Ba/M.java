package Ba;

import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.social.fragments.SocialUpsellFragment;
import com.apple.android.music.utils.J0;
import com.google.android.exoplayer2.ExoPlayer;
import java.util.ArrayList;
import kotlin.Unit;
import p202ja.C5143u0;
import p233l0.C5305t;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class M implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1037b;

    public /* synthetic */ M(Object obj, int i10) {
        this.f1036a = i10;
        this.f1037b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f1036a) {
            case 0:
                ((C.d) this.f1037b).f1006e.invoke();
                return Unit.f62964a;
            case 1:
                ((p308oi.a) this.f1037b).invoke();
                return Unit.f62964a;
            case 2:
                return ((p251m0.q) this.f1037b).p(true, false);
            case 3:
                return SelectPlaylistFragment.r1((SelectPlaylistFragment) this.f1037b);
            case 4:
                int i10 = AlbumPageFragment.f39671k;
                return A.b.e("header title=", ((Album) this.f1037b).getTitle());
            case 5:
                return Long.valueOf(((ExoPlayer) this.f1037b).getCurrentPositionExact());
            case 6:
                SettingsFragment settingsFragment = (SettingsFragment) this.f1037b;
                int i11 = SettingsFragment.f49489Y;
                if (C5143u0.b()) {
                    settingsFragment.s1();
                } else {
                    ActivityC2871t activity = settingsFragment.getActivity();
                    if (activity != null) {
                        com.apple.android.music.settings2.fragment.E e10 = settingsFragment.f49494T;
                        int i12 = Oa.o.f14912a;
                        if (!C5143u0.b()) {
                            String string = activity.getString(R.string.equalizer_warning_dialog_message);
                            ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
                            C3368b.c cVarD = I6.P.d(arrayList, new C3368b.d(activity.getString(R.string.OK), e10));
                            cVarD.f40224b = string;
                            cVarD.f40225c = arrayList;
                            cVarD.f40226d = true;
                            C3368b.e1(cVarD).show(activity.M(), "b");
                            Boolean bool = Boolean.TRUE;
                            C5143u0.w = bool;
                            C5143u0.f60961a.getClass();
                            C5143u0.j().h(C5143u0.f60971k, bool);
                        }
                    }
                }
                return Unit.f62964a;
            case 7:
                int i13 = SocialUpsellFragment.f50088c;
                SocialUpsellFragment socialUpsellFragment = (SocialUpsellFragment) this.f1037b;
                socialUpsellFragment.startActivityOrFragment(J0.e(socialUpsellFragment.requireActivity(), "subscriptionoffers", "offers", null, "socialUpsell", null), 0);
                socialUpsellFragment.finish();
                return Unit.f62964a;
            case 8:
                return Boolean.valueOf(((U.L) this.f1037b).f21611i.b());
            default:
                C5571k.d((C5305t) this.f1037b);
                return Unit.f62964a;
        }
    }
}
