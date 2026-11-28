package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class V implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21243d;

    public /* synthetic */ V(java.io.Serializable r1, java.lang.Object r2, int r3, int r4) {
            r0 = this;
            r0.f21240a = r4
            r0.f21242c = r1
            r0.f21243d = r2
            r0.f21241b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ V(p242la.C5328d r2, int r3, com.apple.android.music.mediaapi.models.internals.Relationship r4) {
            r1 = this;
            r0 = 3
            r1.f21240a = r0
            r1.<init>()
            r1.f21242c = r2
            r1.f21241b = r3
            r1.f21243d = r4
            return
    }

    public /* synthetic */ V(p308oi.a r1, Ta.AbstractC2383h r2, int r3, int r4) {
            r0 = this;
            r4 = 0
            r0.f21240a = r4
            r0.<init>()
            r0.f21242c = r1
            r0.f21243d = r2
            r0.f21241b = r3
            return
    }

    public /* synthetic */ V(p446w0.N4 r2, O0.i r3, int r4) {
            r1 = this;
            r0 = 4
            r1.f21240a = r0
            H0.h r0 = p446w0.C6505u0.f79792a
            r1.<init>()
            r1.f21242c = r2
            r1.f21243d = r3
            r1.f21241b = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            java.lang.Object r0 = r4.f21243d
            java.lang.Object r1 = r4.f21242c
            int r2 = r4.f21241b
            int r4 = r4.f21240a
            switch(r4) {
                case 0: goto L6d;
                case 1: goto L56;
                case 2: goto L45;
                case 3: goto L24;
                default: goto Lb;
            }
        Lb:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r4 = r2 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            H0.h r6 = p446w0.C6505u0.f79792a
            w0.N4 r1 = (p446w0.N4) r1
            O0.i r0 = (O0.i) r0
            p446w0.T4.a(r1, r0, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L24:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r4 = r5.intValue()
            java.util.List r6 = (java.util.List) r6
            java.lang.String r3 = "list"
            kotlin.jvm.internal.l.g(r6, r3)
            la.d r1 = (p242la.C5328d) r1
            la.c0 r1 = r1.f63900i
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r4 = r6.get(r4)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            r1.invoke(r2, r0, r4, r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L45:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r4 = r6.intValue()
            O0.i r0 = (O0.i) r0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.Unit r4 = com.apple.mediaservices.amsuikit.pageview.controls.SMSInputKt.a(r1, r0, r2, r5, r4)
            return r4
        L56:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.intValue()
            r4 = r2 | 1
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            kotlin.Pair r1 = (kotlin.Pair) r1
            Ta.r r0 = (Ta.r) r0
            Va.u.d(r1, r0, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L6d:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r4 = 7
            int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
            Ta.h r0 = (Ta.AbstractC2383h) r0
            oi.a r1 = (p308oi.a) r1
            Ta.a0.a(r1, r0, r2, r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
