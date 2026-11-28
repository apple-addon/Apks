package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends Hi.T implements p388sj.b {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Yi.m f75780c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p021aj.c f75781d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final p021aj.g f75782e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p021aj.h f75783f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Wi.p f75784g0;

    public u(Ei.InterfaceC1078k r17, Ei.U r18, Fi.g r19, Ei.B r20, Ei.r r21, boolean r22, p087dj.f r23, Ei.InterfaceC1069b.a r24, boolean r25, boolean r26, boolean r27, boolean r28, boolean r29, Yi.m r30, p021aj.c r31, p021aj.g r32, p021aj.h r33, Wi.p r34) {
            r16 = this;
            r15 = r30
            r0 = r31
            r1 = r32
            r2 = r33
            java.lang.String r3 = "containingDeclaration"
            r4 = r17
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "annotations"
            r5 = r19
            kotlin.jvm.internal.l.g(r5, r3)
            java.lang.String r3 = "modality"
            r6 = r20
            kotlin.jvm.internal.l.g(r6, r3)
            java.lang.String r3 = "visibility"
            r7 = r21
            kotlin.jvm.internal.l.g(r7, r3)
            java.lang.String r3 = "name"
            r8 = r23
            kotlin.jvm.internal.l.g(r8, r3)
            java.lang.String r3 = "kind"
            r9 = r24
            kotlin.jvm.internal.l.g(r9, r3)
            java.lang.String r3 = "proto"
            kotlin.jvm.internal.l.g(r15, r3)
            java.lang.String r3 = "nameResolver"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "typeTable"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "versionRequirementTable"
            kotlin.jvm.internal.l.g(r2, r3)
            Ei.b0$a r9 = Ei.b0.f3431a
            r0 = r16
            r2 = r18
            r10 = r25
            r11 = r26
            r13 = r27
            r14 = r28
            r12 = r29
            r1 = r4
            r3 = r5
            r4 = r6
            r5 = r7
            r7 = r8
            r6 = r22
            r8 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0.f75780c0 = r15
            r1 = r31
            r0.f75781d0 = r1
            r1 = r32
            r0.f75782e0 = r1
            r2 = r33
            r0.f75783f0 = r2
            r1 = r34
            r0.f75784g0 = r1
            return
    }

    @Override // p388sj.p
    public final p021aj.g G() {
            r0 = this;
            aj.g r0 = r0.f75782e0
            return r0
    }

    @Override // p388sj.p
    public final p021aj.c I() {
            r0 = this;
            aj.c r0 = r0.f75781d0
            return r0
    }

    @Override // p388sj.p
    public final p388sj.o J() {
            r0 = this;
            Wi.p r0 = r0.f75784g0
            return r0
    }

    @Override // Hi.T
    public final Hi.T P0(Ei.InterfaceC1078k r22, Ei.B r23, Ei.r r24, Ei.U r25, Ei.InterfaceC1069b.a r26, p087dj.f r27) {
            r21 = this;
            r0 = r21
            java.lang.String r1 = "newOwner"
            r3 = r22
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "newModality"
            r6 = r23
            kotlin.jvm.internal.l.g(r6, r1)
            java.lang.String r1 = "newVisibility"
            r7 = r24
            kotlin.jvm.internal.l.g(r7, r1)
            java.lang.String r1 = "kind"
            r10 = r26
            kotlin.jvm.internal.l.g(r10, r1)
            java.lang.String r1 = "newName"
            r9 = r27
            kotlin.jvm.internal.l.g(r9, r1)
            sj.u r2 = new sj.u
            Fi.g r5 = r0.getAnnotations()
            boolean r13 = r0.isExternal()
            aj.h r1 = r0.f75783f0
            Wi.p r4 = r0.f75784g0
            boolean r8 = r0.f6498f
            boolean r11 = r0.f6431H
            boolean r12 = r0.f6432L
            boolean r14 = r0.f6435T
            boolean r15 = r0.f6433M
            r19 = r1
            Yi.m r1 = r0.f75780c0
            r16 = r1
            aj.c r1 = r0.f75781d0
            aj.g r0 = r0.f75782e0
            r18 = r0
            r17 = r1
            r20 = r4
            r4 = r25
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r2
    }

    @Override // p388sj.p
    public final p109ej.p d0() {
            r0 = this;
            Yi.m r0 = r0.f75780c0
            return r0
    }

    @Override // Hi.T, Ei.A
    public final boolean isExternal() {
            r1 = this;
            aj.b$a r0 = p021aj.b.f29140E
            Yi.m r1 = r1.f75780c0
            int r1 = r1.f27235d
            java.lang.Boolean r1 = r0.c(r1)
            boolean r1 = r1.booleanValue()
            return r1
    }
}
