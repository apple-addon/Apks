package com.apple.android.music.settings.fragment;

import K.n1;
import Sb.C2216j0;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.a0;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.MainActivityViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;", "Landroidx/preference/b;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BasePreferenceFragment extends androidx.preference.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d0 f49137j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return BasePreferenceFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BasePreferenceFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = BasePreferenceFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return BasePreferenceFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BasePreferenceFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = BasePreferenceFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public BasePreferenceFragment() {
        H h3 = G.f62970a;
        a0.a(this, h3.b(ActivityViewModel.class), new a(), new b(), new c());
        this.f49137j = a0.a(this, h3.b(MainActivityViewModel.class), new d(), new e(), new f());
    }

    @Override // androidx.preference.b, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        d0 d0Var = this.f49137j;
        ((MainActivityViewModel) d0Var.getValue()).getLiveStatusBarHeight().observe(getViewLifecycleOwner(), new BasePreferenceFragment$sam$androidx_lifecycle_Observer$0(new n1(view, 5)));
        ((MainActivityViewModel) d0Var.getValue()).getLiveNavBarHeight().observe(getViewLifecycleOwner(), new BasePreferenceFragment$sam$androidx_lifecycle_Observer$0(new C2216j0(view, 5)));
    }
}
