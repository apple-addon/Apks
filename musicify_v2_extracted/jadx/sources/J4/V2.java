package J4;

import K3.C1598a;
import K3.C1600c;
import K3.C1620x;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import p509z3.C7043f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8309c;

    public /* synthetic */ V2(Object obj, int i10, Object obj2) {
        this.f8307a = i10;
        this.f8308b = obj;
        this.f8309c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1600c c1600c;
        Object obj = this.f8309c;
        Object obj2 = this.f8308b;
        switch (this.f8307a) {
            case 0:
                C1373a3 c1373a3 = (C1373a3) obj2;
                n4 n4Var = (n4) obj;
                c1373a3.l.b(c1373a3.E(n4Var));
                c1373a3.f8391h.v(n4Var.L().a(17) ? n4Var.getCurrentTimeline() : p509z3.M.f86495a);
                break;
            default:
                C1620x.b bVar = (C1620x.b) obj2;
                if (bVar.f10463d != null && (c1600c = K3.E.this.f10147i) != null) {
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                    if (!audioDeviceInfo.equals(c1600c.f10334i)) {
                        c1600c.f10334i = audioDeviceInfo;
                        C7043f c7043f = c1600c.f10335j;
                        Uf.l0 l0VarA = c1600c.a();
                        Uf.l0 l0Var = C1598a.f10312e;
                        IntentFilter intentFilter = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
                        Context context = c1600c.f10326a;
                        c1600c.b(C1598a.b(context, context.registerReceiver(null, intentFilter), c7043f, audioDeviceInfo, l0VarA));
                        break;
                    }
                }
                break;
        }
    }
}
