package Re;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1930i3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f17884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f17887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K2 f17888e;

    public RunnableC1930i3(K2 k10, AtomicReference atomicReference, String str, String str2, k4 k4Var) {
        this.f17884a = atomicReference;
        this.f17885b = str;
        this.f17886c = str2;
        this.f17887d = k4Var;
        this.f17888e = k10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f17884a) {
            try {
                try {
                    K2 k10 = this.f17888e;
                    U u9 = k10.f17447d;
                    if (u9 == null) {
                        k10.j().f17991f.d("(legacy) Failed to get conditional properties; not connected to service", null, this.f17885b, this.f17886c);
                        this.f17884a.set(Collections.EMPTY_LIST);
                        this.f17884a.notify();
                    } else {
                        if (TextUtils.isEmpty(null)) {
                            this.f17884a.set(u9.J3(this.f17885b, this.f17886c, this.f17887d));
                        } else {
                            this.f17884a.set(u9.E0(null, this.f17885b, this.f17886c));
                        }
                        this.f17888e.A();
                        this.f17884a.notify();
                    }
                } catch (RemoteException e10) {
                    this.f17888e.j().f17991f.d("(legacy) Failed to get conditional properties; remote exception", null, this.f17885b, e10);
                    this.f17884a.set(Collections.EMPTY_LIST);
                    this.f17884a.notify();
                }
            } catch (Throwable th2) {
                this.f17884a.notify();
                throw th2;
            }
        }
    }
}
