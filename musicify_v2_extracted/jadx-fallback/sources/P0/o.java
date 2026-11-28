package P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class o implements Re.Q, p468x2.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15275a;

    public /* synthetic */ o(int r1) {
            r0 = this;
            r0.f15275a = r1
            r0.<init>()
            return
    }

    public static final P0.f e(java.lang.String r1) {
            P0.f r0 = new P0.f
            java.util.Set r1 = G.b.m(r1)
            r0.<init>(r1)
            return r0
    }

    public static void f(java.lang.String r0, boolean r1) {
            if (r1 == 0) goto L3
            return
        L3:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
    }

    public static void g(java.lang.Object r1) {
            java.lang.String r0 = "Argument must not be null"
            h(r1, r0)
            return
    }

    public static void h(java.lang.Object r0, java.lang.String r1) {
            if (r0 == 0) goto L3
            return
        L3:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            throw r0
    }

    public static final java.lang.String[] i(P0.n r1) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidContentType"
            kotlin.jvm.internal.l.e(r1, r0)
            P0.f r1 = (P0.f) r1
            java.util.Set<java.lang.String> r1 = r1.f15264b
            java.util.Collection r1 = (java.util.Collection) r1
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.Object[] r1 = r1.toArray(r0)
            java.lang.String[] r1 = (java.lang.String[]) r1
            return r1
    }

    public static final p426uj.AbstractC6333z j(p426uj.AbstractC6333z r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof p426uj.n0
            if (r0 == 0) goto L10
            uj.n0 r1 = (p426uj.n0) r1
            uj.z r1 = r1.t()
            return r1
        L10:
            r1 = 0
            return r1
    }

    public static final int k(int r1, int r2, int r3) {
            if (r3 <= 0) goto L18
            if (r1 < r2) goto L5
            goto L1c
        L5:
            int r0 = r2 % r3
            if (r0 < 0) goto La
            goto Lb
        La:
            int r0 = r0 + r3
        Lb:
            int r1 = r1 % r3
            if (r1 < 0) goto Lf
            goto L10
        Lf:
            int r1 = r1 + r3
        L10:
            int r0 = r0 - r1
            int r0 = r0 % r3
            if (r0 < 0) goto L15
            goto L16
        L15:
            int r0 = r0 + r3
        L16:
            int r2 = r2 - r0
            return r2
        L18:
            if (r3 >= 0) goto L31
            if (r1 > r2) goto L1d
        L1c:
            return r2
        L1d:
            int r3 = -r3
            int r1 = r1 % r3
            if (r1 < 0) goto L22
            goto L23
        L22:
            int r1 = r1 + r3
        L23:
            int r0 = r2 % r3
            if (r0 < 0) goto L28
            goto L29
        L28:
            int r0 = r0 + r3
        L29:
            int r1 = r1 - r0
            int r1 = r1 % r3
            if (r1 < 0) goto L2e
            goto L2f
        L2e:
            int r1 = r1 + r3
        L2f:
            int r1 = r1 + r2
            return r1
        L31:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Step is zero."
            r1.<init>(r2)
            throw r1
    }

    public static final boolean l(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = r2.getId()
            r1 = 0
            if (r0 == 0) goto L36
            int r0 = r0.length()
            if (r0 != 0) goto L13
            goto L36
        L13:
            java.lang.String r0 = r2.getTitle()
            if (r0 == 0) goto L1f
            boolean r0 = Gj.A.Q(r0)
            if (r0 == 0) goto L34
        L1f:
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L2a
            java.lang.String r2 = r2.getHandle()
            goto L2b
        L2a:
            r2 = 0
        L2b:
            if (r2 == 0) goto L36
            boolean r2 = Gj.A.Q(r2)
            if (r2 == 0) goto L34
            goto L36
        L34:
            r2 = 1
            return r2
        L36:
            return r1
    }

    public static final p426uj.o0 m(p426uj.o0 r1, p426uj.AbstractC6333z r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "origin"
            kotlin.jvm.internal.l.g(r2, r0)
            uj.z r2 = j(r2)
            uj.o0 r1 = p(r1, r2)
            return r1
    }

    public static final void n(android.graphics.Matrix r21, float[] r22) {
            r0 = 0
            r1 = r22[r0]
            r2 = 1
            r3 = r22[r2]
            r4 = 2
            r5 = r22[r4]
            r6 = 3
            r7 = r22[r6]
            r8 = 4
            r9 = r22[r8]
            r10 = 5
            r11 = r22[r10]
            r12 = 6
            r13 = r22[r12]
            r14 = 7
            r15 = r22[r14]
            r16 = 8
            r17 = r22[r16]
            r18 = 12
            r18 = r22[r18]
            r19 = 13
            r19 = r22[r19]
            r20 = 15
            r20 = r22[r20]
            r22[r0] = r1
            r22[r2] = r9
            r22[r4] = r18
            r22[r6] = r3
            r22[r8] = r11
            r22[r10] = r19
            r22[r12] = r7
            r22[r14] = r15
            r22[r16] = r20
            r21.setValues(r22)
            r22[r0] = r1
            r22[r2] = r3
            r22[r4] = r5
            r22[r6] = r7
            r22[r8] = r9
            r22[r10] = r11
            r22[r12] = r13
            r22[r14] = r15
            r22[r16] = r17
            return
    }

    public static final p507z1.X o(p435v7.I r20, boolean r21, p506z0.InterfaceC6988n r22) {
            r0 = r20
            r1 = r22
            r2 = -730867196(0xffffffffd46fda04, float:-4.1206195E12)
            r1.P(r2)
            if (r21 == 0) goto Lf
            g8.a r2 = r0.f77452a
            goto L11
        Lf:
            g8.a r2 = r0.f77453b
        L11:
            z1.X r3 = r2.d(r1)
            r17 = 0
            r18 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            int r13 = r0.f77454c
            r14 = 0
            r16 = 0
            r19 = 16678911(0xfe7fff, float:2.3372132E-38)
            z1.X r0 = p507z1.X.a(r3, r4, r6, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19)
            r1.J()
            return r0
    }

    public static final p426uj.o0 p(p426uj.o0 r1, p426uj.AbstractC6333z r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1 instanceof p426uj.n0
            if (r0 == 0) goto L14
            uj.n0 r1 = (p426uj.n0) r1
            uj.o0 r1 = r1.getOrigin()
            uj.o0 r1 = p(r1, r2)
            return r1
        L14:
            if (r2 == 0) goto L3b
            boolean r0 = r2.equals(r1)
            if (r0 == 0) goto L1d
            goto L3b
        L1d:
            boolean r0 = r1 instanceof p426uj.H
            if (r0 == 0) goto L29
            uj.K r0 = new uj.K
            uj.H r1 = (p426uj.H) r1
            r0.<init>(r1, r2)
            return r0
        L29:
            boolean r0 = r1 instanceof p426uj.AbstractC6327t
            if (r0 == 0) goto L35
            uj.v r0 = new uj.v
            uj.t r1 = (p426uj.AbstractC6327t) r1
            r0.<init>(r1, r2)
            return r0
        L35:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L3b:
            return r1
    }

    public static java.lang.String q(java.lang.String r4, java.lang.String[] r5, java.lang.String[] r6) {
            int r0 = r5.length
            int r1 = r6.length
            int r0 = java.lang.Math.min(r0, r1)
            r1 = 0
            r2 = r1
        L8:
            if (r2 >= r0) goto L22
            r3 = r5[r2]
            if (r4 != 0) goto L12
            if (r3 != 0) goto L12
            r3 = 1
            goto L1a
        L12:
            if (r4 != 0) goto L16
            r3 = r1
            goto L1a
        L16:
            boolean r3 = r4.equals(r3)
        L1a:
            if (r3 == 0) goto L1f
            r4 = r6[r2]
            return r4
        L1f:
            int r2 = r2 + 1
            goto L8
        L22:
            r4 = 0
            return r4
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f15275a
            switch(r2) {
                case 1: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.s5 r2 = com.google.android.gms.internal.measurement.C4690s5.f53879b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.r5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4683r5) r2
            long r0 = r2.c()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.L5 r2 = com.google.android.gms.internal.measurement.L5.f53551b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.P5 r2 = (com.google.android.gms.internal.measurement.P5) r2
            boolean r2 = r2.b()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // p468x2.S
    public void c() {
            r0 = this;
            return
    }

    @Override // p468x2.S
    public void d() {
            r0 = this;
            return
    }
}
