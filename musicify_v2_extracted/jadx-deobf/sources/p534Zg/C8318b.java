package p534Zg;

import android.os.Build;
import kotlin.jvm.internal.C19981l;
import p195J3.C2448C;

/* JADX INFO: renamed from: Zg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8318b {

    /* JADX INFO: renamed from: a */
    public final String f28888a;

    /* JADX INFO: renamed from: b */
    public final EnumC8332p f28889b;

    /* JADX INFO: renamed from: c */
    public final C8317a f28890c;

    public C8318b(String appId, EnumC8332p logEnvironment, C8317a c8317a) {
        String deviceModel = Build.MODEL;
        String osVersion = Build.VERSION.RELEASE;
        C19981l.m26525g(appId, "appId");
        C19981l.m26525g(deviceModel, "deviceModel");
        C19981l.m26525g(osVersion, "osVersion");
        C19981l.m26525g(logEnvironment, "logEnvironment");
        this.f28888a = appId;
        this.f28889b = logEnvironment;
        this.f28890c = c8317a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8318b)) {
            return false;
        }
        C8318b c8318b = (C8318b) obj;
        if (!C19981l.m26521c(this.f28888a, c8318b.f28888a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!C19981l.m26521c(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return C19981l.m26521c(str2, str2) && this.f28889b == c8318b.f28889b && this.f28890c.equals(c8318b.f28890c);
    }

    public final int hashCode() {
        return this.f28890c.hashCode() + ((this.f28889b.hashCode() + C2448C.m3853a((((Build.MODEL.hashCode() + (this.f28888a.hashCode() * 31)) * 31) + 47594047) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.f28888a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=2.0.9, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + this.f28889b + ", androidAppInfo=" + this.f28890c + ')';
    }
}
