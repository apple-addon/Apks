package p377S;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel;
import com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC11385g;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController;
import com.apple.android.music.common.actionsheet.lyrics.DialogInterfaceOnClickListenerC11705f;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.data.emoji.providermodel.EmojiResult;
import com.apple.android.music.library3.C12885E;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.p586ui.modal.C15390O0;
import com.apple.android.music.p586ui.modal.C15406X;
import com.apple.android.music.p586ui.modal.C15410Z;
import com.apple.android.music.p586ui.modal.C15417b1;
import com.apple.android.music.p586ui.modal.C15419c0;
import com.apple.android.music.p586ui.modal.C15477y0;
import com.apple.android.music.player.fragment.C13665D;
import com.apple.android.music.player.fragment.C13667E;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.settings2.model.NotificationsSettingsViewModel;
import com.apple.android.music.settings2.model.PinViewModel;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0319i;
import p074D8.C0821f;
import p087E.C0911a;
import p116F7.C1320c;
import p116F7.C1327j;
import p170I.C2042A0;
import p212K.C2964L0;
import p228Kf.C3300f;
import p292Nj.C4101g;
import p294O0.InterfaceC4280i;
import p298O4.C4388u;
import p389Sb.C6056g4;
import p419U0.C6546f;
import p429Ua.C6702a0;
import p438V0.C7006n;
import p438V0.C7009q;
import p438V0.InterfaceC6967M;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p539a0.C8365h;
import p550ab.C8469c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p808p1.C21394I0;
import p949x8.C24919a;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: S.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5546M0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18867a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18868b;

    public /* synthetic */ C5546M0(Object obj, int i10) {
        this.f18867a = i10;
        this.f18868b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        List listM14390t;
        int i10 = 8;
        int i11 = 5;
        boolean z10 = true;
        int i12 = 0;
        Object obj2 = this.f18868b;
        switch (this.f18867a) {
            case 0:
                C21394I0 c21394i0 = (C21394I0) obj;
                c21394i0.getClass();
                c21394i0.f69491a.m14413c("paddingValues", (InterfaceC5555R0) obj2);
                return Unit.f64582a;
            case 1:
                return NotificationsSettingsViewModel.getPreferenceItems$lambda$11((NotificationsSettingsViewModel) obj2, ((Boolean) obj).booleanValue());
            case 2:
                InterfaceC7568e drawBehind = (InterfaceC7568e) obj;
                C19981l.m26525g(drawBehind, "$this$drawBehind");
                InterfaceC7568e.m10045k1(drawBehind, ((C6056g4) obj2).f20437c, C6546f.m8834c(drawBehind.mo10050c()) / 2.0f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo10050c() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.mo10050c() & 4294967295L)) / 2.0f)) & 4294967295L), null, null, 0, 120);
                return Unit.f64582a;
            case 3:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                return new C6702a0((InterfaceC25623t0) obj2);
            case 4:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9342L((C7006n) obj2);
                graphicsLayer.mo9356v0(false);
                return Unit.f64582a;
            case 5:
                InterfaceC6967M graphicsLayer2 = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer2, "$this$graphicsLayer");
                float fFloatValue = ((Number) ((InterfaceC21222a) obj2).invoke()).floatValue();
                graphicsLayer2.mo9355r0(fFloatValue);
                graphicsLayer2.mo9351f1(fFloatValue);
                graphicsLayer2.mo9354r(fFloatValue);
                graphicsLayer2.mo9357y0(C7009q.m9456a(0.5f, 0.5f));
                return Unit.f64582a;
            case 6:
                final FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                final GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = (GoogleWelcomeUpsellFragment) obj2;
                WelcomeUpsellViewModel welcomeUpsellViewModelM15721n1 = googleWelcomeUpsellFragment.m15721n1();
                C19981l.m26522d(fuseSkuDetailsResponse);
                welcomeUpsellViewModelM15721n1.setData(fuseSkuDetailsResponse);
                googleWelcomeUpsellFragment.m15722p1(fuseSkuDetailsResponse);
                CustomTextView customTextView = googleWelcomeUpsellFragment.f41253T;
                if (customTextView != null) {
                    customTextView.setOnClickListener(new ViewOnClickListenerC11385g(googleWelcomeUpsellFragment, i12, fuseSkuDetailsResponse));
                }
                CustomTextButton customTextButton = googleWelcomeUpsellFragment.f41252Q;
                if (customTextButton != null) {
                    customTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.h
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment2 = googleWelcomeUpsellFragment;
                            String str = googleWelcomeUpsellFragment2.f41251M;
                            googleWelcomeUpsellFragment2.m15721n1().setNoLongerStudentFlow(false);
                            FuseSkuDetailsResponse fuseSkuDetailsResponse2 = fuseSkuDetailsResponse;
                            C19981l.m26522d(fuseSkuDetailsResponse2);
                            googleWelcomeUpsellFragment2.m15689s1(fuseSkuDetailsResponse2);
                        }
                    });
                }
                if (googleWelcomeUpsellFragment.m15687q1().getContinuePurchaseAfterAuth()) {
                    googleWelcomeUpsellFragment.m15687q1().setContinuePurchaseAfterAuth(false);
                    googleWelcomeUpsellFragment.m15721n1().setNoLongerStudentFlow(false);
                    googleWelcomeUpsellFragment.m15689s1(fuseSkuDetailsResponse);
                }
                googleWelcomeUpsellFragment.showLoader(false, false);
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                C13332c.m16938i(googleWelcomeUpsellFragment, null);
                return Unit.f64582a;
            case 7:
                return BaseActivityFragment.onViewCreated$lambda$5((BaseActivityFragment) obj2, (Integer) obj);
            case 8:
                C11590T0 result = (C11590T0) obj;
                String str = ShareLyricsActionSheetFragment.f42162b0;
                C19981l.m26525g(result, "result");
                if (result.f41890a == EnumC11592U0.CONFIRMATION_REQUIRED) {
                    DialogInterfaceOnClickListenerC11705f dialogInterfaceOnClickListenerC11705f = new DialogInterfaceOnClickListenerC11705f(result);
                    Context context = ((ShareLyricsActionSheetFragment) obj2).getContext();
                    if (context != null) {
                        DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(context);
                        AlertController.C8592b c8592b = aVar.f29760a;
                        c8592b.f29734d = c8592b.f29731a.getText(R.string.replace_lyrics_selection_title);
                        aVar.m11192a(R.string.replace_lyrics_selection_message);
                        aVar.setPositiveButton(R.string.replace_lyrics_positive_button, dialogInterfaceOnClickListenerC11705f).setNegativeButton(R.string.cancel, dialogInterfaceOnClickListenerC11705f).m11195d();
                    } else {
                        dialogInterfaceOnClickListenerC11705f.onClick(null, -1);
                        Unit unit = Unit.f64582a;
                    }
                }
                return Unit.f64582a;
            case 9:
                ((EmojiKeyboardEpoxyController) obj2).setData((EmojiResult) obj);
                return Unit.f64582a;
            case 10:
                Throwable th2 = (Throwable) obj;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                libraryComposeContentFragment.f45628y = null;
                if (th2 == null) {
                    InterfaceC9131C value = libraryComposeContentFragment.getViewLifecycleOwnerLiveData().getValue();
                    if (value == null) {
                        return Unit.f64582a;
                    }
                    C4101g.m6221c(C0911a.m1575g(value), null, null, new C12885E(libraryComposeContentFragment, null), 3);
                } else {
                    th2.toString();
                }
                return Unit.f64582a;
            case 11:
                String str2 = PlayerLyricsViewFragment.f47798o1;
                PlayerLyricsViewFragment playerLyricsViewFragment = (PlayerLyricsViewFragment) obj2;
                int i13 = PlayerLyricsViewFragment.C13723q.f47890b[((PlayerLyricsViewModel.EnumC13895d) obj).ordinal()];
                if (i13 == 1) {
                    playerLyricsViewFragment.f47846r0.m13554h(new C13665D(playerLyricsViewFragment));
                } else if (i13 == 2) {
                    playerLyricsViewFragment.f47846r0.m13554h(new C13667E(playerLyricsViewFragment));
                } else if (i13 == 3) {
                    playerLyricsViewFragment.m17381s2();
                }
                return Unit.f64582a;
            case 12:
                String str3 = (String) obj;
                try {
                    C0821f.f2777a.getClass();
                    return C24919a.m31105a(str3, C0821f.m1467c());
                } catch (Exception e10) {
                    String unused = PlayerLyricsViewModel.TAG;
                    e10.getMessage();
                    C0821f c0821f = C0821f.f2777a;
                    String strOfflineLyricsFilePath = ((PlaybackItem) obj2).offlineLyricsFilePath();
                    c0821f.getClass();
                    C0821f.m1468d(strOfflineLyricsFilePath);
                    throw e10;
                }
            case 13:
                ((Boolean) obj).getClass();
                int i14 = SettingsFragment.f50859Y;
                ((PinViewModel) ((SettingsFragment) obj2).f50871c.getValue()).open();
                return Unit.f64582a;
            case 14:
                C8469c data = (C8469c) obj;
                C19981l.m26525g(data, "data");
                int i15 = SocialProfileFragment.f51437g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj2;
                SocialProfileStatus socialProfileStatus = SocialProfileStatus.PROFILE_SELF;
                SocialProfileStatus socialProfileStatus2 = data.f29358e;
                boolean z11 = socialProfileStatus2 == socialProfileStatus;
                boolean z12 = socialProfileStatus2 == SocialProfileStatus.PROFILE_BLOCKED;
                if (socialProfileStatus2 != SocialProfileStatus.PROFILE_FOLLOWING && socialProfileStatus2 != SocialProfileStatus.PROFILE_FOLLOW_REQUESTED) {
                    z10 = false;
                }
                C15410Z c15410z = new C15410Z("share", SocialProfileFragment.m19141w1(socialProfileFragment, R.drawable.ic_actionsheet_share), new C15419c0(null, socialProfileFragment.getString(R.string.share_profile), 0L, null, 0, 125), new C2964L0(socialProfileFragment, i11), 0);
                int i16 = R.drawable.actionsheet_follow;
                if (z11) {
                    listM14390t = C10076o.m14390t(c15410z, new C15410Z("edit", SocialProfileFragment.m19141w1(socialProfileFragment, R.drawable.actionsheet_follow), new C15419c0(null, socialProfileFragment.getString(R.string.profile_edit), 0L, null, 0, 125), new C1327j(socialProfileFragment, i10), 0));
                } else if (z12) {
                    listM14390t = C10076o.m14390t(c15410z, new C15410Z("unblock", SocialProfileFragment.m19141w1(socialProfileFragment, R.drawable.actionsheet_unblock), new C15419c0(null, socialProfileFragment.getString(R.string.unblock_user), 0L, null, 0, 125), new C0319i(socialProfileFragment, 6), 0));
                } else {
                    if (z10) {
                        i16 = R.drawable.actionsheet_unfollow;
                    }
                    listM14390t = C10076o.m14390t(new C15410Z("follow", SocialProfileFragment.m19141w1(socialProfileFragment, i16), new C15419c0(null, socialProfileFragment.getString(z10 ? R.string.unfollow_profile : R.string.follow_profile), 0L, null, 0, 125), new C4388u(socialProfileFragment, i11), 0), c15410z, new C15410Z("block", SocialProfileFragment.m19141w1(socialProfileFragment, R.drawable.actionsheet_block), new C15419c0(null, socialProfileFragment.getString(R.string.block_user), 0L, null, 0, 125), new C1320c(socialProfileFragment, i10), 0), new C15410Z("report", SocialProfileFragment.m19141w1(socialProfileFragment, R.drawable.actionsheet_report_profile), new C15419c0(null, socialProfileFragment.getString(R.string.profile_report_concern), 0L, null, 0, 125), new C2042A0(socialProfileFragment, 12), 0));
                }
                List list = listM14390t;
                String str4 = data.f29357d;
                socialProfileFragment.showModalBottomSheet(new C15390O0(list, (C15477y0) null, (InterfaceC4280i) null, new C15417b1(str4 != null ? new C15406X(null, str4, null, C3300f.m5179f(InterfaceC4280i.a.f14547a, C8365h.f29043a), 0L, 0.0f, 0.0f, null, null, false, null, null, null, 1048565) : null, new C15419c0(null, data.f29355b, 0L, null, 0, 125), null, null, null, 20), 22));
                return Unit.f64582a;
            default:
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                ((InterfaceC7566c) obj2).mo10035Z1();
                return Unit.f64582a;
        }
    }
}
