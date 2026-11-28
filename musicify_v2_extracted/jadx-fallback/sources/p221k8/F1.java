package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p200j8.C, kotlin.Unit> f61967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p200j8.C f61968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p200j8.C, kotlin.Unit> f61969c;

    public F1(p308oi.l<? super p200j8.C, kotlin.Unit> r1, p200j8.C r2, p308oi.l<? super p200j8.C, kotlin.Unit> r3) {
            r0 = this;
            r0.<init>()
            r0.f61967a = r1
            r0.f61968b = r2
            r0.f61969c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r15, java.lang.Integer r16) {
            r14 = this;
            r0 = 1
            r11 = r15
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            r1 = r16
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1d
            boolean r1 = r11.j()
            if (r1 != 0) goto L18
            goto L1d
        L18:
            r11.I()
            goto La9
        L1d:
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r1, r2)
            z0.E1 r1 = Rb.n.f17008c
            java.lang.Object r1 = r11.y(r1)
            bc.l r1 = (p036bc.l) r1
            float r5 = r1.f35823h
            r4 = 0
            r8 = 13
            r6 = 0
            r7 = 0
            O0.i r2 = S.O0.j(r3, r4, r5, r6, r7, r8)
            S.T0 r1 = p446w0.C.f78010a
            z0.E1 r1 = p446w0.C6478q0.f79637a
            java.lang.Object r1 = r11.y(r1)
            w0.o0 r1 = (p446w0.C6464o0) r1
            w0.B r3 = p446w0.C.c(r1)
            z0.E1 r1 = Rb.n.f17009d
            java.lang.Object r4 = r11.y(r1)
            bc.a r4 = (p036bc.a) r4
            long r6 = r4.l
            java.lang.Object r1 = r11.y(r1)
            bc.a r1 = (p036bc.a) r1
            long r4 = r1.f35623J
            r8 = 12
            w0.B r5 = p446w0.B.b(r3, r4, r6, r8)
            r1 = 1755976060(0x68aa117c, float:6.4249987E24)
            r11.P(r1)
            oi.l<j8.C, kotlin.Unit> r1 = r14.f61967a
            boolean r3 = r11.O(r1)
            j8.C r4 = r14.f61968b
            boolean r6 = r11.O(r4)
            r3 = r3 | r6
            oi.l<j8.C, kotlin.Unit> r14 = r14.f61969c
            boolean r6 = r11.O(r14)
            r3 = r3 | r6
            java.lang.Object r6 = r11.A()
            if (r3 != 0) goto L82
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r3) goto L8a
        L82:
            androidx.work.impl.utils.v r6 = new androidx.work.impl.utils.v
            r6.<init>(r1, r4, r14, r0)
            r11.t(r6)
        L8a:
            r1 = r6
            oi.a r1 = (p308oi.a) r1
            r11.J()
            k8.E1 r14 = new k8.E1
            r14.<init>(r4)
            r3 = -1988831778(0xffffffff8974d5de, float:-2.9470992E-33)
            H0.h r10 = H0.i.c(r3, r0, r14, r11)
            r12 = 805306368(0x30000000, float:4.656613E-10)
            r13 = 492(0x1ec, float:6.9E-43)
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            p446w0.L.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        La9:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
