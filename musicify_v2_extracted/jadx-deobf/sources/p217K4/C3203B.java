package p217K4;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.session.MediaSessionManager;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.Objects;
import p047C3.C0550x;

/* JADX INFO: renamed from: K4.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3203B {

    /* JADX INFO: renamed from: b */
    public static final Object f10619b = new Object();

    /* JADX INFO: renamed from: c */
    public static volatile C3203B f10620c;

    /* JADX INFO: renamed from: a */
    public a f10621a;

    /* JADX INFO: renamed from: K4.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public Context f10622a;

        /* JADX INFO: renamed from: b */
        public ContentResolver f10623b;

        /* JADX INFO: renamed from: a */
        public final boolean m5053a(c cVar, String str) {
            int i10 = cVar.f10626b;
            Context context = this.f10622a;
            if (i10 < 0) {
                return context.getPackageManager().checkPermission(str, cVar.f10625a) == 0;
            }
            return context.checkPermission(str, i10, cVar.f10627c) == 0;
        }
    }

    /* JADX INFO: renamed from: K4.B$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends d {
    }

    /* JADX INFO: renamed from: K4.B$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final String f10625a;

        /* JADX INFO: renamed from: b */
        public final int f10626b;

        /* JADX INFO: renamed from: c */
        public final int f10627c;

        public d(String str, int i10, int i11) {
            this.f10625a = str;
            this.f10626b = i10;
            this.f10627c = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            int i10 = this.f10627c;
            String str = this.f10625a;
            int i11 = this.f10626b;
            if (i11 < 0 || dVar.f10626b < 0) {
                return TextUtils.equals(str, dVar.f10625a) && i10 == dVar.f10627c;
            }
            return TextUtils.equals(str, dVar.f10625a) && i11 == dVar.f10626b && i10 == dVar.f10627c;
        }

        public final int hashCode() {
            return Objects.hash(this.f10625a, Integer.valueOf(this.f10627c));
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3203B m5051a(Context context) {
        C3203B c3203b;
        synchronized (f10619b) {
            try {
                if (f10620c == null) {
                    Context applicationContext = context.getApplicationContext();
                    C3203B c3203b2 = new C3203B();
                    a aVar = new a();
                    aVar.f10622a = applicationContext;
                    aVar.f10623b = applicationContext.getContentResolver();
                    c3203b2.f10621a = aVar;
                    f10620c = c3203b2;
                }
                c3203b = f10620c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3203b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5052b(b bVar) {
        c cVar = bVar.f10624a;
        a aVar = this.f10621a;
        Context context = aVar.f10622a;
        int i10 = cVar.f10627c;
        String str = cVar.f10625a;
        try {
            if (context.getPackageManager().getApplicationInfo(cVar.f10625a, 0) != null) {
                if (i10 == 1000 || i10 == Process.myUid() || context.checkPermission("android.permission.MEDIA_CONTENT_CONTROL", cVar.f10626b, cVar.f10627c) == 0 || aVar.m5053a(cVar, "android.permission.STATUS_BAR_SERVICE") || aVar.m5053a(cVar, "android.permission.MEDIA_CONTENT_CONTROL")) {
                    return true;
                }
                String string = Settings.Secure.getString(aVar.f10623b, "enabled_notification_listeners");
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
            C0550x.m1057b("Package " + str + " doesn't exist");
        }
        return false;
    }

    /* JADX INFO: renamed from: K4.B$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final c f10624a;

        public b(String str, int i10, int i11) {
            if (str == null) {
                throw new NullPointerException("package shouldn't be null");
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            this.f10624a = new c(str, i10, i11);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            return this.f10624a.equals(((b) obj).f10624a);
        }

        public final int hashCode() {
            return this.f10624a.hashCode();
        }

        public b(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            String packageName = remoteUserInfo.getPackageName();
            if (packageName != null) {
                if (!TextUtils.isEmpty(packageName)) {
                    this.f10624a = new c(remoteUserInfo.getPackageName(), remoteUserInfo.getPid(), remoteUserInfo.getUid());
                    return;
                }
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            throw new NullPointerException("package shouldn't be null");
        }
    }
}
