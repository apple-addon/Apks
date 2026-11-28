package cc;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.utils.C15500I0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.StoreLoc;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: cc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C10283a extends DialogFragment {

    /* JADX INFO: renamed from: a */
    public String f37777a;

    /* JADX INFO: renamed from: cc.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Continuation<StoreLoc> {
        public a() {
        }

        @Override // kotlin.coroutines.Continuation
        public final InterfaceC18310e getContext() {
            C7858c c7858c = C4087Y.f13770a;
            return C6890q.f23247a;
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            C10283a.this.f37777a = ((StoreLoc) obj).getValueByKey("FUSE.Android.Download.Url");
        }
    }

    /* JADX INFO: renamed from: cc.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String installingPackageName;
            C10283a c10283a = C10283a.this;
            String packageName = c10283a.getActivity().getPackageName();
            PackageManager packageManager = c10283a.getActivity().getPackageManager();
            try {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                C15564i c15564i = C15564i.f52666a;
                try {
                    installingPackageName = contextM15193a.getPackageManager().getInstallSourceInfo(contextM15193a.getPackageName()).getInstallingPackageName();
                } catch (Throwable unused) {
                    installingPackageName = null;
                }
                if ("com.android.vending".equals(installingPackageName)) {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName));
                    if (intent.resolveActivity(packageManager) != null) {
                        c10283a.startActivity(intent);
                    }
                } else {
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setData(Uri.parse(c10283a.f37777a));
                    if (intent2.resolveActivity(packageManager) != null) {
                        c10283a.startActivity(intent2);
                    }
                }
            } catch (Exception unused2) {
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(c10283a.getResources().getString(R.string.play_store_url) + packageName));
                if (intent3.resolveActivity(packageManager) != null) {
                    c10283a.startActivity(intent3);
                }
            }
            ExtensionsKt.m19317w(c10283a);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C15500I0.m19347l(new a());
        setStyle(1, R.style.AppTheme_RoundedDialogBackground);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(R.layout.mandatory_dialog, viewGroup, false);
        getDialog().getWindow().requestFeature(1);
        ((CustomTextButton) viewInflate.findViewById(R.id.update_button)).setOnClickListener(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        Window window = getDialog().getWindow();
        window.setLayout(-1, -1);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        window.setAttributes(attributes);
    }
}
