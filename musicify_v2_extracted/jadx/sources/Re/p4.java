package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18059a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f18060b;

    public /* synthetic */ p4() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18059a) {
            case 0:
                ((I1) this.f18060b).F();
                break;
            default:
                p379s8.j.a(((com.apple.android.music.settings.fragment.e) this.f18060b).getContext().getApplicationContext());
                break;
        }
    }

    public p4(com.apple.android.music.settings.fragment.e eVar) {
        this.f18060b = eVar;
    }
}
