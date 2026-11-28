package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.B3 f17232b;

    public D3(Re.B3 r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f17231a = r2
            r0.f17232b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            Re.B3 r0 = r8.f17232b
            r0.g()
            r0.p()
            Re.m0 r1 = r0.j()
            long r6 = r8.f17231a
            java.lang.Long r8 = java.lang.Long.valueOf(r6)
            Re.o0 r1 = r1.f17987H
            java.lang.String r2 = "Activity paused, time"
            r1.a(r8, r2)
            Re.F3 r2 = new Re.F3
            Re.C3 r3 = r0.f17194g
            java.lang.Object r8 = r3.f17211b
            Re.B3 r8 = (Re.B3) r8
            Re.R0 r1 = r8.f18141a
            se.a r1 = r1.f17572H
            r1.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            r2.<init>(r3, r4, r6)
            r3.f17210a = r2
            com.google.android.gms.internal.measurement.j0 r8 = r8.f17190c
            r3 = 2000(0x7d0, double:9.88E-321)
            r8.postDelayed(r2, r3)
            Re.R0 r8 = r0.f18141a
            Re.j r8 = r8.f17595g
            boolean r8 = r8.t()
            if (r8 == 0) goto L49
            Re.H3 r8 = r0.f17193f
            Re.G3 r8 = r8.f17294c
            r8.a()
        L49:
            return
    }
}
