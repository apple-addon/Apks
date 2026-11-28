package p196J4;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import p216K3.C3157E;
import p216K3.C3176a;
import p216K3.C3178c;
import p216K3.C3199x;
import p434Uf.C6809l0;
import p987z3.AbstractC25712M;
import p987z3.C25727f;

/* JADX INFO: renamed from: J4.V2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2646V2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8400a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8401b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8402c;

    public /* synthetic */ RunnableC2646V2(Object obj, int i10, Object obj2) {
        this.f8400a = i10;
        this.f8401b = obj;
        this.f8402c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3178c c3178c;
        Object obj = this.f8402c;
        Object obj2 = this.f8401b;
        switch (this.f8400a) {
            case 0:
                C2672a3 c2672a3 = (C2672a3) obj2;
                C2751n4 c2751n4 = (C2751n4) obj;
                c2672a3.f8488l.m5042b(c2672a3.m4259E(c2751n4));
                c2672a3.f8484h.m4310v(c2751n4.mo4081L().m32077a(17) ? c2751n4.getCurrentTimeline() : AbstractC25712M.f88414a);
                break;
            default:
                C3199x.b bVar = (C3199x.b) obj2;
                if (bVar.f10583d != null && (c3178c = C3157E.this.f10260i) != null) {
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    if (!audioDeviceInfo.equals(c3178c.f10453i)) {
                        c3178c.f10453i = audioDeviceInfo;
                        C25727f c25727f = c3178c.f10454j;
                        C6809l0 c6809l0M5022a = c3178c.m5022a();
                        C6809l0 c6809l0 = C3176a.f10431e;
                        IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
                        Context context = c3178c.f10445a;
                        c3178c.m5023b(C3176a.m5020b(context, context.registerReceiver(null, intentFilter), c25727f, audioDeviceInfo, c6809l0M5022a));
                        break;
                    }
                }
                break;
        }
    }
}
