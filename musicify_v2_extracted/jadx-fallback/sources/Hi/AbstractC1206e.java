package Hi;

/* JADX INFO: renamed from: Hi.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1206e extends Hi.AbstractC1215n {
    public AbstractC1206e(p408tj.c r2, Ei.InterfaceC1078k r3, Fi.g r4, p087dj.f r5, p426uj.p0 r6, boolean r7, int r8, Ei.e0.a r9) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L23
            if (r3 == 0) goto L1e
            if (r5 == 0) goto L19
            if (r6 == 0) goto L14
            if (r9 == 0) goto Lf
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        Lf:
            r1 = 6
            I0(r1)
            throw r0
        L14:
            r1 = 4
            I0(r1)
            throw r0
        L19:
            r1 = 3
            I0(r1)
            throw r0
        L1e:
            r1 = 1
            I0(r1)
            throw r0
        L23:
            r1 = 0
            I0(r1)
            throw r0
    }

    public static /* synthetic */ void I0(int r2) {
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            switch(r2) {
                case 1: goto L25;
                case 2: goto L20;
                case 3: goto L1b;
                case 4: goto L16;
                case 5: goto L11;
                case 6: goto Lc;
                default: goto L7;
            }
        L7:
            java.lang.String r2 = "storageManager"
            r0[r1] = r2
            goto L29
        Lc:
            java.lang.String r2 = "supertypeLoopChecker"
            r0[r1] = r2
            goto L29
        L11:
            java.lang.String r2 = "source"
            r0[r1] = r2
            goto L29
        L16:
            java.lang.String r2 = "variance"
            r0[r1] = r2
            goto L29
        L1b:
            java.lang.String r2 = "name"
            r0[r1] = r2
            goto L29
        L20:
            java.lang.String r2 = "annotations"
            r0[r1] = r2
            goto L29
        L25:
            java.lang.String r2 = "containingDeclaration"
            r0[r1] = r2
        L29:
            r2 = 1
            java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor"
            r0[r2] = r1
            r2 = 2
            java.lang.String r1 = "<init>"
            r0[r2] = r1
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r2 = java.lang.String.format(r2, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r2)
            throw r0
    }

    @Override // Hi.AbstractC1219s
    public final java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = ""
            boolean r1 = r4.f6517f
            if (r1 == 0) goto L9
            java.lang.String r1 = "reified "
            goto La
        L9:
            r1 = r0
        La:
            uj.p0 r2 = r4.B()
            uj.p0 r3 = p426uj.p0.INVARIANT
            if (r2 != r3) goto L13
            goto L28
        L13:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            uj.p0 r2 = r4.B()
            r0.append(r2)
            java.lang.String r2 = " "
            r0.append(r2)
            java.lang.String r0 = r0.toString()
        L28:
            dj.f r4 = r4.getName()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r0)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            return r4
    }
}
