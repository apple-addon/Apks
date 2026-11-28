package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13887d;

    public /* synthetic */ T0(java.util.List r1, p202ja.E0 r2, O0.i r3, int r4) {
            r0 = this;
            r4 = 1
            r0.f13884a = r4
            r0.<init>()
            r0.f13885b = r1
            r0.f13886c = r2
            r0.f13887d = r3
            return
    }

    public /* synthetic */ T0(kotlin.jvm.internal.C r2, O.m1 r3, O.B0 r4) {
            r1 = this;
            r0 = 0
            r1.f13884a = r0
            r1.<init>()
            r1.f13885b = r2
            r1.f13886c = r3
            r1.f13887d = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f13884a
            switch(r0) {
                case 0: goto L23;
                default: goto L5;
            }
        L5:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r5 = 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r0 = r3.f13886c
            ja.E0 r0 = (p202ja.E0) r0
            java.lang.Object r1 = r3.f13887d
            O0.i r1 = (O0.i) r1
            java.lang.Object r3 = r3.f13885b
            java.util.List r3 = (java.util.List) r3
            p263mc.L.b(r3, r0, r1, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L23:
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            java.lang.Float r5 = (java.lang.Float) r5
            r5.getClass()
            java.lang.Object r5 = r3.f13885b
            kotlin.jvm.internal.C r5 = (kotlin.jvm.internal.C) r5
            float r0 = r5.f62966a
            float r4 = r4 - r0
            java.lang.Object r0 = r3.f13886c
            O.m1 r0 = (O.m1) r0
            float r4 = r0.d(r4)
            long r1 = r0.h(r4)
            java.lang.Object r3 = r3.f13887d
            O.B0 r3 = (O.B0) r3
            long r3 = r3.a(r1)
            float r3 = r0.g(r3)
            float r3 = r0.d(r3)
            float r4 = r5.f62966a
            float r4 = r4 + r3
            r5.f62966a = r4
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
