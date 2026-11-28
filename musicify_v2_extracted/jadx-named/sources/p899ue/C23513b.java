package p899ue;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Process;

/* JADX INFO: renamed from: ue.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23513b {

    /* JADX INFO: renamed from: a */
    public final Context f78631a;

    public C23513b(Context context) {
        this.f78631a = context;
    }

    /* JADX INFO: renamed from: a */
    public final ApplicationInfo m29835a(int i10, String str) throws PackageManager.NameNotFoundException {
        return this.f78631a.getPackageManager().getApplicationInfo(str, i10);
    }

    /* JADX INFO: renamed from: b */
    public final PackageInfo m29836b(int i10, String str) throws PackageManager.NameNotFoundException {
        return this.f78631a.getPackageManager().getPackageInfo(str, i10);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m29837c() {
        int callingUid = Binder.getCallingUid();
        int iMyUid = Process.myUid();
        Context context = this.f78631a;
        if (callingUid == iMyUid) {
            return C23512a.m29829i(context);
        }
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return context.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }
}
