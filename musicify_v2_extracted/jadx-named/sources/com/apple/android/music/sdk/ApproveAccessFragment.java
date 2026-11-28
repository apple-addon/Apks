package com.apple.android.music.sdk;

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
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15564i;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p054Ca.ViewOnClickListenerC0611a;
import p054Ca.ViewOnClickListenerC0612b;
import p089E1.C0953M;
import p195J3.C2505j;
import p609e.AbstractC18209t;
import p609e.C18214y;
import p731k8.C19754V;
import p843r2.C22902c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/sdk/ApproveAccessFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ApproveAccessFragment extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public boolean f50083a;

    /* JADX INFO: renamed from: com.apple.android.music.sdk.ApproveAccessFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14616a extends AbstractC18209t {
        public C14616a() {
            super(true);
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: b */
        public final void mo6725b() {
            ApproveAccessFragment.this.m18867d1(false);
        }
    }

    public ApproveAccessFragment() {
        super(R.layout.activity_approve_access);
    }

    /* JADX INFO: renamed from: d1 */
    public final void m18867d1(boolean z10) {
        if (this.f50083a) {
            return;
        }
        this.f50083a = true;
        C19754V.m26291d(C22902c.m29230a(new Pair("consent_granted", Boolean.valueOf(z10))), this, "sdk_approve_access_consent");
        C0953M.m1666g(this).f14923b.m7313l(R.id.sdk_approve_access_fragment, true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.AppTheme_FullScreenDialog);
        setCancelable(false);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        String str;
        String string2;
        String string3;
        C19981l.m26525g(view, "view");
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
            C15564i c15564i = C15564i.f52666a;
            Context applicationContext = requireContext().getApplicationContext();
            C19981l.m26524f(applicationContext, "getApplicationContext(...)");
            c15564i.getClass();
            try {
                ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(str, 128);
                C19981l.m26524f(applicationInfo, "getApplicationInfo(...)");
                CharSequence applicationLabel = applicationContext.getPackageManager().getApplicationLabel(applicationInfo);
                C19981l.m26524f(applicationLabel, "getApplicationLabel(...)");
                charSequence = applicationLabel;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            string2 = charSequence.toString();
        }
        ((TextView) view.findViewById(R.id.access_request_text1)).setText(Html.fromHtml(getString(R.string.approve_access_main, C2505j.m3999e("<b><font color='", String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(requireContext().getColor(R.color.label_color) & 16777215)}, 1)), "'>", TextUtils.htmlEncode(string2), "</font></b>"))));
        ImageView imageView = (ImageView) view.findViewById(R.id.app_logo);
        if (str.length() != 0) {
            try {
                applicationIcon = requireContext().getPackageManager().getApplicationIcon(str);
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        imageView.setImageDrawable(applicationIcon);
        ((Button) view.findViewById(R.id.btn1)).setOnClickListener(new ViewOnClickListenerC0611a(this, 0));
        view.findViewById(R.id.close_button).setOnClickListener(new ViewOnClickListenerC0612b(this, 0));
        C18214y c18214y = requireComponentDialog().f58548c;
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        c18214y.m24231a(viewLifecycleOwner, new C14616a());
    }
}
