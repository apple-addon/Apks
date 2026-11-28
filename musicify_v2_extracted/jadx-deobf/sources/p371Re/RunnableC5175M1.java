package p371Re;

/* JADX INFO: renamed from: Re.M1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5175M1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5155I1 f17702a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ String f17703b;

    @Override // java.lang.Runnable
    public final void run() {
        C5155I1 c5155i1 = this.f17702a;
        C5249b0 c5249b0M7594o = c5155i1.f18376a.m7594o();
        String str = c5249b0M7594o.f17943Q;
        String str2 = this.f17703b;
        boolean z10 = (str == null || str.equals(str2)) ? false : true;
        c5249b0M7594o.f17943Q = str2;
        if (z10) {
            c5155i1.f18376a.m7594o().m7644r();
        }
    }
}
