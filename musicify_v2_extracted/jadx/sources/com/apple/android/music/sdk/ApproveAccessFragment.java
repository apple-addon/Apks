package com.apple.android.music.sdk;

import Ca.b;
import E1.M;
import J3.C1344j;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.utils.C4153i;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p089e.t;
import p089e.y;
import p221k8.V;
import p352r2.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/sdk/ApproveAccessFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApproveAccessFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f48720a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends t {
        public a() {
            super(true);
        }

        @Override // p089e.t
        public final void b() {
            ApproveAccessFragment.this.d1(false);
        }
    }

    public ApproveAccessFragment() {
        super(R.layout.activity_approve_access);
    }

    public final void d1(boolean z10) {
        if (this.f48720a) {
            return;
        }
        this.f48720a = true;
        V.d(c.a(new Pair("consent_granted", Boolean.valueOf(z10))), this, "sdk_approve_access_consent");
        M.g(this).f14735b.l(R.id.sdk_approve_access_fragment, true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.AppTheme_FullScreenDialog);
        setCancelable(false);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        String str;
        String string2;
        String string3;
        l.g(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        Drawable applicationIcon = null;
        CharSequence charSequence = "";
        if (arguments == null || !arguments.containsKey("intent_key_bundle_extra")) {
            if (arguments == null || (string = arguments.getString("sdk_app_package")) == null) {
                string = "";
            }
            if (arguments != null && (string3 = arguments.getString("sdk_app_name")) != null) {
                charSequence = string3;
            }
            str = string;
            string2 = charSequence;
        } else {
            Serializable serializable = arguments.getSerializable("intent_key_bundle_extra");
            HashMap map = serializable instanceof HashMap ? (HashMap) serializable : null;
            if (map == null || (str = (String) map.get("sdk_app_package")) == null) {
                str = "";
            }
            C4153i c4153i = C4153i.f51285a;
            Context applicationContext = requireContext().getApplicationContext();
            l.f(applicationContext, "getApplicationContext(...)");
            c4153i.getClass();
            try {
                ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(str, 128);
                l.f(applicationInfo, "getApplicationInfo(...)");
                CharSequence applicationLabel = applicationContext.getPackageManager().getApplicationLabel(applicationInfo);
                l.f(applicationLabel, "getApplicationLabel(...)");
                charSequence = applicationLabel;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            string2 = charSequence.toString();
        }
        ((TextView) view.findViewById(R.id.access_request_text1)).setText(Html.fromHtml(getString(R.string.approve_access_main, C1344j.e("<b><font color='", String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(requireContext().getColor(R.color.label_color) & 16777215)}, 1)), "'>", TextUtils.htmlEncode(string2), "</font></b>"))));
        ImageView imageView = (ImageView) view.findViewById(R.id.app_logo);
        if (str.length() != 0) {
            try {
                applicationIcon = requireContext().getPackageManager().getApplicationIcon(str);
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        imageView.setImageDrawable(applicationIcon);
        ((Button) view.findViewById(R.id.btn1)).setOnClickListener(new Ca.a(this, 0));
        view.findViewById(R.id.close_button).setOnClickListener(new b(this, 0));
        y yVar = requireComponentDialog().f57035c;
        C viewLifecycleOwner = getViewLifecycleOwner();
        l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        yVar.a(viewLifecycleOwner, new a());
    }
}
