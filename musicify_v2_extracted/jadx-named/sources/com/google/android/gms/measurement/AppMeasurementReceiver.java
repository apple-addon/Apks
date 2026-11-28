package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import p371Re.C5134E0;
import p371Re.C5198R0;
import p371Re.C5315m0;
import p810p3.AbstractC21509a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AppMeasurementReceiver extends AbstractC21509a {

    /* JADX INFO: renamed from: c */
    public C5134E0 f55652c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.f55652c == null) {
            this.f55652c = new C5134E0(this);
        }
        C5134E0 c5134e0 = this.f55652c;
        c5134e0.getClass();
        C5315m0 c5315m0 = C5198R0.m7580c(context, null, null).f17828j;
        C5198R0.m7584h(c5315m0);
        if (intent == null) {
            c5315m0.f18227j.m7868b("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        c5315m0.f18220H.m7867a(action, "Local receiver got");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                c5315m0.f18227j.m7868b("Install Referrer Broadcasts are deprecated");
                return;
            }
            return;
        }
        Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
        className.setAction("com.google.android.gms.measurement.UPLOAD");
        c5315m0.f18220H.m7868b("Starting wakeful intent.");
        ((AppMeasurementReceiver) c5134e0.f17453a).getClass();
        SparseArray<PowerManager.WakeLock> sparseArray = AbstractC21509a.f69768a;
        synchronized (sparseArray) {
            try {
                int i10 = AbstractC21509a.f69769b;
                int i11 = i10 + 1;
                AbstractC21509a.f69769b = i11;
                if (i11 <= 0) {
                    AbstractC21509a.f69769b = 1;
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
