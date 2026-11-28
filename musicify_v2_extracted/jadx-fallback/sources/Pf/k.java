package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends Pf.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Pf.p f15440b;

    public k(Pf.p r1) {
            r0 = this;
            r0.f15440b = r1
            r0.<init>()
            return
    }

    @Override // Pf.h
    public final void a() {
            r4 = this;
            Pf.p r4 = r4.f15440b
            Pf.e r0 = r4.f15457m
            if (r0 == 0) goto L1e
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            Pf.g r2 = r4.f15447b
            java.lang.String r3 = "Unbind from service."
            r2.a(r3, r1)
            Pf.o r1 = r4.l
            android.content.Context r2 = r4.f15446a
            r2.unbindService(r1)
            r4.f15452g = r0
            r0 = 0
            r4.f15457m = r0
            r4.l = r0
        L1e:
            r4.b()
            return
    }
}
