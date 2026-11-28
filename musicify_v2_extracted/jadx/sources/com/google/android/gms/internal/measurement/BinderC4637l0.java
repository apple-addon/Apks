package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC4637l0 extends AbstractBinderC4658o0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference<Bundle> f53805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f53806g;

    public BinderC4637l0() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
        this.f53805f = new AtomicReference<>();
    }

    public static <T> T j1(Bundle bundle, Class<T> cls) {
        Object obj;
        if (bundle == null || (obj = bundle.get("r")) == null) {
            return null;
        }
        return cls.cast(obj);
    }

    public final Bundle A(long j10) {
        Bundle bundle;
        synchronized (this.f53805f) {
            if (!this.f53806g) {
                try {
                    this.f53805f.wait(j10);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = this.f53805f.get();
        }
        return bundle;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4665p0
    public final void o(Bundle bundle) {
        synchronized (this.f53805f) {
            try {
                try {
                    this.f53805f.set(bundle);
                    this.f53806g = true;
                    this.f53805f.notify();
                } catch (Throwable th2) {
                    this.f53805f.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
