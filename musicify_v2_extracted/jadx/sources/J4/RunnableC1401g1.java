package J4;

import C3.C1005x;
import K3.C1620x;
import K4.InterfaceC1622b;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.session.MediaController;
import android.os.Handler;
import android.os.RemoteException;

/* JADX INFO: renamed from: J4.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1401g1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8584c;

    public /* synthetic */ RunnableC1401g1(Object obj, int i10, Object obj2) {
        this.f8582a = i10;
        this.f8583b = obj;
        this.f8584c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 1;
        switch (this.f8582a) {
            case 0:
                C1441o1 c1441o1 = (C1441o1) this.f8583b;
                K4.x xVar = new K4.x(c1441o1.f8842a, (K4.A.h) this.f8584c);
                c1441o1.f8850i = xVar;
                C1441o1.b bVar = c1441o1.f8846e;
                Handler handler = c1441o1.h().f7998e;
                if (!xVar.f10651b.add(bVar)) {
                    C1005x.g("the callback has already been registered");
                    return;
                }
                if (handler == null) {
                    handler = new Handler();
                }
                bVar.n(handler);
                K4.x.c cVar = xVar.f10650a;
                MediaController mediaController = cVar.f10659a;
                K4.x.a.b bVar2 = bVar.f10652a;
                bVar2.getClass();
                mediaController.registerCallback(bVar2, handler);
                synchronized (cVar.f10660b) {
                    InterfaceC1622b interfaceC1622bA = cVar.f10663e.a();
                    if (interfaceC1622bA != null) {
                        K4.x.a.BinderC0093a binderC0093a = new K4.x.a.BinderC0093a(bVar);
                        cVar.f10662d.put(bVar, binderC0093a);
                        bVar.f10654c = binderC0093a;
                        try {
                            interfaceC1622bA.O1(binderC0093a);
                            bVar.m(13, null);
                        } catch (RemoteException | SecurityException e10) {
                            C1005x.e("Dead object in registerCallback.", e10);
                        }
                    } else {
                        bVar.f10654c = null;
                        cVar.f10661c.add(bVar);
                    }
                    break;
                }
                return;
            case 1:
                C1620x.b bVar3 = (C1620x.b) this.f8583b;
                bVar3.getClass();
                AudioDeviceInfo routedDevice = ((AudioRouting) this.f8584c).getRoutedDevice();
                if (routedDevice != null) {
                    bVar3.f10462c.post(new V2(bVar3, i10, routedDevice));
                    return;
                }
                return;
            case 2:
                p089e.i iVar = (p089e.i) this.f8583b;
                p089e.y yVar = (p089e.y) this.f8584c;
                int i11 = p089e.i.f56998V;
                iVar.f61764a.a(new p089e.h(yVar, iVar));
                return;
            default:
                p443vg.z zVar = (p443vg.z) this.f8583b;
                String str = (String) this.f8584c;
                p481xg.o oVar = zVar.f77872h.f77841d;
                oVar.getClass();
                String strA = p481xg.e.a(1024, str);
                synchronized (oVar.f83904g) {
                    try {
                        String reference = oVar.f83904g.getReference();
                        if (strA == null ? reference == null : strA.equals(reference)) {
                            return;
                        }
                        oVar.f83904g.set(strA, true);
                        oVar.f83899b.f82339b.a(new RunnableC1430m0(oVar, 3));
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }
}
