package p439vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends Z2.AbstractC2753f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p439vc.g f77621c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f77622d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Z2.k1.a f77623e = null;

    static {
            vc.g r0 = new vc.g
            r0.<init>()
            p439vc.g.f77621c = r0
            java.lang.Class<vc.g> r0 = p439vc.g.class
            java.lang.String r0 = r0.getSimpleName()
            p439vc.g.f77622d = r0
            Z2.k1$a r0 = Z2.k1.a.f27794a
            p439vc.g.f77623e = r0
            return
    }

    public g() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    @Override // Z2.AbstractC2753f0
    public final Z2.k1 c() {
            r0 = this;
            Z2.k1$a r0 = p439vc.g.f77623e
            return r0
    }

    @Override // Z2.AbstractC2753f0
    public final void d(android.content.Context r2, X2.r r3, int r4, java.lang.Throwable r5) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "glanceId"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r5, r0)
            mc.O r0 = p263mc.O.f65263a
            r0.getClass()
            java.lang.String r0 = p439vc.g.f77622d
            p263mc.O.i(r0, r5)
            super.d(r2, r3, r4, r5)
            return
    }

    @Override // Z2.AbstractC2753f0
    public final p129fi.a e(android.content.Context r6, X2.r r7, p150gi.c r8) {
            r5 = this;
            boolean r0 = r8 instanceof p439vc.d
            if (r0 == 0) goto L13
            r0 = r8
            vc.d r0 = (p439vc.d) r0
            int r1 = r0.f77612d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f77612d = r1
            goto L18
        L13:
            vc.d r0 = new vc.d
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r5 = r0.f77610b
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f77612d
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L39
            if (r1 == r4) goto L33
            if (r1 == r2) goto L2f
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p020ai.r.b(r5)
            goto L7c
        L33:
            android.content.Context r6 = r0.f77609a
            p020ai.r.b(r5)
            goto L62
        L39:
            p020ai.r.b(r5)
            Z2.j0 r5 = new Z2.j0
            r5.<init>(r6)
            Z2.C2761j0.b(r7)
            mc.O r5 = p263mc.O.f65263a
            r5.getClass()
            java.lang.String r5 = "tag"
            java.lang.String r1 = p439vc.g.f77622d
            kotlin.jvm.internal.l.g(r1, r5)
            Xj.b r5 = Xj.b.f26480b
            vc.f r1 = new vc.f
            r1.<init>(r6, r7, r3)
            r0.f77609a = r6
            r0.f77612d = r4
            java.lang.Object r5 = Nj.C1699g.f(r5, r1, r0)
            if (r5 != r8) goto L62
            goto L7b
        L62:
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            vc.e r7 = new vc.e
            r7.<init>(r6, r5)
            H0.h r5 = new H0.h
            r6 = 1935936741(0x73640ce5, float:1.8068012E31)
            r5.<init>(r6, r7, r4)
            r0.f77609a = r3
            r0.f77612d = r2
            fi.a r5 = Z2.C2759i0.a(r5, r0)
            if (r5 != r8) goto L7c
        L7b:
            return r8
        L7c:
            ai.h r5 = new ai.h
            r5.<init>()
            throw r5
    }
}
