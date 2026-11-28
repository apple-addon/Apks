package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class R1 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34354b;

    public /* synthetic */ R1(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f34353a = r2
            r0.f34354b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ R1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f34353a = r2
            r0.f34354b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r0 = r4.f34353a
            switch(r0) {
                case 0: goto L75;
                case 1: goto L5f;
                case 2: goto L48;
                case 3: goto L18;
                default: goto L5;
            }
        L5:
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Object r4 = r4.f34354b
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            r4.setValue(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L18:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r0 = r6 & 3
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L29
            r0 = r3
            goto L2a
        L29:
            r0 = r2
        L2a:
            r6 = r6 & r3
            boolean r6 = r5.s(r6, r0)
            if (r6 == 0) goto L42
            java.lang.Object r4 = r4.f34354b
            q0.E0 r4 = (p331q0.E0) r4
            kotlin.jvm.internal.l.d(r4)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            H0.h r0 = p331q0.C5788v.f69301a
            r0.invoke(r4, r5, r6)
            goto L45
        L42:
            r5.I()
        L45:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L48:
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.intValue()
            java.util.List r6 = (java.util.List) r6
            java.lang.String r0 = "entitiesInShelf"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 0
            java.lang.Object r4 = r4.f34354b
            oi.q r4 = (p308oi.q) r4
            r4.invoke(r5, r6, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L5f:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r6 = 7
            int r6 = com.apple.android.music.library3.librarypin.o.m(r6)
            java.lang.Object r4 = r4.f34354b
            com.apple.android.music.library.fragments.h r4 = (com.apple.android.music.library.fragments.C3625h) r4
            r4.a(r5, r6)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L75:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r6 = 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r6)
            java.lang.Object r4 = r4.f34354b
            b0.T1 r4 = (p024b0.T1) r4
            r4.a(r5, r6)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
