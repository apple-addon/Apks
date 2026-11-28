package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class H0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f36717c;

    public /* synthetic */ H0(com.apple.android.music.mediaapi.models.MediaEntity r2, p308oi.l r3) {
            r1 = this;
            r0 = 1
            r1.f36715a = r0
            r1.<init>()
            r1.f36716b = r3
            r1.f36717c = r2
            return
    }

    public /* synthetic */ H0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f36715a = r2
            r0.f36717c = r1
            r0.f36716b = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f36715a
            switch(r0) {
                case 0: goto L41;
                case 1: goto L33;
                case 2: goto L22;
                case 3: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f36717c
            com.apple.android.music.replayinapp.ReplayRoomFragment r0 = (com.apple.android.music.replayinapp.ReplayRoomFragment) r0
            java.lang.Object r2 = r2.f36716b
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r1 = 1
            com.apple.android.music.replayinapp.ReplayRoomFragment.access$playTracks(r0, r2, r1)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L14:
            q0.M r0 = new q0.M
            java.lang.Object r1 = r2.f36717c
            q0.N r1 = (p331q0.N) r1
            java.lang.Object r2 = r2.f36716b
            oi.l r2 = (p308oi.l) r2
            r0.<init>(r1, r2)
            return r0
        L22:
            java.lang.Object r0 = r2.f36717c
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            java.lang.Object r2 = r2.f36716b
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L33:
            java.lang.Object r0 = r2.f36716b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r2 = r2.f36717c
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            r0.invoke(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L41:
            java.lang.Object r0 = r2.f36717c
            ab.c r0 = (p013ab.c) r0
            if (r0 == 0) goto L4e
            java.lang.Object r2 = r2.f36716b
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r0)
        L4e:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
