package Oi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p348qj.r f15158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.LinkedHashSet f15159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f15160d;

    /* JADX INFO: renamed from: Oi.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0159a implements p308oi.l<Ei.InterfaceC1069b, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Oi.a f15161a;

        public C0159a(Oi.a r1) {
                r0 = this;
                r0.<init>()
                r0.f15161a = r1
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(Ei.InterfaceC1069b r1) {
                r0 = this;
                Ei.b r1 = (Ei.InterfaceC1069b) r1
                if (r1 == 0) goto Le
                Oi.a r0 = r0.f15161a
                qj.r r0 = r0.f15158b
                r0.a(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
            Le:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Argument for @NotNull parameter 'descriptor' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null"
                r0.<init>(r1)
                throw r0
        }
    }

    public a(p348qj.r r1, java.util.LinkedHashSet r2, boolean r3) {
            r0 = this;
            r0.f15158b = r1
            r0.f15159c = r2
            r0.f15160d = r3
            r1 = 17
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void h1(int r7) {
            r0 = 3
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 4
            r3 = 1
            r4 = 0
            r5 = 2
            if (r7 == r3) goto L23
            if (r7 == r5) goto L1e
            if (r7 == r0) goto L19
            if (r7 == r2) goto L14
            java.lang.String r6 = "fakeOverride"
            r1[r4] = r6
            goto L27
        L14:
            java.lang.String r6 = "overridden"
            r1[r4] = r6
            goto L27
        L19:
            java.lang.String r6 = "member"
            r1[r4] = r6
            goto L27
        L1e:
            java.lang.String r6 = "fromCurrent"
            r1[r4] = r6
            goto L27
        L23:
            java.lang.String r6 = "fromSuper"
            r1[r4] = r6
        L27:
            java.lang.String r4 = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1"
            r1[r3] = r4
            if (r7 == r3) goto L3d
            if (r7 == r5) goto L3d
            if (r7 == r0) goto L38
            if (r7 == r2) goto L38
            java.lang.String r7 = "addFakeOverride"
            r1[r5] = r7
            goto L41
        L38:
            java.lang.String r7 = "setOverriddenDescriptors"
            r1[r5] = r7
            goto L41
        L3d:
            java.lang.String r7 = "conflict"
            r1[r5] = r7
        L41:
            java.lang.String r7 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r7 = java.lang.String.format(r7, r1)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r7)
            throw r0
    }

    @Override // p082de.AbstractC4927f
    public final void E0(Ei.InterfaceC1069b r2) {
            r1 = this;
            if (r2 == 0) goto L10
            Oi.a$a r0 = new Oi.a$a
            r0.<init>(r1)
            p151gj.l.r(r2, r0)
            java.util.LinkedHashSet r1 = r1.f15159c
            r1.add(r2)
            return
        L10:
            r1 = 0
            h1(r1)
            r1 = 0
            throw r1
    }

    @Override // p082de.AbstractC4927f
    public final void G0(Ei.InterfaceC1069b r1, Ei.InterfaceC1069b r2) {
            r0 = this;
            if (r2 == 0) goto L3
            return
        L3:
            r0 = 2
            h1(r0)
            r0 = 0
            throw r0
    }

    @Override // p082de.AbstractC4927f
    public final void c1(Ei.InterfaceC1069b r2, java.util.Collection<? extends Ei.InterfaceC1069b> r3) {
            r1 = this;
            if (r2 == 0) goto L13
            boolean r1 = r1.f15160d
            if (r1 == 0) goto Lf
            Ei.b$a r1 = r2.getKind()
            Ei.b$a r0 = Ei.InterfaceC1069b.a.FAKE_OVERRIDE
            if (r1 == r0) goto Lf
            return
        Lf:
            r2.C0(r3)
            return
        L13:
            r1 = 3
            h1(r1)
            r1 = 0
            throw r1
    }
}
