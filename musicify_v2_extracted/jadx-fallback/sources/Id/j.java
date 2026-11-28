package Id;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class j implements Jd.b, Dh.e, p408tj.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f7606a;

    public j(int r1) {
            r0 = this;
            java.util.concurrent.locks.ReentrantLock r1 = new java.util.concurrent.locks.ReentrantLock
            r1.<init>()
            r0.<init>()
            r0.f7606a = r1
            return
    }

    public /* synthetic */ j(java.lang.Object r1) {
            r0 = this;
            r0.f7606a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse r2 = (com.apple.android.music.storeapi.model.responses.carrier.CarrierSoapResponse) r2
            java.lang.String r0 = "result"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.getStatusCode()
            java.lang.Object r1 = r1.f7606a
            com.apple.android.music.utils.y r1 = (com.apple.android.music.utils.C4184y) r1
            r1.f51477p = r0
            java.lang.String r2 = r2.getBody()
            r1.f51478q = r2
            r1.c()
            return
    }

    @Override // Zh.a
    public java.lang.Object get() {
            r3 = this;
            java.lang.Object r3 = r3.f7606a
            Jd.c r3 = (Jd.c) r3
            java.lang.Object r3 = r3.f9321a
            android.content.Context r3 = (android.content.Context) r3
            B3.h r0 = new B3.h
            r0.<init>()
            Qd.b r1 = new Qd.b
            r2 = 0
            r1.<init>(r2)
            Id.i r2 = new Id.i
            r2.<init>(r3, r0, r1)
            return r2
    }

    @Override // p408tj.k
    public void lock() {
            r0 = this;
            java.lang.Object r0 = r0.f7606a
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            r0.lock()
            return
    }

    @Override // p408tj.k
    public void unlock() {
            r0 = this;
            java.lang.Object r0 = r0.f7606a
            java.util.concurrent.locks.ReentrantLock r0 = (java.util.concurrent.locks.ReentrantLock) r0
            r0.unlock()
            return
    }
}
