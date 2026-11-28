package ie;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;
import p899ue.C23514c;

/* JADX INFO: renamed from: ie.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19143A {

    /* JADX INFO: renamed from: a */
    public final Context f61350a;

    /* JADX INFO: renamed from: b */
    public int f61351b;

    /* JADX INFO: renamed from: c */
    public int f61352c = 0;

    public C19143A(Context context) {
        this.f61350a = context;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m25381a() {
        PackageInfo packageInfoM29836b;
        if (this.f61351b == 0) {
            try {
                packageInfoM29836b = C23514c.m29838a(this.f61350a).m29836b(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e10) {
                "Failed to find package ".concat(e10.toString());
                packageInfoM29836b = null;
            }
            if (packageInfoM29836b != null) {
                this.f61351b = packageInfoM29836b.versionCode;
            }
        }
        return this.f61351b;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized int m25382b() {
        int i10 = this.f61352c;
        if (i10 != 0) {
            return i10;
        }
        Context context = this.f61350a;
        PackageManager packageManager = context.getPackageManager();
        if (C23514c.m29838a(context).f78631a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            return 0;
        }
        Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
        intent.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.isEmpty()) {
            this.f61352c = 2;
            return 2;
        }
        this.f61352c = 2;
        return 2;
    }
}
