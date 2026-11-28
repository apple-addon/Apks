package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Oj.e f31564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.AbstractC2922u f31565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.j0 f31566c;

    public i0(Oj.e r1, androidx.lifecycle.AbstractC2922u r2, androidx.lifecycle.j0 r3) {
            r0 = this;
            r0.<init>()
            r0.f31564a = r1
            r0.f31565b = r2
            r0.f31566c = r3
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r5) {
            r4 = this;
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            ei.f r5 = p108ei.f.f57341a
            Oj.e r0 = r4.f31564a
            boolean r1 = r0.o0(r5)
            androidx.lifecycle.j0 r2 = r4.f31566c
            androidx.lifecycle.u r4 = r4.f31565b
            if (r1 == 0) goto L1a
            Re.m3 r1 = new Re.m3
            r3 = 1
            r1.<init>(r4, r3, r2)
            r0.c0(r5, r1)
            goto L1d
        L1a:
            r4.d(r2)
        L1d:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
