package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q0 implements p024b0.R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p312p1.InterfaceC5645a1 f34346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p024b0.S0 f34347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T0.InterfaceC2347o f34348c;

    public Q0(p312p1.InterfaceC5645a1 r1) {
            r0 = this;
            r0.<init>()
            r0.f34346a = r1
            return
    }

    public final p024b0.S0 a() {
            r0 = this;
            b0.S0 r0 = r0.f34347b
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "keyboardActions"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final boolean b(int r8) {
            r7 = this;
            r0 = 0
            r1 = 5
            r2 = 6
            r3 = 2
            r4 = 1
            r5 = 7
            if (r8 != r5) goto Lf
            b0.S0 r6 = r7.a()
            oi.l<b0.R0, kotlin.Unit> r6 = r6.f34356a
            goto L42
        Lf:
            if (r8 != r3) goto L18
            b0.S0 r6 = r7.a()
            oi.l<b0.R0, kotlin.Unit> r6 = r6.f34357b
            goto L42
        L18:
            if (r8 != r2) goto L21
            b0.S0 r6 = r7.a()
            oi.l<b0.R0, kotlin.Unit> r6 = r6.f34358c
            goto L42
        L21:
            if (r8 != r1) goto L28
            r7.a()
        L26:
            r6 = r0
            goto L42
        L28:
            r6 = 3
            if (r8 != r6) goto L32
            b0.S0 r6 = r7.a()
            oi.l<b0.R0, kotlin.Unit> r6 = r6.f34359d
            goto L42
        L32:
            r6 = 4
            if (r8 != r6) goto L3c
            b0.S0 r6 = r7.a()
            oi.l<b0.R0, kotlin.Unit> r6 = r6.f34360e
            goto L42
        L3c:
            if (r8 != r4) goto L3f
            goto L41
        L3f:
            if (r8 != 0) goto L72
        L41:
            goto L26
        L42:
            if (r6 == 0) goto L48
            r6.invoke(r7)
            return r4
        L48:
            java.lang.String r6 = "focusManager"
            if (r8 != r2) goto L58
            T0.o r7 = r7.f34348c
            if (r7 == 0) goto L54
            r7.d(r4)
            return r4
        L54:
            kotlin.jvm.internal.l.m(r6)
            throw r0
        L58:
            if (r8 != r1) goto L66
            T0.o r7 = r7.f34348c
            if (r7 == 0) goto L62
            r7.d(r3)
            return r4
        L62:
            kotlin.jvm.internal.l.m(r6)
            throw r0
        L66:
            if (r8 != r5) goto L70
            p1.a1 r7 = r7.f34346a
            if (r7 == 0) goto L70
            r7.b()
            return r4
        L70:
            r7 = 0
            return r7
        L72:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "invalid ImeAction"
            r7.<init>(r8)
            throw r7
    }
}
