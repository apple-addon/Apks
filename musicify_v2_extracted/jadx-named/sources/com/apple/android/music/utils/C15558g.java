package com.apple.android.music.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.View;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import p177I6.C2282P;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: com.apple.android.music.utils.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15558g implements Continuation<StoreLoc> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15555f f52646a;

    /* JADX INFO: renamed from: com.apple.android.music.utils.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f52647a;

        public a(String str) {
            this.f52647a = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String installingPackageName;
            C15555f c15555f = C15558g.this.f52646a;
            String packageName = c15555f.f52639a.getPackageName();
            PackageManager packageManager = c15555f.f52639a.getPackageManager();
            try {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                C15564i c15564i = C15564i.f52666a;
                try {
                    installingPackageName = contextM15193a.getPackageManager().getInstallSourceInfo(contextM15193a.getPackageName()).getInstallingPackageName();
                } catch (Throwable unused) {
                    installingPackageName = null;
                }
                if (!"com.android.vending".equals(installingPackageName)) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(this.f52647a));
                    if (intent.resolveActivity(packageManager) != null) {
                        c15555f.f52639a.startActivity(intent);
                        return;
                    }
                    return;
                }
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName));
                if (intent2.resolveActivity(packageManager) != null) {
                    c15555f.f52639a.startActivity(intent2);
                }
            } catch (Exception unused2) {
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(c15555f.f52639a.getResources().getString(R.string.play_store_url) + packageName));
                if (intent3.resolveActivity(packageManager) != null) {
                    c15555f.f52639a.startActivity(intent3);
                }
            }
        }
    }

    public C15558g(C15555f c15555f) {
        this.f52646a = c15555f;
    }

    @Override // kotlin.coroutines.Continuation
    public final InterfaceC18310e getContext() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        String valueByKey = ((StoreLoc) obj).getValueByKey("FUSE.Android.Download.Url");
        ArrayList<C11378b.d> arrayList = new ArrayList<>();
        C15555f c15555f = this.f52646a;
        arrayList.add(new C11378b.d(c15555f.f52639a.getString(R.string.update_dialog_button2), null));
        Context context = c15555f.f52639a;
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(context.getString(R.string.update_dialog_button1), new a(valueByKey)));
        cVarM3638d.f41406a = context.getString(R.string.update_dialog_title).toUpperCase();
        cVarM3638d.f41407b = context.getString(R.string.update_dialog_message);
        cVarM3638d.f41408c = arrayList;
        C11378b.m15723e1(cVarM3638d).show(c15555f.f52640b, "b");
    }
}
