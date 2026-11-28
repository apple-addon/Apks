package com.apple.android.music.commerce.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.commerce.SonosViewModel;
import com.apple.android.music.commerce.fragments.StorePageFragment;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SonosStorePageFragment extends StorePageFragment {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public SonosViewModel f39971M;

    public final void Q1(Intent intent) {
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
            Q1(this.f39971M.getErrorIntent(""));
            return;
        }
        if (i10 != 14) {
            super.handleMessage(i10, bundle);
            return;
        }
        String string = bundle.getString("key_string_callback", "");
        Q1(this.f39971M.getSonosResponseIntent(bundle.getBoolean("key_status", false), string));
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment
    public final void s1(View view) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            super.s1(view);
            return;
        }
        f0 store = getViewModelStore();
        e0.c factory = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK = p287ni.a.k(SonosViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        SonosViewModel sonosViewModel = (SonosViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        this.f39971M = sonosViewModel;
        sonosViewModel.parseArguments(arguments);
        Uri uri = Uri.parse(arguments.getString("url"));
        Objects.toString(uri);
        if (uri != null) {
            super.s1(view);
            return;
        }
        if (this.f39971M.getCallbackURL() != null) {
            Q1(this.f39971M.getErrorIntent(""));
        } else if (getActivity() != null) {
            getActivity().setResult(0, null);
            getActivity().finish();
        }
    }
}
