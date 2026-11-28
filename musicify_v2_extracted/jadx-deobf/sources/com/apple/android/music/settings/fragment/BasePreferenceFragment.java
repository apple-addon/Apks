package com.apple.android.music.settings.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.preference.AbstractC9370b;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.MainActivityViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p212K.C3033n1;
import p389Sb.C6074j0;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;", "Landroidx/preference/b;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class BasePreferenceFragment extends AbstractC9370b {

    /* JADX INFO: renamed from: j */
    public final C9163d0 f50504j;

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.BasePreferenceFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14777a extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C14777a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BasePreferenceFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.BasePreferenceFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14778b extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C14778b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BasePreferenceFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.BasePreferenceFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14779c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C14779c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BasePreferenceFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.BasePreferenceFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14780d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C14780d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BasePreferenceFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.BasePreferenceFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14781e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C14781e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BasePreferenceFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.BasePreferenceFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14782f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C14782f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BasePreferenceFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public BasePreferenceFragment() {
        C19966H c19966h = C19965G.f64588a;
        C9009a0.m12306a(this, c19966h.mo26494b(ActivityViewModel.class), new C14777a(), new C14778b(), new C14779c());
        this.f50504j = C9009a0.m12306a(this, c19966h.mo26494b(MainActivityViewModel.class), new C14780d(), new C14781e(), new C14782f());
    }

    @Override // androidx.preference.AbstractC9370b, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        C9163d0 c9163d0 = this.f50504j;
        ((MainActivityViewModel) c9163d0.getValue()).getLiveStatusBarHeight().observe(getViewLifecycleOwner(), new BasePreferenceFragment$sam$androidx_lifecycle_Observer$0(new C3033n1(view, 5)));
        ((MainActivityViewModel) c9163d0.getValue()).getLiveNavBarHeight().observe(getViewLifecycleOwner(), new BasePreferenceFragment$sam$androidx_lifecycle_Observer$0(new C6074j0(view, 5)));
    }
}
