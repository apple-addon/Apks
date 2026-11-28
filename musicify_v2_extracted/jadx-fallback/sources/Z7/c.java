package Z7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p522zh.o<java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ah.b f28232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f28233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z7.d.a f28234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f28235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f28236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ I3.C1300v f28237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Z7.d f28238g;

    public c(Z7.d r1, java.util.ArrayList r2, Z7.d.a r3, int r4, int r5, I3.C1300v r6) {
            r0 = this;
            r0.<init>()
            r0.f28238g = r1
            r0.f28233b = r2
            r0.f28234c = r3
            r0.f28235d = r4
            r0.f28236e = r5
            r0.f28237f = r6
            return
    }

    @Override // p522zh.o
    public final void a(Ah.b r1) {
            r0 = this;
            r0.f28232a = r1
            return
    }

    @Override // p522zh.o
    public final void onError(java.lang.Throwable r4) {
            r3 = this;
            com.apple.android.music.common.D0 r0 = new com.apple.android.music.common.D0     // Catch: java.lang.Throwable -> L10
            r0.<init>()     // Catch: java.lang.Throwable -> L10
            I3.v r1 = r3.f28237f     // Catch: java.lang.Throwable -> L10
            r0.f40435a = r1     // Catch: java.lang.Throwable -> L10
            com.apple.android.music.common.D0$a r0 = r0.a()     // Catch: java.lang.Throwable -> L10
            r0.accept(r4)     // Catch: java.lang.Throwable -> L10
        L10:
            java.util.List r4 = java.util.Collections.EMPTY_LIST
            Z7.d r0 = r3.f28238g
            int r1 = r3.f28235d
            int r2 = r3.f28236e
            java.util.List r4 = r0.r(r1, r2, r4)
            Z7.d$a r3 = r3.f28234c
            r3.b(r4)
            return
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(java.lang.Object r7) {
            r6 = this;
            java.util.Map r7 = (java.util.Map) r7
            java.util.ArrayList r0 = r6.f28233b
            Z7.d r1 = r6.f28238g
            r1.getClass()     // Catch: java.lang.Exception -> L58
            java.util.Set r2 = r7.keySet()     // Catch: java.lang.Exception -> L58
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> L58
        L11:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> L58
            if (r3 == 0) goto L30
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> L58
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L58
            java.lang.Object r4 = r7.get(r3)     // Catch: java.lang.Exception -> L58
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4     // Catch: java.lang.Exception -> L58
            java.util.HashMap<java.lang.String, com.apple.android.music.model.CollectionItemView> r5 = r1.f28242e     // Catch: java.lang.Exception -> L58
            r5.put(r3, r4)     // Catch: java.lang.Exception -> L58
            java.lang.String r3 = Z7.d.k(r4)     // Catch: java.lang.Exception -> L58
            r5.put(r3, r4)     // Catch: java.lang.Exception -> L58
            goto L11
        L30:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L58
            r2.<init>(r0)     // Catch: java.lang.Exception -> L58
            java.util.Set r7 = r7.keySet()     // Catch: java.lang.Exception -> L58
            r2.removeAll(r7)     // Catch: java.lang.Exception -> L58
            Z6.f r7 = r1.f28240c     // Catch: java.lang.Exception -> L58
            Z7.d.i(r1, r7, r2)     // Catch: java.lang.Exception -> L58
            Z7.d$a r7 = r6.f28234c     // Catch: java.lang.Exception -> L58
            int r2 = r6.f28235d     // Catch: java.lang.Exception -> L58
            int r3 = r6.f28236e     // Catch: java.lang.Exception -> L58
            java.util.ArrayList r0 = r1.q(r0)     // Catch: java.lang.Exception -> L58
            java.util.List r0 = r1.r(r2, r3, r0)     // Catch: java.lang.Exception -> L58
            r7.b(r0)     // Catch: java.lang.Exception -> L58
            Ah.b r7 = r6.f28232a     // Catch: java.lang.Exception -> L58
            r7.dispose()     // Catch: java.lang.Exception -> L58
            return
        L58:
            r7 = move-exception
            Ah.b r6 = r6.f28232a
            if (r6 == 0) goto L65
            boolean r6 = r6.e()
            if (r6 == 0) goto L64
            goto L65
        L64:
            throw r7
        L65:
            return
    }
}
