package com.google.firebase.crashlytics;

import java.util.Collections;
import java.util.HashMap;
import kg.C19945f;
import p195J3.RunnableC2471N0;
import p196J4.RunnableC2706g1;
import p452Ve.AbstractC7201k;
import p452Ve.C7190F;
import p452Ve.C7204n;
import p856rg.C22988b;
import vg.C23802u;
import vg.C23807z;
import vg.RunnableC23804w;
import vg.RunnableC23805x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FirebaseCrashlytics {

    /* JADX INFO: renamed from: a */
    public final C23807z f57028a;

    public FirebaseCrashlytics(C23807z c23807z) {
        this.f57028a = c23807z;
    }

    public static FirebaseCrashlytics getInstance() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) C19945f.m26414c().m26417b(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    public AbstractC7201k<Boolean> checkForUnsentReports() {
        C23802u c23802u = this.f57028a.f79635h;
        return !c23802u.f79617r.compareAndSet(false, true) ? C7204n.m9693e(Boolean.FALSE) : c23802u.f79614o.f24506a;
    }

    public void deleteUnsentReports() {
        C23802u c23802u = this.f57028a.f79635h;
        c23802u.f79615p.m9688d(Boolean.FALSE);
        C7190F c7190f = c23802u.f79616q.f24506a;
    }

    public boolean didCrashOnPreviousExecution() {
        return this.f57028a.f79634g;
    }

    public boolean isCrashlyticsCollectionEnabled() {
        return this.f57028a.f79629b.m30127b();
    }

    public void log(String str) {
        C23807z c23807z = this.f57028a;
        c23807z.f79643p.f84182a.m30703a(new RunnableC23805x(c23807z, System.currentTimeMillis() - c23807z.f79631d, str));
    }

    public void recordException(Throwable th2) {
        if (th2 == null) {
            return;
        }
        C23807z c23807z = this.f57028a;
        c23807z.f79643p.f84182a.m30703a(new RunnableC23804w(c23807z, th2, Collections.EMPTY_MAP));
    }

    public void sendUnsentReports() {
        C23802u c23802u = this.f57028a.f79635h;
        c23802u.f79615p.m9688d(Boolean.TRUE);
        C7190F c7190f = c23802u.f79616q.f24506a;
    }

    public void setCrashlyticsCollectionEnabled(boolean z10) {
        this.f57028a.m30169b(Boolean.valueOf(z10));
    }

    public void setCustomKey(String str, boolean z10) {
        this.f57028a.m30170c(str, Boolean.toString(z10));
    }

    public void setCustomKeys(C22988b c22988b) {
        HashMap map = c22988b.f76864a;
        C23807z c23807z = this.f57028a;
        if (map.isEmpty()) {
            return;
        }
        c23807z.f79643p.f84182a.m30703a(new RunnableC2471N0(c23807z, 1, map));
    }

    public void setUserId(String str) {
        C23807z c23807z = this.f57028a;
        c23807z.f79643p.f84182a.m30703a(new RunnableC2706g1(c23807z, 3, str));
    }

    public void setCrashlyticsCollectionEnabled(Boolean bool) {
        this.f57028a.m30169b(bool);
    }

    public void setCustomKey(String str, double d10) {
        this.f57028a.m30170c(str, Double.toString(d10));
    }

    public void recordException(Throwable th2, C22988b c22988b) {
        if (th2 == null) {
            return;
        }
        HashMap map = c22988b.f76864a;
        C23807z c23807z = this.f57028a;
        c23807z.f79643p.f84182a.m30703a(new RunnableC23804w(c23807z, th2, map));
    }

    public void setCustomKey(String str, float f10) {
        this.f57028a.m30170c(str, Float.toString(f10));
    }

    public void setCustomKey(String str, int i10) {
        this.f57028a.m30170c(str, Integer.toString(i10));
    }

    public void setCustomKey(String str, long j10) {
        this.f57028a.m30170c(str, Long.toString(j10));
    }

    public void setCustomKey(String str, String str2) {
        this.f57028a.m30170c(str, str2);
    }
}
