package J4;

import J3.C1364v;
import android.util.LongSparseArray;
import com.apple.android.music.player.fragment.PlayerMainFragment;

/* JADX INFO: renamed from: J4.u2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1471u2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9037c;

    public /* synthetic */ RunnableC1471u2(Object obj, int i10, Object obj2) {
        this.f9035a = i10;
        this.f9036b = obj;
        this.f9037c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 1;
        Object obj = this.f9037c;
        Object obj2 = this.f9036b;
        switch (this.f9035a) {
            case 0:
                ((G2) obj2).f8083g.P3((C1452q2.e) obj, Integer.MIN_VALUE, 7, i4.R3(new C1364v(i10)));
                break;
            case 1:
                Q0.a.b.a((Q0.a) obj2, (LongSparseArray) obj);
                break;
            default:
                String str = PlayerMainFragment.f46629g0;
                PlayerMainFragment playerMainFragment = (PlayerMainFragment) obj2;
                playerMainFragment.getClass();
                if (Nj.H.g((Nj.G) obj) && !playerMainFragment.isStateSaved()) {
                    playerMainFragment.j1(null);
                } else {
                    playerMainFragment.f46647b = true;
                }
                break;
        }
    }
}
