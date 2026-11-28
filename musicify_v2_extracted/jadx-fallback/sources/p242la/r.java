package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f64141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f64142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f64143d;

    public /* synthetic */ r(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f64140a = r2
            r0.f64142c = r3
            r0.f64143d = r4
            r0.f64141b = r1
            r0.<init>()
            return
    }

    public /* synthetic */ r(java.util.ArrayList r1, java.lang.String r2, int r3, int r4) {
            r0 = this;
            r3 = 2
            r0.f64140a = r3
            r0.<init>()
            r0.f64142c = r1
            r0.f64143d = r2
            r0.f64141b = r4
            return
    }

    public /* synthetic */ r(p242la.C5328d r2, int r3, com.apple.android.music.mediaapi.models.internals.Relationship r4) {
            r1 = this;
            r0 = 0
            r1.f64140a = r0
            r1.<init>()
            r1.f64142c = r2
            r1.f64141b = r3
            r1.f64143d = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f64140a
            switch(r0) {
                case 0: goto L5b;
                case 1: goto L3e;
                case 2: goto L22;
                default: goto L5;
            }
        L5:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.intValue()
            int r5 = r3.f64141b
            r5 = r5 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r0 = r3.f64142c
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.lang.Object r3 = r3.f64143d
            oi.a r3 = (p308oi.a) r3
            com.apple.android.music.replayinapp.e.b(r0, r3, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L22:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r5 = 7
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r0 = r3.f64143d
            java.lang.String r0 = (java.lang.String) r0
            int r1 = r3.f64141b
            java.lang.Object r3 = r3.f64142c
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            p421uc.G.e(r3, r0, r4, r5, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L3e:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.intValue()
            int r5 = r3.f64141b
            r5 = r5 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r0 = r3.f64142c
            mh.w r0 = (p268mh.C5525w) r0
            java.lang.Object r3 = r3.f64143d
            la.c r3 = (p242la.C5325c) r3
            p242la.C5365p0.b(r0, r3, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L5b:
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r0 = r4.intValue()
            java.util.List r5 = (java.util.List) r5
            java.lang.String r1 = "list"
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.Object r1 = r3.f64142c
            la.d r1 = (p242la.C5328d) r1
            la.c0 r1 = r1.f63900i
            int r2 = r3.f64141b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r5 = r5.get(r0)
            java.lang.Object r3 = r3.f64143d
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            r1.invoke(r2, r3, r5, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
