package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19027b;

    public /* synthetic */ N(Object obj, int i10) {
        this.f19026a = i10;
        this.f19027b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19026a) {
            case 0:
                ((p308oi.a) this.f19027b).invoke();
                break;
            default:
                com.apple.android.music.social.lightidentity.a aVar = (com.apple.android.music.social.lightidentity.a) this.f19027b;
                if (aVar.isAdded()) {
                    aVar.h1();
                    aVar.showLoader(false);
                }
                break;
        }
    }
}
