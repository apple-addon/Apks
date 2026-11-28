package p422U3;

import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: U3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6589f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22197a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22198b;

    public /* synthetic */ RunnableC6589f(Object obj, int i10) {
        this.f22197a = i10;
        this.f22198b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22197a) {
            case 0:
                ((C6597n) this.f22198b).m8939o();
                break;
            default:
                ((InterfaceC21222a) this.f22198b).invoke();
                break;
        }
    }
}
