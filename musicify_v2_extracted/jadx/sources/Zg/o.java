package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f28533c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28535b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
        
            if (r6 == r8) goto L29;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v3, types: [Qg.g] */
        /* JADX WARN: Type inference failed for: r7v0, types: [Qg.g, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v14 */
        /* JADX WARN: Type inference failed for: r7v15 */
        /* JADX WARN: Type inference failed for: r7v16 */
        /* JADX WARN: Type inference failed for: r7v17 */
        /* JADX WARN: Type inference failed for: r7v2 */
        /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v7 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object a(Qg.g r7, p150gi.c r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof Zg.n
                if (r0 == 0) goto L13
                r0 = r8
                Zg.n r0 = (Zg.n) r0
                int r1 = r0.f28532d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f28532d = r1
                goto L18
            L13:
                Zg.n r0 = new Zg.n
                r0.<init>(r6, r8)
            L18:
                java.lang.Object r6 = r0.f28530b
                fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r0.f28532d
                java.lang.String r2 = ""
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L40
                if (r1 == r4) goto L38
                if (r1 != r3) goto L30
                java.lang.Object r7 = r0.f28529a
                java.lang.String r7 = (java.lang.String) r7
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> L84
                goto L7c
            L30:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L38:
                java.lang.Object r7 = r0.f28529a
                Qg.g r7 = (Qg.g) r7
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> L66
                goto L57
            L40:
                p020ai.r.b(r6)
                Ve.F r6 = r7.getToken()     // Catch: java.lang.Exception -> L66
                java.lang.String r1 = "firebaseInstallations.getToken(false)"
                kotlin.jvm.internal.l.f(r6, r1)     // Catch: java.lang.Exception -> L66
                r0.f28529a = r7     // Catch: java.lang.Exception -> L66
                r0.f28532d = r4     // Catch: java.lang.Exception -> L66
                java.lang.Object r6 = Ji.e.e(r6, r0)     // Catch: java.lang.Exception -> L66
                if (r6 != r8) goto L57
                goto L7b
            L57:
                Qg.k r6 = (Qg.k) r6     // Catch: java.lang.Exception -> L66
                java.lang.String r6 = r6.a()     // Catch: java.lang.Exception -> L66
                java.lang.String r1 = "{\n          firebaseInst…).await().token\n        }"
                kotlin.jvm.internal.l.f(r6, r1)     // Catch: java.lang.Exception -> L66
                r5 = r7
                r7 = r6
                r6 = r5
                goto L68
            L66:
                r6 = r7
                r7 = r2
            L68:
                Ve.F r6 = r6.getId()     // Catch: java.lang.Exception -> L84
                java.lang.String r1 = "firebaseInstallations.id"
                kotlin.jvm.internal.l.f(r6, r1)     // Catch: java.lang.Exception -> L84
                r0.f28529a = r7     // Catch: java.lang.Exception -> L84
                r0.f28532d = r3     // Catch: java.lang.Exception -> L84
                java.lang.Object r6 = Ji.e.e(r6, r0)     // Catch: java.lang.Exception -> L84
                if (r6 != r8) goto L7c
            L7b:
                return r8
            L7c:
                java.lang.String r8 = "{\n          firebaseInst…ions.id.await()\n        }"
                kotlin.jvm.internal.l.f(r6, r8)     // Catch: java.lang.Exception -> L84
                java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Exception -> L84
                r2 = r6
            L84:
                Zg.o r6 = new Zg.o
                r6.<init>(r2, r7)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: Zg.o.a.a(Qg.g, gi.c):java.lang.Object");
        }
    }

    public o(String str, String str2) {
        this.f28534a = str;
        this.f28535b = str2;
    }
}
