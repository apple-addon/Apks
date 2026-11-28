package K;

/* JADX INFO: renamed from: K.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1567x implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9826c;

    public /* synthetic */ C1567x(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f9824a = r2
            r0.f9825b = r1
            r0.f9826c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            int r0 = r5.f9824a
            switch(r0) {
                case 0: goto L91;
                case 1: goto L6e;
                case 2: goto L5a;
                case 3: goto L2a;
                case 4: goto L1a;
                default: goto L5;
            }
        L5:
            x0.F r0 = new x0.F
            java.lang.Object r1 = r5.f9826c
            w0.i6 r1 = (p446w0.i6) r1
            r2 = 0
            r0.<init>(r1, r2)
            r1 = 3
            java.lang.Object r5 = r5.f9825b
            Nj.G r5 = (Nj.G) r5
            Nj.C1699g.c(r5, r2, r2, r0, r1)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        L1a:
            java.lang.Object r0 = r5.f9825b
            N8.d r0 = (N8.d) r0
            if (r0 == 0) goto L27
            java.lang.Object r5 = r5.f9826c
            java.lang.String r5 = (java.lang.String) r5
            r0.j(r5)
        L27:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L2a:
            java.lang.Object r0 = r5.f9825b
            g0.b r0 = (p132g0.C4984b) r0
            Y9.i r1 = r0.f58398g
            Sb.G2 r2 = new Sb.G2
            java.lang.Object r5 = r5.f9826c
            i0.h r5 = (p172i0.h) r5
            r3 = 3
            r2.<init>(r0, r3, r5)
            kotlin.jvm.internal.F r5 = new kotlin.jvm.internal.F
            r5.<init>()
            L1.i r3 = new L1.i
            r4 = 4
            r3.<init>(r5, r4, r2)
            M0.t r0 = r0.f58396e
            java.lang.String r2 = "positioner"
            r0.c(r2, r1, r3)
            T r5 = r5.f62969a
            if (r5 == 0) goto L53
            U0.d r5 = (U0.d) r5
            return r5
        L53:
            java.lang.String r5 = "result"
            kotlin.jvm.internal.l.m(r5)
            r5 = 0
            throw r5
        L5a:
            java.lang.Object r0 = r5.f9826c
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r5 = r5.f9825b
            oi.l r5 = (p308oi.l) r5
            r5.invoke(r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L6e:
            java.lang.Object r0 = r5.f9825b
            Y9.f r0 = (Y9.f) r0
            java.lang.String r1 = r0.f26820a
            java.util.AbstractSet r0 = r0.f26822c
            java.util.Iterator r0 = r0.iterator()
        L7a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L8e
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r1 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r1
            java.lang.Object r2 = r5.f9826c
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r1)
            goto L7a
        L8e:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L91:
            java.lang.Object r0 = r5.f9825b
            K.y r0 = (K.C1569y) r0
            V0.f0 r1 = r0.f9840T
            java.lang.Object r5 = r5.f9826c
            o1.H r5 = (p291o1.H) r5
            X0.a r2 = r5.f66522a
            long r2 = r2.c()
            O1.n r4 = r5.getLayoutDirection()
            V0.U r5 = r1.a(r2, r4, r5)
            r0.f9845Y = r5
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
