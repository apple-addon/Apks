package p371Re;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.k3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5306k3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f18157a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18158b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18159c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5307k4 f18160d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f18161e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C5166K2 f18162f;

    public RunnableC5306k3(C5166K2 c5166k2, AtomicReference atomicReference, String str, String str2, C5307k4 c5307k4, boolean z10) {
        this.f18157a = atomicReference;
        this.f18158b = str;
        this.f18159c = str2;
        this.f18160d = c5307k4;
        this.f18161e = z10;
        this.f18162f = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f18157a) {
            try {
                try {
                    C5166K2 c5166k2 = this.f18162f;
                    InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
                    if (interfaceC5212U == null) {
                        c5166k2.mo7589j().f18224f.m7870d("(legacy) Failed to get user properties; not connected to service", null, this.f18158b, this.f18159c);
                        this.f18157a.set(Collections.EMPTY_LIST);
                        this.f18157a.notify();
                    } else {
                        if (TextUtils.isEmpty(null)) {
                            this.f18157a.set(interfaceC5212U.mo7612E3(this.f18158b, this.f18159c, this.f18161e, this.f18160d));
                        } else {
                            this.f18157a.set(interfaceC5212U.mo7622b0(null, this.f18158b, this.f18159c, this.f18161e));
                        }
                        this.f18162f.m7488A();
                        this.f18157a.notify();
                    }
                } catch (RemoteException e10) {
                    this.f18162f.mo7589j().f18224f.m7870d("(legacy) Failed to get user properties; remote exception", null, this.f18158b, e10);
                    this.f18157a.set(Collections.EMPTY_LIST);
                    this.f18157a.notify();
                }
            } catch (Throwable th2) {
                this.f18157a.notify();
                throw th2;
            }
        }
    }
}
