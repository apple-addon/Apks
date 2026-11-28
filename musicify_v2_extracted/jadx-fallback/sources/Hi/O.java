package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends Hi.AbstractC1217p {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ei.EnumC1073f f6412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ei.B f6413h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Ei.C1084q.h f6414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p426uj.C6318j f6415k;
    public java.util.ArrayList l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.util.ArrayList f6416x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final tj.c.a f6417y;

    public O(Hi.C1221u r3, Ei.EnumC1073f r4, p087dj.f r5, tj.c.a r6) {
            r2 = this;
            Ei.b0$a r0 = Ei.b0.f3431a
            r1 = 0
            if (r4 == 0) goto L1b
            if (r6 == 0) goto L16
            r2.<init>(r6, r3, r5, r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f6416x = r3
            r2.f6417y = r6
            r2.f6412g = r4
            return
        L16:
            r2 = 4
            u(r2)
            throw r1
        L1b:
            r2 = 1
            u(r2)
            throw r1
    }

    public static /* synthetic */ void u(int r6) {
            switch(r6) {
                case 5: goto L6;
                case 6: goto L3;
                case 7: goto L6;
                case 8: goto L6;
                case 9: goto L3;
                case 10: goto L6;
                case 11: goto L6;
                case 12: goto L3;
                case 13: goto L6;
                case 14: goto L3;
                case 15: goto L6;
                case 16: goto L3;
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
                case 5: goto Le;
                case 6: goto Lc;
                case 7: goto Le;
                case 8: goto Le;
                case 9: goto Lc;
                case 10: goto Le;
                case 11: goto Le;
                case 12: goto Lc;
                case 13: goto Le;
                case 14: goto Lc;
                case 15: goto Le;
                case 16: goto Lc;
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
            java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/MutableClassDescriptor"
            r4 = 0
            switch(r6) {
                case 1: goto L47;
                case 2: goto L42;
                case 3: goto L3d;
                case 4: goto L38;
                case 5: goto L35;
                case 6: goto L30;
                case 7: goto L35;
                case 8: goto L35;
                case 9: goto L2b;
                case 10: goto L35;
                case 11: goto L35;
                case 12: goto L26;
                case 13: goto L35;
                case 14: goto L21;
                case 15: goto L35;
                case 16: goto L1c;
                case 17: goto L35;
                case 18: goto L35;
                case 19: goto L35;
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
            java.lang.String r5 = "typeParameters"
            r2[r4] = r5
            goto L4b
        L26:
            java.lang.String r5 = "supertype"
            r2[r4] = r5
            goto L4b
        L2b:
            java.lang.String r5 = "visibility"
            r2[r4] = r5
            goto L4b
        L30:
            java.lang.String r5 = "modality"
            r2[r4] = r5
            goto L4b
        L35:
            r2[r4] = r3
            goto L4b
        L38:
            java.lang.String r5 = "storageManager"
            r2[r4] = r5
            goto L4b
        L3d:
            java.lang.String r5 = "source"
            r2[r4] = r5
            goto L4b
        L42:
            java.lang.String r5 = "name"
            r2[r4] = r5
            goto L4b
        L47:
            java.lang.String r5 = "kind"
            r2[r4] = r5
        L4b:
            java.lang.String r4 = "getUnsubstitutedMemberScope"
            r5 = 1
            switch(r6) {
                case 5: goto L7f;
                case 6: goto L51;
                case 7: goto L7a;
                case 8: goto L75;
                case 9: goto L51;
                case 10: goto L70;
                case 11: goto L6b;
                case 12: goto L51;
                case 13: goto L66;
                case 14: goto L51;
                case 15: goto L61;
                case 16: goto L51;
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
            java.lang.String r3 = "getStaticScope"
            r2[r5] = r3
            goto L83
        L5e:
            r2[r5] = r4
            goto L83
        L61:
            java.lang.String r3 = "getDeclaredTypeParameters"
            r2[r5] = r3
            goto L83
        L66:
            java.lang.String r3 = "getConstructors"
            r2[r5] = r3
            goto L83
        L6b:
            java.lang.String r3 = "getTypeConstructor"
            r2[r5] = r3
            goto L83
        L70:
            java.lang.String r3 = "getVisibility"
            r2[r5] = r3
            goto L83
        L75:
            java.lang.String r3 = "getKind"
            r2[r5] = r3
            goto L83
        L7a:
            java.lang.String r3 = "getModality"
            r2[r5] = r3
            goto L83
        L7f:
            java.lang.String r3 = "getAnnotations"
            r2[r5] = r3
        L83:
            switch(r6) {
                case 5: goto La1;
                case 6: goto L9d;
                case 7: goto La1;
                case 8: goto La1;
                case 9: goto L98;
                case 10: goto La1;
                case 11: goto La1;
                case 12: goto L93;
                case 13: goto La1;
                case 14: goto L8e;
                case 15: goto La1;
                case 16: goto L8b;
                case 17: goto La1;
                case 18: goto La1;
                case 19: goto La1;
                default: goto L86;
            }
        L86:
            java.lang.String r3 = "<init>"
            r2[r1] = r3
            goto La1
        L8b:
            r2[r1] = r4
            goto La1
        L8e:
            java.lang.String r3 = "setTypeParameterDescriptors"
            r2[r1] = r3
            goto La1
        L93:
            java.lang.String r3 = "addSupertype"
            r2[r1] = r3
            goto La1
        L98:
            java.lang.String r3 = "setVisibility"
            r2[r1] = r3
            goto La1
        L9d:
            java.lang.String r3 = "setModality"
            r2[r1] = r3
        La1:
            java.lang.String r0 = java.lang.String.format(r0, r2)
            switch(r6) {
                case 5: goto Lae;
                case 6: goto La8;
                case 7: goto Lae;
                case 8: goto Lae;
                case 9: goto La8;
                case 10: goto Lae;
                case 11: goto Lae;
                case 12: goto La8;
                case 13: goto Lae;
                case 14: goto La8;
                case 15: goto Lae;
                case 16: goto La8;
                case 17: goto Lae;
                case 18: goto Lae;
                case 19: goto Lae;
                default: goto La8;
            }
        La8:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r0)
            goto Lb3
        Lae:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r0)
        Lb3:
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
            r0 = 0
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
    public final java.util.Collection f() {
            r0 = this;
            java.util.Set r0 = java.util.Collections.EMPTY_SET
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 13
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
            Ei.f r0 = r0.f6412g
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 8
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
            r0 = this;
            Ei.q$h r0 = r0.f6414j
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 10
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
            uj.j r0 = r0.f6415k
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 11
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
            r0 = 18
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
            java.util.ArrayList r0 = r0.l
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 15
            u(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final Ei.B p() {
            r0 = this;
            Ei.B r0 = r0.f6413h
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 7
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
    public final p288nj.l t(vj.g r1) {
            r0 = this;
            r0 = 0
            if (r1 == 0) goto Le
            nj.l$b r1 = nj.l.b.f66134b
            if (r1 == 0) goto L8
            return r1
        L8:
            r1 = 17
            u(r1)
            throw r0
        Le:
            r1 = 16
            u(r1)
            throw r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = Hi.AbstractC1219s.K0(r0)
            return r0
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
