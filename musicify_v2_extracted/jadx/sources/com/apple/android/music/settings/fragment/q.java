package com.apple.android.music.settings.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.U;
import com.apple.android.music.commerce.SettingsDetailWebViewModel;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class q extends StorePageFragment {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f49212Q = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public SettingsDetailWebViewModel f49213M;

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final WebViewModel A1() {
        return this.f49213M;
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        f0 store = getViewModelStore();
        e0.c factory = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK = p287ni.a.k(SettingsDetailWebViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f49213M = (SettingsDetailWebViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putString("key_page_title", getArguments().getString("MANAGE_SUBSCRIPTION_WEBVIEW_TITLE"));
        bundle2.putInt("key_page_icon", R.drawable.ic_close);
        bundle2.putInt("content_description", R.string.ax_close_button);
        bundle2.putBoolean("toolbar_visible", true);
        q1(bundle2);
        U u9 = new U(this, 2);
        Toolbar toolbar = this.f40142h;
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(u9);
        }
        return viewOnCreateView;
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F
    public final void onSignInCancelled() {
        super.onSignInCancelled();
        ExtensionsKt.w(this);
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void v1(ITunes.JSButtonsAction jSButtonsAction, String str, String str2) {
        Objects.toString(jSButtonsAction);
        ITunes.JSButtons byLabel = ITunes.JSButtons.getByLabel(str);
        byLabel.setActionOnClick(str2);
        A1().setCurrentUpButton(byLabel);
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final int x1() {
        return R.layout.itunes_webview_layout;
    }
}
