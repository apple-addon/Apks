package p196J4;

import android.util.LongSparseArray;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import p195J3.C2529v;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p336Q0.ViewOnAttachStateChangeListenerC4713a;

/* JADX INFO: renamed from: J4.u2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2791u2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9144a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9145b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9146c;

    public /* synthetic */ RunnableC2791u2(Object obj, int i10, Object obj2) {
        this.f9144a = i10;
        this.f9145b = obj;
        this.f9146c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 1;
        Object obj = this.f9146c;
        Object obj2 = this.f9145b;
        switch (this.f9144a) {
            case 0:
                ((C2572G2) obj2).f8174g.m4412P3((C2767q2.e) obj, Integer.MIN_VALUE, 7, BinderC2721i4.m4385R3(new C2529v(i10)));
                break;
            case 1:
                ViewOnAttachStateChangeListenerC4713a.b.m6998a((ViewOnAttachStateChangeListenerC4713a) obj2, (LongSparseArray) obj);
                break;
            default:
                String str = PlayerMainFragment.f47900g0;
                PlayerMainFragment playerMainFragment = (PlayerMainFragment) obj2;
                playerMainFragment.getClass();
                if (C4054H.m6148g((InterfaceC4052G) obj) && !playerMainFragment.isStateSaved()) {
                    playerMainFragment.m17392j1(null);
                } else {
                    playerMainFragment.f47918b = true;
                }
                break;
        }
    }
}
