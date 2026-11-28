package p058cc;

import Nj.Y;
import Uj.q;
import Xj.c;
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
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.I0;
import com.apple.android.music.utils.StoreLoc;
import kotlin.coroutines.Continuation;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class a extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37198a;

    /* JADX INFO: renamed from: cc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0451a implements Continuation<StoreLoc> {
        public C0451a() {
        }

        @Override // kotlin.coroutines.Continuation
        public final e getContext() {
            c cVar = Y.f13596a;
            return q.f22955a;
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object obj) {
            a.this.f37198a = ((StoreLoc) obj).getValueByKey("FUSE.Android.Download.Url");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String installingPackageName;
            a aVar = a.this;
            String packageName = aVar.getActivity().getPackageName();
            PackageManager packageManager = aVar.getActivity().getPackageManager();
            try {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                C4153i c4153i = C4153i.f51285a;
                try {
                    installingPackageName = contextA.getPackageManager().getInstallSourceInfo(contextA.getPackageName()).getInstallingPackageName();
                } catch (Throwable unused) {
                    installingPackageName = null;
                }
                if ("com.android.vending".equals(installingPackageName)) {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName));
                    if (intent.resolveActivity(packageManager) != null) {
                        aVar.startActivity(intent);
                    }
                } else {
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setData(Uri.parse(aVar.f37198a));
                    if (intent2.resolveActivity(packageManager) != null) {
                        aVar.startActivity(intent2);
                    }
                }
            } catch (Exception unused2) {
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(aVar.getResources().getString(R.string.play_store_url) + packageName));
                if (intent3.resolveActivity(packageManager) != null) {
                    aVar.startActivity(intent3);
                }
            }
            ExtensionsKt.w(aVar);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        I0.l(new C0451a());
        setStyle(1, R.style.AppTheme_RoundedDialogBackground);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(R.layout.mandatory_dialog, viewGroup, false);
        getDialog().getWindow().requestFeature(1);
        ((CustomTextButton) viewInflate.findViewById(R.id.update_button)).setOnClickListener(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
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
