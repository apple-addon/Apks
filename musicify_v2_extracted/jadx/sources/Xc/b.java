package Xc;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.bumptech.glide.l.c f26290b;

    public b(Context context, com.bumptech.glide.l.c cVar) {
        this.f26289a = context.getApplicationContext();
        this.f26290b = cVar;
    }

    @Override // Xc.f
    public final void a() {
        l lVarA = l.a(this.f26289a);
        com.bumptech.glide.l.c cVar = this.f26290b;
        synchronized (lVarA) {
            lVarA.f26308b.remove(cVar);
            if (lVarA.f26309c && lVarA.f26308b.isEmpty()) {
                l.c cVar2 = lVarA.f26307a;
                ((ConnectivityManager) cVar2.f26314c.get()).unregisterNetworkCallback(cVar2.f26315d);
                lVarA.f26309c = false;
            }
        }
    }

    @Override // Xc.f
    public final void k() {
        l lVarA = l.a(this.f26289a);
        com.bumptech.glide.l.c cVar = this.f26290b;
        synchronized (lVarA) {
            lVarA.f26308b.add(cVar);
            lVarA.b();
        }
    }

    @Override // Xc.f
    public final void onDestroy() {
    }
}
