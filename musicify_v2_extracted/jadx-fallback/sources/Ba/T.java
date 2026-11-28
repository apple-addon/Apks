package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class T implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Ba.C.d> f1046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f1047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1048c;

    public T(java.util.List<Ba.C.d> r1, android.content.Context r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f1046a = r1
            r0.f1047b = r2
            r0.f1048c = r3
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r12, p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r11 = this;
            r0 = 0
            S.A r12 = (S.A) r12
            r8 = r13
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            java.lang.String r14 = "$this$AppleMaterialDropdownMenu"
            kotlin.jvm.internal.l.g(r12, r14)
            r12 = r13 & 17
            r13 = 16
            if (r12 != r13) goto L23
            boolean r12 = r8.j()
            if (r12 != 0) goto L1e
            goto L23
        L1e:
            r8.I()
            goto L14d
        L23:
            r12 = 765983375(0x2da7fa8f, float:1.9096972E-11)
            r8.P(r12)
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            java.util.List<Ba.C$d> r13 = r11.f1046a
            if (r13 != 0) goto L30
            goto L8b
        L30:
            r14 = r13
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.util.Iterator r14 = r14.iterator()
        L37:
            boolean r1 = r14.hasNext()
            if (r1 == 0) goto L89
            java.lang.Object r1 = r14.next()
            Ba.C$d r1 = (Ba.C.d) r1
            Ba.Q r2 = new Ba.Q
            r2.<init>(r1)
            r3 = 450574494(0x1adb389e, float:9.066775E-23)
            r4 = 1
            H0.h r2 = H0.i.c(r3, r4, r2, r8)
            r3 = -1988613764(0xffffffff8978297c, float:-2.987142E-33)
            r8.P(r3)
            boolean r3 = r8.O(r1)
            java.lang.Object r5 = r8.A()
            if (r3 != 0) goto L62
            if (r5 != r12) goto L6a
        L62:
            Ba.M r5 = new Ba.M
            r5.<init>(r1, r0)
            r8.t(r5)
        L6a:
            oi.a r5 = (p308oi.a) r5
            r8.J()
            Ba.S r3 = new Ba.S
            r3.<init>(r1)
            r1 = 1643226209(0x61f1a461, float:5.5718876E20)
            H0.h r4 = H0.i.c(r1, r4, r3, r8)
            r9 = 3078(0xc06, float:4.313E-42)
            r10 = 500(0x1f4, float:7.0E-43)
            r3 = 0
            r1 = r2
            r2 = r5
            r5 = 0
            r6 = 0
            r7 = 0
            p446w0.r.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto L37
        L89:
            kotlin.Unit r14 = kotlin.Unit.f62964a
        L8b:
            r8.J()
            r14 = 766008236(0x2da85bac, float:1.91401E-11)
            r8.P(r14)
            java.util.Collection r13 = (java.util.Collection) r13
            if (r13 == 0) goto Lac
            boolean r13 = r13.isEmpty()
            if (r13 == 0) goto L9f
            goto Lac
        L9f:
            r13 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            float r2 = (float) r13
            r6 = 48
            r7 = 5
            r1 = 0
            r3 = 0
            r5 = r8
            p446w0.C1.a(r1, r2, r3, r5, r6, r7)
        Lac:
            r8.J()
            H0.h r1 = Ba.V.f1050a
            r13 = 766023514(0x2da8975a, float:1.9166602E-11)
            r8.P(r13)
            android.content.Context r13 = r11.f1047b
            boolean r14 = r8.C(r13)
            java.lang.Object r2 = r8.A()
            if (r14 != 0) goto Lc5
            if (r2 != r12) goto Lcd
        Lc5:
            Ba.N r2 = new Ba.N
            r2.<init>(r13, r0)
            r8.t(r2)
        Lcd:
            oi.a r2 = (p308oi.a) r2
            r8.J()
            r9 = 6
            r10 = 508(0x1fc, float:7.12E-43)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            p446w0.r.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r14 = 766031895(0x2da8b817, float:1.9181141E-11)
            r8.P(r14)
            boolean r11 = r11.f1048c
            if (r11 == 0) goto L114
            H0.h r1 = Ba.V.f1051b
            r11 = 766045162(0x2da8ebea, float:1.9204156E-11)
            r8.P(r11)
            boolean r11 = r8.C(r13)
            java.lang.Object r14 = r8.A()
            if (r11 != 0) goto Lfb
            if (r14 != r12) goto L103
        Lfb:
            Ba.O r14 = new Ba.O
            r14.<init>(r13, r0)
            r8.t(r14)
        L103:
            r2 = r14
            oi.a r2 = (p308oi.a) r2
            r8.J()
            r9 = 6
            r10 = 508(0x1fc, float:7.12E-43)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            p446w0.r.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L114:
            r8.J()
            r11 = 2131034118(0x7f050006, float:1.7678745E38)
            boolean r11 = E1.M.e(r8, r11)
            if (r11 == 0) goto L14d
            H0.h r1 = Ba.V.f1052c
            r11 = 766065041(0x2da93991, float:1.923864E-11)
            r8.P(r11)
            boolean r11 = r8.C(r13)
            java.lang.Object r14 = r8.A()
            if (r11 != 0) goto L134
            if (r14 != r12) goto L13c
        L134:
            Ba.P r14 = new Ba.P
            r14.<init>(r13, r0)
            r8.t(r14)
        L13c:
            r2 = r14
            oi.a r2 = (p308oi.a) r2
            r8.J()
            r9 = 6
            r10 = 508(0x1fc, float:7.12E-43)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            p446w0.r.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L14d:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
