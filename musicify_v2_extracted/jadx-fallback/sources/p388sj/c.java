package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends Hi.C1216o implements p388sj.b {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Yi.c f75707h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final p021aj.c f75708i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final p021aj.g f75709j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final p021aj.h f75710k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Wi.p f75711l0;

    public c(Ei.InterfaceC1072e r12, Ei.InterfaceC1077j r13, Fi.g r14, boolean r15, Ei.InterfaceC1069b.a r16, Yi.c r17, p021aj.c r18, p021aj.g r19, p021aj.h r20, Wi.p r21, Ei.b0 r22) {
            r11 = this;
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            java.lang.String r0 = "containingDeclaration"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "annotations"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "kind"
            r5 = r16
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "versionRequirementTable"
            kotlin.jvm.internal.l.g(r10, r0)
            if (r22 != 0) goto L38
            Ei.b0$a r0 = Ei.b0.f3431a
            r6 = r0
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r0 = r11
            goto L3f
        L38:
            r6 = r22
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
        L3f:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.f75707h0 = r7
            r11.f75708i0 = r8
            r11.f75709j0 = r9
            r11.f75710k0 = r10
            r1 = r21
            r11.f75711l0 = r1
            return
    }

    @Override // Hi.D, Ei.InterfaceC1088v
    public final boolean D() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p388sj.p
    public final p021aj.g G() {
            r0 = this;
            aj.g r0 = r0.f75709j0
            return r0
    }

    @Override // p388sj.p
    public final p021aj.c I() {
            r0 = this;
            aj.c r0 = r0.f75708i0
            return r0
    }

    @Override // p388sj.p
    public final p388sj.o J() {
            r0 = this;
            Wi.p r0 = r0.f75711l0
            return r0
    }

    @Override // Hi.C1216o, Hi.D
    public final /* bridge */ /* synthetic */ Hi.D N0(Ei.InterfaceC1069b.a r2, Ei.InterfaceC1078k r3, Ei.InterfaceC1088v r4, Ei.b0 r5, Fi.g r6, p087dj.f r7) {
            r1 = this;
            r0 = r4
            r4 = r2
            r2 = r3
            r3 = r0
            r0 = r6
            r6 = r5
            r5 = r0
            sj.c r1 = r1.a1(r2, r3, r4, r5, r6)
            return r1
    }

    @Override // Hi.C1216o
    public final /* bridge */ /* synthetic */ Hi.C1216o W0(Ei.InterfaceC1069b.a r2, Ei.InterfaceC1078k r3, Ei.InterfaceC1088v r4, Ei.b0 r5, Fi.g r6, p087dj.f r7) {
            r1 = this;
            r0 = r4
            r4 = r2
            r2 = r3
            r3 = r0
            r0 = r6
            r6 = r5
            r5 = r0
            sj.c r1 = r1.a1(r2, r3, r4, r5, r6)
            return r1
    }

    public final p388sj.c a1(Ei.InterfaceC1078k r14, Ei.InterfaceC1088v r15, Ei.InterfaceC1069b.a r16, Fi.g r17, Ei.b0 r18) {
            r13 = this;
            java.lang.String r0 = "newOwner"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "kind"
            r6 = r16
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "annotations"
            r4 = r17
            kotlin.jvm.internal.l.g(r4, r0)
            sj.c r1 = new sj.c
            r2 = r14
            Ei.e r2 = (Ei.InterfaceC1072e) r2
            r3 = r15
            Ei.j r3 = (Ei.InterfaceC1077j) r3
            aj.h r10 = r13.f75710k0
            Wi.p r11 = r13.f75711l0
            boolean r5 = r13.f6524g0
            Yi.c r7 = r13.f75707h0
            aj.c r8 = r13.f75708i0
            aj.g r9 = r13.f75709j0
            r12 = r18
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            boolean r13 = r13.f6344Y
            r1.f6344Y = r13
            return r1
    }

    @Override // p388sj.p
    public final p109ej.p d0() {
            r0 = this;
            Yi.c r0 = r0.f75707h0
            return r0
    }

    @Override // Hi.D, Ei.A
    public final boolean isExternal() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.D, Ei.InterfaceC1088v
    public final boolean isInline() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.D, Ei.InterfaceC1088v
    public final boolean isSuspend() {
            r0 = this;
            r0 = 0
            return r0
    }
}
