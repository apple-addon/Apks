package com.google.android.gms.measurement;

import Re.C1947m0;
import Re.E0;
import Re.R0;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementReceiver extends p314p3.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E0 f54207c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.f54207c == null) {
            this.f54207c = new E0(this);
        }
        E0 e10 = this.f54207c;
        e10.getClass();
        C1947m0 c1947m0 = R0.c(context, null, null).f17600j;
        R0.h(c1947m0);
        if (intent == null) {
            c1947m0.f17994j.b("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        c1947m0.f17987H.a(action, "Local receiver got");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                c1947m0.f17994j.b("Install Referrer Broadcasts are deprecated");
                return;
            }
            return;
        }
        Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
        className.setAction("com.google.android.gms.measurement.UPLOAD");
        c1947m0.f17987H.b("Starting wakeful intent.");
        ((AppMeasurementReceiver) e10.f17234a).getClass();
        SparseArray<PowerManager.WakeLock> sparseArray = p314p3.a.f68081a;
        synchronized (sparseArray) {
            try {
                int i10 = p314p3.a.f68082b;
                int i11 = i10 + 1;
                p314p3.a.f68082b = i11;
                if (i11 <= 0) {
                    p314p3.a.f68082b = 1;
                }
                className.putExtra("androidx.contentpager.content.wakelockid", i10);
                ComponentName componentNameStartService = context.startService(className);
                if (componentNameStartService == null) {
                    return;
                }
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + componentNameStartService.flattenToShortString());
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire(DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS);
                sparseArray.put(i10, wakeLockNewWakeLock);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
