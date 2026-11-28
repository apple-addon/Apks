package p534Zg;

import android.os.Build;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;

/* JADX INFO: renamed from: Zg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8317a {

    /* JADX INFO: renamed from: a */
    public final String f28883a;

    /* JADX INFO: renamed from: b */
    public final String f28884b;

    /* JADX INFO: renamed from: c */
    public final String f28885c;

    /* JADX INFO: renamed from: d */
    public final C8333q f28886d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f28887e;

    public C8317a(String str, String versionName, String appBuildVersion, C8333q c8333q, ArrayList arrayList) {
        String deviceManufacturer = Build.MANUFACTURER;
        C19981l.m26525g(versionName, "versionName");
        C19981l.m26525g(appBuildVersion, "appBuildVersion");
        C19981l.m26525g(deviceManufacturer, "deviceManufacturer");
        this.f28883a = str;
        this.f28884b = versionName;
        this.f28885c = appBuildVersion;
        this.f28886d = c8333q;
        this.f28887e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8317a)) {
            return false;
        }
        C8317a c8317a = (C8317a) obj;
        if (!this.f28883a.equals(c8317a.f28883a) || !C19981l.m26521c(this.f28884b, c8317a.f28884b) || !C19981l.m26521c(this.f28885c, c8317a.f28885c)) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return C19981l.m26521c(str, str) && this.f28886d.equals(c8317a.f28886d) && this.f28887e.equals(c8317a.f28887e);
    }

    public final int hashCode() {
        return this.f28887e.hashCode() + ((this.f28886d.hashCode() + C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(this.f28883a.hashCode() * 31, 31, this.f28884b), 31, this.f28885c), 31, Build.MANUFACTURER)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f28883a + ", versionName=" + this.f28884b + ", appBuildVersion=" + this.f28885c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.f28886d + ", appProcessDetails=" + this.f28887e + ')';
    }
}
