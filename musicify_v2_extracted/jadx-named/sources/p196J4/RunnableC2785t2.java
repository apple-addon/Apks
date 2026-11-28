package p196J4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import java.util.HashMap;
import p047C3.C0519d0;
import p047C3.RunnableC0520e;
import p112F3.C1252j;
import p196J4.AbstractServiceC2732k3.a;
import p196J4.C2755o2.b;

/* JADX INFO: renamed from: J4.t2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2785t2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9116a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9117b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9118c;

    public /* synthetic */ RunnableC2785t2(Object obj, int i10, Object obj2) {
        this.f9116a = i10;
        this.f9117b = obj;
        this.f9118c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f9118c;
        Object obj2 = this.f9117b;
        switch (this.f9116a) {
            case 0:
                ((C2572G2) obj2).f8174g.m4407N3((C2767q2.e) obj, Integer.MIN_VALUE);
                break;
            case 1:
                int i10 = AbstractServiceC2732k3.f8772k;
                AbstractServiceC2732k3 abstractServiceC2732k3 = (AbstractServiceC2732k3) obj2;
                C2755o2 c2755o2M4477c = abstractServiceC2732k3.m4477c();
                HashMap map = c2755o2M4477c.f8993h;
                C2767q2 c2767q2 = (C2767q2) obj;
                boolean zContainsKey = map.containsKey(c2767q2);
                C2572G2 c2572g2 = c2767q2.f9044a;
                if (!zContainsKey) {
                    AbstractServiceC2732k3 abstractServiceC2732k4 = c2755o2M4477c.f8986a;
                    C2755o2.b bVar = c2755o2M4477c.new b(abstractServiceC2732k4, c2767q2);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("androidx.media3.session.MediaNotificationManager", true);
                    C2805w4 c2805w4 = c2572g2.f8177j;
                    abstractServiceC2732k4.getClass();
                    c2805w4.getClass();
                    Bundle bundle2 = Bundle.EMPTY;
                    int i11 = C0519d0.f1713a;
                    if (Looper.myLooper() == null) {
                        Looper.getMainLooper();
                    }
                    Bundle bundle3 = new Bundle(bundle);
                    Looper mainLooper = Looper.getMainLooper();
                    mainLooper.getClass();
                    C2554D c2554d = new C2554D(mainLooper);
                    C0519d0.m974S(new Handler(mainLooper), new RunnableC0520e(c2554d, 1, new C2544B(abstractServiceC2732k4, c2805w4, bundle3, bVar, mainLooper, c2554d, c2805w4.f9207a.mo4659B() ? new C2692e(new C1252j(new C1252j.a(abstractServiceC2732k4))) : null)));
                    map.put(c2767q2, new C2755o2.a(c2554d));
                    c2554d.mo8594o(new RunnableC2713h2(c2755o2M4477c, c2554d, bVar, c2767q2, 0), c2755o2M4477c.f8990e);
                }
                c2572g2.f8190w = abstractServiceC2732k3.new a();
                break;
            default:
                PlayerLyricsViewFragment.this.f47841n0.mo17166H((RecyclerView.AbstractC9399D) obj);
                break;
        }
    }
}
