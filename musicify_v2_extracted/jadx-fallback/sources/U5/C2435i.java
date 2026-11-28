package U5;

/* JADX INFO: renamed from: U5.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2435i implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22142c;

    public /* synthetic */ C2435i(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f22140a = r2
            r0.f22141b = r1
            r0.f22142c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f22140a
            switch(r0) {
                case 0: goto L6e;
                case 1: goto L56;
                default: goto L5;
            }
        L5:
            z0.S r4 = (p506z0.S) r4
            java.lang.String r0 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r4, r0)
            N8.c$b r4 = new N8.c$b
            r4.<init>()
            java.lang.Object r0 = r3.f22141b
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.String r1 = r0.getId()
            r4.f13233a = r1
            java.lang.String r1 = "ShelfItem"
            r4.f13234b = r1
            N8.c$c r1 = N8.c.Companion
            int r2 = r0.getContentType()
            r1.getClass()
            java.lang.String r1 = N8.c.C0128c.a(r2)
            r4.f13235c = r1
            java.lang.String r1 = r0.getKind()
            r4.f13241i = r1
            long r1 = java.lang.System.currentTimeMillis()
            r4.b(r1)
            java.lang.String r0 = r0.getTitle()
            r4.f13240h = r0
            java.lang.Object r3 = r3.f22142c
            N8.d r3 = (N8.d) r3
            if (r3 == 0) goto L4f
            N8.c r4 = r4.a()
            r0 = 0
            r3.k(r4, r0)
        L4f:
            S1.o r3 = new S1.o
            r4 = 1
            r3.<init>(r4)
            return r3
        L56:
            java.lang.Object r4 = r3.f22141b
            java.util.concurrent.atomic.AtomicBoolean r4 = (java.util.concurrent.atomic.AtomicBoolean) r4
            r0 = 0
            r1 = 1
            boolean r4 = r4.compareAndSet(r0, r1)
            if (r4 == 0) goto L6b
            kotlin.Unit r4 = kotlin.Unit.f62964a
            java.lang.Object r3 = r3.f22142c
            Pj.c r3 = (Pj.c) r3
            r3.e(r4)
        L6b:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L6e:
            o5.a r4 = (p295o5.a) r4
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r0 = r3.f22141b
            U5.j r0 = (U5.C2436j) r0
            U5.j$a r0 = r0.f22144b
            java.lang.Object r3 = r3.f22142c
            U5.g r3 = (U5.C2433g) r3
            r0.insert(r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
