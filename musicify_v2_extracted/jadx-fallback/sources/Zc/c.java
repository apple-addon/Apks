package Zc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f28321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f28322b;

    public c() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            r1.f28321a = r0
            F.a r0 = new F.a
            r0.<init>()
            r1.f28322b = r0
            return
    }

    public c(com.apple.android.music.player.fragment.B r1, com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r2) {
            r0 = this;
            r0.<init>()
            r0.f28321a = r1
            r0.f28322b = r2
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r3) {
            r2 = this;
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L2d
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            java.lang.Object r0 = r2.f28321a
            com.apple.android.music.player.fragment.B r0 = (com.apple.android.music.player.fragment.B) r0
            if (r3 == 0) goto L21
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            Xh.b r3 = r3.f37790t
            if (r3 == 0) goto L21
            Oh.f r1 = Wh.a.f25062c
            Kh.p r3 = r3.i(r1)
            r3.d(r0)
        L21:
            java.lang.Object r2 = r2.f28322b
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r2 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r2
            Ah.a r2 = r2.f46489F0
            r2.c(r0)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            return r2
        L2d:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            return r2
    }
}
