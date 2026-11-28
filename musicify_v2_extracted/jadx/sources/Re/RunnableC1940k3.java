package Re;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1940k3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f17925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f17928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f17929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ K2 f17930f;

    public RunnableC1940k3(K2 k10, AtomicReference atomicReference, String str, String str2, k4 k4Var, boolean z10) {
        this.f17925a = atomicReference;
        this.f17926b = str;
        this.f17927c = str2;
        this.f17928d = k4Var;
        this.f17929e = z10;
        this.f17930f = k10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f17925a) {
            try {
                try {
                    K2 k10 = this.f17930f;
                    U u9 = k10.f17447d;
                    if (u9 == null) {
                        k10.j().f17991f.d("(legacy) Failed to get user properties; not connected to service", null, this.f17926b, this.f17927c);
                        this.f17925a.set(Collections.EMPTY_LIST);
                        this.f17925a.notify();
                    } else {
                        if (TextUtils.isEmpty(null)) {
                            this.f17925a.set(u9.E3(this.f17926b, this.f17927c, this.f17929e, this.f17928d));
                        } else {
                            this.f17925a.set(u9.b0(null, this.f17926b, this.f17927c, this.f17929e));
                        }
                        this.f17930f.A();
                        this.f17925a.notify();
                    }
                } catch (RemoteException e10) {
                    this.f17930f.j().f17991f.d("(legacy) Failed to get user properties; remote exception", null, this.f17926b, e10);
                    this.f17925a.set(Collections.EMPTY_LIST);
                    this.f17925a.notify();
                }
            } catch (Throwable th2) {
                this.f17925a.notify();
                throw th2;
            }
        }
    }
}
