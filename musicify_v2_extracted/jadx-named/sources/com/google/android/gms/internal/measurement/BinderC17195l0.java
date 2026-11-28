package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC17195l0 extends AbstractBinderC17216o0 {

    /* JADX INFO: renamed from: f */
    public final AtomicReference<Bundle> f55249f;

    /* JADX INFO: renamed from: g */
    public boolean f55250g;

    public BinderC17195l0() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        this.f55249f = new AtomicReference<>();
    }

    /* JADX INFO: renamed from: j1 */
    public static <T> T m21570j1(Bundle bundle, Class<T> cls) {
        Object obj;
        if (bundle == null || (obj = bundle.get("r")) == null) {
            return null;
        }
        return cls.cast(obj);
    }

    /* JADX INFO: renamed from: A */
    public final Bundle m21571A(long j10) {
        Bundle bundle;
        synchronized (this.f55249f) {
            if (!this.f55250g) {
                try {
                    this.f55249f.wait(j10);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = this.f55249f.get();
        }
        return bundle;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17223p0
    /* JADX INFO: renamed from: o */
    public final void mo21572o(Bundle bundle) {
        synchronized (this.f55249f) {
            try {
                try {
                    this.f55249f.set(bundle);
                    this.f55250g = true;
                    this.f55249f.notify();
                } catch (Throwable th2) {
                    this.f55249f.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
