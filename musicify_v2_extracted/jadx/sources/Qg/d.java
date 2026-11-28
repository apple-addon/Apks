package Qg;

import com.apple.android.music.search.fragments.viewpager.C4063b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15832b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f15831a = i10;
        this.f15832b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f15832b;
        switch (this.f15831a) {
            case 0:
                ((f) obj).a();
                break;
            default:
                int i10 = C4063b.f48984n0;
                ((C4063b) obj).onPageContentReady(null);
                break;
        }
    }
}
