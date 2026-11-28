package p033b9;

/* JADX INFO: renamed from: b9.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb9/x;", "Lb9/b;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3109x extends p033b9.AbstractC3088b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f35576j = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f35577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.C0 f35578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C0 f35579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p506z0.C0 f35580h;

    /* JADX INFO: renamed from: b9.x$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationTermsFragment$ScreenContent$1$1", f = "ChildAccountCreationTermsFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p033b9.AbstractC3109x f35581a;

        public a(p033b9.AbstractC3109x r1, kotlin.coroutines.Continuation<? super p033b9.AbstractC3109x.a> r2) {
                r0 = this;
                r0.f35581a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                b9.x$a r1 = new b9.x$a
                b9.x r0 = r0.f35581a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                b9.x$a r0 = (p033b9.AbstractC3109x.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                b9.x r1 = r1.f35581a
                r1.C1()
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: b9.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p446w0.W4 f35582a;

        public b(p446w0.W4 r1) {
                r0 = this;
                r0.<init>()
                r0.f35582a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
                r6 = this;
                r3 = r7
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r8 = (java.lang.Number) r8
                int r7 = r8.intValue()
                r7 = r7 & 3
                r8 = 2
                if (r7 != r8) goto L19
                boolean r7 = r3.j()
                if (r7 != 0) goto L15
                goto L19
            L15:
                r3.I()
                goto L38
            L19:
                O0.i$a r7 = O0.i.a.f14365a
                z0.E1 r8 = Rb.n.f17008c
                java.lang.Object r8 = r3.y(r8)
                bc.l r8 = (p036bc.l) r8
                float r8 = r8.f35817b
                r0 = 2131165414(0x7f0700e6, float:1.7945044E38)
                float r0 = E1.M.f(r3, r0)
                O0.i r1 = S.O0.g(r7, r8, r0)
                r4 = 6
                r5 = 4
                w0.W4 r0 = r6.f35582a
                r2 = 0
                p446w0.T4.b(r0, r1, r2, r3, r4, r5)
            L38:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: b9.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p033b9.AbstractC3109x f35583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p446w0.W4 f35584b;

        public c(p033b9.AbstractC3109x r1, p446w0.W4 r2) {
                r0 = this;
                r0.<init>()
                r0.f35583a = r1
                r0.f35584b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.A r25, p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r24 = this;
                r0 = r24
                r1 = r25
                S.A r1 = (S.A) r1
                r2 = r26
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                r3 = r27
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.String r4 = "$this$DocumentFlowScaffold"
                kotlin.jvm.internal.l.g(r1, r4)
                r1 = r3 & 17
                r3 = 16
                if (r1 != r3) goto L29
                boolean r1 = r2.j()
                if (r1 != 0) goto L24
                goto L29
            L24:
                r2.I()
                goto Lbb
            L29:
                b9.z r1 = new b9.z
                w0.W4 r3 = r0.f35584b
                b9.x r0 = r0.f35583a
                r1.<init>(r0, r3)
                r3 = -2067494863(0xffffffff84c48831, float:-4.620445E-36)
                r4 = 1
                H0.h r1 = H0.i.c(r3, r4, r1, r2)
                r3 = 48
                r5 = 0
                p011a9.s.a(r5, r1, r2, r3, r4)
                z0.C0 r0 = r0.f35577e
                java.lang.Object r0 = r0.getValue()
                java.lang.String r0 = (java.lang.String) r0
                if (r0 != 0) goto L4b
                goto Lbb
            L4b:
                r1 = 616366824(0x24bd02e8, float:8.197061E-17)
                r2.P(r1)
                boolean r1 = r2.O(r0)
                java.lang.Object r3 = r2.A()
                if (r1 != 0) goto L5f
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r3 != r1) goto L69
            L5f:
                int r1 = p507z1.C7015c.f86345e
                r1 = 6
                z1.c r3 = p507z1.C7026n.a(r0, r5, r1)
                r2.t(r3)
            L69:
                z1.c r3 = (p507z1.C7015c) r3
                r2.J()
                O0.i$a r0 = O0.i.a.f14365a
                r1 = 1065353216(0x3f800000, float:1.0)
                O0.i r0 = S.C2062f1.e(r0, r1)
                r1 = 2131165414(0x7f0700e6, float:1.7945044E38)
                float r4 = E1.M.f(r2, r1)
                float r1 = E1.M.f(r2, r1)
                O0.i r0 = S.O0.g(r0, r4, r1)
                z0.E1 r1 = Rb.n.f17010e
                java.lang.Object r1 = r2.y(r1)
                bc.g r1 = (p036bc.g) r1
                g8.a r1 = r1.w
                z1.X r19 = r1.d(r2)
                z0.E1 r1 = Rb.n.f17009d
                java.lang.Object r1 = r2.y(r1)
                bc.a r1 = (p036bc.a) r1
                long r4 = r1.f35667z
                r22 = 0
                r23 = 262136(0x3fff8, float:3.67331E-40)
                r6 = 0
                r8 = 0
                r10 = 0
                r11 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r21 = 0
                r20 = r2
                r2 = r3
                r3 = r0
                p446w0.S5.c(r2, r3, r4, r6, r8, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            Lbb:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public AbstractC3109x() {
            r2 = this;
            r2.<init>()
            r0 = 0
            z0.C0 r1 = C4.f.h(r0)
            r2.f35577e = r1
            z0.C0 r1 = C4.f.h(r0)
            r2.f35578f = r1
            z0.C0 r0 = C4.f.h(r0)
            r2.f35579g = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.C0 r0 = C4.f.h(r0)
            r2.f35580h = r0
            return
    }

    public int A1() {
            r0 = this;
            r0 = 2132017522(0x7f140172, float:1.9673325E38)
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest B1() {
            r4 = this;
            com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r0 = new com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest
            r0.<init>()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            android.os.LocaleList r1 = r1.getLocales()
            r2 = 0
            java.util.Locale r1 = r1.get(r2)
            int r3 = Y8.b.f26808a
            java.lang.String r1 = r1.getCountry()
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L2a
            java.lang.String r1 = "US"
        L2a:
            r0.setCountry(r1)
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r4 = r4.y1()
            if (r4 == 0) goto L37
            boolean r2 = r4.isUnder13()
        L37:
            r0.setUnder13(r2)
            return r0
    }

    public abstract void C1();

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r15, int r16) {
            r14 = this;
            r1 = 830135836(0x317ade1c, float:3.6506043E-9)
            r15.P(r1)
            r1 = -928993319(0xffffffffc8a0afd9, float:-329086.78)
            r15.P(r1)
            java.lang.Object r1 = r15.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L1c
            w0.W4 r1 = new w0.W4
            r1.<init>()
            r15.t(r1)
        L1c:
            w0.W4 r1 = (p446w0.W4) r1
            r15.J()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r4 = -928988204(0xffffffffc8a0c3d4, float:-329246.62)
            r15.P(r4)
            r4 = r16 & 14
            r4 = r4 ^ 6
            r5 = 1
            r6 = 0
            r8 = 4
            if (r4 <= r8) goto L38
            boolean r9 = r15.O(r14)
            if (r9 != 0) goto L3c
        L38:
            r9 = r16 & 6
            if (r9 != r8) goto L3e
        L3c:
            r9 = r5
            goto L3f
        L3e:
            r9 = r6
        L3f:
            java.lang.Object r10 = r15.A()
            if (r9 != 0) goto L47
            if (r10 != r2) goto L50
        L47:
            b9.x$a r10 = new b9.x$a
            r9 = 0
            r10.<init>(r14, r9)
            r15.t(r10)
        L50:
            oi.p r10 = (p308oi.p) r10
            r15.J()
            p506z0.V.g(r3, r10, r15)
            int r3 = r14.A1()
            java.lang.String r3 = O1.q.s(r15, r3)
            z0.C0 r9 = r14.f35580h
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            r10 = 2132019990(0x7f140b16, float:1.967833E38)
            java.lang.String r10 = O1.q.s(r15, r10)
            r11 = -928971349(0xffffffffc8a105ab, float:-329773.34)
            r15.P(r11)
            if (r4 <= r8) goto L81
            boolean r11 = r15.O(r14)
            if (r11 != 0) goto L85
        L81:
            r11 = r16 & 6
            if (r11 != r8) goto L87
        L85:
            r11 = r5
            goto L88
        L87:
            r11 = r6
        L88:
            java.lang.Object r12 = r15.A()
            if (r11 != 0) goto L90
            if (r12 != r2) goto L99
        L90:
            Ba.A r12 = new Ba.A
            r11 = 3
            r12.<init>(r14, r11)
            r15.t(r12)
        L99:
            oi.a r12 = (p308oi.a) r12
            r15.J()
            a9.i r11 = new a9.i
            r11.<init>(r10, r5, r12)
            r10 = 2132019989(0x7f140b15, float:1.9678328E38)
            java.lang.String r10 = O1.q.s(r15, r10)
            z0.C0 r12 = r14.f35577e
            java.lang.Object r12 = r12.getValue()
            java.lang.String r12 = (java.lang.String) r12
            if (r12 == 0) goto Lb6
            r12 = r5
            goto Lb7
        Lb6:
            r12 = r6
        Lb7:
            r13 = -928954967(0xffffffffc8a145a9, float:-330285.28)
            r15.P(r13)
            if (r4 <= r8) goto Lc5
            boolean r4 = r15.O(r14)
            if (r4 != 0) goto Lc9
        Lc5:
            r4 = r16 & 6
            if (r4 != r8) goto Lca
        Lc9:
            r6 = r5
        Lca:
            java.lang.Object r4 = r15.A()
            if (r6 != 0) goto Ld2
            if (r4 != r2) goto Ldb
        Ld2:
            G5.d r4 = new G5.d
            r2 = 1
            r4.<init>(r14, r2)
            r15.t(r4)
        Ldb:
            oi.a r4 = (p308oi.a) r4
            r15.J()
            r2 = r3
            a9.i r3 = new a9.i
            r3.<init>(r10, r12, r4)
            b9.x$b r4 = new b9.x$b
            r4.<init>(r1)
            r6 = 328401323(0x139301ab, float:3.710966E-27)
            H0.h r4 = H0.i.c(r6, r5, r4, r15)
            b9.x$c r6 = new b9.x$c
            r6.<init>(r14, r1)
            r0 = -116151750(0xfffffffff913aa3a, float:-4.7920015E34)
            H0.h r6 = H0.i.c(r0, r5, r6, r15)
            r8 = 1769472(0x1b0000, float:2.479558E-39)
            r1 = 0
            r7 = r15
            r0 = r2
            r5 = r4
            r2 = r9
            r4 = r11
            p011a9.h.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r15.J()
            return
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r3) {
            r2 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r1 = r2.f35580h
            r1.setValue(r0)
            super.u1(r3)
            return
    }

    public abstract void z1();
}
