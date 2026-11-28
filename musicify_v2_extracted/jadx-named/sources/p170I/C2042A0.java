package p170I;

import android.content.Context;
import android.os.Bundle;
import android.view.inputmethod.InputMethodManager;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.common.views.CustomEditText;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.fragments.LibraryPinsFragment;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.player2.EnumC13977m;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.social.lightidentity.C15221a;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import lb.C20307b;
import p089E1.C0953M;
import p262M9.C3671p;
import p282N8.C3932d;
import p477X.C7541d;
import p508Yb.AbstractC7972f;
import p730k7.C19688f;
import p748l8.EnumC20133a;
import p763m7.C20584c;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22462i7;
import p920w0.C24154n4;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: I.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2042A0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6620a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6621b;

    public /* synthetic */ C2042A0(Object obj, int i10) {
        this.f6620a = i10;
        this.f6621b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        CustomEditText customEditText;
        CustomEditText customEditText2;
        Object obj = this.f6621b;
        switch (this.f6620a) {
            case 0:
                return Long.valueOf(((C2046C0) obj).m3395b());
            case 1:
                return Float.valueOf(((InterfaceC25614q0) obj).mo31756a());
            case 2:
                return Integer.valueOf(((C7541d) obj).mo9986o());
            case 3:
                C15221a c15221a = (C15221a) obj;
                AbstractC22462i7 abstractC22462i7 = c15221a.f51660b;
                if (abstractC22462i7 != null && (customEditText2 = abstractC22462i7.f74305d0) != null) {
                    customEditText2.setEnabled(true);
                }
                AbstractC22462i7 abstractC22462i8 = c15221a.f51660b;
                if (abstractC22462i8 != null && (customEditText = abstractC22462i8.f74305d0) != null) {
                    customEditText.requestFocus();
                }
                Context context = c15221a.getContext();
                InputMethodManager inputMethodManager = (InputMethodManager) (context != null ? context.getSystemService("input_method") : null);
                if (inputMethodManager != null) {
                    AbstractC22462i7 abstractC22462i9 = c15221a.f51660b;
                    inputMethodManager.showSoftInput(abstractC22462i9 != null ? abstractC22462i9.f74305d0 : null, 1);
                }
                return Unit.f64582a;
            case 4:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 5:
                return AlbumFragment.m15445r1((AlbumFragment) obj);
            case 6:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                List list = (List) ((InterfaceC25623t0) obj).getValue();
                return Integer.valueOf(list != null ? list.size() : 0);
            case 7:
                HashMap<String, String> map2 = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                playlistEditFragment.m15517A1().startAddMusicMode(playlistEditFragment.getArguments(), C0953M.m1666g(playlistEditFragment));
                playlistEditFragment.m15518D1();
                Context contextRequireContext = playlistEditFragment.requireContext();
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                EnumC13331b.m16921t(contextRequireContext, clickTargetType, ClickEvent.ClickActionType.SELECT, "addMusic", null, null, null);
                playlistEditFragment.m15518D1();
                PlaylistEditFragment.m15514C1(playlistEditFragment, clickTargetType, ClickEvent.ClickActionType.ADD_SONG, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, playlistEditFragment.getMetricPageId(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                return Unit.f64582a;
            case 8:
                int i10 = LibraryPinsFragment.f45101Q;
                LibraryPinsFragment libraryPinsFragment = (LibraryPinsFragment) obj;
                libraryPinsFragment.m16518z1().setEditMode(false);
                libraryPinsFragment.m16518z1().updatePinItemNewPositions();
                Context context2 = libraryPinsFragment.getContext();
                if (context2 != null) {
                    EnumC13331b.m16922u(context2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DISMISS, "Done", null, null, null, null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                }
                return Unit.f64582a;
            case 9:
                int i11 = LibraryComposeContentFragment.f45610U;
                ((LibraryComposeContentFragment) obj).m16540B0();
                return Unit.f64582a;
            case 10:
                FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) obj;
                fullScreenVideoViewModel.setBottomSheetMenuId(EnumC13977m.SUBTITLES.getId());
                fullScreenVideoViewModel.setShowBottomSheet(true);
                return Unit.f64582a;
            case 11:
                int i12 = AccountSettingsFragment.f50618U;
                ((AccountSettingsFragment) obj).m18984s1().setSignOutDialogOpen(false);
                return Unit.f64582a;
            case 12:
                int i13 = SocialProfileFragment.f51437g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                AbstractC7972f.dismissModalBottomSheet$default(socialProfileFragment, null, 1, null);
                String profileId = socialProfileFragment.m19142t1().getProfileId();
                if (profileId != null) {
                    Bundle bundle = new Bundle();
                    DialogHostFragmentKt.m15259b(bundle);
                    bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, EnumC20133a.CONCERN_TYPE_PROFILE.toString());
                    bundle.putString(ReportConcernViewModel.BUNDLE_KEY_ID, profileId);
                    C3671p.m5699p(C0953M.m1666g(socialProfileFragment), R.id.report_concern_fragment, bundle, null, null, 12);
                }
                return Unit.f64582a;
            case 13:
                return Integer.valueOf(((C20584c) obj).mo27126b());
            case 14:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                return "approveFollowRequests(all) rejected httpStatusCode=" + (mediaApiResponse != null ? mediaApiResponse.getHttpStatusCode() : null);
            case 15:
                C3932d c3932d = (C3932d) obj;
                if (c3932d != null) {
                    c3932d.m6035h(C19688f.m26273a(), "0");
                }
                return Unit.f64582a;
            case 16:
                return (AccountStoreInterface) ((C20307b) obj).f65939e.getValue();
            case 17:
                return ((C24154n4) obj).f81235c;
            default:
                return Boolean.valueOf(((Number) ((C2046C0.d) obj).f6649h.getValue()).floatValue() > 0.0f);
        }
    }
}
