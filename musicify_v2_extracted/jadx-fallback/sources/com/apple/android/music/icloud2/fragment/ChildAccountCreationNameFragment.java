package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment;", "Lb9/b;", "<init>", "()V", "", "firstName", "lastName", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationNameFragment extends p033b9.AbstractC3088b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43335e = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43337b;

        public a(p506z0.InterfaceC7000t0<java.lang.String> r1, p506z0.InterfaceC7000t0<java.lang.String> r2) {
                r0 = this;
                r0.<init>()
                r0.f43336a = r1
                r0.f43337b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.A r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r1 = this;
                S.A r2 = (S.A) r2
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                java.lang.String r0 = "$this$FlowScaffold"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = r4 & 17
                r4 = 16
                if (r2 != r4) goto L20
                boolean r2 = r3.j()
                if (r2 != 0) goto L1c
                goto L20
            L1c:
                r3.I()
                goto L4f
            L20:
                com.apple.android.music.icloud2.fragment.e r2 = new com.apple.android.music.icloud2.fragment.e
                z0.t0<java.lang.String> r4 = r1.f43336a
                r2.<init>(r4)
                r4 = 952956581(0x38ccf6a5, float:9.773419E-5)
                r0 = 1
                H0.h r2 = H0.i.c(r4, r0, r2, r3)
                com.apple.android.music.icloud2.fragment.f r4 = new com.apple.android.music.icloud2.fragment.f
                z0.t0<java.lang.String> r1 = r1.f43337b
                r4.<init>(r1)
                r1 = -1812982915(0xffffffff93f0137d, float:-6.0603734E-27)
                H0.h r1 = H0.i.c(r1, r0, r4, r3)
                com.apple.android.music.icloud2.fragment.d r4 = new com.apple.android.music.icloud2.fragment.d
                r4.<init>(r1, r2)
                r1 = -39486315(0xfffffffffda57c95, float:-2.7496186E37)
                H0.h r1 = H0.i.c(r1, r0, r4, r3)
                r2 = 48
                r4 = 0
                p011a9.s.a(r4, r1, r3, r2, r0)
            L4f:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public ChildAccountCreationNameFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r14, int r15) {
            r13 = this;
            r0 = -1147573436(0xffffffffbb996b44, float:-0.0046819765)
            r14.P(r0)
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = -861965267(0xffffffffcc9f742d, float:-8.359972E7)
            r14.P(r2)
            java.lang.Object r2 = r14.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L20
            F7.k r2 = new F7.k
            r4 = 2
            r2.<init>(r4)
            r14.t(r2)
        L20:
            oi.a r2 = (p308oi.a) r2
            r14.J()
            r4 = 48
            java.lang.Object r1 = L0.d.d(r1, r2, r14, r4)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r5 = -861963219(0xffffffffcc9f7c2d, float:-8.3616104E7)
            r14.P(r5)
            java.lang.Object r5 = r14.A()
            if (r5 != r3) goto L44
            Ua.N r5 = new Ua.N
            r6 = 1
            r5.<init>(r6)
            r14.t(r5)
        L44:
            oi.a r5 = (p308oi.a) r5
            r14.J()
            java.lang.Object r2 = L0.d.d(r2, r5, r14, r4)
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r4 = 2132017519(0x7f14016f, float:1.9673319E38)
            java.lang.String r5 = O1.q.s(r14, r4)
            r4 = 2132019079(0x7f140787, float:1.9676483E38)
            java.lang.String r4 = O1.q.s(r14, r4)
            r6 = -861957431(0xffffffffcc9f92c9, float:-8.366241E7)
            r14.P(r6)
            r6 = r15 & 14
            r6 = r6 ^ 6
            r7 = 1
            r8 = 4
            if (r6 <= r8) goto L71
            boolean r6 = r14.O(r13)
            if (r6 != 0) goto L75
        L71:
            r15 = r15 & 6
            if (r15 != r8) goto L76
        L75:
            r0 = r7
        L76:
            boolean r15 = r14.O(r1)
            r15 = r15 | r0
            boolean r0 = r14.O(r2)
            r15 = r15 | r0
            java.lang.Object r0 = r14.A()
            if (r15 != 0) goto L88
            if (r0 != r3) goto L91
        L88:
            b9.l r0 = new b9.l
            r15 = 0
            r0.<init>(r13, r1, r2, r15)
            r14.t(r0)
        L91:
            oi.a r0 = (p308oi.a) r0
            r14.J()
            a9.i r8 = new a9.i
            r8.<init>(r4, r7, r0)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment$a r13 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment$a
            r13.<init>(r1, r2)
            r15 = 1814881758(0x6c2ce5de, float:8.36083E26)
            H0.h r9 = H0.i.c(r15, r7, r13, r14)
            r6 = 0
            r7 = 0
            r11 = 196608(0x30000, float:2.75506E-40)
            r12 = 22
            r10 = r14
            p011a9.m.a(r5, r6, r7, r8, r9, r10, r11, r12)
            r10.J()
            return
    }
}
