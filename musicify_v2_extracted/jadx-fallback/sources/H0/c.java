package H0;

import H0.c.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c<A extends H0.c.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f5915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Throwable f5916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H0.a f5917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F.H<A> f5918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F.H<A> f5919e;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract void a();

        public abstract void b(java.lang.Throwable r1);
    }

    public c() {
            r2 = this;
            r2.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f5915a = r0
            H0.a r0 = new H0.a
            r1 = 0
            r0.<init>(r1)
            r2.f5917c = r0
            F.H r0 = new F.H
            r1 = 0
            r0.<init>(r1)
            r2.f5918d = r0
            F.H r0 = new F.H
            r0.<init>(r1)
            r2.f5919e = r0
            return
    }

    public final p506z0.InterfaceC6968f a(A r8, p308oi.a<kotlin.Unit> r9) {
            r7 = this;
            r0 = 1
            kotlin.jvm.internal.D r1 = new kotlin.jvm.internal.D
            r1.<init>()
            r2 = -1
            r1.f62967a = r2
            java.lang.Object r2 = r7.f5915a
            monitor-enter(r2)
            java.lang.Throwable r3 = r7.f5916b     // Catch: java.lang.Throwable -> L17
            if (r3 == 0) goto L1a
            r8.b(r3)     // Catch: java.lang.Throwable -> L17
            A6.f r7 = p506z0.InterfaceC6968f.a.f86024a     // Catch: java.lang.Throwable -> L17
            monitor-exit(r2)
            return r7
        L17:
            r7 = move-exception
            goto L8f
        L1a:
            H0.a r3 = r7.f5917c     // Catch: java.lang.Throwable -> L17
        L1c:
            int r4 = r3.get()     // Catch: java.lang.Throwable -> L17
            int r5 = r4 + 1
            boolean r4 = r3.compareAndSet(r4, r5)     // Catch: java.lang.Throwable -> L17
            if (r4 == 0) goto L1c
            r3 = 134217727(0x7ffffff, float:3.8518597E-34)
            r3 = r3 & r5
            r4 = 0
            if (r3 != r0) goto L31
            r3 = r0
            goto L32
        L31:
            r3 = r4
        L32:
            int r5 = r5 >>> 27
            r5 = r5 & 15
            r1.f62967a = r5     // Catch: java.lang.Throwable -> L17
            F.H<A extends H0.c$a> r5 = r7.f5918d     // Catch: java.lang.Throwable -> L17
            r5.g(r8)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r2)
            if (r3 == 0) goto L84
            if (r9 == 0) goto L84
            r9.invoke()     // Catch: java.lang.Throwable -> L46
            goto L84
        L46:
            r9 = move-exception
            java.lang.Object r2 = r7.f5915a
            monitor-enter(r2)
            java.lang.Throwable r3 = r7.f5916b     // Catch: java.lang.Throwable -> L63
            if (r3 == 0) goto L50
        L4e:
            monitor-exit(r2)
            goto L84
        L50:
            r7.f5916b = r9     // Catch: java.lang.Throwable -> L63
            F.H<A extends H0.c$a> r3 = r7.f5918d     // Catch: java.lang.Throwable -> L63
            java.lang.Object[] r5 = r3.f3526a     // Catch: java.lang.Throwable -> L63
            int r3 = r3.f3527b     // Catch: java.lang.Throwable -> L63
        L58:
            if (r4 >= r3) goto L65
            r6 = r5[r4]     // Catch: java.lang.Throwable -> L63
            H0.c$a r6 = (H0.c.a) r6     // Catch: java.lang.Throwable -> L63
            r6.b(r9)     // Catch: java.lang.Throwable -> L63
            int r4 = r4 + r0
            goto L58
        L63:
            r7 = move-exception
            goto L82
        L65:
            F.H<A extends H0.c$a> r9 = r7.f5918d     // Catch: java.lang.Throwable -> L63
            r9.j()     // Catch: java.lang.Throwable -> L63
            H0.a r9 = r7.f5917c     // Catch: java.lang.Throwable -> L63
        L6c:
            int r3 = r9.get()     // Catch: java.lang.Throwable -> L63
            int r4 = r3 >>> 27
            r4 = r4 & 15
            int r4 = r4 + r0
            r4 = r4 & 15
            int r4 = r4 << 27
            boolean r3 = r9.compareAndSet(r3, r4)     // Catch: java.lang.Throwable -> L63
            if (r3 == 0) goto L6c
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L63
            goto L4e
        L82:
            monitor-exit(r2)
            throw r7
        L84:
            m2.f r9 = new m2.f
            H0.b r0 = new H0.b
            r0.<init>(r8, r7, r1)
            r9.<init>(r0)
            return r9
        L8f:
            monitor-exit(r2)
            throw r7
    }

    public final void b(p308oi.l<? super A, kotlin.Unit> r5) {
            r4 = this;
            java.lang.Object r0 = r4.f5915a
            monitor-enter(r0)
            F.H<A extends H0.c$a> r1 = r4.f5918d     // Catch: java.lang.Throwable -> L30
            F.H<A extends H0.c$a> r2 = r4.f5919e     // Catch: java.lang.Throwable -> L30
            r4.f5918d = r2     // Catch: java.lang.Throwable -> L30
            r4.f5919e = r1     // Catch: java.lang.Throwable -> L30
            H0.a r4 = r4.f5917c     // Catch: java.lang.Throwable -> L30
        Ld:
            int r2 = r4.get()     // Catch: java.lang.Throwable -> L30
            int r3 = r2 >>> 27
            r3 = r3 & 15
            int r3 = r3 + 1
            r3 = r3 & 15
            int r3 = r3 << 27
            boolean r2 = r4.compareAndSet(r2, r3)     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto Ld
            int r4 = r1.f3527b     // Catch: java.lang.Throwable -> L30
            r2 = 0
        L24:
            if (r2 >= r4) goto L32
            java.lang.Object r3 = r1.b(r2)     // Catch: java.lang.Throwable -> L30
            r5.invoke(r3)     // Catch: java.lang.Throwable -> L30
            int r2 = r2 + 1
            goto L24
        L30:
            r4 = move-exception
            goto L39
        L32:
            r1.j()     // Catch: java.lang.Throwable -> L30
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L30
            monitor-exit(r0)
            return
        L39:
            monitor-exit(r0)
            throw r4
    }
}
