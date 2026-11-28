package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0006\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationPasswordFragment;", "Lb9/b;", "<init>", "()V", "", "password", "confirmPassword", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationPasswordFragment extends p033b9.AbstractC3088b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43342f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f43343e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43345b;

        public a(p506z0.InterfaceC7000t0<java.lang.String> r1, p506z0.InterfaceC7000t0<java.lang.String> r2) {
                r0 = this;
                r0.<init>()
                r0.f43344a = r1
                r0.f43345b = r2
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
                r2 = 2132017511(0x7f140167, float:1.9673302E38)
                java.lang.String r2 = O1.q.s(r3, r2)
                r4 = 0
                r0 = 0
                p011a9.u.a(r4, r0, r2, r3)
                com.apple.android.music.icloud2.fragment.g r2 = new com.apple.android.music.icloud2.fragment.g
                z0.t0<java.lang.String> r4 = r1.f43344a
                z0.t0<java.lang.String> r1 = r1.f43345b
                r2.<init>(r4, r1)
                r1 = -2089815659(0xffffffff836ff195, float:-7.051311E-37)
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
        public static final /* synthetic */ int[] f43346a = null;

        static {
                Z8.a$b[] r0 = Z8.a.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Z8.a$b r1 = Z8.a.b.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Z8.a$b r1 = Z8.a.b.PASSWORD_LENGTH_SHORT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Z8.a$b r1 = Z8.a.b.PASSWORD_LOWERCASE_MISSING     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Z8.a$b r1 = Z8.a.b.PASSWORD_UPPERCASE_MISSING     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                Z8.a$b r1 = Z8.a.b.PASSWORD_NUMBER_MISSING     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                Z8.a$b r1 = Z8.a.b.FAILURE_GENERIC     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment.b.f43346a = r0
                return
        }
    }

    public ChildAccountCreationPasswordFragment() {
            r1 = this;
            r1.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r1.f43343e = r0
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r14, int r15) {
            r13 = this;
            r0 = -1738686140(0xffffffff985dc144, float:-2.8661155E-24)
            r14.P(r0)
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = -1711459395(0xffffffff99fd33bd, float:-2.6180484E-23)
            r14.P(r2)
            java.lang.Object r2 = r14.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L20
            Ua.S r2 = new Ua.S
            r4 = 3
            r2.<init>(r4)
            r14.t(r2)
        L20:
            oi.a r2 = (p308oi.a) r2
            r14.J()
            r4 = 48
            java.lang.Object r1 = L0.d.d(r1, r2, r14, r4)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r5 = -1711457123(0xffffffff99fd3c9d, float:-2.6184068E-23)
            r14.P(r5)
            java.lang.Object r5 = r14.A()
            if (r5 != r3) goto L44
            b9.o r5 = new b9.o
            r6 = 0
            r5.<init>(r6)
            r14.t(r5)
        L44:
            oi.a r5 = (p308oi.a) r5
            r14.J()
            java.lang.Object r2 = L0.d.d(r2, r5, r14, r4)
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r4 = 2132017519(0x7f14016f, float:1.9673319E38)
            java.lang.String r5 = O1.q.s(r14, r4)
            z0.C0 r4 = r13.f43343e
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r7 = r4.booleanValue()
            r4 = 2132019079(0x7f140787, float:1.9676483E38)
            java.lang.String r4 = O1.q.s(r14, r4)
            r6 = -1711449780(0xffffffff99fd594c, float:-2.6195654E-23)
            r14.P(r6)
            r6 = r15 & 14
            r6 = r6 ^ 6
            r8 = 1
            r9 = 4
            if (r6 <= r9) goto L7d
            boolean r6 = r14.O(r13)
            if (r6 != 0) goto L81
        L7d:
            r15 = r15 & 6
            if (r15 != r9) goto L82
        L81:
            r0 = r8
        L82:
            boolean r15 = r14.O(r1)
            r15 = r15 | r0
            boolean r0 = r14.O(r2)
            r15 = r15 | r0
            java.lang.Object r0 = r14.A()
            if (r15 != 0) goto L94
            if (r0 != r3) goto L9c
        L94:
            b9.p r0 = new b9.p
            r0.<init>(r13, r1, r2)
            r14.t(r0)
        L9c:
            oi.a r0 = (p308oi.a) r0
            r14.J()
            r13 = r8
            a9.i r8 = new a9.i
            r8.<init>(r4, r13, r0)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment$a r15 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment$a
            r15.<init>(r1, r2)
            r0 = -738065954(0xffffffffd40201de, float:-2.2335083E12)
            H0.h r9 = H0.i.c(r0, r13, r15, r14)
            r12 = 18
            r6 = 0
            r11 = 196608(0x30000, float:2.75506E-40)
            r10 = r14
            p011a9.m.a(r5, r6, r7, r8, r9, r10, r11, r12)
            r10.J()
            return
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r3) {
            r2 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r1 = r2.f43343e
            r1.setValue(r0)
            super.u1(r3)
            return
    }
}
