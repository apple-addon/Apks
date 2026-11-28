package O4;

/* JADX INFO: renamed from: O4.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1812w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f14734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R4.m f14735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R4.e f14736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.app.Activity f14737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O4.C1812w.c f14739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p020ai.t f14741h;

    /* JADX INFO: renamed from: O4.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends O4.U {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final O4.S<? extends O4.G> f14742g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ O4.C1812w f14743h;

        public a(O4.C1812w r2, O4.S<? extends O4.G> r3) {
                r1 = this;
                java.lang.String r0 = "navigator"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.f14743h = r2
                r1.<init>()
                r1.f14742g = r3
                return
        }

        @Override // O4.U
        public final O4.C1808s a(O4.G r3, android.os.Bundle r4) {
                r2 = this;
                O4.w r2 = r2.f14743h
                R4.m r2 = r2.f14735b
                r2.getClass()
                O4.w r0 = r2.f16889a
                R4.e r0 = r0.f14736c
                androidx.lifecycle.u$b r1 = r2.h()
                androidx.navigation.NavControllerViewModel r2 = r2.f16902o
                O4.s r2 = O4.C1808s.a.a(r0, r3, r4, r1, r2)
                return r2
        }

        @Override // O4.U
        public final void b(O4.C1808s r7) {
                r6 = this;
                java.lang.String r0 = "entry"
                kotlin.jvm.internal.l.g(r7, r0)
                O4.w r0 = r6.f14743h
                R4.m r0 = r0.f14735b
                r0.getClass()
                java.util.LinkedHashMap r1 = r0.w
                java.lang.Object r2 = r1.get(r7)
                java.lang.Boolean r3 = java.lang.Boolean.TRUE
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                super.b(r7)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                r1.remove(r7)
                bi.l<O4.s> r1 = r0.f16894f
                boolean r3 = r1.contains(r7)
                r4 = 0
                Qj.y0 r5 = r0.f16897i
                if (r3 != 0) goto L7a
                r0.s(r7)
                R4.c r6 = r7.f14727h
                androidx.lifecycle.D r6 = r6.f16858j
                androidx.lifecycle.u$b r6 = r6.f31431d
                androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.CREATED
                boolean r6 = r6.a(r3)
                if (r6 == 0) goto L41
                androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
                r7.a(r6)
            L41:
                boolean r6 = r1.isEmpty()
                java.lang.String r7 = r7.f14725f
                if (r6 == 0) goto L4a
                goto L63
            L4a:
                java.util.Iterator r6 = r1.iterator()
            L4e:
                boolean r1 = r6.hasNext()
                if (r1 == 0) goto L63
                java.lang.Object r1 = r6.next()
                O4.s r1 = (O4.C1808s) r1
                java.lang.String r1 = r1.f14725f
                boolean r1 = kotlin.jvm.internal.l.c(r1, r7)
                if (r1 == 0) goto L4e
                goto L6c
            L63:
                if (r2 != 0) goto L6c
                androidx.navigation.NavControllerViewModel r6 = r0.f16902o
                if (r6 == 0) goto L6c
                r6.clear(r7)
            L6c:
                r0.t()
                java.util.ArrayList r6 = r0.p()
                r5.getClass()
                r5.j(r4, r6)
                return
            L7a:
                boolean r6 = r6.f14701d
                if (r6 != 0) goto L97
                r0.t()
                java.util.ArrayList r6 = p042bi.v.O0(r1)
                Qj.y0 r7 = r0.f16895g
                r7.getClass()
                r7.j(r4, r6)
                java.util.ArrayList r6 = r0.p()
                r5.getClass()
                r5.j(r4, r6)
            L97:
                return
        }

        @Override // O4.U
        public final void e(O4.C1808s r6, boolean r7) {
                r5 = this;
                O4.w r0 = r5.f14743h
                R4.m r0 = r0.f14735b
                r0.getClass()
                O4.G r1 = r6.f14721b
                java.lang.String r1 = r1.f14632a
                O4.T r2 = r0.f16906s
                O4.S r1 = r2.b(r1)
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r7)
                java.util.LinkedHashMap r3 = r0.w
                r3.put(r6, r2)
                O4.S<? extends O4.G> r2 = r5.f14742g
                boolean r2 = r1.equals(r2)
                if (r2 == 0) goto L77
                R4.h r1 = r0.f16909v
                if (r1 == 0) goto L2f
                r1.invoke(r6)
                super.e(r6, r7)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return
            L2f:
                bi.l<O4.s> r1 = r0.f16894f
                int r2 = r1.indexOf(r6)
                if (r2 >= 0) goto L50
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r7 = "Ignoring pop of "
                r5.<init>(r7)
                r5.append(r6)
                java.lang.String r6 = " as it was not found on the current back stack"
                r5.append(r6)
                java.lang.String r5 = r5.toString()
                java.lang.String r6 = "message"
                kotlin.jvm.internal.l.g(r5, r6)
                return
            L50:
                r3 = 1
                int r2 = r2 + r3
                int r4 = r1.f36250c
                if (r2 == r4) goto L66
                java.lang.Object r1 = r1.get(r2)
                O4.s r1 = (O4.C1808s) r1
                O4.G r1 = r1.f14721b
                R4.o r1 = r1.f14633b
                int r1 = r1.f16919e
                r2 = 0
                r0.m(r1, r3, r2)
            L66:
                R4.m.o(r0, r6)
                super.e(r6, r7)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                F7.j r5 = r0.f16890b
                r5.invoke()
                r0.b()
                return
            L77:
                java.util.LinkedHashMap r5 = r0.f16907t
                java.lang.Object r5 = r5.get(r1)
                kotlin.jvm.internal.l.d(r5)
                O4.w$a r5 = (O4.C1812w.a) r5
                r5.e(r6, r7)
                return
        }

        @Override // O4.U
        public final void g(O4.C1808s r1) {
                r0 = this;
                super.g(r1)
                O4.w r0 = r0.f14743h
                R4.m r0 = r0.f14735b
                r0.getClass()
                bi.l<O4.s> r0 = r0.f16894f
                boolean r0 = r0.contains(r1)
                if (r0 == 0) goto L18
                androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.STARTED
                r1.a(r0)
                return
            L18:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Cannot transition entry that is not in the back stack"
                r0.<init>(r1)
                throw r0
        }

        @Override // O4.U
        public final void h(O4.C1808s r4) {
                r3 = this;
                java.lang.String r0 = "backStackEntry"
                kotlin.jvm.internal.l.g(r4, r0)
                O4.w r0 = r3.f14743h
                R4.m r0 = r0.f14735b
                r0.getClass()
                O4.G r1 = r4.f14721b
                java.lang.String r1 = r1.f14632a
                O4.T r2 = r0.f16906s
                O4.S r1 = r2.b(r1)
                O4.S<? extends O4.G> r2 = r3.f14742g
                boolean r2 = r1.equals(r2)
                if (r2 == 0) goto L44
                oi.l<? super O4.s, kotlin.Unit> r0 = r0.f16908u
                if (r0 == 0) goto L29
                r0.invoke(r4)
                super.h(r4)
                return
            L29:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r0 = "Ignoring add of destination "
                r3.<init>(r0)
                O4.G r4 = r4.f14721b
                r3.append(r4)
                java.lang.String r4 = " outside of the call to navigate(). "
                r3.append(r4)
                java.lang.String r3 = r3.toString()
                java.lang.String r4 = "message"
                kotlin.jvm.internal.l.g(r3, r4)
                return
            L44:
                java.util.LinkedHashMap r3 = r0.f16907t
                java.lang.Object r3 = r3.get(r1)
                if (r3 == 0) goto L52
                O4.w$a r3 = (O4.C1812w.a) r3
                r3.h(r4)
                return
            L52:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r0 = "NavigatorBackStack for "
                r3.<init>(r0)
                O4.G r4 = r4.f14721b
                java.lang.String r4 = r4.f14632a
                java.lang.String r0 = " should already be created"
                java.lang.String r3 = J3.B.a(r3, r4, r0)
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r3 = r3.toString()
                r4.<init>(r3)
                throw r4
        }

        public final void j(O4.C1808s r2) {
                r1 = this;
                java.lang.String r0 = "backStackEntry"
                kotlin.jvm.internal.l.g(r2, r0)
                super.h(r2)
                return
        }
    }

    /* JADX INFO: renamed from: O4.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(O4.C1812w r1, O4.G r2, android.os.Bundle r3);
    }

    /* JADX INFO: renamed from: O4.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p089e.t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ O4.C1812w f14744d;

        public c(O4.C1812w r1) {
                r0 = this;
                r0.f14744d = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p089e.t
        public final void b() {
                r2 = this;
                O4.w r2 = r2.f14744d
                R4.m r2 = r2.f14735b
                bi.l<O4.s> r0 = r2.f16894f
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Ld
                return
            Ld:
                O4.G r0 = r2.f()
                kotlin.jvm.internal.l.d(r0)
                R4.o r0 = r0.f14633b
                int r0 = r0.f16919e
                r1 = 1
                r2.l(r0, r1)
                return
        }
    }

    public C1812w(android.content.Context r4) {
            r3 = this;
            r3.<init>()
            r3.f14734a = r4
            R4.m r0 = new R4.m
            F7.j r1 = new F7.j
            r2 = 2
            r1.<init>(r3, r2)
            r0.<init>(r3, r1)
            r3.f14735b = r0
            R4.e r0 = new R4.e
            r0.<init>(r4)
            r3.f14736c = r0
            Cc.a r0 = new Cc.a
            r1 = 3
            r0.<init>(r1)
            Fj.i r4 = Fj.p.x(r0, r4)
            java.util.Iterator r4 = r4.iterator()
        L27:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L39
            java.lang.Object r0 = r4.next()
            r1 = r0
            android.content.Context r1 = (android.content.Context) r1
            boolean r1 = r1 instanceof android.app.Activity
            if (r1 == 0) goto L27
            goto L3a
        L39:
            r0 = 0
        L3a:
            android.app.Activity r0 = (android.app.Activity) r0
            r3.f14737d = r0
            O4.w$c r4 = new O4.w$c
            r4.<init>(r3)
            r3.f14739f = r4
            r4 = 1
            r3.f14740g = r4
            R4.m r4 = r3.f14735b
            O4.T r4 = r4.f16906s
            O4.I r0 = new O4.I
            r0.<init>(r4)
            r4.a(r0)
            R4.m r4 = r3.f14735b
            O4.T r4 = r4.f16906s
            O4.b r0 = new O4.b
            android.content.Context r1 = r3.f14734a
            r0.<init>(r1)
            r4.a(r0)
            O4.u r4 = new O4.u
            r0 = 0
            r4.<init>(r3, r0)
            ai.t r4 = p020ai.l.b(r4)
            r3.f14741h = r4
            return
    }

    public final void a(O4.C1812w.b r3) {
            r2 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r3, r0)
            R4.m r2 = r2.f14735b
            r2.getClass()
            java.util.ArrayList r0 = r2.f16903p
            r0.add(r3)
            bi.l<O4.s> r0 = r2.f16894f
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L2a
            java.lang.Object r0 = r0.last()
            O4.s r0 = (O4.C1808s) r0
            O4.G r1 = r0.f14721b
            R4.c r0 = r0.f14727h
            android.os.Bundle r0 = r0.a()
            O4.w r2 = r2.f16889a
            r3.a(r2, r1, r0)
        L2a:
            return
    }

    public final int b() {
            r2 = this;
            R4.m r2 = r2.f14735b
            bi.l<O4.s> r2 = r2.f16894f
            r0 = 0
            if (r2 == 0) goto Le
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto Le
            return r0
        Le:
            java.util.Iterator r2 = r2.iterator()
        L12:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r2.next()
            O4.s r1 = (O4.C1808s) r1
            O4.G r1 = r1.f14721b
            boolean r1 = r1 instanceof O4.H
            if (r1 != 0) goto L12
            int r0 = r0 + 1
            if (r0 < 0) goto L29
            goto L12
        L29:
            p042bi.o.y()
            r2 = 0
            throw r2
        L2e:
            return r0
    }

    public final O4.K c() {
            r0 = this;
            ai.t r0 = r0.f14741h
            java.lang.Object r0 = r0.getValue()
            O4.K r0 = (O4.K) r0
            return r0
    }

    public final boolean d(android.content.Intent r25) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = 0
            r3 = 1
            r10 = 0
            if (r1 != 0) goto Lb
            goto L28e
        Lb:
            android.os.Bundle r4 = r1.getExtras()
            r14 = 0
            if (r4 == 0) goto L1c
            java.lang.String r5 = "android-support-nav:controller:deepLinkIds"
            int[] r5 = r4.getIntArray(r5)     // Catch: java.lang.Exception -> L19
            goto L1d
        L19:
            r1.toString()
        L1c:
            r5 = r14
        L1d:
            if (r4 == 0) goto L26
            java.lang.String r6 = "android-support-nav:controller:deepLinkArgs"
            java.util.ArrayList r6 = r4.getParcelableArrayList(r6)
            goto L27
        L26:
            r6 = r14
        L27:
            kotlin.Pair[] r7 = new kotlin.Pair[r10]
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r10)
            kotlin.Pair[] r7 = (kotlin.Pair[]) r7
            android.os.Bundle r7 = p352r2.c.a(r7)
            if (r4 == 0) goto L3c
            java.lang.String r8 = "android-support-nav:controller:deepLinkExtras"
            android.os.Bundle r4 = r4.getBundle(r8)
            goto L3d
        L3c:
            r4 = r14
        L3d:
            if (r4 == 0) goto L42
            r7.putAll(r4)
        L42:
            R4.m r15 = r0.f14735b
            if (r5 == 0) goto L49
            int r4 = r5.length
            if (r4 != 0) goto L79
        L49:
            O4.H r4 = r15.i()
            Ei.S r8 = new Ei.S
            android.net.Uri r9 = r1.getData()
            java.lang.String r11 = r1.getAction()
            java.lang.String r12 = r1.getType()
            r13 = 2
            r8.<init>(r9, r11, r12, r13)
            O4.G$b r4 = r4.A(r8, r4)
            if (r4 == 0) goto L79
            O4.G r5 = r4.f14637a
            int[] r6 = r5.e(r14)
            android.os.Bundle r4 = r4.f14638b
            android.os.Bundle r4 = r5.d(r4)
            if (r4 == 0) goto L76
            r7.putAll(r4)
        L76:
            r4 = r6
            r6 = r14
            goto L7a
        L79:
            r4 = r5
        L7a:
            if (r4 == 0) goto L28e
            int r5 = r4.length
            if (r5 != 0) goto L81
            goto L28e
        L81:
            r15.getClass()
            O4.H r5 = r15.f16891c
            int r8 = r4.length
            r9 = r10
        L88:
            if (r9 >= r8) goto Ld8
            r11 = r4[r9]
            if (r9 != 0) goto L9e
            O4.H r12 = r15.f16891c
            kotlin.jvm.internal.l.d(r12)
            R4.o r12 = r12.f14633b
            int r12 = r12.f16919e
            if (r12 != r11) goto L9c
            O4.H r12 = r15.f16891c
            goto La5
        L9c:
            r12 = r14
            goto La5
        L9e:
            kotlin.jvm.internal.l.d(r5)
            O4.G r12 = r5.y(r11)
        La5:
            if (r12 != 0) goto Lb2
            int r5 = O4.G.f14631f
            O4.w r5 = r15.f16889a
            R4.e r5 = r5.f14736c
            java.lang.String r5 = O4.G.a.a(r5, r11)
            goto Ld9
        Lb2:
            int r11 = r4.length
            int r11 = r11 - r3
            if (r9 == r11) goto Ld6
            boolean r11 = r12 instanceof O4.H
            if (r11 == 0) goto Ld6
            O4.H r12 = (O4.H) r12
        Lbc:
            kotlin.jvm.internal.l.d(r12)
            R4.q r5 = r12.f14644g
            int r11 = r5.f16926c
            O4.G r11 = r12.y(r11)
            boolean r11 = r11 instanceof O4.H
            if (r11 == 0) goto Ld5
            int r5 = r5.f16926c
            O4.G r5 = r12.y(r5)
            r12 = r5
            O4.H r12 = (O4.H) r12
            goto Lbc
        Ld5:
            r5 = r12
        Ld6:
            int r9 = r9 + r3
            goto L88
        Ld8:
            r5 = r14
        Ld9:
            if (r5 == 0) goto Lf8
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not find destination "
            r0.<init>(r2)
            r0.append(r5)
            java.lang.String r2 = " in the navigation graph, ignoring the deep link from "
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "message"
            kotlin.jvm.internal.l.g(r0, r1)
            goto L28e
        Lf8:
            java.lang.String r5 = "android-support-nav:controller:deepLinkIntent"
            r7.putParcelable(r5, r1)
            int r5 = r4.length
            android.os.Bundle[] r8 = new android.os.Bundle[r5]
            r9 = r10
        L101:
            if (r9 >= r5) goto L123
            kotlin.Pair[] r11 = new kotlin.Pair[r10]
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r10)
            kotlin.Pair[] r11 = (kotlin.Pair[]) r11
            android.os.Bundle r11 = p352r2.c.a(r11)
            r11.putAll(r7)
            if (r6 == 0) goto L11f
            java.lang.Object r12 = r6.get(r9)
            android.os.Bundle r12 = (android.os.Bundle) r12
            if (r12 == 0) goto L11f
            r11.putAll(r12)
        L11f:
            r8[r9] = r11
            int r9 = r9 + r3
            goto L101
        L123:
            int r5 = r1.getFlags()
            r6 = 268435456(0x10000000, float:2.524355E-29)
            r6 = r6 & r5
            if (r6 == 0) goto L14f
            r7 = 32768(0x8000, float:4.5918E-41)
            r5 = r5 & r7
            if (r5 != 0) goto L14f
            r1.addFlags(r7)
            k2.x r2 = new k2.x
            android.content.Context r4 = r0.f14734a
            r2.<init>(r4)
            r2.d(r1)
            r2.f()
            android.app.Activity r0 = r0.f14737d
            if (r0 == 0) goto L14c
            r0.finish()
            r0.overridePendingTransition(r10, r10)
        L14c:
            r1 = r3
            goto L28d
        L14f:
            if (r6 == 0) goto L153
            r1 = r3
            goto L154
        L153:
            r1 = r10
        L154:
            java.lang.String r5 = "Deep Linking failed: destination "
            R4.e r6 = r0.f14736c
            if (r1 == 0) goto L1c7
            bi.l<O4.s> r1 = r15.f16894f
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L16e
            O4.H r1 = r15.f16891c
            kotlin.jvm.internal.l.d(r1)
            R4.o r1 = r1.f14633b
            int r1 = r1.f16919e
            r15.m(r1, r3, r10)
        L16e:
            int r1 = r4.length
            if (r10 >= r1) goto L1c4
            r1 = r4[r10]
            int r7 = r10 + 1
            r9 = r8[r10]
            O4.G r10 = r15.c(r1, r14)
            if (r10 == 0) goto L1a7
            O4.v r1 = new O4.v
            r1.<init>(r10, r2, r0)
            O4.M r11 = new O4.M
            r11.<init>()
            r1.invoke(r11)
            boolean r1 = r11.f14668b
            O4.L$a r12 = r11.f14667a
            r12.f14658a = r1
            boolean r1 = r11.f14669c
            r12.f14659b = r1
            int r1 = r11.f14670d
            boolean r11 = r11.f14671e
            r12.f14660c = r1
            r12.f14661d = r2
            r12.f14662e = r11
            O4.L r1 = r12.a()
            r15.k(r10, r9, r1, r14)
            r10 = r7
            goto L16e
        L1a7:
            int r0 = O4.G.f14631f
            java.lang.String r0 = O4.G.a.a(r6, r1)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = " cannot be found from the current destination "
            java.lang.StringBuilder r0 = H.C1151a.h(r5, r0, r2)
            O4.G r2 = r15.f()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L1c4:
            r0.f14738e = r3
            goto L14c
        L1c7:
            O4.H r1 = r15.f16891c
            int r2 = r4.length
            r7 = r10
        L1cb:
            if (r7 >= r2) goto L28a
            r9 = r4[r7]
            r11 = r8[r7]
            if (r7 != 0) goto L1d6
            O4.H r12 = r15.f16891c
            goto L1dd
        L1d6:
            kotlin.jvm.internal.l.d(r1)
            O4.G r12 = r1.y(r9)
        L1dd:
            if (r12 == 0) goto L265
            int r9 = r4.length
            int r9 = r9 - r3
            if (r7 == r9) goto L21f
            boolean r9 = r12 instanceof O4.H
            if (r9 == 0) goto L211
            O4.H r12 = (O4.H) r12
        L1e9:
            kotlin.jvm.internal.l.d(r12)
            R4.q r1 = r12.f14644g
            int r9 = r1.f16926c
            O4.G r9 = r12.y(r9)
            boolean r9 = r9 instanceof O4.H
            if (r9 == 0) goto L202
            int r1 = r1.f16926c
            O4.G r1 = r12.y(r1)
            r12 = r1
            O4.H r12 = (O4.H) r12
            goto L1e9
        L202:
            r17 = r2
            r16 = r3
            r22 = r4
            r3 = r5
            r23 = r6
            r19 = r7
            r18 = r8
            r1 = r12
            goto L254
        L211:
            r17 = r2
            r16 = r3
            r22 = r4
            r3 = r5
            r23 = r6
            r19 = r7
            r18 = r8
            goto L254
        L21f:
            O4.H r9 = r15.f16891c
            kotlin.jvm.internal.l.d(r9)
            R4.o r9 = r9.f14633b
            int r9 = r9.f16919e
            r13 = r4
            O4.L r4 = new O4.L
            r16 = r5
            r5 = 0
            r17 = r6
            r6 = 0
            r18 = r8
            r8 = 1
            r19 = r7
            r7 = r9
            r9 = 0
            r20 = r12
            r12 = -1
            r21 = r11
            r11 = r10
            r22 = r13
            r13 = r12
            r0 = r16
            r16 = r3
            r3 = r0
            r23 = r17
            r0 = r20
            r17 = r2
            r2 = r21
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r15.k(r0, r2, r4, r14)
        L254:
            int r7 = r19 + 1
            r0 = r24
            r5 = r3
            r3 = r16
            r2 = r17
            r8 = r18
            r4 = r22
            r6 = r23
            goto L1cb
        L265:
            r3 = r5
            r23 = r6
            int r0 = O4.G.f14631f
            r0 = r23
            java.lang.String r0 = O4.G.a.a(r0, r9)
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            r4.append(r0)
            java.lang.String r0 = " cannot be found in graph "
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = r4.toString()
            r2.<init>(r0)
            throw r2
        L28a:
            r1 = r3
            r0.f14738e = r1
        L28d:
            return r1
        L28e:
            return r10
    }

    public final void e(int r9, android.os.Bundle r10, O4.L r11, O4.S.a r12) {
            r8 = this;
            R4.m r0 = r8.f14735b
            bi.l<O4.s> r1 = r0.f16894f
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto Ld
            O4.H r1 = r0.f16891c
            goto L17
        Ld:
            bi.l<O4.s> r1 = r0.f16894f
            java.lang.Object r1 = r1.last()
            O4.s r1 = (O4.C1808s) r1
            O4.G r1 = r1.f14721b
        L17:
            if (r1 == 0) goto Lc1
            O4.q r2 = r1.f(r9)
            r3 = 0
            r4 = 0
            if (r2 == 0) goto L3d
            if (r11 != 0) goto L25
            O4.L r11 = r2.f14714b
        L25:
            android.os.Bundle r5 = r2.f14715c
            int r6 = r2.f14713a
            if (r5 == 0) goto L3b
            kotlin.Pair[] r7 = new kotlin.Pair[r4]
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r4)
            kotlin.Pair[] r7 = (kotlin.Pair[]) r7
            android.os.Bundle r7 = p352r2.c.a(r7)
            r7.putAll(r5)
            goto L3f
        L3b:
            r7 = r3
            goto L3f
        L3d:
            r6 = r9
            goto L3b
        L3f:
            if (r10 == 0) goto L52
            if (r7 != 0) goto L4f
            kotlin.Pair[] r5 = new kotlin.Pair[r4]
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r5, r4)
            kotlin.Pair[] r4 = (kotlin.Pair[]) r4
            android.os.Bundle r7 = p352r2.c.a(r4)
        L4f:
            r7.putAll(r10)
        L52:
            if (r6 != 0) goto L64
            if (r11 == 0) goto L64
            r10 = -1
            int r4 = r11.f14651c
            if (r4 != r10) goto L5c
            goto L64
        L5c:
            if (r4 == r10) goto L63
            boolean r9 = r11.f14652d
            r8.g(r4, r9)
        L63:
            return
        L64:
            if (r6 == 0) goto Lb9
            O4.G r10 = r0.c(r6, r3)
            if (r10 != 0) goto Lb5
            int r10 = O4.G.f14631f
            R4.e r8 = r8.f14736c
            java.lang.String r10 = O4.G.a.a(r8, r6)
            java.lang.String r11 = " cannot be found from the current destination "
            if (r2 != 0) goto L92
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r12 = "Navigation action/destination "
            r9.<init>(r12)
            r9.append(r10)
            r9.append(r11)
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L92:
            java.lang.String r12 = "Navigation destination "
            java.lang.String r0 = " referenced from action "
            java.lang.StringBuilder r10 = H.C1151a.h(r12, r10, r0)
            java.lang.String r8 = O4.G.a.a(r8, r9)
            r10.append(r8)
            r10.append(r11)
            r10.append(r1)
            java.lang.String r8 = r10.toString()
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        Lb5:
            r0.k(r10, r7, r11, r12)
            return
        Lb9:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo"
            r8.<init>(r9)
            throw r8
        Lc1:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "No current destination found. Ensure a navigation graph has been set for NavController "
            r10.<init>(r11)
            r10.append(r8)
            r8 = 46
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            r9.<init>(r8)
            throw r9
    }

    public final boolean f() {
            r14 = this;
            r0 = 2
            int r1 = r14.b()
            r2 = 0
            R4.m r3 = r14.f14735b
            r4 = 1
            if (r1 != r4) goto L19f
            android.app.Activity r1 = r14.f14737d
            r5 = 0
            if (r1 == 0) goto L1b
            android.content.Intent r6 = r1.getIntent()
            if (r6 == 0) goto L1b
            android.os.Bundle r6 = r6.getExtras()
            goto L1c
        L1b:
            r6 = r5
        L1c:
            java.lang.String r7 = "android-support-nav:controller:deepLinkIds"
            if (r6 == 0) goto L25
            int[] r6 = r6.getIntArray(r7)
            goto L26
        L25:
            r6 = r5
        L26:
            java.lang.String r8 = "android-support-nav:controller:deepLinkIntent"
            java.lang.String r9 = "android-support-nav:controller:deepLinkExtras"
            if (r6 == 0) goto Lf5
            boolean r6 = r14.f14738e
            if (r6 != 0) goto L32
            goto L19e
        L32:
            kotlin.jvm.internal.l.d(r1)
            android.content.Intent r6 = r1.getIntent()
            android.os.Bundle r10 = r6.getExtras()
            kotlin.jvm.internal.l.d(r10)
            int[] r7 = r10.getIntArray(r7)
            kotlin.jvm.internal.l.d(r7)
            java.util.ArrayList r7 = p042bi.n.o0(r7)
            java.lang.String r11 = "android-support-nav:controller:deepLinkArgs"
            java.util.ArrayList r11 = r10.getParcelableArrayList(r11)
            int r12 = r7.size()
            if (r12 >= r0) goto L59
            goto L19e
        L59:
            java.lang.Object r0 = p042bi.s.M(r7)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r11 == 0) goto L6b
            java.lang.Object r12 = p042bi.s.M(r11)
            android.os.Bundle r12 = (android.os.Bundle) r12
        L6b:
            O4.H r12 = r3.g()
            O4.G r12 = R4.m.d(r0, r12, r5, r2)
            boolean r13 = r12 instanceof O4.H
            if (r13 == 0) goto L83
            int r0 = O4.H.f14643h
            O4.H r12 = (O4.H) r12
            O4.G r0 = O4.H.a.a(r12)
            R4.o r0 = r0.f14633b
            int r0 = r0.f16919e
        L83:
            O4.G r3 = r3.f()
            if (r3 == 0) goto L19e
            R4.o r3 = r3.f14633b
            int r3 = r3.f16919e
            if (r0 != r3) goto L19e
            O4.F r0 = new O4.F
            r0.<init>(r14)
            kotlin.Pair[] r14 = new kotlin.Pair[r2]
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r2)
            kotlin.Pair[] r14 = (kotlin.Pair[]) r14
            android.os.Bundle r14 = p352r2.c.a(r14)
            r14.putParcelable(r8, r6)
            android.os.Bundle r3 = r10.getBundle(r9)
            if (r3 == 0) goto Lac
            r14.putAll(r3)
        Lac:
            android.content.Intent r3 = r0.f14626c
            r3.putExtra(r9, r14)
            java.util.Iterator r14 = r7.iterator()
        Lb5:
            boolean r3 = r14.hasNext()
            if (r3 == 0) goto Lea
            java.lang.Object r3 = r14.next()
            int r6 = r2 + 1
            if (r2 < 0) goto Le6
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r11 == 0) goto Ld2
            java.lang.Object r2 = r11.get(r2)
            android.os.Bundle r2 = (android.os.Bundle) r2
            goto Ld3
        Ld2:
            r2 = r5
        Ld3:
            java.util.ArrayList r7 = r0.f14628e
            O4.F$a r8 = new O4.F$a
            r8.<init>(r3, r2)
            r7.add(r8)
            O4.H r2 = r0.f14627d
            if (r2 == 0) goto Le4
            r0.c()
        Le4:
            r2 = r6
            goto Lb5
        Le6:
            p042bi.o.z()
            throw r5
        Lea:
            k2.x r14 = r0.a()
            r14.f()
            r1.finish()
            return r4
        Lf5:
            O4.G r6 = r3.f()
            kotlin.jvm.internal.l.d(r6)
            R4.o r7 = r6.f14633b
            int r7 = r7.f16919e
            O4.H r6 = r6.f14634c
        L102:
            if (r6 == 0) goto L19e
            R4.q r10 = r6.f14644g
            int r10 = r10.f16926c
            R4.o r11 = r6.f14633b
            if (r10 == r7) goto L198
            kotlin.Pair[] r6 = new kotlin.Pair[r2]
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r6, r2)
            kotlin.Pair[] r2 = (kotlin.Pair[]) r2
            android.os.Bundle r2 = p352r2.c.a(r2)
            if (r1 == 0) goto L16b
            android.content.Intent r6 = r1.getIntent()
            if (r6 == 0) goto L16b
            android.content.Intent r6 = r1.getIntent()
            android.net.Uri r6 = r6.getData()
            if (r6 == 0) goto L16b
            android.content.Intent r6 = r1.getIntent()
            java.lang.String r7 = "getIntent(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            r2.putParcelable(r8, r6)
            O4.H r3 = r3.i()
            android.content.Intent r6 = r1.getIntent()
            kotlin.jvm.internal.l.f(r6, r7)
            Ei.S r7 = new Ei.S
            android.net.Uri r8 = r6.getData()
            java.lang.String r10 = r6.getAction()
            java.lang.String r6 = r6.getType()
            r7.<init>(r8, r10, r6, r0)
            O4.G$b r0 = r3.A(r7, r3)
            if (r0 == 0) goto L15b
            android.os.Bundle r3 = r0.f14638b
            goto L15c
        L15b:
            r3 = r5
        L15c:
            if (r3 == 0) goto L16b
            O4.G r3 = r0.f14637a
            android.os.Bundle r0 = r0.f14638b
            android.os.Bundle r0 = r3.d(r0)
            if (r0 == 0) goto L16b
            r2.putAll(r0)
        L16b:
            O4.F r0 = new O4.F
            r0.<init>(r14)
            int r14 = r11.f16919e
            java.util.ArrayList r3 = r0.f14628e
            r3.clear()
            O4.F$a r6 = new O4.F$a
            r6.<init>(r14, r5)
            r3.add(r6)
            O4.H r14 = r0.f14627d
            if (r14 == 0) goto L186
            r0.c()
        L186:
            android.content.Intent r14 = r0.f14626c
            r14.putExtra(r9, r2)
            k2.x r14 = r0.a()
            r14.f()
            if (r1 == 0) goto L197
            r1.finish()
        L197:
            return r4
        L198:
            int r7 = r11.f16919e
            O4.H r6 = r6.f14634c
            goto L102
        L19e:
            return r2
        L19f:
            bi.l<O4.s> r14 = r3.f16894f
            boolean r14 = r14.isEmpty()
            if (r14 == 0) goto L1a8
            return r2
        L1a8:
            O4.G r14 = r3.f()
            kotlin.jvm.internal.l.d(r14)
            R4.o r14 = r14.f14633b
            int r14 = r14.f16919e
            boolean r14 = r3.l(r14, r4)
            return r14
    }

    public final void g(int r1, boolean r2) {
            r0 = this;
            R4.m r0 = r0.f14735b
            r0.l(r1, r2)
            return
    }

    public final void h(O4.C1812w.b r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            R4.m r1 = r1.f14735b
            r1.getClass()
            java.util.ArrayList r1 = r1.f16903p
            r1.remove(r2)
            return
    }
}
