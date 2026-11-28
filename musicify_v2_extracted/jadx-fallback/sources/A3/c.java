package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A3.c.a f166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.InterfaceC1001t f167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f168d;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final A3.c.b f169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C3.InterfaceC1001t f170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ A3.c f171c;

        public a(A3.c r1, C3.InterfaceC1001t r2, A3.c.b r3) {
                r0 = this;
                r0.f171c = r1
                r0.<init>()
                r0.f170b = r2
                r0.f169a = r3
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r1, android.content.Intent r2) {
                r0 = this;
                java.lang.String r1 = "android.media.AUDIO_BECOMING_NOISY"
                java.lang.String r2 = r2.getAction()
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L17
                A3.b r1 = new A3.b
                r2 = 0
                r1.<init>(r0, r2)
                C3.t r0 = r0.f170b
                r0.post(r1)
            L17:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    public c(android.content.Context r1, android.os.Looper r2, android.os.Looper r3, A3.c.b r4, C3.Q r5) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f165a = r1
            r1 = 0
            C3.S r2 = r5.createHandler(r2, r1)
            r0.f167c = r2
            A3.c$a r2 = new A3.c$a
            C3.S r1 = r5.createHandler(r3, r1)
            r2.<init>(r0, r1, r4)
            r0.f166b = r2
            return
    }

    @android.annotation.SuppressLint({"UnprotectedReceiver"})
    public final void a() {
            r2 = this;
            boolean r0 = r2.f168d
            if (r0 != 0) goto L5
            return
        L5:
            A3.a r0 = new A3.a
            r1 = 0
            r0.<init>(r2, r1)
            C3.t r1 = r2.f167c
            r1.post(r0)
            r0 = 0
            r2.f168d = r0
            return
    }
}
