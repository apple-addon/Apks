package p024b0;

/* JADX INFO: renamed from: b0.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3026n0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34613b;

    public /* synthetic */ C3026n0(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f34612a = r2
            r0.f34613b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ C3026n0(p308oi.q r2) {
            r1 = this;
            r0 = 3
            r1.f34612a = r0
            r1.<init>()
            r1.f34613b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f34612a
            switch(r0) {
                case 0: goto L48;
                case 1: goto L32;
                case 2: goto L1c;
                default: goto L5;
            }
        L5:
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.intValue()
            java.util.List r3 = (java.util.List) r3
            java.lang.String r0 = "entitiesInShelf"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            java.lang.Object r1 = r1.f34613b
            oi.q r1 = (p308oi.q) r1
            r1.invoke(r2, r3, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1c:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r1 = r1.f34613b
            z1.c r1 = (p507z1.C7015c) r1
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.e(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L32:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r1 = r1.f34613b
            H0.h r1 = (H0.h) r1
            p036bc.e.a(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L48:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r1 = r1.f34613b
            p0.p0 r1 = (p311p0.p0) r1
            p024b0.B0.d(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
