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
import kotlin.jvm.internal.C19981l;
import p084Di.C0896s;
import p137G7.C1577e;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C11318D extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public C0896s f41241a;

    /* JADX INFO: renamed from: b */
    public String f41242b;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ EditText f41243a;

        public a(EditText editText) {
            this.f41243a = editText;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String string = this.f41243a.getText().toString();
            C11318D c11318d = C11318D.this;
            c11318d.f41242b = string;
            if (string == null || !Pattern.compile("^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$").matcher(c11318d.f41242b).matches()) {
                return;
            }
            C0896s c0896s = c11318d.f41241a;
            String email = c11318d.f41242b;
            c0896s.getClass();
            C19981l.m26525g(email, "email");
            String str = "javascript:Android.sendEmail('" + email + "')";
            StorePageFragment storePageFragment = (StorePageFragment) c0896s.f2955b;
            C1577e c1577e = storePageFragment.f41318c;
            if (c1577e != null) {
                c1577e.loadUrl(str);
            }
            C11318D c11318d2 = storePageFragment.f41321f;
            if (c11318d2 != null) {
                c11318d2.f41241a = null;
            }
            if (c11318d2 != null) {
                ExtensionsKt.m19317w(c11318d2);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.D$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C11318D c11318d = ((StorePageFragment) C11318D.this.f41241a.f2955b).f41321f;
            if (c11318d != null) {
                c11318d.f41241a = null;
            }
            if (c11318d != null) {
                ExtensionsKt.m19317w(c11318d);
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        getDialog().getWindow().requestFeature(1);
        return (LinearLayout) layoutInflater.inflate(R.layout.fragment_send_email, viewGroup, true);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f41242b = "";
        ((CustomTextButton) view.findViewById(R.id.send_button)).setOnClickListener(new a((EditText) view.findViewById(R.id.send_input)));
        ((CustomTextButton) view.findViewById(R.id.cancel_button)).setOnClickListener(new b());
    }
}
