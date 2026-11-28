package com.google.firebase.analytics;

import Qg.f;
import Qg.g;
import Re.InterfaceC1978s2;
import Ve.n;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.internal.measurement.A0;
import com.google.android.gms.internal.measurement.C0;
import com.google.android.gms.internal.measurement.J0;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p247lg.a;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile FirebaseAnalytics f55544b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0 f55545a;

    public FirebaseAnalytics(C0 c10) {
        C5538m.h(c10);
        this.f55545a = c10;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (f55544b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f55544b == null) {
                        f55544b = new FirebaseAnalytics(C0.a(context, null));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f55544b;
    }

    @Keep
    public static InterfaceC1978s2 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        C0 c0A = C0.a(context, bundle);
        if (c0A == null) {
            return null;
        }
        return new a(c0A);
    }

    @Keep
    public final String getFirebaseInstanceId() {
        try {
            Object obj = f.f15835m;
            return (String) n.b(((f) p229kg.f.c().b(g.class)).getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw new IllegalStateException(e10);
        } catch (ExecutionException e11) {
            throw new IllegalStateException(e11.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public final void setCurrentScreen(Activity activity, String str, String str2) {
        C0 c10 = this.f55545a;
        c10.getClass();
        c10.b(new J0(c10, A0.a0(activity), str, str2));
    }
}
