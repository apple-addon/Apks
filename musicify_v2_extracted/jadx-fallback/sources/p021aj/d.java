package p021aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p021aj.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Yi.o f29177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Yi.n f29178b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29179a = null;

        static {
                Yi.n$c$c[] r0 = Yi.n.c.EnumC0306c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Yi.n$c$c r1 = Yi.n.c.EnumC0306c.CLASS     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Yi.n$c$c r1 = Yi.n.c.EnumC0306c.PACKAGE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Yi.n$c$c r1 = Yi.n.c.EnumC0306c.LOCAL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                aj.d.a.f29179a = r0
                return
        }
    }

    public d(Yi.o r2, Yi.n r3) {
            r1 = this;
            java.lang.String r0 = "strings"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "qualifiedNames"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f29177a = r2
            r1.f29178b = r3
            return
    }

    @Override // p021aj.c
    public final boolean a(int r1) {
            r0 = this;
            ai.u r0 = r0.d(r1)
            C r0 = r0.f29121c
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // p021aj.c
    public final java.lang.String b(int r8) {
            r7 = this;
            ai.u r7 = r7.d(r8)
            A r8 = r7.f29119a
            java.util.List r8 = (java.util.List) r8
            B r7 = r7.f29120b
            java.util.List r7 = (java.util.List) r7
            r0 = r7
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r3 = 0
            r4 = 0
            java.lang.String r1 = "."
            r2 = 0
            r5 = 62
            java.lang.String r7 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L21
            return r7
        L21:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = r8
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r4 = 0
            r5 = 0
            java.lang.String r2 = "/"
            r3 = 0
            r6 = 62
            java.lang.String r8 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            r0.append(r8)
            r8 = 47
            r0.append(r8)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            return r7
    }

    @Override // p021aj.c
    public final java.lang.String c(int r1) {
            r0 = this;
            Yi.o r0 = r0.f29177a
            ej.n r0 = r0.f27282b
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }

    public final p020ai.u<java.util.List<java.lang.String>, java.util.List<java.lang.String>, java.lang.Boolean> d(int r8) {
            r7 = this;
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            r2 = 0
        Lb:
            r3 = -1
            if (r8 == r3) goto L4f
            Yi.n r3 = r7.f29178b
            java.util.List<Yi.n$c> r3 = r3.f27261b
            java.lang.Object r8 = r3.get(r8)
            Yi.n$c r8 = (Yi.n.c) r8
            int r3 = r8.f27271d
            Yi.o r4 = r7.f29177a
            ej.n r4 = r4.f27282b
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            Yi.n$c$c r4 = r8.f27272e
            kotlin.jvm.internal.l.d(r4)
            int[] r5 = aj.d.a.f29179a
            int r4 = r4.ordinal()
            r4 = r5[r4]
            r5 = 1
            if (r4 == r5) goto L49
            r6 = 2
            if (r4 == r6) goto L45
            r2 = 3
            if (r4 != r2) goto L3f
            r1.addFirst(r3)
            r2 = r5
            goto L4c
        L3f:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        L45:
            r0.addFirst(r3)
            goto L4c
        L49:
            r1.addFirst(r3)
        L4c:
            int r8 = r8.f27270c
            goto Lb
        L4f:
            ai.u r7 = new ai.u
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r2)
            r7.<init>(r0, r1, r8)
            return r7
    }
}
