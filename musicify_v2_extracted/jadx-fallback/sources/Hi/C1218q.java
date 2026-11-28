package Hi;

/* JADX INFO: renamed from: Hi.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1218q extends Hi.AbstractC1217p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ei.B f6527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ei.EnumC1073f f6528h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p426uj.C6318j f6529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p288nj.l f6530k;
    public java.util.Set<Ei.InterfaceC1071d> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Hi.C1216o f6531x;

    public C1218q(Ei.InterfaceC1078k r3, p087dj.f r4, Ei.B r5, Ei.EnumC1073f r6, java.util.Collection r7, p408tj.c r8) {
            r2 = this;
            Ei.b0$a r0 = Ei.b0.f3431a
            r1 = 0
            if (r3 == 0) goto L32
            if (r4 == 0) goto L2d
            if (r5 == 0) goto L28
            if (r6 == 0) goto L23
            if (r8 == 0) goto L1e
            r2.<init>(r8, r3, r4, r0)
            r2.f6527g = r5
            r2.f6528h = r6
            uj.j r3 = new uj.j
            java.util.List r4 = java.util.Collections.EMPTY_LIST
            r3.<init>(r2, r4, r7, r8)
            r2.f6529j = r3
            return
        L1e:
            r2 = 6
            u(r2)
            throw r1
        L23:
            r2 = 3
            u(r2)
            throw r1
        L28:
            r2 = 2
            u(r2)
            throw r1
        L2d:
            r2 = 1
            u(r2)
            throw r1
        L32:
            r2 = 0
            u(r2)
            throw r1
    }

    public static /* synthetic */ void u(int r6) {
            switch(r6) {
                case 9: goto L6;
                case 10: goto L6;
                case 11: goto L6;
                case 12: goto L3;
                case 13: goto L6;
                case 14: goto L6;
                case 15: goto L6;
                case 16: goto L6;
                case 17: goto L6;
                case 18: goto L6;
                case 19: goto L6;
                default: goto L3;
            }
        L3:
            java.lang.String r0 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L8
        L6:
            java.lang.String r0 = "@NotNull method %s.%s must not return null"
        L8:
            r1 = 2
            switch(r6) {
                case 9: goto Le;
                case 10: goto Le;
                case 11: goto Le;
                case 12: goto Lc;
                case 13: goto Le;
                case 14: goto Le;
                case 15: goto Le;
                case 16: goto Le;
                case 17: goto Le;
                case 18: goto Le;
                case 19: goto Le;
                default: goto Lc;
            }
        Lc:
            r2 = 3
            goto Lf
        Le:
            r2 = r1
        Lf:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl"
            r4 = 0
            switch(r6) {
                case 1: goto L47;
                case 2: goto L42;
                case 3: goto L3d;
                case 4: goto L38;
                case 5: goto L33;
                case 6: goto L2e;
                case 7: goto L29;
                case 8: goto L24;
                case 9: goto L21;
                case 10: goto L21;
                case 11: goto L21;
                case 12: goto L1c;
                case 13: goto L21;
                case 14: goto L21;
                case 15: goto L21;
                case 16: goto L21;
                case 17: goto L21;
                case 18: goto L21;
                case 19: goto L21;
                default: goto L17;
            }
        L17:
            java.lang.String r5 = "containingDeclaration"
            r2[r4] = r5
            goto L4b
        L1c:
            java.lang.String r5 = "kotlinTypeRefiner"
            r2[r4] = r5
            goto L4b
        L21:
            r2[r4] = r3
            goto L4b
        L24:
            java.lang.String r5 = "constructors"
            r2[r4] = r5
            goto L4b
        L29:
            java.lang.String r5 = "unsubstitutedMemberScope"
            r2[r4] = r5
            goto L4b
        L2e:
            java.lang.String r5 = "storageManager"
            r2[r4] = r5
            goto L4b
        L33:
            java.lang.String r5 = "source"
            r2[r4] = r5
            goto L4b
        L38:
            java.lang.String r5 = "supertypes"
            r2[r4] = r5
            goto L4b
        L3d:
            java.lang.String r5 = "kind"
            r2[r4] = r5
            goto L4b
        L42:
            java.lang.String r5 = "modality"
            r2[r4] = r5
            goto L4b
        L47:
            java.lang.String r5 = "name"
            r2[r4] = r5
        L4b:
            java.lang.String r4 = "getUnsubstitutedMemberScope"
            r5 = 1
            switch(r6) {
                case 9: goto L7f;
                case 10: goto L7a;
                case 11: goto L75;
                case 12: goto L51;
                case 13: goto L72;
                case 14: goto L6d;
                case 15: goto L68;
                case 16: goto L63;
                case 17: goto L5e;
                case 18: goto L59;
                case 19: goto L54;
                default: goto L51;
            }
        L51:
            r2[r5] = r3
            goto L83
        L54:
            java.lang.String r3 = "getSealedSubclasses"
            r2[r5] = r3
            goto L83
        L59:
            java.lang.String r3 = "getDeclaredTypeParameters"
            r2[r5] = r3
            goto L83
        L5e:
            java.lang.String r3 = "getVisibility"
            r2[r5] = r3
            goto L83
        L63:
            java.lang.String r3 = "getModality"
            r2[r5] = r3
            goto L83
        L68:
            java.lang.String r3 = "getKind"
            r2[r5] = r3
            goto L83
        L6d:
            java.lang.String r3 = "getStaticScope"
            r2[r5] = r3
            goto L83
        L72:
            r2[r5] = r4
            goto L83
        L75:
            java.lang.String r3 = "getConstructors"
            r2[r5] = r3
            goto L83
        L7a:
            java.lang.String r3 = "getTypeConstructor"
            r2[r5] = r3
            goto L83
        L7f:
            java.lang.String r3 = "getAnnotations"
            r2[r5] = r3
        L83:
            switch(r6) {
                case 7: goto L8e;
                case 8: goto L8e;
                case 9: goto L92;
                case 10: goto L92;
                case 11: goto L92;
                case 12: goto L8b;
                case 13: goto L92;
                case 14: goto L92;
                case 15: goto L92;
                case 16: goto L92;
                case 17: goto L92;
                case 18: goto L92;
                case 19: goto L92;
                default: goto L86;
            }
        L86:
            java.lang.String r3 = "<init>"
            r2[r1] = r3
            goto L92
        L8b:
            r2[r1] = r4
            goto L92
        L8e:
            java.lang.String r3 = "initialize"
            r2[r1] = r3
        L92:
            java.lang.String r0 = java.lang.String.format(r0, r2)
            switch(r6) {
                case 9: goto L9f;
                case 10: goto L9f;
                case 11: goto L9f;
                case 12: goto L99;
                case 13: goto L9f;
                case 14: goto L9f;
                case 15: goto L9f;
                case 16: goto L9f;
                case 17: goto L9f;
                case 18: goto L9f;
                case 19: goto L9f;
                default: goto L99;
            }
        L99:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r0)
            goto La4
        L9f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r0)
        La4:
            throw r6
    }

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.InterfaceC1071d F() {
            r0 = this;
            Hi.o r0 = r0.f6531x
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean G0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.l0<p426uj.H> T() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void U(p288nj.l r1, java.util.Set r2, Hi.C1216o r3) {
            r0 = this;
            if (r1 == 0) goto L9
            r0.f6530k = r1
            r0.l = r2
            r0.f6531x = r3
            return
        L9:
            r0 = 7
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.A
    public final boolean X() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean Z() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean c0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final java.util.Collection<Ei.InterfaceC1071d> f() {
            r0 = this;
            java.util.Set<Ei.d> r0 = r0.l
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 11
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
            r0 = this;
            Fi.g$a$a r0 = Fi.g.a.f4448a
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.EnumC1073f getKind() {
            r0 = this;
            Ei.f r0 = r0.f6528h
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 15
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
            r0 = this;
            Ei.q$h r0 = Ei.C1084q.f3456e
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 17
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.A
    public final boolean h0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.Y i() {
            r0 = this;
            uj.j r0 = r0.f6529j
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 10
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean isInline() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l j0() {
            r0 = this;
            nj.l$b r0 = nj.l.b.f66134b
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 14
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.InterfaceC1072e k0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
    public final java.util.List<Ei.g0> n() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 18
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final Ei.B p() {
            r0 = this;
            Ei.B r0 = r0.f6527g
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 16
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g r2) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto Le
            nj.l r1 = r1.f6530k
            if (r1 == 0) goto L8
            return r1
        L8:
            r1 = 13
            u(r1)
            throw r0
        Le:
            r1 = 12
            u(r1)
            throw r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "class "
            r0.<init>(r1)
            dj.f r2 = r2.getName()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // Ei.InterfaceC1072e
    public final java.util.Collection<Ei.InterfaceC1072e> z() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 19
            u(r0)
            r0 = 0
            throw r0
    }
}
