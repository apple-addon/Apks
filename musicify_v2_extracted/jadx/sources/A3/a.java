package A3;

import C3.d0;
import J4.C1373a3;
import X3.C2711e;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f162b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f161a = i10;
        this.f162b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f162b;
        switch (this.f161a) {
            case 0:
                c cVar = (c) obj;
                cVar.f165a.unregisterReceiver(cVar.f166b);
                break;
            case 1:
                C1373a3 c1373a3 = (C1373a3) obj;
                d0.S(c1373a3.f8389f.l, new b(c1373a3, 1));
                break;
            case 2:
                C2711e.this.f25587h.a();
                break;
            case 3:
                int i10 = StoreBaseActivity.f39972n0;
                ((p308oi.l) obj).invoke(Boolean.FALSE);
                break;
            case 4:
                ((HlsSampleStreamWrapper.Callback) obj).onPrepared();
                break;
            default:
                ((p203jb.j) obj).f61053b.clear();
                break;
        }
    }
}
