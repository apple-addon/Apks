package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9695a;

    public /* synthetic */ h1(int r1) {
            r0 = this;
            r0.f9695a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f9695a
            switch(r1) {
                case 0: goto Lb;
                default: goto L5;
            }
        L5:
            com.apple.android.music.listennow.RecommendationHelper r1 = new com.apple.android.music.listennow.RecommendationHelper
            r1.<init>()
            return r1
        Lb:
            K.p1 r1 = new K.p1
            r0 = 0
            r1.<init>(r0)
            return r1
    }
}
