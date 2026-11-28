package p032Ba;

import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.settings2.fragment.ViewOnClickListenerC14887E;
import com.apple.android.music.social.fragments.SocialUpsellFragment;
import com.apple.android.music.utils.C15502J0;
import com.google.android.exoplayer2.ExoPlayer;
import java.util.ArrayList;
import kotlin.Unit;
import p000A.C0001b;
import p177I6.C2282P;
import p304Oa.C4438o;
import p418U.C6509L;
import p712ja.C19465u0;
import p740l0.C20101t;
import p756m0.C20448q;
import p786o1.C21008k;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Ba.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0290M implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1018a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1019b;

    public /* synthetic */ C0290M(Object obj, int i10) {
        this.f1018a = i10;
        this.f1019b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f1018a) {
            case 0:
                ((C0280C.d) this.f1019b).f988e.invoke();
                return Unit.f64582a;
            case 1:
                ((InterfaceC21222a) this.f1019b).invoke();
                return Unit.f64582a;
            case 2:
                return ((C20448q) this.f1019b).m26974p(true, false);
            case 3:
                return SelectPlaylistFragment.m15551r1((SelectPlaylistFragment) this.f1019b);
            case 4:
                int i10 = AlbumPageFragment.f40849k;
                return C0001b.m5e("header title=", ((Album) this.f1019b).getTitle());
            case 5:
                return Long.valueOf(((ExoPlayer) this.f1019b).getCurrentPositionExact());
            case 6:
                SettingsFragment settingsFragment = (SettingsFragment) this.f1019b;
                int i11 = SettingsFragment.f50859Y;
                if (C19465u0.m25820b()) {
                    settingsFragment.m19005s1();
                } else {
                    ActivityC9033t activity = settingsFragment.getActivity();
                    if (activity != null) {
                        ViewOnClickListenerC14887E viewOnClickListenerC14887E = settingsFragment.f50864T;
                        int i12 = C4438o.f15101a;
                        if (!C19465u0.m25820b()) {
                            String string = activity.getString(R.string.equalizer_warning_dialog_message);
                            ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
                            C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(activity.getString(R.string.OK), viewOnClickListenerC14887E));
                            cVarM3638d.f41407b = string;
                            cVarM3638d.f41408c = arrayList;
                            cVarM3638d.f41409d = true;
                            C11378b.m15723e1(cVarM3638d).show(activity.m12337M(), "b");
                            Boolean bool = Boolean.TRUE;
                            C19465u0.f62569w = bool;
                            C19465u0.f62547a.getClass();
                            C19465u0.m25828j().m25683h(C19465u0.f62557k, bool);
                        }
                    }
                }
                return Unit.f64582a;
            case 7:
                int i13 = SocialUpsellFragment.f51459c;
                SocialUpsellFragment socialUpsellFragment = (SocialUpsellFragment) this.f1019b;
                socialUpsellFragment.startActivityOrFragment(C15502J0.m19361e(socialUpsellFragment.requireActivity(), "subscriptionoffers", "offers", null, "socialUpsell", null), 0);
                socialUpsellFragment.finish();
                return Unit.f64582a;
            case 8:
                return Boolean.valueOf(((C6509L) this.f1019b).f21881i.mo4864b());
            default:
                C21008k.m27767d((C20101t) this.f1019b);
                return Unit.f64582a;
        }
    }
}
