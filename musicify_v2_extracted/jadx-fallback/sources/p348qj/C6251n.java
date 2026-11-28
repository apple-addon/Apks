package p348qj;

/* JADX INFO: renamed from: qj.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6251n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p348qj.C6249l f74461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p021aj.c f74462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ei.InterfaceC1078k f74463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p021aj.g f74464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p021aj.h f74465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p021aj.a f74466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Wi.p f74467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p348qj.N f74468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p348qj.E f74469i;

    public C6251n(p348qj.C6249l r2, p021aj.c r3, Ei.InterfaceC1078k r4, p021aj.g r5, p021aj.h r6, p021aj.a r7, Wi.p r8, p348qj.N r9, java.util.List r10) {
            r1 = this;
            java.lang.String r0 = "components"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "containingDeclaration"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "versionRequirementTable"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "metadataVersion"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "typeParameters"
            kotlin.jvm.internal.l.g(r10, r0)
            r1.<init>()
            r1.f74461a = r2
            r1.f74462b = r3
            r1.f74463c = r4
            r1.f74464d = r5
            r1.f74465e = r6
            r1.f74466f = r7
            r1.f74467g = r8
            r2 = r1
            qj.N r1 = new qj.N
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Deserializer for \""
            r3.<init>(r5)
            dj.f r4 = r4.getName()
            r3.append(r4)
            r4 = 34
            r3.append(r4)
            java.lang.String r5 = r3.toString()
            if (r8 == 0) goto L6b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Class '"
            r3.<init>(r4)
            dj.b r4 = r8.b()
            dj.c r4 = r4.a()
            dj.d r4 = r4.f56897a
            java.lang.String r4 = r4.f56900a
            r6 = 39
            java.lang.String r3 = H.C1151a.f(r3, r4, r6)
            if (r3 != 0) goto L67
            goto L6b
        L67:
            r6 = r3
            r3 = r9
            r4 = r10
            goto L6e
        L6b:
            java.lang.String r3 = "[container not found]"
            goto L67
        L6e:
            r1.<init>(r2, r3, r4, r5, r6)
            r2.f74468h = r1
            qj.E r1 = new qj.E
            r1.<init>(r2)
            r2.f74469i = r1
            return
    }

    public static /* synthetic */ p348qj.C6251n b(p348qj.C6251n r7, Hi.AbstractC1220t r8, java.util.List r9) {
            aj.c r3 = r7.f74462b
            aj.g r4 = r7.f74464d
            aj.h r5 = r7.f74465e
            aj.a r6 = r7.f74466f
            r0 = r7
            r1 = r8
            r2 = r9
            qj.n r7 = r0.a(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public final p348qj.C6251n a(Ei.InterfaceC1078k r11, java.util.List<Yi.r> r12, p021aj.c r13, p021aj.g r14, p021aj.h r15, p021aj.a r16) {
            r10 = this;
            r6 = r16
            java.lang.String r0 = "typeParameterProtos"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "versionRequirementTable"
            kotlin.jvm.internal.l.g(r15, r0)
            java.lang.String r0 = "metadataVersion"
            kotlin.jvm.internal.l.g(r6, r0)
            qj.n r0 = new qj.n
            r1 = 1
            int r2 = r6.f29132b
            if (r2 != r1) goto L22
            r3 = 4
            int r4 = r6.f29133c
            if (r4 >= r3) goto L24
        L22:
            if (r2 <= r1) goto L26
        L24:
            r5 = r15
            goto L29
        L26:
            aj.h r15 = r10.f74465e
            goto L24
        L29:
            qj.N r8 = r10.f74468h
            qj.l r1 = r10.f74461a
            Wi.p r7 = r10.f74467g
            r3 = r11
            r9 = r12
            r2 = r13
            r4 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }
}
