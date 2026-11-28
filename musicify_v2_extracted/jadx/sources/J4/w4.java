package J4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f9095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f9096c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f9097a;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        ComponentName A();

        boolean B();

        MediaSession.Token C();

        int getType();

        int getUid();

        Bundle u();

        String v();

        Object w();

        String x();

        int y();

        Bundle z();
    }

    static {
        p509z3.x.a("media3.session");
        int i10 = C3.d0.f1720a;
        f9095b = Integer.toString(0, 36);
        f9096c = Integer.toString(1, 36);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    public w4(Context context, ComponentName componentName) {
        int i10;
        int i11;
        int i12;
        PackageManager packageManager = context.getPackageManager();
        try {
            i10 = packageManager.getApplicationInfo(componentName.getPackageName(), 0).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            i10 = -1;
        }
        int i13 = i10;
        if (!a(packageManager, "androidx.media3.session.MediaLibraryService", componentName)) {
            if (a(packageManager, "androidx.media3.session.MediaSessionService", componentName)) {
                i12 = 1;
            } else {
                if (!a(packageManager, "android.media.browse.MediaBrowserService", componentName)) {
                    throw new IllegalArgumentException("Failed to resolve SessionToken for " + componentName + ". Manifest doesn't declare one of either MediaSessionService, MediaLibraryService, MediaBrowserService or MediaBrowserServiceCompat. Use service's full name.");
                }
                i11 = 101;
            }
            if (i11 != 101) {
                this.f9097a = new x4(i13, i11, 1000000, 0, componentName.getPackageName(), componentName.getClassName(), componentName, null, Bundle.EMPTY, null);
            } else {
                this.f9097a = new y4(componentName, i13);
            }
        }
        i12 = 2;
        i11 = i12;
        if (i11 != 101) {
            this.f9097a = new x4(i13, i11, 1000000, 0, componentName.getPackageName(), componentName.getClassName(), componentName, null, Bundle.EMPTY, null);
        } else {
            this.f9097a = new y4(componentName, i13);
        }
    }

    public static boolean a(PackageManager packageManager, String str, ComponentName componentName) {
        ServiceInfo serviceInfo;
        Intent intent = new Intent(str);
        intent.setPackage(componentName.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 128);
        if (listQueryIntentServices != null) {
            for (int i10 = 0; i10 < listQueryIntentServices.size(); i10++) {
                ResolveInfo resolveInfo = listQueryIntentServices.get(i10);
                if (resolveInfo != null && (serviceInfo = resolveInfo.serviceInfo) != null && TextUtils.equals(serviceInfo.name, componentName.getClassName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        a aVar = this.f9097a;
        boolean z10 = aVar instanceof x4;
        String str = f9095b;
        if (z10) {
            bundle.putInt(str, 0);
        } else {
            bundle.putInt(str, 1);
        }
        bundle.putBundle(f9096c, aVar.z());
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w4) {
            return this.f9097a.equals(((w4) obj).f9097a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9097a.hashCode();
    }

    public final String toString() {
        return this.f9097a.toString();
    }

    public w4(int i10, int i11, int i12, String str, r rVar, Bundle bundle, MediaSession.Token token) {
        str.getClass();
        IBinder iBinderAsBinder = rVar.asBinder();
        bundle.getClass();
        this.f9097a = new x4(i10, 0, i11, i12, str, "", null, iBinderAsBinder, bundle, token);
    }
}
