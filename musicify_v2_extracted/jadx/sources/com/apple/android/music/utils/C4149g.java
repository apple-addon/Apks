package com.apple.android.music.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.view.View;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.utils.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4149g implements Continuation<StoreLoc> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4147f f51265a;

    /* JADX INFO: renamed from: com.apple.android.music.utils.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f51266a;

        public a(String str) {
            this.f51266a = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String installingPackageName;
            C4147f c4147f = C4149g.this.f51265a;
            String packageName = c4147f.f51258a.getPackageName();
            PackageManager packageManager = c4147f.f51258a.getPackageManager();
            try {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                C4153i c4153i = C4153i.f51285a;
                try {
                    installingPackageName = contextA.getPackageManager().getInstallSourceInfo(contextA.getPackageName()).getInstallingPackageName();
                } catch (Throwable unused) {
                    installingPackageName = null;
                }
                if (!"com.android.vending".equals(installingPackageName)) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(this.f51266a));
                    if (intent.resolveActivity(packageManager) != null) {
                        c4147f.f51258a.startActivity(intent);
                        return;
                    }
                    return;
                }
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName));
                if (intent2.resolveActivity(packageManager) != null) {
                    c4147f.f51258a.startActivity(intent2);
                }
            } catch (Exception unused2) {
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(c4147f.f51258a.getResources().getString(R.string.play_store_url) + packageName));
                if (intent3.resolveActivity(packageManager) != null) {
                    c4147f.f51258a.startActivity(intent3);
                }
            }
        }
    }

    public C4149g(C4147f c4147f) {
        this.f51265a = c4147f;
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        String valueByKey = ((StoreLoc) obj).getValueByKey("FUSE.Android.Download.Url");
        ArrayList<C3368b.d> arrayList = new ArrayList<>();
        C4147f c4147f = this.f51265a;
        arrayList.add(new C3368b.d(c4147f.f51258a.getString(R.string.update_dialog_button2), null));
        Context context = c4147f.f51258a;
        C3368b.c cVarD = I6.P.d(arrayList, new C3368b.d(context.getString(R.string.update_dialog_button1), new a(valueByKey)));
        cVarD.f40223a = context.getString(R.string.update_dialog_title).toUpperCase();
        cVarD.f40224b = context.getString(R.string.update_dialog_message);
        cVarD.f40225c = arrayList;
        C3368b.e1(cVarD).show(c4147f.f51259b, "b");
    }
}
