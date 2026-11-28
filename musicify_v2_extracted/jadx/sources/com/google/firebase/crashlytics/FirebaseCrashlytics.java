package com.google.firebase.crashlytics;

import J3.N0;
import J4.RunnableC1401g1;
import Ve.F;
import Ve.k;
import Ve.n;
import java.util.Collections;
import java.util.HashMap;
import p229kg.f;
import p366rg.b;
import p443vg.u;
import p443vg.w;
import p443vg.x;
import p443vg.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FirebaseCrashlytics {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f55554a;

    public FirebaseCrashlytics(z zVar) {
        this.f55554a = zVar;
    }

    public static FirebaseCrashlytics getInstance() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) f.c().b(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    public k<Boolean> checkForUnsentReports() {
        u uVar = this.f55554a.f77872h;
        return !uVar.f77854r.compareAndSet(false, true) ? n.e(Boolean.FALSE) : uVar.f77851o.f24187a;
    }

    public void deleteUnsentReports() {
        u uVar = this.f55554a.f77872h;
        uVar.f77852p.d(Boolean.FALSE);
        F f10 = uVar.f77853q.f24187a;
    }

    public boolean didCrashOnPreviousExecution() {
        return this.f55554a.f77871g;
    }

    public boolean isCrashlyticsCollectionEnabled() {
        return this.f55554a.f77866b.b();
    }

    public void log(String str) {
        z zVar = this.f55554a;
        zVar.f77879p.f82338a.a(new x(zVar, System.currentTimeMillis() - zVar.f77868d, str));
    }

    public void recordException(Throwable th2) {
        if (th2 == null) {
            return;
        }
        z zVar = this.f55554a;
        zVar.f77879p.f82338a.a(new w(zVar, th2, Collections.EMPTY_MAP));
    }

    public void sendUnsentReports() {
        u uVar = this.f55554a.f77872h;
        uVar.f77852p.d(Boolean.TRUE);
        F f10 = uVar.f77853q.f24187a;
    }

    public void setCrashlyticsCollectionEnabled(boolean z10) {
        this.f55554a.b(Boolean.valueOf(z10));
    }

    public void setCustomKey(String str, boolean z10) {
        this.f55554a.c(str, Boolean.toString(z10));
    }

    public void setCustomKeys(b bVar) {
        HashMap map = bVar.f75138a;
        z zVar = this.f55554a;
        if (map.isEmpty()) {
            return;
        }
        zVar.f77879p.f82338a.a(new N0(zVar, 1, map));
    }

    public void setUserId(String str) {
        z zVar = this.f55554a;
        zVar.f77879p.f82338a.a(new RunnableC1401g1(zVar, 3, str));
    }

    public void setCrashlyticsCollectionEnabled(Boolean bool) {
        this.f55554a.b(bool);
    }

    public void setCustomKey(String str, double d10) {
        this.f55554a.c(str, Double.toString(d10));
    }

    public void recordException(Throwable th2, b bVar) {
        if (th2 == null) {
            return;
        }
        HashMap map = bVar.f75138a;
        z zVar = this.f55554a;
        zVar.f77879p.f82338a.a(new w(zVar, th2, map));
    }

    public void setCustomKey(String str, float f10) {
        this.f55554a.c(str, Float.toString(f10));
    }

    public void setCustomKey(String str, int i10) {
        this.f55554a.c(str, Integer.toString(i10));
    }

    public void setCustomKey(String str, long j10) {
        this.f55554a.c(str, Long.toString(j10));
    }

    public void setCustomKey(String str, String str2) {
        this.f55554a.c(str, str2);
    }
}
