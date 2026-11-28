package Hi;

/* JADX INFO: renamed from: Hi.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1219s extends Ck.b0 implements Ei.InterfaceC1078k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p087dj.f f6534b;

    public AbstractC1219s(Fi.g r2, p087dj.f r3) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L10
            if (r3 == 0) goto Lb
            r1.<init>(r2)
            r1.f6534b = r3
            return
        Lb:
            r1 = 1
            I0(r1)
            throw r0
        L10:
            r1 = 0
            I0(r1)
            throw r0
    }

    public static /* synthetic */ void I0(int r9) {
            r0 = 6
            r1 = 5
            r2 = 3
            r3 = 2
            if (r9 == r3) goto Lf
            if (r9 == r2) goto Lf
            if (r9 == r1) goto Lf
            if (r9 == r0) goto Lf
            java.lang.String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L11
        Lf:
            java.lang.String r4 = "@NotNull method %s.%s must not return null"
        L11:
            if (r9 == r3) goto L1b
            if (r9 == r2) goto L1b
            if (r9 == r1) goto L1b
            if (r9 == r0) goto L1b
            r5 = r2
            goto L1c
        L1b:
            r5 = r3
        L1c:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl"
            r7 = 0
            switch(r9) {
                case 1: goto L31;
                case 2: goto L2e;
                case 3: goto L2e;
                case 4: goto L29;
                case 5: goto L2e;
                case 6: goto L2e;
                default: goto L24;
            }
        L24:
            java.lang.String r8 = "annotations"
            r5[r7] = r8
            goto L35
        L29:
            java.lang.String r8 = "descriptor"
            r5[r7] = r8
            goto L35
        L2e:
            r5[r7] = r6
            goto L35
        L31:
            java.lang.String r8 = "name"
            r5[r7] = r8
        L35:
            java.lang.String r7 = "toString"
            r8 = 1
            if (r9 == r3) goto L4b
            if (r9 == r2) goto L46
            if (r9 == r1) goto L43
            if (r9 == r0) goto L43
            r5[r8] = r6
            goto L4f
        L43:
            r5[r8] = r7
            goto L4f
        L46:
            java.lang.String r6 = "getOriginal"
            r5[r8] = r6
            goto L4f
        L4b:
            java.lang.String r6 = "getName"
            r5[r8] = r6
        L4f:
            if (r9 == r3) goto L61
            if (r9 == r2) goto L61
            r6 = 4
            if (r9 == r6) goto L5f
            if (r9 == r1) goto L61
            if (r9 == r0) goto L61
            java.lang.String r6 = "<init>"
            r5[r3] = r6
            goto L61
        L5f:
            r5[r3] = r7
        L61:
            java.lang.String r4 = java.lang.String.format(r4, r5)
            if (r9 == r3) goto L73
            if (r9 == r2) goto L73
            if (r9 == r1) goto L73
            if (r9 == r0) goto L73
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r4)
            goto L78
        L73:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r4)
        L78:
            throw r9
    }

    public static java.lang.String K0(Ei.InterfaceC1078k r3) {
            r0 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L40
            r1.<init>()     // Catch: java.lang.Throwable -> L40
            fj.q r2 = p130fj.n.f58191c     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = r2.w(r3)     // Catch: java.lang.Throwable -> L40
            r1.append(r2)     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = "["
            r1.append(r2)     // Catch: java.lang.Throwable -> L40
            java.lang.Class r2 = r3.getClass()     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = r2.getSimpleName()     // Catch: java.lang.Throwable -> L40
            r1.append(r2)     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = "@"
            r1.append(r2)     // Catch: java.lang.Throwable -> L40
            int r2 = java.lang.System.identityHashCode(r3)     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = java.lang.Integer.toHexString(r2)     // Catch: java.lang.Throwable -> L40
            r1.append(r2)     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = "]"
            r1.append(r2)     // Catch: java.lang.Throwable -> L40
            java.lang.String r3 = r1.toString()     // Catch: java.lang.Throwable -> L40
            if (r3 == 0) goto L3b
            return r3
        L3b:
            r3 = 5
            I0(r3)
            throw r0
        L40:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Class r2 = r3.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r1.append(r2)
            java.lang.String r2 = " "
            r1.append(r2)
            dj.f r3 = r3.getName()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            if (r3 == 0) goto L63
            return r3
        L63:
            r3 = 6
            I0(r3)
            throw r0
    }

    public Ei.InterfaceC1078k a() {
            r0 = this;
            return r0
    }

    @Override // Ei.InterfaceC1078k
    public final p087dj.f getName() {
            r0 = this;
            dj.f r0 = r0.f6534b
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 2
            I0(r0)
            r0 = 0
            throw r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = K0(r0)
            return r0
    }
}
