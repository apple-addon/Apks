package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class M<T> implements K2.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.File f9934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K2.d0<T> f9935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f9936c;

    public M(java.io.File r2, K2.d0<T> r3) {
            r1 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f9934a = r2
            r1.f9935b = r3
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r3 = 0
            r2.<init>(r3)
            r1.f9936c = r2
            return
    }

    public static java.lang.Object f(K2.M r7, p150gi.c r8) {
            boolean r0 = r8 instanceof K2.L
            if (r0 == 0) goto L13
            r0 = r8
            K2.L r0 = (K2.L) r0
            int r1 = r0.f9933e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9933e = r1
            goto L18
        L13:
            K2.L r0 = new K2.L
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f9931c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9933e
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L47
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r7 = r0.f9929a
            java.io.Closeable r7 = (java.io.Closeable) r7
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L30
            goto La0
        L30:
            r8 = move-exception
            goto Laa
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            java.io.FileInputStream r7 = r0.f9930b
            java.lang.Object r2 = r0.f9929a
            K2.M r2 = (K2.M) r2
            p020ai.r.b(r8)     // Catch: java.lang.Throwable -> L45
            goto L6c
        L45:
            r8 = move-exception
            goto L79
        L47:
            p020ai.r.b(r8)
            java.util.concurrent.atomic.AtomicBoolean r8 = r7.f9936c
            boolean r8 = r8.get()
            if (r8 != 0) goto Lb5
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L7f
            java.io.File r2 = r7.f9934a     // Catch: java.io.FileNotFoundException -> L7f
            r8.<init>(r2)     // Catch: java.io.FileNotFoundException -> L7f
            K2.d0<T> r2 = r7.f9935b     // Catch: java.lang.Throwable -> L77
            r0.f9929a = r7     // Catch: java.lang.Throwable -> L77
            r0.f9930b = r8     // Catch: java.lang.Throwable -> L77
            r0.f9933e = r4     // Catch: java.lang.Throwable -> L77
            java.lang.Object r2 = r2.c(r8)     // Catch: java.lang.Throwable -> L77
            if (r2 != r1) goto L68
            goto L9c
        L68:
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
        L6c:
            Bd.c.g(r7, r5)     // Catch: java.io.FileNotFoundException -> L70
            return r8
        L70:
            r7 = r2
            goto L7f
        L72:
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
            goto L79
        L77:
            r2 = move-exception
            goto L72
        L79:
            throw r8     // Catch: java.lang.Throwable -> L7a
        L7a:
            r4 = move-exception
            Bd.c.g(r7, r8)     // Catch: java.io.FileNotFoundException -> L70
            throw r4     // Catch: java.io.FileNotFoundException -> L70
        L7f:
            java.io.File r8 = r7.f9934a
            boolean r8 = r8.exists()
            K2.d0<T> r2 = r7.f9935b
            if (r8 == 0) goto Lb0
            java.io.FileInputStream r8 = new java.io.FileInputStream
            java.io.File r7 = r7.f9934a
            r8.<init>(r7)
            r0.f9929a = r8     // Catch: java.lang.Throwable -> La8
            r0.f9930b = r5     // Catch: java.lang.Throwable -> La8
            r0.f9933e = r3     // Catch: java.lang.Throwable -> La8
            java.lang.Object r7 = r2.c(r8)     // Catch: java.lang.Throwable -> La8
            if (r7 != r1) goto L9d
        L9c:
            return r1
        L9d:
            r6 = r8
            r8 = r7
            r7 = r6
        La0:
            Bd.c.g(r7, r5)
            return r8
        La4:
            r6 = r8
            r8 = r7
            r7 = r6
            goto Laa
        La8:
            r7 = move-exception
            goto La4
        Laa:
            throw r8     // Catch: java.lang.Throwable -> Lab
        Lab:
            r0 = move-exception
            Bd.c.g(r7, r8)
            throw r0
        Lb0:
            java.lang.Object r7 = r2.b()
            return r7
        Lb5:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "This scope has already been closed."
            r7.<init>(r8)
            throw r7
    }

    @Override // K2.InterfaceC1573a
    public final void close() {
            r1 = this;
            java.util.concurrent.atomic.AtomicBoolean r1 = r1.f9936c
            r0 = 1
            r1.set(r0)
            return
    }

    @Override // K2.b0
    public final java.lang.Object d(K2.m0 r1) {
            r0 = this;
            java.lang.Object r0 = f(r0, r1)
            return r0
    }
}
