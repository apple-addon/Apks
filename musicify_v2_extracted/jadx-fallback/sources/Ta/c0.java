package Ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f21277c;

    public /* synthetic */ c0(Ta.C2392q r1, Ta.C2388m r2, int r3) {
            r0 = this;
            r3 = 0
            r0.f21275a = r3
            r0.<init>()
            r0.f21276b = r1
            r0.f21277c = r2
            return
    }

    public /* synthetic */ c0(kotlin.jvm.internal.C r2, X.N r3) {
            r1 = this;
            r0 = 1
            r1.f21275a = r0
            r1.<init>()
            r1.f21276b = r2
            r1.f21277c = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f21275a
            switch(r0) {
                case 0: goto L29;
                default: goto L5;
            }
        L5:
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            java.lang.Float r3 = (java.lang.Float) r3
            r3.getClass()
            java.lang.Object r3 = r1.f21276b
            kotlin.jvm.internal.C r3 = (kotlin.jvm.internal.C) r3
            float r0 = r3.f62966a
            float r2 = r2 - r0
            java.lang.Object r1 = r1.f21277c
            X.N r1 = (X.N) r1
            O.O0 r1 = r1.f25206a
            float r1 = r1.c(r2)
            float r2 = r3.f62966a
            float r2 = r2 + r1
            r3.f62966a = r2
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L29:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r0 = r1.f21276b
            Ta.q r0 = (Ta.C2392q) r0
            java.lang.Object r1 = r1.f21277c
            Ta.m r1 = (Ta.C2388m) r1
            Ta.j0.b(r0, r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
