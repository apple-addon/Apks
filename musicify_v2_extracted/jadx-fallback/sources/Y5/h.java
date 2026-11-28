package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p198j6.h, p252m1.M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qj.y0 f26751a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f26752a;

        public a(p252m1.y0 r1) {
                r0 = this;
                r0.f26752a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(m1.y0.a r2) {
                r1 = this;
                m1.y0$a r2 = (m1.y0.a) r2
                m1.y0 r1 = r1.f26752a
                r0 = 0
                m1.y0.a.i(r2, r1, r0, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public h() {
            r3 = this;
            r3.<init>()
            long r0 = Y5.w.f26787a
            O1.a r2 = new O1.a
            r2.<init>(r0)
            Qj.y0 r0 = Qj.z0.a(r2)
            r3.f26751a = r0
            return
    }

    @Override // p198j6.h
    public final java.lang.Object a(X5.k r2) {
            r1 = this;
            Y5.i r0 = new Y5.i
            Qj.y0 r1 = r1.f26751a
            r0.<init>(r1)
            java.lang.Object r1 = com.apple.android.music.library3.Q0.v(r0, r2)
            return r1
    }

    @Override // p252m1.M
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r3, p252m1.Z r4, long r5) {
            r2 = this;
            O1.a r0 = new O1.a
            r0.<init>(r5)
            Qj.y0 r2 = r2.f26751a
            r2.getClass()
            r1 = 0
            r2.j(r1, r0)
            m1.y0 r2 = r4.z(r5)
            int r4 = r2.f65019a
            int r5 = r2.f65020b
            Y5.h$a r6 = new Y5.h$a
            r6.<init>(r2)
            bi.y r2 = p042bi.y.f36259a
            m1.b0 r2 = r3.G0(r4, r5, r2, r6)
            return r2
    }
}
