package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements Dh.e, J4.C1391e1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2814b;

    public /* synthetic */ j(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f2813a = r1
            r0.f2814b = r2
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            com.apple.android.mediaservices.utils.b r3 = (com.apple.android.mediaservices.utils.b) r3
            java.lang.Object r0 = r2.f2813a
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction r0 = (com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction) r0
            r0.getClass()
            boolean r1 = r3.b()
            if (r1 != 0) goto L29
            java.lang.Object r1 = r3.a()
            if (r1 == 0) goto L29
            java.lang.Object r3 = r3.a()
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            boolean r3 = r3.isDownloaded()
            if (r3 == 0) goto L29
            r3 = 1
            java.lang.Object r2 = r2.f2814b
            M6.d r2 = (M6.d) r2
            r0.p(r2, r3)
        L29:
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r2, int r3) {
            r1 = this;
            java.lang.Object r0 = r1.f2813a
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            java.lang.Object r1 = r1.f2814b
            z3.P r1 = (p509z3.P) r1
            android.os.Bundle r1 = r1.c()
            r2.p0(r0, r3, r1)
            return
    }
}
