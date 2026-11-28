package Zg;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: renamed from: Zg.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2809a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f28479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f28480e;

    public C2809a(String str, String versionName, String appBuildVersion, q qVar, ArrayList arrayList) {
        String deviceManufacturer = Build.MANUFACTURER;
        kotlin.jvm.internal.l.g(versionName, "versionName");
        kotlin.jvm.internal.l.g(appBuildVersion, "appBuildVersion");
        kotlin.jvm.internal.l.g(deviceManufacturer, "deviceManufacturer");
        this.f28476a = str;
        this.f28477b = versionName;
        this.f28478c = appBuildVersion;
        this.f28479d = qVar;
        this.f28480e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2809a)) {
            return false;
        }
        C2809a c2809a = (C2809a) obj;
        if (!this.f28476a.equals(c2809a.f28476a) || !kotlin.jvm.internal.l.c(this.f28477b, c2809a.f28477b) || !kotlin.jvm.internal.l.c(this.f28478c, c2809a.f28478c)) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return kotlin.jvm.internal.l.c(str, str) && this.f28479d.equals(c2809a.f28479d) && this.f28480e.equals(c2809a.f28480e);
    }

    public final int hashCode() {
        return this.f28480e.hashCode() + ((this.f28479d.hashCode() + J3.C.a(J3.C.a(J3.C.a(this.f28476a.hashCode() * 31, 31, this.f28477b), 31, this.f28478c), 31, Build.MANUFACTURER)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f28476a + ", versionName=" + this.f28477b + ", appBuildVersion=" + this.f28478c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.f28479d + ", appProcessDetails=" + this.f28480e + ')';
    }
}
