package p446w0;

/* JADX INFO: renamed from: w0.h5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6420h5 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f79213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.N4 f79214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f79215c;

    public C6420h5(long r1, p446w0.N4 r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f79213a = r1
            r0.f79214b = r3
            r0.f79215c = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r18, java.lang.Integer r19) {
            r17 = this;
            r0 = r17
            r7 = r18
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            r1 = r19
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r1 & 3
            r3 = 2
            r4 = 1
            if (r2 == r3) goto L16
            r2 = r4
            goto L17
        L16:
            r2 = 0
        L17:
            r1 = r1 & r4
            boolean r1 = r7.s(r1, r2)
            if (r1 == 0) goto L6e
            S.T0 r1 = p446w0.C.f78010a
            long r9 = V0.C2558y.f23311i
            z0.E1 r1 = p446w0.C6478q0.f79637a
            java.lang.Object r1 = r7.y(r1)
            w0.o0 r1 = (p446w0.C6464o0) r1
            w0.B r8 = p446w0.C.d(r1)
            long r11 = r0.f79213a
            r13 = r9
            r15 = r9
            w0.B r1 = r8.a(r9, r11, r13, r15)
            w0.N4 r2 = r0.f79214b
            boolean r3 = r7.O(r2)
            java.lang.Object r5 = r7.A()
            if (r3 != 0) goto L46
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r3) goto L50
        L46:
            E5.a r5 = new E5.a
            r3 = 9
            r5.<init>(r2, r3)
            r7.t(r5)
        L50:
            oi.a r5 = (p308oi.a) r5
            w0.g5 r2 = new w0.g5
            java.lang.String r0 = r0.f79215c
            r2.<init>(r0)
            r0 = 521110564(0x1f0f8424, float:3.0390732E-20)
            H0.h r6 = H0.i.c(r0, r4, r2, r7)
            r8 = 805306368(0x30000000, float:4.656613E-10)
            r9 = 494(0x1ee, float:6.92E-43)
            r4 = r1
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r5
            r5 = 0
            p446w0.L.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L71
        L6e:
            r7.I()
        L71:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
