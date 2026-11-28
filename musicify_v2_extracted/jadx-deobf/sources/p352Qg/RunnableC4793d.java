package p352Qg;

import com.apple.android.music.search.fragments.viewpager.C14719b;

/* JADX INFO: renamed from: Qg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC4793d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16027a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16028b;

    public /* synthetic */ RunnableC4793d(Object obj, int i10) {
        this.f16027a = i10;
        this.f16028b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f16028b;
        switch (this.f16027a) {
            case 0:
                ((C4795f) obj).m7073a();
                break;
            default:
                int i10 = C14719b.f50351n0;
                ((C14719b) obj).onPageContentReady(null);
                break;
        }
    }
}
