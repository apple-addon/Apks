package Hi;

/* JADX INFO: renamed from: Hi.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1225y extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.LinkedHashSet f6540b;

    public C1225y(java.util.LinkedHashSet r1) {
            r0 = this;
            r0.f6540b = r1
            r1 = 17
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void h1(int r5) {
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r2 = 1
            r3 = 2
            if (r5 == r2) goto L14
            if (r5 == r3) goto Lf
            java.lang.String r4 = "fakeOverride"
            r0[r1] = r4
            goto L18
        Lf:
            java.lang.String r4 = "fromCurrent"
            r0[r1] = r4
            goto L18
        L14:
            java.lang.String r4 = "fromSuper"
            r0[r1] = r4
        L18:
            java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4"
            r0[r2] = r1
            if (r5 == r2) goto L25
            if (r5 == r3) goto L25
            java.lang.String r5 = "addFakeOverride"
            r0[r3] = r5
            goto L29
        L25:
            java.lang.String r5 = "conflict"
            r0[r3] = r5
        L29:
            java.lang.String r5 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r5 = java.lang.String.format(r5, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r5)
            throw r0
    }

    @Override // p082de.AbstractC4927f
    public final void E0(Ei.InterfaceC1069b r2) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto Lc
            p151gj.l.r(r2, r0)
            java.util.LinkedHashSet r1 = r1.f6540b
            r1.add(r2)
            return
        Lc:
            r1 = 0
            h1(r1)
            throw r0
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
}
