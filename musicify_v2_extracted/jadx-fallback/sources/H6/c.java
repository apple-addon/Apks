package H6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Dh.e, C3.C1004w.a, Dh.g, Xg.f.a, p326pg.d {
    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.j r1 = (com.apple.android.medialibrary.results.j) r1
            if (r1 == 0) goto Lb
            com.apple.android.medialibrary.results.SVMediaError r0 = r1.f37823a
            if (r0 == 0) goto Lb
            r0.code()
        Lb:
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            zh.q r0 = com.apple.android.music.library.LibraryBaseViewModel.g(r1)
            return r0
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            pg.p<java.util.concurrent.ScheduledExecutorService> r0 = com.google.firebase.concurrent.ExecutorsRegistrar.f55546a
            java.lang.Object r0 = r0.get()
            java.util.concurrent.ScheduledExecutorService r0 = (java.util.concurrent.ScheduledExecutorService) r0
            return r0
    }

    @Override // Xg.f.a
    public java.lang.String e(android.content.Context r1) {
            r0 = this;
            android.content.pm.ApplicationInfo r0 = r1.getApplicationInfo()
            if (r0 == 0) goto Ld
            int r0 = r0.targetSdkVersion
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        Ld:
            java.lang.String r0 = ""
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
