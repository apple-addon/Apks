package p003A3;

import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.google.android.exoplayer2.source.hls.HlsSampleStreamWrapper;
import p047C3.C0519d0;
import p196J4.C2672a3;
import p481X3.C7638e;
import p713jb.C19485j;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: A3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0046a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f122a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f123b;

    public /* synthetic */ RunnableC0046a(Object obj, int i10) {
        this.f122a = i10;
        this.f123b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f123b;
        switch (this.f122a) {
            case 0:
                C0048c c0048c = (C0048c) obj;
                c0048c.f126a.unregisterReceiver(c0048c.f127b);
                break;
            case 1:
                C2672a3 c2672a3 = (C2672a3) obj;
                C0519d0.m974S(c2672a3.f8482f.f8179l, new RunnableC0047b(c2672a3, 1));
                break;
            case 2:
                C7638e.this.f25932h.mo10132a();
                break;
            case 3:
                int i10 = StoreBaseActivity.f41152n0;
                ((InterfaceC21233l) obj).invoke(Boolean.FALSE);
                break;
            case 4:
                ((HlsSampleStreamWrapper.Callback) obj).onPrepared();
                break;
            default:
                ((C19485j) obj).f62642b.clear();
                break;
        }
    }
}
