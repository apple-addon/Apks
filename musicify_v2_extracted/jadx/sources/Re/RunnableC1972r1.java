package Re;

/* JADX INFO: renamed from: Re.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1972r1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f18085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V0 f18087c;

    public RunnableC1972r1(V0 v9, G g10, String str) {
        this.f18085a = g10;
        this.f18086b = str;
        this.f18087c = v9;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        V0 v9 = this.f18087c;
        v9.f17654f.i0();
        v9.f17654f.r(this.f18085a, this.f18086b);
    }
}
