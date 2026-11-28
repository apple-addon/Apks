package com.google.android.gms.internal.measurement;

import F.C1093a;
import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class E2 implements Tf.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Context f53428a;

    @Override // Tf.r
    public final Object get() {
        Tf.h<A2> hVar;
        Tf.h<A2> hVarA;
        Context contextCreateDeviceProtectedStorageContext = this.f53428a;
        Tf.h<A2> hVar2 = C4736z2.a.f53933a;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (C4736z2.a.class) {
            try {
                hVar = C4736z2.a.f53933a;
                if (hVar == null) {
                    String str = Build.TYPE;
                    String str2 = Build.TAGS;
                    C1093a<String, Uri> c1093a = D2.f53424a;
                    if ((str.equals("eng") || str.equals("userdebug")) && (str2.contains("dev-keys") || str2.contains("test-keys"))) {
                        if (!contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                            contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                        }
                        hVarA = C4736z2.a(contextCreateDeviceProtectedStorageContext);
                    } else {
                        hVarA = Tf.a.f21469a;
                    }
                    hVar = hVarA;
                    C4736z2.a.f53933a = hVar;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hVar;
    }
}
