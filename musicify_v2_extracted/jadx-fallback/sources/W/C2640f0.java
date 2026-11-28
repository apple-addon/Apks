package W;

/* JADX INFO: renamed from: W.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2640f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.G0 f24493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<? super W.A0, kotlin.Unit> f24494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ad.c f24495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public W.D0 f24496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24499g;

    /* JADX INFO: renamed from: W.f0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements W.A0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f24501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ W.C2640f0 f24502c;

        public a(W.C2640f0 r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f24502c = r1
                r0.f24500a = r2
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f24501b = r1
                return
        }

        @Override // W.A0
        public final void a(int r8) {
                r7 = this;
                W.f0 r0 = r7.f24502c
                W.D0 r2 = r0.f24496d
                if (r2 != 0) goto L7
                return
            L7:
                java.util.ArrayList r7 = r7.f24501b
                W.D0$a r1 = new W.D0$a
                W.G0 r3 = r2.f24371c
                boolean r4 = r3 instanceof W.I0
                if (r4 == 0) goto L15
                W.I0 r3 = (W.I0) r3
            L13:
                r5 = r3
                goto L17
            L15:
                r3 = 0
                goto L13
            L17:
                r6 = 0
                Ad.c r4 = r0.f24495c
                r3 = r8
                r1.<init>(r2, r3, r4, r5, r6)
                r7.add(r1)
                return
        }

        @Override // W.A0
        public final int b() {
                r0 = this;
                int r0 = r0.f24500a
                return r0
        }
    }

    /* JADX INFO: renamed from: W.f0$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void c();

        void cancel();
    }

    /* JADX INFO: renamed from: W.f0$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        long a(int r1);

        int b();
    }

    public C2640f0() {
            r2 = this;
            r2.<init>()
            Ad.c r0 = new Ad.c
            r1 = 1
            r0.<init>(r1)
            r2.f24495c = r0
            r0 = -1
            r2.f24497e = r0
            r2.f24498f = r0
            return
    }

    @p020ai.InterfaceC2824d
    public C2640f0(W.G0 r1, p308oi.l<? super W.A0, kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.f24493a = r1
            r0.f24494b = r2
            return
    }

    public final W.C2640f0.b a(int r9, long r10, boolean r12, p308oi.l<? super W.C2640f0.c, kotlin.Unit> r13) {
            r8 = this;
            W.D0 r1 = r8.f24496d
            if (r1 == 0) goto L3b
            W.D0$a r0 = new W.D0$a
            W.G0 r6 = r1.f24371c
            boolean r7 = r6 instanceof W.I0
            if (r7 == 0) goto L11
            r2 = r6
            W.I0 r2 = (W.I0) r2
        Lf:
            r4 = r2
            goto L13
        L11:
            r2 = 0
            goto Lf
        L13:
            Ad.c r3 = r8.f24495c
            r2 = r9
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            O1.a r8 = new O1.a
            r8.<init>(r10)
            r0.f24377e = r8
            if (r7 == 0) goto L31
            if (r12 == 0) goto L2b
            W.I0 r6 = (W.I0) r6
            r6.c(r0)
            goto L34
        L2b:
            W.I0 r6 = (W.I0) r6
            r6.b(r0)
            goto L34
        L31:
            r6.a(r0)
        L34:
            long r8 = (long) r2
            java.lang.String r10 = "compose:lazy:schedule_prefetch:index"
            android.os.Trace.setCounter(r10, r8)
            return r0
        L3b:
            W.f r8 = W.C2639f.f24492a
            return r8
    }
}
