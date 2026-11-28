package p186ie;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;
import p423ue.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f59782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59784c = 0;

    public A(Context context) {
        this.f59782a = context;
    }

    public final synchronized int a() {
        PackageInfo packageInfoB;
        if (this.f59783b == 0) {
            try {
                packageInfoB = c.a(this.f59782a).b(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e10) {
                "Failed to find package ".concat(e10.toString());
                packageInfoB = null;
            }
            if (packageInfoB != null) {
                this.f59783b = packageInfoB.versionCode;
            }
        }
        return this.f59783b;
    }

    public final synchronized int b() {
        int i10 = this.f59784c;
        if (i10 != 0) {
            return i10;
        }
        Context context = this.f59782a;
        PackageManager packageManager = context.getPackageManager();
        if (c.a(context).f76877a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            return 0;
        }
        Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
        intent.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.isEmpty()) {
            this.f59784c = 2;
            return 2;
        }
        this.f59784c = 2;
        return 2;
    }
}
