package J4;

import com.apple.android.music.mli.MLIFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8045c;

    public /* synthetic */ E2(Object obj, int i10, Object obj2) {
        this.f8043a = i10;
        this.f8044b = obj;
        this.f8045c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        switch (this.f8043a) {
            case 0:
                ((G2) this.f8044b).f8083g.P3((C1452q2.e) this.f8045c, Integer.MIN_VALUE, 1, i4.R3(new C1480w1()));
                return;
            case 1:
                ((MLIFragment) this.f8044b).d1().parseData((String) this.f8045c);
                return;
            default:
                try {
                    ((Runnable) this.f8044b).run();
                    return;
                } catch (Exception e10) {
                    p345qg.j.this.v(e10);
                    throw e10;
                }
        }
    }
}
