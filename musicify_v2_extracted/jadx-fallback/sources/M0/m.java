package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f11905c;

    public /* synthetic */ m(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f11903a = r2
            r0.f11904b = r1
            r0.f11905c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f11903a
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
            java.lang.Object r0 = r1.f11904b
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel) r0
            java.lang.Object r1 = r1.f11905c
            androidx.lifecycle.H r1 = (androidx.lifecycle.H) r1
            kotlin.Unit r1 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.i(r0, r1, r2)
            return r1
        L14:
            java.lang.Object r0 = r1.f11904b
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r2)
            java.lang.Object r1 = r1.f11905c
            oi.l r1 = (p308oi.l) r1
            r1.invoke(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
