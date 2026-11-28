package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.internal.measurement.C16931A0;
import com.google.android.gms.internal.measurement.C16945C0;
import com.google.android.gms.internal.measurement.C16994J0;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kg.C19945f;
import ne.C20856m;
import p352Qg.C4795f;
import p352Qg.InterfaceC4796g;
import p371Re.InterfaceC5353s2;
import p452Ve.C7204n;
import p752lg.C20388a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b */
    public static volatile FirebaseAnalytics f57018b;

    /* JADX INFO: renamed from: a */
    public final C16945C0 f57019a;

    public FirebaseAnalytics(C16945C0 c16945c0) {
        C20856m.m27427h(c16945c0);
        this.f57019a = c16945c0;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (f57018b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f57018b == null) {
                        f57018b = new FirebaseAnalytics(C16945C0.m20746a(context, null));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f57018b;
    }

    @Keep
    public static InterfaceC5353s2 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        C16945C0 c16945c0M20746a = C16945C0.m20746a(context, bundle);
        if (c16945c0M20746a == null) {
            return null;
        }
        return new C20388a(c16945c0M20746a);
    }

    @Keep
    public final String getFirebaseInstanceId() {
        try {
            Object obj = C4795f.f16031m;
            return (String) C7204n.m9690b(((C4795f) C19945f.m26414c().m26417b(InterfaceC4796g.class)).getId(), 30000L, TimeUnit.MILLISECONDS);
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
        C16945C0 c16945c0 = this.f57019a;
        c16945c0.getClass();
        c16945c0.m20747b(new C16994J0(c16945c0, C16931A0.m20731a0(activity), str, str2));
    }
}
