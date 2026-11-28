package Xc;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile l f26306d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f26307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f26308b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26309c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p103ed.g<ConnectivityManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f26310a;

        public a(Context context) {
            this.f26310a = context;
        }

        @Override // p103ed.g
        public final ConnectivityManager get() {
            return (ConnectivityManager) this.f26310a.getSystemService("connectivity");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Xc.a.InterfaceC0277a {
        public b() {
        }

        @Override // Xc.a.InterfaceC0277a
        public final void a(boolean z10) {
            ArrayList arrayList;
            p103ed.l.a();
            synchronized (l.this) {
                arrayList = new ArrayList(l.this.f26308b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Xc.a.InterfaceC0277a) it.next()).a(z10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f26312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f26313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p103ed.f f26314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a f26315d = new a();

        /* JADX INFO: compiled from: MusicApp */
        public class a extends ConnectivityManager.NetworkCallback {
            public a() {
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(Network network) {
                p103ed.l.f().post(new m(this, true));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                p103ed.l.f().post(new m(this, false));
            }
        }

        public c(p103ed.f fVar, b bVar) {
            this.f26314c = fVar;
            this.f26313b = bVar;
        }
    }

    public l(Context context) {
        this.f26307a = new c(new p103ed.f(new a(context)), new b());
    }

    public static l a(Context context) {
        if (f26306d == null) {
            synchronized (l.class) {
                try {
                    if (f26306d == null) {
                        f26306d = new l(context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f26306d;
    }

    public final void b() {
        if (this.f26309c || this.f26308b.isEmpty()) {
            return;
        }
        c cVar = this.f26307a;
        p103ed.f fVar = cVar.f26314c;
        boolean z10 = false;
        cVar.f26312a = ((ConnectivityManager) fVar.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) fVar.get()).registerDefaultNetworkCallback(cVar.f26315d);
            z10 = true;
        } catch (RuntimeException unused) {
            Log.isLoggable("ConnectivityMonitor", 5);
        }
        this.f26309c = z10;
    }
}
