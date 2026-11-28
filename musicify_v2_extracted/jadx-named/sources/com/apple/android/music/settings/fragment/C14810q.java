package com.apple.android.music.settings.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10937U;
import com.apple.android.music.commerce.SettingsDetailWebViewModel;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p025B3.C0230b;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: com.apple.android.music.settings.fragment.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C14810q extends StorePageFragment {

    /* JADX INFO: renamed from: Q */
    public static final /* synthetic */ int f50580Q = 0;

    /* JADX INFO: renamed from: M */
    public SettingsDetailWebViewModel f50581M;

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: A1 */
    public final WebViewModel mo15664A1() {
        return this.f50581M;
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.C11320F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C9167f0 store = getViewModelStore();
        C9165e0.c factory = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(SettingsDetailWebViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f50581M = (SettingsDetailWebViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.C11320F, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putString("key_page_title", getArguments().getString("MANAGE_SUBSCRIPTION_WEBVIEW_TITLE"));
        bundle2.putInt("key_page_icon", R.drawable.ic_close);
        bundle2.putInt("content_description", R.string.ax_close_button);
        bundle2.putBoolean("toolbar_visible", true);
        m15713q1(bundle2);
        ViewOnClickListenerC10937U viewOnClickListenerC10937U = new ViewOnClickListenerC10937U(this, 2);
        Toolbar toolbar = this.f41323h;
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(viewOnClickListenerC10937U);
        }
        return viewOnCreateView;
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.C11320F
    public final void onSignInCancelled() {
        super.onSignInCancelled();
        ExtensionsKt.m19317w(this);
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: v1 */
    public final void mo15673v1(ITunes.JSButtonsAction jSButtonsAction, String str, String str2) {
        Objects.toString(jSButtonsAction);
        ITunes.JSButtons byLabel = ITunes.JSButtons.getByLabel(str);
        byLabel.setActionOnClick(str2);
        mo15664A1().setCurrentUpButton(byLabel);
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: x1 */
    public final int mo15675x1() {
        return R.layout.itunes_webview_layout;
    }
}
