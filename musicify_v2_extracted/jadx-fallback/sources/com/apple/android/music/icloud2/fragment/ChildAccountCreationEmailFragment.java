package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationEmailFragment;", "Lb9/b;", "<init>", "()V", "", "localPart", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationEmailFragment extends p033b9.AbstractC3088b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43321f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f43322e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment f43324b;

        public a(com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f43323a = r2
                r0.f43324b = r1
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
                goto L42
            L20:
                r2 = 2132017514(0x7f14016a, float:1.9673309E38)
                java.lang.String r2 = O1.q.s(r3, r2)
                r4 = 0
                r0 = 0
                p011a9.u.a(r4, r0, r2, r3)
                com.apple.android.music.icloud2.fragment.c r2 = new com.apple.android.music.icloud2.fragment.c
                z0.t0<java.lang.String> r4 = r1.f43323a
                com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment r1 = r1.f43324b
                r2.<init>(r1, r4)
                r1 = -780512957(0xffffffffd17a5143, float:-6.7194073E10)
                r4 = 1
                H0.h r1 = H0.i.c(r1, r4, r2, r3)
                r2 = 48
                p011a9.s.a(r0, r1, r3, r2, r4)
            L42:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43325a = null;

        static {
                Z8.a$b[] r0 = Z8.a.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Z8.a$b r1 = Z8.a.b.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Z8.a$b r1 = Z8.a.b.FAILURE_GENERIC     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment.b.f43325a = r0
                return
        }
    }

    public ChildAccountCreationEmailFragment() {
            r1 = this;
            r1.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r1.f43322e = r0
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r13, int r14) {
            r12 = this;
            r0 = -500346830(0xffffffffe22d5032, float:-7.9926635E20)
            r13.P(r0)
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 1885353060(0x70603464, float:2.7755191E29)
            r13.P(r2)
            java.lang.Object r2 = r13.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L20
            Sa.G r2 = new Sa.G
            r4 = 1
            r2.<init>(r4)
            r13.t(r2)
        L20:
            oi.a r2 = (p308oi.a) r2
            r13.J()
            r4 = 48
            java.lang.Object r1 = L0.d.d(r1, r2, r13, r4)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r2 = 2132017513(0x7f140169, float:1.9673307E38)
            java.lang.String r4 = O1.q.s(r13, r2)
            z0.C0 r2 = r12.f43322e
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r6 = r2.booleanValue()
            r2 = 2132019079(0x7f140787, float:1.9676483E38)
            java.lang.String r2 = O1.q.s(r13, r2)
            r5 = 1885360355(0x706050e3, float:2.7768971E29)
            r13.P(r5)
            r5 = r14 & 14
            r5 = r5 ^ 6
            r7 = 1
            r8 = 4
            if (r5 <= r8) goto L5b
            boolean r5 = r13.O(r12)
            if (r5 != 0) goto L5f
        L5b:
            r14 = r14 & 6
            if (r14 != r8) goto L60
        L5f:
            r0 = r7
        L60:
            boolean r14 = r13.O(r1)
            r14 = r14 | r0
            java.lang.Object r0 = r13.A()
            if (r14 != 0) goto L6d
            if (r0 != r3) goto L76
        L6d:
            b9.i r0 = new b9.i
            r14 = 0
            r0.<init>(r12, r14, r1)
            r13.t(r0)
        L76:
            oi.a r0 = (p308oi.a) r0
            r13.J()
            r14 = r7
            a9.i r7 = new a9.i
            r7.<init>(r2, r14, r0)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment$a r0 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment$a
            r0.<init>(r12, r1)
            r12 = -1144222644(0xffffffffbbcc8c4c, float:-0.0062423106)
            H0.h r8 = H0.i.c(r12, r14, r0, r13)
            r11 = 18
            r5 = 0
            r10 = 196608(0x30000, float:2.75506E-40)
            r9 = r13
            p011a9.m.a(r4, r5, r6, r7, r8, r9, r10, r11)
            r9.J()
            return
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r4) {
            r3 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r1 = r3.f43322e
            r1.setValue(r0)
            boolean r0 = r4 instanceof com.apple.android.music.common.viewmodel.a.g
            if (r0 == 0) goto L35
            r0 = r4
            com.apple.android.music.common.viewmodel.a$g r0 = (com.apple.android.music.common.viewmodel.a.g) r0
            java.lang.String r0 = r0.f42153b
            if (r0 == 0) goto L1d
            int r0 = r0.length()
            if (r0 != 0) goto L35
        L1d:
            r4 = 2132018358(0x7f1404b6, float:1.967502E38)
            java.lang.String r4 = r3.getString(r4)
            r0 = 2132018357(0x7f1404b5, float:1.9675018E38)
            java.lang.String r0 = r3.getString(r0)
            Ba.k0 r1 = new Ba.k0
            r2 = 1
            r1.<init>(r2)
            r3.w1(r4, r0, r1)
            return
        L35:
            super.u1(r4)
            return
    }

    public final void z1(java.lang.String r4) {
            r3 = this;
            z0.C0 r0 = r3.f43322e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Lf
            goto L59
        Lf:
            java.lang.String r1 = "@icloud.com"
            java.lang.String r4 = A.c.d(r4, r1)
            Z8.a r1 = new Z8.a
            Z8.a$c r2 = Z8.a.c.ICLOUD_EMAIL
            r1.<init>(r2)
            Z8.a$b r1 = r1.a(r4)
            if (r1 != 0) goto L24
            r1 = -1
            goto L2c
        L24:
            int[] r2 = com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment.b.f43325a
            int r1 = r1.ordinal()
            r1 = r2[r1]
        L2c:
            r2 = 1
            if (r1 == r2) goto L4b
            r4 = 2
            if (r1 == r4) goto L33
            goto L59
        L33:
            r4 = 2132018368(0x7f1404c0, float:1.967504E38)
            java.lang.String r4 = r3.getString(r4)
            r0 = 2132018367(0x7f1404bf, float:1.9675039E38)
            java.lang.String r0 = r3.getString(r0)
            Ba.k0 r1 = new Ba.k0
            r2 = 1
            r1.<init>(r2)
            r3.w1(r4, r0, r1)
            return
        L4b:
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r1 = r3.y1()
            if (r1 == 0) goto L53
            r1.appleId = r4
        L53:
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r4 = r3.y1()
            if (r4 != 0) goto L5a
        L59:
            return
        L5a:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.setValue(r1)
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            b9.k r1 = new b9.k
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
