package H6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Dh.e, C3.C1004w.a, Xg.f.a, com.airbnb.epoxy.g0, p326pg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6133a;

    public /* synthetic */ d(int r1) {
            r0 = this;
            r0.f6133a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f6133a
            switch(r0) {
                case 0: goto Lb;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            com.apple.android.music.library.LibraryDetailsViewModel.c(r1)
            return
        Lb:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.toString()
            return
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            pg.p<java.util.concurrent.ScheduledExecutorService> r0 = com.google.firebase.concurrent.ExecutorsRegistrar.f55548c
            java.lang.Object r0 = r0.get()
            java.util.concurrent.ScheduledExecutorService r0 = (java.util.concurrent.ScheduledExecutorService) r0
            return r0
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.L r1 = (com.apple.android.music.L) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.F(r1, r2)
            return
    }

    @Override // Xg.f.a
    public java.lang.String e(android.content.Context r1) {
            r0 = this;
            android.content.pm.ApplicationInfo r0 = r1.getApplicationInfo()
            if (r0 == 0) goto Ld
            int r0 = r0.minSdkVersion
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        Ld:
            java.lang.String r0 = ""
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r4) {
            r3 = this;
            z3.F$c r4 = (z3.F.c) r4
            I3.a0 r3 = new I3.a0
            java.lang.String r0 = "Player release timed out."
            r3.<init>(r0)
            I3.k r0 = new I3.k
            r1 = 2
            r2 = 1003(0x3eb, float:1.406E-42)
            r0.<init>(r1, r3, r2)
            r4.onPlayerError(r0)
            return
    }
}
