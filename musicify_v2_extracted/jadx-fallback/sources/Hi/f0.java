package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f0 extends Hi.AbstractC1220t implements Ei.o0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p426uj.AbstractC6333z f6495e;

    public f0(Ei.InterfaceC1078k r2, Fi.g r3, p087dj.f r4, p426uj.AbstractC6333z r5, Ei.b0 r6) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L1e
            if (r3 == 0) goto L19
            if (r4 == 0) goto L14
            if (r6 == 0) goto Lf
            r1.<init>(r2, r3, r4, r6)
            r1.f6495e = r5
            return
        Lf:
            r1 = 3
            I0(r1)
            throw r0
        L14:
            r1 = 2
            I0(r1)
            throw r0
        L19:
            r1 = 1
            I0(r1)
            throw r0
        L1e:
            r1 = 0
            I0(r1)
            throw r0
    }

    public static /* synthetic */ void I0(int r6) {
            switch(r6) {
                case 4: goto L6;
                case 5: goto L6;
                case 6: goto L6;
                case 7: goto L6;
                case 8: goto L6;
                case 9: goto L6;
                case 10: goto L6;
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
                default: goto Lc;
            }
        Lc:
            r2 = 3
            goto Lf
        Le:
            r2 = r1
        Lf:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl"
            r4 = 0
            switch(r6) {
                case 1: goto L29;
                case 2: goto L24;
                case 3: goto L1f;
                case 4: goto L1c;
                case 5: goto L1c;
                case 6: goto L1c;
                case 7: goto L1c;
                case 8: goto L1c;
                case 9: goto L1c;
                case 10: goto L1c;
                default: goto L17;
            }
        L17:
            java.lang.String r5 = "containingDeclaration"
            r2[r4] = r5
            goto L2d
        L1c:
            r2[r4] = r3
            goto L2d
        L1f:
            java.lang.String r5 = "source"
            r2[r4] = r5
            goto L2d
        L24:
            java.lang.String r5 = "name"
            r2[r4] = r5
            goto L2d
        L29:
            java.lang.String r5 = "annotations"
            r2[r4] = r5
        L2d:
            r4 = 1
            switch(r6) {
                case 4: goto L52;
                case 5: goto L4d;
                case 6: goto L48;
                case 7: goto L43;
                case 8: goto L3e;
                case 9: goto L39;
                case 10: goto L34;
                default: goto L31;
            }
        L31:
            r2[r4] = r3
            goto L56
        L34:
            java.lang.String r3 = "getReturnType"
            r2[r4] = r3
            goto L56
        L39:
            java.lang.String r3 = "getContextReceiverParameters"
            r2[r4] = r3
            goto L56
        L3e:
            java.lang.String r3 = "getTypeParameters"
            r2[r4] = r3
            goto L56
        L43:
            java.lang.String r3 = "getOverriddenDescriptors"
            r2[r4] = r3
            goto L56
        L48:
            java.lang.String r3 = "getValueParameters"
            r2[r4] = r3
            goto L56
        L4d:
            java.lang.String r3 = "getOriginal"
            r2[r4] = r3
            goto L56
        L52:
            java.lang.String r3 = "getType"
            r2[r4] = r3
        L56:
            switch(r6) {
                case 4: goto L5d;
                case 5: goto L5d;
                case 6: goto L5d;
                case 7: goto L5d;
                case 8: goto L5d;
                case 9: goto L5d;
                case 10: goto L5d;
                default: goto L59;
            }
        L59:
            java.lang.String r3 = "<init>"
            r2[r1] = r3
        L5d:
            java.lang.String r0 = java.lang.String.format(r0, r2)
            switch(r6) {
                case 4: goto L6a;
                case 5: goto L6a;
                case 6: goto L6a;
                case 7: goto L6a;
                case 8: goto L6a;
                case 9: goto L6a;
                case 10: goto L6a;
                default: goto L64;
            }
        L64:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r0)
            goto L6f
        L6a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r0)
        L6f:
            throw r6
    }

    public Ei.X L() {
            r0 = this;
            r0 = 0
            return r0
    }

    public Ei.X O() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1068a
    public boolean e0() {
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
            r0 = 6
            I0(r0)
            r0 = 0
            throw r0
    }

    public p426uj.AbstractC6333z getReturnType() {
            r0 = this;
            uj.z r0 = r0.getType()
            if (r0 == 0) goto L7
            return r0
        L7:
            r0 = 10
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Ei.m0
    public final p426uj.AbstractC6333z getType() {
            r0 = this;
            uj.z r0 = r0.f6495e
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 4
            I0(r0)
            r0 = 0
            throw r0
    }

    public java.util.List<Ei.g0> getTypeParameters() {
            r0 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 8
            I0(r0)
            r0 = 0
            throw r0
    }
}
