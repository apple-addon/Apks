package p446w0;

/* JADX INFO: renamed from: w0.e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6399e5 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f79109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f79110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H0.h f79111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f79112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f79113e;

    public C6399e5(H0.h r1, H0.h r2, H0.h r3, long r4, long r6) {
            r0 = this;
            r0.<init>()
            r0.f79109a = r1
            r0.f79110b = r2
            r0.f79111c = r3
            r0.f79112d = r4
            r0.f79113e = r6
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            z0.n r13 = (p506z0.InterfaceC6988n) r13
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            r0 = r14 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = 0
        L11:
            r14 = r14 & r2
            boolean r14 = r13.s(r14, r0)
            if (r14 == 0) goto L46
            y0.V r14 = p486y0.O.f84317h
            z1.X r14 = p446w0.o6.a(r14, r13)
            y0.V r0 = p486y0.O.f84311b
            z1.X r7 = p446w0.o6.a(r0, r13)
            z0.T r0 = p446w0.S5.f78580a
            z0.P0 r14 = r0.b(r14)
            w0.d5 r3 = new w0.d5
            H0.h r5 = r12.f79110b
            long r8 = r12.f79112d
            long r10 = r12.f79113e
            H0.h r4 = r12.f79109a
            H0.h r6 = r12.f79111c
            r3.<init>(r4, r5, r6, r7, r8, r10)
            r12 = 969655473(0x39cbc4b1, float:3.8865724E-4)
            H0.h r12 = H0.i.c(r12, r2, r3, r13)
            r0 = 56
            p506z0.F.a(r14, r12, r13, r0)
            goto L49
        L46:
            r13.I()
        L49:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
