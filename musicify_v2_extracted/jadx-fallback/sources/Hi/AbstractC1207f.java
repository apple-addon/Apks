package Hi;

/* JADX INFO: renamed from: Hi.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1207f extends Hi.AbstractC1219s implements Ei.X {
    public static /* synthetic */ void I0(int r6) {
            switch(r6) {
                case 4: goto L6;
                case 5: goto L6;
                case 6: goto L6;
                case 7: goto L6;
                case 8: goto L6;
                case 9: goto L6;
                case 10: goto L6;
                case 11: goto L6;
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
                case 4: goto Le;
                case 5: goto Le;
                case 6: goto Le;
                case 7: goto Le;
                case 8: goto Le;
                case 9: goto Le;
                case 10: goto Le;
                case 11: goto Le;
                default: goto Lc;
            }
        Lc:
            r2 = 3
            goto Lf
        Le:
            r2 = r1
        Lf:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor"
            r4 = 0
            switch(r6) {
                case 2: goto L24;
                case 3: goto L1f;
                case 4: goto L1c;
                case 5: goto L1c;
                case 6: goto L1c;
                case 7: goto L1c;
                case 8: goto L1c;
                case 9: goto L1c;
                case 10: goto L1c;
                case 11: goto L1c;
                default: goto L17;
            }
        L17:
            java.lang.String r5 = "annotations"
            r2[r4] = r5
            goto L28
        L1c:
            r2[r4] = r3
            goto L28
        L1f:
            java.lang.String r5 = "substitutor"
            r2[r4] = r5
            goto L28
        L24:
            java.lang.String r5 = "name"
            r2[r4] = r5
        L28:
            r4 = 1
            switch(r6) {
                case 4: goto L52;
                case 5: goto L4d;
                case 6: goto L48;
                case 7: goto L43;
                case 8: goto L3e;
                case 9: goto L39;
                case 10: goto L34;
                case 11: goto L2f;
                default: goto L2c;
            }
        L2c:
            r2[r4] = r3
            goto L56
        L2f:
            java.lang.String r3 = "getSource"
            r2[r4] = r3
            goto L56
        L34:
            java.lang.String r3 = "getOriginal"
            r2[r4] = r3
            goto L56
        L39:
            java.lang.String r3 = "getVisibility"
            r2[r4] = r3
            goto L56
        L3e:
            java.lang.String r3 = "getOverriddenDescriptors"
            r2[r4] = r3
            goto L56
        L43:
            java.lang.String r3 = "getValueParameters"
            r2[r4] = r3
            goto L56
        L48:
            java.lang.String r3 = "getType"
            r2[r4] = r3
            goto L56
        L4d:
            java.lang.String r3 = "getTypeParameters"
            r2[r4] = r3
            goto L56
        L52:
            java.lang.String r3 = "getContextReceiverParameters"
            r2[r4] = r3
        L56:
            switch(r6) {
                case 3: goto L5e;
                case 4: goto L62;
                case 5: goto L62;
                case 6: goto L62;
                case 7: goto L62;
                case 8: goto L62;
                case 9: goto L62;
                case 10: goto L62;
                case 11: goto L62;
                default: goto L59;
            }
        L59:
            java.lang.String r3 = "<init>"
            r2[r1] = r3
            goto L62
        L5e:
            java.lang.String r3 = "substitute"
            r2[r1] = r3
        L62:
            java.lang.String r0 = java.lang.String.format(r0, r2)
            switch(r6) {
                case 4: goto L6f;
                case 5: goto L6f;
                case 6: goto L6f;
                case 7: goto L6f;
                case 8: goto L6f;
                case 9: goto L6f;
                case 10: goto L6f;
                case 11: goto L6f;
                default: goto L69;
            }
        L69:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r0)
            goto L74
        L6f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r0)
        L74:
            throw r6
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(Ei.InterfaceC1080m<R, D> r1, D r2) {
            r0 = this;
            java.lang.Object r0 = r1.h(r0, r2)
            return r0
    }

    @Override // Ei.InterfaceC1068a
    public final Ei.X L() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1068a
    public final Ei.X O() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final Ei.InterfaceC1068a a() {
            r0 = this;
            return r0
    }

    @Override // Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final Ei.InterfaceC1078k a() {
            r0 = this;
            return r0
    }

    @Override // Ei.d0
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1079l b(p426uj.k0 r1) {
            r0 = this;
            Hi.f r0 = r0.b(r1)
            return r0
    }

    @Override // Ei.X, Ei.d0
    public final Hi.AbstractC1207f b(p426uj.k0 r5) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L46
            uj.g0 r1 = r5.f77062a
            boolean r1 = r1.e()
            if (r1 == 0) goto Lc
            goto L32
        Lc:
            Ei.k r1 = r4.d()
            boolean r1 = r1 instanceof Ei.InterfaceC1072e
            if (r1 == 0) goto L1f
            uj.z r1 = r4.getType()
            uj.p0 r2 = p426uj.p0.OUT_VARIANCE
            uj.z r5 = r5.j(r1, r2)
            goto L29
        L1f:
            uj.z r1 = r4.getType()
            uj.p0 r2 = p426uj.p0.INVARIANT
            uj.z r5 = r5.j(r1, r2)
        L29:
            if (r5 != 0) goto L2c
            return r0
        L2c:
            uj.z r1 = r4.getType()
            if (r5 != r1) goto L33
        L32:
            return r4
        L33:
            Hi.W r1 = new Hi.W
            Ei.k r2 = r4.d()
            oj.i r3 = new oj.i
            r3.<init>(r5, r0)
            Fi.g r4 = r4.getAnnotations()
            r1.<init>(r2, r3, r4)
            return r1
        L46:
            r4 = 3
            I0(r4)
            throw r0
    }

    @Override // Ei.InterfaceC1068a
    public final boolean e0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1068a
    public final java.util.List<Ei.n0> g() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 7
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1068a
    public final p426uj.AbstractC6333z getReturnType() {
            r0 = this;
            uj.z r0 = r0.getType()
            return r0
    }

    @Override // Ei.m0
    public final p426uj.AbstractC6333z getType() {
            r0 = this;
            oj.f r0 = r0.getValue()
            uj.z r0 = r0.getType()
            if (r0 == 0) goto Lb
            return r0
        Lb:
            r0 = 6
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1068a
    public final java.util.List<Ei.g0> getTypeParameters() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 5
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
            r0 = this;
            Ei.q$i r0 = Ei.C1084q.f3457f
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 9
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.InterfaceC1081n
    public final Ei.b0 h() {
            r0 = this;
            Ei.b0$a r0 = Ei.b0.f3431a
            return r0
    }

    @Override // Ei.InterfaceC1068a
    public final java.util.Collection<? extends Ei.InterfaceC1068a> k() {
            r0 = this;
            java.util.Set r0 = java.util.Collections.EMPTY_SET
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 8
            I0(r0)
            r0 = 0
            throw r0
    }
}
