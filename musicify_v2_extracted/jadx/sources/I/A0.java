package I;

import X.C2677d;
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
import com.apple.android.music.model.FcKind;
import com.apple.android.music.player2.EnumC3996m;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p338q8.AbstractC5942i7;
import p446w0.C6461n4;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6557b;

    public /* synthetic */ A0(Object obj, int i10) {
        this.f6556a = i10;
        this.f6557b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        CustomEditText customEditText;
        CustomEditText customEditText2;
        Object obj = this.f6557b;
        switch (this.f6556a) {
            case 0:
                return Long.valueOf(((C0) obj).b());
            case 1:
                return Float.valueOf(((InterfaceC6995q0) obj).a());
            case 2:
                return Integer.valueOf(((C2677d) obj).o());
            case 3:
                com.apple.android.music.social.lightidentity.a aVar = (com.apple.android.music.social.lightidentity.a) obj;
                AbstractC5942i7 abstractC5942i7 = aVar.f50289b;
                if (abstractC5942i7 != null && (customEditText2 = abstractC5942i7.f72597d0) != null) {
                    customEditText2.setEnabled(true);
                }
                AbstractC5942i7 abstractC5942i8 = aVar.f50289b;
                if (abstractC5942i8 != null && (customEditText = abstractC5942i8.f72597d0) != null) {
                    customEditText.requestFocus();
                }
                Context context = aVar.getContext();
                InputMethodManager inputMethodManager = (InputMethodManager) (context != null ? context.getSystemService("input_method") : null);
                if (inputMethodManager != null) {
                    AbstractC5942i7 abstractC5942i9 = aVar.f50289b;
                    inputMethodManager.showSoftInput(abstractC5942i9 != null ? abstractC5942i9.f72597d0 : null, 1);
                }
                return Unit.f62964a;
            case 4:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 5:
                return AlbumFragment.r1((AlbumFragment) obj);
            case 6:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                List list = (List) ((InterfaceC7000t0) obj).getValue();
                return Integer.valueOf(list != null ? list.size() : 0);
            case 7:
                HashMap<String, String> map2 = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj;
                playlistEditFragment.A1().startAddMusicMode(playlistEditFragment.getArguments(), E1.M.g(playlistEditFragment));
                playlistEditFragment.D1();
                Context contextRequireContext = playlistEditFragment.requireContext();
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                com.apple.android.music.metrics.b.t(contextRequireContext, clickTargetType, ClickEvent.ClickActionType.SELECT, "addMusic", null, null, null);
                playlistEditFragment.D1();
                PlaylistEditFragment.C1(playlistEditFragment, clickTargetType, ClickEvent.ClickActionType.ADD_SONG, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, playlistEditFragment.getMetricPageId(), null, null, FcKind.MULTIPLY_RADIO_LIST);
                return Unit.f62964a;
            case 8:
                int i10 = LibraryPinsFragment.f43875Q;
                LibraryPinsFragment libraryPinsFragment = (LibraryPinsFragment) obj;
                libraryPinsFragment.z1().setEditMode(false);
                libraryPinsFragment.z1().updatePinItemNewPositions();
                Context context2 = libraryPinsFragment.getContext();
                if (context2 != null) {
                    com.apple.android.music.metrics.b.u(context2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DISMISS, "Done", null, null, null, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                }
                return Unit.f62964a;
            case 9:
                int i11 = LibraryComposeContentFragment.f44381U;
                ((LibraryComposeContentFragment) obj).B0();
                return Unit.f62964a;
            case 10:
                FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) obj;
                fullScreenVideoViewModel.setBottomSheetMenuId(EnumC3996m.SUBTITLES.getId());
                fullScreenVideoViewModel.setShowBottomSheet(true);
                return Unit.f62964a;
            case 11:
                int i12 = AccountSettingsFragment.f49250U;
                ((AccountSettingsFragment) obj).s1().setSignOutDialogOpen(false);
                return Unit.f62964a;
            case 12:
                int i13 = SocialProfileFragment.f50066g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                Yb.f.dismissModalBottomSheet$default(socialProfileFragment, null, 1, null);
                String profileId = socialProfileFragment.t1().getProfileId();
                if (profileId != null) {
                    Bundle bundle = new Bundle();
                    DialogHostFragmentKt.b(bundle);
                    bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, p240l8.a.CONCERN_TYPE_PROFILE.toString());
                    bundle.putString(ReportConcernViewModel.BUNDLE_KEY_ID, profileId);
                    M9.p.p(E1.M.g(socialProfileFragment), R.id.report_concern_fragment, bundle, null, null, 12);
                }
                return Unit.f62964a;
            case 13:
                return Integer.valueOf(((p258m7.c) obj).b());
            case 14:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                return "approveFollowRequests(all) rejected httpStatusCode=" + (mediaApiResponse != null ? mediaApiResponse.getHttpStatusCode() : null);
            case 15:
                N8.d dVar = (N8.d) obj;
                if (dVar != null) {
                    dVar.h(p220k7.f.a(), "0");
                }
                return Unit.f62964a;
            case 16:
                return (AccountStoreInterface) ((p243lb.b) obj).f64298e.getValue();
            case 17:
                return ((C6461n4) obj).f79431c;
            default:
                return Boolean.valueOf(((Number) ((C0.d) obj).f6585h.getValue()).floatValue() > 0.0f);
        }
    }
}
