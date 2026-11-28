package com.apple.android.music.commerce.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class D extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Di.s f40061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f40062b;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ EditText f40063a;

        public a(EditText editText) {
            this.f40063a = editText;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String string = this.f40063a.getText().toString();
            D d10 = D.this;
            d10.f40062b = string;
            if (string == null || !Pattern.compile("^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$").matcher(d10.f40062b).matches()) {
                return;
            }
            Di.s sVar = d10.f40061a;
            String email = d10.f40062b;
            sVar.getClass();
            kotlin.jvm.internal.l.g(email, "email");
            String str = "javascript:Android.sendEmail('" + email + "')";
            StorePageFragment storePageFragment = (StorePageFragment) sVar.f2952b;
            G7.e eVar = storePageFragment.f40137c;
            if (eVar != null) {
                eVar.loadUrl(str);
            }
            D d11 = storePageFragment.f40140f;
            if (d11 != null) {
                d11.f40061a = null;
            }
            if (d11 != null) {
                ExtensionsKt.w(d11);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            D d10 = ((StorePageFragment) D.this.f40061a.f2952b).f40140f;
            if (d10 != null) {
                d10.f40061a = null;
            }
            if (d10 != null) {
                ExtensionsKt.w(d10);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().getWindow().requestFeature(1);
        return (LinearLayout) layoutInflater.inflate(R.layout.fragment_send_email, viewGroup, true);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f40062b = "";
        ((CustomTextButton) view.findViewById(R.id.send_button)).setOnClickListener(new a((EditText) view.findViewById(R.id.send_input)));
        ((CustomTextButton) view.findViewById(R.id.cancel_button)).setOnClickListener(new b());
    }
}
