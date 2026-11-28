package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends Hi.X implements p388sj.b {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Yi.h f75785g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final p021aj.c f75786h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final p021aj.g f75787i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final p021aj.h f75788j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Wi.p f75789k0;

    public v(Ei.InterfaceC1078k r12, Ei.a0 r13, Fi.g r14, p087dj.f r15, Ei.InterfaceC1069b.a r16, Yi.h r17, p021aj.c r18, p021aj.g r19, p021aj.h r20, Wi.p r21, Ei.b0 r22) {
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
            r11.f75785g0 = r7
            r11.f75786h0 = r8
            r11.f75787i0 = r9
            r11.f75788j0 = r10
            r1 = r21
            r11.f75789k0 = r1
            return
    }

    @Override // p388sj.p
    public final p021aj.g G() {
            r0 = this;
            aj.g r0 = r0.f75787i0
            return r0
    }

    @Override // p388sj.p
    public final p021aj.c I() {
            r0 = this;
            aj.c r0 = r0.f75786h0
            return r0
    }

    @Override // p388sj.p
    public final p388sj.o J() {
            r0 = this;
            Wi.p r0 = r0.f75789k0
            return r0
    }

    @Override // Hi.X, Hi.D
    public final Hi.D N0(Ei.InterfaceC1069b.a r14, Ei.InterfaceC1078k r15, Ei.InterfaceC1088v r16, Ei.b0 r17, Fi.g r18, p087dj.f r19) {
            r13 = this;
            java.lang.String r0 = "newOwner"
            kotlin.jvm.internal.l.g(r15, r0)
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "annotations"
            r4 = r18
            kotlin.jvm.internal.l.g(r4, r0)
            sj.v r1 = new sj.v
            r3 = r16
            Ei.a0 r3 = (Ei.a0) r3
            if (r19 != 0) goto L24
            dj.f r0 = r13.getName()
            java.lang.String r5 = "getName(...)"
            kotlin.jvm.internal.l.f(r0, r5)
            r5 = r0
            goto L26
        L24:
            r5 = r19
        L26:
            aj.h r10 = r13.f75788j0
            Wi.p r11 = r13.f75789k0
            Yi.h r7 = r13.f75785g0
            aj.c r8 = r13.f75786h0
            aj.g r9 = r13.f75787i0
            r6 = r14
            r2 = r15
            r12 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            boolean r13 = r13.f6344Y
            r1.f6344Y = r13
            return r1
    }

    @Override // p388sj.p
    public final p109ej.p d0() {
            r0 = this;
            Yi.h r0 = r0.f75785g0
            return r0
    }
}
