package K4;

import C3.C1005x;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.session.MediaSessionManager;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f10498b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile B f10499c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f10500a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f10501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ContentResolver f10502b;

        public final boolean a(c cVar, String str) {
            int i10 = cVar.f10505b;
            Context context = this.f10501a;
            if (i10 < 0) {
                return context.getPackageManager().checkPermission(str, cVar.f10504a) == 0;
            }
            return context.checkPermission(str, i10, cVar.f10506c) == 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10506c;

        public d(String str, int i10, int i11) {
            this.f10504a = str;
            this.f10505b = i10;
            this.f10506c = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            int i10 = this.f10506c;
            String str = this.f10504a;
            int i11 = this.f10505b;
            if (i11 < 0 || dVar.f10505b < 0) {
                return TextUtils.equals(str, dVar.f10504a) && i10 == dVar.f10506c;
            }
            return TextUtils.equals(str, dVar.f10504a) && i11 == dVar.f10505b && i10 == dVar.f10506c;
        }

        public final int hashCode() {
            return Objects.hash(this.f10504a, Integer.valueOf(this.f10506c));
        }
    }

    public static B a(Context context) {
        B b10;
        synchronized (f10498b) {
            try {
                if (f10499c == null) {
                    Context applicationContext = context.getApplicationContext();
                    B b11 = new B();
                    a aVar = new a();
                    aVar.f10501a = applicationContext;
                    aVar.f10502b = applicationContext.getContentResolver();
                    b11.f10500a = aVar;
                    f10499c = b11;
                }
                b10 = f10499c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return b10;
    }

    public final boolean b(b bVar) {
        c cVar = bVar.f10503a;
        a aVar = this.f10500a;
        Context context = aVar.f10501a;
        int i10 = cVar.f10506c;
        String str = cVar.f10504a;
        try {
            if (context.getPackageManager().getApplicationInfo(cVar.f10504a, 0) != null) {
                if (i10 == 1000 || i10 == Process.myUid() || context.checkPermission("android.permission.MEDIA_CONTENT_CONTROL", cVar.f10505b, cVar.f10506c) == 0 || aVar.a(cVar, "android.permission.STATUS_BAR_SERVICE") || aVar.a(cVar, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString(aVar.f10502b, "enabled_notification_listeners");
                if (string != null) {
                    for (String str2 : string.split(":")) {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str2);
                        if (componentNameUnflattenFromString != null && componentNameUnflattenFromString.getPackageName().equals(str)) {
                            return true;
                        }
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            C1005x.b("Package " + str + " doesn't exist");
        }
        return false;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f10503a;

        public b(String str, int i10, int i11) {
            if (str == null) {
                throw new NullPointerException("package shouldn't be null");
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            this.f10503a = new c(str, i10, i11);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            return this.f10503a.equals(((b) obj).f10503a);
        }

        public final int hashCode() {
            return this.f10503a.hashCode();
        }

        public b(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            String packageName = remoteUserInfo.getPackageName();
            if (packageName != null) {
                if (!TextUtils.isEmpty(packageName)) {
                    this.f10503a = new c(remoteUserInfo.getPackageName(), remoteUserInfo.getPid(), remoteUserInfo.getUid());
                    return;
                }
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            throw new NullPointerException("package shouldn't be null");
        }
    }
}
