package p348qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class p extends p348qj.AbstractC6252o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Zi.a f74470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p021aj.d f74471h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p348qj.G f74472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Yi.l f74473k;
    public p388sj.t l;

    public p(p087dj.c r2, p408tj.c r3, Ei.D r4, Yi.l r5, Zi.a r6) {
            r1 = this;
            java.lang.String r3 = "fqName"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "module"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "metadataVersion"
            kotlin.jvm.internal.l.g(r6, r3)
            java.lang.String r3 = "fqName"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "module"
            kotlin.jvm.internal.l.g(r4, r3)
            r1.<init>(r4, r2)
            r1.f74470g = r6
            aj.d r2 = new aj.d
            Yi.o r3 = r5.f27213d
            java.lang.String r4 = "getStrings(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            Yi.n r4 = r5.f27214e
            java.lang.String r0 = "getQualifiedNames(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            r2.<init>(r3, r4)
            r1.f74471h = r2
            qj.G r3 = new qj.G
            Vi.s r4 = new Vi.s
            r0 = 1
            r4.<init>(r1, r0)
            r3.<init>(r5, r2, r6, r4)
            r1.f74472j = r3
            r1.f74473k = r5
            return
    }

    @Override // p348qj.AbstractC6252o
    public final p348qj.G M0() {
            r0 = this;
            qj.G r0 = r0.f74472j
            return r0
    }

    public final void N0(p348qj.C6249l r12) {
            r11 = this;
            java.lang.String r0 = "components"
            kotlin.jvm.internal.l.g(r12, r0)
            Yi.l r0 = r11.f74473k
            if (r0 == 0) goto L36
            r1 = 0
            r11.f74473k = r1
            sj.t r2 = new sj.t
            Yi.k r4 = r0.f27215f
            java.lang.String r0 = "getPackage(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "scope of "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r9 = r0.toString()
            Ri.m r10 = new Ri.m
            r0 = 1
            r10.<init>(r11, r0)
            Zi.a r6 = r11.f74470g
            r7 = 0
            aj.d r5 = r11.f74471h
            r3 = r11
            r8 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r3.l = r2
            return
        L36:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "Repeated call to DeserializedPackageFragmentImpl::initialize"
            r11.<init>(r12)
            throw r11
    }

    @Override // Ei.I
    public final p288nj.l l() {
            r0 = this;
            sj.t r0 = r0.l
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "_memberScope"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }
}
