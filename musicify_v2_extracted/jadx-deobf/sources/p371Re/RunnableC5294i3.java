package p371Re;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.i3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5294i3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f18116a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18117b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18118c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5307k4 f18119d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5166K2 f18120e;

    public RunnableC5294i3(C5166K2 c5166k2, AtomicReference atomicReference, String str, String str2, C5307k4 c5307k4) {
        this.f18116a = atomicReference;
        this.f18117b = str;
        this.f18118c = str2;
        this.f18119d = c5307k4;
        this.f18120e = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f18116a) {
            try {
                try {
                    C5166K2 c5166k2 = this.f18120e;
                    InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
                    if (interfaceC5212U == null) {
                        c5166k2.mo7589j().f18224f.m7870d("(legacy) Failed to get conditional properties; not connected to service", null, this.f18117b, this.f18118c);
                        this.f18116a.set(Collections.EMPTY_LIST);
                        this.f18116a.notify();
                    } else {
                        if (TextUtils.isEmpty(null)) {
                            this.f18116a.set(interfaceC5212U.mo7615J3(this.f18117b, this.f18118c, this.f18119d));
                        } else {
                            this.f18116a.set(interfaceC5212U.mo7611E0(null, this.f18117b, this.f18118c));
                        }
                        this.f18120e.m7488A();
                        this.f18116a.notify();
                    }
                } catch (RemoteException e10) {
                    this.f18120e.mo7589j().f18224f.m7870d("(legacy) Failed to get conditional properties; remote exception", null, this.f18117b, e10);
                    this.f18116a.set(Collections.EMPTY_LIST);
                    this.f18116a.notify();
                }
            } catch (Throwable th2) {
                this.f18116a.notify();
                throw th2;
            }
        }
    }
}
