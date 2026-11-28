package p283ne;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC5527b f65927b;

    public U(AbstractC5527b abstractC5527b, int i10) {
        Objects.requireNonNull(abstractC5527b);
        this.f65927b = abstractC5527b;
        this.f65926a = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i10;
        int i11;
        if (iBinder == null) {
            AbstractC5527b abstractC5527b = this.f65927b;
            synchronized (abstractC5527b.f65956h) {
                i10 = abstractC5527b.f65938L;
            }
            if (i10 == 3) {
                abstractC5527b.f65946Y = true;
                i11 = 5;
            } else {
                i11 = 4;
            }
            Q q2 = abstractC5527b.f65955g;
            q2.sendMessage(q2.obtainMessage(i11, abstractC5527b.f65949a0.get(), 16));
            return;
        }
        AbstractC5527b abstractC5527b2 = this.f65927b;
        synchronized (abstractC5527b2.f65957j) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC5527b2.f65958k = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC5535j)) ? new I(iBinder) : (InterfaceC5535j) iInterfaceQueryLocalInterface;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AbstractC5527b abstractC5527b3 = this.f65927b;
        int i12 = this.f65926a;
        abstractC5527b3.getClass();
        W w = new W(abstractC5527b3, 0, null);
        Q q10 = abstractC5527b3.f65955g;
        q10.sendMessage(q10.obtainMessage(7, i12, -1, w));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC5527b abstractC5527b = this.f65927b;
        synchronized (abstractC5527b.f65957j) {
            abstractC5527b.f65958k = null;
        }
        AbstractC5527b abstractC5527b2 = this.f65927b;
        int i10 = this.f65926a;
        Q q2 = abstractC5527b2.f65955g;
        q2.sendMessage(q2.obtainMessage(6, i10, 1));
    }
}
