package D0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2491a;

    public /* synthetic */ n(int r1) {
            r0 = this;
            r0.f2491a = r1
            r0.<init>()
            return
    }

    public static final java.lang.String b(java.lang.reflect.Method r8) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r8.getName()
            r0.append(r1)
            java.lang.Class[] r2 = r8.getParameterTypes()
            java.lang.String r1 = "getParameterTypes(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            yi.o0 r6 = p503yi.o0.f85774a
            java.lang.String r5 = ")"
            r7 = 24
            java.lang.String r3 = ""
            java.lang.String r4 = "("
            java.lang.String r1 = p042bi.n.b0(r2, r3, r4, r5, r6, r7)
            r0.append(r1)
            java.lang.Class r8 = r8.getReturnType()
            java.lang.String r1 = "getReturnType(...)"
            kotlin.jvm.internal.l.f(r8, r1)
            java.lang.String r8 = Ki.C1633f.b(r8)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            return r8
    }

    public static java.lang.String c(com.google.crypto.tink.shaded.protobuf.AbstractC4857h r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5.size()
            r0.<init>(r1)
            r1 = 0
        La:
            int r2 = r5.size()
            if (r1 >= r2) goto L8f
            byte r2 = r5.d(r1)
            r3 = 34
            if (r2 == r3) goto L86
            r3 = 39
            if (r2 == r3) goto L80
            r3 = 92
            if (r2 == r3) goto L7a
            switch(r2) {
                case 7: goto L74;
                case 8: goto L6e;
                case 9: goto L68;
                case 10: goto L62;
                case 11: goto L5c;
                case 12: goto L56;
                case 13: goto L50;
                default: goto L23;
            }
        L23:
            r4 = 32
            if (r2 < r4) goto L30
            r4 = 126(0x7e, float:1.77E-43)
            if (r2 > r4) goto L30
            char r2 = (char) r2
            r0.append(r2)
            goto L8b
        L30:
            r0.append(r3)
            int r3 = r2 >>> 6
            r3 = r3 & 3
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            int r3 = r2 >>> 3
            r3 = r3 & 7
            int r3 = r3 + 48
            char r3 = (char) r3
            r0.append(r3)
            r2 = r2 & 7
            int r2 = r2 + 48
            char r2 = (char) r2
            r0.append(r2)
            goto L8b
        L50:
            java.lang.String r2 = "\\r"
            r0.append(r2)
            goto L8b
        L56:
            java.lang.String r2 = "\\f"
            r0.append(r2)
            goto L8b
        L5c:
            java.lang.String r2 = "\\v"
            r0.append(r2)
            goto L8b
        L62:
            java.lang.String r2 = "\\n"
            r0.append(r2)
            goto L8b
        L68:
            java.lang.String r2 = "\\t"
            r0.append(r2)
            goto L8b
        L6e:
            java.lang.String r2 = "\\b"
            r0.append(r2)
            goto L8b
        L74:
            java.lang.String r2 = "\\a"
            r0.append(r2)
            goto L8b
        L7a:
            java.lang.String r2 = "\\\\"
            r0.append(r2)
            goto L8b
        L80:
            java.lang.String r2 = "\\'"
            r0.append(r2)
            goto L8b
        L86:
            java.lang.String r2 = "\\\""
            r0.append(r2)
        L8b:
            int r1 = r1 + 1
            goto La
        L8f:
            java.lang.String r5 = r0.toString()
            return r5
    }

    public static final p044bk.b d(fk.AbstractC4957b r1, ek.a r2, java.lang.String r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            bk.b r2 = r1.a(r2, r3)
            if (r2 == 0) goto Lc
            return r2
        Lc:
            vi.d r1 = r1.c()
            com.google.android.gms.internal.measurement.C4609h0.i(r3, r1)
            r1 = 0
            throw r1
    }

    public static final p044bk.j e(fk.AbstractC4957b r1, ek.d r2, java.lang.Object r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            bk.j r2 = r1.b(r2, r3)
            if (r2 != 0) goto L37
            java.lang.Class r2 = r3.getClass()
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            vi.d r2 = r3.b(r2)
            vi.d r1 = r1.c()
            java.lang.String r3 = "baseClass"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = r2.i()
            if (r3 != 0) goto L32
            java.lang.String r3 = java.lang.String.valueOf(r2)
        L32:
            com.google.android.gms.internal.measurement.C4609h0.i(r3, r1)
            r1 = 0
            throw r1
        L37:
            return r2
    }

    public static final long f(p295o5.a r2) {
            int r0 = g(r2)
            if (r0 != 0) goto L9
            r0 = -1
            return r0
        L9:
            java.lang.String r0 = "SELECT last_insert_rowid()"
            o5.c r2 = r2.J0(r0)
            r2.H0()     // Catch: java.lang.Throwable -> L1b
            r0 = 0
            long r0 = r2.n0(r0)     // Catch: java.lang.Throwable -> L1b
            r2.close()
            return r0
        L1b:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L1d
        L1d:
            r1 = move-exception
            N5.b0.b(r2, r0)
            throw r1
    }

    public static final int g(p295o5.a r2) {
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "SELECT changes()"
            o5.c r2 = r2.J0(r0)
            r2.H0()     // Catch: java.lang.Throwable -> L18
            r0 = 0
            long r0 = r2.n0(r0)     // Catch: java.lang.Throwable -> L18
            int r0 = (int) r0
            r2.close()
            return r0
        L18:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L1a
        L1a:
            r1 = move-exception
            N5.b0.b(r2, r0)
            throw r1
    }

    public static final int h(int r0, int r1) {
            int r0 = r0 >> r1
            r0 = r0 & 31
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r0 = this;
            int r0 = r0.f2491a
            switch(r0) {
                case 2: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r0 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.L4 r0 = (com.google.android.gms.internal.measurement.L4) r0
            boolean r0 = r0.d0()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L16:
            com.google.android.gms.internal.measurement.I4 r0 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r0 = r0.get()
            com.google.android.gms.internal.measurement.L4 r0 = (com.google.android.gms.internal.measurement.L4) r0
            java.lang.String r0 = r0.F()
            return r0
    }
}
