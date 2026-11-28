package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.AbstractC2922u f31559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.j0 f31560b;

    public h0(androidx.lifecycle.AbstractC2922u r1, androidx.lifecycle.j0 r2) {
            r0 = this;
            r0.<init>()
            r0.f31559a = r1
            r0.f31560b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            androidx.lifecycle.u r0 = r1.f31559a
            androidx.lifecycle.j0 r1 = r1.f31560b
            r0.a(r1)
            return
    }
}
