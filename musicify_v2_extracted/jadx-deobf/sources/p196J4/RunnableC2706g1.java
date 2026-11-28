package p196J4;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.session.MediaController;
import android.os.Handler;
import android.os.RemoteException;
import p047C3.C0550x;
import p216K3.C3199x;
import p217K4.C3202A;
import p217K4.C3231x;
import p217K4.InterfaceC3209b;
import p609e.ActivityC18198i;
import p609e.C18197h;
import p609e.C18214y;
import p957xg.C25124e;
import p957xg.C25134o;
import vg.C23807z;

/* JADX INFO: renamed from: J4.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2706g1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8680a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8681b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8682c;

    public /* synthetic */ RunnableC2706g1(Object obj, int i10, Object obj2) {
        this.f8680a = i10;
        this.f8681b = obj;
        this.f8682c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 1;
        switch (this.f8680a) {
            case 0:
                C2754o1 c2754o1 = (C2754o1) this.f8681b;
                C3231x c3231x = new C3231x(c2754o1.f8947a, (C3202A.h) this.f8682c);
                c2754o1.f8955i = c3231x;
                C2754o1.b bVar = c2754o1.f8951e;
                Handler handler = c2754o1.mo4053h().f8089e;
                if (!c3231x.f10773b.add(bVar)) {
                    C0550x.m1062g("the callback has already been registered");
                    return;
                }
                if (handler == null) {
                    handler = new Handler();
                }
                bVar.m5086n(handler);
                C3231x.c cVar = c3231x.f10772a;
                MediaController mediaController = cVar.f10781a;
                C3231x.a.b bVar2 = bVar.f10774a;
                bVar2.getClass();
                mediaController.registerCallback(bVar2, handler);
                synchronized (cVar.f10782b) {
                    InterfaceC3209b interfaceC3209bM5050a = cVar.f10785e.m5050a();
                    if (interfaceC3209bM5050a != null) {
                        C3231x.a.BinderC25978a binderC25978a = new C3231x.a.BinderC25978a(bVar);
                        cVar.f10784d.put(bVar, binderC25978a);
                        bVar.f10776c = binderC25978a;
                        try {
                            interfaceC3209bM5050a.mo5046O1(binderC25978a);
                            bVar.m5085m(13, null);
                        } catch (RemoteException | SecurityException e10) {
                            C0550x.m1060e("Dead object in registerCallback.", e10);
                        }
                    } else {
                        bVar.f10776c = null;
                        cVar.f10783c.add(bVar);
                    }
                    break;
                }
                return;
            case 1:
                C3199x.b bVar3 = (C3199x.b) this.f8681b;
                bVar3.getClass();
                AudioDeviceInfo routedDevice = ((AudioRouting) this.f8682c).getRoutedDevice();
                if (routedDevice != null) {
                    bVar3.f10582c.post(new RunnableC2646V2(bVar3, i10, routedDevice));
                    return;
                }
                return;
            case 2:
                ActivityC18198i activityC18198i = (ActivityC18198i) this.f8681b;
                C18214y c18214y = (C18214y) this.f8682c;
                int i11 = ActivityC18198i.f58510V;
                activityC18198i.f63366a.mo12769a(new C18197h(c18214y, activityC18198i));
                return;
            default:
                C23807z c23807z = (C23807z) this.f8681b;
                String str = (String) this.f8682c;
                C25134o c25134o = c23807z.f79635h.f79603d;
                c25134o.getClass();
                String strM31255a = C25124e.m31255a(1024, str);
                synchronized (c25134o.f85761g) {
                    try {
                        String reference = c25134o.f85761g.getReference();
                        if (strM31255a == null ? reference == null : strM31255a.equals(reference)) {
                            return;
                        }
                        c25134o.f85761g.set(strM31255a, true);
                        c25134o.f85756b.f84183b.m30703a(new RunnableC2741m0(c25134o, 3));
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }
}
