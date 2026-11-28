package p133G3;

import android.os.ConditionVariable;

/* JADX INFO: renamed from: G3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1502q extends Thread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ConditionVariable f4639a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1503r f4640b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1502q(C1503r c1503r, ConditionVariable conditionVariable) {
        super("ExoPlayer:SimpleCacheInit");
        this.f4640b = c1503r;
        this.f4639a = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.f4640b) {
            this.f4639a.open();
            C1503r.m2583e(this.f4640b);
            this.f4640b.f4643b.getClass();
        }
    }
}
