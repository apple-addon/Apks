package com.apple.android.music.onboarding.fragments;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9170h;
import com.apple.android.music.R;
import com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p568bc.C9920e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WhatsNewAndGDPRFragment extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public boolean f46933a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f46934b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(OffersOrStorePageVisibilityViewModel.class), new C13442c(), new C13443d(), new C13444e());

    /* JADX INFO: renamed from: com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13440a implements InterfaceC9170h {
        public C13440a() {
        }

        @Override // androidx.lifecycle.InterfaceC9170h
        public final void onStart(InterfaceC9131C owner) {
            C19981l.m26525g(owner, "owner");
            ((OffersOrStorePageVisibilityViewModel) WhatsNewAndGDPRFragment.this.f46934b.getValue()).onPrivacyPageStarted();
        }

        @Override // androidx.lifecycle.InterfaceC9170h
        public final void onStop(InterfaceC9131C interfaceC9131C) {
            ((OffersOrStorePageVisibilityViewModel) WhatsNewAndGDPRFragment.this.f46934b.getValue()).onPrivacyPageStopped();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13441b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C13441b() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(false, C1853i.m3073c(-1261809893, true, new C13445a(WhatsNewAndGDPRFragment.this), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13442c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C13442c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return WhatsNewAndGDPRFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13443d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C13443d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return WhatsNewAndGDPRFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13444e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C13444e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = WhatsNewAndGDPRFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        Resources resources;
        Context context = getContext();
        return (context == null || (resources = context.getResources()) == null || !resources.getBoolean(R.bool.is_tablet)) ? R.style.AppTheme_EdgeToEdgeBottomSheetDialog : super.getTheme();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getLifecycle().mo12769a(new C13440a());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6, 0);
        composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
        setCancelable(false);
        composeView.setContent(new C1852h(2709257, new C13441b(), true));
        return composeView;
    }
}
