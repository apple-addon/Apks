package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import p108F.C1199a;
import p413Tf.AbstractC6466h;
import p413Tf.C6459a;
import p413Tf.InterfaceC6476r;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.E2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C16961E2 implements InterfaceC6476r {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Context f54869a;

    @Override // p413Tf.InterfaceC6476r
    public final Object get() {
        AbstractC6466h<InterfaceC16933A2> abstractC6466h;
        AbstractC6466h<InterfaceC16933A2> abstractC6466hM21768a;
        Context contextCreateDeviceProtectedStorageContext = this.f54869a;
        AbstractC6466h<InterfaceC16933A2> abstractC6466h2 = C17295z2.a.f55378a;
        if (abstractC6466h2 != null) {
            return abstractC6466h2;
        }
        synchronized (C17295z2.a.class) {
            try {
                abstractC6466h = C17295z2.a.f55378a;
                if (abstractC6466h == null) {
                    String str = Build.TYPE;
                    String str2 = Build.TAGS;
                    C1199a<String, Uri> c1199a = C16954D2.f54865a;
                    if ((str.equals("eng") || str.equals("userdebug")) && (str2.contains("dev-keys") || str2.contains("test-keys"))) {
                        if (!contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                            contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                        }
                        abstractC6466hM21768a = C17295z2.m21768a(contextCreateDeviceProtectedStorageContext);
                    } else {
                        abstractC6466hM21768a = C6459a.f21735a;
                    }
                    abstractC6466h = abstractC6466hM21768a;
                    C17295z2.a.f55378a = abstractC6466h;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC6466h;
    }
}
