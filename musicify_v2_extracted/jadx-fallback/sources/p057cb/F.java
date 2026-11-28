package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36695a;

    public /* synthetic */ F(int r1) {
            r0 = this;
            r0.f36695a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f36695a
            switch(r1) {
                case 0: goto L15;
                case 1: goto L10;
                case 2: goto L8;
                default: goto L5;
            }
        L5:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L8:
            r1 = 0
            float r1 = (float) r1
            O1.f r0 = new O1.f
            r0.<init>(r1)
            return r0
        L10:
            androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.g()
            return r1
        L15:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
