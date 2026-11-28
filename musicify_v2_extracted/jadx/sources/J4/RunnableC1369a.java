package J4;

import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: renamed from: J4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1369a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8376b;

    public /* synthetic */ RunnableC1369a(Object obj, int i10) {
        this.f8375a = i10;
        this.f8376b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8375a) {
            case 0:
                C1384d c1384d = (C1384d) this.f8376b;
                c1384d.f8467a.unregisterReceiver(c1384d.f8470d);
                break;
            default:
                ((FirebaseMessaging) this.f8376b).lambda$new$4();
                break;
        }
    }
}
