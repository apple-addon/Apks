package p009a7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28824c;

    public /* synthetic */ a(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f28822a = r2
            r0.f28823b = r1
            r0.f28824c = r3
            r0.<init>()
            return
    }

    @Override // Dh.e
    public final void accept(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f28822a
            switch(r0) {
                case 0: goto L23;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f28823b
            com.apple.android.music.AppleMusicApplication r0 = (com.apple.android.music.AppleMusicApplication) r0
            java.lang.Object r2 = r2.f28824c
            Dh.e r2 = (Dh.e) r2
            com.apple.android.medialibrary.results.SVMediaError r3 = (com.apple.android.medialibrary.results.SVMediaError) r3
            r1 = 0
            r0.f37880b = r1
            kotlin.jvm.internal.l.d(r3)
            com.apple.android.medialibrary.results.SVMediaError$a r1 = r3.code()
            r1.name()
            r2.accept(r3)
            r0.d()
            return
        L23:
            java.lang.Object r0 = r2.f28824c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.Object r2 = r2.f28823b
            com.apple.android.music.amplify.AmplifyLoadingViewModel r2 = (com.apple.android.music.amplify.AmplifyLoadingViewModel) r2
            com.apple.android.music.amplify.AmplifyLoadingViewModel.a(r2, r0, r3)
            return
    }
}
