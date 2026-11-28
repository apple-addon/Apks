package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18092a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f18093b;

    public /* synthetic */ r4() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18092a) {
            case 0:
                ((q4) this.f18093b).f18074a.r().p(I.f17302D.a(null).longValue());
                break;
            default:
                ((com.apple.android.music.settings.fragment.e) this.f18093b).f49184f.g();
                break;
        }
    }

    public r4(com.apple.android.music.settings.fragment.e eVar) {
        this.f18093b = eVar;
    }
}
