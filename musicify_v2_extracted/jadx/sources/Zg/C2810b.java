package Zg;

import android.os.Build;

/* JADX INFO: renamed from: Zg.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2810b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f28482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2809a f28483c;

    public C2810b(String appId, p logEnvironment, C2809a c2809a) {
        String deviceModel = Build.MODEL;
        String osVersion = Build.VERSION.RELEASE;
        kotlin.jvm.internal.l.g(appId, "appId");
        kotlin.jvm.internal.l.g(deviceModel, "deviceModel");
        kotlin.jvm.internal.l.g(osVersion, "osVersion");
        kotlin.jvm.internal.l.g(logEnvironment, "logEnvironment");
        this.f28481a = appId;
        this.f28482b = logEnvironment;
        this.f28483c = c2809a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2810b)) {
            return false;
        }
        C2810b c2810b = (C2810b) obj;
        if (!kotlin.jvm.internal.l.c(this.f28481a, c2810b.f28481a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!kotlin.jvm.internal.l.c(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return kotlin.jvm.internal.l.c(str2, str2) && this.f28482b == c2810b.f28482b && this.f28483c.equals(c2810b.f28483c);
    }

    public final int hashCode() {
        return this.f28483c.hashCode() + ((this.f28482b.hashCode() + J3.C.a((((Build.MODEL.hashCode() + (this.f28481a.hashCode() * 31)) * 31) + 47594047) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.f28481a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=2.0.9, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + this.f28482b + ", androidAppInfo=" + this.f28483c + ')';
    }
}
