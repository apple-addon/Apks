package Sb;

import I.C1231c;
import Nj.C1699g;
import Uj.C2505d;
import V0.C2551q;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.commerce.fragments.AbstractC3382p;
import com.apple.android.music.commerce.fragments.WelcomeUpsellFragment;
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import kotlin.Unit;
import p446w0.C6461n4;

/* JADX INFO: renamed from: Sb.p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2263p5 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20388b;

    public /* synthetic */ C2263p5(Object obj, int i10) {
        this.f20387a = i10;
        this.f20388b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Context context;
        Context applicationContext;
        boolean z10 = false;
        switch (this.f20387a) {
            case 0:
                C2214i5 c2214i5 = (C2214i5) this.f20388b;
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                c2214i5.getClass();
                c2214i5.f20227m = new Handler(Looper.getMainLooper());
                if (!c2214i5.f20222g) {
                    try {
                        if (!p248lh.b.b().e(c2214i5)) {
                            p248lh.b.b().j(0, c2214i5, false);
                        }
                        c2214i5.f20222g = true;
                    } catch (Exception unused) {
                        c2214i5.f20222g = false;
                    }
                    break;
                }
                C2235l5 c2235l5 = c2214i5.f20221f;
                if (c2235l5 == null) {
                    c2235l5 = new C2235l5(c2214i5);
                    c2214i5.f20221f = c2235l5;
                }
                com.apple.android.music.download.controller.a.u(c2235l5);
                com.apple.android.music.download.controller.a.q(c2235l5);
                C2505d c2505d = c2214i5.f20224i;
                if (c2505d == null || !Nj.H.g(c2505d)) {
                    Xj.c cVar = Nj.Y.f13596a;
                    C2505d c2505dA = Nj.H.a(Uj.q.f22955a.plus(Gj.p.c()));
                    c2214i5.f20224i = c2505dA;
                    c2214i5.f20225j = C1699g.c(c2505dA, null, null, new C2256o5(c2214i5, null), 3);
                }
                return new C2276r5(c2214i5);
            case 1:
                ((Boolean) obj).booleanValue();
                PlaylistFragment playlistFragment = (PlaylistFragment) this.f20388b;
                PlaylistPageController playlistPageController = playlistFragment.f38940g;
                if (playlistPageController == null) {
                    kotlin.jvm.internal.l.m("playlistPageController");
                    throw null;
                }
                if (playlistPageController.getHasNoSearchResults()) {
                    playlistFragment.B1().refreshData();
                }
                return Unit.f62964a;
            case 2:
                String str = (String) obj;
                WelcomeUpsellFragment welcomeUpsellFragment = (WelcomeUpsellFragment) this.f20388b;
                if (str == null) {
                    welcomeUpsellFragment.showLoader(false, false);
                    CustomTextView customTextView = welcomeUpsellFragment.f40189f;
                    if (customTextView != null) {
                        customTextView.setEnabled(true);
                    }
                    CustomTextButton customTextButton = welcomeUpsellFragment.f40190g;
                    if (customTextButton != null) {
                        customTextButton.setEnabled(true);
                    }
                } else if (str.equals("cip_code_engagementCheckInProgress")) {
                    welcomeUpsellFragment.showLoader(true, false);
                    CustomTextView customTextView2 = welcomeUpsellFragment.f40189f;
                    if (customTextView2 != null) {
                        customTextView2.setEnabled(false);
                    }
                    CustomTextButton customTextButton2 = welcomeUpsellFragment.f40190g;
                    if (customTextButton2 != null) {
                        customTextButton2.setEnabled(false);
                    }
                } else {
                    AbstractC3382p.d1(welcomeUpsellFragment, 1);
                }
                return Unit.f62964a;
            case 3:
                return ((C3464a) this.f20388b).lambda$onCreate$0((P9.a) obj);
            case 4:
                ViewDataBinding splitIntoCharacters = (ViewDataBinding) obj;
                kotlin.jvm.internal.l.g(splitIntoCharacters, "$this$splitIntoCharacters");
                ((com.apple.android.music.player.A) this.f20388b).getClass();
                return com.apple.android.music.player.A.w0(splitIntoCharacters);
            case 5:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) this.f20388b;
                InternalDebugSettingsFragment.u1().setForceCellularDataSaverEnabled(zBooleanValue);
                if (!zBooleanValue && (context = internalDebugSettingsFragment.getContext()) != null && (applicationContext = context.getApplicationContext()) != null) {
                    if (InternalDebugSettingsFragment.u1().getUseCellularData(applicationContext)) {
                        p144gc.d.d().getClass();
                        if (p144gc.d.h(applicationContext)) {
                            z10 = true;
                        }
                    }
                    InternalDebugSettingsFragment.u1().setCellularDataSaverEnabled(z10);
                }
                return Unit.f62964a;
            case 6:
                X0.e record = (X0.e) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                ((X0.c) this.f20388b).Z1();
                return Unit.f62964a;
            case 7:
                V0.M m10 = (V0.M) obj;
                C6461n4 c6461n4 = (C6461n4) this.f20388b;
                float fA = c6461n4.f79432d.f82718j.a();
                float fD = c6461n4.f79432d.e().d();
                float f10 = fA < fD ? fD - fA : 0.0f;
                m10.f1(f10 > 0.0f ? (Float.intBitsToFloat((int) (m10.c() & 4294967295L)) + f10) / Float.intBitsToFloat((int) (m10.c() & 4294967295L)) : 1.0f);
                m10.y0(C2551q.a(0.5f, 0.0f));
                return Unit.f62964a;
            case 8:
                V0.M m11 = (V0.M) obj;
                float fFloatValue = ((Number) ((C1231c) this.f20388b).d()).floatValue();
                float fD2 = p446w0.N2.d(m11, fFloatValue);
                float fE = p446w0.N2.e(m11, fFloatValue);
                m11.f1(fE != 0.0f ? fD2 / fE : 1.0f);
                m11.y0(p446w0.N2.f78431c);
                return Unit.f62964a;
            default:
                MediaEntity year = (MediaEntity) obj;
                kotlin.jvm.internal.l.g(year, "year");
                int i11 = ReplayInAppFragment.f48404e;
                ReplayInAppFragment replayInAppFragment = (ReplayInAppFragment) this.f20388b;
                replayInAppFragment.t1().onYearSelected(year);
                Context contextRequireContext = replayInAppFragment.requireContext();
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
                Attributes attributes = year.getAttributes();
                com.apple.android.music.metrics.b.v(contextRequireContext, clickTargetType, clickActionType, String.valueOf(attributes != null ? attributes.getYear() : null), null);
                return Unit.f62964a;
        }
    }
}
