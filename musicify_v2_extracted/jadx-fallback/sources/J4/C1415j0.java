package J4;

/* JADX INFO: renamed from: J4.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1415j0 implements J4.C1391e1.c, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8642b;

    public /* synthetic */ C1415j0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8641a = r2
            r0.f8642b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f8641a
            java.lang.Object r1 = r1.f8642b
            switch(r0) {
                case 1: goto Lf;
                default: goto L7;
            }
        L7:
            com.apple.android.music.library.LibraryPrimaryViewModel r1 = (com.apple.android.music.library.LibraryPrimaryViewModel) r1
            java.util.List r2 = (java.util.List) r2
            com.apple.android.music.library.LibraryPrimaryViewModel.o(r1, r2)
            return
        Lf:
            com.apple.android.music.common.ActivityViewModel r1 = (com.apple.android.music.common.ActivityViewModel) r1
            com.apple.android.medialibrary.playlist.events.f r2 = (com.apple.android.medialibrary.playlist.events.f) r2
            com.apple.android.music.common.ActivityViewModel.a(r1, r2)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f8642b
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.f1(r0, r2)
            return
    }
}
