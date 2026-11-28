package p153h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends p291o1.AbstractC5575m implements p291o1.InterfaceC5565h, p291o1.InterfaceC5584t {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p308oi.p<? super U0.c, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> f58980Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p506z0.C0 f58981T;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p153h0.g f58982a;

        /* JADX INFO: renamed from: h0.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C0698a extends kotlin.jvm.internal.C5267k implements p308oi.l<U0.c, kotlin.Unit> {
            @Override // p308oi.l
            public final kotlin.Unit invoke(U0.c r8) {
                    r7 = this;
                    U0.c r8 = (U0.c) r8
                    long r2 = r8.f21743a
                    java.lang.Object r7 = r7.receiver
                    r1 = r7
                    h0.g r1 = (p153h0.g) r1
                    r1.getClass()
                    z0.T r7 = p172i0.j.f59406a
                    java.lang.Object r7 = p291o1.C5567i.a(r1, r7)
                    r4 = r7
                    i0.i r4 = (p172i0.i) r4
                    if (r4 != 0) goto L18
                    goto L2c
                L18:
                    h0.g$b r5 = new h0.g$b
                    r5.<init>(r1, r2)
                    Nj.G r7 = r1.f2()
                    h0.h r0 = new h0.h
                    r6 = 0
                    r0.<init>(r1, r2, r4, r5, r6)
                    r8 = 3
                    r1 = 0
                    Nj.C1699g.c(r7, r1, r1, r0, r8)
                L2c:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public a(p153h0.g r1) {
                r0 = this;
                r0.<init>()
                r0.f58982a = r1
                return
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final java.lang.Object invoke(p173i1.E r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                r7 = this;
                h0.g$a$a r0 = new h0.g$a$a
                h0.g r2 = r7.f58982a
                java.lang.String r5 = "tryShowContextMenu-k-4lQ0M(J)V"
                r6 = 0
                r1 = 1
                java.lang.Class<h0.g> r3 = p153h0.g.class
                java.lang.String r4 = "tryShowContextMenu"
                r0.<init>(r1, r2, r3, r4, r5, r6)
                f0.b r7 = new f0.b
                r1 = 0
                r7.<init>(r0, r1)
                java.lang.Object r7 = O.C1755i0.b(r8, r7, r9)
                fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
                if (r7 != r8) goto L1e
                goto L20
            L1e:
                kotlin.Unit r7 = kotlin.Unit.f62964a
            L20:
                if (r7 != r8) goto L23
                return r7
            L23:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements p172i0.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f58983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p153h0.g f58984b;

        public b(p153h0.g r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f58984b = r1
                r0.f58983a = r2
                return
        }

        @Override // p172i0.h
        public final U0.d I(p252m1.A r3) {
                r2 = this;
                long r2 = r2.N(r3)
                r0 = 0
                U0.d r2 = L0.a.e(r2, r0)
                return r2
        }

        @Override // p172i0.h
        public final long N(p252m1.A r4) {
                r3 = this;
                h0.g r0 = r3.f58984b
                z0.C0 r0 = r0.f58981T
                java.lang.Object r0 = r0.getValue()
                m1.A r0 = (p252m1.A) r0
                if (r0 == 0) goto L13
                long r1 = r3.f58983a
                long r3 = r4.q(r0, r1)
                return r3
            L13:
                java.lang.String r3 = "Tried to open context menu before the anchor was placed."
                R.d.d(r3)
                ai.h r3 = new ai.h
                r3.<init>()
                throw r3
        }

        @Override // p172i0.h
        public final p090e0.c Y() {
                r0 = this;
                h0.g r0 = r0.f58984b
                e0.c r0 = p153h0.j.a(r0)
                return r0
        }
    }

    public g(p308oi.p<? super U0.c, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3) {
            r2 = this;
            r2.<init>()
            r2.f58980Q = r3
            z0.v0 r3 = p506z0.C7004v0.f86196a
            z0.C0 r0 = new z0.C0
            r1 = 0
            r0.<init>(r1, r3)
            r2.f58981T = r0
            h0.g$a r3 = new h0.g$a
            r3.<init>(r2)
            i1.T r3 = p173i1.M.a(r3)
            r2.r2(r3)
            return
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(p291o1.AbstractC5558d0 r1) {
            r0 = this;
            z0.C0 r0 = r0.f58981T
            r0.setValue(r1)
            return
    }
}
