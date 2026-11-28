package S;

import Ba.C0966i;
import F7.C1124c;
import F7.C1131j;
import Nj.C1699g;
import O4.C1810u;
import Sb.C2199g4;
import V0.C2548n;
import V0.C2551q;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AlertController;
import com.apple.android.music.R;
import com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel;
import com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC3373g;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController;
import com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.data.emoji.providermodel.EmojiResult;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.settings2.model.NotificationsSettingsViewModel;
import com.apple.android.music.settings2.model.PinViewModel;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.ui.modal.C4091c0;
import com.apple.android.music.ui.modal.C4134y0;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18627b;

    public /* synthetic */ M0(Object obj, int i10) {
        this.f18626a = i10;
        this.f18627b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        List listT;
        int i10 = 8;
        int i11 = 5;
        boolean z10 = true;
        int i12 = 0;
        Object obj2 = this.f18627b;
        switch (this.f18626a) {
            case 0:
                p312p1.I0 i13 = (p312p1.I0) obj;
                i13.getClass();
                i13.f67807a.c("paddingValues", (R0) obj2);
                return Unit.f62964a;
            case 1:
                return NotificationsSettingsViewModel.getPreferenceItems$lambda$11((NotificationsSettingsViewModel) obj2, ((Boolean) obj).booleanValue());
            case 2:
                X0.e drawBehind = (X0.e) obj;
                kotlin.jvm.internal.l.g(drawBehind, "$this$drawBehind");
                X0.e.k1(drawBehind, ((C2199g4) obj2).f20178c, U0.f.c(drawBehind.c()) / 2.0f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.c() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawBehind.c() & 4294967295L)) / 2.0f)) & 4294967295L), null, null, 0, 120);
                return Unit.f62964a;
            case 3:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                return new Ua.a0((InterfaceC7000t0) obj2);
            case 4:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.L((C2548n) obj2);
                graphicsLayer.v0(false);
                return Unit.f62964a;
            case 5:
                V0.M graphicsLayer2 = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer2, "$this$graphicsLayer");
                float fFloatValue = ((Number) ((p308oi.a) obj2).invoke()).floatValue();
                graphicsLayer2.r0(fFloatValue);
                graphicsLayer2.f1(fFloatValue);
                graphicsLayer2.r(fFloatValue);
                graphicsLayer2.y0(C2551q.a(0.5f, 0.5f));
                return Unit.f62964a;
            case 6:
                final FuseSkuDetailsResponse fuseSkuDetailsResponse = (FuseSkuDetailsResponse) obj;
                final GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment = (GoogleWelcomeUpsellFragment) obj2;
                WelcomeUpsellViewModel welcomeUpsellViewModelN1 = googleWelcomeUpsellFragment.n1();
                kotlin.jvm.internal.l.d(fuseSkuDetailsResponse);
                welcomeUpsellViewModelN1.setData(fuseSkuDetailsResponse);
                googleWelcomeUpsellFragment.p1(fuseSkuDetailsResponse);
                CustomTextView customTextView = googleWelcomeUpsellFragment.f40073T;
                if (customTextView != null) {
                    customTextView.setOnClickListener(new ViewOnClickListenerC3373g(googleWelcomeUpsellFragment, i12, fuseSkuDetailsResponse));
                }
                CustomTextButton customTextButton = googleWelcomeUpsellFragment.f40072Q;
                if (customTextButton != null) {
                    customTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.commerce.fragments.h
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            GoogleWelcomeUpsellFragment googleWelcomeUpsellFragment2 = googleWelcomeUpsellFragment;
                            String str = googleWelcomeUpsellFragment2.f40071M;
                            googleWelcomeUpsellFragment2.n1().setNoLongerStudentFlow(false);
                            FuseSkuDetailsResponse fuseSkuDetailsResponse2 = fuseSkuDetailsResponse;
                            kotlin.jvm.internal.l.d(fuseSkuDetailsResponse2);
                            googleWelcomeUpsellFragment2.s1(fuseSkuDetailsResponse2);
                        }
                    });
                }
                if (googleWelcomeUpsellFragment.q1().getContinuePurchaseAfterAuth()) {
                    googleWelcomeUpsellFragment.q1().setContinuePurchaseAfterAuth(false);
                    googleWelcomeUpsellFragment.n1().setNoLongerStudentFlow(false);
                    googleWelcomeUpsellFragment.s1(fuseSkuDetailsResponse);
                }
                googleWelcomeUpsellFragment.showLoader(false, false);
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                com.apple.android.music.metrics.c.i(googleWelcomeUpsellFragment, null);
                return Unit.f62964a;
            case 7:
                return BaseActivityFragment.onViewCreated$lambda$5((BaseActivityFragment) obj2, (Integer) obj);
            case 8:
                com.apple.android.music.common.T0 result = (com.apple.android.music.common.T0) obj;
                String str = ShareLyricsActionSheetFragment.f40971b0;
                kotlin.jvm.internal.l.g(result, "result");
                if (result.f40702a == com.apple.android.music.common.U0.CONFIRMATION_REQUIRED) {
                    com.apple.android.music.common.actionsheet.lyrics.f fVar = new com.apple.android.music.common.actionsheet.lyrics.f(result);
                    Context context = ((ShareLyricsActionSheetFragment) obj2).getContext();
                    if (context != null) {
                        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(context);
                        AlertController.b bVar2 = aVar.f29340a;
                        bVar2.f29315d = bVar2.f29312a.getText(R.string.replace_lyrics_selection_title);
                        aVar.a(R.string.replace_lyrics_selection_message);
                        aVar.setPositiveButton(R.string.replace_lyrics_positive_button, fVar).setNegativeButton(R.string.cancel, fVar).d();
                    } else {
                        fVar.onClick(null, -1);
                        Unit unit = Unit.f62964a;
                    }
                }
                return Unit.f62964a;
            case 9:
                ((EmojiKeyboardEpoxyController) obj2).setData((EmojiResult) obj);
                return Unit.f62964a;
            case 10:
                Throwable th2 = (Throwable) obj;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                libraryComposeContentFragment.f44398y = null;
                if (th2 == null) {
                    androidx.lifecycle.C value = libraryComposeContentFragment.getViewLifecycleOwnerLiveData().getValue();
                    if (value == null) {
                        return Unit.f62964a;
                    }
                    C1699g.c(E.a.g(value), null, null, new com.apple.android.music.library3.E(libraryComposeContentFragment, null), 3);
                } else {
                    th2.toString();
                }
                return Unit.f62964a;
            case 11:
                String str2 = PlayerLyricsViewFragment.f46527o1;
                PlayerLyricsViewFragment playerLyricsViewFragment = (PlayerLyricsViewFragment) obj2;
                int i14 = PlayerLyricsViewFragment.q.f46619b[((PlayerLyricsViewModel.d) obj).ordinal()];
                if (i14 == 1) {
                    playerLyricsViewFragment.f46575r0.h(new com.apple.android.music.player.fragment.D(playerLyricsViewFragment));
                } else if (i14 == 2) {
                    playerLyricsViewFragment.f46575r0.h(new com.apple.android.music.player.fragment.E(playerLyricsViewFragment));
                } else if (i14 == 3) {
                    playerLyricsViewFragment.s2();
                }
                return Unit.f62964a;
            case 12:
                String str3 = (String) obj;
                try {
                    D8.f.f2775a.getClass();
                    return p473x8.a.a(str3, D8.f.c());
                } catch (Exception e10) {
                    String unused = PlayerLyricsViewModel.TAG;
                    e10.getMessage();
                    D8.f fVar2 = D8.f.f2775a;
                    String strOfflineLyricsFilePath = ((PlaybackItem) obj2).offlineLyricsFilePath();
                    fVar2.getClass();
                    D8.f.d(strOfflineLyricsFilePath);
                    throw e10;
                }
            case 13:
                ((Boolean) obj).getClass();
                int i15 = SettingsFragment.f49489Y;
                ((PinViewModel) ((SettingsFragment) obj2).f49501c.getValue()).open();
                return Unit.f62964a;
            case 14:
                p013ab.c data = (p013ab.c) obj;
                kotlin.jvm.internal.l.g(data, "data");
                int i16 = SocialProfileFragment.f50066g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj2;
                SocialProfileStatus socialProfileStatus = SocialProfileStatus.PROFILE_SELF;
                SocialProfileStatus socialProfileStatus2 = data.f28947e;
                boolean z11 = socialProfileStatus2 == socialProfileStatus;
                boolean z12 = socialProfileStatus2 == SocialProfileStatus.PROFILE_BLOCKED;
                if (socialProfileStatus2 != SocialProfileStatus.PROFILE_FOLLOWING && socialProfileStatus2 != SocialProfileStatus.PROFILE_FOLLOW_REQUESTED) {
                    z10 = false;
                }
                com.apple.android.music.ui.modal.Z z13 = new com.apple.android.music.ui.modal.Z("share", SocialProfileFragment.w1(socialProfileFragment, R.drawable.ic_actionsheet_share), new C4091c0(null, socialProfileFragment.getString(R.string.share_profile), 0L, null, 0, 125), new K.L0(socialProfileFragment, i11), 0);
                int i17 = R.drawable.actionsheet_follow;
                if (z11) {
                    listT = p042bi.o.t(z13, new com.apple.android.music.ui.modal.Z("edit", SocialProfileFragment.w1(socialProfileFragment, R.drawable.actionsheet_follow), new C4091c0(null, socialProfileFragment.getString(R.string.profile_edit), 0L, null, 0, 125), new C1131j(socialProfileFragment, i10), 0));
                } else if (z12) {
                    listT = p042bi.o.t(z13, new com.apple.android.music.ui.modal.Z("unblock", SocialProfileFragment.w1(socialProfileFragment, R.drawable.actionsheet_unblock), new C4091c0(null, socialProfileFragment.getString(R.string.unblock_user), 0L, null, 0, 125), new C0966i(socialProfileFragment, 6), 0));
                } else {
                    if (z10) {
                        i17 = R.drawable.actionsheet_unfollow;
                    }
                    listT = p042bi.o.t(new com.apple.android.music.ui.modal.Z("follow", SocialProfileFragment.w1(socialProfileFragment, i17), new C4091c0(null, socialProfileFragment.getString(z10 ? R.string.unfollow_profile : R.string.follow_profile), 0L, null, 0, 125), new C1810u(socialProfileFragment, i11), 0), z13, new com.apple.android.music.ui.modal.Z("block", SocialProfileFragment.w1(socialProfileFragment, R.drawable.actionsheet_block), new C4091c0(null, socialProfileFragment.getString(R.string.block_user), 0L, null, 0, 125), new C1124c(socialProfileFragment, i10), 0), new com.apple.android.music.ui.modal.Z("report", SocialProfileFragment.w1(socialProfileFragment, R.drawable.actionsheet_report_profile), new C4091c0(null, socialProfileFragment.getString(R.string.profile_report_concern), 0L, null, 0, 125), new I.A0(socialProfileFragment, 12), 0));
                }
                List list = listT;
                String str4 = data.f28946d;
                socialProfileFragment.showModalBottomSheet(new com.apple.android.music.ui.modal.O0(list, (C4134y0) null, (O0.i) null, new com.apple.android.music.ui.modal.b1(str4 != null ? new com.apple.android.music.ui.modal.X(null, str4, null, Kf.f.f(O0.i.a.f14365a, p003a0.h.f28635a), 0L, 0.0f, 0.0f, null, null, false, null, null, null, 1048565) : null, new C4091c0(null, data.f28944b, 0L, null, 0, 125), null, null, null, 20), 22));
                return Unit.f62964a;
            default:
                X0.e record = (X0.e) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                ((X0.c) obj2).Z1();
                return Unit.f62964a;
        }
    }
}
