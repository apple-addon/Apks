package J4;

import C3.RunnableC0987e;
import J4.AbstractServiceC1423k3.a;
import J4.C1442o2.b;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import java.util.HashMap;

/* JADX INFO: renamed from: J4.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1466t2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9010c;

    public /* synthetic */ RunnableC1466t2(Object obj, int i10, Object obj2) {
        this.f9008a = i10;
        this.f9009b = obj;
        this.f9010c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f9010c;
        Object obj2 = this.f9009b;
        switch (this.f9008a) {
            case 0:
                ((G2) obj2).f8083g.N3((C1452q2.e) obj, Integer.MIN_VALUE);
                break;
            case 1:
                int i10 = AbstractServiceC1423k3.f8673k;
                AbstractServiceC1423k3 abstractServiceC1423k3 = (AbstractServiceC1423k3) obj2;
                C1442o2 c1442o2C = abstractServiceC1423k3.c();
                HashMap map = c1442o2C.f8887h;
                C1452q2 c1452q2 = (C1452q2) obj;
                boolean zContainsKey = map.containsKey(c1452q2);
                G2 g10 = c1452q2.f8937a;
                if (!zContainsKey) {
                    AbstractServiceC1423k3 abstractServiceC1423k4 = c1442o2C.f8880a;
                    C1442o2.b bVar = c1442o2C.new b(abstractServiceC1423k4, c1452q2);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("androidx.media3.session.MediaNotificationManager", true);
                    w4 w4Var = g10.f8086j;
                    abstractServiceC1423k4.getClass();
                    w4Var.getClass();
                    Bundle bundle2 = Bundle.EMPTY;
                    int i11 = C3.d0.f1720a;
                    if (Looper.myLooper() == null) {
                        Looper.getMainLooper();
                    }
                    Bundle bundle3 = new Bundle(bundle);
                    Looper mainLooper = Looper.getMainLooper();
                    mainLooper.getClass();
                    D d10 = new D(mainLooper);
                    C3.d0.S(new Handler(mainLooper), new RunnableC0987e(d10, 1, new B(abstractServiceC1423k4, w4Var, bundle3, bVar, mainLooper, d10, w4Var.f9097a.B() ? new C1389e(new F3.j(new F3.j.a(abstractServiceC1423k4))) : null)));
                    map.put(c1452q2, new C1442o2.a(d10));
                    d10.o(new RunnableC1407h2(c1442o2C, d10, bVar, c1452q2, 0), c1442o2C.f8884e);
                }
                g10.w = abstractServiceC1423k3.new a();
                break;
            default:
                PlayerLyricsViewFragment.this.f46570n0.H((RecyclerView.D) obj);
                break;
        }
    }
}
