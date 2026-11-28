package p196J4;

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
import p047C3.C0519d0;
import p987z3.C25745x;

/* JADX INFO: renamed from: J4.w4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2805w4 {

    /* JADX INFO: renamed from: b */
    public static final String f9205b;

    /* JADX INFO: renamed from: c */
    public static final String f9206c;

    /* JADX INFO: renamed from: a */
    public final a f9207a;

    /* JADX INFO: renamed from: J4.w4$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: A */
        ComponentName mo4658A();

        /* JADX INFO: renamed from: B */
        boolean mo4659B();

        /* JADX INFO: renamed from: C */
        MediaSession.Token mo4660C();

        int getType();

        int getUid();

        /* JADX INFO: renamed from: u */
        Bundle mo4661u();

        /* JADX INFO: renamed from: v */
        String mo4662v();

        /* JADX INFO: renamed from: w */
        Object mo4663w();

        /* JADX INFO: renamed from: x */
        String mo4664x();

        /* JADX INFO: renamed from: y */
        int mo4665y();

        /* JADX INFO: renamed from: z */
        Bundle mo4666z();
    }

    static {
        C25745x.m32169a("media3.session");
        int i10 = C0519d0.f1713a;
        f9205b = Integer.toString(0, 36);
        f9206c = Integer.toString(1, 36);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    public C2805w4(Context context, ComponentName componentName) {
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
        if (!m4656a(packageManager, "androidx.media3.session.MediaLibraryService", componentName)) {
            if (m4656a(packageManager, "androidx.media3.session.MediaSessionService", componentName)) {
                i12 = 1;
            } else {
                if (!m4656a(packageManager, "android.media.browse.MediaBrowserService", componentName)) {
                    throw new IllegalArgumentException("Failed to resolve SessionToken for " + componentName + ". Manifest doesn't declare one of either MediaSessionService, MediaLibraryService, MediaBrowserService or MediaBrowserServiceCompat. Use service's full name.");
                }
                i11 = 101;
            }
            if (i11 != 101) {
                this.f9207a = new C2811x4(i13, i11, 1000000, 0, componentName.getPackageName(), componentName.getClassName(), componentName, null, Bundle.EMPTY, null);
            } else {
                this.f9207a = new C2817y4(componentName, i13);
            }
        }
        i12 = 2;
        i11 = i12;
        if (i11 != 101) {
            this.f9207a = new C2811x4(i13, i11, 1000000, 0, componentName.getPackageName(), componentName.getClassName(), componentName, null, Bundle.EMPTY, null);
        } else {
            this.f9207a = new C2817y4(componentName, i13);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4656a(PackageManager packageManager, String str, ComponentName componentName) {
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

    /* JADX INFO: renamed from: b */
    public final Bundle m4657b() {
        Bundle bundle = new Bundle();
        a aVar = this.f9207a;
        boolean z10 = aVar instanceof C2811x4;
        String str = f9205b;
        if (z10) {
            bundle.putInt(str, 0);
        } else {
            bundle.putInt(str, 1);
        }
        bundle.putBundle(f9206c, aVar.mo4666z());
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2805w4) {
            return this.f9207a.equals(((C2805w4) obj).f9207a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9207a.hashCode();
    }

    public final String toString() {
        return this.f9207a.toString();
    }

    public C2805w4(int i10, int i11, int i12, String str, InterfaceC2770r interfaceC2770r, Bundle bundle, MediaSession.Token token) {
        str.getClass();
        IBinder iBinderAsBinder = interfaceC2770r.asBinder();
        bundle.getClass();
        this.f9207a = new C2811x4(i10, 0, i11, i12, str, "", null, iBinderAsBinder, bundle, token);
    }
}
