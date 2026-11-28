package com.apple.android.music.onboarding.fragments;

import H0.h;
import H0.i;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2910h;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p308oi.p;
import p312p1.i1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WhatsNewAndGDPRFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f45683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f45684b = a0.a(this, G.f62970a.b(OffersOrStorePageVisibilityViewModel.class), new c(), new d(), new e());

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC2910h {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onStart(C owner) {
            l.g(owner, "owner");
            ((OffersOrStorePageVisibilityViewModel) WhatsNewAndGDPRFragment.this.f45684b.getValue()).onPrivacyPageStarted();
        }

        @Override // androidx.lifecycle.InterfaceC2910h
        public final void onStop(C c10) {
            ((OffersOrStorePageVisibilityViewModel) WhatsNewAndGDPRFragment.this.f45684b.getValue()).onPrivacyPageStopped();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {
        public b() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p036bc.e.b(false, i.c(-1261809893, true, new com.apple.android.music.onboarding.fragments.a(WhatsNewAndGDPRFragment.this), interfaceC6988n2), interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<f0> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return WhatsNewAndGDPRFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<p374s3.a> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return WhatsNewAndGDPRFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<e0.c> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = WhatsNewAndGDPRFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        Resources resources;
        Context context = getContext();
        return (context == null || (resources = context.getResources()) == null || !resources.getBoolean(R.bool.is_tablet)) ? R.style.AppTheme_EdgeToEdgeBottomSheetDialog : super.getTheme();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getLifecycle().a(new a());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        l.g(inflater, "inflater");
        Context contextRequireContext = requireContext();
        l.f(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6, 0);
        composeView.setViewCompositionStrategy(i1.c.f67935a);
        setCancelable(false);
        composeView.setContent(new h(2709257, new b(), true));
        return composeView;
    }
}
