package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends Hi.S implements Ei.W {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Ei.W f6461H;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Ei.n0 f6462y;

    public V(Ei.U r13, Fi.g r14, Ei.B r15, Ei.r r16, boolean r17, boolean r18, boolean r19, Ei.InterfaceC1069b.a r20, Ei.W r21, Ei.b0 r22) {
            r12 = this;
            r0 = 0
            if (r14 == 0) goto L56
            if (r15 == 0) goto L51
            if (r16 == 0) goto L4c
            if (r20 == 0) goto L47
            if (r22 == 0) goto L42
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "<set-"
            r0.<init>(r1)
            dj.f r1 = r13.getName()
            r0.append(r1)
            java.lang.String r1 = ">"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            dj.f r6 = p087dj.f.q(r0)
            r1 = r12
            r4 = r13
            r5 = r14
            r2 = r15
            r3 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r11 = r22
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r21 == 0) goto L3e
            r13 = r21
            goto L3f
        L3e:
            r13 = r12
        L3f:
            r12.f6461H = r13
            return
        L42:
            r12 = 5
            I0(r12)
            throw r0
        L47:
            r12 = 4
            I0(r12)
            throw r0
        L4c:
            r12 = 3
            I0(r12)
            throw r0
        L51:
            r12 = 2
            I0(r12)
            throw r0
        L56:
            r12 = 1
            I0(r12)
            throw r0
    }

    public static /* synthetic */ void I0(int r6) {
            switch(r6) {
                case 10: goto L6;
                case 11: goto L6;
                case 12: goto L6;
                case 13: goto L6;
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
                case 10: goto Le;
                case 11: goto Le;
                case 12: goto Le;
                case 13: goto Le;
                default: goto Lc;
            }
        Lc:
            r2 = 3
            goto Lf
        Le:
            r2 = r1
        Lf:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl"
            r4 = 0
            switch(r6) {
                case 1: goto L42;
                case 2: goto L3d;
                case 3: goto L38;
                case 4: goto L33;
                case 5: goto L2e;
                case 6: goto L29;
                case 7: goto L24;
                case 8: goto L1f;
                case 9: goto L42;
                case 10: goto L1c;
                case 11: goto L1c;
                case 12: goto L1c;
                case 13: goto L1c;
                default: goto L17;
            }
        L17:
            java.lang.String r5 = "correspondingProperty"
            r2[r4] = r5
            goto L46
        L1c:
            r2[r4] = r3
            goto L46
        L1f:
            java.lang.String r5 = "type"
            r2[r4] = r5
            goto L46
        L24:
            java.lang.String r5 = "setterDescriptor"
            r2[r4] = r5
            goto L46
        L29:
            java.lang.String r5 = "parameter"
            r2[r4] = r5
            goto L46
        L2e:
            java.lang.String r5 = "source"
            r2[r4] = r5
            goto L46
        L33:
            java.lang.String r5 = "kind"
            r2[r4] = r5
            goto L46
        L38:
            java.lang.String r5 = "visibility"
            r2[r4] = r5
            goto L46
        L3d:
            java.lang.String r5 = "modality"
            r2[r4] = r5
            goto L46
        L42:
            java.lang.String r5 = "annotations"
            r2[r4] = r5
        L46:
            r4 = 1
            switch(r6) {
                case 10: goto L5c;
                case 11: goto L57;
                case 12: goto L52;
                case 13: goto L4d;
                default: goto L4a;
            }
        L4a:
            r2[r4] = r3
            goto L60
        L4d:
            java.lang.String r3 = "getOriginal"
            r2[r4] = r3
            goto L60
        L52:
            java.lang.String r3 = "getReturnType"
            r2[r4] = r3
            goto L60
        L57:
            java.lang.String r3 = "getValueParameters"
            r2[r4] = r3
            goto L60
        L5c:
            java.lang.String r3 = "getOverriddenDescriptors"
            r2[r4] = r3
        L60:
            switch(r6) {
                case 6: goto L6d;
                case 7: goto L68;
                case 8: goto L68;
                case 9: goto L68;
                case 10: goto L71;
                case 11: goto L71;
                case 12: goto L71;
                case 13: goto L71;
                default: goto L63;
            }
        L63:
            java.lang.String r3 = "<init>"
            r2[r1] = r3
            goto L71
        L68:
            java.lang.String r3 = "createSetterParameter"
            r2[r1] = r3
            goto L71
        L6d:
            java.lang.String r3 = "initialize"
            r2[r1] = r3
        L71:
            java.lang.String r0 = java.lang.String.format(r0, r2)
            switch(r6) {
                case 10: goto L7e;
                case 11: goto L7e;
                case 12: goto L7e;
                case 13: goto L7e;
                default: goto L78;
            }
        L78:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r0)
            goto L83
        L7e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r0)
        L83:
            throw r6
    }

    public static Hi.e0 O0(Hi.V r13, p426uj.AbstractC6333z r14, Fi.g r15) {
            r0 = 0
            if (r14 == 0) goto L1e
            if (r15 == 0) goto L18
            Hi.e0 r1 = new Hi.e0
            dj.f r6 = p087dj.h.f56915g
            Ei.b0$a r12 = Ei.b0.f3431a
            r10 = 0
            r11 = 0
            r3 = 0
            r4 = 0
            r8 = 0
            r9 = 0
            r2 = r13
            r7 = r14
            r5 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r1
        L18:
            r13 = 9
            I0(r13)
            throw r0
        L1e:
            r13 = 8
            I0(r13)
            throw r0
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(Ei.InterfaceC1080m<R, D> r1, D r2) {
            r0 = this;
            java.lang.Object r0 = r1.o(r0, r2)
            return r0
    }

    @Override // Hi.S, Hi.AbstractC1220t
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1081n L0() {
            r0 = this;
            Ei.W r0 = r0.P0()
            return r0
    }

    @Override // Hi.S
    public final /* bridge */ /* synthetic */ Ei.T M0() {
            r0 = this;
            Ei.W r0 = r0.P0()
            return r0
    }

    public final Ei.W P0() {
            r0 = this;
            Ei.W r0 = r0.f6461H
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 13
            I0(r0)
            r0 = 0
            throw r0
    }

    @Override // Hi.S, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1068a a() {
            r0 = this;
            Ei.W r0 = r0.P0()
            return r0
    }

    @Override // Hi.S, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1069b a() {
            r0 = this;
            Ei.W r0 = r0.P0()
            return r0
    }

    @Override // Hi.S, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1078k a() {
            r0 = this;
            Ei.W r0 = r0.P0()
            return r0
    }

    @Override // Hi.S, Hi.AbstractC1220t, Hi.AbstractC1219s, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1088v a() {
            r0 = this;
            Ei.W r0 = r0.P0()
            return r0
    }

    @Override // Ei.InterfaceC1068a
    public final java.util.List<Ei.n0> g() {
            r0 = this;
            Ei.n0 r0 = r0.f6462y
            if (r0 == 0) goto L12
            java.util.List r0 = java.util.Collections.singletonList(r0)
            if (r0 == 0) goto Lb
            return r0
        Lb:
            r0 = 11
            I0(r0)
            r0 = 0
            throw r0
        L12:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // Ei.InterfaceC1068a
    public final p426uj.AbstractC6333z getReturnType() {
            r0 = this;
            Bi.m r0 = p232kj.d.e(r0)
            uj.H r0 = r0.x()
            return r0
    }

    @Override // Ei.InterfaceC1069b, Ei.InterfaceC1068a
    public final java.util.Collection<? extends Ei.W> k() {
            r1 = this;
            r0 = 0
            java.util.ArrayList r1 = r1.N0(r0)
            return r1
    }
}
