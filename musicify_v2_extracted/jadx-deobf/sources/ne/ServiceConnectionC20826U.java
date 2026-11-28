package ne;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: renamed from: ne.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC20826U implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final int f67582a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC20834b f67583b;

    public ServiceConnectionC20826U(AbstractC20834b abstractC20834b, int i10) {
        Objects.requireNonNull(abstractC20834b);
        this.f67583b = abstractC20834b;
        this.f67582a = i10;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i10;
        int i11;
        if (iBinder == null) {
            AbstractC20834b abstractC20834b = this.f67583b;
            synchronized (abstractC20834b.f67612h) {
                i10 = abstractC20834b.f67594L;
            }
            if (i10 == 3) {
                abstractC20834b.f67602Y = true;
                i11 = 5;
            } else {
                i11 = 4;
            }
            HandlerC20823Q handlerC20823Q = abstractC20834b.f67611g;
            handlerC20823Q.sendMessage(handlerC20823Q.obtainMessage(i11, abstractC20834b.f67605a0.get(), 16));
            return;
        }
        AbstractC20834b abstractC20834b2 = this.f67583b;
        synchronized (abstractC20834b2.f67613j) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC20834b2.f67614k = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC20850j)) ? new C20815I(iBinder) : (InterfaceC20850j) iInterfaceQueryLocalInterface;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        AbstractC20834b abstractC20834b3 = this.f67583b;
        int i12 = this.f67582a;
        abstractC20834b3.getClass();
        C20828W c20828w = new C20828W(abstractC20834b3, 0, null);
        HandlerC20823Q handlerC20823Q2 = abstractC20834b3.f67611g;
        handlerC20823Q2.sendMessage(handlerC20823Q2.obtainMessage(7, i12, -1, c20828w));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC20834b abstractC20834b = this.f67583b;
        synchronized (abstractC20834b.f67613j) {
            abstractC20834b.f67614k = null;
        }
        AbstractC20834b abstractC20834b2 = this.f67583b;
        int i10 = this.f67582a;
        HandlerC20823Q handlerC20823Q = abstractC20834b2.f67611g;
        handlerC20823Q.sendMessage(handlerC20823Q.obtainMessage(6, i10, 1));
    }
}
