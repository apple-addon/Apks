package N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends java.lang.RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N0.a f12654a;

    public k(N0.a r9) {
            r8 = this;
            r8.<init>()
            r8.f12654a = r9
            boolean r0 = r9.a()
            if (r0 != 0) goto L40
            java.util.ArrayList r9 = G.b.i(r9)
            int r0 = r9.size()
            java.lang.StackTraceElement[] r1 = new java.lang.StackTraceElement[r0]
            r2 = 0
        L16:
            if (r2 >= r0) goto L3d
            java.lang.Object r3 = r9.get(r2)
            N0.d r3 = (N0.d) r3
            java.lang.StackTraceElement r4 = new java.lang.StackTraceElement
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "m$"
            r5.<init>(r6)
            int r3 = r3.f12645a
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.lang.String r5 = "SourceFile"
            java.lang.String r6 = "$$compose"
            r7 = 1
            r4.<init>(r6, r3, r5, r7)
            r1[r2] = r4
            int r2 = r2 + 1
            goto L16
        L3d:
            r8.setStackTrace(r1)
        L40:
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.Throwable fillInStackTrace() {
            r1 = this;
            r0 = 0
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]
            r1.setStackTrace(r0)
            return r1
    }

    @Override // java.lang.Throwable
    public final java.lang.String getMessage() {
            r7 = this;
            N0.a r7 = r7.f12654a
            boolean r0 = r7.a()
            if (r0 == 0) goto L83
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Composition stack when thrown:\n"
            r0.<init>(r1)
            boolean r1 = r7.a()
            java.lang.String r2 = "toString(...)"
            r3 = 0
            if (r1 == 0) goto L59
            ci.b r1 = Bd.c.i()
            java.lang.Object r7 = r7.f12643a
            bi.J r7 = p042bi.s.F(r7)
            int r4 = r7.d()
            r5 = r3
        L27:
            if (r5 >= r4) goto L35
            java.lang.Object r6 = r7.get(r5)
            N0.d r6 = (N0.d) r6
            r6.getClass()
            int r5 = r5 + 1
            goto L27
        L35:
            ci.b r7 = Bd.c.d(r1)
            bi.J r7 = p042bi.s.F(r7)
            int r1 = r7.d()
        L41:
            if (r3 >= r1) goto L7b
            java.lang.Object r4 = r7.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r5 = "\tat "
            r0.append(r5)
            r0.append(r4)
            r4 = 10
            r0.append(r4)
            int r3 = r3 + 1
            goto L41
        L59:
            java.util.ArrayList r7 = G.b.i(r7)
            int r1 = r7.size()
        L61:
            if (r3 >= r1) goto L7b
            java.lang.Object r4 = r7.get(r3)
            N0.d r4 = (N0.d) r4
            java.lang.String r5 = "\tat $$compose.m$"
            r0.append(r5)
            int r4 = r4.f12645a
            r0.append(r4)
            java.lang.String r4 = "(SourceFile:1)\n"
            r0.append(r4)
            int r3 = r3 + 1
            goto L61
        L7b:
            java.lang.String r7 = r0.toString()
            kotlin.jvm.internal.l.f(r7, r2)
            return r7
        L83:
            java.lang.String r7 = "Composition stack when thrown:"
            return r7
    }
}
