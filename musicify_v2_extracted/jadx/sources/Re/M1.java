package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class M1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ I1 f17477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ String f17478b;

    @Override // java.lang.Runnable
    public final void run() {
        I1 i10 = this.f17477a;
        C1892b0 c1892b0O = i10.f18141a.o();
        String str = c1892b0O.f17714Q;
        String str2 = this.f17478b;
        boolean z10 = (str == null || str.equals(str2)) ? false : true;
        c1892b0O.f17714Q = str2;
        if (z10) {
            i10.f18141a.o().r();
        }
    }
}
