package p389Sb;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.commerce.fragments.AbstractC11394p;
import com.apple.android.music.commerce.fragments.WelcomeUpsellFragment;
import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.player.C13583A;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1725p;
import p170I.C2098c;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p324P9.C4589a;
import p436Uj.C6877d;
import p436Uj.C6890q;
import p438V0.C7009q;
import p438V0.InterfaceC6967M;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p496Xj.C7858c;
import p658gc.C18715d;
import p753lh.C20390b;
import p803oi.InterfaceC21233l;
import p920w0.C23958N2;
import p920w0.C24154n4;
import p984z0.C25549S;

/* JADX INFO: renamed from: Sb.p5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6121p5 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20648a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20649b;

    public /* synthetic */ C6121p5(Object obj, int i10) {
        this.f20648a = i10;
        this.f20649b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Context context;
        Context applicationContext;
        boolean z10 = false;
        switch (this.f20648a) {
            case 0:
                C6072i5 c6072i5 = (C6072i5) this.f20649b;
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                c6072i5.getClass();
                c6072i5.f20487m = new Handler(Looper.getMainLooper());
                if (!c6072i5.f20481g) {
                    try {
                        if (!C20390b.m26863b().m26866e(c6072i5)) {
                            C20390b.m26863b().m26871j(0, c6072i5, false);
                        }
                        c6072i5.f20481g = true;
                    } catch (Exception unused) {
                        c6072i5.f20481g = false;
                    }
                    break;
                }
                C6093l5 c6093l5 = c6072i5.f20480f;
                if (c6093l5 == null) {
                    c6093l5 = new C6093l5(c6072i5);
                    c6072i5.f20480f = c6093l5;
                }
                C12357a.m16325u(c6093l5);
                C12357a.m16321q(c6093l5);
                C6877d c6877d = c6072i5.f20483i;
                if (c6877d == null || !C4054H.m6148g(c6877d)) {
                    C7858c c7858c = C4087Y.f13770a;
                    C6877d c6877dM6142a = C4054H.m6142a(C6890q.f23247a.plus(C1725p.m2943c()));
                    c6072i5.f20483i = c6877dM6142a;
                    c6072i5.f20484j = C4101g.m6221c(c6877dM6142a, null, null, new C6114o5(c6072i5, null), 3);
                }
                return new C6135r5(c6072i5);
            case 1:
                ((Boolean) obj).booleanValue();
                PlaylistFragment playlistFragment = (PlaylistFragment) this.f20649b;
                PlaylistPageController playlistPageController = playlistFragment.f40112g;
                if (playlistPageController == null) {
                    C19981l.m26531m("playlistPageController");
                    throw null;
                }
                if (playlistPageController.getHasNoSearchResults()) {
                    playlistFragment.m15531B1().refreshData();
                }
                return Unit.f64582a;
            case 2:
                String str = (String) obj;
                WelcomeUpsellFragment welcomeUpsellFragment = (WelcomeUpsellFragment) this.f20649b;
                if (str == null) {
                    welcomeUpsellFragment.showLoader(false, false);
                    CustomTextView customTextView = welcomeUpsellFragment.f41371f;
                    if (customTextView != null) {
                        customTextView.setEnabled(true);
                    }
                    CustomTextButton customTextButton = welcomeUpsellFragment.f41372g;
                    if (customTextButton != null) {
                        customTextButton.setEnabled(true);
                    }
                } else if (str.equals("cip_code_engagementCheckInProgress")) {
                    welcomeUpsellFragment.showLoader(true, false);
                    CustomTextView customTextView2 = welcomeUpsellFragment.f41371f;
                    if (customTextView2 != null) {
                        customTextView2.setEnabled(false);
                    }
                    CustomTextButton customTextButton2 = welcomeUpsellFragment.f41372g;
                    if (customTextButton2 != null) {
                        customTextButton2.setEnabled(false);
                    }
                } else {
                    AbstractC11394p.m15728d1(welcomeUpsellFragment, 1);
                }
                return Unit.f64582a;
            case 3:
                return ((C11883a) this.f20649b).lambda$onCreate$0((C4589a) obj);
            case 4:
                ViewDataBinding splitIntoCharacters = (ViewDataBinding) obj;
                C19981l.m26525g(splitIntoCharacters, "$this$splitIntoCharacters");
                ((C13583A) this.f20649b).getClass();
                return C13583A.m17161w0(splitIntoCharacters);
            case 5:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) this.f20649b;
                InternalDebugSettingsFragment.m18999u1().setForceCellularDataSaverEnabled(zBooleanValue);
                if (!zBooleanValue && (context = internalDebugSettingsFragment.getContext()) != null && (applicationContext = context.getApplicationContext()) != null) {
                    if (InternalDebugSettingsFragment.m18999u1().getUseCellularData(applicationContext)) {
                        C18715d.m24829d().getClass();
                        if (C18715d.m24833h(applicationContext)) {
                            z10 = true;
                        }
                    }
                    InternalDebugSettingsFragment.m18999u1().setCellularDataSaverEnabled(z10);
                }
                return Unit.f64582a;
            case 6:
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                ((InterfaceC7566c) this.f20649b).mo10035Z1();
                return Unit.f64582a;
            case 7:
                InterfaceC6967M interfaceC6967M = (InterfaceC6967M) obj;
                C24154n4 c24154n4 = (C24154n4) this.f20649b;
                float fMo31756a = c24154n4.f81236d.f84565j.mo31756a();
                float fMo30879d = c24154n4.f81236d.m30891e().mo30879d();
                float f10 = fMo31756a < fMo30879d ? fMo30879d - fMo31756a : 0.0f;
                interfaceC6967M.mo9351f1(f10 > 0.0f ? (Float.intBitsToFloat((int) (interfaceC6967M.mo9349c() & 4294967295L)) + f10) / Float.intBitsToFloat((int) (interfaceC6967M.mo9349c() & 4294967295L)) : 1.0f);
                interfaceC6967M.mo9357y0(C7009q.m9456a(0.5f, 0.0f));
                return Unit.f64582a;
            case 8:
                InterfaceC6967M interfaceC6967M2 = (InterfaceC6967M) obj;
                float fFloatValue = ((Number) ((C2098c) this.f20649b).m3481d()).floatValue();
                float fM30306d = C23958N2.m30306d(interfaceC6967M2, fFloatValue);
                float fM30307e = C23958N2.m30307e(interfaceC6967M2, fFloatValue);
                interfaceC6967M2.mo9351f1(fM30307e != 0.0f ? fM30306d / fM30307e : 1.0f);
                interfaceC6967M2.mo9357y0(C23958N2.f80210c);
                return Unit.f64582a;
            default:
                MediaEntity year = (MediaEntity) obj;
                C19981l.m26525g(year, "year");
                int i11 = ReplayInAppFragment.f49762e;
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) this.f20649b;
                replayInAppFragment.m18798t1().onYearSelected(year);
                Context contextRequireContext = replayInAppFragment.requireContext();
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
                Attributes attributes = year.getAttributes();
                EnumC13331b.m16923v(contextRequireContext, clickTargetType, clickActionType, String.valueOf(attributes != null ? attributes.getYear() : null), null);
                return Unit.f64582a;
        }
    }
}
