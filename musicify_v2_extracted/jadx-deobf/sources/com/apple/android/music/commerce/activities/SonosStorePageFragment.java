package com.apple.android.music.commerce.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.commerce.SonosViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p025B3.C0230b;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SonosStorePageFragment extends StorePageFragment {

    /* JADX INFO: renamed from: M */
    public SonosViewModel f41151M;

    /* JADX INFO: renamed from: Q1 */
    public final void m15633Q1(Intent intent) {
        if (getActivity() != null) {
            getActivity().setResult(-1, intent);
            getActivity().finish();
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener
    public final void handleMessage(int i10, Bundle bundle) {
        if (i10 == 0) {
            if (!isAdded() || getContext() == null) {
                return;
            }
            bundle.getString("key_contextstring");
            m15633Q1(this.f41151M.getErrorIntent(""));
            return;
        }
        if (i10 != 14) {
            super.handleMessage(i10, bundle);
            return;
        }
        String string = bundle.getString("key_string_callback", "");
        m15633Q1(this.f41151M.getSonosResponseIntent(bundle.getBoolean("key_status", false), string));
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    /* JADX INFO: renamed from: s1 */
    public final void mo15634s1(View view) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            super.mo15634s1(view);
            return;
        }
        C9167f0 store = getViewModelStore();
        C9165e0.c factory = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(SonosViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        SonosViewModel sonosViewModel = (SonosViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        this.f41151M = sonosViewModel;
        sonosViewModel.parseArguments(arguments);
        Uri uri = Uri.parse(arguments.getString("url"));
        Objects.toString(uri);
        if (uri != null) {
            super.mo15634s1(view);
            return;
        }
        if (this.f41151M.getCallbackURL() != null) {
            m15633Q1(this.f41151M.getErrorIntent(""));
        } else if (getActivity() != null) {
            getActivity().setResult(0, null);
            getActivity().finish();
        }
    }
}
