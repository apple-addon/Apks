package Pf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends Pf.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Pf.o f15443b;

    public n(Pf.o r1) {
            r0 = this;
            r0.f15443b = r1
            r0.<init>()
            return
    }

    @Override // Pf.h
    public final void a() {
            r4 = this;
            Pf.o r4 = r4.f15443b
            Pf.p r4 = r4.f15444a
            Pf.g r0 = r4.f15447b
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "unlinkToDeath"
            r0.a(r3, r2)
            Pf.e r0 = r4.f15457m
            android.os.IBinder r0 = r0.asBinder()
            Pf.i r2 = r4.f15455j
            r0.unlinkToDeath(r2, r1)
            r0 = 0
            r4.f15457m = r0
            r4.f15452g = r1
            return
    }
}
