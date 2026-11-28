package p283ne;

import android.os.IInterface;

/* JADX INFO: renamed from: ne.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5527b<T extends android.os.IInterface> {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final p206je.C5157d[] f65936b0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p283ne.U f65937H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f65938L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final p283ne.AbstractC5527b.a f65939M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final p283ne.AbstractC5527b.InterfaceC0779b f65940Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final int f65941T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final java.lang.String f65942U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public volatile java.lang.String f65943V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public volatile Ee.g f65944W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public p206je.C5155b f65945X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f65946Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public volatile p283ne.Y f65947Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile java.lang.String f65948a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f65949a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p283ne.h0 f65950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f65951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.os.Looper f65952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p283ne.f0 f65953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p206je.C5159f f65954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p283ne.Q f65955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.Object f65956h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Object f65957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p283ne.InterfaceC5535j f65958k;
    public p283ne.AbstractC5527b.c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.os.IInterface f65959x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.util.ArrayList f65960y;

    /* JADX INFO: renamed from: ne.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void A(int r1);

        void a(android.os.Bundle r1);
    }

    /* JADX INFO: renamed from: ne.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0779b {
        void s(p206je.C5155b r1);
    }

    /* JADX INFO: renamed from: ne.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a(p206je.C5155b r1);
    }

    /* JADX INFO: renamed from: ne.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements p283ne.AbstractC5527b.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p283ne.AbstractC5527b f65961a;

        public d(p283ne.AbstractC5527b r1) {
                r0 = this;
                r0.<init>()
                java.util.Objects.requireNonNull(r1)
                r0.f65961a = r1
                return
        }

        @Override // p283ne.AbstractC5527b.c
        public final void a(p206je.C5155b r2) {
                r1 = this;
                boolean r0 = r2.a0()
                ne.b r1 = r1.f65961a
                if (r0 == 0) goto L11
                java.util.Set r2 = r1.y()
                r0 = 0
                r1.h(r0, r2)
                return
            L11:
                ne.b$b r1 = r1.f65940Q
                if (r1 == 0) goto L18
                r1.s(r2)
            L18:
                return
        }
    }

    static {
            r0 = 0
            je.d[] r0 = new p206je.C5157d[r0]
            p283ne.AbstractC5527b.f65936b0 = r0
            return
    }

    public AbstractC5527b(android.content.Context r3, android.os.Looper r4, p283ne.f0 r5, p206je.C5159f r6, int r7, p283ne.AbstractC5527b.a r8, p283ne.AbstractC5527b.InterfaceC0779b r9, java.lang.String r10) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f65948a = r0
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r2.f65956h = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r2.f65957j = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.f65960y = r1
            r1 = 1
            r2.f65938L = r1
            r2.f65945X = r0
            r1 = 0
            r2.f65946Y = r1
            r2.f65947Z = r0
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r0.<init>(r1)
            r2.f65949a0 = r0
            java.lang.String r0 = "Context must not be null"
            p283ne.C5538m.i(r3, r0)
            r2.f65951c = r3
            java.lang.String r3 = "Looper must not be null"
            p283ne.C5538m.i(r4, r3)
            r2.f65952d = r4
            java.lang.String r3 = "Supervisor must not be null"
            p283ne.C5538m.i(r5, r3)
            r2.f65953e = r5
            java.lang.String r3 = "API availability must not be null"
            p283ne.C5538m.i(r6, r3)
            r2.f65954f = r6
            ne.Q r3 = new ne.Q
            r3.<init>(r2, r4)
            r2.f65955g = r3
            r2.f65941T = r7
            r2.f65939M = r8
            r2.f65940Q = r9
            r2.f65942U = r10
            return
    }

    public abstract java.lang.String A();

    public abstract java.lang.String B();

    public boolean C() {
            r1 = this;
            int r1 = r1.m()
            r0 = 211700000(0xc9e4920, float:2.4387765E-31)
            if (r1 < r0) goto Lb
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public void D(p206je.C5155b r1) {
            r0 = this;
            r1.getClass()
            java.lang.System.currentTimeMillis()
            return
    }

    public void E(int r2, android.os.IBinder r3, android.os.Bundle r4, int r5) {
            r1 = this;
            ne.V r0 = new ne.V
            r0.<init>(r1, r2, r3, r4)
            r2 = 1
            r3 = -1
            ne.Q r1 = r1.f65955g
            android.os.Message r2 = r1.obtainMessage(r2, r5, r3, r0)
            r1.sendMessage(r2)
            return
    }

    public boolean F() {
            r0 = this;
            boolean r0 = r0 instanceof p146ge.C
            return r0
    }

    public final /* synthetic */ boolean G(int r3, int r4, android.os.IInterface r5) {
            r2 = this;
            java.lang.Object r0 = r2.f65956h
            monitor-enter(r0)
            int r1 = r2.f65938L     // Catch: java.lang.Throwable -> La
            if (r1 == r3) goto Lc
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            r2 = 0
            return r2
        La:
            r2 = move-exception
            goto L12
        Lc:
            r2.H(r4, r5)     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            r2 = 1
            return r2
        L12:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La
            throw r2
    }

    public final void H(int r8, android.os.IInterface r9) {
            r7 = this;
            r0 = 0
            r1 = 1
            r2 = 4
            if (r8 == r2) goto L7
            r3 = r0
            goto L8
        L7:
            r3 = r1
        L8:
            if (r9 != 0) goto Lc
            r4 = r0
            goto Ld
        Lc:
            r4 = r1
        Ld:
            if (r3 != r4) goto L10
            r0 = r1
        L10:
            p283ne.C5538m.b(r0)
            java.lang.Object r0 = r7.f65956h
            monitor-enter(r0)
            r7.f65938L = r8     // Catch: java.lang.Throwable -> L31
            r7.f65959x = r9     // Catch: java.lang.Throwable -> L31
            r3 = 0
            if (r8 == r1) goto L135
            r1 = 2
            if (r8 == r1) goto L34
            r1 = 3
            if (r8 == r1) goto L34
            if (r8 == r2) goto L27
            goto L161
        L27:
            p283ne.C5538m.h(r9)     // Catch: java.lang.Throwable -> L31
            android.os.IInterface r9 = (android.os.IInterface) r9     // Catch: java.lang.Throwable -> L31
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L31
            goto L161
        L31:
            r7 = move-exception
            goto L163
        L34:
            java.lang.String r8 = "Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: "
            ne.U r9 = r7.f65937H     // Catch: java.lang.Throwable -> L31
            if (r9 == 0) goto L81
            ne.h0 r1 = r7.f65950b     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L81
            java.lang.String r1 = r1.f66020a     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = "com.google.android.gms"
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L31
            int r1 = r1.length()     // Catch: java.lang.Throwable -> L31
            int r1 = r1 + 70
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L31
            int r1 = r1 + r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L31
            ne.f0 r1 = r7.f65953e     // Catch: java.lang.Throwable -> L31
            ne.h0 r2 = r7.f65950b     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r2.f66020a     // Catch: java.lang.Throwable -> L31
            p283ne.C5538m.h(r2)     // Catch: java.lang.Throwable -> L31
            ne.h0 r4 = r7.f65950b     // Catch: java.lang.Throwable -> L31
            r4.getClass()     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = r7.f65942U     // Catch: java.lang.Throwable -> L31
            if (r4 != 0) goto L6d
            android.content.Context r4 = r7.f65951c     // Catch: java.lang.Throwable -> L31
            r4.getClass()     // Catch: java.lang.Throwable -> L31
        L6d:
            ne.h0 r4 = r7.f65950b     // Catch: java.lang.Throwable -> L31
            boolean r4 = r4.f66021b     // Catch: java.lang.Throwable -> L31
            r1.getClass()     // Catch: java.lang.Throwable -> L31
            ne.c0 r5 = new ne.c0     // Catch: java.lang.Throwable -> L31
            r5.<init>(r2, r4)     // Catch: java.lang.Throwable -> L31
            r1.c(r5, r9)     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.atomic.AtomicInteger r9 = r7.f65949a0     // Catch: java.lang.Throwable -> L31
            r9.incrementAndGet()     // Catch: java.lang.Throwable -> L31
        L81:
            ne.U r9 = new ne.U     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.atomic.AtomicInteger r1 = r7.f65949a0     // Catch: java.lang.Throwable -> L31
            int r1 = r1.get()     // Catch: java.lang.Throwable -> L31
            r9.<init>(r7, r1)     // Catch: java.lang.Throwable -> L31
            r7.f65937H = r9     // Catch: java.lang.Throwable -> L31
            ne.h0 r1 = new ne.h0     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r7.B()     // Catch: java.lang.Throwable -> L31
            boolean r4 = r7.C()     // Catch: java.lang.Throwable -> L31
            r1.<init>(r2, r4)     // Catch: java.lang.Throwable -> L31
            r7.f65950b = r1     // Catch: java.lang.Throwable -> L31
            if (r4 == 0) goto Lbb
            int r1 = r7.m()     // Catch: java.lang.Throwable -> L31
            r2 = 17895000(0x1110e58, float:2.6642585E-38)
            if (r1 < r2) goto La9
            goto Lbb
        La9:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L31
            ne.h0 r7 = r7.f65950b     // Catch: java.lang.Throwable -> L31
            java.lang.String r7 = r7.f66020a     // Catch: java.lang.Throwable -> L31
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L31
            java.lang.String r7 = r8.concat(r7)     // Catch: java.lang.Throwable -> L31
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L31
            throw r9     // Catch: java.lang.Throwable -> L31
        Lbb:
            ne.f0 r8 = r7.f65953e     // Catch: java.lang.Throwable -> L31
            ne.h0 r1 = r7.f65950b     // Catch: java.lang.Throwable -> L31
            java.lang.String r1 = r1.f66020a     // Catch: java.lang.Throwable -> L31
            p283ne.C5538m.h(r1)     // Catch: java.lang.Throwable -> L31
            ne.h0 r2 = r7.f65950b     // Catch: java.lang.Throwable -> L31
            r2.getClass()     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r7.f65942U     // Catch: java.lang.Throwable -> L31
            if (r2 != 0) goto Ld7
            android.content.Context r2 = r7.f65951c     // Catch: java.lang.Throwable -> L31
            java.lang.Class r2 = r2.getClass()     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L31
        Ld7:
            ne.h0 r4 = r7.f65950b     // Catch: java.lang.Throwable -> L31
            boolean r4 = r4.f66021b     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.Executor r5 = r7.v()     // Catch: java.lang.Throwable -> L31
            ne.c0 r6 = new ne.c0     // Catch: java.lang.Throwable -> L31
            r6.<init>(r1, r4)     // Catch: java.lang.Throwable -> L31
            je.b r8 = r8.b(r6, r9, r2, r5)     // Catch: java.lang.Throwable -> L31
            boolean r9 = r8.a0()     // Catch: java.lang.Throwable -> L31
            if (r9 != 0) goto L161
            ne.h0 r9 = r7.f65950b     // Catch: java.lang.Throwable -> L31
            java.lang.String r9 = r9.f66020a     // Catch: java.lang.Throwable -> L31
            java.lang.String r1 = "com.google.android.gms"
            java.lang.String r9 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L31
            int r9 = r9.length()     // Catch: java.lang.Throwable -> L31
            int r9 = r9 + 34
            int r1 = r1.length()     // Catch: java.lang.Throwable -> L31
            int r9 = r9 + r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L31
            int r9 = r8.f61141b     // Catch: java.lang.Throwable -> L31
            r1 = -1
            if (r9 != r1) goto L10f
            r9 = 16
        L10f:
            android.app.PendingIntent r2 = r8.f61142c     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L11f
            android.os.Bundle r3 = new android.os.Bundle     // Catch: java.lang.Throwable -> L31
            r3.<init>()     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = "pendingIntent"
            android.app.PendingIntent r8 = r8.f61142c     // Catch: java.lang.Throwable -> L31
            r3.putParcelable(r2, r8)     // Catch: java.lang.Throwable -> L31
        L11f:
            java.util.concurrent.atomic.AtomicInteger r8 = r7.f65949a0     // Catch: java.lang.Throwable -> L31
            int r8 = r8.get()     // Catch: java.lang.Throwable -> L31
            ne.W r2 = new ne.W     // Catch: java.lang.Throwable -> L31
            r2.<init>(r7, r9, r3)     // Catch: java.lang.Throwable -> L31
            ne.Q r7 = r7.f65955g     // Catch: java.lang.Throwable -> L31
            r9 = 7
            android.os.Message r8 = r7.obtainMessage(r9, r8, r1, r2)     // Catch: java.lang.Throwable -> L31
            r7.sendMessage(r8)     // Catch: java.lang.Throwable -> L31
            goto L161
        L135:
            ne.U r8 = r7.f65937H     // Catch: java.lang.Throwable -> L31
            if (r8 == 0) goto L161
            ne.f0 r9 = r7.f65953e     // Catch: java.lang.Throwable -> L31
            ne.h0 r1 = r7.f65950b     // Catch: java.lang.Throwable -> L31
            java.lang.String r1 = r1.f66020a     // Catch: java.lang.Throwable -> L31
            p283ne.C5538m.h(r1)     // Catch: java.lang.Throwable -> L31
            ne.h0 r2 = r7.f65950b     // Catch: java.lang.Throwable -> L31
            r2.getClass()     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = r7.f65942U     // Catch: java.lang.Throwable -> L31
            if (r2 != 0) goto L150
            android.content.Context r2 = r7.f65951c     // Catch: java.lang.Throwable -> L31
            r2.getClass()     // Catch: java.lang.Throwable -> L31
        L150:
            ne.h0 r2 = r7.f65950b     // Catch: java.lang.Throwable -> L31
            boolean r2 = r2.f66021b     // Catch: java.lang.Throwable -> L31
            r9.getClass()     // Catch: java.lang.Throwable -> L31
            ne.c0 r4 = new ne.c0     // Catch: java.lang.Throwable -> L31
            r4.<init>(r1, r2)     // Catch: java.lang.Throwable -> L31
            r9.c(r4, r8)     // Catch: java.lang.Throwable -> L31
            r7.f65937H = r3     // Catch: java.lang.Throwable -> L31
        L161:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            return
        L163:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            throw r7
    }

    public final void a(java.lang.String r1) {
            r0 = this;
            r0.f65948a = r1
            r0.j()
            return
    }

    public final boolean b() {
            r3 = this;
            java.lang.Object r0 = r3.f65956h
            monitor-enter(r0)
            int r3 = r3.f65938L     // Catch: java.lang.Throwable -> L10
            r1 = 2
            r2 = 1
            if (r3 == r1) goto Le
            r1 = 3
            if (r3 != r1) goto Ld
            goto Le
        Ld:
            r2 = 0
        Le:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r2
        L10:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r3
    }

    public final java.lang.String c() {
            r1 = this;
            boolean r0 = r1.k()
            if (r0 == 0) goto Ld
            ne.h0 r1 = r1.f65950b
            if (r1 == 0) goto Ld
            java.lang.String r1 = "com.google.android.gms"
            return r1
        Ld:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = "Failed to connect when checking package"
            r1.<init>(r0)
            throw r1
    }

    public final void d(G5.m r1) {
            r0 = this;
            le.x r0 = new le.x
            r0.<init>(r1)
            java.lang.Object r1 = r1.f5051a
            le.y r1 = (p245le.C5419y) r1
            le.e r1 = r1.f64470r
            Ge.f r1 = r1.f64403H
            r1.post(r0)
            return
    }

    public final boolean e() {
            r0 = this;
            r0 = 1
            return r0
    }

    public boolean g() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void h(p283ne.InterfaceC5534i r19, java.util.Set<com.google.android.gms.common.api.Scope> r20) {
            r18 = this;
            r1 = r18
            r0 = r20
            android.os.Bundle r2 = r1.x()
            ne.f r3 = new ne.f
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 31
            if (r4 >= r5) goto L15
            java.lang.String r4 = r1.f65943V
        L12:
            r17 = r4
            goto L35
        L15:
            Ee.g r4 = r1.f65944W
            if (r4 != 0) goto L1c
            java.lang.String r4 = r1.f65943V
            goto L12
        L1c:
            Ee.g r4 = r1.f65944W
            java.lang.Object r4 = r4.f3373a
            android.content.AttributionSource r4 = (android.content.AttributionSource) r4
            if (r4 != 0) goto L27
            java.lang.String r4 = r1.f65943V
            goto L12
        L27:
            java.lang.String r5 = J3.Z.b(r4)
            if (r5 != 0) goto L30
            java.lang.String r4 = r1.f65943V
            goto L12
        L30:
            java.lang.String r4 = J3.Z.b(r4)
            goto L12
        L35:
            int r5 = r1.f65941T
            int r6 = p206je.C5159f.f61154a
            com.google.android.gms.common.api.Scope[] r9 = p283ne.C5531f.f65993L
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>()
            je.d[] r12 = p283ne.C5531f.f65994M
            r11 = 0
            r14 = 1
            r4 = 6
            r7 = 0
            r8 = 0
            r15 = 0
            r16 = 0
            r13 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            android.content.Context r4 = r1.f65951c
            java.lang.String r4 = r4.getPackageName()
            r3.f65999d = r4
            r3.f66002g = r2
            if (r0 == 0) goto L65
            r2 = 0
            com.google.android.gms.common.api.Scope[] r2 = new com.google.android.gms.common.api.Scope[r2]
            java.lang.Object[] r0 = r0.toArray(r2)
            com.google.android.gms.common.api.Scope[] r0 = (com.google.android.gms.common.api.Scope[]) r0
            r3.f66001f = r0
        L65:
            boolean r0 = r1.g()
            if (r0 == 0) goto L84
            android.accounts.Account r0 = r1.t()
            if (r0 != 0) goto L7a
            android.accounts.Account r0 = new android.accounts.Account
            java.lang.String r2 = "<<default account>>"
            java.lang.String r4 = "com.google"
            r0.<init>(r2, r4)
        L7a:
            r3.f66003h = r0
            if (r19 == 0) goto L84
            android.os.IBinder r0 = r19.asBinder()
            r3.f66000e = r0
        L84:
            je.d[] r0 = p283ne.AbstractC5527b.f65936b0
            r3.f66004j = r0
            je.d[] r0 = r1.u()
            r3.f66005k = r0
            boolean r0 = r1.F()
            if (r0 == 0) goto L97
            r0 = 1
            r3.f66007y = r0
        L97:
            java.lang.Object r2 = r1.f65957j     // Catch: java.lang.Throwable -> Lb3 java.lang.SecurityException -> Lc0 android.os.DeadObjectException -> Lc2
            monitor-enter(r2)     // Catch: java.lang.Throwable -> Lb3 java.lang.SecurityException -> Lc0 android.os.DeadObjectException -> Lc2
            ne.j r0 = r1.f65958k     // Catch: java.lang.Throwable -> Lad
            if (r0 == 0) goto Laf
            ne.T r4 = new ne.T     // Catch: java.lang.Throwable -> Lad
            java.util.concurrent.atomic.AtomicInteger r5 = r1.f65949a0     // Catch: java.lang.Throwable -> Lad
            int r5 = r5.get()     // Catch: java.lang.Throwable -> Lad
            r4.<init>(r1, r5)     // Catch: java.lang.Throwable -> Lad
            r0.E1(r4, r3)     // Catch: java.lang.Throwable -> Lad
            goto Laf
        Lad:
            r0 = move-exception
            goto Lb1
        Laf:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lad
            return
        Lb1:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lad
            throw r0     // Catch: java.lang.Throwable -> Lb3 java.lang.Throwable -> Lb3 java.lang.SecurityException -> Lc0 android.os.DeadObjectException -> Lc2
        Lb3:
            java.util.concurrent.atomic.AtomicInteger r0 = r1.f65949a0
            int r0 = r0.get()
            r2 = 8
            r3 = 0
            r1.E(r2, r3, r3, r0)
            return
        Lc0:
            r0 = move-exception
            throw r0
        Lc2:
            java.util.concurrent.atomic.AtomicInteger r0 = r1.f65949a0
            int r0 = r0.get()
            ne.Q r1 = r1.f65955g
            r2 = 6
            r3 = 3
            android.os.Message r0 = r1.obtainMessage(r2, r0, r3)
            r1.sendMessage(r0)
            return
    }

    public void j() {
            r5 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r5.f65949a0
            r0.incrementAndGet()
            java.util.ArrayList r0 = r5.f65960y
            monitor-enter(r0)
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L20
            r2 = 0
        Ld:
            r3 = 0
            if (r2 >= r1) goto L22
            java.lang.Object r4 = r0.get(r2)     // Catch: java.lang.Throwable -> L20
            ne.S r4 = (p283ne.S) r4     // Catch: java.lang.Throwable -> L20
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L20
            r4.f65921a = r3     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            int r2 = r2 + 1
            goto Ld
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5     // Catch: java.lang.Throwable -> L20
        L20:
            r5 = move-exception
            goto L34
        L22:
            r0.clear()     // Catch: java.lang.Throwable -> L20
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            java.lang.Object r1 = r5.f65957j
            monitor-enter(r1)
            r5.f65958k = r3     // Catch: java.lang.Throwable -> L31
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L31
            r0 = 1
            r5.H(r0, r3)
            return
        L31:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L31
            throw r5
        L34:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            throw r5
    }

    public final boolean k() {
            r2 = this;
            java.lang.Object r0 = r2.f65956h
            monitor-enter(r0)
            int r2 = r2.f65938L     // Catch: java.lang.Throwable -> Ld
            r1 = 4
            if (r2 != r1) goto La
            r2 = 1
            goto Lb
        La:
            r2 = 0
        Lb:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return r2
        Ld:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r2
    }

    public final void l(p283ne.AbstractC5527b.c r2) {
            r1 = this;
            r1.l = r2
            r2 = 2
            r0 = 0
            r1.H(r2, r0)
            return
    }

    public int m() {
            r0 = this;
            int r0 = p206je.C5159f.f61154a
            return r0
    }

    public final p206je.C5157d[] n() {
            r0 = this;
            ne.Y r0 = r0.f65947Z
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            je.d[] r0 = r0.f65932b
            return r0
    }

    public final java.lang.String o() {
            r0 = this;
            java.lang.String r0 = r0.f65948a
            return r0
    }

    public final void q() {
            r4 = this;
            int r0 = r4.m()
            je.f r1 = r4.f65954f
            android.content.Context r2 = r4.f65951c
            int r0 = r1.b(r2, r0)
            if (r0 == 0) goto L2b
            r1 = 1
            r2 = 0
            r4.H(r1, r2)
            ne.b$d r1 = new ne.b$d
            r1.<init>(r4)
            r4.l = r1
            java.util.concurrent.atomic.AtomicInteger r1 = r4.f65949a0
            int r1 = r1.get()
            r3 = 3
            ne.Q r4 = r4.f65955g
            android.os.Message r0 = r4.obtainMessage(r3, r1, r0, r2)
            r4.sendMessage(r0)
            return
        L2b:
            ne.b$d r0 = new ne.b$d
            r0.<init>(r4)
            r4.l(r0)
            return
    }

    public final void r() {
            r1 = this;
            boolean r1 = r1.k()
            if (r1 == 0) goto L7
            return
        L7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Not connected. Call connect() and wait for onConnected() to be called."
            r1.<init>(r0)
            throw r1
    }

    public abstract T s(android.os.IBinder r1);

    public android.accounts.Account t() {
            r0 = this;
            r0 = 0
            return r0
    }

    public p206je.C5157d[] u() {
            r0 = this;
            je.d[] r0 = p283ne.AbstractC5527b.f65936b0
            return r0
    }

    public java.util.concurrent.Executor v() {
            r0 = this;
            r0 = 0
            return r0
    }

    public android.os.Bundle w() {
            r0 = this;
            r0 = 0
            return r0
    }

    public android.os.Bundle x() {
            r0 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            return r0
    }

    public java.util.Set<com.google.android.gms.common.api.Scope> y() {
            r0 = this;
            java.util.Set r0 = java.util.Collections.EMPTY_SET
            return r0
    }

    public final T z() throws android.os.DeadObjectException {
            r3 = this;
            java.lang.Object r0 = r3.f65956h
            monitor-enter(r0)
            int r1 = r3.f65938L     // Catch: java.lang.Throwable -> L16
            r2 = 5
            if (r1 == r2) goto L18
            r3.r()     // Catch: java.lang.Throwable -> L16
            android.os.IInterface r3 = r3.f65959x     // Catch: java.lang.Throwable -> L16
            java.lang.String r1 = "Client is connected but service is null"
            p283ne.C5538m.i(r3, r1)     // Catch: java.lang.Throwable -> L16
            android.os.IInterface r3 = (android.os.IInterface) r3     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return r3
        L16:
            r3 = move-exception
            goto L1e
        L18:
            android.os.DeadObjectException r3 = new android.os.DeadObjectException     // Catch: java.lang.Throwable -> L16
            r3.<init>()     // Catch: java.lang.Throwable -> L16
            throw r3     // Catch: java.lang.Throwable -> L16
        L1e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r3
    }
}
