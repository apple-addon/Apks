package p196J4;

import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: renamed from: J4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2668a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8468a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8469b;

    public /* synthetic */ RunnableC2668a(Object obj, int i10) {
        this.f8468a = i10;
        this.f8469b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8468a) {
            case 0:
                C2686d c2686d = (C2686d) this.f8469b;
                c2686d.f8562a.unregisterReceiver(c2686d.f8565d);
                break;
            default:
                ((FirebaseMessaging) this.f8469b).lambda$new$4();
                break;
        }
    }
}
